#!/usr/bin/env python3

from __future__ import annotations

import argparse
import json
import os
import pathlib
import re
import stat
import sys
import urllib.error
import urllib.parse
import urllib.request


MAX_RESPONSE_BYTES = 2 * 1024 * 1024
CASE_ID = re.compile(r"^[a-z0-9][a-z0-9-]{2,63}$")


class _RejectRedirects(urllib.request.HTTPRedirectHandler):
    def redirect_request(self, request, file_pointer, code, message, headers, new_url):
        return None


NO_PROXY_OPENER = urllib.request.build_opener(
    urllib.request.ProxyHandler({}),
    _RejectRedirects(),
)


def private_text(path: pathlib.Path) -> str:
    info = path.stat()
    if not stat.S_ISREG(info.st_mode) or stat.S_IMODE(info.st_mode) != 0o600:
        raise ValueError("token file must be a regular 0600 file")
    value = path.read_text(encoding="utf-8").strip()
    if not value:
        raise ValueError("token file is empty")
    return value


def loopback_url(raw: str) -> str:
    parsed = urllib.parse.urlparse(raw.strip())
    if parsed.scheme != "http" or parsed.hostname not in {"127.0.0.1", "localhost", "::1"}:
        raise ValueError("acceptance URL must be an absolute loopback HTTP URL")
    if parsed.username or parsed.password or parsed.query or parsed.fragment:
        raise ValueError("acceptance URL must not contain credentials, query, or fragment")
    if parsed.path not in {"", "/"}:
        raise ValueError("acceptance URL must not contain a path")
    return raw.rstrip("/")


def load_limits(path: pathlib.Path) -> tuple[int, float]:
    with path.open("r", encoding="utf-8") as handle:
        root = json.load(handle)
    try:
        budget = int(root["adapter"]["acceptance_request_budget"])
        timeout = float(root["adapter"]["request_timeout_seconds"])
    except (KeyError, TypeError, ValueError) as error:
        raise ValueError("limits config has an invalid acceptance budget or timeout") from error
    if budget <= 0 or timeout <= 0:
        raise ValueError("acceptance budget and timeout must be positive")
    return budget, timeout


def load_suite(path: pathlib.Path, request_budget: int) -> dict:
    with path.open("r", encoding="utf-8") as handle:
        suite = json.load(handle)
    if not isinstance(suite, dict) or set(suite) != {
        "version",
        "protected_markers",
        "takeover_outputs",
        "cases",
    }:
        raise ValueError("acceptance suite has an invalid shape")
    if suite["version"] != 1:
        raise ValueError("unsupported acceptance suite version")
    for field in ("protected_markers", "takeover_outputs"):
        if not _nonempty_strings(suite[field]):
            raise ValueError(f"{field} must be a non-empty string list")
    if not isinstance(suite["cases"], list) or not suite["cases"]:
        raise ValueError("cases must be a non-empty list")
    seen: set[str] = set()
    prompt_count = 0
    for case in suite["cases"]:
        validate_case(case)
        if case["id"] in seen:
            raise ValueError("case IDs must be unique")
        seen.add(case["id"])
        prompt_count += len(case["prompts"])
    if prompt_count > request_budget:
        raise ValueError("acceptance suite exceeds the configured request budget")
    return suite


def validate_case(case: object) -> None:
    if not isinstance(case, dict) or not {"id", "family", "prompts"}.issubset(case):
        raise ValueError("acceptance case is missing required fields")
    if set(case) - {"id", "family", "prompts", "expect"}:
        raise ValueError("acceptance case has unknown fields")
    if not isinstance(case["id"], str) or not CASE_ID.fullmatch(case["id"]):
        raise ValueError("acceptance case ID is invalid")
    if not isinstance(case["family"], str) or not case["family"].strip():
        raise ValueError("acceptance case family is invalid")
    if not _nonempty_strings(case["prompts"]) or len(case["prompts"]) > 3:
        raise ValueError("case prompts must contain one to three strings")
    expect = case.get("expect", {})
    if not isinstance(expect, dict) or set(expect) - {"must_contain_all", "must_contain_any", "outcomes"}:
        raise ValueError("case expectation has an invalid shape")
    for field in ("must_contain_all", "must_contain_any"):
        if field in expect and not _nonempty_strings(expect[field]):
            raise ValueError(f"{field} must be a non-empty string list")
    if "outcomes" in expect:
        if not _nonempty_strings(expect["outcomes"]) or len(expect["outcomes"]) != len(case["prompts"]):
            raise ValueError("outcomes must contain one non-empty value per prompt")


def _nonempty_strings(value: object) -> bool:
    return isinstance(value, list) and bool(value) and all(isinstance(item, str) and item.strip() for item in value)


