import json
import pathlib
import sys
import tempfile
import threading
import unittest
import stat
import urllib.error
import urllib.request
from unittest import mock


SCRIPT_DIR = pathlib.Path(__file__).resolve().parents[1]
sys.path.insert(0, str(SCRIPT_DIR))

from cliproxy_translation_bridge import (
    BridgeServer,
    TranslationBudgetExhausted,
    TranslationService,
    write_bridge_ready,
)
from helper_client import HelperError


class FakeTranslationHelper:
    def __init__(self, responses):
        self.responses = list(responses)
        self.calls = 0

    def translate(self, _prompt):
        self.calls += 1
        response = self.responses.pop(0)
        if isinstance(response, Exception):
            raise response
        return response


class TranslationServiceTest(unittest.TestCase):
    def setUp(self):
        self.temp = tempfile.TemporaryDirectory()
        self.addCleanup(self.temp.cleanup)
        self.audit = pathlib.Path(self.temp.name) / "audit.jsonl"

    def test_translation_cache_uses_sha256_and_does_not_spend_budget_twice(self):
        helper = FakeTranslationHelper(["다음 URL을 보존하세요 https://example.com/x"])
        service = TranslationService(helper, 1, 0, self.audit)
        prompt = "Preserve this URL https://example.com/x"
        first = service.translate(prompt)
        second = service.translate(prompt)
        self.assertEqual(first, second)
        self.assertEqual(helper.calls, 1)
        audit = json.loads(self.audit.read_text(encoding="utf-8").splitlines()[0])
        self.assertEqual(len(audit["prompt_sha256"]), 64)
        self.assertNotIn(prompt, audit["prompt_sha256"])
        self.assertEqual(audit["preservation_check"], "passed")

    def test_changed_preserved_segment_is_rejected(self):
        helper = FakeTranslationHelper(["URL이 변경되었습니다 https://evil.example/"])
        service = TranslationService(helper, 1, 0, self.audit)
        with self.assertRaisesRegex(HelperError, "preserved"):
            service.translate("Keep https://example.com/path")

    def test_budget_and_length_ratio_fail_closed(self):
        service = TranslationService(FakeTranslationHelper(["번역"]), 1, 0, self.audit)
        with self.assertRaisesRegex(HelperError, "length ratio"):
            service.translate("x" * 1000)
        with self.assertRaisesRegex(TranslationBudgetExhausted, "budget"):
            service.translate("second prompt")

    def test_failed_helper_call_uses_retry_allowance_then_succeeds(self):
        helper = FakeTranslationHelper([HelperError("transient"), "두 번째 번역"])
        service = TranslationService(helper, 1, 1, self.audit)

        with self.assertRaisesRegex(HelperError, "transient"):
            service.translate("first prompt")
        self.assertEqual(service.translate("first prompt"), "두 번째 번역")
        self.assertEqual(service.provider_calls, 2)
        self.assertEqual(service.completed_translations, 1)

    def test_exhausted_provider_attempt_budget_is_terminal(self):
        service = TranslationService(
            FakeTranslationHelper([HelperError("transient")]),
            1,
            0,
            self.audit,
        )

        with self.assertRaises(HelperError):
            service.translate("first prompt")
        with self.assertRaises(TranslationBudgetExhausted):
            service.translate("first prompt")

    def test_distinct_requests_are_rate_limited(self):
        helper = FakeTranslationHelper(["첫 번째 번역", "두 번째 번역"])
        service = TranslationService(helper, 2, 0, self.audit, min_interval_seconds=15)
        with (
            mock.patch(
                "cliproxy_translation_bridge.time.monotonic",
                side_effect=[0.0, 0.0, 5.0, 15.0],
            ),
            mock.patch("cliproxy_translation_bridge.time.sleep") as sleep,
        ):
            service.translate("first prompt")
            service.translate("second prompt")
        sleep.assert_called_once_with(10.0)

    def test_os_assigned_port_is_published_in_private_ready_file(self):
        service = TranslationService(FakeTranslationHelper(["번역"]), 1, 0, self.audit)
        server = BridgeServer(("127.0.0.1", 0), service, "http://127.0.0.1:1", "token", 1)
        self.addCleanup(server.server_close)
        ready = pathlib.Path(self.temp.name) / "ready.json"
        write_bridge_ready(ready, int(server.server_address[1]))

        self.assertGreater(server.server_address[1], 0)
        self.assertEqual(json.loads(ready.read_text(encoding="utf-8")), {"port": server.server_address[1]})
        self.assertEqual(stat.S_IMODE(ready.stat().st_mode), 0o600)

    def test_terminal_budget_exhaustion_returns_non_retryable_client_error(self):
        service = TranslationService(
            FakeTranslationHelper([HelperError("transient")]),
            1,
            0,
            self.audit,
        )
        server = BridgeServer(("127.0.0.1", 0), service, "http://127.0.0.1:1", "token", 1)
        thread = threading.Thread(target=server.serve_forever, daemon=True)
        thread.start()
        request = urllib.request.Request(
            f"http://127.0.0.1:{server.server_port}/v1/generate",
            data=b'{"prompt":"first prompt"}',
            method="POST",
            headers={"Authorization": "Bearer token", "Content-Type": "application/json"},
        )
        try:
            with mock.patch("cliproxy_translation_bridge.sys.stderr"):
                with self.assertRaises(urllib.error.HTTPError) as transient:
                    urllib.request.urlopen(request, timeout=1)
                self.assertEqual(transient.exception.code, 502)
                transient.exception.close()
                with self.assertRaises(urllib.error.HTTPError) as exhausted:
                    urllib.request.urlopen(request, timeout=1)
                self.assertEqual(exhausted.exception.code, 409)
                payload = json.loads(exhausted.exception.read())
                exhausted.exception.close()
                self.assertEqual(payload["error"]["code"], "translation_budget_exhausted")
        finally:
            server.shutdown()
            thread.join(timeout=2)
            server.server_close()


if __name__ == "__main__":
    unittest.main()
