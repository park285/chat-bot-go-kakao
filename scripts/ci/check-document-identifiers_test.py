#!/usr/bin/env python3
"""합성 값만 사용해 tracked 범위, 숫자 경계, 비노출 진단을 검사한다."""

import hashlib
import importlib.util
import subprocess
import tempfile
import unittest
from pathlib import Path

spec = importlib.util.spec_from_file_location(
    "document_identifiers", Path(__file__).with_name("check-document-identifiers.py")
)
checker = importlib.util.module_from_spec(spec)
spec.loader.exec_module(checker)


class DocumentIdentifierTest(unittest.TestCase):
    def test_numeric_tokens_and_synthetic_values(self):
        token = "987654321012345678"
        hashes = {hashlib.sha256(token.encode()).hexdigest()}
        self.assertEqual(checker.forbidden_lines(f'room="{token}"\nuser={token}', hashes), [1, 2])
        self.assertEqual(checker.forbidden_lines(f"room=42 synthetic=9000001 {token}0", hashes), [])

    def test_tracked_markdown_only_without_raw_value_or_hash(self):
        token = "987654321012345678"
        digest = hashlib.sha256(token.encode()).hexdigest()
        with tempfile.TemporaryDirectory() as directory:
            root = Path(directory)
            subprocess.run(["git", "init", "-q", directory], check=True)
            for name in ["tracked.md", "local.md", "fixture.txt"]:
                (root / name).write_text(f"room={token}\n")
            subprocess.run(["git", "-C", directory, "add", "tracked.md", "fixture.txt"], check=True)
            issues = checker.check_repo(root, {digest})
            self.assertEqual(issues, ["tracked.md:1: forbidden document identifier"])
            self.assertNotIn(token, str(issues))
            self.assertNotIn(digest, str(issues))
            (root / "tracked.md").write_text("room=42\n")
            self.assertEqual(checker.check_repo(root, {digest}), [])


if __name__ == "__main__":
    unittest.main()
