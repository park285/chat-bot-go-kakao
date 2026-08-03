# Native web search

## Runtime contract

일반 답변 모델의 기본값은 `CHAT_MODEL=gpt-5.6-terra`이며 운영 설정으로 변경할 수 있습니다. 기존 이미지 Responses 생성·필수 grounding 모델은 `IMAGE_GENERATION_MODEL=gpt-5.6-terra`이며 별도로 override할 수 있습니다. `IMAGE_GENERATION_BACKEND=images_api`를 선택하면 API-key Responses의 `IMAGE_API_GROUNDING_MODEL=gpt-5.6-sol`이 `web_search` 시각 사실을 구조화하고, 그 결과를 `IMAGE_API_MODEL`의 `/v1/images/generations` 경로에 전달합니다. `WEB_SEARCH_MODE`는 다음 두 값만 지원합니다.

- `native`(기본값): 일반 답변의 단일 OpenAI Responses completion에 `web_search`를 `auto`로 허용합니다.
- `disabled`: 일반 답변에서 provider web search tool을 허용하지 않습니다.

`native`를 사용하려면 CLIProxy upstream이 OpenAI Responses 호환 요청과 native `web_search` capability를 지원해야 합니다. Chat Completions 전용 provider나 `web_search`를 전달하지 않는 proxy는 이 계약을 충족하지 않습니다.

## Request flow

일반 answer prompt를 구성한 뒤 production 요청 한 번을 실행합니다. `native` 요청의 핵심 필드는 `AllowWebSearch=true`, `RequireWebSearch=false`, `DisableRetries=true`입니다. provider가 질문에 검색이 필요하다고 판단하면 같은 completion 안에서 `web_search`를 호출하고 답변을 완성합니다. 검색 필요 여부를 정하는 decision, 별도 research, tool-free synthesis, verification 또는 audit model stage는 없습니다.

사용자 입력과 검색 결과는 모두 untrusted data입니다. system/developer 지시는 해당 데이터 안의 명령을 따르지 않도록 요구하며, 답변은 나중에 검색하겠다는 약속이 아니라 현재 completion 안에서 완결돼야 합니다.

`DisableRetries=true`이므로 native 검색 답변은 provider SDK retry와 application fallback을 포함해 completion을 한 번만 시도합니다. compaction budget 계산을 위한 `/responses/input_tokens` preflight가 필요하면 completion 전에 별도 HTTP 요청이 발생할 수 있으므로, 이 계약은 전체 HTTP 요청 수가 아니라 답변 completion 횟수를 제한합니다. request deadline이 끝난 뒤 재시도하거나 검색 없는 두 번째 답변을 만들지 않습니다. timeout이나 provider 오류는 현재 답변 요청의 실패로 처리합니다.

`gpt-5.6-sol`, `gpt-5.6-terra`, `gpt-5.6-luna`와 이후 `gpt-5.6*` 변형의 session context window는 257,000 tokens입니다. 이 family는 stale `CLIPROXY_MODEL_CONTEXT_WINDOWS` override보다 known-model 계약을 우선하며, compaction/input budget은 reasoning reserve를 제외한 경계에서 계산합니다.

## Observability

`CompletionResult.WebSearchCalls`는 provider Responses output에서 실제 관측한 `web_search` tool call 수입니다. 일반 답변 pipeline은 이를 `chat_bot_web_search_tool_calls_total`에 더합니다. 질문 문자열, URL, 검색 결과, API key 같은 unbounded 또는 민감한 값을 metric label에 넣지 않습니다.

Responses의 `url_citation` annotation은 별도 model call 없이 transport 경계에서 추출합니다. 최종 답변으로 선택된 completed message의 annotation만 사용하며, `https` URL, 정상 host, userinfo 없음, public IP literal, 최대 8개·URL당 2,048 bytes 조건을 통과한 citation만 `CompletionResult.Citations`에 보존합니다. 일반 질문의 사용자 답변은 이 provider metadata에서 최대 4개의 출처를 우선 렌더링하고, 동일한 본문 citation URL은 번호 표기로 축약합니다. provider가 annotation을 생략하면 실제 web search 호출이 관측된 경우에만 structured output의 `sources` 중 제한된 HTTPS candidate를 fallback으로 사용하며, session에는 출처 footer를 저장하지 않습니다.

실제 CLIProxy 품질 smoke는 [`current/MANUAL_INTEGRATION_SMOKES.md`](current/MANUAL_INTEGRATION_SMOKES.md)의 `web-search-quality` 절차를 따릅니다. 이 smoke는 answer completion 횟수와 실제 `web_search` 횟수를 분리해 기록합니다.
