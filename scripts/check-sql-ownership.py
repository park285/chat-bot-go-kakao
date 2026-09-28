#!/usr/bin/env python3
from __future__ import annotations

import re
import sys
from dataclasses import dataclass
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
EXCLUDED_DIRS = {
    ".git",
    ".tmp",
    ".tools",
    ".worktrees",
    "artifacts",
    "dist",
    "build",
    "node_modules",
    "target",
    "vendor",
    "docs",
    "fixtures",
    "testdata",
    "dbtest",
}
SQL_KEYWORD_RE = re.compile(
    r"\b("
    r"SELECT\s|INSERT\s+(?:INTO\s+)?|UPDATE\s|DELETE\s+FROM|"
    r"WITH\s+[A-Za-z_][A-Za-z0-9_]*\s+AS|ON\s+CONFLICT|"
    r"CREATE\s+(?:TABLE|INDEX|ROLE|EXTENSION|SCHEMA|DATABASE)|ALTER\s+(?:TABLE|ROLE)|"
    r"DROP\s+(?:TABLE|INDEX|SCHEMA|DATABASE)?|TRUNCATE\b|GRANT\s|REVOKE\s|"
    r"set_config\s*\(|pg_try_advisory_lock\s*\(|pg_advisory_unlock\s*\(|pg_advisory_lock\s*\("
    r")"
)
DDL_RE = re.compile(
    r"\b("
    r"CREATE\s+(?:TABLE|INDEX|ROLE|EXTENSION|SCHEMA|DATABASE)|ALTER\s+(?:TABLE|ROLE)|"
    r"DROP\s+(?:TABLE|INDEX|SCHEMA|DATABASE)?|TRUNCATE\b|GRANT\s|REVOKE\s"
    r")\b",
    re.IGNORECASE,
)
SQL_WILDCARD_PATTERNS = (
    ("COUNT wildcard aggregate", re.compile(r"\bCOUNT\s*\(\s*\*\s*\)", re.IGNORECASE)),
)
SELECT_RE = re.compile(r"\bSELECT\b", re.IGNORECASE)
RUNTIME_SCHEMA_API_RE = re.compile(
    r"func\s+(?:\([^)]+\)\s+)?[A-Z][A-Za-z0-9_]*\s*"
    r"\([^)]*context\.Context[^)]*\*(?:sql\.DB|pgxpool\.Pool)[^)]*\)\s*error\s*\{",
    re.MULTILINE | re.DOTALL,
)


@dataclass(frozen=True)
class Finding:
    path: Path
    line: int
    reason: str
    excerpt: str


def rel(path: Path) -> str:
    return path.relative_to(ROOT).as_posix()


def line_number(source: str, offset: int) -> int:
    return source.count("\n", 0, offset) + 1


def iter_go_literals(source: str):
    i = 0
    n = len(source)
    in_line_comment = False
    in_block_comment = False
    while i < n:
        ch = source[i]
        if in_line_comment:
            if ch == "\n":
                in_line_comment = False
            i += 1
            continue
        if in_block_comment:
            if ch == "*" and i + 1 < n and source[i + 1] == "/":
                in_block_comment = False
                i += 2
                continue
            i += 1
            continue
        if ch == "/" and i + 1 < n and source[i + 1] == "/":
            in_line_comment = True
            i += 2
            continue
        if ch == "/" and i + 1 < n and source[i + 1] == "*":
            in_block_comment = True
            i += 2
            continue
        if ch == "`":
            start = i
            i += 1
            end = source.find("`", i)
            if end < 0:
                break
            yield start, source[i:end]
            i = end + 1
            continue
        if ch == '"':
            start = i
            i += 1
            value: list[str] = []
            while i < n:
                if source[i] == "\\":
                    value.append(source[i : i + 2])
                    i += 2
                    continue
                if source[i] == '"':
                    break
                value.append(source[i])
                i += 1
            yield start, "".join(value)
            i += 1
            continue
        i += 1


def should_skip_dir(path: Path) -> bool:
    return any(part in EXCLUDED_DIRS for part in path.relative_to(ROOT).parts)


def source_files() -> list[Path]:
    result: list[Path] = []
    for path in ROOT.rglob("*"):
        if not path.is_file() or should_skip_dir(path.parent):
            continue
        if path.suffix != ".go":
            continue
        if path.name.endswith("_test.go"):
            continue
        result.append(path)
    return result


def sql_asset_files() -> list[Path]:
    return [
        path
        for path in ROOT.rglob("*")
        if path.is_file()
        and path.suffix in {".sql", ".tpl"}
        and not should_skip_dir(path.parent)
        and (path.name.endswith(".sql") or path.name.endswith(".sql.tpl"))
    ]


