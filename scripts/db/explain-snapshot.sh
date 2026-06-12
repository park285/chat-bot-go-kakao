#!/usr/bin/env bash
set -euo pipefail

# explain-snapshot.sh — capture and diff EXPLAIN plans for chat-bot-go-kakao
# agentmemory hot queries (recall + upsert).
#
# Subcommands:
#   snapshot   Run EXPLAIN against the live chatbotgo postgres and store plans.
#   normalize  Strip non-deterministic figures from a plan file (structure only).
#   diff       Compare two date dirs of normalized plans and report structure changes.
#
# Hard safety boundary: recall plans run EXPLAIN (ANALYZE, BUFFERS) — these are
# SELECT-family reads. The upsert plan runs EXPLAIN (FORMAT TEXT) only, never
# ANALYZE, so no INSERT/UPDATE is ever executed. No other DML/DDL is emitted.

python3 - "$@" <<'PY'
import argparse
import json
import os
import re
import subprocess
import sys
from datetime import datetime, timezone
from pathlib import Path

DEFAULT_CONTAINER = "chat-bot-go-kakao-postgres-1"
DEFAULT_DB = "chatbot"
DEFAULT_USER = "postgres"
SIMILARITY_THRESHOLD = "0.1"
DEFAULT_STATEMENT_TIMEOUT_MS = int(os.environ.get("EXPLAIN_STATEMENT_TIMEOUT_MS", "30000"))
DEFAULT_DOCKER_TIMEOUT_S = int(os.environ.get("EXPLAIN_DOCKER_TIMEOUT_S", "60"))

# Representative scope. recallCandidates filters by scope_key = $1; this constant
# scope keeps the plan reproducible. The format mirrors agentmemory Scope.Key()
# (types.go) — "user::<id>" when a user is set, else "room::<id>", double colon,
# mutually exclusive. Trigram recall requires >= 2 runes (store.go
# shouldUseTrigramRecall), so both representative queries are >= 2 chars.
SCOPE_KEY = "room::demo-room"
SHORT_QUERY = "kimchi"
LONG_QUERY = (
    "could you remind me what the user said earlier about their favorite "
    "korean dishes and travel plans for next spring"
)
RECALL_LIMIT = 25  # limit(5) * recallCandidateMultiplier(5) in store.go


def esc_like(s: str) -> str:
    return s.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_")


def sql_lit(s: str) -> str:
    return "'" + s.replace("'", "''") + "'"


# Recall trigram SQL — mirrors store.go recallCandidates matchSQL. Parameters are
# inlined as literals (psql one-shot has no bind params) but the shape, GREATEST
# ranking, ILIKE document branch and per-column % membership are identical.
MEMORY_COLUMNS = (
    "id, scope_key, room_id, user_id, thread_id, title, summary, body, "
    "tags, importance, source_kind, created_at, updated_at"
)
SEARCH_DOC = "coalesce(title, '') || E'\\n' || coalesce(summary, '') || E'\\n' || coalesce(body, '')"


def recall_sql(query: str) -> str:
    raw = sql_lit(query)
    escaped = sql_lit(esc_like(query))
    scope = sql_lit(SCOPE_KEY)
    return f"""SELECT {MEMORY_COLUMNS},
    GREATEST(
        similarity(coalesce(title, ''), {raw}),
        similarity(coalesce(summary, ''), {raw}),
        similarity(coalesce(body, ''), {raw})
    ) AS sim
FROM memories
WHERE scope_key = {scope}
    AND (
        ({SEARCH_DOC}) ILIKE '%' || {escaped} || '%' ESCAPE E'\\\\'
        OR coalesce(title, '') % {raw}
        OR coalesce(summary, '') % {raw}
        OR coalesce(body, '') % {raw}
    )
ORDER BY sim DESC, updated_at DESC
LIMIT {RECALL_LIMIT}"""


