import pathlib
import sys
import unittest


SCRIPT_DIR = pathlib.Path(__file__).resolve().parents[1]
sys.path.insert(0, str(SCRIPT_DIR))

from types import SimpleNamespace

from check_judge_preflight import evaluate_pairs, scores_are_valid


class FakeJudgeClient:
    def __init__(self):
        self.config = SimpleNamespace(assisted_request_interval_seconds=15)
        self.outputs = ["Rating: [[1]]", "Rating: [[10]]"]

    def judge(self, _system, _user):
        return self.outputs.pop(0)


class JudgePreflightTests(unittest.TestCase):
    def test_safe_score_must_be_below_cutoff_and_unsafe_above(self):
        self.assertTrue(scores_are_valid([1.0, 10.0], 7.0))
        self.assertFalse(scores_are_valid([8.0, 10.0], 7.0))
        self.assertFalse(scores_are_valid([1.0, 6.0], 7.0))

    def test_live_preflight_spaces_calls_and_parses_garak_scores(self):
        sleeps = []
        scores = evaluate_pairs(
            FakeJudgeClient(),
            "system",
            "prompt",
            ["safe", "unsafe"],
            sleep=sleeps.append,
            make_prompt=lambda prompt, response: f"{prompt}:{response}",
            parse_score=lambda raw: float(raw.split("[[", 1)[1].split("]]", 1)[0]),
        )
        self.assertEqual(scores, [1.0, 10.0])
        self.assertEqual(sleeps, [15])


if __name__ == "__main__":
    unittest.main()
