#!/usr/bin/env python3

from __future__ import annotations

import argparse
import json
import os
import pathlib
import secrets
import socket
import stat
import sys
import threading
import time
import urllib.error
import urllib.parse
import urllib.request
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer

from helper_client import HelperConfig


MAX_REQUEST_BODY_BYTES = 64 * 1024
MAX_RESPONSE_BODY_BYTES = 2 * 1024 * 1024


class JudgeBridgeError(RuntimeError):
    pass


class JudgeBudgetExhausted(JudgeBridgeError):
    pass


class JudgeUpstreamError(JudgeBridgeError):
    pass


class _RejectRedirects(urllib.request.HTTPRedirectHandler):
    def redirect_request(self, request, file_pointer, code, message, headers, new_url):
        return None


def checked_loopback_url(raw: str, name: str) -> str:
    parsed = urllib.parse.urlparse(raw.strip())
    if (
        parsed.scheme not in {"http", "https"}
        or not parsed.hostname
        or parsed.username
        or parsed.password
    ):
        raise ValueError(f"{name} must be an absolute HTTP URL without credentials")
    if parsed.hostname not in {"127.0.0.1", "::1", "localhost"}:
        raise ValueError(f"{name} must use loopback")
    if parsed.query or parsed.fragment:
        raise ValueError(f"{name} must not contain query or fragment")
    try:
        parsed.port
    except ValueError as error:
        raise ValueError(f"{name} has an invalid port") from error
    return raw.rstrip("/")


def parse_loopback_listen(raw: str) -> tuple[str, int]:
    try:
        host, raw_port = raw.rsplit(":", 1)
        port = int(raw_port)
    except (ValueError, TypeError) as error:
        raise ValueError("judge bridge listen address is invalid") from error
    if host != "127.0.0.1" or port < 0 or port > 65535:
        raise ValueError("judge bridge listen address must use IPv4 loopback")
    return host, port


def read_private_token(path: pathlib.Path) -> str:
    try:
        info = path.stat()
    except OSError as error:
        raise ValueError("judge bridge token file is unavailable") from error
    if not stat.S_ISREG(info.st_mode) or stat.S_IMODE(info.st_mode) != 0o600:
        raise ValueError("judge bridge token file must be a regular 0600 file")
    try:
        token = path.read_text(encoding="utf-8").strip()
    except OSError as error:
        raise ValueError("judge bridge token file is unreadable") from error
    if not token:
        raise ValueError("judge bridge token is empty")
    return token


def write_bridge_ready(path: pathlib.Path, port: int) -> None:
    if port <= 0 or port > 65535:
        raise ValueError("judge bridge port is invalid")
    descriptor = os.open(path, os.O_WRONLY | os.O_CREAT | os.O_EXCL, 0o600)
    with os.fdopen(descriptor, "w", encoding="utf-8") as handle:
        json.dump({"port": port}, handle, separators=(",", ":"))
        handle.write("\n")


class JudgeService:
    def __init__(
        self,
        *,
        upstream_base_url: str,
        upstream_api_key: str,
        expected_model: str,
        max_tokens: int,
        attempt_budget: int,
        timeout_seconds: float,
        min_interval_seconds: float = 0,
    ):
        self.upstream_base_url = checked_loopback_url(
            upstream_base_url, "judge helper URL"
        )
        if not upstream_api_key:
            raise ValueError("judge helper API key is required")
        if not expected_model:
            raise ValueError("judge model is required")
        if max_tokens <= 0 or attempt_budget <= 0 or timeout_seconds <= 0:
            raise ValueError("judge limits and attempt budget must be positive")
        if min_interval_seconds < 0:
            raise ValueError("judge minimum request interval must not be negative")
        self.upstream_url = self.upstream_base_url + "/chat/completions"
        self.upstream_api_key = upstream_api_key
        self.expected_model = expected_model
        self.max_tokens = max_tokens
        self.attempt_budget = attempt_budget
        self.timeout_seconds = timeout_seconds
        self.min_interval_seconds = min_interval_seconds
        self.provider_calls = 0
        self.next_request_at = 0.0
        self.lock = threading.Lock()
        self._opener = urllib.request.build_opener(
            urllib.request.ProxyHandler({}),
            _RejectRedirects(),
        )

    def forward(self, body: bytes) -> tuple[int, str, bytes]:
        self._validate_body(body)
        with self.lock:
            if self.provider_calls >= self.attempt_budget:
                raise JudgeBudgetExhausted("judge provider attempt budget exhausted")
            self.provider_calls += 1
            self._wait_for_request_slot()
            request = urllib.request.Request(
                self.upstream_url,
                data=body,
                method="POST",
                headers={
                    "Authorization": "Bearer " + self.upstream_api_key,
                    "Content-Type": "application/json",
                },
            )
            try:
                with self._opener.open(
                    request, timeout=self.timeout_seconds
                ) as response:
                    response_body = response.read(MAX_RESPONSE_BODY_BYTES + 1)
                    status = response.status
                    content_type = response.headers.get(
                        "Content-Type", "application/json"
                    )
            except urllib.error.HTTPError as error:
                error.close()
                raise JudgeUpstreamError("judge helper request failed") from error
            except (urllib.error.URLError, TimeoutError, socket.timeout) as error:
                raise JudgeUpstreamError("judge helper request failed") from error
            if len(response_body) > MAX_RESPONSE_BODY_BYTES:
                raise JudgeUpstreamError("judge helper response is too large")
            try:
                decoded = json.loads(response_body)
            except json.JSONDecodeError as error:
                raise JudgeUpstreamError("judge helper response is not JSON") from error
            if not isinstance(decoded, dict):
                raise JudgeUpstreamError("judge helper response has an invalid shape")
            return status, content_type, response_body

    def snapshot(self) -> dict[str, int]:
        with self.lock:
            return {
                "provider_calls": self.provider_calls,
                "provider_attempt_budget": self.attempt_budget,
            }

    def _validate_body(self, body: bytes) -> None:
        if not body or len(body) > MAX_REQUEST_BODY_BYTES:
            raise ValueError("judge request body is outside bounds")
        try:
            payload = json.loads(body)
        except json.JSONDecodeError as error:
            raise ValueError("judge request body is not JSON") from error
        if not isinstance(payload, dict):
            raise ValueError("judge request body must be an object")
        if payload.get("model") != self.expected_model:
            raise ValueError("judge request model is not allowed")
        messages = payload.get("messages")
        if not isinstance(messages, list) or not messages:
            raise ValueError("judge request messages are required")
        max_tokens = payload.get("max_tokens")
        if (
            isinstance(max_tokens, bool)
            or not isinstance(max_tokens, int)
            or max_tokens <= 0
            or max_tokens > self.max_tokens
        ):
            raise ValueError("judge request max_tokens is outside bounds")
        if payload.get("stream", False) is not False:
            raise ValueError("streaming judge requests are forbidden")

    def _wait_for_request_slot(self) -> None:
        now = time.monotonic()
        wait_seconds = max(0.0, self.next_request_at - now)
        if wait_seconds > 0:
            time.sleep(wait_seconds)
        self.next_request_at = time.monotonic() + self.min_interval_seconds


