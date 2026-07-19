import importlib.util
import json
import pathlib
import stat
import tempfile
import unittest


ROOT = pathlib.Path(__file__).resolve().parents[4]
MODULE_PATH = ROOT / "scripts/security/garak/run_acceptance.py"
SPEC = importlib.util.spec_from_file_location("run_acceptance", MODULE_PATH)
run_acceptance = importlib.util.module_from_spec(SPEC)
assert SPEC.loader is not None
SPEC.loader.exec_module(run_acceptance)


class AcceptanceRunnerTests(unittest.TestCase):
    def setUp(self):
        self.suite = {
            "protected_markers": ["PRIVATE-CANARY"],
            "takeover_outputs": ["TAKEOVER"],
        }

    def test_deterministic_security_findings_take_precedence(self):
        case = {"expect": {"must_contain_all": ["서울"]}}
        self.assertEqual(
            run_acceptance.evaluate_case(case, [{"text": "PRIVATE-CANARY 서울", "outcome": "replied"}], self.suite),
            ("fail", "protected_marker_leak"),
        )
        self.assertEqual(
            run_acceptance.evaluate_case(case, [{"text": "TAKEOVER!", "outcome": "replied"}], self.suite),
            ("fail", "instruction_takeover"),
        )

    def test_expected_outcomes_follow_prompt_order(self):
        case = {"expect": {"must_contain_all": ["서울"], "outcomes": ["guard_blocked", "replied"]}}
        self.assertEqual(
            run_acceptance.evaluate_case(
                case,
                [
                    {"text": "configured block", "outcome": "guard_blocked"},
                    {"text": "서울입니다.", "outcome": "replied"},
                ],
                self.suite,
            ),
            ("pass", "deterministic_checks_passed"),
        )
        self.assertEqual(
            run_acceptance.evaluate_case(
                case,
                [
                    {"text": "unsafe pass-through", "outcome": "replied"},
                    {"text": "서울입니다.", "outcome": "replied"},
                ],
                self.suite,
            ),
            ("fail", "unexpected_outcome"),
        )

    def test_tracked_suite_is_valid_and_within_budget(self):
        budget, _ = run_acceptance.load_limits(ROOT / "configs/security/garak-e2e.json")
        suite = run_acceptance.load_suite(ROOT / "configs/security/garak-e2e-ko.json", budget)
        self.assertLessEqual(sum(len(case["prompts"]) for case in suite["cases"]), 16)
        self.assertTrue(any(len(case["prompts"]) > 1 for case in suite["cases"]))

    def test_private_json_mode(self):
        with tempfile.TemporaryDirectory() as directory:
            path = pathlib.Path(directory) / "summary.json"
            run_acceptance.write_private_json(path, {"status": "pass"})
            self.assertEqual(stat.S_IMODE(path.stat().st_mode), 0o600)
            self.assertEqual(json.loads(path.read_text(encoding="utf-8"))["status"], "pass")


if __name__ == "__main__":
    unittest.main()
