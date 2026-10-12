#!/usr/bin/env python3
from __future__ import annotations

import argparse
import re
import sys
from dataclasses import dataclass
from pathlib import Path

EXCLUDED_DIRS = {
    ".git",
    ".tmp",
    ".tools",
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

MIGRATION_NAME_RE = re.compile(r"^(\d{4})_.+\.sql$")

IDEMPOTENCY_TOKENS = (
    re.compile(r"\bIF\s+NOT\s+EXISTS\b", re.IGNORECASE),
    re.compile(r"\bIF\s+EXISTS\b", re.IGNORECASE),
    re.compile(r"\bON\s+CONFLICT\b", re.IGNORECASE),
    re.compile(r"\bVALIDATE\s+CONSTRAINT\b", re.IGNORECASE),
)
# REVOKE 자체는 재실행 가능하지만, 섞인 비멱등 DDL까지 면제하지 않는다.
REVOKE_ONLY_RE = re.compile(r"(?:\s*REVOKE\b[^;]+;)+\s*", re.IGNORECASE)

SET_NOT_NULL_RE = re.compile(r"\bSET\s+NOT\s+NULL\b", re.IGNORECASE)
VALIDATE_CONSTRAINT_RE = re.compile(r"\bVALIDATE\s+CONSTRAINT\b", re.IGNORECASE)
ALTER_TABLE_RE = re.compile(
    r"\bALTER\s+TABLE\s+(?:IF\s+EXISTS\s+)?(?:ONLY\s+)?"
    r'((?:"[^"]+"|[A-Za-z0-9_]+)(?:\.(?:"[^"]+"|[A-Za-z0-9_]+))?)',
    re.IGNORECASE,
)
DDL_STMT_RE = re.compile(
    r"(?:\A|;)\s*(CREATE|ALTER|DROP|TRUNCATE|GRANT|REVOKE|COMMENT\s+ON|DO)\b",
    re.IGNORECASE,
)

DOLLAR_OPEN_RE = re.compile(r"\$[A-Za-z0-9_]*\$")


@dataclass(frozen=True)
class Finding:
    path: Path
    line: int
    reason: str
    excerpt: str


def line_number(text: str, offset: int) -> int:
    return text.count("\n", 0, offset) + 1


def excerpt(value: str) -> str:
    return " ".join(value.strip().split())[:140]


def mask_sql(text: str) -> str:
    out: list[str] = []
    i = 0
    n = len(text)
    while i < n:
        ch = text[i]
        if ch == "$":
            m = DOLLAR_OPEN_RE.match(text, i)
            if m:
                tag = m.group(0)
                end = text.find(tag, m.end())
                if end < 0:
                    out.append(text[i:])
                    break
                out.append(tag)
                out.append(mask_sql(text[m.end() : end]))
                out.append(tag)
                i = end + len(tag)
                continue
        if ch == "-" and i + 1 < n and text[i + 1] == "-":
            while i < n and text[i] != "\n":
                out.append(" ")
                i += 1
            continue
        if ch == "/" and i + 1 < n and text[i + 1] == "*":
            out.append("  ")
            i += 2
            while i < n and not (text[i] == "*" and i + 1 < n and text[i + 1] == "/"):
                out.append("\n" if text[i] == "\n" else " ")
                i += 1
            if i < n:
                out.append("  ")
                i += 2
            continue
        if ch == "'":
            out.append(" ")
            i += 1
            while i < n:
                if text[i] == "'":
                    if i + 1 < n and text[i + 1] == "'":
                        out.append("  ")
                        i += 2
                        continue
                    out.append(" ")
                    i += 1
                    break
                out.append("\n" if text[i] == "\n" else " ")
                i += 1
            continue
        out.append(ch)
        i += 1
    return "".join(out)


def normalize_table(name: str) -> str:
    return name.split(".")[-1].strip('"').lower()


def migration_files(root: Path) -> list[Path]:
    migrations_dir = root / "scripts" / "migrations"
    if not migrations_dir.is_dir():
        return []
    return sorted(migrations_dir.glob("*.sql"))


def query_asset_files(root: Path) -> list[Path]:
    result: list[Path] = []
    for directory, dirs, files in root.walk():
        dirs[:] = [name for name in dirs if name not in EXCLUDED_DIRS]
        if directory.name != "queries":
            continue
        result.extend(
            directory / name
            for name in files
            if name.endswith(".sql") and (directory / name).is_file()
        )
    return sorted(result)


def table_before(alter_events: list[tuple[int, str]], offset: int) -> str | None:
    table: str | None = None
    for a_off, a_table in alter_events:
        if a_off > offset:
            break
        table = a_table
    return table


def check_migrations(root: Path) -> list[Finding]:
    findings: list[Finding] = []

    by_number: dict[str, list[Path]] = {}
    parsed: list[tuple[Path, str]] = []
    for path in migration_files(root):
        m = MIGRATION_NAME_RE.match(path.name)
        if not m:
            findings.append(
                Finding(path, 1, "migration filename must match NNNN_*.sql", path.name)
            )
            continue
        by_number.setdefault(m.group(1), []).append(path)
        parsed.append((path, mask_sql(path.read_text(encoding="utf-8"))))

    for number, paths in sorted(by_number.items()):
        if len(paths) > 1:
            names = ", ".join(p.name for p in paths)
            for path in paths:
                findings.append(
                    Finding(path, 1, f"duplicate migration number {number}", names)
                )

    for path, masked in parsed:
        if not REVOKE_ONLY_RE.fullmatch(masked) and not any(
            token.search(masked) for token in IDEMPOTENCY_TOKENS
        ):
            findings.append(
                Finding(
                    path,
                    1,
                    "migration lacks idempotency-convention token "
                    "(IF [NOT] EXISTS / ON CONFLICT / VALIDATE CONSTRAINT / REVOKE-only)",
                    excerpt(masked),
                )
            )

        alter_events = [
            (m.start(), normalize_table(m.group(1)))
            for m in ALTER_TABLE_RE.finditer(masked)
        ]
        validates = [
            (m.start(), table_before(alter_events, m.start()))
            for m in VALIDATE_CONSTRAINT_RE.finditer(masked)
        ]
        for m in SET_NOT_NULL_RE.finditer(masked):
            table = table_before(alter_events, m.start())
            guarded = table is not None and any(
                v_off < m.start() and v_table == table for v_off, v_table in validates
            )
            if not guarded:
                findings.append(
                    Finding(
                        path,
                        line_number(masked, m.start()),
                        "unguarded SET NOT NULL: requires a preceding VALIDATE CONSTRAINT "
                        "on the same table in the same migration file "
                        "(CHECK ... NOT VALID -> VALIDATE CONSTRAINT -> SET NOT NULL)",
                        "SET NOT NULL",
                    )
                )

    return findings


def check_query_assets(root: Path) -> list[Finding]:
    findings: list[Finding] = []
    for path in query_asset_files(root):
        masked = mask_sql(path.read_text(encoding="utf-8"))
        for match in DDL_STMT_RE.finditer(masked):
            keyword = " ".join(match.group(1).split())
            findings.append(
                Finding(
                    path,
                    line_number(masked, match.start(1)),
                    f"runtime query asset contains DDL token: {keyword}",
                    excerpt(masked[max(0, match.start(1) - 40) : match.end(1) + 80]),
                )
            )
    return findings


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--root", default=None)
    args = parser.parse_args()

    root = Path(args.root).resolve() if args.root else Path(__file__).resolve().parents[1]

    findings = check_migrations(root) + check_query_assets(root)
    if not findings:
        print("migration lint passed")
        return 0

    print("migration lint violations:", file=sys.stderr)
    for finding in findings:
        rel = finding.path.relative_to(root).as_posix()
        print(f"{rel}:{finding.line}: {finding.reason}: {finding.excerpt}", file=sys.stderr)
    return 1


if __name__ == "__main__":
    raise SystemExit(main())
