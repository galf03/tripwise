# סכמת PostgreSQL – Tripwise

> סטטוס: הסכמה רצה ב-PostgreSQL 16 דרך Docker Compose (משימה 4), והבדיקות למטה עברו.
> עדיין אין קוד ב-API שמתחבר ל-DB.
> **מקור האמת הוא [`db/init.sql`](../db/init.sql).** ה-SQL כאן הוא העתק להסבר; שינוי נעשה שם.

## החלטה 5: מה נשמר

**נשמר:** פרופילים, מסלולים, המשתתפים בכל מסלול, העצירות (`place_id`, יום, סדר) ומשוב.

**מ-Google נשמר רק `place_id`.** שם, כתובת, דירוג, שעות פתיחה, ביקורות, תמונות ו-types
לא נשמרים. הם נמשכים מ-Google כשצריך להציג (Place Details לפי `place_id`, עם field mask
של השדות שהמסך צריך בלבד). גם lat/lng לא נשמרים ב-DB.

**לא נכלל עכשיו:** לוגים של הסוכן ותוצאות eval. הפורמט שלהם ייקבע במשימות 11 ו-14,
ואז הם יתווספו כטבלאות חדשות. כלל שחל גם עליהן: מ-Google נשמר בהן רק `place_id`.

### מה תנאי השימוש של Google אומרים (נבדק 1.1.2027)

