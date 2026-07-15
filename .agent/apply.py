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
