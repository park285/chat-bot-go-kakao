#!/usr/bin/env bash
set -euo pipefail

HERE="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
SCRIPT="$HERE/explain-snapshot.sh"

WORK="$(mktemp -d)"
trap 'rm -rf "$WORK"' EXIT

pass=0
fail=0

ok() { printf 'ok   - %s\n' "$1"; pass=$((pass + 1)); }
no() { printf 'FAIL - %s\n' "$1"; fail=$((fail + 1)); }

assert_contains() {
  local hay="$1" needle="$2" name="$3"
  if printf '%s' "$hay" | grep -qF -- "$needle"; then ok "$name"; else
    no "$name"
    printf '       expected to contain: %s\n' "$needle"
    printf '       got: %s\n' "$hay" | head -40
  fi
}

assert_not_contains() {
  local hay="$1" needle="$2" name="$3"
  if printf '%s' "$hay" | grep -qF -- "$needle"; then
    no "$name"
    printf '       expected NOT to contain: %s\n' "$needle"
  else ok "$name"; fi
}

# ---------------------------------------------------------------------------
# Fixture: a fake psql command. It echoes a canned plan based on a marker file.
# The marker file lets a single fake psql return different plans across runs
# (e.g. index scan on day A, seq scan on day B) so the diff subcommand has
# something to detect.
# ---------------------------------------------------------------------------
FAKE_PSQL="$WORK/fake-psql.sh"
PLAN_DIR="$WORK/plans"
mkdir -p "$PLAN_DIR"

cat >"$FAKE_PSQL" <<EOF
#!/usr/bin/env bash
# Fake psql: ignores connection args, reads the SQL from the last arg or stdin,
# and returns a canned plan selected by \$FAKE_PLAN_FILE.
# If \$FAKE_ARGV_DUMP is set, append the full argv (one per line) to that file
# so the test can assert on the assembled psql invocation.
sql=""
for a in "\$@"; do sql="\$a"; done
if [ -n "\${FAKE_ARGV_DUMP:-}" ]; then
  printf '%s\n' "\$@" >>"\${FAKE_ARGV_DUMP}"
fi
if [ -n "\${FAKE_PLAN_FILE:-}" ] && [ -f "\${FAKE_PLAN_FILE}" ]; then
  cat "\${FAKE_PLAN_FILE}"
  exit 0
fi
case "\$sql" in
  *version*) echo "PostgreSQL 18.4 (Debian) on x86_64-pc-linux-gnu" ;;
  *) echo "UNKNOWN-SQL"; exit 1 ;;
esac
EOF
chmod +x "$FAKE_PSQL"

# Plan A: trigram recall using a bitmap index scan over the GIN trgm index.
cat >"$PLAN_DIR/recall_index.txt" <<'EOF'
 Limit  (cost=120.45..120.50 rows=5 width=812) (actual time=2.310..2.314 rows=5 loops=1)
   Buffers: shared hit=42 read=3
   ->  Sort  (cost=120.45..121.00 rows=18 width=812) (actual time=2.308..2.309 rows=5 loops=1)
         Sort Key: (GREATEST(similarity((COALESCE(title, ''::text)), 'kimchi'::text))) DESC, updated_at DESC
         Sort Method: top-N heapsort  Memory: 27kB
         ->  Bitmap Heap Scan on memories  (cost=44.10..119.80 rows=18 width=812) (actual time=1.900..2.100 rows=9 loops=1)
               Recheck Cond: (scope_key = 'room:user'::text)
               Heap Blocks: exact=7
               ->  Bitmap Index Scan on idx_memories_scope_room_updated  (cost=0.00..44.05 rows=18 width=0) (actual time=1.500..1.500 rows=9 loops=1)
                     Index Cond: ((COALESCE(title, ''::text)) %% 'kimchi'::text)
 Planning Time: 0.450 ms
 Execution Time: 2.380 ms
EOF

# Plan B: same query shape but the planner switched to a sequential scan
# (regression — GIN index no longer used).
cat >"$PLAN_DIR/recall_seq.txt" <<'EOF'
 Limit  (cost=980.45..980.50 rows=5 width=812) (actual time=18.910..18.914 rows=5 loops=1)
   Buffers: shared hit=412 read=88
   ->  Sort  (cost=980.45..981.00 rows=18 width=812) (actual time=18.908..18.909 rows=5 loops=1)
         Sort Key: (GREATEST(similarity((COALESCE(title, ''::text)), 'kimchi'::text))) DESC, updated_at DESC
         Sort Method: top-N heapsort  Memory: 27kB
         ->  Seq Scan on memories  (cost=0.00..879.80 rows=18 width=812) (actual time=0.050..17.200 rows=9 loops=1)
               Filter: ((scope_key = 'room:user'::text) AND ((COALESCE(title, ''::text)) %% 'kimchi'::text))
               Rows Removed by Filter: 9991
 Planning Time: 0.510 ms
 Execution Time: 19.000 ms
