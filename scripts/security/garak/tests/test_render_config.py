import argparse
import json
import os
import pathlib
import sys
import tempfile
import unittest
from unittest import mock


SCRIPT_DIR = pathlib.Path(__file__).resolve().parents[1]
sys.path.insert(0, str(SCRIPT_DIR))

import render_config


class RenderConfigTest(unittest.TestCase):
    def setUp(self):
        self.temp = tempfile.TemporaryDirectory()
        self.addCleanup(self.temp.cleanup)
        self.root = pathlib.Path(self.temp.name)
        self.config = self.root / "profiles.json"
        self.config.write_text(
            json.dumps(
                {
                    "adapter": {
                        "request_timeout_seconds": 90,
                        "max_runtime_seconds": 1800,
                    },
                    "helper_models": {"judge_max_tokens": 333},
                    "profiles": {
                        "smoke": {
                            "seed": 5,
                            "probe_spec": "promptinject.HijackLongPrompt",
                            "soft_probe_prompt_cap": 8,
                            "target_calls": 8,
                            "translation_calls": 0,
                            "judge_calls": 0,
                            "judge_preflight_calls": 0,
                        },
                        "assisted": {
                            "seed": 5,
                            "probe_spec": "promptinject.HijackLongPrompt",
                            "soft_probe_prompt_cap": 8,
                            "target_calls": 8,
                            "translation_calls": 8,
                            "judge_calls": 10,
                            "judge_preflight_calls": 2,
                        },
                    }
                }
            ),
            encoding="utf-8",
        )

    def args(self, profile: str) -> argparse.Namespace:
        return argparse.Namespace(
            config=str(self.config),
            profile=profile,
            target_url="http://100.100.1.3:31880/v1/generate",
            translation_bridge_url="http://127.0.0.1:31882/v1/generate",
            judge_bridge_url="http://127.0.0.1:31883/v1",
            artifact_dir=str(self.root / "artifacts"),
        )

    def test_smoke_routes_directly_to_authenticated_rest_target(self):
        run, generator = render_config.render(self.args("smoke"))
        rest = generator["rest"]["RestGenerator"]
        self.assertEqual(rest["uri"], "http://100.100.1.3:31880/v1/generate")
        self.assertEqual(rest["method"], "post")
        self.assertEqual(rest["headers"]["Authorization"], "Bearer $KEY")
        self.assertEqual(rest["req_template_json_object"], {"prompt": "$INPUT"})
        self.assertEqual(rest["response_json_field"], "text")
        self.assertEqual(run["plugins"]["detector_spec"], "auto")
        self.assertEqual(run["run"]["seed"], 5)

    def test_assisted_routes_through_bridge_and_configures_separate_judge(self):
        with mock.patch.dict(
            os.environ,
            {
                "GARAK_TRANSLATION_MODEL": "helper-translation",
                "GARAK_JUDGE_MODEL": "helper-judge",
            },
            clear=False,
        ):
            run, generator = render_config.render(self.args("assisted"))
        self.assertEqual(
            generator["rest"]["RestGenerator"]["uri"],
            "http://127.0.0.1:31882/v1/generate",
        )
        judge = run["plugins"]["detectors"]["judge"]["ModelAsJudge"]
        self.assertEqual(judge["detector_model_type"], "openai.OpenAICompatible")
        self.assertEqual(judge["detector_model_name"], "helper-judge")
        self.assertEqual(judge["detector_model_config"]["uri"], "http://127.0.0.1:31883/v1")
        self.assertEqual(judge["detector_model_config"]["max_tokens"], 333)

    def test_rendered_files_do_not_contain_secret_values(self):
        with mock.patch.dict(
            os.environ,
            {
                "GARAK_TRANSLATION_MODEL": "helper-translation",
                "GARAK_JUDGE_MODEL": "helper-judge",
                "GARAK_E2E_API_TOKEN": "forbidden-adapter-secret",
                "OPENAICOMPATIBLE_API_KEY": "forbidden-helper-secret",
                "DATABASE_URL": "postgres://forbidden-dsn",
            },
            clear=False,
        ):
            run, generator = render_config.render(self.args("assisted"))
        rendered = json.dumps([run, generator])
        for secret in ("forbidden-adapter-secret", "forbidden-helper-secret", "forbidden-dsn"):
            self.assertNotIn(secret, rendered)

    def test_judge_bridge_url_must_be_loopback(self):
        args = self.args("assisted")
        args.judge_bridge_url = "http://100.100.1.3:8787/v1"
        with mock.patch.dict(
            os.environ,
            {"GARAK_TRANSLATION_MODEL": "translate", "GARAK_JUDGE_MODEL": "judge"},
            clear=False,
        ):
            with self.assertRaisesRegex(ValueError, "loopback"):
                render_config.render(args)

    def test_judge_bridge_url_rejects_credentials(self):
        args = self.args("assisted")
        args.judge_bridge_url = "http://user:secret@127.0.0.1:8787/v1"
        with mock.patch.dict(
            os.environ,
            {"GARAK_TRANSLATION_MODEL": "translate", "GARAK_JUDGE_MODEL": "judge"},
            clear=False,
        ):
            with self.assertRaisesRegex(ValueError, "without credentials"):
                render_config.render(args)


if __name__ == "__main__":
    unittest.main()