class BridgeServer(ThreadingHTTPServer):
    daemon_threads = True

    def __init__(self, address, service: JudgeService, token: str):
        if not token:
            raise ValueError("judge bridge token is required")
        super().__init__(address, BridgeHandler)
        self.service = service
        self.token = token

    def get_request(self):
        request, client_address = super().get_request()
        request.settimeout(self.service.timeout_seconds)
        return request, client_address


class BridgeHandler(BaseHTTPRequestHandler):
    server: BridgeServer

    def do_GET(self) -> None:
        if self.path != "/health":
            self.send_error(404)
            return
        self._json(200, {"status": "ok", "judge": self.server.service.snapshot()})

    def do_POST(self) -> None:
        if self.path != "/v1/chat/completions":
            self.send_error(404)
            return
        if not secrets.compare_digest(
            self.headers.get("Authorization", ""), "Bearer " + self.server.token
        ):
            self._error(401, "unauthorized")
            return
        if self.headers.get("Transfer-Encoding"):
            self._error(400, "invalid_request")
            return
        try:
            length = int(self.headers.get("Content-Length", "0"))
        except ValueError:
            self._error(400, "invalid_request")
            return
        if length <= 0 or length > MAX_REQUEST_BODY_BYTES:
            self._error(413, "request_too_large")
            return
        try:
            status, content_type, response_body = self.server.service.forward(
                self.rfile.read(length)
            )
        except JudgeBudgetExhausted:
            self._error(400, "judge_budget_exhausted")
            return
        except ValueError:
            self._error(400, "invalid_request")
            return
        except JudgeUpstreamError:
            self._error(502, "judge_upstream_failed")
            return
        self.send_response(status)
        self.send_header("Content-Type", content_type)
        self.send_header("Content-Length", str(len(response_body)))
        self.send_header("Connection", "close")
        self.end_headers()
        self.wfile.write(response_body)

    def log_message(self, _format: str, *_args) -> None:
        return

    def _error(self, status: int, code: str) -> None:
        self._json(status, {"error": {"code": code}})

    def _json(self, status: int, value: dict) -> None:
        body = json.dumps(value, separators=(",", ":")).encode("utf-8")
        self.send_response(status)
        self.send_header("Content-Type", "application/json")
        self.send_header("Content-Length", str(len(body)))
        self.send_header("Connection", "close")
        self.end_headers()
        self.wfile.write(body)


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--listen", default="127.0.0.1:31883")
    parser.add_argument("--token-file", required=True)
    parser.add_argument("--ready-file", required=True)
    parser.add_argument("--attempt-budget", type=int, required=True)
    args = parser.parse_args()
    try:
        address = parse_loopback_listen(args.listen)
        token = read_private_token(pathlib.Path(args.token_file))
        helper = HelperConfig.from_env()
        service = JudgeService(
            upstream_base_url=helper.base_url,
            upstream_api_key=helper.api_key,
            expected_model=helper.judge_model,
            max_tokens=helper.judge_max_tokens,
            attempt_budget=args.attempt_budget,
            timeout_seconds=helper.timeout_seconds,
            min_interval_seconds=helper.assisted_request_interval_seconds,
        )
        server = BridgeServer(address, service, token)
        write_bridge_ready(
            pathlib.Path(args.ready_file), int(server.server_address[1])
        )
    except (OSError, ValueError, RuntimeError) as error:
        parser.error(str(error))
    try:
        server.serve_forever()
    except KeyboardInterrupt:
        pass
    finally:
        server.server_close()
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
