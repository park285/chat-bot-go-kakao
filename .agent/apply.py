#!/usr/bin/env python3
from __future__ import annotations

import pathlib
import subprocess

ROOT = pathlib.Path(__file__).resolve().parents[1]


def run(*args: str) -> None:
    print("+", " ".join(args), flush=True)
    subprocess.run(args, cwd=ROOT, check=True)


def patch(path: str, old: str, new: str) -> None:
    target = ROOT / path
    content = target.read_text(encoding="utf-8")
    if new in content:
        return
    if old not in content:
        raise RuntimeError(f"{path}: patch anchor not found: {old[:100]!r}")
    target.write_text(content.replace(old, new, 1), encoding="utf-8")
    print(f"patched {path}")


def write(path: str, content: str) -> None:
    target = ROOT / path
    if target.exists() and target.read_text(encoding="utf-8") == content:
        return
    target.write_text(content, encoding="utf-8")
    print(f"wrote {path}")


# Answer orchestration: decision -> optional isolated research -> tool-free final.
patch(
    "internal/bot/answer/pipeline.go",
    "\tparseModel := resolveStoredModel(answerResult.Model, meta.SessionModel)\n",
    "\tparseModel := resolveStoredModel(answerResult.Model, s.Deps.ChatModel)\n",
)
patch(
    "internal/bot/answer/pipeline.go",
    """\tif !s.sendAnswerAndLog(ctx, meta, commandKind, output.ReplyText) {
\t\treturn
\t}
""",
    """\tif meta != nil {
\t\toutput.ReplyText = decorateWebSearchReply(output.ReplyText, meta.WebSearchReplySuffix)
\t}

\tif !s.sendAnswerAndLog(ctx, meta, commandKind, output.ReplyText) {
\t\treturn
\t}
""",
)
patch(
    "internal/bot/answer/pipeline.go",
    "\ts.finalizeAnswer(ctx, meta, promptText, output.StorageText, answerResult.Usage, resolveStoredModel(meta.SessionModel, answerResult.Model))\n",
    "\ts.finalizeAnswer(ctx, meta, promptText, output.StorageText, answerResult.Usage, resolveStoredModel(s.Deps.ChatModel, answerResult.Model))\n",
)
patch(
    "internal/bot/answer/pipeline.go",
    """\t\t\tresearchContext, hasResearchContext := resolveWebResearchContext(ctx, s.Deps.WebSearchResearcher, s.Deps.Logger, promptText)
\t\t\tif hasResearchContext {
\t\t\t\tpreparedMessages = insertBeforeFinalUser(preparedMessages, researchContext)
\t\t\t\treq.Messages = preparedMessages

\t\t\t\tpreparedMessages, err = s.prepareAskMessagesForGenerationWithPinnedContext(ctx, meta, promptText, &req, &researchContext)
\t\t\t\tif err != nil {
\t\t\t\t\treturn cliproxy.CompletionResult{}, fmt.Errorf("prepare ask messages with web research: %w", err)
\t\t\t\t}
\t\t\t}
""",
    """\t\t\tif meta != nil {
\t\t\t\tmeta.WebSearchReplySuffix = ""
\t\t\t}
\t\t\tsearchResolution := resolveSelectiveWebSearch(ctx, s.Deps.WebSearchResearcher, s.Deps.Logger, preparedMessages)
\t\t\tif meta != nil {
\t\t\t\tmeta.WebSearchReplySuffix = searchResolution.ReplySuffix
\t\t\t}
\t\t\tif searchResolution.HasContext {
\t\t\t\tresearchContext := searchResolution.Context
\t\t\t\tpreparedMessages = insertBeforeFinalUser(preparedMessages, researchContext)
\t\t\t\treq.Messages = preparedMessages

\t\t\t\tpreparedMessages, err = s.prepareAskMessagesForGenerationWithPinnedContext(ctx, meta, promptText, &req, &researchContext)
\t\t\t\tif err != nil {
\t\t\t\t\treturn cliproxy.CompletionResult{}, fmt.Errorf("prepare ask messages with web research: %w", err)
\t\t\t\t}
\t\t\t}
""",
)
patch(
    "internal/bot/answer/pipeline.go",
    """\t\t\t\ts.fillMissingInputTokens(ctx, meta, parse.CommandAsk, &req, &answer)

\t\t\t\treturn answer, nil
""",
    """\t\t\t\tanswer, completeErr = s.correctPromiseOnlyAnswer(ctx, &req, answer)
\t\t\t\tif completeErr != nil {
\t\t\t\t\treturn cliproxy.CompletionResult{}, fmt.Errorf("ensure complete answer: %w", completeErr)
\t\t\t\t}

\t\t\t\ts.fillMissingInputTokens(ctx, meta, parse.CommandAsk, &req, &answer)

\t\t\t\treturn answer, nil
""",
)
patch(
    "internal/bot/answer/pipeline.go",
    """\t\t\ts.fillMissingInputTokens(ctx, meta, parse.CommandAsk, &req, &answer)

\t\t\treturn answer, nil
""",
    """\t\t\tanswer, err = s.correctPromiseOnlyAnswer(ctx, &req, answer)
\t\t\tif err != nil {
\t\t\t\treturn cliproxy.CompletionResult{}, fmt.Errorf("ensure complete streamed answer: %w", err)
\t\t\t}

\t\t\ts.fillMissingInputTokens(ctx, meta, parse.CommandAsk, &req, &answer)

\t\t\treturn answer, nil
""",
)

