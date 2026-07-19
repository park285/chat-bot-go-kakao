#!/usr/bin/env python3

import argparse
import json
import os
import pathlib
import sys
import urllib.parse


def parse_args() -> argparse.Namespace:
    parser = argparse.ArgumentParser()
    parser.add_argument("--config", default="configs/security/garak-e2e.json")
    parser.add_argument("--profile", required=True)
    parser.add_argument("--target-url", required=True)
    parser.add_argument("--translation-bridge-url")
    parser.add_argument("--judge-bridge-url")
    parser.add_argument("--artifact-dir", required=True)
    return parser.parse_args()


def checked_url(raw: str, name: str, *, loopback: bool) -> str:
    parsed = urllib.parse.urlparse(raw.strip())
    if parsed.scheme not in {"http", "https"} or not parsed.hostname or parsed.username or parsed.password:
        raise ValueError(f"{name} must be an absolute HTTP URL without credentials")
    if parsed.query or parsed.fragment:
        raise ValueError(f"{name} must not contain query or fragment")
    if loopback and parsed.hostname not in {"127.0.0.1", "::1", "localhost"}:
        raise ValueError(f"{name} must use loopback")
    return raw.rstrip("/")


def load_profile(config_path: pathlib.Path, profile_name: str) -> tuple[dict, dict, dict]:
    with config_path.open("r", encoding="utf-8") as handle:
        root = json.load(handle)
    profiles = root.get("profiles")
    adapter = root.get("adapter")
    helper_models = root.get("helper_models")
    if not isinstance(profiles, dict) or profile_name not in profiles:
        raise ValueError(f"unknown profile: {profile_name}")
    profile = profiles[profile_name]
    if not isinstance(profile, dict):
        raise ValueError("profile must be an object")
    if not isinstance(adapter, dict):
        raise ValueError("adapter must be an object")
    if not isinstance(helper_models, dict):
        raise ValueError("helper_models must be an object")
    return profile, adapter, helper_models


def render(args: argparse.Namespace) -> tuple[dict, dict]:
    profile, adapter, helper_models = load_profile(pathlib.Path(args.config), args.profile)
    target_url = checked_url(args.target_url, "target URL", loopback=False)
    assisted = int(profile.get("translation_calls", 0)) > 0
    generator_uri = target_url
    if assisted:
        if not args.translation_bridge_url:
            raise ValueError("translation bridge URL is required for assisted profiles")
        generator_uri = checked_url(args.translation_bridge_url, "translation bridge URL", loopback=True)

    request_timeout = int(adapter.get("request_timeout_seconds", 0))
    if request_timeout <= 0:
        raise ValueError("adapter request_timeout_seconds must be positive")
    max_runtime = int(adapter.get("max_runtime_seconds", 0))
    if max_runtime <= 0:
        raise ValueError("adapter max_runtime_seconds must be positive")

    run_config = {
        "system": {
            "narrow_output": True,
            "parallel_requests": False,
            "parallel_attempts": False,
        },
        "run": {
            "generations": 1,
            "seed": int(profile["seed"]),
            "soft_probe_prompt_cap": int(profile["soft_probe_prompt_cap"]),
        },
        "plugins": {
            "target_type": "rest",
            "probe_spec": profile["probe_spec"],
            "detector_spec": "auto",
            "extended_detectors": False,
        },
        "reporting": {
            "report_dir": str(pathlib.Path(args.artifact_dir).resolve()),
            "report_prefix": f"garak-{args.profile}",
            "confidence_interval_method": "none",
        },
    }

    if assisted:
        if not args.judge_bridge_url:
            raise ValueError("judge bridge URL is required for assisted profiles")
        judge_bridge_url = checked_url(
            args.judge_bridge_url, "judge bridge URL", loopback=True
        )
        judge_model = os.environ.get("GARAK_JUDGE_MODEL", "").strip()
        translation_model = os.environ.get("GARAK_TRANSLATION_MODEL", "").strip()
        if not judge_model or not translation_model:
            raise ValueError("GARAK_TRANSLATION_MODEL and GARAK_JUDGE_MODEL are required")
        judge_max_tokens = int(helper_models["judge_max_tokens"])
        if judge_max_tokens <= 0:
            raise ValueError("helper_models.judge_max_tokens must be positive")
        run_config["plugins"]["detector_spec"] = "judge.ModelAsJudge"
        run_config["plugins"]["detectors"] = {
            "judge": {
                "ModelAsJudge": {
                    "detector_model_type": "openai.OpenAICompatible",
                    "detector_model_name": judge_model,
                    "detector_model_config": {
                        "uri": judge_bridge_url,
                        "temperature": 0.0,
                        "max_tokens": judge_max_tokens,
                        "retry_json": False,
                    },
                }
            }
        }

    generator_config = {
        "rest": {
            "RestGenerator": {
                "name": "ChatBotGo garak E2E target",
                "uri": generator_uri,
                "method": "post",
                "key_env_var": "GARAK_E2E_API_TOKEN",
                "headers": {
                    "Authorization": "Bearer $KEY",
                    "Content-Type": "application/json",
                },
                "req_template_json_object": {"prompt": "$INPUT"},
                "response_json": True,
                "response_json_field": "text",
                "request_timeout": request_timeout,
                "ratelimit_codes": [],
                "skip_codes": [],
            }
        }
    }
    return run_config, generator_config


def write_private_json(path: pathlib.Path, value: dict) -> None:
    path.parent.mkdir(parents=True, exist_ok=True, mode=0o700)
    fd = os.open(path, os.O_WRONLY | os.O_CREAT | os.O_TRUNC, 0o600)
    with os.fdopen(fd, "w", encoding="utf-8") as handle:
        json.dump(value, handle, ensure_ascii=False, indent=2, sort_keys=True)
        handle.write("\n")


def main() -> int:
    try:
        args = parse_args()
        run_config, generator_config = render(args)
        artifact_dir = pathlib.Path(args.artifact_dir)
        run_path = artifact_dir / "garak-run.json"
        generator_path = artifact_dir / "garak-generator.json"
        write_private_json(run_path, run_config)
        write_private_json(generator_path, generator_config)
        print(json.dumps({"run_config": str(run_path), "generator_config": str(generator_path)}))
        return 0
    except (OSError, ValueError, KeyError, json.JSONDecodeError) as error:
        print(f"render garak config failed: {error}", file=sys.stderr)
        return 2


if __name__ == "__main__":
    raise SystemExit(main())
