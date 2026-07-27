# Persisted/wire zero audits

These audit artifacts are read-only and emit counts only.

Run the PostgreSQL audit with an explicitly selected target:

```bash
psql "$DATABASE_URL" -f scripts/db/maintenance/chatbotgo-persisted-wire-zero.sql
```

Pipe only the draw-state key scan into the shape counter. The counter never
prints keys or values:

```bash
valkey-cli --scan --pattern 'bot:draw:state:*' | go run ./scripts/audit/draw-key-shapes.go
```

`untagged_draw_state_keys` must be zero before removing old keys. An empty scan
is reported as `draw_state_missing=1`. Run fixture validation with:

```bash
go test -count=1 ./scripts/audit
```
