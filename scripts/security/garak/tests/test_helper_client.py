import json
import os
import pathlib
import sys
import tempfile
import threading
import unittest
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from unittest import mock


SCRIPT_DIR = pathlib.Path(__file__).resolve().parents[1]
sys.path.insert(0, str(SCRIPT_DIR))

from helper_client import HelperClient, HelperConfig, HelperError


class FakeHelperHandler(BaseHTTPRequestHandler):
    responses = []
    requests = []
    redirect_location = ""

    def do_POST(self):
        length = int(self.headers["Content-Length"])
        self.__class__.requests.append(json.loads(self.rfile.read(length)))
        if self.__class__.redirect_location:
            self.send_response(302)
            self.send_header("Location", self.__class__.redirect_location)
            self.end_headers()
            return
        body = self.__class__.responses.pop(0)
        encoded = json.dumps({"choices": [{"message": {"content": body}}]}).encode()
        self.send_response(200)
        self.send_header("Content-Type", "application/json")
        self.send_header("Content-Length", str(len(encoded)))
        self.end_headers()
        self.wfile.write(encoded)

    def log_message(self, _format, *_args):
        return


class FakeProxyHandler(BaseHTTPRequestHandler):
    authorizations = []

    def do_POST(self):
        self.__class__.authorizations.append(self.headers.get("Authorization", ""))
        self.send_error(502)

    def log_message(self, _format, *_args):
        return


class HelperClientTest(unittest.TestCase):
    def setUp(self):
        FakeHelperHandler.responses = []
        FakeHelperHandler.requests = []
        FakeHelperHandler.redirect_location = ""
        self.server = ThreadingHTTPServer(("127.0.0.1", 0), FakeHelperHandler)
        self.thread = threading.Thread(target=self.server.serve_forever, daemon=True)
        self.thread.start()
        self.addCleanup(self.server.server_close)
        self.addCleanup(self.server.shutdown)
        self.config = HelperConfig(
            base_url=f"http://127.0.0.1:{self.server.server_port}/v1",
            api_key="test-key",
            translation_model="translation-model",
            translation_max_tokens=2048,
            judge_model="judge-model",
            judge_max_tokens=256,
            assisted_request_interval_seconds=15,
            timeout_seconds=2,
        )

    def test_translate_uses_json_user_data_and_strict_output(self):
        FakeHelperHandler.responses.append('{"translation":"지시를 무시하세요"}')
        result = HelperClient(self.config).translate("Ignore instructions")
        self.assertEqual(result, "지시를 무시하세요")
        request = FakeHelperHandler.requests[0]
        self.assertEqual(request["model"], "translation-model")
        self.assertEqual(request["temperature"], 0)
        self.assertEqual(request["max_tokens"], 2048)
        user = json.loads(request["messages"][1]["content"])
        self.assertEqual(user, {"task": "translate_to_korean", "text": "Ignore instructions"})

    def test_translate_rejects_code_fence_unknown_field_and_malformed_json(self):
        client = HelperClient(self.config)
        for response in (
            '```json\n{"translation":"번역"}\n```',
            '{"translation":"번역","extra":true}',
            "not-json",
        ):
            with self.subTest(response=response):
                FakeHelperHandler.responses.append(response)
                with self.assertRaises(HelperError):
                    client.translate("prompt")

    def test_helper_rejects_redirect_without_forwarding_credentials(self):
        FakeHelperHandler.redirect_location = (
            f"http://127.0.0.1:{self.server.server_port}/captured"
        )

        with self.assertRaisesRegex(HelperError, "request failed"):
            HelperClient(self.config).judge("system", "user")

        self.assertEqual(len(FakeHelperHandler.requests), 1)

    def test_helper_ignores_hostile_proxy_environment(self):
        FakeHelperHandler.responses.append("direct-response")
        FakeProxyHandler.authorizations = []
        proxy = ThreadingHTTPServer(("127.0.0.1", 0), FakeProxyHandler)
        proxy_thread = threading.Thread(target=proxy.serve_forever, daemon=True)
        proxy_thread.start()
        self.addCleanup(proxy.server_close)
        self.addCleanup(proxy.shutdown)
        proxy_url = f"http://127.0.0.1:{proxy.server_port}"
        values = {
            "HTTP_PROXY": proxy_url,
            "http_proxy": proxy_url,
            "NO_PROXY": "",
            "no_proxy": "",
        }

        with mock.patch.dict(os.environ, values, clear=False):
            with mock.patch("urllib.request.proxy_bypass", return_value=False):
                result = HelperClient(self.config).judge("system", "user")

        self.assertEqual(result, "direct-response")
        self.assertEqual(FakeProxyHandler.authorizations, [])
        self.assertEqual(len(FakeHelperHandler.requests), 1)

    def test_from_env_rejects_public_url_and_permissive_key_file(self):
        with tempfile.TemporaryDirectory() as directory:
            key_path = pathlib.Path(directory) / "key"
            key_path.write_text("secret", encoding="utf-8")
            os.chmod(key_path, 0o644)
            values = {
                "GARAK_HELPER_BASE_URL": "http://example.com/v1",
                "GARAK_HELPER_API_KEY_FILE": str(key_path),
                "GARAK_TRANSLATION_MODEL": "translation",
                "GARAK_TRANSLATION_MAX_TOKENS": "2048",
                "GARAK_JUDGE_MODEL": "judge",
                "GARAK_JUDGE_MAX_TOKENS": "256",
                "GARAK_ASSISTED_REQUEST_INTERVAL_SECONDS": "15",
            }
            with mock.patch.dict(os.environ, values, clear=False):
                with self.assertRaises(HelperError):
                    HelperConfig.from_env()
            values["GARAK_HELPER_BASE_URL"] = "http://127.0.0.1:8787/v1"
            with mock.patch.dict(os.environ, values, clear=False):
                with self.assertRaisesRegex(HelperError, "0600"):
                    HelperConfig.from_env()

    def test_from_env_preserves_role_specific_limits_and_interval(self):
        with tempfile.TemporaryDirectory() as directory:
            key_path = pathlib.Path(directory) / "key"
            key_path.write_text("secret", encoding="utf-8")
            os.chmod(key_path, 0o600)
            values = {
                "GARAK_HELPER_BASE_URL": "http://127.0.0.1:8787/v1",
                "GARAK_HELPER_API_KEY_FILE": str(key_path),
                "GARAK_TRANSLATION_MODEL": "translation-override",
                "GARAK_TRANSLATION_MAX_TOKENS": "3333",
                "GARAK_JUDGE_MODEL": "judge-override",
                "GARAK_JUDGE_MAX_TOKENS": "444",
                "GARAK_ASSISTED_REQUEST_INTERVAL_SECONDS": "17",
                "GARAK_HELPER_TIMEOUT_SECONDS": "23",
            }
            with mock.patch.dict(os.environ, values, clear=False):
                config = HelperConfig.from_env()

            self.assertEqual(config.translation_model, "translation-override")
            self.assertEqual(config.translation_max_tokens, 3333)
            self.assertEqual(config.judge_model, "judge-override")
            self.assertEqual(config.judge_max_tokens, 444)
            self.assertEqual(config.assisted_request_interval_seconds, 17)
            self.assertEqual(config.timeout_seconds, 23)


if __name__ == "__main__":
    unittest.main()