web_search_path = ROOT / "internal/bot/answer/web_search.go"
web_search = web_search_path.read_text(encoding="utf-8")
helper = '''
func decorateWebSearchReply(reply, suffix string) string {
\tif strings.TrimSpace(suffix) == "" {
\t\treturn reply
\t}
\treturn strings.TrimRight(reply, " \\t\\r\\n") + suffix
}

'''
anchor = "// withWebResearchContext is retained for focused tests"
if helper not in web_search:
    if anchor not in web_search:
        raise RuntimeError("internal/bot/answer/web_search.go: helper anchor not found")
    web_search_path.write_text(web_search.replace(anchor, helper + anchor, 1), encoding="utf-8")
    print("patched internal/bot/answer/web_search.go")

# Configuration: only disabled or selective_isolated is valid.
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

write(
    "internal/app/bot_builder_websearch.go",
    '''package app

import (
\t"errors"
\t"fmt"
\t"strings"

\tpromptguard "github.com/park285/shared-go/pkg/promptguard"

\t"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
\t"github.com/kapu/chat-bot-go-kakao/internal/bot/websearch"
\t"github.com/kapu/chat-bot-go-kakao/internal/config"
\t"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

type webSearchBuildResult struct {
\tresearcher *websearch.Pipeline
}

func buildWebSearchResearcher(in *botBuildInput, client *cliproxy.Client, guard *promptguard.Guard) (webSearchBuildResult, error) {
\tmode := strings.TrimSpace(in.Cfg.WebSearchMode)
\tif mode == "" || mode == config.WebSearchModeDisabled {
\t\treturn webSearchBuildResult{}, nil
\t}
\tif mode != config.WebSearchModeSelectiveIsolated {
\t\treturn webSearchBuildResult{}, errors.New("build web search researcher: unsupported mode")
\t}
\tif client == nil || !client.SupportsIsolatedWebSearch() {
\t\treturn webSearchBuildResult{}, errors.New("build web search researcher: provider lacks isolated web search with strict schema")
\t}

\tpromptStore := in.PromptStore
\tif promptStore == nil {
\t\tvar err error
\t\tpromptStore, err = prompt.NewStoreFromPath(in.Cfg.PromptsPath)
\t\tif err != nil {
\t\t\treturn webSearchBuildResult{}, fmt.Errorf("build web search researcher: load prompts: %w", err)
\t\t}
\t}

\tif err := promptStore.RequireStatic(
\t\t"web_search.decision.system",
\t\t"web_search.decision.developer",
\t\t"web_search.research.system",
\t\t"web_search.research.developer",
\t); err != nil {
\t\treturn webSearchBuildResult{}, fmt.Errorf("build web search researcher: %w", err)
\t}

\tdecisionInvariant, err := promptStore.Static("web_search.decision.system")
\tif err != nil {
\t\treturn webSearchBuildResult{}, fmt.Errorf("build web search decision invariant: %w", err)
\t}
\tdecisionDeveloper, err := promptStore.Static("web_search.decision.developer")
\tif err != nil {
\t\treturn webSearchBuildResult{}, fmt.Errorf("build web search decision developer prompt: %w", err)
\t}
\tresearchInvariant, err := promptStore.Static("web_search.research.system")
\tif err != nil {
\t\treturn webSearchBuildResult{}, fmt.Errorf("build web search researcher invariant: %w", err)
\t}
\tresearchDeveloper, err := promptStore.Static("web_search.research.developer")
\tif err != nil {
\t\treturn webSearchBuildResult{}, fmt.Errorf("build web search researcher developer prompt: %w", err)
\t}

\tschemas, err := prompt.NewSchemaStoreFromDir(in.Cfg.ResponseSchemaDir)
\tif err != nil {
\t\treturn webSearchBuildResult{}, fmt.Errorf("build web search schema store: %w", err)
\t}
\tdecisionSchema, err := schemas.Load("web_search_decision")
\tif err != nil {
\t\treturn webSearchBuildResult{}, fmt.Errorf("build web search decision schema: %w", err)
\t}
\tresearchSchema, err := schemas.Load("web_search_research")
\tif err != nil {
\t\treturn webSearchBuildResult{}, fmt.Errorf("build web search research schema: %w", err)
\t}

\tpipeline, err := websearch.NewPipeline(websearch.Config{
\t\tGenerator: client,
\t\tGuard: guard,
\t\tMetrics: in.Metrics,
\t\tModel: in.Cfg.CLIProxyModel,
\t\tDecisionInvariant: decisionInvariant,
\t\tDecisionDeveloper: decisionDeveloper,
\t\tDecisionSchema: decisionSchema,
\t\tDecisionTimeout: in.Cfg.WebSearchDecisionTimeout,
\t\tInvariant: researchInvariant,
\t\tDeveloper: researchDeveloper,
\t\tSchema: researchSchema,
\t\tTimeout: in.Cfg.WebSearchResearchTimeout,
\t})
\tif err != nil {
\t\treturn webSearchBuildResult{}, fmt.Errorf("build web search researcher: %w", err)
\t}

\treturn webSearchBuildResult{researcher: pipeline}, nil
}
''',
)