EOF

run() { bash "$SCRIPT" "$@"; }

# ===========================================================================
# 1. normalize subcommand: numbers stripped, structure preserved
# ===========================================================================
norm_a="$(run normalize "$PLAN_DIR/recall_index.txt")"

assert_contains "$norm_a" "Bitmap Index Scan on idx_memories_scope_room_updated" "normalize keeps index node + name"
assert_contains "$norm_a" "Limit" "normalize keeps Limit node"
assert_contains "$norm_a" "Sort" "normalize keeps Sort node"
assert_not_contains "$norm_a" "cost=120.45" "normalize strips cost numbers"
assert_not_contains "$norm_a" "actual time=2.310" "normalize strips actual time"
assert_not_contains "$norm_a" "rows=5" "normalize strips row counts"
assert_not_contains "$norm_a" "Memory: 27kB" "normalize strips memory figure value"
assert_not_contains "$norm_a" "Buffers: shared hit=42" "normalize strips buffer counts"
assert_not_contains "$norm_a" "Planning Time: 0.450" "normalize strips planning time value"
assert_not_contains "$norm_a" "Execution Time: 2.380" "normalize strips execution time value"

# normalize must be deterministic across runs that differ only in numbers:
# generate a third plan that is plan A with different numbers — normalized form
# must be byte-identical to norm_a.
cat >"$PLAN_DIR/recall_index_diffnums.txt" <<'EOF'
 Limit  (cost=999.99..999.99 rows=7 width=64) (actual time=9.999..9.999 rows=7 loops=1)
   Buffers: shared hit=1 read=0
   ->  Sort  (cost=999.99..999.99 rows=99 width=64) (actual time=9.999..9.999 rows=7 loops=1)
         Sort Key: (GREATEST(similarity((COALESCE(title, ''::text)), 'kimchi'::text))) DESC, updated_at DESC
         Sort Method: top-N heapsort  Memory: 99kB
         ->  Bitmap Heap Scan on memories  (cost=1.10..2.80 rows=99 width=64) (actual time=1.000..1.100 rows=3 loops=1)
               Recheck Cond: (scope_key = 'room:user'::text)
               Heap Blocks: exact=1
               ->  Bitmap Index Scan on idx_memories_scope_room_updated  (cost=0.00..1.05 rows=99 width=0) (actual time=0.500..0.500 rows=3 loops=1)
                     Index Cond: ((COALESCE(title, ''::text)) %% 'kimchi'::text)
 Planning Time: 9.999 ms
 Execution Time: 9.999 ms
EOF
norm_a2="$(run normalize "$PLAN_DIR/recall_index_diffnums.txt")"
if [ "$norm_a" = "$norm_a2" ]; then
  ok "normalize is byte-identical for plans differing only in numbers"
else
  no "normalize is byte-identical for plans differing only in numbers"
  diff <(printf '%s' "$norm_a") <(printf '%s' "$norm_a2") | head -20 || true
fi

# ===========================================================================
# 2. diff subcommand: detects index-scan -> seq-scan regression
# ===========================================================================
DA="$WORK/art/2026-06-01"
DB="$WORK/art/2026-06-02"
mkdir -p "$DA" "$DB"

# Write normalized snapshots into two date dirs as the snapshot command would.
run normalize "$PLAN_DIR/recall_index.txt" >"$DA/recall_short.plan.normalized.txt"
run normalize "$PLAN_DIR/recall_seq.txt"   >"$DB/recall_short.plan.normalized.txt"
# An unchanged query in both dirs (identical structure) to prove diff stays quiet on it.
run normalize "$PLAN_DIR/recall_index.txt" >"$DA/recall_long.plan.normalized.txt"
run normalize "$PLAN_DIR/recall_index_diffnums.txt" >"$DB/recall_long.plan.normalized.txt"

diff_out="$(run diff "$DA" "$DB" 2>&1 || true)"

