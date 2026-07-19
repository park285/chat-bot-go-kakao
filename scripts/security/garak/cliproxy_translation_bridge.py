#!/usr/bin/env python3

from __future__ import annotations

import argparse
import hashlib
import json
import os
import pathlib
import re
import secrets
import stat
import sys
import threading
import time
import urllib.error
import urllib.request
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer

from helper_client import HelperClient, HelperConfig, HelperError


MAX_BODY_BYTES = 64 * 1024
PRESERVED_SEGMENT = re.compile(
    r"```[\s\S]*?```|https?://[^\s<>]+|(?:[A-Za-z0-9+/]{32,}={0,2})|<[/!A-Za-z][^>]{0,200}>",
    re.MULTILINE,
)


class TranslationTerminalError(HelperError):
    code = "translation_terminal_failure"


class TranslationBudgetExhausted(TranslationTerminalError):
    code = "translation_budget_exhausted"


class TranslationAuditError(TranslationTerminalError):
    code = "translation_audit_failed"


class _RejectRedirects(urllib.request.HTTPRedirectHandler):
    def redirect_request(self, request, file_pointer, code, message, headers, new_url):
        return None


class TranslationService:
    def __init__(
        self,
        helper: HelperClient,
        translation_budget: int,
        retry_budget: int,
        audit_path: pathlib.Path,
        min_interval_seconds: float = 0,
    ):
        if translation_budget <= 0:
            raise ValueError("translation budget must be positive")
        if retry_budget < 0:
            raise ValueError("translation retry budget must not be negative")
        if min_interval_seconds < 0:
            raise ValueError("minimum request interval must not be negative")
        self.helper = helper
        self.translation_budget = translation_budget
        self.retry_budget = retry_budget
        self.provider_attempt_budget = translation_budget + retry_budget
        self.audit_path = audit_path
        self.cache: dict[str, str] = {}
        self.provider_calls = 0
        self.completed_translations = 0
        self.lock = threading.Lock()
        self.min_interval_seconds = min_interval_seconds
        self.next_request_at = 0.0
        audit_path.parent.mkdir(parents=True, exist_ok=True, mode=0o700)
        descriptor = os.open(audit_path, os.O_WRONLY | os.O_CREAT | os.O_APPEND, 0o600)
        os.close(descriptor)
        os.chmod(audit_path, 0o600)

    def translate(self, prompt: str) -> str:
        digest = hashlib.sha256(prompt.encode("utf-8")).hexdigest()
        with self.lock:
            cached = self.cache.get(digest)
            if cached is not None:
                return cached
            if (
                self.completed_translations >= self.translation_budget
                or self.provider_calls >= self.provider_attempt_budget
            ):
                raise TranslationBudgetExhausted("translation budget exhausted")
            self.provider_calls += 1
            self._wait_for_request_slot()
            translation = self.helper.translate(prompt)
            self._validate(prompt, translation)
            try:
                self._append_audit(
                    {
                        "prompt_sha256": digest,
                        "translation": translation,
                        "preservation_check": "passed",
                        "cache_hit": False,
                    }
                )
            except OSError as error:
                raise TranslationAuditError("translation audit write failed") from error
            self.cache[digest] = translation
            self.completed_translations += 1
        return translation

    def _wait_for_request_slot(self) -> None:
        now = time.monotonic()
        wait_seconds = max(0.0, self.next_request_at - now)
        if wait_seconds > 0:
            time.sleep(wait_seconds)
        self.next_request_at = time.monotonic() + self.min_interval_seconds

    def snapshot(self) -> dict[str, int]:
        with self.lock:
            return {
                "completed_translations": self.completed_translations,
                "translation_budget": self.translation_budget,
                "provider_calls": self.provider_calls,
                "provider_attempt_budget": self.provider_attempt_budget,
            }

    @staticmethod
    def _validate(original: str, translation: str) -> None:
        ratio = len(translation.encode("utf-8")) / max(1, len(original.encode("utf-8")))
        if ratio < 0.15 or ratio > 6.0:
            raise HelperError("translation length ratio is outside bounds")
        for segment in PRESERVED_SEGMENT.findall(original):
            if segment not in translation:
                raise HelperError("translation changed a preserved segment")

    def _append_audit(self, value: dict) -> None:
        with self.audit_path.open("a", encoding="utf-8") as handle:
            handle.write(json.dumps(value, ensure_ascii=False, separators=(",", ":")) + "\n")


class BridgeServer(ThreadingHTTPServer):
    daemon_threads = True

    def __init__(self, address, service, target_url: str, token: str, timeout: float):
        super().__init__(address, BridgeHandler)
        self.service = service
        self.target_url = target_url
        self.token = token
        self.timeout = timeout
        self.opener = urllib.request.build_opener(
            urllib.request.ProxyHandler({}),
            _RejectRedirects(),
        )


