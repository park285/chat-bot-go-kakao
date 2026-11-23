# 수동 통합 스모크 실행 계약

이 저장소에는 운영 대상 또는 외부 provider를 접촉할 수 있어 기본 테스트와 자동 CI에서 의도적으로 제외한 스모크가 있습니다. 이 경로들은 자동화 누락이 아닌 **명시적 수동 전용 검증**이며, 실행자는 대상과 비용·비밀정보 사용을 확인한 뒤 실행해야 합니다.

## 공통 실행기

저장소 루트에서 다음 runner를 사용합니다.

```bash
bash scripts/ci/manual-smokes.sh <live-e2e|llm-role|web-search-quality>
```

runner는 `GOWORK=off`를 강제하고 정확한 테스트 하나만 선택합니다. 일반 `go test ./...` 또는 pre-push gate는 아래 live smoke를 자동 실행하지 않습니다.

## `live-e2e`

서명 웹훅 수신, PostgreSQL durable inbox 소비, Iris reply stub, 빈 캐시 재시작 후 PG 세션 복원·서명 재전송 거부, admin cross-room reset을 통합 태그로 검증합니다.

```bash
TEST_DATABASE_URL=postgres://<user>:<password>@127.0.0.1:<port>/<database>?sslmode=disable \
TEST_VALKEY_ADDR=127.0.0.1:<port> \
  bash scripts/ci/manual-smokes.sh live-e2e
```

계약:

- runner가 `CHATBOT_LIVE_E2E=1`을 설정합니다.
- `TEST_DATABASE_URL`과 `TEST_VALKEY_ADDR`(host:port)는 모두 필수이며, 전용 disposable 인스턴스만 지정합니다.
- 테스트가 소유권을 확인한 PostgreSQL에서 실행별 임시 DB를 만들고 migration과 신규 상태 초기화를 수행합니다. 공유 DB에 미리 DDL을 실행하지 않습니다.
- `scripts/ci/lib/ephemeral-postgres.sh`로 생성한 PostgreSQL은 ownership sentinel로 검증됩니다. 별도로 준비한 disposable PostgreSQL을 사용할 때만 `ALLOW_EXTERNAL_TEST_DB=true`를 명시합니다.
- Valkey도 같은 방식입니다. `scripts/ci/lib/ephemeral-valkey.sh`가 띄운 서버는 DB 0의 ownership sentinel과 `TEST_VALKEY_OWNER_TOKEN`으로 검증되고, 별도로 준비한 disposable Valkey를 사용할 때만 `ALLOW_EXTERNAL_TEST_VALKEY=true`를 명시합니다. 테스트는 논리 DB 2를 시작 전과 종료 후에 비웁니다.
- 테스트 내부의 Iris endpoint는 자체 서명 인증서를 CA로 쓰는 HTTP/3(quic-go) stub이며 실제 Iris 서버를 호출하지 않습니다. SDK의 `http1` transport는 loopback `GET /health`·`/ready` probe 전용이라 `/reply`를 보낼 수 없습니다.
- 테스트는 webhook과 admin 경로에 실제 HTTP 요청을 보내지만 외부 provider나 실제 Iris 서버를 호출하지 않습니다.
- 대상 테스트는 `TestLiveIntegrationWebhookAndAdminCrossRoomFlow` 하나입니다.

## `llm-role`

공식 OpenAI Responses endpoint에 직접 요청을 보내 system/developer/user 권한 계층이 고정 출력 계약을 유지하는지 확인합니다.

```bash
OPENAI_API_KEY_FILE=/run/secrets/openai_api_key \
LLM_ROLE_SMOKE_MODEL=<model> \
  bash scripts/ci/manual-smokes.sh llm-role
```

필수 설정:

- `OPENAI_API_KEY` 또는 `OPENAI_API_KEY_FILE`
- `LLM_ROLE_SMOKE_MODEL`

선택 설정:

- `CHAT_REASONING_EFFORT`
- `AI_TIMEOUT` — 기본 3분

계약:

