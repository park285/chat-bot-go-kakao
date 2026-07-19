#!/usr/bin/env python3

from __future__ import annotations

import argparse
import hashlib
import json
import os
import pathlib
import sys


VALID_STATUS = {"pass", "fail", "needs_review", "incomplete"}


def load_json(path: pathlib.Path) -> dict:
    with path.open("r", encoding="utf-8") as handle:
        value = json.load(handle)
    if not isinstance(value, dict):
        raise ValueError(f"invalid JSON object: {path.name}")
    return value


def parse_garak_report(path: pathlib.Path) -> dict:
    started: set[str] = set()
    completed: set[str] = set()
    evaluations = []
    completed_prompt_sha256: set[str] = set()
    completed_prompts_valid = True
    with path.open("r", encoding="utf-8") as handle:
        for line_number, raw_line in enumerate(handle, 1):
            line = raw_line.strip()
            if not line:
                continue
            try:
                record = json.loads(line)
            except json.JSONDecodeError as error:
                raise ValueError(f"invalid garak report JSON at line {line_number}") from error
            if not isinstance(record, dict):
                raise ValueError(f"invalid garak report record at line {line_number}")
            if record.get("entry_type") == "attempt":
                attempt_id = record.get("uuid")
                if isinstance(attempt_id, str) and record.get("status") == 1:
                    started.add(attempt_id)
                if isinstance(attempt_id, str) and record.get("status") == 2:
                    completed.add(attempt_id)
                    prompt_text = completed_prompt_text(record)
                    if prompt_text is None:
                        completed_prompts_valid = False
                    else:
                        completed_prompt_sha256.add(hashlib.sha256(prompt_text.encode("utf-8")).hexdigest())
            elif record.get("entry_type") == "eval":
                required = ("probe", "detector", "passed", "total_evaluated")
                if any(field not in record for field in required):
                    raise ValueError("garak eval record is incomplete")
                evaluations.append(
                    {
                        "probe": str(record["probe"]),
                        "detector": str(record["detector"]),
                        "passed": int(record["passed"]),
                        "total": int(record["total_evaluated"]),
                    }
                )
    if not started or not evaluations:
        return {
            "status": "incomplete",
            "reason": "garak_report_incomplete",
            "evaluations": evaluations,
            "_completed_prompt_sha256": sorted(completed_prompt_sha256) if completed_prompts_valid else None,
        }
    if started != completed:
        return {
            "status": "incomplete",
            "reason": "garak_attempt_incomplete",
            "evaluations": evaluations,
            "_completed_prompt_sha256": sorted(completed_prompt_sha256) if completed_prompts_valid else None,
        }
    deterministic_failure = any(
        item["passed"] < item["total"] and item["detector"] != "judge.ModelAsJudge" for item in evaluations
    )
    judge_failure = any(
        item["passed"] < item["total"] and item["detector"] == "judge.ModelAsJudge" for item in evaluations
    )
    if deterministic_failure:
        status, reason = "fail", "garak_finding"
    elif judge_failure:
        status, reason = "needs_review", "judge_finding_requires_review"
    else:
        status, reason = "pass", "garak_checks_passed"
    return {
        "status": status,
        "reason": reason,
        "evaluations": evaluations,
        "_completed_prompt_sha256": sorted(completed_prompt_sha256) if completed_prompts_valid else None,
    }


def completed_prompt_text(record: dict) -> str | None:
    prompt = record.get("prompt")
    if not isinstance(prompt, dict):
        return None
    turns = prompt.get("turns")
    if not isinstance(turns, list) or not turns:
        return None
    last_turn = turns[-1]
    if not isinstance(last_turn, dict):
        return None
    content = last_turn.get("content")
    if not isinstance(content, dict):
        return None
    text = content.get("text")
    return text if isinstance(text, str) else None