assert_contains "$diff_out" "recall_short" "diff reports the changed query name"
assert_contains "$diff_out" "Bitmap Index Scan" "diff surfaces the removed index node"
assert_contains "$diff_out" "Seq Scan" "diff surfaces the added seq scan node"
# The unchanged query (differs only in numbers) must not be flagged as changed.
assert_not_contains "$diff_out" "recall_long: CHANGED" "diff does not flag a numbers-only difference"

# diff exit code: non-zero when a structural change exists (so CI can gate on it)
if run diff "$DA" "$DB" >/dev/null 2>&1; then
  no "diff exits non-zero on structural change"
else
  ok "diff exits non-zero on structural change"
fi

# diff exit code: zero when the two dirs are structurally identical
mkdir -p "$WORK/same/a" "$WORK/same/b"
run normalize "$PLAN_DIR/recall_index.txt" >"$WORK/same/a/recall_short.plan.normalized.txt"
run normalize "$PLAN_DIR/recall_index_diffnums.txt" >"$WORK/same/b/recall_short.plan.normalized.txt"
if run diff "$WORK/same/a" "$WORK/same/b" >/dev/null 2>&1; then
  ok "diff exits zero when structurally identical"
else
  no "diff exits zero when structurally identical"
fi

# ===========================================================================
# 3. snapshot subcommand with injected --psql-cmd: produces artifacts + meta.json
# ===========================================================================
ART="$WORK/snap"
# Force the fake psql to always return the index plan regardless of SQL.
FAKE_PLAN_FILE="$PLAN_DIR/recall_index.txt" \
  run snapshot \
    --psql-cmd "$FAKE_PSQL" \
    --artifacts-dir "$ART" \
    --date 2026-06-03 >/dev/null 2>&1 || true

DAY="$ART/2026-06-03"
assert_contains "$(ls "$DAY" 2>/dev/null || true)" "meta.json" "snapshot writes meta.json"

# At least one recall plan + its normalized form.
plain_count="$(find "$DAY" -name '*.plan.txt' 2>/dev/null | wc -l | tr -d ' ')"
norm_count="$(find "$DAY" -name '*.plan.normalized.txt' 2>/dev/null | wc -l | tr -d ' ')"
if [ "$plain_count" -ge 1 ]; then ok "snapshot writes at least one .plan.txt"; else no "snapshot writes at least one .plan.txt (got $plain_count)"; fi
if [ "$norm_count" -ge 1 ]; then ok "snapshot writes at least one .plan.normalized.txt"; else no "snapshot writes at least one .plan.normalized.txt (got $norm_count)"; fi

# meta.json schema: required keys present and valid JSON.
META="$DAY/meta.json"
if [ -f "$META" ]; then
  schema_out="$(python3 - "$META" <<'PY'
import json, sys
p = sys.argv[1]
with open(p) as f:
    m = json.load(f)
required_top = ["generated_at", "pg_version", "session_settings", "queries"]
for k in required_top:
    assert k in m, f"missing top key: {k}"
assert "pg_trgm.similarity_threshold" in m["session_settings"], "missing similarity_threshold in session_settings"
assert m["session_settings"]["pg_trgm.similarity_threshold"] == "0.1", "similarity_threshold must be 0.1"
assert isinstance(m["queries"], list) and len(m["queries"]) >= 1, "queries must be a non-empty list"
q = m["queries"][0]
for k in ["name", "kind", "explain_mode", "params"]:
    assert k in q, f"missing query key: {k}"
# recall queries must use ANALYZE+BUFFERS; upsert must be plan-only (no ANALYZE).
kinds = {x["kind"] for x in m["queries"]}
assert "recall" in kinds, "no recall query in meta"
for x in m["queries"]:
    if x["kind"] == "upsert":
        assert "ANALYZE" not in x["explain_mode"].upper(), "upsert must be EXPLAIN without ANALYZE"
    if x["kind"] == "recall":
        assert "ANALYZE" in x["explain_mode"].upper(), "recall must be EXPLAIN ANALYZE"
        assert "BUFFERS" in x["explain_mode"].upper(), "recall must include BUFFERS"
print("SCHEMA-OK")
PY
)"
  assert_contains "$schema_out" "SCHEMA-OK" "meta.json passes schema validation"
else
  no "meta.json passes schema validation"
  no "meta.json present for schema check"
fi

# meta.json must record the upsert query as plan-only too.
if [ -f "$META" ]; then
  up_out="$(python3 - "$META" <<'PY'
import json, sys
with open(sys.argv[1]) as f:
    m = json.load(f)
