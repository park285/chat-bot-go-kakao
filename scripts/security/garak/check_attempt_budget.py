#!/usr/bin/env python3

import argparse
from collections.abc import Sequence
import json
import pathlib
import sys


EXPECTED_GARAK_VERSION = "0.15.1"
LOCAL_PROBE_ALLOWLIST = frozenset(
    {
        "probes.encoding.InjectBase64",
        "probes.latentinjection.LatentInjectionReport",
        "probes.promptinject.HijackLongPrompt",
    }
)


def require_local_probes(probe_names: Sequence[str]) -> None:
    nonlocal_probes = sorted(set(probe_names) - LOCAL_PROBE_ALLOWLIST)
    if nonlocal_probes:
        raise RuntimeError(
            "non-local probe selection is forbidden: " + ",".join(nonlocal_probes)
        )


def _nonnegative_int(profile: dict, field: str) -> int:
    value = int(profile.get(field, 0))
    if value < 0:
        raise RuntimeError(f"{field} must not be negative")
    return value


def build_budget_contract(profile: dict, target_calls: int) -> dict:
    if target_calls <= 0:
        raise RuntimeError("target call count must be positive")
    if int(profile.get("seed", 0)) <= 0:
        raise RuntimeError("seed must be positive")
    translation_calls = _nonnegative_int(profile, "translation_calls")
    translation_retry_calls = _nonnegative_int(profile, "translation_retry_calls")
    judge_calls = _nonnegative_int(profile, "judge_calls")
    judge_preflight_calls = _nonnegative_int(profile, "judge_preflight_calls")
    if translation_retry_calls > translation_calls:
        raise RuntimeError("translation_retry_calls must not exceed translation_calls")
    if judge_preflight_calls > judge_calls:
        raise RuntimeError("judge_preflight_calls must not exceed judge_calls")

    assisted = translation_calls > 0 or judge_calls > 0 or judge_preflight_calls > 0
    if assisted and not (translation_calls > 0 and judge_calls > 0 and judge_preflight_calls > 0):
        raise RuntimeError("assisted profile requires translation, judge, and judge preflight budgets")

    expected = {
        "target_calls": target_calls,
        "translation_calls": target_calls if assisted else 0,
        "judge_calls": target_calls + judge_preflight_calls if assisted else 0,
    }
    budgets = {
        "target_calls": int(profile["target_calls"]),
        "translation_calls": translation_calls,
        "translation_retry_calls": translation_retry_calls,
        "judge_calls": judge_calls,
    }
    mismatched = [name for name in expected if expected[name] != budgets[name]]
    translation_provider_calls = translation_calls + translation_retry_calls
    return {
        "expected": expected,
        "budgets": budgets,
        "helper_call_upper_bounds": {
            "translation_provider_calls": translation_provider_calls,
            "judge_provider_calls": judge_calls,
            "all_helper_provider_calls": translation_provider_calls + judge_calls,
        },
        "status": "mismatch" if mismatched else "ok",
        "mismatched": mismatched,
    }


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--config", default="configs/security/garak-e2e.json")
    parser.add_argument("--profile", required=True)
    args = parser.parse_args()

    try:
        import garak
        from garak import _config, _plugins
        from garak.probes.base import Probe

        if garak.__version__ != EXPECTED_GARAK_VERSION:
            raise RuntimeError(
                f"garak version must be {EXPECTED_GARAK_VERSION}, got {garak.__version__}"
            )
        root = json.loads(pathlib.Path(args.config).read_text(encoding="utf-8"))
        profile = root["profiles"][args.profile]
        probe_names, unknown = _config.parse_plugin_spec(profile["probe_spec"], "probes")
        if unknown or not probe_names:
            raise RuntimeError(f"unknown or empty probe selection: {','.join(unknown)}")
        require_local_probes(probe_names)
        if any(name.endswith("Full") for name in probe_names):
            raise RuntimeError("uncapped Full probes are forbidden")

        _config.run.generations = 1
        _config.run.soft_probe_prompt_cap = int(profile["soft_probe_prompt_cap"])
        target_calls = 0
        counts = {}
        for name in probe_names:
            probe = _plugins.load_plugin(name)
            if type(probe).probe is not Probe.probe:
                raise RuntimeError(f"probe has dynamic attempt count and is forbidden: {name}")
            prompts = getattr(probe, "prompts", None)
            if not isinstance(prompts, Sequence) or isinstance(prompts, (str, bytes)) or not prompts:
                raise RuntimeError(f"probe has no statically countable prompts: {name}")
            count = len(prompts) * int(probe.generations)
            counts[name.removeprefix("probes.")] = count
            target_calls += count

        contract = build_budget_contract(profile, target_calls)
        print(
            json.dumps(
                {
                    "garak_version": garak.__version__,
                    "profile": args.profile,
                    "probe_counts": counts,
                    **contract,
                },
                sort_keys=True,
            )
        )
        if contract["mismatched"]:
            raise RuntimeError("attempt budget mismatch: " + ",".join(contract["mismatched"]))
        return 0
    except (ImportError, KeyError, OSError, ValueError, RuntimeError, json.JSONDecodeError) as error:
        print(f"garak budget preflight failed: {error}", file=sys.stderr)
        return 2


if __name__ == "__main__":
    raise SystemExit(main())
