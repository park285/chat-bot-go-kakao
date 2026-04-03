# CLAUDE.md

Claude Code entrypoint for `chat-bot-go-kakao`.
Keep this file limited to Claude-specific tool routing and policy deltas.

@AGENTS.md

## Language Steering

- Use English as the default working language for hidden reasoning, private scratch work, planning, and intermediate drafting when those channels are available.
- Produce the final user-facing answer in Korean.
- Preserve code, commands, identifiers, API fields, file paths, and short quoted literals in English when that improves precision.
- Write code comments in Korean.

## Tool Routing

- Search local files first.
- Use `context7` for official library and API documentation.
- Use direct URL fetch when the user already provides a specific URL.
- Use broader web search for current external facts or implementation patterns after local inspection.

## Deployment Boundary

- Use local build and test flows by default.
- Use redeploy scripts only when the user explicitly asks for deployment or restart work.
