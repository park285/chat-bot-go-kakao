#!/usr/bin/env python3
from __future__ import annotations

import pathlib
import re
import shutil
import subprocess
import sys

ROOT = pathlib.Path(__file__).resolve().parents[1]


def read(path: str) -> str:
    return (ROOT / path).read_text(encoding="utf-8")


def write(path: str, content: str) -> None:
    target = ROOT / path
    target.parent.mkdir(parents=True, exist_ok=True)
    target.write_text(content, encoding="utf-8")
    print(f"updated {path}")


def replace(path: str, old: str, new: str, *, count: int = 1) -> None:
    content = read(path)
    actual = content.count(old)
    if actual < count:
        raise RuntimeError(f"{path}: expected at least {count} occurrences, found {actual}: {old[:120]!r}")
    write(path, content.replace(old, new, count))


def regex_replace(path: str, pattern: str, replacement: str, *, count: int = 1, flags: int = 0) -> None:
    content = read(path)
    updated, actual = re.subn(pattern, replacement, content, count=count, flags=flags)
    if actual != count:
        raise RuntimeError(f"{path}: regex replacement count {actual}, want {count}: {pattern}")
    write(path, updated)


def run(*args: str) -> None:
    print("+", " ".join(args), flush=True)
    subprocess.run(args, cwd=ROOT, check=True)


# Remove temporary source-export material before producing implementation commits.
shutil.rmtree(ROOT / ".agent-export", ignore_errors=True)
try:
    (ROOT / ".agent-workflow-ran").unlink()
except FileNotFoundError:
    pass

# Fixed model and retired allowlist state.
replace(
    "internal/config/config.go",
    'const (\n\tImageBackendIMA2',
    'const (\n\tFixedChatModel           = "gpt-5.6-luna"\n\tImageBackendIMA2',
)
replace(
    "internal/config/config.go",
    '\tAllowedModels      []string      // SESSION_ALLOWED_MODELS (기본: gpt-5.5, gpt-5.4, gpt-5.4-mini, gemini-3.1-pro-preview)\n',
    '\tAllowedModels                  []string // Deprecated compatibility field; always empty.\n\tRetiredAllowedModelsConfigured bool     // stale SESSION_ALLOWED_MODELS(_FILE) presence\n',
)
replace(
    "internal/config/load_bot.go",
    '\tdefaultModelKimi            = "kimi-k2.6"\n\tdefaultModelMini            = "gpt-5.4-mini"\n',
    '\tdefaultModelKimi            = "kimi-k2.6"\n\tdefaultModelMini            = FixedChatModel\n',
)
replace(
    "internal/config/load_bot.go",
    '\n\tif err := applyKimiCLIProxyFallback(cfg); err != nil {\n\t\treturn fmt.Errorf("apply kimi cliproxy fallback: %w", err)\n\t}\n',
    '\n',
)
replace(
    "internal/config/load_bot.go",
    '\tcfg.Session.AllowedModels = envutil.ListWithFallback("SESSION_ALLOWED_MODELS", defaultSessionAllowedModels(cfg.CLIProxyModel))\n',
    '\tcfg.Session.AllowedModels = nil\n\tcfg.Session.RetiredAllowedModelsConfigured = strings.TrimSpace(os.Getenv("SESSION_ALLOWED_MODELS")) != "" || strings.TrimSpace(os.Getenv("SESSION_ALLOWED_MODELS_FILE")) != ""\n',
)
replace(
    "internal/config/validate_bot.go",
    '\tproblems = appendRequiredString(problems, c.CLIProxyModel, "CHAT_MODEL is required")\n',
    '\tproblems = appendRequiredString(problems, c.CLIProxyModel, "CHAT_MODEL is required")\n\tif model := strings.TrimSpace(c.CLIProxyModel); model != "" && model != FixedChatModel {\n\t\tproblems = append(problems, "CHAT_MODEL must be gpt-5.6-luna")\n\t}\n\tif strings.Contains(strings.ToLower(strings.TrimSpace(c.FallbackChatModel)), "grok") {\n\t\tproblems = append(problems, "FALLBACK_CHAT_MODEL must not use Grok")\n\t}\n',
)
replace(
    "internal/config/validate_bot.go",
    '\tproblems = appendSessionModelAliasProblems(problems, c.Session.AllowedModels)\n',
    '\tif c.Session.RetiredAllowedModelsConfigured {\n\t\tproblems = append(problems, "SESSION_ALLOWED_MODELS is retired and must be removed from the rendered environment")\n\t}\n',
)

