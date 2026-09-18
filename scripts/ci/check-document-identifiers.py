#!/usr/bin/env python3
"""Tracked Markdown의 금지 식별자 재유입을 원문 노출 없이 검사한다."""

from __future__ import annotations

import hashlib
import json
import re
import subprocess
from pathlib import Path


def forbidden_lines(text: str, hashes: set[str]) -> list[int]:
    return [
        number
        for number, line in enumerate(text.splitlines(), 1)
        if any(
            hashlib.sha256(token.encode()).hexdigest() in hashes
            for token in re.findall(r"[0-9]+", line)
        )
    ]


def check_repo(root: Path, hashes: set[str]) -> list[str]:
    names = subprocess.check_output(
        ["git", "-C", str(root), "ls-files", "-z", "--", "*.md"]
    ).decode().split("\0")
    issues = []
    for name in names:
        if not name or not (root / name).is_file():
            continue
        for number in forbidden_lines((root / name).read_text(), hashes):
            # 원문과 해시도 출력하지 않는다. 담당자는 위치만 보고 비식별화한다.
            issues.append(f"{name}:{number}: forbidden document identifier")
    return issues


def main() -> int:
    root = Path(__file__).resolve().parents[2]
    policy = json.loads((root / "scripts/ci/document-identifier-hashes.json").read_text())
    hashes = policy["sha256"]
    if (
        policy.get("schema_version") != 1
        or not hashes
        or hashes != sorted(set(hashes))
        or any(re.fullmatch(r"[0-9a-f]{64}", value) is None for value in hashes)
    ):
        raise ValueError("invalid document identifier hash policy")
    issues = check_repo(root, set(hashes))
    for issue in issues:
        print(issue)
    if not issues:
        print("[PASS] tracked document identifier policy")
    return 1 if issues else 0


if __name__ == "__main__":
    raise SystemExit(main())
