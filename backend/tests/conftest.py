import sys
from pathlib import Path

# Make "import models", "import ranking" work when pytest runs from backend/.
sys.path.insert(0, str(Path(__file__).resolve().parents[1]))
