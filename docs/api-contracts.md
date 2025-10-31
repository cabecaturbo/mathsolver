# API Contracts

## POST /solve
Request schema: packages/shared/schema/solve.request.schema.json
Response schema: packages/shared/schema/solve.response.schema.json

- Idempotent by content hash of problemText (+ grade, locale)
- Rate-limited per deviceId

## POST /health
Response: { "status": "ok" }

## GET /packs
Response: list installed packs and versions (TBD)