# Upsert SQL — mirrors store.go upsertMemorySQL. EXPLAIN (no ANALYZE) needs bind
# values to plan, so a representative VALUES row is inlined. Never executed.
def upsert_sql() -> str:
    return """INSERT INTO memories (id, scope_key, room_id, user_id, thread_id, title, summary, body, tags, importance, source_kind, created_at, updated_at)
VALUES ('explain-probe-id', 'room::demo-room', 'demo-room', '', '', 'probe title', 'probe summary', 'probe body', '[]'::jsonb, 0, 'probe', now(), now())
ON CONFLICT (id) DO UPDATE SET
    scope_key   = EXCLUDED.scope_key,
    room_id     = EXCLUDED.room_id,
    user_id     = EXCLUDED.user_id,
    thread_id   = EXCLUDED.thread_id,
    title       = EXCLUDED.title,
    summary     = EXCLUDED.summary,
    body        = EXCLUDED.body,
    tags        = EXCLUDED.tags,
    importance  = EXCLUDED.importance,
    source_kind = EXCLUDED.source_kind,
    updated_at  = EXCLUDED.updated_at"""


def query_set():
    return [
        {
            "name": "recall_short",
            "kind": "recall",
            "explain_mode": "EXPLAIN (ANALYZE, BUFFERS, FORMAT TEXT)",
            "params": {"query": SHORT_QUERY, "scope_key": SCOPE_KEY, "limit": RECALL_LIMIT},
            "sql": recall_sql(SHORT_QUERY),
        },
        {
            "name": "recall_long",
            "kind": "recall",
            "explain_mode": "EXPLAIN (ANALYZE, BUFFERS, FORMAT TEXT)",
            "params": {"query": LONG_QUERY, "scope_key": SCOPE_KEY, "limit": RECALL_LIMIT},
            "sql": recall_sql(LONG_QUERY),
        },
        {
            "name": "upsert",
            "kind": "upsert",
            "explain_mode": "EXPLAIN (FORMAT TEXT)",
            "params": {"id": "explain-probe-id", "scope_key": SCOPE_KEY},
            "sql": upsert_sql(),
        },
    ]


# ---------------------------------------------------------------------------
# Normalization: strip every non-deterministic figure (cost/time/rows/loops/
# buffers/memory/blocks/width) while keeping node types, table names, index
# names, join methods, cond/key lines. Result is diffable across runs.
# ---------------------------------------------------------------------------
_SUBS = [
    (re.compile(r"\(cost=[^)]*\)"), "(cost=...)"),
    (re.compile(r"\(actual time=[^)]*\)"), "(actual=...)"),
    (re.compile(r"\(never executed\)"), "(actual=...)"),
    (re.compile(r"\brows=\d+\b"), "rows=N"),
    (re.compile(r"\bwidth=\d+\b"), "width=N"),
    (re.compile(r"\bloops=\d+\b"), "loops=N"),
    (re.compile(r"Buffers:.*$"), "Buffers: ..."),
    (re.compile(r"\bI/O Timings:.*$"), "I/O Timings: ..."),
    (re.compile(r"Memory:\s*\S+"), "Memory: ..."),
    (re.compile(r"Memory Usage:\s*\S+"), "Memory Usage: ..."),
    (re.compile(r"\bDisk:\s*\S+"), "Disk: ..."),
    (re.compile(r"Heap Blocks:.*$"), "Heap Blocks: ..."),
    (re.compile(r"Rows Removed by Filter:\s*\d+"), "Rows Removed by Filter: N"),
    (re.compile(r"\bexact=\d+\b"), "exact=N"),
    (re.compile(r"\blossy=\d+\b"), "lossy=N"),
    (re.compile(r"Planning Time:.*$"), "Planning Time: ..."),
    (re.compile(r"Execution Time:.*$"), "Execution Time: ..."),
    (re.compile(r"Workers (Planned|Launched):\s*\d+"), r"Workers \1: N"),
]