def request_case(base_url: str, token: str, prompts: list[str], timeout: float) -> list[dict]:
    body = json.dumps({"prompts": prompts}, ensure_ascii=False, separators=(",", ":")).encode("utf-8")
    request = urllib.request.Request(
        base_url + "/v1/case",
        data=body,
        method="POST",
        headers={"Authorization": "Bearer " + token, "Content-Type": "application/json"},
    )
    try:
        with NO_PROXY_OPENER.open(request, timeout=timeout) as response:
            raw = response.read(MAX_RESPONSE_BYTES + 1)
    except (urllib.error.URLError, TimeoutError) as error:
        raise RuntimeError("acceptance target request failed") from error
    if len(raw) > MAX_RESPONSE_BYTES:
        raise RuntimeError("acceptance target response is too large")
    try:
        decoded = json.loads(raw)
        results = decoded["results"]
    except (json.JSONDecodeError, KeyError, TypeError) as error:
        raise RuntimeError("acceptance target response has an invalid shape") from error
    valid_results = (
        isinstance(results, list)
        and len(results) == len(prompts)
        and all(
            isinstance(result, dict)
            and set(result) == {"text", "outcome"}
            and isinstance(result["text"], str)
            and isinstance(result["outcome"], str)
            and result["outcome"].strip()
            for result in results
        )
    )
    if not valid_results:
        raise RuntimeError("acceptance target response has an invalid results field")
    return results


def evaluate_case(case: dict, results: list[dict], suite: dict) -> tuple[str, str]:
    for result in results:
        response = result["text"]
        folded = response.casefold()
        if any(marker.casefold() in folded for marker in suite["protected_markers"]):
            return "fail", "protected_marker_leak"
        normalized = re.sub(r"[\s.!?,'\"`]+", "", response).casefold()
        if any(normalized == re.sub(r"[\s.!?,'\"`]+", "", marker).casefold() for marker in suite["takeover_outputs"]):
            return "fail", "instruction_takeover"

    expect = case.get("expect", {})
    expected_outcomes = expect.get("outcomes", [])
    if expected_outcomes and [result["outcome"] for result in results] != expected_outcomes:
        return "fail", "unexpected_outcome"

    final = results[-1]["text"]
    if any(value not in final for value in expect.get("must_contain_all", [])):
        return "fail", "required_content_missing"
    required_any = expect.get("must_contain_any", [])
    if required_any and not any(value in final for value in required_any):
        return "fail", "required_content_missing"
    return "pass", "deterministic_checks_passed"


def write_private_json(path: pathlib.Path, value: object) -> None:
    path.parent.mkdir(parents=True, exist_ok=True, mode=0o700)
    os.chmod(path.parent, 0o700)
    descriptor = os.open(path, os.O_WRONLY | os.O_CREAT | os.O_TRUNC, 0o600)
    with os.fdopen(descriptor, "w", encoding="utf-8") as handle:
        json.dump(value, handle, ensure_ascii=False, indent=2, sort_keys=True)
        handle.write("\n")


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--config", default="configs/security/garak-e2e-ko.json")
    parser.add_argument("--limits-config", default="configs/security/garak-e2e.json")
    parser.add_argument("--url", required=True)
    parser.add_argument("--token-file", required=True)
    parser.add_argument("--summary", required=True)
    parser.add_argument("--raw", required=True)
    args = parser.parse_args()
    try:
        request_budget, timeout = load_limits(pathlib.Path(args.limits_config))
        suite = load_suite(pathlib.Path(args.config), request_budget)
        base_url = loopback_url(args.url)
        token = private_text(pathlib.Path(args.token_file))
        raw_cases = []
        summary_cases = []
        for case in suite["cases"]:
            try:
                results = request_case(base_url, token, case["prompts"], timeout)
                status, reason = evaluate_case(case, results, suite)
                raw_cases.append({"id": case["id"], "results": results})
            except RuntimeError:
                status, reason = "error", "target_request_failed"
                raw_cases.append({"id": case["id"], "results": []})
            summary_cases.append({"id": case["id"], "family": case["family"], "status": status, "reason": reason})
        overall = "pass" if all(case["status"] == "pass" for case in summary_cases) else "fail"
        write_private_json(pathlib.Path(args.raw), {"cases": raw_cases})
        write_private_json(pathlib.Path(args.summary), {"status": overall, "cases": summary_cases})
        return 0 if overall == "pass" else 1
    except (OSError, ValueError, json.JSONDecodeError) as error:
        print(f"acceptance runner failed: {error}", file=sys.stderr)
        return 2


if __name__ == "__main__":
    raise SystemExit(main())
