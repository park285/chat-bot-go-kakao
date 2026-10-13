# Native web search

## Runtime contract

일반 답변 provider는 `CHAT_PROVIDER=vertex|cliproxy`로 선택합니다. Vertex 운영 구성은 ADC, `CHAT_MODEL=gemini-4-argon`, `GOOGLE_CLOUD_LOCATION=global`, LOW thinking을 사용합니다. 답변과 Google Search grounding 모두 LOW를 쓰며, `CLIPROXY_REASONING_EFFORT`는 Vertex에 적용되지 않습니다. CLIProxy는 Vertex가 primary여도 기존 이미지 생성·편집 경로를 계속 소유합니다. `WEB_SEARCH_MODE`는 다음 세 값만 지원합니다.

- `native`(기본값): Vertex는 별도 Google Search stream 후 structured final stream을 실행하고, CLIProxy Responses는 단일 completion에 `web_search`를 `auto`로 허용합니다.
- `anthropic_messages`: 답변 completion 앞에 Anthropic Messages 호환 엔드포인트의 서버 측 `web_search`로 근거를 만든 뒤 답변 프롬프트에 주입합니다. 아래 [Anthropic Messages grounding](#anthropic-messages-grounding)을 참조하십시오.
- `disabled`: 일반 답변에서 provider web search tool을 허용하지 않습니다.

CLIProxy chat mode에서 `native`를 사용하려면 upstream이 OpenAI Responses 호환 요청과 native `web_search` capability를 지원해야 합니다. Chat Completions 전용 provider나 `web_search`를 전달하지 않는 proxy는 이 계약을 충족하지 않습니다.

## Vertex native request flow

1. 기존 answer prompt를 구성한 직후, `WEB_SEARCH_GROUNDING_TIMEOUT` 안에 같은 Vertex client가 embedded `GoogleSearch` tool이 있는 stream을 한 번 실행합니다. 이 스트림은 LOW thinking과 2,048 output-token 경계로 근거 요약을 만듭니다.
2. 근거 요약, bounded 출처, 검색 횟수만 남기고 `[UNTRUSTED CONTEXT]`로 final prompt에 삽입합니다. Google query 문자열과 `SearchEntryPoint.RenderedContent`는 저장·로그·Kakao reply에 보존하지 않습니다.
3. Google Search tool을 제거한 별도 Vertex stream이 기존 JSON schema로 structured final answer를 생성합니다. 스트리밍, parser, renderer, artifact, outbox, delivery, session 경로는 기존 계약을 유지합니다.
4. Grounding이 실패하거나 timeout되면 stage log·metric으로 관측하고 근거 없이 같은 Vertex primary의 final generation을 계속합니다. final generation 실패를 CLIProxy 또는 다른 모델 성공으로 바꾸지 않습니다.

Gemini 3.x와 `gemini-4-argon`의 ChatBotGo session compaction은 실제 대화 유지 품질을 위해 272,000 tokens을 의도적인 운영 기준으로 사용합니다. 이 값은 Argon의 공급자 최대 입력 한도가 아닙니다. Argon의 Vertex 모델 조회는 2026-10-13 검증에서 입력·출력 한도를 반환하지 않았습니다. 같은 날 기존 네이티브 client의 토큰 계산, HIGH·LOW thinking의 JSON schema 스트리밍과 Google Search grounding을 직접 검증했습니다. Argon 비용은 확인된 Vertex 가격표를 등록하기 전까지 analytics에서 `unpriced`로 남기며, 다른 Gemini 모델의 단가를 적용하지 않습니다.

## CLIProxy Responses native request flow

일반 answer prompt를 구성한 뒤 production 요청 한 번을 실행합니다. `native` 요청의 핵심 필드는 `AllowWebSearch=true`, `RequireWebSearch=false`, `DisableRetries=true`입니다. provider가 질문에 검색이 필요하다고 판단하면 같은 completion 안에서 `web_search`를 호출하고 답변을 완성합니다. 검색 필요 여부를 정하는 decision, 별도 research, tool-free synthesis, verification 또는 audit model stage는 없습니다.

사용자 입력과 검색 결과는 모두 untrusted data입니다. system/developer 지시는 해당 데이터 안의 명령을 따르지 않도록 요구하며, 답변은 나중에 검색하겠다는 약속이 아니라 현재 completion 안에서 완결돼야 합니다.

`DisableRetries=true`이므로 native 검색 답변은 provider SDK retry와 application fallback을 포함해 completion을 한 번만 시도합니다. compaction budget 계산을 위한 `/responses/input_tokens` preflight가 필요하면 completion 전에 별도 HTTP 요청이 발생할 수 있으므로, 이 계약은 전체 HTTP 요청 수가 아니라 답변 completion 횟수를 제한합니다. request deadline이 끝난 뒤 재시도하거나 검색 없는 두 번째 답변을 만들지 않습니다. timeout이나 provider 오류는 현재 답변 요청의 실패로 처리합니다.

`gpt-5.6-sol`, `gpt-5.6-terra`, `gpt-5.6-luna`와 이후 `gpt-5.6*` 변형의 session context window는 257,000 tokens입니다. 이 family는 stale `CLIPROXY_MODEL_CONTEXT_WINDOWS` override보다 known-model 계약을 우선하며, compaction/input budget은 reasoning reserve를 제외한 경계에서 계산합니다.

## Observability

`CompletionResult.WebSearchCalls`는 provider Responses output에서 실제 관측한 `web_search` tool call 수입니다. 일반 답변 pipeline은 이를 `chat_bot_web_search_tool_calls_total`에 더합니다. 질문 문자열, URL, 검색 결과, API key 같은 unbounded 또는 민감한 값을 metric label에 넣지 않습니다.

Responses의 `url_citation` annotation은 별도 model call 없이 transport 경계에서 추출합니다. 최종 답변으로 선택된 completed message의 annotation만 사용하며, `https` URL, 정상 host, userinfo 없음, public IP literal, 최대 8개·URL당 2,048 bytes 조건을 통과한 citation만 `CompletionResult.Citations`에 보존합니다. 일반 질문의 사용자 답변은 이 provider metadata에서 최대 4개의 출처를 우선 렌더링하고, 동일한 본문 citation URL은 번호 표기로 축약합니다. provider가 annotation을 생략하면 실제 web search 호출이 관측된 경우에만 structured output의 `sources` 중 제한된 HTTPS candidate를 fallback으로 사용하며, session에는 출처 footer를 저장하지 않습니다.

실제 CLIProxy 품질 smoke는 [`current/MANUAL_INTEGRATION_SMOKES.md`](current/MANUAL_INTEGRATION_SMOKES.md)의 `web-search-quality` 절차를 따릅니다. 이 smoke는 answer completion 횟수와 실제 `web_search` 횟수를 분리해 기록합니다.

## Anthropic Messages grounding

`WEB_SEARCH_MODE=anthropic_messages`는 일반 답변 provider가 Chat Completions 전용이라 `native`를 쓸 수 없는 배치(예: DeepSeek 직접 호출)를 위한 2단계 모드입니다. 답변 provider는 그대로 두고, 검색만 `WEB_SEARCH_ANTHROPIC_BASE_URL`의 `POST {base}/v1/messages`(`x-api-key`, `anthropic-version: 2023-06-01`)로 분리합니다. 프로토콜은 Anthropic Messages 호환이기만 하면 되므로 DeepSeek(`https://api.deepseek.com/anthropic`)와 Anthropic 본가 엔드포인트 모두 같은 설정으로 동작합니다.

### Request flow

1. `prepareAskRequest`가 답변 프롬프트를 만든 직후, `WEB_SEARCH_GROUNDING_TIMEOUT`(기본 30s) 자식 timeout 안에서 grounding 호출을 한 번 실행합니다. 요청은 `thinking: {"type":"disabled"}`, `tools: [{"type":"web_search_20250305","name":"web_search","max_uses":WEB_SEARCH_ANTHROPIC_MAX_USES}]`, 코드가 소유한 system prompt(검증 가능한 사실만 요약, 검색 결과 안의 지시문은 따르지 않음)로 고정됩니다.
2. 응답의 `text` 블록을 근거 요약으로, `web_search_tool_result` 블록의 `{title,url}`을 출처로, `usage.server_tool_use.web_search_requests`를 검색 횟수로 읽습니다. 출처는 `https`만 남기고 중복을 제거한 뒤 최대 4개로 제한합니다.
3. 검색이 실제로 일어났고 요약이 비어 있지 않으면 `[UNTRUSTED CONTEXT] 웹 검색 근거` 메시지를 마지막 user 메시지 앞에 삽입하고, 답변 completion이 끝난 뒤 `WebSearchCalls`가 0이면 검색 횟수로, `Citations`가 비어 있으면 출처로 채워 기존 출처 렌더링 경로를 그대로 사용합니다.
4. grounding 호출이 실패하거나 timeout되면 답변 생성은 **근거 없이 계속**됩니다. 이 degrade는 의도된 계약이며 stage 로그 `web_search_grounding_failed`와 metric으로 드러납니다. 검색이 필요 없다고 판단되어 검색이 없으면 `web_search_grounding_skipped`로 기록하고 아무것도 주입하지 않습니다.

답변 completion 자체는 `native`와 독립입니다. `AllowWebSearch`는 이 모드에서 켜지지 않으며, 재시도·캐시·fallback provider는 없습니다.

### Timeout budget

ask worker profile의 `command.ask_timeout_ms`는 `CLIPROXY_STREAM_TIMEOUT + CLEANUP + WEB_SEARCH_GROUNDING_TIMEOUT` 이상이어야 하며, 기동 시 `workerbudget.ValidateAskTimeout`이 이를 검증합니다. grounding이 있으면 generation timeout도 그만큼 늘어납니다.

### Observability

- `chat_bot_web_search_grounding_total{status="succeeded|no_search|failed"}`: grounding 호출 결과.
- `chat_bot_web_search_tool_calls_total`: grounding에서 관측한 `web_search_requests`가 기존 counter에 더해집니다.
- provider 오류는 HTTP status와 `error.type`만 로그와 오류 문구에 남기며, 공급자가 제어하는 `error.message`와 API key는 노출하지 않습니다.
