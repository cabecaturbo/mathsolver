from fastapi.testclient import TestClient
import importlib.util
from pathlib import Path

spec = importlib.util.spec_from_file_location(
    "api_solver_main", str(Path(__file__).parent.parent / "main.py")
)
module = importlib.util.module_from_spec(spec)  # type: ignore
assert spec and spec.loader
spec.loader.exec_module(module)  # type: ignore
app = module.app


def test_solve_contract():
    c = TestClient(app)
    payload = {
        "problemText": "Solve 2x + 3 = 9",
        "grade": "cbse-9",
        "locale": "en-IN",
        "hints": False,
    }
    r = c.post("/solve", json=payload)
    assert r.status_code == 200
    body = r.json()
    assert "steps" in body and body["finalAnswer"] == "x = 3"


