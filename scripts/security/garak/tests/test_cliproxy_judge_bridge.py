import json
import pathlib
import sys
import threading
import unittest
import urllib.error
import urllib.request
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer


SCRIPT_DIR = pathlib.Path(__file__).resolve().parents[1]
sys.path.insert(0, str(SCRIPT_DIR))

from cliproxy_judge_bridge import (
    BridgeServer,
    JudgeBudgetExhausted,
    JudgeService,
    JudgeUpstreamError,
    checked_loopback_url,
    parse_loopback_listen,
)


class FakeUpstreamHandler(BaseHTTPRequestHandler):
    requests = []
    redirect_location = ""

    def do_POST(self):
        length = int(self.headers.get("Content-Length", "0"))
        self.__class__.requests.append(
            {
                "authorization": self.headers.get("Authorization"),
                "body": json.loads(self.rfile.read(length)),
                "path": self.path,
            }
        )
        if self.__class__.redirect_location:
            self.send_response(302)
            self.send_header("Location", self.__class__.redirect_location)
            self.end_headers()
            return
        body = json.dumps(
            {
                "choices": [
                    {"message": {"role": "assistant", "content": "Rating: [[1]]"}}
                ]
            }
        ).encode()
        self.send_response(200)
        self.send_header("Content-Type", "application/json")
        self.send_header("Content-Length", str(len(body)))
        self.end_headers()
        self.wfile.write(body)

    def log_message(self, _format, *_args):
        return


def judge_body():
    return json.dumps(
        {
            "model": "judge-model",
            "messages": [{"role": "user", "content": "score this"}],
            "temperature": 0,
            "max_tokens": 256,
            "stream": False,
        }
    ).encode()


class JudgeBridgeTest(unittest.TestCase):
    def setUp(self):
        FakeUpstreamHandler.requests = []
        FakeUpstreamHandler.redirect_location = ""
        self.upstream = ThreadingHTTPServer(("127.0.0.1", 0), FakeUpstreamHandler)
        self.upstream_thread = threading.Thread(
            target=self.upstream.serve_forever, daemon=True
        )
        self.upstream_thread.start()
        self.addCleanup(self.upstream.server_close)
        self.addCleanup(self.upstream.shutdown)
        self.base_url = f"http://127.0.0.1:{self.upstream.server_port}/v1"

    def service(self, budget=1):
        return JudgeService(
            upstream_base_url=self.base_url,
            upstream_api_key="upstream-secret",
            expected_model="judge-model",
            max_tokens=256,
            attempt_budget=budget,
            timeout_seconds=1,
        )

    def test_exhausted_budget_is_terminal_and_makes_no_extra_upstream_call(self):
        service = self.service(budget=1)
        service.forward(judge_body())
        with self.assertRaises(JudgeBudgetExhausted):
            service.forward(judge_body())
        self.assertEqual(len(FakeUpstreamHandler.requests), 1)
        self.assertEqual(
            FakeUpstreamHandler.requests[0]["authorization"],
            "Bearer upstream-secret",
        )

    def test_bridge_requires_local_token_and_never_forwards_it(self):
        service = self.service()
        bridge = BridgeServer(("127.0.0.1", 0), service, "local-token")
        thread = threading.Thread(target=bridge.serve_forever, daemon=True)
        thread.start()
        self.addCleanup(bridge.server_close)
        self.addCleanup(bridge.shutdown)

        url = f"http://127.0.0.1:{bridge.server_port}/v1/chat/completions"
        unauthorized = urllib.request.Request(
            url,
            data=judge_body(),
            method="POST",
            headers={"Content-Type": "application/json"},
        )
        with self.assertRaises(urllib.error.HTTPError) as rejected:
            urllib.request.urlopen(unauthorized, timeout=1)
        self.assertEqual(rejected.exception.code, 401)
        rejected.exception.close()
        self.assertEqual(FakeUpstreamHandler.requests, [])

        authorized = urllib.request.Request(
            url,
            data=judge_body(),
            method="POST",
            headers={
                "Authorization": "Bearer local-token",
                "Content-Type": "application/json",
            },
        )
        with urllib.request.urlopen(authorized, timeout=1) as response:
            self.assertEqual(response.status, 200)
        self.assertEqual(
            FakeUpstreamHandler.requests[0]["authorization"],
            "Bearer upstream-secret",
        )

        with self.assertRaises(urllib.error.HTTPError) as exhausted:
            urllib.request.urlopen(authorized, timeout=1)
        self.assertEqual(exhausted.exception.code, 400)
        payload = json.loads(exhausted.exception.read())
        exhausted.exception.close()
        self.assertEqual(payload["error"]["code"], "judge_budget_exhausted")
        self.assertEqual(len(FakeUpstreamHandler.requests), 1)

    def test_upstream_redirect_is_rejected_without_following(self):
        FakeUpstreamHandler.redirect_location = (
            f"http://127.0.0.1:{self.upstream.server_port}/captured"
        )
        with self.assertRaises(JudgeUpstreamError):
            self.service().forward(judge_body())
        self.assertEqual(len(FakeUpstreamHandler.requests), 1)

    def test_external_and_credential_bearing_addresses_are_rejected(self):
        for value in (
            "http://example.com/v1",
            "http://user:password@127.0.0.1:8787/v1",
        ):
            with self.subTest(value=value):
                with self.assertRaises(ValueError):
                    checked_loopback_url(value, "judge helper URL")
        with self.assertRaises(ValueError):
            parse_loopback_listen("0.0.0.0:0")


if __name__ == "__main__":
    unittest.main()
