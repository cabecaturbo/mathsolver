# Getting Started (Non-Engineer Friendly)

## Prerequisites
- Android Studio (latest)
- Python 3.11
- Optional: Redis (for API caching), can skip

## 1) Android App
1. Open `apps/android` in Android Studio
2. Let it sync Gradle (internet required)
3. Run on a device (Android 6.0+, camera permission prompts will appear)

## 2) API Server (FastAPI)
1. Open a terminal in the repo root
2. Install dependencies:
   - Windows PowerShell:
     - `py -3.11 -m venv .venv`
     - `.venv\Scripts\Activate.ps1`
     - `pip install -r apps/api-solver/requirements.txt`
   - macOS/Linux:
     - `python3.11 -m venv .venv`
     - `source .venv/bin/activate`
     - `pip install -r apps/api-solver/requirements.txt`
3. (Optional) Set Redis: create `.env` with `REDIS_URL=redis://localhost:6379/0`
4. Run API: `uvicorn apps.api-solver.main:app --reload`
5. Test in browser: open `http://127.0.0.1:8000/docs`

## 3) Offline Packs
1. Compile packs:
   - `python packages/packs/builder/compile_packs.py --in packages/packs/specs --out packages/packs/dist`

## 4) What to try
- In the app, point the camera at a simple equation like `2x + 3 = 9`
- API: POST `/solve` with the sample from `docs/api-contracts.md`

## 5) CI
- GitHub Actions workflow at `ops/ci/android-and-api.yml` runs API tests and Android build on pushes.

If anything errors, just share the error and we’ll fix it fast.
