-- Tripwise schema. Design and reasons: docs/database.md.
-- postgres runs this file once, when its data volume is empty.
-- From Google Places only place_id is stored (allowed indefinitely by the terms).

CREATE TYPE difficulty AS ENUM ('EASY', 'MEDIUM', 'HARD');
CREATE TYPE feedback_rating AS ENUM ('good', 'not_fit');

-- Traveler profile. Matches TravelProfile on Android: 15 fields scored 1-5, plus difficulty.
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

-- One itinerary per request (destination + group).
CREATE TABLE itineraries (
    id                    uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    destination           text NOT NULL CHECK (length(destination) > 0),
    num_days              smallint NOT NULL CHECK (num_days BETWEEN 2 AND 4),
    budget_per_person_ils numeric(10, 2) CHECK (budget_per_person_ils >= 0), -- NULL = not set
    created_at            timestamptz NOT NULL DEFAULT now()
);

-- Many-to-many: who is on each itinerary. Solo = one row, group = several.
CREATE TABLE itinerary_travelers (
    itinerary_id uuid NOT NULL REFERENCES itineraries(id) ON DELETE CASCADE,
    profile_id   uuid NOT NULL REFERENCES profiles(id)    ON DELETE RESTRICT,
    PRIMARY KEY (itinerary_id, profile_id)
);

-- A stop on the itinerary. Only place_id is stored from Google.
CREATE TABLE itinerary_stops (
    id           uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    itinerary_id uuid NOT NULL REFERENCES itineraries(id) ON DELETE CASCADE,
    place_id     text NOT NULL CHECK (length(place_id) > 0),
    day_number   smallint NOT NULL CHECK (day_number BETWEEN 1 AND 4),
    position     smallint NOT NULL CHECK (position >= 1),
    UNIQUE (itinerary_id, day_number, position),   -- one stop per slot
    UNIQUE (itinerary_id, place_id),               -- a place appears once per itinerary
    UNIQUE (id, itinerary_id)                      -- target of the composite FK from feedback
);

-- A traveler's feedback on a stop, after the trip.
-- The two composite FKs make sure the stop belongs to the itinerary
-- and the traveler was on that itinerary.
CREATE TABLE feedback (
    id           uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    itinerary_id uuid NOT NULL,
    stop_id      uuid NOT NULL,
    profile_id   uuid NOT NULL,
    rating       feedback_rating NOT NULL,
    comment      text,                                -- NULL = no comment
    created_at   timestamptz NOT NULL DEFAULT now(),
    FOREIGN KEY (stop_id, itinerary_id)
        REFERENCES itinerary_stops (id, itinerary_id) ON DELETE CASCADE,
    FOREIGN KEY (itinerary_id, profile_id)
        REFERENCES itinerary_travelers (itinerary_id, profile_id) ON DELETE CASCADE,
    UNIQUE (stop_id, profile_id)                      -- one feedback per traveler per stop
);

CREATE INDEX idx_itinerary_travelers_profile ON itinerary_travelers (profile_id);
CREATE INDEX idx_feedback_itinerary          ON feedback (itinerary_id);
CREATE INDEX idx_feedback_profile            ON feedback (profile_id);