| תוכן | מותר לשמור? | מקור |
|---|---|---|
| `place_id` | כן, ללא הגבלת זמן: "You can therefore store place ID values indefinitely." | [Places policies](https://developers.google.com/maps/documentation/places/web-service/policies), וגם Service Specific Terms סעיף A.3 |
| lat/lng | עד 30 יום רצופים, ואז חובה למחוק (סעיף B.15.3) | [Service Specific Terms](https://cloud.google.com/maps-platform/terms/maps-service-terms) |
| שם, כתובת, ביקורות | לא. ההנחיה היא לא "copy and save business names, addresses, or user reviews", ולשמור place_id כדי "to fetch fresh details" | [Places policies](https://developers.google.com/maps/documentation/places/web-service/policies) |
| דירוג, שעות פתיחה | לא מצאתי היתר לשמור, ולכן לא שומרים | — |

השלכות לאפליקציה (לא ל-DB, אבל נובעות מאותם תנאים):
- מותר להציג תוכן של Places בלי מפה של Google, אבל **אסור להציג אותו על מפה שאינה של Google** (סעיף B.15.1–B.15.2).
- חובה לציין ייחוס ל-Google Maps כשמציגים את התוכן, ולציין את הכותב כשמציגים ביקורת או תמונה.
- הצגת מסלול ישן דורשת קריאות חוזרות ל-Google (עולה כסף, ודורשת טיפול בכשל ספק).

זו קריאה של התנאים לצורך הפרויקט, לא ייעוץ משפטי.

## תרשים

```mermaid
erDiagram
    profiles ||--o{ itinerary_travelers : "משתתף ב"
    itineraries ||--|{ itinerary_travelers : "כולל"
    itineraries ||--|{ itinerary_stops : "מורכב מ"
    itinerary_stops ||--o{ feedback : "מקבל"
    itinerary_travelers ||--o{ feedback : "נותן"

    profiles {
        uuid id PK
        text name
        smallint nature "1-5, וכך כל 15 התחומים"
        difficulty difficulty
        timestamptz created_at
    }
    itineraries {
        uuid id PK
        text destination
        smallint num_days "2-4"
        numeric budget_per_person_ils "nullable"
        timestamptz created_at
    }
    itinerary_travelers {
        uuid itinerary_id PK,FK
        uuid profile_id PK,FK
    }
    itinerary_stops {
        uuid id PK
        uuid itinerary_id FK
        text place_id "רק זה נשמר מ-Google"
        smallint day_number "1-4"
        smallint position ">= 1"
    }
    feedback {
        uuid id PK
        uuid itinerary_id FK
        uuid stop_id FK
        uuid profile_id FK
        feedback_rating rating "good / not_fit"
        text comment "nullable"
        timestamptz created_at
    }
```

`feedback` מצביע על `itinerary_travelers` (ולא ישירות על `profiles`), כדי שרק מי שהשתתף
בטיול יוכל לתת עליו משוב. ראו "החלטות" למטה.

## SQL

```sql
-- gen_random_uuid() מובנה ב-PostgreSQL 13 ומעלה.

CREATE TYPE difficulty AS ENUM ('EASY', 'MEDIUM', 'HARD');
CREATE TYPE feedback_rating AS ENUM ('good', 'not_fit');

-- פרופיל מטייל. תואם ל-TravelProfile ב-Android: 15 תחומים בסולם 1-5, וקושי.
CREATE TABLE profiles (
    id          uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    name        text NOT NULL CHECK (length(name) > 0),
    nature      smallint NOT NULL CHECK (nature      BETWEEN 1 AND 5),
    hiking      smallint NOT NULL CHECK (hiking      BETWEEN 1 AND 5),
    water       smallint NOT NULL CHECK (water       BETWEEN 1 AND 5),
    museum      smallint NOT NULL CHECK (museum      BETWEEN 1 AND 5),
    bars        smallint NOT NULL CHECK (bars        BETWEEN 1 AND 5),
    food        smallint NOT NULL CHECK (food        BETWEEN 1 AND 5),
    history     smallint NOT NULL CHECK (history     BETWEEN 1 AND 5),
    relax       smallint NOT NULL CHECK (relax       BETWEEN 1 AND 5),
    surprise    smallint NOT NULL CHECK (surprise    BETWEEN 1 AND 5),
    adventure   smallint NOT NULL CHECK (adventure   BETWEEN 1 AND 5),
    viewpoints  smallint NOT NULL CHECK (viewpoints  BETWEEN 1 AND 5),
    shopping    smallint NOT NULL CHECK (shopping    BETWEEN 1 AND 5),
    nightlife   smallint NOT NULL CHECK (nightlife   BETWEEN 1 AND 5),
    culture     smallint NOT NULL CHECK (culture     BETWEEN 1 AND 5),
    photography smallint NOT NULL CHECK (photography BETWEEN 1 AND 5),
    difficulty  difficulty NOT NULL,
    created_at  timestamptz NOT NULL DEFAULT now()
);

-- מסלול אחד שנוצר לבקשה אחת (יעד + קבוצה).
CREATE TABLE itineraries (
    id                    uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    destination           text NOT NULL CHECK (length(destination) > 0),
    num_days              smallint NOT NULL CHECK (num_days BETWEEN 2 AND 4),
    budget_per_person_ils numeric(10, 2) CHECK (budget_per_person_ils >= 0), -- NULL = לא הוגדר
    created_at            timestamptz NOT NULL DEFAULT now()
);

-- רבים-לרבים: מי השתתף בכל מסלול. מטייל יחיד = שורה אחת, קבוצה = כמה שורות.
CREATE TABLE itinerary_travelers (
    itinerary_id uuid NOT NULL REFERENCES itineraries(id) ON DELETE CASCADE,
    profile_id   uuid NOT NULL REFERENCES profiles(id)    ON DELETE RESTRICT,
    PRIMARY KEY (itinerary_id, profile_id)
);

-- עצירה במסלול. מ-Google נשמר רק place_id.
CREATE TABLE itinerary_stops (
    id           uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    itinerary_id uuid NOT NULL REFERENCES itineraries(id) ON DELETE CASCADE,
    place_id     text NOT NULL CHECK (length(place_id) > 0),
    day_number   smallint NOT NULL CHECK (day_number BETWEEN 1 AND 4),
    position     smallint NOT NULL CHECK (position >= 1),
    UNIQUE (itinerary_id, day_number, position),   -- אין שתי עצירות באותו מקום בסדר
    UNIQUE (itinerary_id, place_id),               -- אותו מקום לא מופיע פעמיים במסלול
    UNIQUE (id, itinerary_id)                      -- יעד ל-FK המורכב מ-feedback
);

-- משוב של מטייל על עצירה, אחרי הטיול.
-- שני FK מורכבים מבטיחים שהעצירה שייכת למסלול, ושהמטייל השתתף באותו מסלול.
CREATE TABLE feedback (
    id           uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    itinerary_id uuid NOT NULL,
    stop_id      uuid NOT NULL,
    profile_id   uuid NOT NULL,
    rating       feedback_rating NOT NULL,
    comment      text,                                -- NULL = בלי הערה
    created_at   timestamptz NOT NULL DEFAULT now(),
    FOREIGN KEY (stop_id, itinerary_id)
        REFERENCES itinerary_stops (id, itinerary_id) ON DELETE CASCADE,
    FOREIGN KEY (itinerary_id, profile_id)
        REFERENCES itinerary_travelers (itinerary_id, profile_id) ON DELETE CASCADE,
    UNIQUE (stop_id, profile_id)                      -- משוב אחד למטייל לכל עצירה
);

-- אינדקסים לשאילתות הנפוצות. PK ו-UNIQUE כבר יוצרים אינדקס שמתחיל בעמודה הראשונה שלהם.
CREATE INDEX idx_itinerary_travelers_profile ON itinerary_travelers (profile_id);
CREATE INDEX idx_feedback_itinerary          ON feedback (itinerary_id);
CREATE INDEX idx_feedback_profile            ON feedback (profile_id);
```

## החלטות

| נושא | החלטה | למה | חלופה שנדחתה |
|---|---|---|---|
| 15 התחומים | עמודה לכל תחום | `CHECK 1-5` לכל עמודה, ואין פרופיל חסר. הרשימה קבועה | `jsonb`: בלי אימות ב-DB |
| מזהים | `uuid` | ה-Android יכול ליצור מזהה מראש, והמזהים לא חושפים כמה שורות יש (ה-API יהיה פתוח ב-/docs) | `bigserial` |
| משוב רק ממשתתף | נאכף ב-DB עם FK מורכב | משוב מפרופיל שלא היה בטיול ילכלך את ה-dataset, ו-DB תופס את זה גם אם ה-endpoint שוכח | בדיקה ב-endpoint בלבד |
| מקום כפול במסלול | אסור (`UNIQUE(itinerary_id, place_id)`) | בטיול של 2–4 ימים אין סיבה לבקר פעמיים באותו מקום. משוב לכל מקום נשאר חד-משמעי | לאפשר |
| `day_number <= num_days` | נבדק בקוד (validator ו-endpoint) | `CHECK` לא יכול לקרוא טבלה אחרת. טריגר מסבך בשביל בדיקה שה-validator עושה בכל מקרה | טריגר |
| מחיקת מסלול | `CASCADE` לעצירות, משתתפים ומשוב | אין משמעות למשוב בלי המסלול | `RESTRICT` |
| מחיקת פרופיל | `RESTRICT` | מונע מחיקה בטעות של פרופיל שיש לו מסלולים ומשוב | `CASCADE` |
| הקשר הבקשה | `destination`, `num_days`, תקציב | זה מה שצריך כרגע. `styles` כבר לא רלוונטי כשיש פרופיל | להוסיף `start_date` כשהסוכן ישתמש במזג אוויר לפי תאריך |

## שאילתה: כל המשוב לטיול (קריטריון הקבלה של משימה 18)

```sql
SELECT s.day_number, s.position, s.place_id, p.name, f.rating, f.comment, f.created_at
FROM feedback f
JOIN itinerary_stops s ON s.id = f.stop_id
JOIN profiles p        ON p.id = f.profile_id
WHERE f.itinerary_id = $1
ORDER BY s.day_number, s.position, p.name;
```

## בדיקות שהורצו (1.1.2027, PostgreSQL 16 ב-Docker)

הורצו ידנית ב-psql בתוך טרנזקציה שבוטלה בסוף. עדיין לא בדיקה אוטומטית.

| בדיקה | תוצאה |
|---|---|
| `init.sql` רץ על DB ריק, 5 טבלאות נוצרו | עבר |
| משוב מפרופיל שלא היה בטיול | נחסם (`feedback_itinerary_id_profile_id_fkey`) |
| משוב על עצירה ממסלול אחר | נחסם (`feedback_stop_id_itinerary_id_fkey`) |
| אותו `place_id` פעמיים במסלול | נחסם (`UNIQUE`) |
| ציון 6 בתחום | נחסם (`CHECK`) |
| מחיקת מסלול | העצירות, המשתתפים והמשוב נמחקו; הפרופילים נשארו |
| מחיקת פרופיל שמשתתף במסלול | נחסמה (`RESTRICT`) |
