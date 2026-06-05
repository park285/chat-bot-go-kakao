#!/usr/bin/env bash
set -euo pipefail

python3 - "$@" <<'PY'
from __future__ import annotations

import re
import sys
from pathlib import Path


def workflow_paths(args: list[str]) -> list[Path]:
    if not args:
        args = [".github/workflows"]
    paths: list[Path] = []
    for arg in args:
        path = Path(arg)
        if path.is_dir():
            paths.extend(sorted(path.glob("*.yml")))
            paths.extend(sorted(path.glob("*.yaml")))
        else:
            paths.append(path)
    return paths


def meaningful(line: str) -> bool:
    stripped = line.strip()
    return bool(stripped) and not stripped.startswith("#")


def indent(line: str) -> int:
    return len(line) - len(line.lstrip(" "))


def has_pull_request_trigger(text: str) -> bool:
    in_on = False
    on_indent = 0
    for raw in text.splitlines():
        if not meaningful(raw):
            continue
        match = re.match(r"^(\s*)on\s*:\s*(.*)$", raw)
        if match:
            in_on = True
            on_indent = len(match.group(1))
            if re.search(r"(^|[^A-Za-z0-9_])pull_request([^A-Za-z0-9_]|$)", match.group(2)):
                return True
            continue
        if in_on:
            if indent(raw) <= on_indent and re.match(r"^\S", raw):
                in_on = False
            elif re.match(r"^\s*pull_request\s*:", raw) or re.match(r"^\s*-\s*pull_request\s*$", raw.strip()):
                return True
    return False


def uncommented(text: str) -> str:
    return "".join("\n" if line.strip().startswith("#") else line for line in text.splitlines(keepends=True))


def line_number_at(text: str, offset: int) -> int:
    return text.count("\n", 0, offset) + 1


def secret_refs(text: str) -> list[tuple[int, str]]:
    refs: list[tuple[int, str]] = []
    masked = uncommented(text)
    secret_expr = re.compile(r"\$\{\{(.*?)\}\}", re.DOTALL)
    secret_ref = re.compile(r"secrets\s*(?:\.\s*([A-Za-z_][A-Za-z0-9_]*)|\[\s*['\"]([A-Za-z_][A-Za-z0-9_]*)['\"]\s*\])")
    for expr in secret_expr.finditer(masked):
        body = expr.group(1)
        body_offset = expr.start(1)
        for match in secret_ref.finditer(body):
            refs.append((line_number_at(masked, body_offset + match.start()), match.group(1) or match.group(2)))
    for line_no, line in enumerate(masked.splitlines(), start=1):
        if re.match(r"^\s*secrets\s*:\s*inherit\s*(?:#.*)?$", line):
            refs.append((line_no, "inherit"))
    return refs


def top_level_permissions_readonly(text: str) -> bool:
    lines = text.splitlines()
    for idx, raw in enumerate(lines):
        if not re.match(r"^permissions\s*:\s*$", raw):
            continue
        saw_entry = False
        for entry in lines[idx + 1 :]:
            if meaningful(entry) and indent(entry) == 0:
                break
            match = re.match(r"^\s*[A-Za-z0-9_-]+\s*:\s*([A-Za-z0-9_-]+)\s*$", entry)
            if not match:
                continue
            saw_entry = True
            if match.group(1) not in {"read", "none"}:
                return False
        return saw_entry
    return False


def non_readonly_permission_blocks(text: str) -> list[int]:
    failures: list[int] = []
    lines = text.splitlines()
    for idx, raw in enumerate(lines):
        match = re.match(r"^(\s*)permissions\s*:\s*$", raw)
        if not match:
            continue
        block_indent = len(match.group(1))
        saw_entry = False
        readonly = True
        for entry in lines[idx + 1 :]:
            if meaningful(entry) and indent(entry) <= block_indent:
                break
            item = re.match(r"^\s*[A-Za-z0-9_-]+\s*:\s*([A-Za-z0-9_-]+)\s*$", entry)
            if not item:
                continue
            saw_entry = True
            if item.group(1) not in {"read", "none"}:
                readonly = False
        if saw_entry and not readonly:
            failures.append(idx + 1)
    return failures


def main() -> int:
    failures: list[str] = []
    for path in workflow_paths(sys.argv[1:]):
        text = path.read_text(encoding="utf-8")
        if not has_pull_request_trigger(text):
            continue
        for line_no, name in secret_refs(text):
            if name != "GITHUB_TOKEN":
                failures.append(f"{path}:{line_no}: pull_request workflow must not reference secrets.{name}")
        if not top_level_permissions_readonly(text):
            failures.append(f"{path}: pull_request workflow must define top-level read-only permissions")
        for line_no in non_readonly_permission_blocks(text):
            failures.append(f"{path}:{line_no}: pull_request workflow must use read-only permissions or none")
    if failures:
        print("FAIL: workflow pull_request secret boundary violation", file=sys.stderr)
        for failure in failures:
            print(failure, file=sys.stderr)
        return 1
    print("ok: workflow pull_request secret boundary check passed")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
PY