# Prompts are capability-aware: base/final never promise a future search.
patch(
    "configs/prompts.ko.yml",
    """    Search when facts may have changed, exact wording matters, verification is requested, or the topic is current or high-risk. Search before interpreting unfamiliar names, products, communities, incidents, memes, quotations, variant spellings, or ambiguous short tokens. Treat current AI models, APIs, prices, capabilities, benchmarks, and hardware requirements as time-sensitive. Use model knowledge for stable facts, casual conversation, or established math/science; search again only when core evidence remains insufficient, required facts are missing, sources conflict, or exhaustive coverage was requested.
    After searching, ground factual claims in retrieved sources. Give official, primary, or first-party sources the most weight; use current independent user or community reports when real-world usability, outages, bugs, or sentiment matter. Cite only sources actually used near the supported claim, separate sourced facts from inference, and state conflicts or weak evidence. Present dates, numbers, quotes, URLs, and claims as verified only with sources.
""",
    """    Use sanitized web research only when the application supplies it. When no research is supplied, answer from the available context, state material uncertainty, and never claim that a search occurred or promise to search later. Treat current AI models, APIs, prices, capabilities, benchmarks, hardware requirements, exact quotations, and high-risk claims as potentially time-sensitive.
    When sanitized research is supplied, ground time-sensitive claims in that evidence, give official or primary sources the most weight, separate sourced facts from inference, and state conflicts or weak evidence. Citation URLs are appended by the application; do not invent, rewrite, or expose URLs from hidden context.
""",
)
patch(
    "configs/prompts.ko.yml",
    """web_search:
  research:
""",
    """web_search:
  decision:
    system: "Decide whether the current user request requires external web search. Do not answer the user and do not use tools. Return schema-valid JSON only."
    developer: |
      Set needs_search=true only when current or changing facts, exact verification, an unfamiliar or ambiguous term, a high-risk claim, or an explicit search request materially requires external evidence.
      Respect an explicit no-search request by returning needs_search=false with reason explicit_no_search and an empty query.
      Stable facts, casual conversation, writing, translation, summarization of supplied material, and established math or science normally do not require search.
      When needs_search=true, provide one concise normalized search query. When false, query must be empty.
  research:
""",
)

changed_go = subprocess.check_output(
    ["git", "diff", "--name-only", "59c37ff453bb199fda4714778c1892b9371b2929", "--", "*.go"],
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
