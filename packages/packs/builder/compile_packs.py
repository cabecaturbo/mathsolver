import argparse
import json
import os
from pathlib import Path

try:
    import yaml  # type: ignore
except Exception:
    yaml = None


def compile_specs(inp: Path, out: Path):
    out.mkdir(parents=True, exist_ok=True)
    for spec in inp.glob("*.yaml"):
        with spec.open("r", encoding="utf-8") as f:
            data = yaml.safe_load(f) if yaml else {}
        # naive passthrough for MVP
        out_file = out / (spec.stem + ".json")
        with out_file.open("w", encoding="utf-8") as wf:
            json.dump(data, wf, ensure_ascii=False, indent=2)


def main():
    p = argparse.ArgumentParser()
    p.add_argument("--in", dest="inp", required=True)
    p.add_argument("--out", dest="out", required=True)
    args = p.parse_args()
    compile_specs(Path(args.inp), Path(args.out))


if __name__ == "__main__":
    main()