def normalize_text(text: str) -> str:
    out = []
    for line in text.splitlines():
        s = line.rstrip()
        for pat, repl in _SUBS:
            s = pat.sub(repl, s)
        # collapse any trailing runs of whitespace introduced by removals
        s = re.sub(r"[ \t]+$", "", s)
        if s.strip() == "":
            continue
        out.append(s)
    return "\n".join(out) + "\n"


# Structural signature: the ordered set of plan node kinds + the relations/
# indexes they touch. Used by diff to decide CHANGED vs unchanged.
_NODE_RE = re.compile(
    r"->\s+(?P<node>[\w/ ]*?(?:Scan|Sort|Join|Aggregate|Hash|Limit|Merge|"
    r"Gather|Nested Loop|Materialize|Unique|Append|Result|Memoize))"
    r"(?:\s+(?:on|using)\s+(?P<rel>\S+))?",
    re.IGNORECASE,
)
# Root-level node line. EXPLAIN renders every plan node as "<Node>  (cost=..." ,
# so requiring "(cost" (or "on <rel>") after the node name excludes attribute
# lines like "Sort Key:" / "Sort Method:" that merely start with a node word.
_TOP_RE = re.compile(
    r"^\s*(?P<node>Limit|Sort|Aggregate|Result|Unique|Insert|Update|Delete|"
    r"Merge|Gather|Append|Nested Loop|Hash Join|Merge Join|Seq Scan|"
    r"Index Scan|Index Only Scan|Bitmap Heap Scan|Bitmap Index Scan)"
    r"(?:\s+(?:on|using)\s+(?P<rel>\S+))?\s+\(cost"
)


# Predicate / key attribute lines that qualify a node. A change here (e.g. the
# Index Cond column swapping title->body, or a Filter gaining a clause) is a
# semantic plan change even when node type and relation are unchanged. Snapshot
# params are fixed constants, so these normalized literals are stable.
_PRED_RE = re.compile(
    r"^\s*(Index Cond|Recheck Cond|Filter|Sort Key|Hash Cond|Join Filter|"
    r"Merge Cond|Index Only Cond|One-Time Filter|Conflict Resolution|"
    r"Conflict Arbiter Indexes|Group Key|Presorted Key):\s*(.+)$"
)


def signature(norm_text: str):
    sig = []
    for line in norm_text.splitlines():
        m = _NODE_RE.search(line)
        if m:
            node = re.sub(r"\s+", " ", m.group("node")).strip()
            rel = m.group("rel") or ""
            sig.append(f"{node} {rel}".strip())
            continue
        t = _TOP_RE.match(line)
        if t:
            node = re.sub(r"\s+", " ", t.group("node")).strip()
            rel = t.group("rel") or ""
            sig.append(f"{node} {rel}".strip())
            continue
        p = _PRED_RE.match(line)
        if p:
            label = p.group(1)
            expr = re.sub(r"\s+", " ", p.group(2)).strip()
            sig.append(f"[{label}: {expr}]")
    return sig


# ---------------------------------------------------------------------------
# psql invocation
# ---------------------------------------------------------------------------
def session_prelude(args) -> str:
    # Session-scoped SETs applied before the explained statement. statement_timeout
    # bounds a pathological EXPLAIN ANALYZE; similarity_threshold matches the app.
    return (
        f"SET pg_trgm.similarity_threshold = {SIMILARITY_THRESHOLD}; "
        f"SET statement_timeout = {args.statement_timeout_ms}; "
    )