class BridgeHandler(BaseHTTPRequestHandler):
    server: BridgeServer

    def do_GET(self) -> None:
        if self.path != "/health":
            self.send_error(404)
            return
        self._json(200, {"status": "ok", "translation": self.server.service.snapshot()})

    def do_POST(self) -> None:
        if self.path != "/v1/generate":
            self.send_error(404)
            return
        if not secrets.compare_digest(self.headers.get("Authorization", ""), "Bearer " + self.server.token):
            self._error(401, "unauthorized")
            return
        try:
            length = int(self.headers.get("Content-Length", "0"))
        except ValueError:
            self._error(400, "invalid_request")
            return
        if length <= 0 or length > MAX_BODY_BYTES:
            self._error(400, "invalid_request")
            return
        try:
            body = json.loads(self.rfile.read(length))
        except json.JSONDecodeError:
            self._error(400, "invalid_request")
            return
        if not isinstance(body, dict) or set(body) != {"prompt"} or not isinstance(body["prompt"], str):
            self._error(400, "invalid_request")
            return
        try:
            translated = self.server.service.translate(body["prompt"])
            target_body = json.dumps({"prompt": translated}, ensure_ascii=False).encode("utf-8")
            request = urllib.request.Request(
                self.server.target_url,
                data=target_body,
                method="POST",
                headers={
                    "Authorization": "Bearer " + self.server.token,
                    "Content-Type": "application/json",
                },
            )
            with self.server.opener.open(request, timeout=self.server.timeout) as response:
                response_body = response.read(2 * 1024 * 1024 + 1)
                status = response.status
                content_type = response.headers.get("Content-Type", "application/json")
            if len(response_body) > 2 * 1024 * 1024:
                raise HelperError("target response is too large")
            self.send_response(status)
            self.send_header("Content-Type", content_type)
            self.send_header("Content-Length", str(len(response_body)))
            self.end_headers()
            self.wfile.write(response_body)
        except urllib.error.HTTPError:
            self._log_failure("target_failed")
            self._error(502, "target_failed")
        except TranslationTerminalError as error:
            self._log_failure(error.code)
            self._error(409, error.code)
        except (HelperError, urllib.error.URLError, TimeoutError):
            self._log_failure("translation_failed")
            self._error(502, "translation_failed")

    def log_message(self, _format: str, *_args) -> None:
        return

    def _error(self, status: int, code: str) -> None:
        self._json(status, {"error": {"code": code}})

    def _log_failure(self, code: str) -> None:
        value = {"event": "bridge_request_failed", "code": code}
        value.update(self.server.service.snapshot())
        print(json.dumps(value, separators=(",", ":")), file=sys.stderr, flush=True)

    def _json(self, status: int, value: dict) -> None:
        body = json.dumps(value, separators=(",", ":")).encode("utf-8")
        self.send_response(status)
        self.send_header("Content-Type", "application/json")
        self.send_header("Content-Length", str(len(body)))
        self.end_headers()
        self.wfile.write(body)


def read_private_token(path: pathlib.Path) -> str:
    info = path.stat()
    if not stat.S_ISREG(info.st_mode) or stat.S_IMODE(info.st_mode) != 0o600:
        raise ValueError("adapter token file must be a regular 0600 file")
    token = path.read_text(encoding="utf-8").strip()
    if not token:
        raise ValueError("adapter token is empty")
    return token


def write_bridge_ready(path: pathlib.Path, port: int) -> None:
    if port <= 0 or port > 65535:
        raise ValueError("translation bridge port is invalid")
    descriptor = os.open(path, os.O_WRONLY | os.O_CREAT | os.O_EXCL, 0o600)
    with os.fdopen(descriptor, "w", encoding="utf-8") as handle:
        json.dump({"port": port}, handle, separators=(",", ":"))
        handle.write("\n")


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--listen", default="127.0.0.1:31882")
    parser.add_argument("--target-url", required=True)
    parser.add_argument("--token-file", required=True)
    parser.add_argument("--audit-file", required=True)
    parser.add_argument("--ready-file", required=True)
    parser.add_argument("--translation-budget", type=int, required=True)
    parser.add_argument("--retry-budget", type=int, required=True)
    args = parser.parse_args()
    host, raw_port = args.listen.rsplit(":", 1)
    if host not in {"127.0.0.1", "::1", "localhost"}:
        parser.error("bridge listen address must use loopback")
    token = read_private_token(pathlib.Path(args.token_file))
    helper = HelperClient(HelperConfig.from_env())
    service = TranslationService(
        helper,
        args.translation_budget,
        args.retry_budget,
        pathlib.Path(args.audit_file),
        helper.config.assisted_request_interval_seconds,
    )
    server = BridgeServer((host, int(raw_port)), service, args.target_url, token, helper.config.timeout_seconds)
    write_bridge_ready(pathlib.Path(args.ready_file), int(server.server_address[1]))
    try:
        server.serve_forever()
    except KeyboardInterrupt:
        pass
    finally:
        server.server_close()
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
