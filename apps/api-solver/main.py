from fastapi import FastAPI, Request
import time
import uuid
from .models import SolveRequest, SolveResponse
from .solver import solve_problem
from . import cache

app = FastAPI()

@app.middleware("http")
async def add_metrics(request: Request, call_next):
    rid = request.headers.get("x-request-id", str(uuid.uuid4()))
    start = time.time()
    response = await call_next(request)
    duration_ms = int((time.time() - start) * 1000)
    response.headers["x-request-id"] = rid
    response.headers["x-duration-ms"] = str(duration_ms)
    return response


@app.post("/solve", response_model=SolveResponse)
async def solve(req: SolveRequest, request: Request):
    key = cache.content_hash(req.problemText.strip())
    cached = await cache.get(key)
    if cached:
        return cached
    result = solve_problem(req)
    await cache.set(key, result.model_dump())
    return result


@app.post("/health")
async def health():
    return {"status": "ok"}


@app.get("/packs")
async def packs():
    # Placeholder — to be wired to compiled packs inventory
    return []


