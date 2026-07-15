#!/usr/bin/env python3
from __future__ import annotations

import pathlib
import subprocess

ROOT = pathlib.Path(__file__).resolve().parents[1]
BASE = "59c37ff453bb199fda4714778c1892b9371b2929"


def run(*args: str) -> None:
    print("+", " ".join(args), flush=True)
    subprocess.run(args, cwd=ROOT, check=True)


def patch(path: str, old: str, new: str) -> None:
    target = ROOT / path
    content = target.read_text(encoding="utf-8")
    if new in content:
        return
    if old not in content:
        raise RuntimeError(f"{path}: patch anchor not found: {old[:120]!r}")
    target.write_text(content.replace(old, new, 1), encoding="utf-8")
    print(f"patched {path}")


patch(
    "internal/bot/answer/pipeline.go",
    """\t\t\tif err != nil {
\t\t\t\treturn cliproxy.CompletionResult{}, fmt.Errorf("streaming generation: %w", err)
\t\t\t}

\t\t\treturn answer, nil
""",
    """\t\t\tif err != nil {
\t\t\t\treturn cliproxy.CompletionResult{}, fmt.Errorf("streaming generation: %w", err)
\t\t\t}

\t\t\tanswer, err = s.correctPromiseOnlyAnswer(ctx, &req, answer)
\t\t\tif err != nil {
\t\t\t\treturn cliproxy.CompletionResult{}, fmt.Errorf("ensure complete streamed answer: %w", err)
\t\t\t}

\t\t\treturn answer, nil
""",
)

patch(
    "internal/config/config.go",
    '\tWebSearchModeIsolated    = "isolated"\n',
    '\tWebSearchModeSelectiveIsolated = "selective_isolated"\n',
)
patch(
    "internal/config/config.go",
    """type WebSearchConfig struct {
\tWebSearchMode            string
\tWebSearchResearchTimeout time.Duration
}
""",
    """type WebSearchConfig struct {
\tWebSearchMode            string
\tWebSearchDecisionTimeout time.Duration
\tWebSearchResearchTimeout time.Duration
}
""",
)
patch(
    "internal/config/load_shared.go",
    """func applySharedWebSearchEnvConfig(cfg *Config) {
\tcfg.WebSearchMode = strings.ToLower(strings.TrimSpace(envutil.String("WEB_SEARCH_MODE", WebSearchModeDisabled)))
\tcfg.WebSearchResearchTimeout = envutil.Duration("WEB_SEARCH_RESEARCH_TIMEOUT", 15*time.Second)
}
""",
    """func applySharedWebSearchEnvConfig(cfg *Config) {
\tcfg.WebSearchMode = strings.ToLower(strings.TrimSpace(envutil.String("WEB_SEARCH_MODE", WebSearchModeDisabled)))
\tcfg.WebSearchDecisionTimeout = envutil.Duration("WEB_SEARCH_DECISION_TIMEOUT", 3*time.Second)
\tcfg.WebSearchResearchTimeout = envutil.Duration("WEB_SEARCH_RESEARCH_TIMEOUT", 15*time.Second)
}
""",
)
patch(
    "internal/config/validate_shared.go",
    """func (c *Config) validateWebSearch(problems []string) []string {
\tmode := strings.TrimSpace(c.WebSearchMode)
\tif mode == "" {
\t\tmode = WebSearchModeDisabled
\t}

\tif mode != WebSearchModeDisabled {
\t\tproblems = append(problems, "WEB_SEARCH_MODE must be disabled until trusted fetch is implemented")
\t}

\tif c.WebSearchResearchTimeout < 0 {
\t\tproblems = append(problems, "WEB_SEARCH_RESEARCH_TIMEOUT must be >= 0")
\t}

\treturn problems
}
""",
    """func (c *Config) validateWebSearch(problems []string) []string {
\tmode := strings.TrimSpace(c.WebSearchMode)
\tif mode == "" {
\t\tmode = WebSearchModeDisabled
\t}

\tif mode != WebSearchModeDisabled && mode != WebSearchModeSelectiveIsolated {
\t\tproblems = append(problems, "WEB_SEARCH_MODE must be disabled or selective_isolated")
\t}
\tif c.WebSearchDecisionTimeout < 0 {
\t\tproblems = append(problems, "WEB_SEARCH_DECISION_TIMEOUT must be >= 0")
\t}
\tif c.WebSearchResearchTimeout < 0 {
\t\tproblems = append(problems, "WEB_SEARCH_RESEARCH_TIMEOUT must be >= 0")
\t}

\treturn problems
}
""",
)

changed_go = subprocess.check_output(
    ["git", "diff", "--name-only", BASE, "--", "*.go"],
    cwd=ROOT,
    text=True,
).splitlines()
if changed_go:
    run("gofmt", "-w", *changed_go)

run(
    "go", "test", "-run", "^$",
    "./internal/bot/websearch",
    "./internal/bot/answer",
    "./internal/config",
    "./internal/bot/parse",
    "./internal/bot/sessioncmd",
    "./internal/bot",
    "./internal/bot/law",
    "./internal/app",
    "-count=1",
)
print("selective search compile gate passed")
