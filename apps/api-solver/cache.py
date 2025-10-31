import hashlib
import json
import os
from typing import Any, Dict, Optional

_CACHE: Dict[str, Any] = {}
_REDIS = None
_TTL_SECONDS = 30 * 24 * 3600

try:
    import redis.asyncio as aioredis  # type: ignore

    if os.getenv("REDIS_URL"):
        _REDIS = aioredis.from_url(os.getenv("REDIS_URL"), decode_responses=True)
except Exception:
    _REDIS = None


def content_hash(text: str) -> str:
    return hashlib.sha256(text.encode("utf-8")).hexdigest()


async def get(key: str) -> Optional[Any]:
    if _REDIS is not None:
        val = await _REDIS.get(key)
        return json.loads(val) if val else None
    return _CACHE.get(key)


async def set(key: str, value: Any) -> None:
    if _REDIS is not None:
        await _REDIS.setex(key, _TTL_SECONDS, json.dumps(value))
        return
    _CACHE[key] = value


def get_cache():
    class _C:
        async def get(self, k):
            return await globals()["get"](k)

        async def set(self, k, v):
            return await globals()["set"](k, v)

    return _C()


