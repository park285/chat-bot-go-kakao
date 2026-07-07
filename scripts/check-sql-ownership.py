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
RUNTIME_SCHEMA_API_RE = re.compile(
    r"func\s+(?:\([^)]+\)\s+)?[A-Z][A-Za-z0-9_]*\s*"
    r"\([^)]*context\.Context[^)]*\*(?:sql\.DB|pgxpool\.Pool)[^)]*\)\s*error\s*\{",
    re.MULTILINE | re.DOTALL,
)
RETIRED_RUNTIME_SCHEMA_LITERAL_RE = re.compile(
    r"\b(?:DATABASE[_A-Z]*BOOTSTRAP|BOOTSTRAP[_A-Z]*DATABASE|runtime DB bootstrap|runtime DB schema migration)\b",
    re.IGNORECASE,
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


def check_source_literals() -> list[Finding]:
    findings: list[Finding] = []
    for path in source_files():
        source = path.read_text(encoding="utf-8")
        for start, value in iter_go_literals(source):
            match = SQL_KEYWORD_RE.search(value)
            if match:
                findings.append(
                    Finding(
                        path=path,
                        line=line_number(source, start),
                        reason=f"SQL string literal contains {match.group(1).strip()}",
                        excerpt=excerpt(value),
                    )
                )
            retired = RETIRED_RUNTIME_SCHEMA_LITERAL_RE.search(value)
            if retired:
                findings.append(
                    Finding(
                        path=path,
                        line=line_number(source, start),
                        reason="retired runtime schema bootstrap config literal",
                        excerpt=excerpt(value),
                    )
                )
    return findings


def check_sql_asset_locations() -> list[Finding]:
    findings: list[Finding] = []
    for path in sql_asset_files():
        text = path.read_text(encoding="utf-8")
        if not allowed_sql_asset(path):
            findings.append(Finding(path, 1, "SQL asset is outside allowed locations", ""))
            continue
        if "queries" in path.relative_to(ROOT).parts and DDL_RE.search(text) and not migration_command_asset(path):
            findings.append(Finding(path, 1, "runtime query asset contains DDL/operator SQL", excerpt(text)))
    return findings


def migration_boundary(path: Path) -> bool:
    relative = path.relative_to(ROOT).parts
    return relative[:2] == ("cmd", "db-migrate") or relative[:2] == ("internal", "dbmigrate")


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
