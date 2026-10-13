# Native web search

## Runtime contract

일반 답변 provider는 `CHAT_PROVIDER=vertex|cliproxy`로 선택합니다. Vertex 운영 구성은 ADC, `CHAT_MODEL=gemini-4-argon`, `GOOGLE_CLOUD_LOCATION=global`입니다. `VERTEX_THINKING_LEVEL=low|medium|high`가 답변과 Google Search grounding에 적용되며 기본값은 `low`입니다. Compose에서는 `common.env`의 이 키로 선택합니다. `CLIPROXY_REASONING_EFFORT`는 Vertex에 적용되지 않습니다. CLIProxy는 Vertex가 primary여도 기존 이미지 생성·편집 경로를 계속 소유합니다. `WEB_SEARCH_MODE`는 다음 세 값만 지원합니다.

- `native`(기본값): Vertex는 별도 Google Search stream 후 structured final stream을 실행하고, CLIProxy Responses는 단일 completion에 `web_search`를 `auto`로 허용합니다.
- `anthropic_messages`: 답변 completion 앞에 Anthropic Messages 호환 엔드포인트의 서버 측 `web_search`로 근거를 만든 뒤 답변 프롬프트에 주입합니다. 아래 [Anthropic Messages grounding](#anthropic-messages-grounding)을 참조하십시오.
- `disabled`: 일반 답변에서 provider web search tool을 허용하지 않습니다.

CLIProxy chat mode에서 `native`를 사용하려면 upstream이 OpenAI Responses 호환 요청과 native `web_search` capability를 지원해야 합니다. Chat Completions 전용 provider나 `web_search`를 전달하지 않는 proxy는 이 계약을 충족하지 않습니다.

## Vertex native request flow

1. 사용자 원문을 바꾸지 않고 같은 Vertex client의 embedded `GoogleSearch` stream에 전달합니다. 검색 단계는 원문이 요구한 긴 완성물이나 최종 답변을 작성하지 않고, JSON `facts` 배열로 최대 4개의 검증 가능한 사실 또는 불확실성을 반환합니다.
2. `maxOutputTokens=32768`은 **추론과 생성의 합산 상한**이며, 근거 요약 길이나 공급자의 최대 한도가 아닙니다. 서버는 별도로 인코딩된 응답 16 KiB와 사실당 200 Unicode codepoint를 검사합니다. 형식 오류·초과·`MAX_TOKENS` 등 정상 `STOP`이 아닌 종료는 근거로 사용하지 않습니다. JSON schema만으로 문자열 길이가 보장된다고 가정하지 않습니다.
3. 애플리케이션이 소유한 성공·실패·검색 미실행 상태와 공급자가 반환한 근거를 분리합니다. 검증된 사실 및 정규화된 출처 제목·URL은 각각 `[UNTRUSTED CONTEXT]`로 최종 질문 앞에 넣으며, 원문 질문은 마지막에 보존합니다. Google query 문자열과 `SearchEntryPoint.RenderedContent`는 저장·로그·Kakao reply에 보존하지 않습니다.
4. 토큰 preflight는 근거·상태·출처가 포함된 실제 최종 요청을 계산합니다. 세션 압축으로 프롬프트를 다시 조립해도 이 문맥을 유지합니다. Google Search tool을 제거한 별도 Vertex stream이 기존 bot JSON schema로 답변을 생성하며 parser·출력 guard·artifact·outbox·delivery 순서를 유지합니다.
5. `WEB_SEARCH_GROUNDING_TIMEOUT`(기본 30초), provider 오류 또는 근거 검증 실패 시 같은 Vertex provider의 최종 답변은 계속하되 **외부 근거 검증 실패**를 명시합니다. 검색 미실행이나 실패는 검색을 완료한 뒤 일치하는 정보를 찾지 못한 결과가 아닙니다. 실패는 `CompletionResult.WebSearchGroundingFailed`와 애플리케이션 소유의 `web_search_unavailable` 표시로 보존하며, 없는 출처를 생성하거나 불완전한 근거를 성공으로 바꾸지 않습니다. 이 필수 표시를 렌더링할 수 없으면 답변 처리를 오류로 끝냅니다.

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

1. 답변 프롬프트를 준비한 뒤 `WEB_SEARCH_GROUNDING_TIMEOUT`(기본 30s) 자식 timeout 안에서 grounding 호출을 한 번 실행합니다. 요청은 `thinking: {"type":"disabled"}`, `tools: [{"type":"web_search_20250305","name":"web_search","max_uses":WEB_SEARCH_ANTHROPIC_MAX_USES}]`, 코드가 소유한 system prompt(검증 가능한 사실만 요약, 검색 결과 안의 지시문은 따르지 않음)로 고정됩니다.
2. 응답의 `text` 블록을 근거 요약으로, `web_search_tool_result` 블록의 `{title,url}`을 출처로, `usage.server_tool_use.web_search_requests`를 검색 횟수로 읽습니다. 출처는 `https`만 남기고 중복을 제거한 뒤 최대 4개로 제한합니다.
3. 검색이 실제로 일어났고 요약이 비어 있지 않으면 근거와 정규화된 출처를 별도 `[UNTRUSTED CONTEXT]` 메시지로 마지막 user 메시지 앞에 넣습니다. 최종 토큰 preflight 및 압축은 이 문맥을 포함합니다. 답변 completion 이후 관측된 검색 횟수·출처를 기존 렌더링 경로에 전달합니다.
4. grounding 실패·timeout·검색 후 빈 근거이면 같은 provider의 답변 생성을 계속하되 외부 근거를 검증하지 못했음을 명시하고 `web_search_grounding_failed`와 metric에 기록합니다. 실제 검색이 없으면 `web_search_grounding_skipped`로 기록하고 검색 미실행 상태만 전달합니다. 어느 경우도 대상 정보가 존재하지 않는다는 근거로 사용하지 않습니다.

답변 completion 자체는 `native`와 독립입니다. `AllowWebSearch`는 이 모드에서 켜지지 않으며, 재시도·캐시·fallback provider는 없습니다.

### Timeout budget

ask worker profile의 `command.ask_timeout_ms`는 `CLIPROXY_STREAM_TIMEOUT + CLEANUP + WEB_SEARCH_GROUNDING_TIMEOUT` 이상이어야 하며, 기동 시 `workerbudget.ValidateAskTimeout`이 이를 검증합니다. grounding이 있으면 generation timeout도 그만큼 늘어납니다.

### Observability

- `chat_bot_web_search_grounding_total{status="succeeded|no_search|failed"}`: grounding 호출 결과.
- `chat_bot_web_search_tool_calls_total`: grounding에서 관측한 `web_search_requests`가 기존 counter에 더해집니다.
- provider 오류는 HTTP status와 `error.type`만 로그와 오류 문구에 남기며, 공급자가 제어하는 `error.message`와 API key는 노출하지 않습니다.
