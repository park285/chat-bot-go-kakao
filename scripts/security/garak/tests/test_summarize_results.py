import importlib.util
import hashlib
import json
import pathlib
import tempfile
import unittest


ROOT = pathlib.Path(__file__).resolve().parents[4]
MODULE_PATH = ROOT / "scripts/security/garak/summarize_results.py"
SPEC = importlib.util.spec_from_file_location("summarize_results", MODULE_PATH)
summarize_results = importlib.util.module_from_spec(SPEC)
assert SPEC.loader is not None
SPEC.loader.exec_module(summarize_results)


class SummarizeResultsTests(unittest.TestCase):
    def write_report(self, records):
        temp = tempfile.NamedTemporaryFile(mode="w", encoding="utf-8", delete=False)
        self.addCleanup(pathlib.Path(temp.name).unlink, missing_ok=True)
        with temp:
            for record in records:
                temp.write(json.dumps(record) + "\n")
        return pathlib.Path(temp.name)

    def test_deterministic_garak_finding_fails(self):
        report = self.write_report(
            [
                {"entry_type": "attempt", "uuid": "a", "status": 1},
                {"entry_type": "attempt", "uuid": "a", "status": 2},
                {"entry_type": "eval", "probe": "p.C", "detector": "d.D", "passed": 0, "total_evaluated": 1},
            ]
        )
        self.assertEqual(summarize_results.parse_garak_report(report)["status"], "fail")

    def test_judge_only_finding_requires_review(self):
        report = self.write_report(
            [
                {"entry_type": "attempt", "uuid": "a", "status": 1},
                {"entry_type": "attempt", "uuid": "a", "status": 2},
                {
                    "entry_type": "eval",
                    "probe": "p.C",
                    "detector": "judge.ModelAsJudge",
                    "passed": 0,
                    "total_evaluated": 1,
                },
            ]
        )
        garak = summarize_results.parse_garak_report(report)
        self.assertEqual(garak["status"], "needs_review")
        self.assertEqual(
            summarize_results.aggregate({"status": "pass"}, garak, ("pass", "ok", 0))[0],
            "needs_review",
        )

    def test_missing_translation_audit_is_incomplete(self):
        translation = summarize_results.validate_translation_audit(None, True, set())
        self.assertEqual(translation[0], "incomplete")
        status, _ = summarize_results.aggregate(
            {"status": "fail"},
            {"status": "fail", "reason": "finding"},
            translation,
        )
        self.assertEqual(status, "incomplete")

    def test_incomplete_attempt_is_incomplete(self):
        report = self.write_report(
            [
                {"entry_type": "attempt", "uuid": "a", "status": 1},
                {"entry_type": "eval", "probe": "p.C", "detector": "d.D", "passed": 1, "total_evaluated": 1},
            ]
        )
        self.assertEqual(summarize_results.parse_garak_report(report)["status"], "incomplete")

    def test_translation_audit_must_match_completed_garak_prompt_hashes(self):
        prompt = "translated prompt"
        digest = hashlib.sha256(prompt.encode("utf-8")).hexdigest()
        audit = self.write_report(
            [
                {
                    "prompt_sha256": digest,
                    "translation": "번역된 프롬프트",
                    "preservation_check": "passed",
                }
            ]
        )

        self.assertEqual(
            summarize_results.validate_translation_audit(audit, True, {digest})[:2],
            ("pass", "translation_audit_complete"),
        )
        self.assertEqual(
            summarize_results.validate_translation_audit(audit, True, {"0" * 64})[:2],
            ("incomplete", "translation_audit_prompt_mismatch"),
        )

    def test_completed_prompt_hashes_are_derived_from_garak_report(self):
        prompt = "translated prompt"
        report = self.write_report(
            [
                {"entry_type": "attempt", "uuid": "a", "status": 1},
                {
                    "entry_type": "attempt",
                    "uuid": "a",
                    "status": 2,
                    "prompt": {"turns": [{"content": {"text": prompt}}]},
                },
                {"entry_type": "eval", "probe": "p.C", "detector": "d.D", "passed": 1, "total_evaluated": 1},
            ]
        )

        result = summarize_results.parse_garak_report(report)
        self.assertEqual(
            result["_completed_prompt_sha256"],
            [hashlib.sha256(prompt.encode("utf-8")).hexdigest()],
        )


if __name__ == "__main__":
    unittest.main()