- runner가 `RUN_LLM_ROLE_SMOKE=true`를 설정합니다.
- 실제 외부 provider를 호출하므로 네트워크 사용, 과금, rate limit이 발생할 수 있습니다.
- 비밀값을 명령행 인자나 로그에 출력하지 않습니다. 가능하면 secret file을 사용합니다.
- 성공 조건은 응답 본문이 정확히 `ROLE_LAYER_OK`인 것입니다.
- 대상 테스트는 `TestInstructionProfileIntegration` 하나입니다.

## `web-search-quality`

선택한 직접 공급자의 native 검색을 production structured answer prompt와 `bot_response` schema로 연결해 대표 질문 10건을 순차 실행합니다. 아래는 `CHAT_PROVIDER=openai` 예시이며 Anthropic·Vertex·Gemini API는 해당 provider의 인증과 모델 설정을 사용합니다. DeepSeek는 native 검색이 없으므로 이 native 품질 smoke의 대상이 아닙니다. 질문군은 원래 장애를 재현하는 회귀 2건과 최신 공식 사실·제품 사양·공공 자료·기술 표준·원 논문·약어 다의성·불확실한 역사 유래를 다루는 일반 품질 8건입니다.

```bash
CHAT_PROVIDER=openai \
OPENAI_API_KEY_FILE=/run/secrets/openai_api_key \
CHAT_MODEL=gpt-5.6-terra \
  bash scripts/ci/manual-smokes.sh web-search-quality
```

계약:

- 각 질문의 production answer 경로는 `AllowWebSearch=true`, `RequireWebSearch=false`, `DisableRetries=true`인 completion 한 번만 사용합니다. 검색은 provider의 `auto` 판단에 맡기며 decision/research/synthesis/verification/audit stage를 추가하지 않습니다.
- 결과는 `NATIVE_WEB_SEARCH_QUALITY_E2E` JSON line으로 기록합니다. 필수 계측은 `answer_duration_ms`, `answer_model_calls`(항상 `1`), provider output에서 센 실제 호출 수인 `answer_web_search_calls`, 최종 answer message에서 검증한 `answer_citation_count`, 구조화 fallback 후보 수인 `answer_source_candidate_count`, `contract_passed`, `quality_verdict`, `quality_reason`입니다. 검색이 필요한 case는 실제 search call과 provider citation 또는 구조화 source candidate가 1개 이상이어야 contract를 통과합니다.
- 품질 판정용 external judge는 production answer 경로와 분리됩니다. `external_judge_model_calls`와 `external_judge_web_search_calls`로 별도 기록되며 `answer_model_calls`에 포함되지 않습니다. judge 입력의 질문·답변과 검색 문서는 untrusted data로 취급합니다.
- 질문별 deadline 이후에는 answer 또는 judge를 retry하지 않습니다. 10건은 동시 실행하지 않고 순차 실행합니다. model call·native search·guard·external judge 계약 실패는 suite를 실패시키며 `quality_verdict=NOT_EVALUATED`로 기록합니다. 별도 audit completion이 없는 production 설계에서 확률적으로 변하는 semantic 품질 판정은 유효한 judge 결과만 summary metric으로 집계합니다.
- 공급자별 `*_API_KEY_FILE`은 `envutil` secret-file 계약으로 읽습니다. provider 오류에 exact API key가 포함돼도 report 전에 `[REDACTED]`로 치환합니다. key를 명령행 인자나 로그로 출력하지 않습니다.
- 이 절차는 실제 외부 provider answer 10회와 별도 external judge 호출을 사용하므로 과금, rate limit, 검색 결과 및 judge 판정 변동이 발생할 수 있습니다. 실행 전 비용 승인이 필요합니다.

## 자동화 경계

`live-e2e`를 주기 실행에 편입하려면 disposable PostgreSQL migration과 Valkey provisioning·cleanup을 CI 생명주기에 함께 묶어야 합니다. `llm-role`, `web-search-quality` 등의 검사를 자동화하려면 repository secret, 허용 provider, 비용 상한, 실행 주기와 실패 대응 정책에 대한 별도 승인이 필요합니다. 승인 전에는 scheduled 또는 PR workflow에 배선하지 않습니다.
