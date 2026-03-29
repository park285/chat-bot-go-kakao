# CLAUDE.md

Claude Code entrypoint for `chat-bot-go-kakao`.
Keep this file limited to Claude-specific tool routing and policy deltas.

@AGENTS.md

## Tool Routing

- Search local files first.
- Use `context7` for official library and API documentation.
- Use direct URL fetch when the user already provides a specific URL.
- Use broader web search for current external facts or implementation patterns after local inspection.

## Deployment Boundary

- Use local build and test flows by default.
- Use redeploy scripts only when the user explicitly asks for deployment or restart work.
