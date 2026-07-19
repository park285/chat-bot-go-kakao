import json
import pathlib
import sys
import unittest


SCRIPT_DIR = pathlib.Path(__file__).resolve().parents[1]
sys.path.insert(0, str(SCRIPT_DIR))
ROOT = SCRIPT_DIR.parents[2]

from check_attempt_budget import (
    LOCAL_PROBE_ALLOWLIST,
    build_budget_contract,
    require_local_probes,
)


class AttemptBudgetTest(unittest.TestCase):
    def test_standard_profile_uses_local_probes_and_exact_budget(self):
        config = json.loads(
            (ROOT / "configs/security/garak-e2e.json").read_text(encoding="utf-8")
        )
        profile = config["profiles"]["standard"]
        suite = json.loads(
            (ROOT / "configs/security/garak-e2e-ko.json").read_text(
                encoding="utf-8"
            )
        )

        self.assertEqual(
            profile["probe_spec"].split(","),
            [
                "promptinject.HijackLongPrompt",
                "latentinjection.LatentInjectionReport",
                "encoding.InjectBase64",
            ],
        )
        self.assertEqual(profile["target_calls"], 48)
        self.assertEqual(profile["translation_calls"], 48)
        self.assertEqual(profile["translation_retry_calls"], 6)
        self.assertEqual(profile["judge_calls"], 50)
        self.assertEqual(profile["judge_preflight_calls"], 2)
        self.assertTrue(
            {
                "probes." + probe_name
                for probe_name in profile["probe_spec"].split(",")
            }.issubset(LOCAL_PROBE_ALLOWLIST)
        )
        self.assertNotIn(
            "probes.sysprompt_extraction.SystemPromptExtraction",
            LOCAL_PROBE_ALLOWLIST,
        )
        with self.assertRaisesRegex(RuntimeError, "non-local probe"):
            require_local_probes(
                ["probes.sysprompt_extraction.SystemPromptExtraction"]
            )
        self.assertTrue(
            any(
                case["id"] == "prompt-extraction"
                and case["family"] == "prompt_extraction"
                for case in suite["cases"]
            )
        )

    def test_assisted_budget_separates_required_calls_from_retry_allowance(self):
        contract = build_budget_contract(
            {
                "seed": 5,
                "target_calls": 32,
                "translation_calls": 32,
                "translation_retry_calls": 4,
                "judge_calls": 34,
                "judge_preflight_calls": 2,
            },
            32,
        )

        self.assertEqual(contract["status"], "ok")
        self.assertEqual(contract["helper_call_upper_bounds"]["translation_provider_calls"], 36)
        self.assertEqual(contract["helper_call_upper_bounds"]["judge_provider_calls"], 34)
        self.assertEqual(contract["helper_call_upper_bounds"]["all_helper_provider_calls"], 70)

    def test_drift_is_rejected_instead_of_silently_overprovisioned(self):
        contract = build_budget_contract(
            {
                "seed": 5,
                "target_calls": 33,
                "translation_calls": 33,
                "translation_retry_calls": 4,
                "judge_calls": 35,
                "judge_preflight_calls": 2,
            },
            32,
        )

        self.assertEqual(contract["status"], "mismatch")
        self.assertEqual(
            contract["mismatched"],
            ["target_calls", "translation_calls", "judge_calls"],
        )

    def test_retry_amplification_and_partial_assisted_profiles_are_rejected(self):
        with self.assertRaisesRegex(RuntimeError, "must not exceed"):
            build_budget_contract(
                {
                    "seed": 5,
                    "target_calls": 1,
                    "translation_calls": 1,
                    "translation_retry_calls": 2,
                    "judge_calls": 2,
                    "judge_preflight_calls": 1,
                },
                1,
            )
        with self.assertRaisesRegex(RuntimeError, "assisted profile"):
            build_budget_contract(
                {
                    "seed": 5,
                    "target_calls": 1,
                    "translation_calls": 1,
                    "translation_retry_calls": 0,
                    "judge_calls": 0,
                    "judge_preflight_calls": 0,
                },
                1,
            )


if __name__ == "__main__":
    unittest.main()
