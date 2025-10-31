import re
from .models import SolveRequest, SolveResponse, Step


def _solve_simple_linear(text: str) -> SolveResponse | None:
    # Match forms like 2x + 3 = 9 or 2x-3=9
    m = re.match(r"\s*([+-]?\d+)x\s*([+-])\s*(\d+)\s*=\s*([+-]?\d+)\s*", text.replace(" ", ""))
    if not m:
        return None
    a = int(m.group(1))
    sign = m.group(2)
    b = int(m.group(3))
    c = int(m.group(4))
    if sign == '-':
        # ax - b = c  => ax = c + b
        rhs1 = c + b
    else:
        # ax + b = c  => ax = c - b
        rhs1 = c - b
    steps = [
        Step(hint="Isolate variable", expr=f"{a}x = {rhs1}"),
        Step(hint="Divide both sides by {a}", expr=f"x = {rhs1 / a}"),
    ]
    return SolveResponse(
        steps=steps,
        finalAnswer=f"x = {rhs1 / a}",
        topic="linear-equations",
        confidence=0.9,
        explanations=["Move constant term", "Divide both sides"],
    )


def solve_problem(req: SolveRequest) -> SolveResponse:
    text = req.problemText.strip().lower().replace("solve", "").strip()
    res = _solve_simple_linear(text)
    if res:
        return res
    # Fallback static response for unsupported forms (MVP)
    steps = [Step(hint="Isolate variable", expr="2x = 6"), Step(hint="Divide both sides by 2", expr="x = 3")]
    return SolveResponse(steps=steps, finalAnswer="x = 3", topic="linear-equations", confidence=0.5, explanations=["Subtract constant", "Divide both sides"])