# All historical !모델 forms now collapse to one read-only command.
regex_replace(
    "internal/bot/parse/subcommands.go",
    r'func parseModelCommand\(rest string\) ParsedCommand \{.*?\n\}',
    'func parseModelCommand(_ string) ParsedCommand {\n\treturn ParsedCommand{Accepted: true, Kind: CommandSessionModel}\n}',
    flags=re.S,
)

write(
    "internal/bot/sessioncmd/session_model_commands.go",
    '''package sessioncmd

import (
\t"context"
\t"strings"

\t"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

const fixedChatModel = "gpt-5.6-luna"

// handleSessionModelCommand reports the immutable primary model. It deliberately
// does not read or write persisted user chat settings.
func (s Controller) handleSessionModelCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
\ts.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.session.model_fixed"), "send_session_model_fixed_message_failed")
}

// Compatibility wrappers keep older command-routing callers harmless while the
// parser collapses every historical shape to CommandSessionModel.
func (s Controller) handleSessionModelSetCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
\ts.handleSessionModelCommand(ctx, meta, parsed)
}

func (s Controller) handleSessionModelResetCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
\ts.handleSessionModelCommand(ctx, meta, parsed)
}

func canonicalModel(input string, allowedModels []string) (string, bool) {
\ttrimmed := strings.TrimSpace(input)
\tfor _, allowed := range allowedModels {
\t\tif strings.EqualFold(strings.TrimSpace(allowed), trimmed) {
\t\t\treturn strings.TrimSpace(allowed), true
\t\t}
\t}
\treturn "", false
}

func allowedSessionModel(model string, allowedModels []string) (string, bool) {
\treturn canonicalModel(model, allowedModels)
}

func userFacingModelNames(models []string) []string {
\tseen := make(map[string]struct{}, len(models))
\tout := make([]string, 0, len(models))
\tfor _, model := range models {
\t\tname := userFacingModelName(model)
\t\tkey := strings.ToLower(name)
\t\tif name == "" {
\t\t\tcontinue
\t\t}
\t\tif _, ok := seen[key]; ok {
\t\t\tcontinue
\t\t}
\t\tseen[key] = struct{}{}
\t\tout = append(out, name)
\t}
\treturn out
}

func userFacingModelName(model string) string {
\treturn strings.TrimSpace(model)
}

func validateUserFacingModelAliases([]string) error { return nil }

var _ = fixedChatModel
''',
)

replace(
    "internal/bot/sessioncmd/service_answer.go",
    '''func (s Controller) loadUserChatSettings(ctx context.Context, meta *messageContext) {
\tif s.Deps.Memory == nil || meta == nil {
\t\treturn
\t}

\tsettings, err := s.Deps.Memory.GetChatSettings(ctx, meta.UserID)
\tif err != nil {
\t\tif s.Deps.Logger != nil {
\t\t\ts.Deps.Logger.Warn("chat_settings_load_failed", slog.Any("error", err), slog.String("user_id", meta.UserID))
\t\t}

\t\treturn
\t}

\tif canonical, ok := allowedSessionModel(settings.Model, s.Deps.SessionAllowedModels); ok {
\t\tmeta.SessionModel = canonical
\t} else if strings.TrimSpace(settings.Model) != "" && len(s.Deps.SessionAllowedModels) > 0 && s.Deps.Logger != nil {
\t\ts.Deps.Logger.Warn("chat_settings_model_ignored",
\t\t\tslog.String("user_id", meta.UserID),
\t\t\tslog.String("model", settings.Model))
\t}
}
''',
    '''func (s Controller) loadUserChatSettings(_ context.Context, meta *messageContext) {
\tif meta == nil {
\t\treturn
\t}

\t// Persisted model/temperature fields remain schema-compatible but are inert.
\tmeta.SessionModel = strings.TrimSpace(s.Deps.DefaultChatModel)
\tmeta.SessionTemperature = nil
}
''',
)