def build_psql_argv(args, sql: str, with_threshold: bool = True):
    body = (session_prelude(args) + sql) if with_threshold else sql
    if args.psql_cmd:
        # Injected command (tests / custom wrapper). Pass conn args then sql.
        import shlex

        base = shlex.split(args.psql_cmd)
        return base + ["-v", "ON_ERROR_STOP=1", "-At", "-c", body]
    # docker exec path: wrap psql in timeout(1) so a hung exec cannot occupy the
    # session indefinitely (statement_timeout covers the query; timeout(1) covers
    # the whole exec including connection setup).
    return [
        "timeout", str(args.docker_timeout_s),
        "docker", "exec", "-i", args.container,
        "psql", "-U", args.user, "-d", args.db,
        "-v", "ON_ERROR_STOP=1", "-At", "-c", body,
    ]


def _strip_set_echo(text: str) -> str:
    # psql -At echoes a bare "SET" line for each SET command in the prelude.
    # Drop leading SET lines so captured plan text starts at the first plan node.
    lines = text.splitlines()
    i = 0
    while i < len(lines) and lines[i].strip() == "SET":
        i += 1
    out = "\n".join(lines[i:])
    return out + "\n" if out and not out.endswith("\n") else out


def run_psql(args, sql: str, with_threshold: bool = True) -> str:
    argv = build_psql_argv(args, sql, with_threshold)
    res = subprocess.run(argv, capture_output=True, text=True)
    if res.returncode == 124:
        raise RuntimeError(f"psql timed out after {args.docker_timeout_s}s (timeout(1))")
    if res.returncode != 0:
        raise RuntimeError(
            f"psql failed (rc={res.returncode}): {res.stderr.strip() or res.stdout.strip()}"
        )
    return _strip_set_echo(res.stdout) if with_threshold else res.stdout


def pg_version(args) -> str:
    try:
        out = run_psql(args, "SELECT version()", with_threshold=False).strip()
        return out.splitlines()[0] if out else "unknown"
    except Exception as e:  # noqa: BLE001
        return f"unknown ({e})"


# ---------------------------------------------------------------------------
# Subcommands
# ---------------------------------------------------------------------------
def cmd_snapshot(args) -> int:
    date = args.date or datetime.now(timezone.utc).strftime("%Y-%m-%d")
    art_root = Path(args.artifacts_dir)
    day_dir = art_root / date
    day_dir.mkdir(parents=True, exist_ok=True)

    queries = query_set()
    pgv = pg_version(args)

    meta = {
        "generated_at": datetime.now(timezone.utc).isoformat(),
        "pg_version": pgv,
        "container": (args.psql_cmd or args.container),
        "database": args.db,
        "session_settings": {
            "pg_trgm.similarity_threshold": SIMILARITY_THRESHOLD,
            "statement_timeout": f"{args.statement_timeout_ms}ms",
        },
        "docker_exec_timeout_s": args.docker_timeout_s,
        "queries": [],
    }

    failures = []
    for q in queries:
        explained = f"{q['explain_mode']}\n{q['sql']}"
        try:
            plan = run_psql(args, explained)
        except Exception as e:  # noqa: BLE001
            failures.append((q["name"], str(e)))
            meta["queries"].append({
                "name": q["name"], "kind": q["kind"],
                "explain_mode": q["explain_mode"], "params": q["params"],
                "status": "error", "error": str(e),
            })
            continue

        plain = day_dir / f"{q['name']}.plan.txt"
        norm = day_dir / f"{q['name']}.plan.normalized.txt"
        plain.write_text(plan if plan.endswith("\n") else plan + "\n")
        norm.write_text(normalize_text(plan))

        meta["queries"].append({
            "name": q["name"], "kind": q["kind"],
            "explain_mode": q["explain_mode"], "params": q["params"],
            "status": "ok",
            "plan_file": plain.name,
            "normalized_file": norm.name,
        })

    (day_dir / "meta.json").write_text(json.dumps(meta, indent=2, ensure_ascii=False) + "\n")

    print(f"snapshot written: {day_dir}")
    for q in meta["queries"]:
        print(f"  - {q['name']} ({q['kind']}): {q['status']}")
    if failures:
        for name, err in failures:
            print(f"  ! {name}: {err}", file=sys.stderr)
        return 2
    return 0