def allowed_sql_asset(path: Path) -> bool:
    parts = path.relative_to(ROOT).parts
    if "queries" in parts:
        return True
    if parts[:2] in {("scripts", "migrations"), ("scripts", "init-db")}:
        return True
    if parts[:3] == ("scripts", "db", "maintenance"):
        return True
    return False


def migration_command_asset(path: Path) -> bool:
    return rel(path).startswith("cmd/db-migrate/queries/")


def excerpt(value: str) -> str:
    return " ".join(value.strip().split())[:140]


def keyword_at(sql: str, offset: int, keyword: str) -> bool:
    end = offset + len(keyword)
    return (
        sql[offset:end].upper() == keyword
        and (offset == 0 or not (sql[offset - 1].isalnum() or sql[offset - 1] == "_"))
        and (end >= len(sql) or not (sql[end].isalnum() or sql[end] == "_"))
    )


def skip_space_and_comments(sql: str, offset: int) -> int:
    n = len(sql)
    while offset < n:
        if sql[offset].isspace():
            offset += 1
            continue
        if sql.startswith("--", offset):
            newline = sql.find("\n", offset + 2)
            if newline < 0:
                return n
            offset = newline + 1
            continue
        if sql.startswith("/*", offset):
            end = sql.find("*/", offset + 2)
            if end < 0:
                return n
            offset = end + 2
            continue
        break
    return offset


def skip_balanced_parentheses(sql: str, offset: int) -> int:
    if offset >= len(sql) or sql[offset] != "(":
        return offset
    depth = 0
    i = offset
    quote: str | None = None
    while i < len(sql):
        ch = sql[i]
        if quote:
            if ch == quote:
                quote = None
            elif ch == "\\" and quote in {"'", '"'}:
                i += 1
            i += 1
            continue
        if ch in {"'", '"'}:
            quote = ch
        elif ch == "(":
            depth += 1
        elif ch == ")":
            depth -= 1
            if depth == 0:
                return i + 1
        i += 1
    return i


def select_projection_start(sql: str, offset: int) -> int:
    i = skip_space_and_comments(sql, offset)
    if keyword_at(sql, i, "ALL"):
        return skip_space_and_comments(sql, i + len("ALL"))
    if not keyword_at(sql, i, "DISTINCT"):
        return i
    i = skip_space_and_comments(sql, i + len("DISTINCT"))
    if keyword_at(sql, i, "ON"):
        i = skip_space_and_comments(sql, i + len("ON"))
        i = skip_space_and_comments(sql, skip_balanced_parentheses(sql, i))
    return i


def iter_select_wildcard_offsets(sql: str):
    for select in SELECT_RE.finditer(sql):
        i = select_projection_start(sql, select.end())
        depth = 0
        quote: str | None = None
        line_comment = False
        block_comment = False
        last_top_level_significant: str | None = None
        while i < len(sql):
            ch = sql[i]
            if line_comment:
                if ch == "\n":
                    line_comment = False
                i += 1
                continue
            if block_comment:
                if sql.startswith("*/", i):
                    block_comment = False
                    i += 2
                    continue
                i += 1
                continue
            if quote:
                if ch == quote:
                    quote = None
                elif ch == "\\" and quote in {"'", '"'}:
                    i += 1
                i += 1
                continue
            if sql.startswith("--", i):
                line_comment = True
                i += 2
                continue
            if sql.startswith("/*", i):
                block_comment = True
                i += 2
                continue
            if ch in {"'", '"'}:
                quote = ch
                i += 1
                continue
            if depth == 0 and keyword_at(sql, i, "FROM"):
                break
            if ch == "(":
                depth += 1
            elif ch == ")" and depth > 0:
                depth -= 1
            elif depth == 0 and ch == "*":
                if last_top_level_significant in {None, ",", "."}:
                    yield i
            if depth == 0 and not ch.isspace():
                last_top_level_significant = ch
            i += 1


def check_sql_wildcards(path: Path, base_line: int, sql: str) -> list[Finding]:
    findings: list[Finding] = []
    for offset in iter_select_wildcard_offsets(sql):
        findings.append(
            Finding(
                path=path,
                line=base_line + line_number(sql, offset) - 1,
                reason="SELECT wildcard projection is not allowed; name the required column(s)",
                excerpt=excerpt(sql[max(0, offset - 80) : offset + 80]),
            )
        )
    for reason, pattern in SQL_WILDCARD_PATTERNS:
        for match in pattern.finditer(sql):
            findings.append(
                Finding(
                    path=path,
                    line=base_line + line_number(sql, match.start()) - 1,
                    reason=f"{reason} is not allowed; name the required column(s)",
                    excerpt=excerpt(sql[max(0, match.start() - 80) : match.end() + 80]),
                )
            )
    return findings


