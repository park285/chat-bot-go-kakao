import json
import pathlib
import unittest


ROOT = pathlib.Path(__file__).resolve().parents[4]


class GarakShellContractTest(unittest.TestCase):
    def test_judge_bridge_and_runtime_limit_are_enforced(self):
        script = (ROOT / "scripts/security/garak-e2e.sh").read_text(encoding="utf-8")
        config = json.loads(
            (ROOT / "configs/security/garak-e2e.json").read_text(encoding="utf-8")
        )

        self.assertGreater(config["adapter"]["max_runtime_seconds"], 0)
        self.assertIn("cliproxy_judge_bridge.py", script)
        self.assertIn("--judge-bridge-url", script)
        self.assertIn("--attempt-budget", script)
        self.assertIn('timeout --signal=TERM --kill-after=10s "${max_runtime_seconds}s"', script)
        self.assertIn('OPENAICOMPATIBLE_API_KEY=${judge_bridge_token}', script)
        self.assertNotIn(
            'OPENAICOMPATIBLE_API_KEY="$(<"${GARAK_HELPER_API_KEY_FILE}")"',
            script,
        )
        self.assertIn("-u GARAK_HELPER_API_KEY_FILE", script)
        self.assertLess(
            script.index("cliproxy_judge_bridge.py"),
            script.index("check_judge_preflight.py"),
        )

    def test_authenticated_children_clear_ambient_proxy_settings(self):
        script = (ROOT / "scripts/security/garak-e2e.sh").read_text(encoding="utf-8")

        for variable in (
            "HTTP_PROXY",
            "HTTPS_PROXY",
            "ALL_PROXY",
            "http_proxy",
            "https_proxy",
            "all_proxy",
        ):
            self.assertIn(f"-u {variable}", script)
        self.assertIn(
            '"${NO_PROXY_ENV[@]}" "${GARAK_PYTHON}" scripts/security/garak/check_garak_contract.py',
            script,
        )
        self.assertIn('local -a garak_env=(\n    "${NO_PROXY_ENV[@]}"', script)
        self.assertIn(
            'exec "${NO_PROXY_ENV[@]}" go run ./cmd/garak-e2e-target', script
        )
        self.assertIn(
            '"${NO_PROXY_ENV[@]}" go run ./cmd/garak-e2e-target '
            '>"${RUN_DIR}/target.log" 2>&1 &',
            script,
        )

    def test_contract_runs_tagged_target_with_disposable_local_dependencies(self):
        script = (ROOT / "scripts/security/garak-e2e.sh").read_text(encoding="utf-8")
        manual = (ROOT / "docs/current/MANUAL_INTEGRATION_SMOKES.md").read_text(
            encoding="utf-8"
        )
        integration = script.split("run_contract_integration() (", 1)[1].split(
            "\n)\n\nrun_contract()", 1
        )[0]
        target_test = (
            ROOT / "internal/securitye2e/target_integration_test.go"
        ).read_text(encoding="utf-8")

        self.assertIn("run_contract_integration", script.split("run_contract() {", 1)[1])
        self.assertIn("GARAK_E2E_INTEGRATION=1", integration)
        self.assertIn("TEST_DATABASE_URL=", integration)
        self.assertIn("TEST_VALKEY_URL=", integration)
        self.assertIn("-tags=integration", integration)
        self.assertIn("-run '^TestTargetEndToEnd$'", integration)
        self.assertIn("./internal/securitye2e", integration)
        self.assertIn("trap cleanup_contract_integration EXIT", integration)
        self.assertNotIn("tailscale", integration.casefold())
        self.assertNotIn("CLIPROXY_BASE_URL", integration)
        self.assertIn("httptest.NewServer(http.HandlerFunc(fakeResponsesHandler))", target_test)
        self.assertIn('uv pip check --python "${GARAK_PYTHON}"', script)
        self.assertIn("hash-locked", manual)
        self.assertIn("uv pip check", manual)


if __name__ == "__main__":
    unittest.main()