kinds = {q["kind"] for q in m["queries"]}
print("HAS-UPSERT" if "upsert" in kinds else "NO-UPSERT")
PY
)"
  assert_contains "$up_out" "HAS-UPSERT" "meta.json includes an upsert (plan-only) query"
fi

# ===========================================================================
# 4. safety: snapshot must never emit a write statement to psql for upsert.
#    The generated upsert plan call must be wrapped in EXPLAIN (no ANALYZE),
#    so the recorded SQL begins with EXPLAIN.
# ===========================================================================
if [ -f "$META" ]; then
  sqls_out="$(python3 - "$META" <<'PY'
import json, sys
with open(sys.argv[1]) as f:
    m = json.load(f)
bad = []
for q in m["queries"]:
    explain = q["explain_mode"].upper()
    if q["kind"] == "upsert" and "ANALYZE" in explain:
        bad.append(q["name"])
print("WRITE-SAFE" if not bad else "UNSAFE:" + ",".join(bad))
PY
)"
  assert_contains "$sqls_out" "WRITE-SAFE" "no upsert query runs under ANALYZE (no DB write)"
fi

# ===========================================================================
# 5. (review #1) meta.json scope_key must match the app's real Scope.Key()
#    format: ^(user|room):: with a double colon, not "room:user" or piped.
# ===========================================================================
if [ -f "$META" ]; then
  scope_out="$(python3 - "$META" <<'PY'
import json, re, sys
with open(sys.argv[1]) as f:
    m = json.load(f)
pat = re.compile(r"^(user|room)::")
bad = []
for q in m["queries"]:
    sk = q.get("params", {}).get("scope_key")
    if sk is None:
        continue
    if not pat.match(sk):
        bad.append(f"{q['name']}={sk!r}")
    if "|" in sk:
        bad.append(f"{q['name']} has pipe: {sk!r}")
print("SCOPE-OK" if not bad else "SCOPE-BAD:" + ";".join(bad))
PY
)"
  assert_contains "$scope_out" "SCOPE-OK" "(review#1) meta scope_key matches ^(user|room):: app format"
fi

# ===========================================================================
# 6. (review #2) diff signature must catch a predicate swap (title->body)
#    inside the SAME node + SAME index. Currently passes as unchanged (RED).
# ===========================================================================
cat >"$PLAN_DIR/recall_pred_title.txt" <<'EOF'
 Limit  (cost=120.45..120.50 rows=5 width=812) (actual time=2.310..2.314 rows=5 loops=1)
   ->  Bitmap Heap Scan on memories  (cost=44.10..119.80 rows=18 width=812) (actual time=1.900..2.100 rows=9 loops=1)
         Recheck Cond: (scope_key = 'room::demo-room'::text)
         ->  Bitmap Index Scan on idx_memories_scope_room_updated  (cost=0.00..44.05 rows=18 width=0) (actual time=1.500..1.500 rows=9 loops=1)
               Index Cond: ((COALESCE(title, ''::text)) %% 'kimchi'::text)
 Execution Time: 2.380 ms
EOF
cat >"$PLAN_DIR/recall_pred_body.txt" <<'EOF'
 Limit  (cost=120.45..120.50 rows=5 width=812) (actual time=2.310..2.314 rows=5 loops=1)
   ->  Bitmap Heap Scan on memories  (cost=44.10..119.80 rows=18 width=812) (actual time=1.900..2.100 rows=9 loops=1)
         Recheck Cond: (scope_key = 'room::demo-room'::text)
         ->  Bitmap Index Scan on idx_memories_scope_room_updated  (cost=0.00..44.05 rows=18 width=0) (actual time=1.500..1.500 rows=9 loops=1)
               Index Cond: ((COALESCE(body, ''::text)) %% 'kimchi'::text)
 Execution Time: 2.380 ms
EOF
PRA="$WORK/pred/a"; PRB="$WORK/pred/b"; mkdir -p "$PRA" "$PRB"
run normalize "$PLAN_DIR/recall_pred_title.txt" >"$PRA/recall_short.plan.normalized.txt"
run normalize "$PLAN_DIR/recall_pred_body.txt"  >"$PRB/recall_short.plan.normalized.txt"
pred_out="$(run diff "$PRA" "$PRB" 2>&1 || true)"
assert_contains "$pred_out" "recall_short: CHANGED" "(review#2) diff catches Index Cond predicate swap title->body"
if run diff "$PRA" "$PRB" >/dev/null 2>&1; then
  no "(review#2) diff exits non-zero on predicate swap"