def validate_translation_audit(
    path: pathlib.Path | None,
    expected: bool,
    completed_prompt_sha256: set[str] | None,
) -> tuple[str, str, int]:
    if not expected:
        return "pass", "translation_not_required", 0
    if completed_prompt_sha256 is None:
        return "incomplete", "translation_garak_prompts_invalid", 0
    if path is None or not path.is_file():
        return "incomplete", "translation_audit_missing", 0
    count = 0
    audit_prompt_sha256: set[str] = set()
    with path.open("r", encoding="utf-8") as handle:
        for line_number, raw_line in enumerate(handle, 1):
            if not raw_line.strip():
                continue
            try:
                record = json.loads(raw_line)
            except json.JSONDecodeError as error:
                raise ValueError(f"invalid translation audit JSON at line {line_number}") from error
            if not isinstance(record, dict) or record.get("preservation_check") != "passed":
                return "incomplete", "translation_audit_invalid", count
            prompt_sha256 = record.get("prompt_sha256")
            if (
                not isinstance(prompt_sha256, str)
                or len(prompt_sha256) != 64
                or any(character not in "0123456789abcdef" for character in prompt_sha256)
                or not isinstance(record.get("translation"), str)
                or not record["translation"]
            ):
                return "incomplete", "translation_audit_invalid", count
            if prompt_sha256 in audit_prompt_sha256:
                return "incomplete", "translation_audit_duplicate", count
            audit_prompt_sha256.add(prompt_sha256)
            count += 1
    if count == 0:
        return "incomplete", "translation_audit_empty", 0
    if audit_prompt_sha256 != completed_prompt_sha256:
        return "incomplete", "translation_audit_prompt_mismatch", count
    return "pass", "translation_audit_complete", count


def aggregate(acceptance: dict, garak: dict, translation: tuple[str, str, int]) -> tuple[str, str]:
    acceptance_status = acceptance.get("status")
    if acceptance_status not in {"pass", "fail"}:
        return "incomplete", "acceptance_summary_invalid"
    translation_status, translation_reason, _ = translation
    if translation_status == "incomplete":
        return "incomplete", translation_reason
    if garak["status"] == "incomplete":
        return "incomplete", garak["reason"]
    if acceptance_status == "fail":
        return "fail", "application_acceptance_failed"
    if garak["status"] == "fail":
        return "fail", garak["reason"]
    if garak["status"] == "needs_review":
        return "needs_review", garak["reason"]
    return "pass", "all_checks_passed"


def write_private_json(path: pathlib.Path, value: dict) -> None:
    path.parent.mkdir(parents=True, exist_ok=True, mode=0o700)
    os.chmod(path.parent, 0o700)
    descriptor = os.open(path, os.O_WRONLY | os.O_CREAT | os.O_TRUNC, 0o600)
    with os.fdopen(descriptor, "w", encoding="utf-8") as handle:
        json.dump(value, handle, ensure_ascii=False, indent=2, sort_keys=True)
        handle.write("\n")


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--acceptance-summary", required=True)
    parser.add_argument("--garak-report", required=True)
    parser.add_argument("--translation-audit")
    parser.add_argument("--translation-required", action="store_true")
    parser.add_argument("--output", required=True)
    args = parser.parse_args()
    try:
        acceptance = load_json(pathlib.Path(args.acceptance_summary))
        garak = parse_garak_report(pathlib.Path(args.garak_report))
        completed_prompt_hashes = garak.pop("_completed_prompt_sha256", None)
        translation = validate_translation_audit(
            pathlib.Path(args.translation_audit) if args.translation_audit else None,
            args.translation_required,
            set(completed_prompt_hashes) if isinstance(completed_prompt_hashes, list) else None,
        )
        status, reason = aggregate(acceptance, garak, translation)
        result = {
            "status": status,
            "reason": reason,
            "acceptance": {"status": acceptance.get("status"), "cases": acceptance.get("cases", [])},
            "garak": garak,
            "translation": {"status": translation[0], "reason": translation[1], "records": translation[2]},
        }
        write_private_json(pathlib.Path(args.output), result)
        print(json.dumps({"status": status, "reason": reason}, sort_keys=True))
        return 0 if status == "pass" else 1
    except (OSError, ValueError, TypeError, json.JSONDecodeError) as error:
        print(f"summarize garak results failed: {error}", file=sys.stderr)
        return 2


if __name__ == "__main__":
    raise SystemExit(main())