# Fixed status message. Old keys remain temporarily for backward-compatible asset tests.
replace(
    "configs/messages.ko.yml",
    '    model_current: "현재 모델: {Model} (기본: {Default})"\n',
    '    model_fixed: "현재 모델: gpt-5.6-luna (고정)"\n    model_current: "현재 모델: {Model} (기본: {Default})"\n',
)

# Ordinary and image answer requests use the configured immutable primary model.
replace(
    "internal/bot/answer/deps.go",
    '\tLongTermMemoryEnabled   bool\n\tWebSearchResearcher     WebSearchResearcher\n',
    '\tLongTermMemoryEnabled   bool\n\tChatModel               string\n\tWebSearchResearcher     WebSearchResearcher\n',
)
replace(
    "internal/bot/service_runtime_adapters.go",
    '\t\tLongTermMemoryEnabled:   s.longTermMemoryEnabled,\n\t\tWebSearchResearcher:     s.webSearchResearcher,\n',
    '\t\tLongTermMemoryEnabled:   s.longTermMemoryEnabled,\n\t\tChatModel:               s.defaultChatModel,\n\t\tWebSearchResearcher:     s.webSearchResearcher,\n',
)
replace(
    "internal/bot/answer/pipeline.go",
    '\t\t\t\tModel:          meta.SessionModel,\n',
    '\t\t\t\tModel:          s.Deps.ChatModel,\n',
)
replace(
    "internal/bot/image_answer_bridge.go",
    '\t\t\tModel:          meta.SessionModel,\n',
    '\t\t\tModel:          s.defaultChatModel,\n',
)

# Law answers share the configured primary model instead of a hard-coded legacy default.
replace(
    "internal/bot/law/dependencies.go",
    '\tSessions                   SessionStore\n',
    '\tSessions                   SessionStore\n\tChatModel                  string\n',
)
replace(
    "internal/bot/law_adapter.go",
    '\t\tSessions:                   s.sessions,\n',
    '\t\tSessions:                   s.sessions,\n\t\tChatModel:                  s.defaultChatModel,\n',
)
replace(
    "internal/bot/law/generation.go",
    '''func (c Controller) lawCompletionModel() string {
\treturn defaultLawCompletionModel
}
''',
    '''func (c Controller) lawCompletionModel() string {
\treturn strings.TrimSpace(c.Deps.ChatModel)
}
''',
)
replace(
    "internal/bot/law/generation.go",
    '\n\tdefaultLawCompletionModel = "gpt-5.5"\n',
    '\n',
)

# Update focused parser tests to the read-only command contract.
write(
    "internal/bot/parse/parse_part2_test.go",
    '''package parse

import "testing"

func TestParseModelCommandsAreReadOnly(t *testing.T) {
\tt.Parallel()

\tfor _, input := range []string{"!모델", "!모델 gpt-5.6-luna", "!모델 grok-4.5", "!모델 리셋"} {
\t\tt.Run(input, func(t *testing.T) {
\t\t\tt.Parallel()
\t\t\tassertParsedCommand(t, ParseCommand(input), true, CommandSessionModel, "", nil)
\t\t})
\t}

\tassertParsedCommand(t, ParseCommand("!모델설정"), false, "", "", nil)
}

func TestParseTemperatureCommandsAreIgnored(t *testing.T) {
\tt.Parallel()
\tfor _, input := range []string{"!온도 0.7", "!온도 리셋", "!온도설정"} {
\t\tassertParsedCommand(t, ParseCommand(input), false, "", "", nil)
\t}
}
''',
)

# Formatting and compile-only package gate. Behaviour tests are updated in the next stage.
go_files = [str(path.relative_to(ROOT)) for path in ROOT.rglob("*.go") if ".git" not in path.parts]
run("gofmt", "-w", *go_files)
run(
    "go", "test", "-run", "^$",
    "./internal/config",
    "./internal/bot/parse",
    "./internal/bot/sessioncmd",
    "./internal/bot",
    "./internal/bot/law",
    "./internal/app",
    "-count=1",
)

print("fixed Luna compile gate passed")