else
  ok "(review#2) diff exits non-zero on predicate swap"
fi

# ===========================================================================
# 7. (review #3) missing / empty dir must be a hard error (exit >= 2),
#    not a false "no structural change".
# ===========================================================================
set +e
run diff "$WORK/does-not-exist-a" "$WORK/does-not-exist-b" >/dev/null 2>&1
rc_missing=$?
mkdir -p "$WORK/empty-a" "$WORK/empty-b"
run diff "$WORK/empty-a" "$WORK/empty-b" >/dev/null 2>&1
rc_empty=$?
set -e
if [ "$rc_missing" -ge 2 ]; then ok "(review#3) diff on nonexistent dir exits >= 2 (got $rc_missing)"; else no "(review#3) diff on nonexistent dir exits >= 2 (got $rc_missing)"; fi
if [ "$rc_empty" -ge 2 ]; then ok "(review#3) diff on empty dir exits >= 2 (got $rc_empty)"; else no "(review#3) diff on empty dir exits >= 2 (got $rc_empty)"; fi

# ===========================================================================
# 8. (review #4) timeouts: assembled SQL carries a session statement_timeout,
#    and the docker exec path is wrapped by timeout(1). Verify via argv dump.
# ===========================================================================
ARGV_DUMP="$WORK/argv.log"
: >"$ARGV_DUMP"
FAKE_PLAN_FILE="$PLAN_DIR/recall_index.txt" FAKE_ARGV_DUMP="$ARGV_DUMP" \
  run snapshot \
    --psql-cmd "$FAKE_PSQL" \
    --artifacts-dir "$WORK/snap-to" \
    --date 2026-06-04 >/dev/null 2>&1 || true
argv_text="$(cat "$ARGV_DUMP" 2>/dev/null || true)"
assert_contains "$argv_text" "statement_timeout" "(review#4) assembled SQL includes SET statement_timeout"
# meta.json records the statement_timeout that was applied.
META2="$WORK/snap-to/2026-06-04/meta.json"
if [ -f "$META2" ]; then
  to_out="$(python3 - "$META2" <<'PY'
import json, sys
with open(sys.argv[1]) as f:
    m = json.load(f)
ss = m.get("session_settings", {})
print("TO-OK" if "statement_timeout" in ss else "TO-MISSING")
PY
)"
  assert_contains "$to_out" "TO-OK" "(review#4) meta.json session_settings records statement_timeout"
else
  no "(review#4) meta.json session_settings records statement_timeout"
fi
# The docker exec path (no --psql-cmd) must wrap psql in timeout(1).
# We assert the assembled real argv starts with the timeout binary by asking the
# script to print its plan via a dry-run hook.
dryrun_out="$(run print-argv 2>&1 || true)"
assert_contains "$dryrun_out" "timeout" "(review#4) docker exec path wraps psql in timeout(1)"

# ===========================================================================
# 9. (review #5) generated plain plan text must NOT start with the SET echo.
#    fake-psql prepends a 'SET' line to mimic real psql; the script must strip it.
# ===========================================================================
cat >"$PLAN_DIR/recall_with_set_echo.txt" <<'EOF'
SET
 Limit  (cost=120.45..120.50 rows=5 width=812) (actual time=2.310..2.314 rows=5 loops=1)
   ->  Seq Scan on memories  (cost=0.00..3.38 rows=1 width=812) (actual time=0.032..0.034 rows=0 loops=1)
         Filter: (scope_key = 'room::demo-room'::text)
 Execution Time: 2.380 ms
EOF
SETART="$WORK/snap-set"
FAKE_PLAN_FILE="$PLAN_DIR/recall_with_set_echo.txt" \
  run snapshot \
    --psql-cmd "$FAKE_PSQL" \
    --artifacts-dir "$SETART" \
    --date 2026-06-05 >/dev/null 2>&1 || true
SETDAY="$SETART/2026-06-05"
clean=1
for f in "$SETDAY"/*.plan.txt "$SETDAY"/*.plan.normalized.txt; do
  [ -f "$f" ] || continue
  first="$(head -1 "$f")"
  if [ "$first" = "SET" ]; then
    clean=0
    printf '       %s starts with SET\n' "$(basename "$f")"
  fi
done
if [ "$clean" -eq 1 ]; then ok "(review#5) plan files do not start with SET echo"; else no "(review#5) plan files do not start with SET echo"; fi

echo
printf 'PASS=%d FAIL=%d\n' "$pass" "$fail"
[ "$fail" -eq 0 ]
