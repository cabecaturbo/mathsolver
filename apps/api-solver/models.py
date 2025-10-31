from pydantic import BaseModel, Field
from typing import List, Literal, Optional


class Step(BaseModel):
    hint: str
    expr: str


class SolveRequest(BaseModel):
    problemText: str = Field(min_length=1, max_length=2000)
    grade: str
    locale: Literal["en-IN", "hi-IN"]
    hints: bool = False
    deviceId: Optional[str] = None


class SolveResponse(BaseModel):
    steps: List[Step]
    finalAnswer: str
    topic: str
    confidence: float
    explanations: List[str]


