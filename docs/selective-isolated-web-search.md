# Selective isolated web search

## Runtime contract

일반 답변의 primary 모델은 `gpt-5.6-luna`로 고정됩니다. 저장된 사용자 model·temperature는 generation 요청에 적용하지 않으며, `!모델` 계열 입력은 현재 고정 모델을 표시하는 읽기 전용 명령으로 처리합니다.

`WEB_SEARCH_MODE`는 다음 두 값만 허용합니다.

- `disabled`: provider web search를 호출하지 않습니다.
- `selective_isolated`: tool-free decision 결과가 검색 필요일 때만 격리된 research 요청을 실행합니다.

관련 timeout은 `WEB_SEARCH_DECISION_TIMEOUT`과 `WEB_SEARCH_RESEARCH_TIMEOUT`으로 설정합니다. `SESSION_ALLOWED_MODELS`와 `SESSION_ALLOWED_MODELS_FILE`은 은퇴한 설정이므로 둘 중 하나라도 설정돼 있으면 기동 검증이 실패합니다.

## Request flow

1. 일반 answer prompt를 구성하고 generation 전 token budget을 확인합니다.
2. decision 요청은 `AllowWebSearch:false`, strict JSON schema, 단일 고정 모델로 실행합니다.
3. `needs_search=true`일 때만 research 요청을 `AllowWebSearch:true`로 실행합니다. 이 요청에는 정규화된 검색 query만 전달하고 session, memory, room/user 식별자는 전달하지 않습니다.
4. provider 결과는 prompt guard와 shape·크기·URL 검증을 거칩니다. 최종 synthesis에는 URL을 제거한 title·excerpt만 `user` role의 untrusted evidence로 전달합니다.
5. 검색 상태와 synthesis 지시는 별도의 `developer` message로 전달합니다. status와 evidence는 token compaction 후에도 각각의 role과 순서를 유지합니다.
6. 최종 synthesis 요청은 항상 `AllowWebSearch:false`입니다. 검증된 citation URL은 Kakao reply에만 붙이며 session storage와 memory capture에는 저장하지 않습니다. citation suffix는 전체 1000 rune 예산 안에서만 구성하며, 예산을 넘기게 만드는 citation은 절단 없이 항목 단위로 생략하고 한 항목도 넣지 못하면 suffix를 붙이지 않습니다.
7. 답변이 `찾아볼게요` 같은 미래 행동 약속만 포함하면, 동일한 tool-free 요청 경계에서 한 번만 교정 generation을 실행합니다.

Decision이나 research가 실패하면 raw provider payload를 로그·synthesis·storage로 전달하지 않습니다. Research 실패 시에는 최신 정보 확인이 불가능하다는 reply-only 표시를 붙이고, 최종 모델에는 trusted failure status만 전달합니다.

## Metrics

다음 Prometheus metric으로 bounded status와 지연시간을 관측합니다.

- `chat_bot_web_search_decision_calls_total`
- `chat_bot_web_search_decision_selected_total`
- `chat_bot_web_search_decision_duration_seconds`
- `chat_bot_web_search_decision_terminal_total`
- `chat_bot_web_search_decision_reason_total`
- `chat_bot_web_search_research_calls_total`
- `chat_bot_web_search_research_duration_seconds`
- `chat_bot_web_search_research_terminal_total`
- `chat_bot_web_search_accepted_sources_total`
- `chat_bot_web_search_rejected_sources_total`
- `chat_bot_answer_promise_correction_calls_total`
- `chat_bot_answer_promise_correction_duration_seconds`
- `chat_bot_answer_promise_correction_terminal_total`

Metric label에는 query, URL, provider payload 같은 unbounded 값을 사용하지 않습니다.