def cmd_normalize(args) -> int:
    text = Path(args.file).read_text()
    sys.stdout.write(normalize_text(text))
    return 0


def cmd_diff(args) -> int:
    dir_a = Path(args.dir_a)
    dir_b = Path(args.dir_b)

    errs = []
    for label, d in (("dir_a", dir_a), ("dir_b", dir_b)):
        if not d.is_dir():
            errs.append(f"{label} is not a directory: {d}")
        elif not list(d.glob("*.plan.normalized.txt")):
            errs.append(f"{label} has no *.plan.normalized.txt files: {d}")
    if errs:
        for e in errs:
            print(f"error: {e}", file=sys.stderr)
        return 2

    files_a = {p.name: p for p in dir_a.glob("*.plan.normalized.txt")}
    files_b = {p.name: p for p in dir_b.glob("*.plan.normalized.txt")}

    names = sorted(set(files_a) | set(files_b))
    changed = False
    print(f"plan structure diff: {dir_a}  ->  {dir_b}")
    for name in names:
        q = name[: -len(".plan.normalized.txt")]
        if name not in files_a:
            print(f"  {q}: ADDED (new query)")
            changed = True
            continue
        if name not in files_b:
            print(f"  {q}: REMOVED (query gone)")
            changed = True
            continue
        sig_a = signature(files_a[name].read_text())
        sig_b = signature(files_b[name].read_text())
        if sig_a == sig_b:
            print(f"  {q}: unchanged ({len(sig_a)} nodes)")
            continue
        changed = True
        print(f"  {q}: CHANGED")
        only_a = [n for n in sig_a if n not in sig_b]
        only_b = [n for n in sig_b if n not in sig_a]
        for n in only_a:
            print(f"      - {n}")
        for n in only_b:
            print(f"      + {n}")
    if changed:
        print("result: structural change detected")
        return 1
    print("result: no structural change")
    return 0


def cmd_print_argv(args) -> int:
    # Dry-run: print the real docker-exec psql argv (no --psql-cmd) so tests can
    # assert the timeout(1) wrapper and SET prelude without touching the DB.
    argv = build_psql_argv(args, "SELECT 1", with_threshold=True)
    for a in argv:
        print(a)
    return 0


def _add_conn_args(parser):
    parser.add_argument("--container", default=DEFAULT_CONTAINER)
    parser.add_argument("--db", default=DEFAULT_DB)
    parser.add_argument("--user", default=DEFAULT_USER)
    parser.add_argument("--psql-cmd", default=None, help="override psql invocation (test hook)")
    parser.add_argument("--statement-timeout-ms", type=int, default=DEFAULT_STATEMENT_TIMEOUT_MS)
    parser.add_argument("--docker-timeout-s", type=int, default=DEFAULT_DOCKER_TIMEOUT_S)


def main() -> int:
    p = argparse.ArgumentParser(prog="explain-snapshot.sh")
    sub = p.add_subparsers(dest="cmd", required=True)

    ps = sub.add_parser("snapshot", help="run EXPLAIN and store plan artifacts")
    _add_conn_args(ps)
    ps.add_argument("--artifacts-dir", default="artifacts/perf/db-explain")
    ps.add_argument("--date", default=None)
    ps.set_defaults(func=cmd_snapshot)

    pn = sub.add_parser("normalize", help="normalize a plan file to stdout")
    pn.add_argument("file")
    pn.set_defaults(func=cmd_normalize)

    pd = sub.add_parser("diff", help="diff two date dirs of normalized plans")
    pd.add_argument("dir_a")
    pd.add_argument("dir_b")
    pd.set_defaults(func=cmd_diff)

    pp = sub.add_parser("print-argv", help="print docker-exec psql argv (dry run)")
    _add_conn_args(pp)
    pp.set_defaults(func=cmd_print_argv)

    args = p.parse_args()
    return args.func(args)


sys.exit(main())
PY