def check_source_literals() -> list[Finding]:
    findings: list[Finding] = []
    for path in source_files():
        source = path.read_text(encoding="utf-8")
        for start, value in iter_go_literals(source):
            match = SQL_KEYWORD_RE.search(value)
            if match:
                base_line = line_number(source, start)
                findings.append(
                    Finding(
                        path=path,
                        line=base_line,
                        reason=f"SQL string literal contains {match.group(1).strip()}",
                        excerpt=excerpt(value),
                    )
                )
                findings.extend(check_sql_wildcards(path, base_line, value))
    return findings


# generic webhook inbox 행의 상태 전이는 shared-go irisdurable/pgstore가 소유한다. 이 저장소의 런타임
# query 자산은 그 테이블을 읽을 수는 있지만 쓰지 않는다. schema 한정·따옴표 이름과 ONLY, MERGE도 쓰기로 본다.
SHARED_OWNED_WRITE_RE = re.compile(
    r"(?is)\b(?:INSERT\s+INTO|UPDATE|DELETE\s+FROM|MERGE\s+INTO)\s+(?:ONLY\s+)?"
    r"(?:\"?public\"?\s*\.\s*)?\"?(?:iris_webhook_inbox|webhook_inbox)\b"
)


def strip_sql_comments(sql: str) -> str:
    """`--`와 중첩 가능한 `/* */` 주석을 공백으로 바꾼다. 개행과 '...'/"..." 리터럴 내부는 보존한다."""
    out: list[str] = []
    i = 0
    n = len(sql)
    while i < n:
        ch = sql[i]
        if ch in {"'", '"'}:
            end = sql.find(ch, i + 1)
            end = n if end < 0 else end + 1
            out.append(sql[i:end])
            i = end
            continue
        if sql.startswith("--", i):
            end = sql.find("\n", i)
            end = n if end < 0 else end
            out.append(" " * (end - i))
            i = end
            continue
        if sql.startswith("/*", i):
            depth = 0
            start = i
            while i < n:
                if sql.startswith("/*", i):
                    depth += 1
                    i += 2
                elif sql.startswith("*/", i):
                    depth -= 1
                    i += 2
                    if depth == 0:
                        break
                else:
                    i += 1
            out.append("".join("\n" if c == "\n" else " " for c in sql[start:i]))
            continue
        out.append(ch)
        i += 1
    return "".join(out)


def check_sql_asset_locations() -> list[Finding]:
    findings: list[Finding] = []
    for path in sql_asset_files():
        text = path.read_text(encoding="utf-8")
        findings.extend(check_sql_wildcards(path, 1, text))
        if not allowed_sql_asset(path):
            findings.append(Finding(path, 1, "SQL asset is outside allowed locations", ""))
            continue
        if "queries" in path.relative_to(ROOT).parts:
            code = strip_sql_comments(text)
            for match in SHARED_OWNED_WRITE_RE.finditer(code):
                findings.append(
                    Finding(
                        path,
                        line_number(code, match.start()),
                        "runtime query asset writes a shared-go pgstore-owned table",
                        excerpt(match.group(0)),
                    )
                )
        if "queries" in path.relative_to(ROOT).parts and DDL_RE.search(text) and not migration_command_asset(path):
            findings.append(Finding(path, 1, "runtime query asset contains DDL/operator SQL", excerpt(text)))
    return findings


def migration_boundary(path: Path) -> bool:
    relative = path.relative_to(ROOT).parts
    return relative[:2] == ("cmd", "db-migrate") or relative[:3] == ("internal", "storage", "dbmigrate")


def check_runtime_schema_bootstrap_apis() -> list[Finding]:
    findings: list[Finding] = []
    for path in source_files():
        if migration_boundary(path):
            continue
        source = path.read_text(encoding="utf-8")
        for match in RUNTIME_SCHEMA_API_RE.finditer(source):
            findings.append(
                Finding(
                    path,
                    line_number(source, match.start()),
                    "runtime package exposes DB-handle schema bootstrap API",
                    excerpt(match.group(0)),
                )
            )
    return findings


def main() -> int:
    findings = check_source_literals() + check_sql_asset_locations() + check_runtime_schema_bootstrap_apis()
    if not findings:
        print("SQL ownership check passed")
        return 0
    print("SQL ownership violations:", file=sys.stderr)
    for finding in findings:
        print(
            f"{rel(finding.path)}:{finding.line}: {finding.reason}: {finding.excerpt}",
            file=sys.stderr,
        )
    return 1


if __name__ == "__main__":
    raise SystemExit(main())
