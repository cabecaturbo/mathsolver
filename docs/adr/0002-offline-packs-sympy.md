# ADR-0002: Offline packs + SymPy server; LLM optional for phrasing only

- Status: Accepted
- Context: Latency, correctness, cost; India low-end devices & bandwidth
- Decision: Use offline packs for common problems; server with SymPy for fallback; LLM only for NL phrasing, not correctness
- Consequences: Invest in packs pipeline; guardrails on LLM usage
