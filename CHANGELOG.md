# 변경 이력

현재 릴리즈 버전은 루트 `VERSION`에서 관리하고 Git tag는 `v<version>` 형식을 사용합니다.
버전 관리 절차는 [릴리즈 버전 관리](docs/RELEASE_VERSIONING.md)를 따릅니다. 기존
`[날짜-SHA]` 항목은 버전 관리 도입 전의 실제 commit 기준점이며 추정 버전이나 새 tag를
뜻하지 않습니다.

## 미출시

- 빌드, 수동 pre-commit 검사, 전체 pre-push, 수동 보안 워크플로에서 스택 공용 resolver로 golangci-lint와 govulncheck를 준비합니다. 두 도구의 버전은 pre-push 게이트에 고정하고 실행 파일을 바꾸는 환경 변수는 거부합니다.
- 공용 lint 매트릭스는 빌드 제약에서 도출한 구성마다 모듈 전체(`./...`)와 해당 독립 도구를 검사하고, 추적 중인 수기 Go 파일이 검사 범위에서 빠지면 실패합니다. 수동 pre-commit 검사의 `patch` 모드는 스테이징된 트리를 독립 Git 저장소에 복원합니다. 두 모드 모두 외부 `GOFLAGS`의 테스트 필터를 배제하고 privacylog 테스트를 실행하며, 매트릭스 실행 전에 호출자의 Git 인증 설정으로 의존성을 받습니다.
- 공용 lint 설정이 `unsafe` import를 거부합니다(depguard). 이 저장소에는 현재 `unsafe` 사용이 없습니다.

## v13.0.1 - 2026-11-19

- `--no-build --installed-app-only`를 추가했습니다. 릴리스 checkout·후보 OCI는 교체하되 기존 PostgreSQL·PgBouncer·Quadlet·로그의 소스와 마운트는 옮기지 않습니다. v12.1.0의 52개 완료 원장 또는 실제 신규 기준선 head만 writer 정지 전후에 같은 자격과 후보의 `db-migrate --verify`로 수용합니다. migration 실행, 비밀 재발급, role 정합, 인프라 재기동은 없습니다.
- 앱 전환은 동일 bridge·네트워크 서비스와 실제 컨테이너 연결을 확인합니다. 수용 전에는 writer 전용 systemd 정책이 재부팅 기동·자동 restart를 막고, 해당 부팅에서 살아 있는 배포자의 일회용 허가로만 후보를 시작합니다. 이전 이미지·checkout·프로필과 시도 영수증을 보존합니다. 병합될 수 있는 start job을 단독 소유 증거로 해석하지 않으며 결과 불명 시 보상 정지·재시도·롤백을 하지 않습니다. `--app-only`와 `--resume-activation`의 범위는 그대로입니다.

## v13.0.0 - 2026-11-19

- 새 PostgreSQL 설치는 `0055_chatbotgo_baseline.sql` 하나만 실행합니다. 0054까지 완료한 DB는 52개의 기존 영수증과 실제 스키마를 읽기 전용으로 검증하고 데이터와 적용 시각을 유지합니다. `db-migrate --verify`는 빈 DB·부분 적용·혼합 이력·손상된 스키마를 거부합니다.
- 옛 SQL은 이전 릴리스에 보존하고 현재 이미지와 주석 검사 예외에서 제거합니다. 부분 적용 DB는 해당 시점의 데이터와 선행 조건을 확인한 뒤 기존 릴리스로 마저 적용합니다. 새 기준선 DB에 구 migrator를 실행하지 않습니다.

## v12.1.0 - 2026-11-19

- **Iris 웹훅:** Valkey nonce 저장소를 독립 모듈 `github.com/park285/iris-client-go/adapters/valkeydedup v1.0.0`에서 가져옵니다. 루트 SDK는 `v5.2.1`을 유지합니다. 운영 바이너리의 버전·checksum 대조에 어댑터를 포함하며, 개발용 이미지에서만 sibling 소스로 대체합니다. 웹훅 서명과 nonce 중복 거부 동작은 바뀌지 않습니다.
- **Go 의존성:** OpenAI SDK v3.100.0 → v3.103.0, Google GenAI v1.77.0 → v1.79.1, Valkey 클라이언트 v1.0.79 → v1.0.80, `golang.org/x/net` v0.62.0 → v0.63.0으로 갱신합니다. GenAI의 Gemini API 기본 버전이 바뀌어도 앱은 `v1beta`를 명시하고, Vertex는 기존처럼 일반 요청에 `v1`, agentic 영상 요청에 `v1beta1`을 지정합니다. Go 1.27.4·컨테이너 베이스 이미지·DB 스키마는 그대로입니다. 의존성 변경의 Fallback delta: none.
- **CI:** PR 검사와 수동 보안 검사의 `actions/setup-go`를 v7.0.0 → v7.1.0의 전체 커밋 SHA로 갱신합니다. 두 워크플로는 계속 `go.mod`에서 Go 버전을 읽습니다.
- **agentic 영상 모델 목록 제거·거절 시 static 재생성:** 5분 이상 영상은 모델 목록(`SupportsAgenticVideo`) 없이 먼저 agentic으로 보냅니다. 공급자가 출력 전에 `400 INVALID_ARGUMENT`(`Agentic video processing is not enabled`)로 거절하면 모든 영상을 static·프레임 상한으로 바꾸고 입력 예산을 다시 맞춘 뒤 한 번만 다시 생성합니다. context window가 해석되는 모델(등록 모델, `gemini-3.*`, `AI_MODEL_CONTEXT_WINDOWS` 지정)은 agentic 목록 등록 없이 agentic을 씁니다. context window가 없는 새 모델(예: `gemini-4-hydrogen`)의 영상 질문은 여전히 context window 등록이나 지정이 필요합니다. Fallback delta: 예외 1건. trigger는 agentic 영상 요청이 사용량·본문 없이 받은 위 거절, 제한은 질문당 static 재생성 1회와 원래 deadline, 종단은 두 번째 실패의 기존 영상 실패 처리, telemetry는 `video_agentic_rejected_switched_to_static`, 근거는 2026-11-19 Vertex 실측(미지원 4개 모델 거절, 같은 영상 static 성공)입니다. Gemini API 거절 문구는 확인하지 못했으며, 예전에 static으로 처리하던 Gemini API 3.7 Flash의 5분 이상 영상은 문구가 다르면 이제 실패합니다.
- **Gemini 4 Neon 등록·temperature 제거:** `gemini-4-neon`을 Gemini 4 모델 표에 등록합니다. 대화 압축 기준은 272,000 tokens, 입력 허용 한도는 Carbon과 같은 983,040 tokens(통합 1,048,576 − 동기 출력 65,536)입니다. 비용은 2026-11-18 UTC부터 Gemini API·Vertex global 공통 Standard 단가(입력 $3, 캐시 $0.15, thinking 포함 출력 $15 / 1M tokens)로 계산합니다. Vertex·Gemini API 생성·`CountTokens` 요청은 temperature를 더 보내지 않고 모델 기본값을 씁니다. 운영 `CHAT_MODEL`은 바꾸지 않습니다. Vertex Neon은 2026-11-19 실측에서 운영 시스템 지시가 붙은 요청에 검색 출처(`groundingChunks`)를 붙이지 않아, 출처가 structured output `sources` fallback으로만 표시됩니다. Fallback delta: none.

## v12.0.1 - 2026-11-19

- **웹훅 inbox 수락 순서:** shared-go `postgres`를 v1.0.3으로 올려 같은 파티션의 선두를 수락 시각이 아니라 수락 순번(id)으로 고릅니다. DB 수락 시각이 역행해도 뒤에 수락한 웹훅이 처리 중인 앞 웹훅보다 먼저 처리권을 얻지 않습니다. migration 0054가 `pending`·`processing` 행에 `(scope, ordering_key, id)` 부분 인덱스 `idx_iris_webhook_inbox_head_by_id`를 추가하고, 기동 스키마 검증이 이 인덱스의 누락과 다른 열 정의를 거부합니다. 일반 `CREATE INDEX`가 쓰기를 막으므로 점검 창에서 적용합니다. 구현 전환과 롤백은 수락·claim·만료 복구를 멈춘 상태에서 확인 SQL이 0행일 때만 하고, 구·신 worker를 동시에 실행하지 않습니다(`docs/current/runbooks/webhook-inbox.md`). Fallback delta: none.
- **배포 영향:** `scripts/init-db/`와 `deploy/postgres/`의 주석 삭제로 PostgreSQL 설정 digest가 달라집니다. 이 릴리스의 전체 재배포는 writer를 정지한 뒤 `chatbotgo-postgres`를 한 번 재시작합니다. `--app-only`는 migration 0054가 있어 쓸 수 없습니다.
- 결정 기록과 완료된 계획·검토·검증 자료를 폐기했습니다. 과거 결정은 Git 이력에서, 보존한 장애 기록은 `docs/incidents/`에서 확인할 수 있습니다.
- **주석 금지:** 기계 지시문을 뺀 Go·SQL·shell·Python 주석과 doc 주석을 지웠습니다. checksum 원장에 묶인 적용된 migration 30개는 `scripts/ci/sql-immutable-migrations.txt`에 두고 바이트를 유지합니다. pre-push gate가 `bash scripts/ci/verify-tools.sh scan`으로 강제합니다.
- **형식 검증:** `verification/tla/WebhookInbox/`이 webhook inbox의 영속 수락과 응답, 그리고 수락 시각이 역행해도 같은 파티션에 두 처리권이 겹치지 않는지를 TLC 기본 설정 하나로 검사합니다.
- **테스트:** 실제 시간을 기다리던 `time.Sleep` 26곳을 synctest·채널 동기화로 바꾸고 reset 명령 해석 fuzz 대상을 추가했습니다.
- **런타임 검증:** `scripts/verify/chatbotgo-runtime.sh`가 실제 봇·migrator를 일회용 PostgreSQL·Valkey로 구동하고, `docs/feature-map/`이 기능별 검증 경계를 정리합니다.

## v12.0.0 - 2026-11-18

- **게시 의존성:** source·checksum을 검증한 Iris SDK `v5.2.1`, shared root `v2.25.0`, openai `v1.0.1`, postgres `v1.0.2`, transport `v1.0.1`을 고정합니다. core `v1.0.0`은 유지하며 workspace 대체 없이 빌드합니다.

- **Iris 전달 확인:** 텍스트·파일·재시도 이미지 응답은 접수된 `requestId`를 보존하고 이후 일시적인 조회 오류에는 같은 요청의 상태만 재조회합니다. 다른 요청의 영수증과 실패·결과 불명 상태는 성공으로 확정하지 않습니다.
- **수명·입장 제어:** 초기화 중 writer guard 상실에도 작업을 취소하고, 필수 inbox loop가 예기치 않게 종료되면 readiness와 신규 durable 입장을 닫습니다. 기존 finalizer·소유권·종료 예산은 유지합니다.
- **AI 응답·사용량:** Chat Completions의 choice·종료·사용량 snapshot을 검증하고 Responses의 reasoning·tool 호출용 텍스트를 최종 답변으로 사용하지 않습니다. 실패한 생성의 관측된 사용량 영수증은 보존하되 불완전한 본문·이미지는 반환하지 않습니다.
- **정본 경계:** 송신 전용 Iris client 설정을 config owner로 모으고 smoke도 같은 설정·H3 경계를 사용합니다. 평문 렌더링은 shared 정본을 직접 호출하며 logger 기본 경로·초기화 정리 오류 소유를 통합합니다. Toss Retry-After의 초 단위 overflow는 양수 상한으로 제한합니다.
- **배포 안전성:** 재배포를 배타적으로 소유하고 기존 서비스의 state 누락을 새 설치로 오인하지 않습니다. 첫 설치는 unit 게시 전에 writer를 mask하며 설치 실패 복원은 해당 실행이 변경을 시작한 경우에만 수행합니다. 컨테이너 존재 조회 오류는 writer 정지 증거로 사용하지 않습니다.
- **호환·운영:** runtime DB endpoint는 `chatbotgo-pgbouncer:6432`, migration은 직접 `postgres:5432`로 분리한 운영 계약을 main에 합류합니다. 직접 PostgreSQL runtime endpoint를 쓰는 이전 배포 설정은 수용하지 않습니다. 기존 schema·데이터·worker profile·비밀 값은 변경하지 않습니다. Fallback delta: 새 fallback 없이 미확정 상태와 원래 전달 요청을 보존합니다. 운영 승급은 기존 실행 이미지·profile·MCS를 검증한 뒤 별도로 수행합니다.
- **PostgreSQL 배포 계약:** 공통 native PgBouncer `1.26.1-guc1` image를 immutable identity로 검증하고 내부 전용 `chatbotgo-pgbouncer:6432` unit·TLS mount·실제 pool 용량 기반 비밀 없는 설정을 추가합니다. pgx `cache_statement`와 control 예약을 유지하며 runtime/migration endpoint를 분리합니다. 전체·최초 배포는 사전 검사 뒤 writer drain과 pooler 정지를 완료하고 role/auth 정합 → pooler → 현재 runtime 인증 → 직접 migration 순서로 진행합니다. app-only는 infra 변경을 사전 거절하고 writer 정지 뒤 실패에는 자동 rollback 없이 이전 입력을 보존합니다. native 격리 환경에서 prepared backend 교체·동명 동시 사용·재연결, timeout 격리, control 진행과 drain 뒤 인증 회전을 확인했습니다. 운영 비밀·인증서·서비스 변경과 운영 수용은 별도 승인 사항입니다. Fallback delta: none.
- PgBouncer 기동 health가 frontend/backend DNS 공개와 Unix peer 준비를 함께 확인합니다. DNS 차단 중 peer liveness는 성공해도 기동 준비는 실패하는 격리 회귀를 추가하며 SQL 재시도나 timeout 변경은 하지 않습니다.
- 재배포의 bot unmask·기동·최종 검증 실패에는 writer를 다시 mask·정지하고 후보와 이전 복구 입력을 보존합니다. 정지를 확인하지 못하면 원래 실패 코드와 hold 미확인 상태를 보고합니다. PgBouncer 조회 오류를 컨테이너 부재로 오인해 SCRAM 인증 갱신을 진행하던 경로도 차단합니다. 자동 rollback·SQL 재시도는 추가하지 않습니다. Fallback delta: none.
- `db-migrate --check-database-transport`는 runtime 자격으로 `chatbotgo-pgbouncer:6432`만, migration 자격으로 `postgres:5432`만 수용합니다. 두 경로 모두 선택한 호스트에 대한 `verify-full`과 읽을 수 있는 CA를 요구하며 대체 연결은 허용하지 않습니다.
- 배포 이미지의 `configs/`는 빌드 호스트의 umask와 관계없이 디렉터리 `0755`, 일반 파일 `0644`로 설치합니다. Quadlet이 이미지 기본 UID 대신 운영 UID로 실행해도 메시지·프롬프트·스키마를 읽을 수 있습니다. 운영 비밀 마운트의 권한은 바꾸지 않습니다.

## v11.0.1 - 2026-11-18

- **공통 라이브러리 경계:** core·postgres·transport·openai의 신규 모듈 import/pin으로 이전했습니다. 게시·출처 검증을 완료한 root `v2.24.0`, postgres `v1.0.1`, core·transport·openai `v1.0.0`을 사용하며 운영 artifact 승급은 별도입니다.
- **로그·출력 보호:** aggregate 로그를 같은 키의 최소 typed group으로 바꾸고 privacy 필드를 유지합니다. strict 구조화 출력에도 decode 미완료 예외를 제거해 발송·outbox·session 저장 전에 거부합니다. Responses 거절은 empty/refusal 오류 정체성과 breaker 제외를 보존하며 선행 delta를 반환하지 않습니다.
- **DB 사전 검증:** runtime과 같은 pool 옵션으로 두 DB pool의 DSN·CA·예약 용량을 자원 생성 전에 검사합니다. 원격 연결·인증·SQL 검사를 대신하지 않습니다. Fallback delta: 미완료 출력 허용 예외를 제거했으며 새 fallback은 없습니다.
- **빌드 출처:** bot 바이너리의 버전·checksum 대조를 신규 네 shared-go 모듈까지 확장합니다. 게시된 checksum이 없거나 workspace 대체가 섞인 산출물은 계속 배포 전에 거부합니다. 개발용 `bot-workspace`는 root뿐 아니라 core·postgres·transport·openai의 sibling 소스와 manifests도 사용하며, 운영 `bot`의 게시 pin 정책은 유지합니다.

- **의존성:** shared-go v2.22.2로 올렸습니다. shared-go 코드 변경은 없고 의존성만 함께 올라옵니다. 직접 쓰는 openai-go가 v3.100.0이 되며(새 API 필드·이벤트 추가, 고정 schema 값을 `const`로 표현), puddle v2.2.4(pgx 연결 풀)는 `Close`·`Reset` 뒤에 끝난 연결 생성을 폐기합니다. Fallback delta: none.
- **의존성:** shared-go v2.22.1로 올렸습니다. shared-go `logging`이 헤더 자격 증명(`Authorization`·`Proxy-Authorization`·`cookie` 등)의 따옴표 없는 값을 줄 끝까지 가립니다. 이 저장소는 `openaipreset.New`와 `PruneNonce`를 쓰지 않으므로 provider 응답 1 MiB·출력 토큰 상한과 nonce prune 변경은 적용되지 않고, provider 오류 문자열은 저장소의 `providerStatusError` 형식 그대로입니다. Fallback delta: none.

## v11.0.0 - 2026-11-16

- **의존성:** shared-go v2.22.0과 iris-client-go v5.2.0으로 올렸습니다. 이 저장소가 쓰지 않는 shared-go export 삭제와 iris-client-go의 H3 CA 파일 엄격 해석·unspecified 주소 거절이 들어 있습니다. 운영 `iris-ca.pem`은 2026-11-16에 `CERTIFICATE` 블록 하나만 담고 있음을 확인했습니다. 최소 버전 선택으로 quic-go v0.65.0, pgx v5.13.0, openai-go v3.99.0과 golang.org/x/crypto·sync·sys·text도 함께 올라갑니다. goldmark v2.1.16도 같습니다.
- **퇴역 사용자 설정 열 삭제(migration 0053, 파괴적):** `0053_drop_user_preferences_retired_columns.sql`이 사용자 모델·온도 설정 퇴역 뒤 읽거나 쓰는 코드가 없던 `user_preferences.chat_model`·`chat_temperature`를 지웁니다. 런타임 동작은 바뀌지 않고 `user_preferences`에는 쓰레드 답장 설정과 persona만 남습니다. 적용하면 기존 행의 두 값이 영구 삭제되고 이 열을 쓰던 이전 binary로 되돌릴 수 없으므로, writer를 정지한 점검 창에서 migration과 새 binary 교체를 함께 진행하십시오. 운영 적용은 이 변경에 포함되지 않습니다.
- **guard 지표 source 라벨 정리:** `chat_bot_guard_evaluations_total`의 `source` 라벨 허용 목록에서 퇴역한 장기기억 source `retrieved_memory`·`memory_candidate`를 뺐습니다. 이 source로 guard를 호출하는 코드는 이미 없어서 실제로 나가는 지표 계열은 바뀌지 않습니다. 허용 목록은 switch 대신 고정 표로 두어, shared-go가 퇴역 source 상수(`SourceRetrievedMemory`·`SourceMemoryCandidate`·`SourceSimulationState`·`SourceLawContext`)를 지운 다음 버전으로 올려도 그대로 컴파일됩니다.
- **`HANGANG_API_TIMEOUT` 기동 검증과 client 재기본값 제거:** `HANGANG_API_TIMEOUT`이 0 이하이면 이제 `HANGANG_API_TIMEOUT must be > 0`으로 기동을 거절합니다. 이전에는 검증 없이 한강 client가 5초로 바꿔 실행했으므로, 배포 전에 운영 env 값을 확인하십시오(기본값 5초는 그대로). OpenAI·DeepSeek 직접 API client도 0 이하 timeout·연결 수·breaker 값을 1분·3초·2분·90초·20·20·1분·30초·5·1로 조용히 바꾸던 처리를 지우고 생성 오류(`openaicompat client options must be positive: …`)로 거절합니다. 이 값들은 config가 기본값을 정하고 기동 때 양수를 검증하므로 운영 동작은 그대로입니다. Fallback delta: openaicompat 재기본값 10곳과 hangang 재기본값 1곳을 삭제했습니다.
- **`SERVER_PORT` 퇴역:** h2c 서버 제거 뒤 아무것도 읽지 않던 `SERVER_PORT`를 더 읽지 않고 기동 검증(`SERVER_PORT must be positive`)도 하지 않습니다. 운영 env에 남은 `SERVER_PORT` 줄은 무시되므로 고칠 필요가 없습니다. 재배포 helper(`scripts/chatbotgo-redeploy.sh`)는 common·bot env의 필수 키로 `SERVER_PORT`를 더 요구하지 않고, 컨테이너 이미지의 `EXPOSE`에서 `30001/tcp`가 빠집니다. 실제 리스너(`CHATBOTGO_H3_ADDR`, 기본 `:31001`)와 Quadlet `PublishPort`는 그대로입니다.
- **`!한강` 응답 상한 초과 보고:** 2MiB를 넘는 한강 API 응답을 잘라 JSON으로 해석해 `decode response json` 오류로 보고하던 것을 상한 초과 오류(`read response body: httputil: response body exceeds limit: max_bytes=2097152`)로 보고합니다. 상한을 넘는 응답은 상태 코드와 관계없이 이 오류가 됩니다. OpenAI 공급자 오류 본문 읽기도 같은 함수를 쓰며, 64KiB를 넘으면 계속 상태 코드만 남깁니다. 두 경로 모두 상한 아래에서 읽기가 실패하면 오류 문구에 `httputil: read body:`가 한 겹 더 붙습니다.
- **응답 상한 읽기 통일:** Anthropic 웹 검색, OpenAI 입력 토큰 집계, Toss 응답, 이미지 다운로드, skill 정의 파일, Toss OpenAPI 대조 도구의 상한 읽기를 shared-go `httputil.ReadAllLimited`로 바꿨습니다. 상한 초과 오류와 문구는 그대로이고, 상한 아래에서 읽기가 실패하면 오류 문구에 `httputil: read body:`가 한 겹 더 붙습니다. Toss 응답과 OpenAPI 대조 도구는 상한 초과와 close 실패가 겹치면 이제 두 오류를 함께 남깁니다. metrics 리스너의 Bearer 비교는 `httputil.ConstantTimeStringEqual`을 쓰며 인증 결과는 같습니다.
- **`!한강` 실패 오류 문구:** 퇴역한 대체 API를 전제한 `primary` 표기를 지웠습니다. 실패 로그의 오류 문구가 `fetch primary hangang temperature: …` → `fetch hangang temperature: …`, `primary api status …` → `hangang api status …`, `primary api returned empty stations` → `hangang api returned empty stations`로 바뀌고, 상태·빈 응답 오류에는 `fetch … hangang temperature:` 접두가 붙지 않습니다. 조회 동작은 같습니다.
- **mention inbox 설정 검증 위치:** `MENTION_INBOX_RECENT_WINDOW`·`MENTION_INBOX_RETENTION`·`MENTION_INBOX_PRUNE_INTERVAL`의 duration 파싱을 shared-go `envutil.DurationE`로 바꿔 오류 문구가 `envutil: invalid duration env <이름> (invalid syntax)` 형식이 되고 잘못 넣은 값은 문구에 나오지 않습니다. mention inbox 패키지 안에서 0 이하 보존 기간·정리 주기·batch를 30일·24시간·500으로 조용히 바꾸던 처리를 지우고 생성 시 오류로 거절합니다. 설정 기본값과 기동 검증 범위는 config가 계속 소유하므로 운영 동작은 그대로입니다. webhook inbox 재시도 간격은 shared-go `backoff.ComputeExponentialBackoff`와 `irisdurable.RetryBackoffMaxShift`로 계산하며 정상 설정에서 값이 같습니다. Fallback delta: mention inbox 내부 재기본값 3곳을 삭제했습니다.
- **의존성:** shared-go v2.21.0과 iris-client-go v5.1.0으로 올렸습니다. 스택 소비자가 쓰지 않는 export 삭제와 Go 1.27.4 지시어 갱신, 시험 PostgreSQL 플랫폼 고정이 들어 있어 이 저장소의 코드와 실행 동작은 바뀌지 않습니다.
- **writer guard 갱신 시한:** lease 갱신이 갱신 주기(TTL의 1/3) 안에 끝나지 않으면 lease가 아직 남아 있어도 guard를 잃던 결함을 고칩니다. Valkey가 잠깐 멈췄을 때 writer가 불필요하게 물러났습니다. 이제 각 시도와 재시도 대기는 lease 만료 시각까지만 기다리고, 그 안에 갱신하면 guard를 유지합니다.
- **주석 정리:** 영상 처리·발송 확인·Vertex·Gemini 코드에서 중복 설명과 실측 기록을 줄였습니다. 공급자 제약, 프레임 상한의 이유와 추정 오차·실패 의미는 유지하며 실행 동작은 바꾸지 않았습니다.
- **Gemini 4 Carbon 지원:** `CHAT_MODEL=gemini-4-carbon`(2026-11-10 GA)을 Vertex·Gemini API에서 쓸 수 있게 agentic 영상 지원 목록, 대화 압축 기준 272,000 tokens, 입력 허용 한도에 추가했습니다. Carbon은 입력·출력 통합 1,048,576 tokens라 스트리밍 한 구간의 최대 출력 65,536을 뺀 983,040 tokens를 입력 한도로 씁니다(안전 여유를 뺀 허용 한도 964,944). 비용은 공식 가격표가 확인된 Gemini API에만 Argon과 같은 단가($2/$0.1/$10, 2026-12-01부터 두 배)를 적용하고, 가격표에 Carbon이 없는 Vertex 관측은 `unpriced`로 둡니다. 기본·운영 모델은 `gemini-4-argon` 그대로입니다. live smoke(thinking `low`)는 Gemini API에서 두 번 모두 전 항목 통과했습니다(필수 검색 약 46초). Vertex 결과는 불안정합니다. 리팩터링 전 빌드에서는 통과(필수 검색 17.5초)와 4~5분 지연·출처 누락이 섞였고, main 빌드에서는 필수 검색이 18분 뒤 출처 없이 실패했으며 긴 영상 시험이 25분 시험 한도를 넘었습니다. 같은 main 빌드의 Vertex Argon은 전 항목 통과했습니다(필수 검색 23초). Vertex Carbon은 운영 `AI_TIMEOUT=10m` 안에 검색 답변을 내지 못할 수 있어 운영 모델은 Argon으로 둡니다.
- **긴 영상 질문의 사전 압축 미수렴 실패 수정:** 영상 사전 집계가 대화 압축 기준(272k window의 soft 149,600 tokens)을 넘으면, 대화 이력이 약 1만 tokens 이상 남은 세션에서 생성 전 압축 3회가 모두 압축만 하다 `pre-generation compaction did not converge`로 답변이 실패했습니다. 영상이 기준을 넘게 하므로 대화 압축으로는 수렴할 수 없습니다. Vertex는 agentic 영상도 static 전체 크기로 세어 약 25분 이상 영상에서 운영 Argon에도 해당합니다. 이제 영상 요청은 마지막 집계가 입력 허용 한도 안이면 압축된 대화로 생성하고 `pre_generation_compaction_unconverged_video_admitted`를 남깁니다. 한도를 넘는 영상과 영상이 없는 요청의 미수렴은 그대로 실패합니다.
- **의존성:** `google.golang.org/genai` v1.77.0으로 올렸습니다. 우리 생성·집계·영상 경로의 SDK 동작 변화는 없습니다(변경은 함수 응답 part의 `mediaProcessing`과 Interactions 헤더). Gemini API 응답 변환의 `candidates:[null]` panic은 그대로라 panic 경계를 유지합니다.
- **Go 1.27.4 갱신:** 모듈·빌드 이미지·분석 도구의 Go 고정 버전을 올립니다(1.27.3 → 1.27.4).
- **생성 실패 metric 분류:** Vertex·Gemini·Claude 공급자 오류도 본문 없는 공통 상태 오류(`internal/ai.ProviderStatusError`)로 정제해 `chat_bot_llm_generation_failures_total`의 reason이 `generator_error` 대신 `rate_limited`·`provider_4xx`·`provider_5xx`·`transport_error`로 집계되고, `chat_bot_llm_input_tokens_preflight_total`의 사전 집계 실패 reason도 `unknown` 대신 상태별 값이 됩니다. 이 reason 라벨을 쓰는 알림·대시보드를 확인하십시오. 오류 문구는 `<operation> status <code> type=… request_id=…` 형식이며, 형식에 맞지 않는 type·request_id는 버리고 응답 본문은 계속 남기지 않습니다.
- **필수 웹 검색 사후조건:** OpenAI 직접 연동도 `RequireWebSearch` 요청이 완료된 `web_search` 없이 끝나면 `Complete`가 실패합니다(Claude·Vertex와 동일). 그림 grounding 계약과 사용자 문구는 그대로이고 실패 로그 문구만 `complete forced image grounding: openaicompat required web_search was not observed`로 바뀝니다. 이 경우 analytics(`admin_ai_observations`, operation `grounding`)는 Claude·Vertex처럼 `failed`로 기록하고, breaker는 모델 행동으로 보아 계속 공급자 성공으로 집계합니다.
- **mention inbox 보존 정리 복원:** 장기기억 제거(#62) 때 함께 빠졌던 정리 loop를 되살려 `MENTION_INBOX_ENABLED`와 무관하게 기동 직후 한 번, 이후 `MENTION_INBOX_PRUNE_INTERVAL`마다 `MENTION_INBOX_PRUNE_BATCH_SIZE` 단위로 보존 기간(기본 720h)이 지난 항목·claim을 지우고 오래된 pending을 만료합니다. 이에 따라 `MENTION_INBOX_RETENTION`·`MENTION_INBOX_PRUNE_INTERVAL`·`MENTION_INBOX_PRUNE_BATCH_SIZE`는 꺼져 있어도 기동 시 검증하며, 잘못된 값이면 기동을 거절합니다.
- **analytics 보존 정리 분리:** `admin_ai_observations` 정리를 webhook inbox maintenance에서 떼어 app loop가 기동 직후와 5분마다 실행합니다. 주기는 더 이상 `webhook_inbox.prune_interval_ms`를 따르지 않습니다(stack 계약 profile 값 300000과 같음). 실패 로그 `admin_analytics_prune_failed`는 그대로이고 `webhook_inbox_maintenance_cleaner_deadline_exceeded{cleaner=analytics_prune}`는 더 나오지 않습니다.
- **종료 시 공유 자원 보존:** ghost prune·ready cache warmer·Valkey sampler·mention inbox prune·analytics prune loop 중 하나라도 종료 예산 안에 멈추지 않으면 Close가 오류를 반환하고 Iris client·writer guard·pool·metrics·pprof 서버·logger·Valkey를 닫지 않습니다. `ghost_prune_stop_timeout`·`ready_cache_warmer_stop_timeout` 경고는 Close 오류로 바뀌고, 오류 문구는 `stop valkey_observation_sampler`·`stop worker_profile_checker`가 됩니다. webhook inbox queue sampler도 CloseContext에서 join하며, sampler panic은 프로세스를 죽이지 않고 기록됩니다.
- **inbox 지표 label:** `chat_bot_worker_inbox_transitions_total{transition="released"}`와 `chat_bot_worker_inbox_dead_total{reason="outcome_unknown"}`를 노출합니다(idle이면 0).
- **기동 설정 검증:** `READY_TIMEOUT`이 0 이하이면 `READY_TIMEOUT must be > 0`으로 기동을 거절합니다(이전에는 0을 4초로 바꿨습니다). 설정 로드 오류 접두어가 `load bot config: apply …`처럼 짧아지고, `DATABASE_URL` 누락 문장은 한 번만 나옵니다. 사용처가 없던 `CHATBOTGO_H3_QLOG_DIR`는 더 읽지 않습니다.
- **금지 사용자 거절 위치:** 수락된 명령의 금지 확인을 mute 확인 자리 한 곳으로 모아, 금지 사용자의 명령은 사용자 설정·준비 안내 조회 전에 거절합니다. 사용자 응답·수신 로그·직접 첨부 이미지 관찰 저장은 그대로입니다. 금지 사용자 요청에서는 `referenced_context_grounding`·`referenced_image_unavailable` 진단 로그가 남지 않고, 준비 안내 조회 DB 오류가 inbox 재시도 대신 금지 거절이 되며, 금지 확인 없이 조용히 끝나던 일부 명령이 금지 로그와 ignored metric을 한 번 남깁니다.
- **공급자 오류 본문 진단:** 이미지 스트림 실패 이벤트 오류에 텍스트 경로와 같은 형식의 정제된 공급자 code(예: `response.failed (rate_limit_exceeded)`)가 붙습니다. 이미지 생성 요청과 OpenAI 입력 토큰 집계(`/responses/input_tokens`)의 비2xx 응답은 텍스트 경로처럼 오류 본문을 64KiB까지 최대 5초 읽어 정제된 `type`·`code`·`param`·`request_id`만 남깁니다(예: `image generation streaming status 400 type=invalid_request_error code=unknown_parameter param=size request_id=req_x`). 본문이 64KiB를 넘거나 5초 안에 끝나지 않으면 상태 코드만 남기고, 본문 원문은 어떤 오류에도 넣지 않습니다. 입력 토큰 집계는 이전에 4KiB에서 잘라 해석했으므로, 그보다 긴 400류 본문에서는 preflight reason이 `provider_4xx` 대신 `invalid_request`가 될 수 있습니다. 분류·재전송 여부는 그대로입니다.
- **Toss OpenAPI 대조 도구 분리:** `CheckOpenAPISpec`와 검토한 provenance JSON을 `cmd/tossinvest-openapi-check`로 옮겨 production `tossinvest` 패키지가 testdata를 embed하지 않습니다. 도구 사용법과 결과는 같습니다.
- **SSE 규칙 통일:** OpenAI `/responses`의 텍스트·이미지 스트림이 같은 규칙을 씁니다. 실패 판정은 header type을 우선하고 앞뒤 공백을 지운 값으로 비교하며, 실패 이벤트를 만나면 두 경로 모두 즉시 `ErrStreamFailed`로 멈춥니다. 그래서 실패 뒤 이벤트, payload type이 다른 실패 이벤트, 헤더만 있는 비JSON 실패 이벤트는 malformed 대신 `ErrStreamFailed`가 됩니다. 알 수 없는 이벤트는 두 경로 모두 JSON 전체를 엄격히 검증한 뒤 무시하므로, 이미지 스트림에서 범위를 넘는 숫자 같은 잘못된 이벤트는 무시 대신 malformed가 됩니다. 요청하지 않는 partial image 이벤트는 더 해석하지 않습니다. 오류 문구는 하나로 통일되어 이미지 경로의 `image generation` 내부 접두가 빠집니다(예: `invalid image generation [DONE] event` → `invalid [DONE] event`, 텍스트 실패 `streaming response failed:` → `process sse event:`). 바깥 wrap(`consume sse stream:`, `consume image generation sse stream:`)과 breaker 집계는 그대로입니다. `AI_BREAKER_ENABLED=false`일 때도 breaker 사용 시와 같은 wrap 문구(`… breaker: response breaker execute: …`)를 쓰고, Responses preset 기동 실패 문구는 `responses model is empty`·`responses api key is empty`가 됩니다.
- **공급자·모델 불일치 기동 거절:** `CHAT_PROVIDER=openai|deepseek`인데 `CHAT_MODEL`이나 `IMAGE_VISION_MODEL`이 `claude-*`이거나, `CHAT_PROVIDER=anthropic`인데 `claude-*`가 아니면 `validate loaded bot config: … must (not) be a claude-* model when CHAT_PROVIDER=…`로 기동을 거절합니다. 호환 endpoint(`anthropic_compatible`)는 제외합니다.
- **출처 규칙 통일:** OpenAI·Vertex·Gemini API·Claude·`anthropic_messages` 출처와 structured output `sources` 대체 출처가 모두 `websearch.ValidSourceURL`과 `websearch.Result.Normalized`를 씁니다. 공유·문서·벤치마크·예약 IP 대역(100.64.0.0/10, 192.0.2.0/24, 198.18.0.0/15, 240.0.0.0/4, 2001:db8::/32 등)과 zone이 붙은 IPv6, 유니코드 IDN·퍼센트 인코딩 host, `_`·`&`·`<` 같은 문자가 든 host, 잘못된 label은 출처에서 빠집니다(IDN은 punycode `xn--`만 허용). 출처가 모두 빠지면 출처 줄 대신 기존 검색 상태 문구가 나올 수 있습니다. 같은 URL의 첫 제목이 비어 있으면 뒤 항목의 제목으로 채웁니다. OpenAI citation은 최대 4개로 보존하고(표시는 원래 4개), 제목은 256 bytes를 넘으면 자르지 않고 host 이름으로 표시합니다.
- **비동기 정산 순서와 draw 안내:** 일반 명령·이미지·요약도 draw처럼 정산 안내를 보낸 뒤 사용자 잠금을 풀고 inbox를 완료합니다. 그래서 정산 안내가 나가는 동안 같은 사용자의 다음 명령은 `bot.errors.already_processing`을 받을 수 있습니다. draw 유료 작업 admission이 경합으로 거절되면 `already_processing` 한 번만 보내고 `bot.draw.failed`는 더 보내지 않습니다. partition 불변식 실패나 취소로 거절되면 질문 경로처럼 안내 없이 inbox 처리 실패로 재시도합니다. draw 편집 원본 다운로드 실패 오류는 `download draw edit base image: download image: …`가 됩니다.
- **관리 한도 공유:** 같은 관리자 ID의 `/admin/*`, `/ready/runtime`, pprof listener, 채팅 관리 명령이 `ADMIN_RATE_LIMIT`/`ADMIN_RATE_WINDOW` 계수기 하나를 함께 씁니다(README 계약과 일치). 이전에는 표면마다 따로 셌으므로 429가 더 일찍 날 수 있습니다. 429 형식과 `Retry-After`는 같고, HTTP와 채팅 관리 감사 로그는 기록기 하나를 공유합니다.
- **draw 상태 인덱스:** draw 상태 저장이 매번 전체 keyspace를 SCAN하던 것을 쓰기 시점 인덱스로 바꿨습니다. Valkey에 `bot:draw:state:index:expiry`(ZSET), `bot:draw:state:index:bytes`(HASH), `bot:draw:state:index:ready` 키가 생깁니다. 배포 뒤 첫 저장에서 SCAN 재구성을 한 번 하고 이후에는 하지 않습니다. 인덱스를 모르는 이전 binary로 되돌렸다가 다시 올리면 그동안 쓴 상태가 최대 24시간 상한 계산에서 빠지므로, 재배포 때 `bot:draw:state:index:ready`를 지우십시오. cluster 모드 Valkey client는 저장 전에 거절합니다(운영은 standalone·Sentinel).
- **세션 저장소와 생성자 검증:** 세션 저장소는 빈 세션 ID 호출을 `session id is required` 오류로 거절하고, 세션 catalog·logger가 없으면 bot 생성자가 거절합니다. memoryv2는 빈 모델을 `gpt-5.4-nano`로 바꾸지 않고 거절하며, 생성 전 압축의 예산 부재 오류는 `counted-input budget is required but unavailable`이 됩니다. 운영 조립은 항상 이 값을 넣으므로 기동 동작은 같습니다. 배포 전 `SELECT count(*) FROM question_reply_outbox WHERE reply_kind <> 'notice' AND active_session_id = ''`가 0인지 확인하십시오(0이 아니면 그 행은 세션 반영 단계에서 실패해 재시도됩니다). 기동 오류의 중복 접두어도 줄었습니다(예: `build runtime bootstrap: bootstrap valkey: create valkey client: …`, `valkey_bootstrap_retrying`의 error 속성 `create valkey client: <dial error>`).
- **시험 환경 보호:** 실제 Valkey 시험은 `ephemeral-valkey.sh`가 띄운 일회용 서버(소유 표식 일치)이거나 `ALLOW_EXTERNAL_TEST_VALKEY=true`일 때만 전용 DB를 비우고 실행하며, 아니면 실패합니다. pre-push gate는 상속한 `TEST_VALKEY_ADDR`를 이 플래그 없이 거절하고, `manual-smokes.sh live-e2e`는 `VALKEY_URL` 대신 `TEST_VALKEY_ADDR`를 요구합니다. live 통합 테스트는 자체 서명 TLS H3 가짜 Iris로 다시 통과합니다. 스크립트·Dockerfile 문자열만 확인하던 `internal/testsupport/buildcontext`를 지웠고, quadlet bot env는 `CHATBOTGO_H3_QLOG_DIR`를 더 만들지 않습니다.
- **내부 구조 정리:** answer 하위 패키지 통합, Iris reply 전송·다운로드 소유권 이동, 비동기 명령·draw·요약 finalizer 골격 통합, 기능 Runtime 계약 정리, openaicompat SSE 읽기 통합, 세션 Store 범위를 세션 ID 하나로 축소, 보존 정리 SQL을 소유 패키지로 이동, app 테스트 seam을 실물 생성으로 대체, 테스트 전용 분기와 죽은 경로 삭제를 했습니다. 이 구조 정리 자체는 사용자 응답과 wire 형식을 바꾸지 않습니다. 로그로 보이는 차이는 활성 claim 조회 실패 래핑 문구, observed image 조회 실패 로그의 `get observed source records: ` 접두 제거, Claude·Vertex 잘못된 입력 오류 문구와 우선순위, 이미지 분석 생성 실패 로그의 `complete answer: ` 접두입니다. 생성자는 nil answer renderer, 0 이하 진행 안내 지연, 0 이하 세션 한도를 거절하고, artifact 계측의 도달할 수 없던 `status="unavailable"` 값은 없어졌습니다.
- **의존성:** shared-go v2.20.1로 올렸습니다. prompt를 결합한 outputguard가 패딩 없는 base64 토큰의 embedded 문맥 창 평가를 문맥 예산(16MiB)에 과금해, 그런 토큰이 많은 답변·첨부의 누출 검사 시간이 예산에서 멈춥니다(shared-go 측정 128KiB 약 5.6초 → 1.6초). 예산을 넘는 출력은 기존 미완료 처리(`decode_incomplete`)대로 차단합니다.
- **재배포 state 손상 거절:** `quadlet.env`가 있는데 `CHATBOTGO_IMAGE`를 읽지 못하거나 값이 state에 쓸 수 없는 형태(빈 값·공백·따옴표 등)이면 `chatbotgo-redeploy.sh`가 첫 설치로 진행하던 것을 고쳐, unit 설치와 systemd 접근 전에 오류로 끝냅니다. 이전에는 이 상태에서 `--infra-only` 거절이 우회되고 배포된 bot이 mask됐습니다. 파일이 없는 첫 설치 동작은 그대로입니다.
- **`READY_CACHE_TTL=0` 거부:** 0이면 ready 캐시와 warmer가 만들어지지 않아 `/ready`가 계속 503이었습니다. 설정 검증이 이제 0 이하를 `READY_CACHE_TTL must be > 0`으로 거절합니다. 기본값 10초는 그대로입니다.
- **OpenTelemetry tracing 퇴역(Jaeger 퇴역):** OTLP trace export, HTTP·webhook 입장·답변 생성·Iris 전송/확인 span, 로그의 `trace_id`·`span_id` 상관을 제거했습니다. `OTEL_SERVICE_NAME`·`OTEL_SERVICE_VERSION`·`OTEL_ENVIRONMENT`·`OTEL_EXPORTER_OTLP_ENDPOINT`·`OTEL_EXPORTER_OTLP_INSECURE`·`OTEL_TRACE_SAMPLE_RATIO`는 더 읽지 않으며 남은 키는 무시합니다. 관리 API `/admin/status`의 `runtime.traceConfigured`를 뺐습니다(Console은 같은 배포 묶음에서 이 필드를 읽지 않게 바뀝니다). 답변 지연 단계·첫 진행 알림 지표는 그대로입니다. webhook inbox는 `traceparent`를 저장·조회하지 않고, migration `0052`가 `chatbot_webhook_inbox_metadata.traceparent` 열을 지웁니다. claim마다 metadata 행이 있는지 확인하는 검사는 유지합니다. 0052 적용 뒤에는 이 열을 요구하던 이전 binary로 되돌릴 수 없습니다.
- **의존성:** shared-go v2.20.0(OpenTelemetry 계측 제거)과 iris-client-go v5.0.1(OTLP 관련 간접 의존성 제거)로 올렸습니다. 남은 `go.opentelemetry.io` 모듈은 외부 SDK의 간접 의존성뿐입니다.
- **정본 PostgreSQL 이미지 zlib 1.4-r0 빌드로 교체:** helper가 고정하는 정본 PostgreSQL을 Hololive `4a64b7bc` recipe 빌드(`iris-stack-postgres:18.6-gosu-4a64b7bc3…`, zlib `1.4-r0`, CVE-2026-4738)로 바꿨습니다. provenance 검사는 새 revision을 요구하고 gosu `go1.27.3`은 같습니다. PostgreSQL 18.6·데이터 디렉터리·UID는 그대로라 dump 없이 `ALLOW_PG_IMAGE_SWAP=1`로 재생성합니다.
- **검사 정책 정리:** 릴리즈 문서 동기화와 문서 식별자 재등장 검사·해시 목록·pre-push 연결을 지웠습니다. 소비자가 없어진 Python runner·runtime helper·버전 pin도 제거했습니다. SQL migration 안전성·runtime DDL·공유 inbox 쓰기 검사는 제품 결함 경계이므로 유지합니다.
- **미사용 통계 인덱스 검토:** 관측 창이 약 3일인 사용량 0 인덱스 12개는 모두 현행 조회·보존 정리 또는 session 삭제의 FK cascade가 소비하므로 유지합니다. 운영 통계만으로 삭제하지 않습니다.
- **구 binary 호환 경로 퇴역(migration 0051):** 0032 이전 binary는 rollback 대상이 아니므로, 그 binary가 `session_metadata.thread_id`를 UPDATE해 implicit alias를 만들던 경로를 지웠습니다. `thread_id` UPDATE는 이제 `55000`으로 거절하고, 그 경로 전용이던 `bind_session_thread_internal`의 try-lock(`55P03`)과 `lock_session` 인자를 없앴습니다(새 시그니처의 PUBLIC EXECUTE는 같은 migration에서 회수). 현재 binary는 `thread_id`를 바꾸지 않습니다.
- **Podman 전환 보호 검사 제거:** hololive-seoul 이전 수용으로 제거 조건(TODO D단계)을 채운 env 파일 문법 검사(`require_podman_env_file_compatible`), `common.env` 보간·인라인 주석·escape 거부, `POSTGRES_HOST_PORT` 5432 외 거부를 지웠습니다. 값 읽기는 그대로입니다.
- **alias·문서 정리:** `answerOutput` 타입 alias를 지우고 `answercontracts.AnswerOutput`을 직접 씁니다. README의 옛 `X-Iris-Token` 서술과 퇴역 키 목록을 현재 계약으로 고쳤습니다.
- **의존성 갱신:** pgx v5.12.0, grpc v1.85.0, goldmark v2.1.15, yaml v3.0.6로 올렸습니다. 실행 중인 운영 이미지는 다음 배포부터 반영됩니다.
- **PostgreSQL 운영 예산:** hololive-seoul의 컨테이너 한도를 512m, `shared_buffers`를 128MB, `effective_cache_size`를 384MB, `max_connections`를 40으로 맞춥니다. 앱 풀 크기·DB 이미지·자격·권한은 바꾸지 않습니다. 정본 full redeploy가 기존 writer를 정지한 구간에서 DB를 재시작하며, `--app-only`로 이 설정 변경을 우회하지 않습니다.
- **Iris 기동 epoch 인증 동시 전환(파괴적):** SDK import와 pin을 `iris-client-go/v5 v5.0.0`으로 옮깁니다. 보호 호출은 같은 H3/TLS 대상의 `/auth/epoch`를 먼저 확인하고, `401 AUTH_EPOCH_MISMATCH`에서만 원래 deadline·본문·`ClientRequestID`를 유지해 논리 호출당 최대 한 번 새 epoch로 재서명합니다. bootstrap 실패는 보호 요청을 보내지 않으며 구형 인증으로 대체하지 않습니다. 일반 오류의 앱 재시도·결과 불명·파일 소유권·webhook v3·inbox 계약은 유지합니다. 새 Iris와 소비자를 같은 배포 창에서 교체해야 하며, SDK 정식 tag 게시와 공식 Go checksum 생성 전에는 운영 빌드·배포하지 않습니다.
- **이미지 명령 mute 우회 차단:** 첨부·참조·관찰 이미지와 저장된 준비 안내의 조기 반환보다 먼저 명령 mute를 확인합니다. 닉네임 이벤트·비명령 이미지 관찰은 유지합니다.
- **H3 webhook 본문 수신 상한:** 기존 `HTTP_READ_TIMEOUT`을 인증 전 본문 읽기에 적용합니다. FIN 보류 요청은 408로 종료하고 nonce·durable admission을 실행하지 않으며, 본문 완료 후 긴 응답은 제한하지 않습니다.

## v10.0.1 - 2026-11-07

- **Sentinel 무응답 연결 제한:** Sentinel 전용 Dialer에도 일반 Valkey와 같은 5초 연결 제한과 TCP keepalive를 설정했습니다. kapu 중단 시 첫 Sentinel에서 TCP/TLS 연결이 무기한 대기해 45초 bootstrap 예산을 소진하던 경로를 막습니다. 실제 무응답 TLS 연결의 제한을 회귀 검증했고, 첫 주소가 정체된 상태에서도 다음 운영 Sentinel을 통해 읽기 전용 `PING`에 성공했습니다. topology 재조회·쓰기 재시도·데이터·스키마 계약은 변경하지 않습니다.

## v10.0.0 - 2026-11-06

- **Sentinel 허용 목록에서 kt032 제외:** 재배포 helper가 허용하는 Sentinel endpoint 세 개를 kapu(`100.100.1.3`), hololive-seoul(`100.100.1.8`), iris-seoul(`100.100.1.5`)로 바꿨습니다. kt032(`100.86.97.95`)는 2026-11-06 퇴역으로 Valkey HA에서 빠지고 iris-seoul이 세 번째 노드를 맡습니다.
- **스레드 원문 때문의 guard 차단 귀속:** 봇이 스레드 원문을 질문 앞에 자동으로 붙인 질문이 차단되면, 질문자 본인 질문만 다시 검사해 그것도 차단될 때만 위반으로 셉니다. 다른 사람이 쓴 스레드 root 때문에 질문자가 mute되지 않습니다. 직접 고른 답장 인용은 이전처럼 귀속합니다.
- **LaTeX `\not` 재귀 깊이:** `\not` 뒤 피연산자 파싱이 깊이를 한 단계 올립니다. 중첩한 `\not`으로 깊이 상한을 우회하지 못합니다.
- **healthcheck 실패 처리:** bot과 PostgreSQL 모두 `HealthOnFailure=stop`입니다. unhealthy가 되면 SIGKILL 대신 stop signal과 `StopTimeout`(bot 7200초 drain, PostgreSQL 60초)으로 정지한 뒤 `Restart=always`가 다시 띄웁니다. bot `/health`는 H3 서버 응답만 보므로 DB·Valkey 장애로는 재시작되지 않습니다. PostgreSQL healthcheck는 비밀번호 없는 루프백 TLS `pg_isready`만 보고, runtime role의 scram 인증과 `pg_stat_statements`는 재배포 helper가 롤 정합 뒤(`--app-only`는 교체 전) `chatbotgo-postgres-runtime-check.sh`로 확인합니다. 그래서 비밀번호 불일치나 연결 슬롯 고갈이 PostgreSQL 정지로 번지지 않고 배포 실패로 드러납니다.
- **읽기 전용 rootfs의 쓰기 경로:** 모든 unit에 `ReadOnlyTmpfs=false`를 두어 `/run`·`/var/tmp`가 쓰기 가능한 tmpfs가 되지 않게 하고, 모든 tmpfs에 Docker 기본값과 같은 `noexec,nosuid,nodev`를 붙입니다. PostgreSQL은 `ShmSize=` 대신 `Tmpfs=/dev/shm:size=256m`을 쓰고, uid 999 프로세스에 effective·ambient 권한으로 들어가던 `AddCapability`를 지웠습니다(Docker 때도 실효 권한은 0이었습니다).
- **재배포 실패 뒤 복구:** writer 정지 뒤 실패(migration 결과 미상 등)로 bot이 mask된 상태에서도 다음 재배포가 `LoadState=masked`를 생성 실패로 오인하지 않고 진행합니다. 이전 배포 이미지가 없는 첫 설치(`--infra-only` 포함)는 unit을 처음 읽기 전에 bot을 mask해, restore 창의 재부팅이 bot을 먼저 띄우지 않습니다. writer 정지 전 단계(사전 검사, 첫 배포의 PostgreSQL 준비 등)가 실패하면 이전 unit 디렉터리·`quadlet.env`로 되돌리고 daemon-reload합니다. 사전 검사는 후보 `bot-interpolated.env.candidate`를 읽고 bot의 `bot-interpolated.env`는 writer 정지 뒤에만 바꿔, 사전 검사 중 bot이 자동 재시작해도 검증 전 값으로 뜨지 않습니다(Podman은 재시작마다 env 파일을 다시 읽음).
- **`--app-only`의 PostgreSQL 설정 보호:** PostgreSQL unit 원본이나 host 값으로 계산한 설정 digest가 실행 중 PostgreSQL의 label과 다르면 아무것도 바꾸기 전에 거부합니다. 그대로 두면 다음 PostgreSQL 재시작이 검증 없이 그 변경을 적용합니다.
- **env 파일 경로 고정:** `CHATBOTGO_BOT_ENV_FILE`·`CHATBOTGO_MIGRATOR_ENV_FILE` override를 지웠습니다. helper는 unit이 읽는 `/etc/stack-secrets/chatbotgo/bot.env`·`migrator.env`만 검증합니다.
- **trace network 분리:** bot과 사전 검사 컨테이너는 hololive-bot의 `observability-traces.network`에 붙지 않습니다. OTLP 목적지가 tailnet의 kapu Jaeger라 그 network가 필요 없고, hololive 쪽 network 정지가 bot 정지로 번지지 않습니다. Quadlet dry-run도 이 저장소 unit만으로 검증합니다.
- **일일 로그 rollup unit:** `scripts/systemd/chatbotgo-daily-log-rollup.service`의 경로를 hololive-seoul checkout(`/opt/chat-bot-go-kakao`)으로 바꿨습니다. 실행 계정은 logs 소유자인 `ubuntu`입니다.
- `chatbotgo-postgres.container`의 `/var/run/postgresql` tmpfs에서 Podman이 거부하는 `uid=`/`gid=` 대신 `U`(User=999:999로 소유자 지정)를 씁니다. 그대로면 `unknown mount option "uid=999"`로 postgres가 기동하지 못합니다.
- `deploy/docker/Dockerfile`의 build stage 기반 이미지를 `docker.io/library/golang:...` 전체 이름으로 고정했습니다. RHEL 계열 Podman이 short-name 별칭에 따라 이름을 다르게 해석하거나 거부하지 않게 하기 위해서입니다.
- **운영 배포를 rootful Podman + Quadlet로 전환:** `deploy/compose/*`, `scripts/chatbotgo-compose.sh`, `scripts/chatbotgo-host-ready.sh`, `scripts/systemd/chatbot-infra-compose.service`·`chatbotgo-compose.service`를 지우고 `deploy/quadlet/chat-bot-go-kakao/`의 unit(`chatbotgo-postgres`, `chatbotgo-bot`, one-shot `chatbotgo-db-transport-preflight`·`chatbotgo-db-migrate-preflight`·`chatbotgo-bot-preflight`·`chatbotgo-db-migrate`, `chatbotgo.network`, `chatbotgo-pgdata18.volume`)이 대신합니다. `scripts/chatbotgo-redeploy.sh`는 root로만 실행하며 unit을 dry-run으로 검증한 뒤 `/etc/containers/systemd/chat-bot-go-kakao/`에 설치하고, 호스트 값·이미지 ID를 `/var/lib/chat-bot-go-kakao/quadlet.env`에, compose 보간이던 bot env 값을 `bot-interpolated.env`에 씁니다. 사전 검사 → writer 정지 → PostgreSQL·role 정합·PG18 계약 → migration → bot 재생성 순서는 같습니다. 컨테이너 이름은 `chatbotgo-postgres`·`chatbotgo-bot`으로 바뀌고 volume 이름 `chat-bot-go-kakao_pgdata18`은 유지합니다. `pg_hba.conf`는 `deploy/postgres/`로 옮겼습니다. bot은 PostgreSQL과 `After=`로 순서만 맞춥니다. PostgreSQL 재시작이 bot 재시작으로 번지지 않고, PostgreSQL 기동이 한 번 실패해도 bot이 스스로 다시 시도하며, bot이 재시작해도 정비·복원을 위해 멈춘 PostgreSQL을 다시 띄우지 않습니다. 두 서비스는 5초 간격으로 횟수 제한 없이 재시작합니다(`RestartSec=5s`, `StartLimitIntervalSec=0`).
- **자체 Valkey 제거와 Sentinel 전용:** ChatBotGo는 더 이상 Valkey 컨테이너를 띄우지 않고 Valkey HA의 `chatbotgo` Sentinel 그룹만 씁니다. 직접 `VALKEY_URL` 경로는 변경 전에 거부합니다.
- **비밀 전달:** `common.env`는 어느 컨테이너에도 env-file로 넘기지 않습니다. PostgreSQL 비밀번호 4종과 검증한 migration URL은 podman secret(`chatbotgo-postgres-password`, `chatbotgo-db-password`, `chatbotgo-db-migrator-password`, `chatbotgo-postgres-exporter-password`, `chatbotgo-migration-url`)으로만 전달합니다. `bot.env`·`migrator.env`에 podman `--env-file`이 재현하지 못하는 문법(따옴표, 인라인 주석, `${...}`, `export`, `host.docker.internal`)이 있으면 변경 전에 거부합니다. compose에서 쓰던 `host.docker.internal` 별칭은 두지 않습니다. helper가 `common.env`에서 읽는 값은 compose 보간과 같게 셸 환경 값이 빈 값이어도 우선하고, 같은 값을 재현할 수 없는 `$` 보간·인라인 주석·큰따옴표 안 backslash escape는 key 이름만 알리고 거부합니다.
- **재배포 옵션:** `--timeout`·`--skip-health`를 지우고(기동 대기는 unit `TimeoutStartSec`과 `Notify=healthy`), restore 전 빈 DB 준비용 `--infra-only`를 추가했습니다. 이미지 identity는 `sha256:`+podman `.Id`이고 후보·PostgreSQL 이미지 platform은 대상 host의 podman platform과 같아야 합니다. 로그는 json-file 대신 journald로 갑니다. PostgreSQL 메모리는 1g·`shared_buffers=256MB` 초안입니다. `POSTGRES_HOST_PORT`는 5432 외 값을 거부합니다.
- **테스트:** pre-push gate의 ephemeral PostgreSQL·Valkey와 role 분리 통합 테스트는 rootless podman을 씁니다. compose 렌더링·텍스트 검사(topology, observability network, OPS01 unit 텍스트, compose build target, Valkey 재배포 fixture, compose 기반 AI readiness)는 지우고 실제 Quadlet 생성기 기반 자격 분리, bot env 렌더링, 이미지 바인딩·PostgreSQL 교체 가드 행동 테스트로 대체했습니다.
- **컨테이너 user namespace 분리:** 모든 unit이 `UserNS=auto:size=65536`으로 호스트 uid와 겹치지 않는 범위에서 돕니다. bot·migrator가 운영자 로그인 uid(`SUDO_UID`)와 같은 호스트 uid로 돌던 겹침이 사라집니다. 소유자·그룹 권한에 기대는 mount(`pgdata18` volume, `postgres-tls`, `certs`·`secrets`·`worker-profile`·`vertex/adc.json`·`migrator`, `logs`)에는 `:idmap`을 붙여 디스크 소유권을 바꾸지 않고 지금과 같은 권한으로 읽고 씁니다. 호스트 `/etc/subuid`·`/etc/subgid`에 `containers` 범위가 있어야 하고 `CHATBOTGO_UID`·`CHATBOTGO_GID`는 65536 미만이어야 합니다.

## v9.1.1 - 2026-11-03

- **반복 경로의 불변 값 재생성 제거:** markdown 링크 escape Replacer, memoryv2 prompt, 이미지 grounding schema를 호출마다 만들지 않고 한 번만 만듭니다. 고정 SQL은 소유 패키지 `sql.go`에서 `sqlutil.MustQuery`로 한 번 읽습니다(analytics 포함). `privacylog.Ref` 해시를 쓰는 Debug attr은 Debug가 켜졌을 때만 계산합니다. 로그 출력 바이트·key·레벨과 SQL 본문은 같습니다. memoryv2 prompt 파일이 없으면 이제 실행 중 오류가 아니라 컴파일 오류가 납니다.
- **Valkey Lua 스크립트 캐시 사용:** 활성 세션 공개와 관측 이미지 저장 스크립트를 매번 본문째 `EVAL`로 보내지 않고 `EVALSHA`를 먼저 보냅니다. 서버에 스크립트가 없을 때(`NOSCRIPT`)만 본문 `EVAL`로 다시 보내며, 결과를 알 수 없는 오류는 재전송하지 않습니다. 배포 전에 chatbotgo Valkey 계정 ACL에 `evalsha`가 있어야 합니다. 없으면 두 경로가 `NOPERM`으로 실패합니다.
- **의존성:** shared-go v2.19.0(kakaoformat 렌더 할당 축소, 공통 runtime 지표에 `process_cpu_seconds_total` 추가)·iris-client-go v4.0.1(media chunk 응답 해석 할당 축소)로 올렸습니다. 공개 동작은 바뀌지 않고, `/metrics`에 process CPU counter가 하나 늘어납니다.
- **writer lease·세션 포인터·안내 억제를 단일 Valkey 명령으로:** writer lease 갱신은 `SET <key> <token> IFEQ <token> PX <ttl>`, 해제는 `DELIFEQ`로 바꿔 전용 연결의 `WATCH`/`MULTI`/`EXEC` CAS와 연결 오염 처리를 없앴습니다. 갱신 응답이 Null(key 없음·다른 owner)이면 이전처럼 소유권 상실로 종료합니다. 세션 삭제의 active pointer 비교 후 삭제도 프로세스 mutex 아래 `GET`·`DEL` 대신 `DELIFEQ` 한 번으로 수행해, 다른 연결이 그 사이 공개한 새 포인터를 지우지 않습니다. 과부하 안내 1분 억제와 `!도움` 카드 1분 창은 프로세스 메모리 대신 Valkey `SET NX PX`(안내 해제는 `DELIFEQ`)로 옮겨 재시작 뒤에도 이어집니다. 안내 창 확인이 Valkey 오류로 실패하면 안내를 보내고 경고 로그를 남기며, 카드 창 확인이 실패하면 카드 대신 전체 plaintext 도움말을 보내고 throttled로 세지 않습니다. 카드 창은 이제 벽시계 1분 경계가 아니라 첫 허용 시각부터 1분입니다.
- **배포 선행 조건:** `DELIFEQ`는 Valkey 9.0 이상이 필요하고, 세 노드의 `chatbotgo` ACL에 `+delifeq`를 먼저 추가해야 합니다. 빠지면 종료 시 writer lease 해제가 NOPERM으로 실패해 key가 최대 30초 남고, 그동안 재기동이 `ErrWriterGuardHeld`로 거절됩니다. 이전 바이너리 rollback에 필요한 `watch`/`unwatch`는 rollback 창이 끝날 때까지 ACL에 남깁니다.
- **실제 Valkey 시험:** miniredis v2.40.0에는 `DELIFEQ`와 `SET IFEQ`가 없어, 그 서버 의미를 검증하는 시험은 `TEST_VALKEY_ADDR`의 실제 Valkey에서 실행합니다(`internal/testsupport/valkeytest`, 값이 없으면 skip). pre-push gate가 공식 `valkey/valkey` 9.1.2 일회용 컨테이너를 띄워 이 값을 채웁니다. miniredis를 쓰는 나머지 시험은 해제 경로를 지나가도록 `DELIFEQ` 호출 형태만 흉내 냅니다.

## v9.1.0 - 2026-11-02

- **Valkey 영속성·독립 Sentinel 접속:** named `/data` 볼륨과 AOF everysec, TLS-only 계정 분리·최소 ACL을 사용하는 배포 구성을 추가합니다. 직접 TLS 접속과 Sentinel 설정은 상호 배타적이며, 불완전한 설정은 기동 재시도 없이 거절합니다. Sentinel은 같은 client에서 primary를 전환하고 5초마다 topology를 재조회하며, 이전 직접 endpoint로 되돌아가지 않습니다. 데이터 보존 전환·운영 활성화는 별도 배포 절차로 수행합니다.
- **writer lease의 취소 후 연결 오염 수정:** `WATCH` 이후 취소·오류가 나면 전용 연결을 닫습니다. 취소된 context로 `UNWATCH`도 실패한 연결을 재사용하여 다른 key의 정상 소유자를 lease loss로 오판하던 결함을 수정했습니다. 원래 오류와 결과 불명은 유지하며, 권한 확대나 쓰기 재시도는 추가하지 않습니다.
- **Valkey 노드별 메모리·영속성 관측:** 실제 조회한 `valkey_endpoint`를 노출하고 eviction/OOM counter를 노드별로 분리합니다. `INFO persistence`의 AOF 활성화·쓰기/rewrite 상태를 함께 관측하여 장애 전환 뒤 다른 노드의 메모리 한도를 차용하거나 영속성 오류를 정상으로 처리하지 않습니다.
- **범위가 제한된 앱 교체:** `--no-build --app-only`는 실행 중 revision과 migration 입력이 같은 경우에만 기존 infra/schema를 유지하고 bot을 교체합니다. 후보·TLS·프로필/provider·health 검증을 유지하면서 HA 전환에 무관한 PostgreSQL 기동·role 정합·migration을 실행하지 않습니다. root가 다른 사용자 소유 checkout을 조회할 때도 기존 읽기 전용 Git 함수를 사용하며 전역 신뢰 예외나 index 소유권 변경을 만들지 않습니다.

## v9.0.2 - 2026-11-02

- **readiness 확인 주기 완화:** `READY_CACHE_TTL` 기본값을 1초에서 10초로 바꿨습니다. warmer는 TTL/2마다 Valkey·Iris `/ready`·DB 두 풀을 확인하므로, 1초 기본값은 유휴 상태에서도 초당 약 4회의 DB ping과 2회의 Iris 호출을 만들었습니다. 또 실패 평가가 `READY_TIMEOUT`(4초)까지 걸리면 TTL보다 길어 다음 저장 전에 캐시가 만료됩니다. 환경변수로 지정한 값은 그대로 따릅니다.
- **`iris_ready_probe_failed` 로그를 상태 전환 때만 남김:** Iris 재시작 구간에 warmer가 같은 실패를 시간당 최대 191건 남겼습니다. 이제 성공→실패로 바뀔 때 한 번 남기고, 회복하면 그동안 실패한 확인 횟수를 담은 `iris_ready_probe_recovered`를 남깁니다. 관리 채팅의 수동 상태 조회는 그대로 매 실패를 남깁니다.
- **analytics 보존 정리 주기:** `admin_ai_observations` 정리가 maintenance 주기(최대 30초)마다 30일 경계를 스캔했습니다. 한 번에 1,000행까지 지우는 정리라 30초마다 경계를 다시 스캔할 이유가 없으므로 terminal prune과 같은 `prune_interval_ms` 간격으로만 실행합니다. 30일 보존 기간은 바뀌지 않습니다.

## v9.0.1 - 2026-11-02

- **일반채팅 RichText 분기:** 카카오 일반채팅은 RichText 서식을 표시하지 않는데, v8.1.0은 새 Markdown 답변을 방 종류와 무관하게 `SendRichText`로 보냈습니다. 이제 질문 답변 staging·직접 답변·멘션 요약 준비·`!변환` 응답은 오픈채팅만 RichText로 보내고, 일반채팅과 방 유형 미확인 방은 v8.1.0 이전처럼 `plaintext` 렌더러를 거친 일반 텍스트로 보냅니다. 형식은 기존 `rich_text` 열에 저장할 때 고정하므로 재시작·재시도가 같은 wire 요청을 보냅니다. 이미 `rich_text=true`로 저장된 일반채팅 행은 그대로 RichText로 재생합니다. migration은 없습니다.
- **v8.1.0 운영 배포본 합류와 migration 번호 정정:** 운영에 먼저 배포한 v8.1.0(`release/richtext-20261028`, `8a0f5df1d`)의 네이티브 RichText 답변·저장 답변 형식 보존·검색 출처 제목 이스케이프를 v4 SDK 기준 main에 합칩니다. 운영 `schema_migrations`에 `0048_reply_rich_text.sql`이 이미 기록돼 있으므로 이 번호를 고정하고, 어느 운영 DB에도 적용된 적 없는 v9.0.0의 `0048_drop_retired_schema_objects.sql`·`0049_inbox_resolved_state_guard_condition.sql`을 내용 변경 없이 `0049`·`0050`으로 옮깁니다. v9.0.0 태그는 운영 ledger와 migration 번호가 겹치므로 배포하지 않고 다음 릴리스가 대체합니다.
- **PR required check:** `ci` workflow의 `fast-gate`(shell 구문·gofmt)를 `main` 대상 PR에서도 실행하고 `main` ruleset의 required check로 둡니다. 전체 검증은 계속 로컬 pre-push가 소유하며 배포 artifact는 바뀌지 않습니다.

## v9.0.0 - 2026-10-28

- **golang.org/x/net v0.62.0:** artifact HTML 정리(`html.ParseFragment`)가 호출하는 GO-2026-6860(text node 병합의 이차 복잡도)을 해소합니다.
- **iris-client-go v4.0.0·shared-go v2.18.0 동시 이전(파괴적):** 두 의존성을 올리고 import를 `/v4`로 옮깁니다. 바뀌는 동작은 다음과 같습니다.
  - **inbox 저장 형식:** `iris_webhook_inbox.payload`는 Iris 원본 webhook 본문이며 claim 때 `webhook.DecodeMessage`로 복원합니다. 이전 형식 행은 복원에 실패해 수동 검토로 가고 본문이 지워지므로, 배포 전에 [inbox runbook](docs/current/runbooks/webhook-inbox.md)의 `SDK v4 raw-body inbox cutover` 절차로 비종결 행을 0건까지 drain해야 합니다. claim 문 뒤 오류나 trace 조회·수동 검토 전이 실패 시 넘기지 않는 항목은 같은 claim token으로 한 번(5초 시한) 즉시 반납하고, 반납 실패는 원래 오류와 함께 돌려주며 lease 만료가 회수합니다.
  - **inbox 보존:** `NewRepository`가 lease·종단 보존을 필수로 받고, 종단 보존은 Iris admission 보존 168시간보다 길어야 합니다. worker profile `webhook_inbox.terminal_retention_ms`가 604800000(168시간) 이하이면 `--check-worker-profile` 사전 검증과 기동이 모두 실패합니다(허용 범위 604800001..2592000000).
  - **Iris transport:** `IRIS_TRANSPORT`는 `h3`·`http1`만 받습니다. 별칭은 거절하고 scheme·loopback 검증은 SDK가 맡습니다. H3 dial guard의 lenient 초기화를 없애 기동 시 base URL host 해석 실패가 기동 실패가 됩니다. readiness의 Iris `/ready` 확인은 재시도 없이 한 번만 하고 실패를 `iris_ready_probe_failed`로 남깁니다.
  - **퇴역 env 키:** `IRIS_HTTP_DIAL_TIMEOUT_SECONDS`·`IRIS_HTTP_RESP_HEADER_TIMEOUT_SECONDS`·`IRIS_IDLE_CONN_TIMEOUT`·`IRIS_MAX_IDLE_CONNS`·`IRIS_MAX_IDLE_CONNS_PER_HOST`·`CHATBOTGO_HTTP_TRANSPORTS`·`CHATBOTGO_H3_REQUIRE_WEBHOOK`을 읽지 않습니다. inbound listener는 HTTP/3 하나만 남고 h2c 선택 코드는 삭제했습니다. 같은 키의 평문 값과 `_FILE`을 함께 설정하면 기동을 거절합니다.
  - **로그:** `room`·`thread_id`·`session_thread_id`는 shared-go privacy 키로 가리고 `user_id`는 `privacylog.Ref` 해시로 남깁니다. 대시보드·검색어의 `user_id` 원문 비교는 해시 비교로 바꿔야 합니다.
  - **송신:** Iris 송신 옵션에 `threadScope`를 더 넣지 않습니다. 송신 명령 타입(`ReplyCommand`·`MarkdownReplyCommand`·`FileReplyCommand`·`FilePathReplyCommand`·`ImageReplyCommand`)과 staged 답장 계약의 `ThreadScope` 필드도 지웠습니다. Iris semantic hash가 `thread_scope` 원값을 쓰는 동안에는 전환 전 `threadScope=2`로 admission된 답장을 같은 `clientRequestId`로 재발송하면 `CLIENT_REQUEST_ID_PAYLOAD_MISMATCH` 종단 실패가 나므로, `thread_scope`를 정규화한 Iris를 먼저 배포하거나 같은 runbook 절차대로 미전송 reply outbox·mention digest 행을 먼저 drain해야 합니다. referenced reply의 퇴역 alias 키(`srcType`, `src_logId`, `srcMessage` 등)는 이제 따로 거절하지 않고 무시합니다. 정본 키 해석은 바뀌지 않습니다. 메시지·방 타입 상수는 SDK `webhook` 상수를 씁니다.
- **미도달·퇴역 경로 정리(파괴적):** 운영에서 도달하지 않거나 호환만을 위해 남은 경로를 지웁니다.
  - **설정 퇴역:** `IMAGE_GENERATION_GROUNDING`(유효 값 `force` 하나)과 `USER_TEMPLATES_DIR`을 읽지 않습니다. 이미지 생성 전 web search grounding은 항상 강제합니다. 부팅 때 읽고 검증만 하던 `configs/user_templates/*.tmpl`과 `prompt.UserTemplateStore`를 삭제했습니다. 그 결과 developer answer guidance는 프롬프트 저장소만 있으면 항상 붙습니다. 남아 있는 두 env 키는 무시되므로 기동은 막히지 않습니다.
  - **한강 자산:** `HANGANG_COMMENTS_PATH`의 코멘트 자산을 읽지 못하면 기능을 끄고 경고(`hangang_comments_load_failed_feature_disabled`)만 남기던 경로를 지우고 기동을 거절합니다.
  - **내부 정리:** ask grounding을 goroutine 없이 호출 goroutine에서 직접 실행합니다. 결과를 token preflight 전에 주입해야 하므로 원래부터 순차였고, panic은 상위 worker pool의 panic outcome이 맡습니다. sessioncmd의 forwarding export, 호출자 없는 `RunStreamNotifiers`, `types.NormalizeStringSet` alias도 지웠습니다. `CHAT_PROVIDER`·`WEB_SEARCH_MODE`는 `config.ChatProvider`·`config.WebSearchMode` 닫힌 타입으로 `LoadBot`이 한 번만 정규화하고, app 배선·기동 검증·readiness가 각자 하던 재정규화와 빈 값 기본 처리를 `RequiresOpenAIClient`·`HasBuiltinSearchTool`·`RejectsNativeWebSearch`·`UsesSeparateGrounding` 술어로 바꿨습니다. 기본값(`openai`·`native`)은 그대로입니다.
  - **스키마 정리(`0048_drop_retired_schema_objects.sql`):** 읽는 코드가 없던 `session_metadata.summary` 열과 그 `''` dual-write, 소비 쿼리가 없던 `idx_question_reply_outbox_retention`, v4.0.0 이후 rollback용으로만 남긴 `chatbotgo_observed_rooms` 테이블을 한 migration에서 지웁니다. 서비스를 정지한 점검 창에서 `db-migrate` 뒤 새 binary를 기동하므로 인덱스도 `CONCURRENTLY` 없이 지웁니다. 적용 뒤에는 `summary` 열에 쓰던 이전 binary로 되돌릴 수 없고, 운영 적용 전 백업과 `pg_stat_user_indexes`·`pg_stat_user_tables` 읽기 확인이 필요합니다.
  - **AI 사용량 조회:** 생성 경로 통일 전 operation 이름 `generation_stream`을 더 집계하지 않습니다. 30일 보존 기간이 지나는 2026-11-19 이후 배포하거나, 그 전에 배포하면 해당 행 집계가 대시보드에서 빠집니다.
  - **관리자 감사 응답:** `GET /admin/audit` 항목에서 장기기억 시절의 `target.memoryId`와 `details`(`fromScope`·`toScope`)를 지웠습니다. 남은 키는 `action`·`adminUserId`·`createdAt`·`target`(`roomId`·`threadId`·`userId`)입니다. adminchat 감사 출력의 `memory=`도 빠집니다. Valkey에 남은 옛 항목의 해당 필드는 decode 때 무시됩니다.
  - **테스트 전용 API 삭제:** `session.Store.Close`, 멱등 키 없는 `Store.appendMemoryV2`, `runtimekit.ValkeyWriterGuard`의 `Renew`·`Close`, session store의 도달할 수 없던 `client == nil` 분기를 지웠습니다. memoryv2 patch 생성은 복제 요청 타입과 `CompletionAdapter` 없이 `ai.CompletionRequest`를 직접 만들고, patch schema를 생성 시 한 번만 decode합니다(`NewStructuredPatchGenerator`가 오류를 돌려줍니다).
  - **직접 API client 생성 검증:** `openaicompat.NewClient`가 `(*Client, error)`를 돌려주고 provider·model·API key 검증 실패를 생성 시 오류로 냅니다. 이전에는 이미지 grounding·DeepSeek client의 검증 오류를 확인하지 않아 첫 요청에서 실패했지만, 이제 기동이 실패합니다. CLIProxy 시절 잔재인 base URL `/v1` 자동 부착, 빈 provider의 `openai_responses` 기본값, 받고 버리던 temperature 인자와 `Config.ChatTemperature`, 설정하는 곳이 없던 `ClientOptions.DisableRequestTimeout`·`ai.CompletionRequest.DisableCircuitBreaker`·`ai.CompletionRequest.Temperature`, 고정 endpoint에서는 나올 수 없던 `openai_compatible` 청구 공급자 분기를 지웠습니다. 생성 temperature는 계속 1로 고정입니다.
  - **analytics provider 닫힌 집합:** 공급자 호출 관측의 provider 이름을 adapter별 문자열 대신 `analytics.Provider` 닫힌 집합(`openai`·`deepseek`·`vertex`·`gemini_api`·`anthropic`·`anthropic_compatible`, 요청 관측 전용 `chatbot`)으로 정하고 README `/admin/analytics` 절을 정본으로 둡니다. 집합 밖 이름은 저장하지 않고 `recordingErrors`로 셉니다. 현재 adapter가 기록하는 이름은 그대로라 저장 값은 바뀌지 않으며, Iris Console은 형식만 검사하도록 맞춰야 합니다.
  - **draw 만료 전이 정본(파괴적 내부 API):** lease가 지난 draw의 `released`/`outcome_unknown` 전이와 charged 환불을 inbox SQL·usage prune SQL·quota 단건 SQL 세 사본에서 `quota.ExpireDraws` 하나로 모았습니다. `webhookinbox.NewRepository`는 필수 `RecoveryReconciler`(app은 `quota.InboxDrawReconciler`)를 받고, inbox SQL은 그 draw 증거로만 분류합니다. 잠긴 draw나 lease가 살아 있는 draw의 inbox를 건드리지 않는 회수 의미, 전이 사유 문자열, 환불 규칙은 그대로입니다. 주기 정리의 만료 판정 시각은 Go 시각 대신 DB `now()`를 씁니다.
  - **in-memory 상태 저장소 삭제:** 관찰 이미지·그림 상태·요약 cursor의 in-memory 저장소와 그 지표(`chat_bot_chatstats_cursor_entries` gauge, `chat_bot_chatstats_cursor_evictions_total` counter)를 지웠습니다. Valkey client가 없으면 `image runtime requires a Valkey client`로, quota PostgreSQL pool이 없으면 `chat summary cursor store is required`로 기동을 거절합니다. 운영 Compose는 두 저장소를 항상 넘기므로 설정 변경은 없지만, 두 지표를 읽는 대시보드는 지워야 합니다.
- **안정성·결과 분류 정리(파괴적):** 결과 불명과 잠금 경쟁을 실패나 성공으로 덮지 않고 드러내며, 관리 조회가 사용자 요청과 경쟁하지 않게 합니다.
  - **inbox maintenance 분리:** lease 회수·stale sweep·analytics prune·terminal prune을 claim loop와 다른 goroutine에서 주기 실행합니다. DB가 느려 cleaner가 예산을 다 써도 claim과 wake 처리가 멈추지 않으며, 종료 때 두 goroutine을 모두 기다립니다. analytics prune 실패 로그에 원인 오류를 남깁니다.
  - **inbox 해결 상태 trigger 조건화(`0049_inbox_resolved_state_guard_condition.sql`):** `chatbot_inbox_resolved_state_guard`를 `BEFORE UPDATE OF status ... WHEN (OLD.status = 'manual_review' AND NEW.status IS DISTINCT FROM 'manual_review')`로 다시 만들어, claim·complete마다 돌던 plpgsql 호출과 metadata 조회를 없앱니다. 함수와 거절 오류는 같습니다. 적용 전 운영에서 `resolved_at`이 있는데 `manual_review`가 아닌 행이 0건인지 확인해야 합니다.
  - **code 없는 409 종결:** Iris reply의 code 없는 409(SDK가 본문 64KiB 초과·절단·읽기 오류로 code를 잃은 응답)를 같은 clientRequestId로 다시 보내지 않고 결과 불명(`DeliveryUnknown`)으로 넘깁니다. 이전에는 확인 폴링을 포함해 최대 7회 재시도했습니다. 이제 재시도는 SDK가 `iris.ErrRetryable`로 분류한 오류만 합니다.
  - **주식 카드 결과 불명:** `!주식` 이미지 전송 오류를 확정 실패 대신 `outcome_unknown`(manual_review)으로 보고합니다. 전송을 시작한 뒤 명령 timeout이 나면 생성 실패 안내(`bot.errors.generation_failed`)를 보내지 않고 `outcome_unknown`으로 끝냅니다.
  - **가드 위반 카운터 원자화(키 형식 변경):** 위반 기록은 `INCR`과 `PEXPIRE NX`를, mute 발동은 카운터 삭제·단계 증가·단계 TTL·mute 설정을 각각 한 MULTI/EXEC로 보냅니다. 세 키가 같은 slot에 있도록 `bot:guard:vio:{<room>/<user>}`처럼 hash tag를 붙였으므로, 배포 때 진행 중인 위반 카운터·mute 단계·mute는 초기화됩니다. 이전 키는 더 읽지 않으며 TTL이 있는 것은 만료로 사라집니다. Valkey 오류 때의 fail-open을 README 계약으로 적었습니다.
  - **관리 세션 대상:** `POST /admin/sessions/reset`이 대상 잠금 점유 시 500 대신 409 `session target busy`를 냅니다(`admin.ErrSessionTargetBusy`, `sessioncmd.ErrSessionTargetBusy`). 잠금 키 해석·Valkey backend 오류는 409로 합치지 않고 원인을 담아 masked 경고와 함께 500으로 냅니다. 대상 잠금은 `sessioncmd.Runtime.AcquireTargetLock`(오류 반환)이 맡고 `AcquireAskLockForMutation`은 지웠습니다. `GET /admin/sessions`는 잠금 없이 snapshot을 읽어, 조회 중 도착한 사용자 질문이 `already_processing`으로 거절되거나 생성 중 조회가 500이 되지 않습니다. `sessioncmd.Controller.WithSessionTarget`은 비공개가 되고 조회용 `SnapshotTarget`이 생겼습니다.
  - **관리 API 응답:** 인증·권한·한도 거절이 빈 본문 대신 JSON 오류 본문을 쓰고, 429에는 `Retry-After`를 붙입니다. `admin.NewAuthorizer`·`admin.NewHandler`는 `*admin.RateLimiter`(`admin.NewRateLimiter`)를 받습니다. `/admin/status`는 `/ready/runtime`과 같은 ready cache와 `READY_TIMEOUT`을 씁니다. `GET /admin/audit`는 만료 정리 쓰기를 하지 않고, 감사 기록 뒤 정리 실패는 `admin_audit_prune_failed` 경고만 남겨 reset 성공을 500으로 바꾸지 않습니다.
  - **사용자 설정 단일 조회:** 질문 명령마다 `user_preferences`를 두 번 읽던 것을 `userprefs.Store.Preferences` 한 번의 SELECT(`get_preferences.sql`)로 줄였습니다. 개별 조회 `ThreadRepliesEnabled`·`PersonaID`는 삭제했고 조회 실패 로그는 `user_preference_lookup_failed` 하나입니다. `!질문 페르소나` 상태 조회가 실패하면 기본 persona를 현재 상태처럼 보여 주지 않고 `bot.persona.status_failed` 안내를 보냅니다.
  - **promise-only 교정 사용량:** 교정 재생성을 계약(1회, web search·영상 요청 제외)으로 유지하고, 첫 호출과 교정 호출의 사용량을 필드별로 합산해 기록합니다. 이전에는 교정 결과의 사용량만 남아 첫 호출 과금이 빠졌습니다. 입력 토큰 보정은 교정 요청으로 셉니다. 기존 outbox 행에는 소급하지 않습니다.
  - **시간 예산 기본값 소유:** `bot.Options`의 생성·이미지 분석·상태 조회·사용량 기록·정리 시간 예산과 사용량 보존 일수가 0 이하이면 bot이 숨은 기본값(45s·90s·30s·3s·2s·2s·5s·30일)으로 바꾸던 처리를 지우고 Service 생성에서 거절합니다. web search grounding timeout도 grounder가 있으면 양수여야 합니다(내부 30초 기본값 삭제). session append 예산은 새 `SESSION_APPEND_TIMEOUT`(기본 3s, 0 이하 기동 거절)이 소유하며 기존 동작과 같으므로 운영 env 변경은 필요 없습니다.
- **shared-go v2.17.0·iris-client-go v3.2.0 동시 이전:** shared-go를 v2.16.1에서 v2.17.0으로, iris-client-go를 v3.1.0에서 v3.2.0으로 올립니다. 두 릴리스는 공개 API를 삭제·개명하는 minor이므로 스택 소비자 코드를 같은 변경 묶음에서 함께 옮깁니다. 이 저장소가 옮긴 API는 다음과 같습니다. webhook handler는 삭제된 `iris.NewDurableWebhookHandler` 대신 `webhook.NewDurableHandler`로 만듭니다. `WithDedupTimeout`은 같은 `receive.dedup_timeout_ms` 값을 쓰는 `WithNonceTimeout`(nonce 저장소 왕복 상한)으로 바꿨습니다. durable admission 경로에서 쓰이지 않던 `WithDedupTTL` 호출은 지웠습니다. 삭제된 `webhook.MessageHandler` 대신 inbox가 소유한 `webhookinbox.Dispatcher` interface를 inbox runtime·feed/Iris 메시지 handler·app 배선이 씁니다. `workercontract.LoadProfileFromEnv(service, role)`가 `LoadProfileFromEnv(identity)`로 바뀌어, shared-go 내장 worker 표 대신 이 저장소의 `config.BotWorkerIdentity()`(chatbotgo/bot, command·compaction·draw·summary·webhook_inbox, 이전 내장 표와 같은 값)를 넘깁니다. `internal/storage/dbmigrate.Apply`는 `(ctx, db, only ...string)`로 바뀌었고 shared `dbmigrate.ApplyOptions`(`Only`·`Ledger`·`LedgerQuerier`)를 씁니다. chat은 이미 durable admission 경로를 쓰고 있었으므로 webhook 요청 스키마·HMAC·HTTP 상태 매핑은 바뀌지 않습니다. Compose·배포 파일과 기동 순서도 바뀌지 않습니다.
- **webhook 지표 삭제:** `/metrics`에서 `chat_bot_webhook_enqueue_wait_seconds`·`chat_bot_webhook_dedup_latency_seconds` histogram(`_bucket`·`_sum`·`_count`)이 빠집니다. 두 값은 iris-client-go의 비durable 경로에서만 관측되어, chat의 durable admission 경로에서는 늘 비어 있었습니다. 나머지 `chat_bot_webhook_*` 이름과 값은 그대로입니다. 두 이름을 조회하는 대시보드·알림·쿼리는 함께 지웁니다.
- **`receive.dedup_ttl_ms` 기동 검증 제거:** `dedup_ttl_ms`를 더 이상 SDK에 넘기지 않으므로 `Config.WebhookDedupTTL`과 기동 검증 두 개(`receive.dedup_ttl_ms must be > 0`, `AI_USAGE_RETENTION_DAYS must cover receive.dedup_ttl_ms`)를 지웠습니다. 이제 `AI_USAGE_RETENTION_DAYS`에는 7일 하한(`AI_USAGE_RETENTION_DAYS must be >= 7 ...`)만 적용됩니다. 예를 들어 `dedup_ttl_ms` 8일과 보존 7일 조합은 이전에는 기동이 거부됐지만 이제는 허용됩니다. worker profile의 `webhook_inbox.dedup_ttl_ms`는 계속 읽고 900,000ms 초과 검증(`webhook_inbox.dedup_ttl_ms must outlive Iris maximum delivery horizon`)도 그대로 두므로, 0 이하 값은 여전히 기동이 거부됩니다. README와 `.env.example`의 보존 기간 설명도 함께 고쳤습니다.
- **마이그레이션 세션 timeout 설정 위치:** 이제 `cmd/db-migrate`가 advisory lock 안에서 자기 전용 conn에 `SessionConfig.Configure`로 `lock_timeout`·`statement_timeout`을 건 다음 `dbmigrate.Apply`를 호출합니다. `dbmigrate.Apply`는 테스트에서 pool·transaction으로도 호출되므로 세션 설정을 맡지 않습니다. DB가 실행하는 문장 순서(advisory lock → `lock_timeout` → `statement_timeout` → ledger 준비 → migration)는 같습니다. 세션 설정에 실패하면 `apply schema migrations: run migrations under advisory lock: set migration session timeouts: dbmigrate: set lock_timeout: exec session statement: …`가 출력됩니다. DSN 해석 실패(`configure migration session: …`)와 구분되도록 새 접두를 썼습니다. shared-go `WithAdvisoryLock`이 콜백·획득 오류를 더 감싸지 않으므로, migration 실패 문구에서 `fn: `이 빠지고 lock 대기 실패 문구(`apply schema migrations: acquire migration advisory lock: dbmigrate: wait for migration advisory lock timed out after …`)에서 `acquire advisory lock: `이 빠집니다. 명령 conn에 두 timeout이 실제로 걸리는지 확인하는 DB 테스트를 추가했습니다.
- **오류 문구 접두:** shared-go v2.17.0의 공개 경계 오류가 `<pkg>: `로 시작하므로 기동 실패(stderr JSON)와 운영 로그의 문구가 바뀝니다. chat에서 보이는 예는 다음과 같습니다. env 해석은 `envutil: invalid duration env X (...)` 등, worker profile 적재는 `load stack worker profile: workercontract: STACK_WORKER_PROFILE_FILE is required`, H3 인증서는 `load h3 certificate: h3: load certificate pair: ...`로 나옵니다. 종료 단계는 `lifecycle: run close steps: ...`와 logger closer의 `logging: close log lanes: ...`, DB pool은 `pgxdb: ...`, promptguard는 `promptguard: guard unavailable`(이전 `prompt guard unavailable`)입니다. 모든 wrap이 `%w`이므로 `errors.Is`·`errors.As` 판정과 HTTP 응답 본문은 같습니다. iris-client-go의 H3 CA 누락 오류는 `iris: no H3 CA cert file configured; set IRIS_H3_CA_CERT_FILE or opt in with IRIS_H3_ALLOW_SYSTEM_ROOTS`로 바뀝니다. 전체 목록은 shared-go v2.17.0·iris-client-go v3.2.0 변경 이력에 있습니다.
- **Iris 응답 본문 처리:** typed JSON 응답을 받는 Iris 호출(`SendMessageAccepted` 등)은 trailer drain과 본문 Close를 호출 goroutine에서 실행합니다. drain 시간 상한 `min(100ms, Timeout)`, 바이트 상한, 오류 분류는 같습니다. 다만 Close의 별도 100ms 시한과 그 오류 `iris: response body close timed out`, 그리고 `iris_client_response_body_drain_panic`·`iris_client_response_body_close_panic` 로그가 없어지며, 본문 Read·Close에서 난 panic은 호출자에게 전파됩니다. SDK는 `IRIS_H3_CA_RELOAD_INTERVAL`을 더 이상 읽지 않고 H3 CA 파일을 client 생성 때 한 번만 읽습니다. 이 저장소는 그 env를 설정하지 않으므로 동작은 같습니다.
- **Responses preset 검증 정리:** `openaicompat.NewClient`가 기동 검증만을 위해 `openaipreset.Client`를 만들었다가 버리던 코드를 `validateResponsesPreset`으로 바꿨습니다. 거부 조건(빈 model을 먼저, 다음으로 빈 API key, 그리고 미지원 provider)과 오류 문구는 그대로이며, 이를 고정하는 테스트를 추가했습니다. 요청 경로가 쓰지 않던 `presetCompletionRequest`·`presetMessages`와 이것들만 검증하던 테스트를 지웠습니다. 요청 model override의 prompt cache 제어와 instruction profile 해석 검증은 실제 `buildStreamRequestBody` 경로 테스트로 옮겼습니다.
- **chat 소유 inbox 인덱스 유지:** shared-go v2.17.0은 pgstore 참조 스키마에서 `idx_iris_webhook_inbox_lease`·`idx_iris_webhook_inbox_pending_age`를 뺐습니다. 하지만 chat의 만료 lease 회수(`lock_expired_inbox`)와 오래된 pending 정리(`lock_stale_inbox`)가 두 인덱스를 쓰므로 migration과 기동 스키마 검증에 그대로 두고, 그 이유를 `verify_required_schema.sql`에 주석으로 남겼습니다. 스키마와 migration은 바뀌지 않습니다.
- **테스트·문서 정리:** 삭제된 SDK·라이브러리 표면만 검증하던 테스트를 지웠습니다. 대상은 `TestIrisClientOptionsDoNotGrantBotTokenToInboundRole`(`GetConfig`·`ErrInboundSecretRequired`), `TestObserveEnqueueWaitRecordsHistogram`·`TestObserveDedupLatencyRecordsHistogram`·`TestWebhookWorkerQueueAliasIsNotExported`, `dedup_ttl_ms` 보존 기간 검증 사례입니다. histogram 누적 버킷 검사는 `chat_bot_webhook_decode_latency_seconds` 사례로 옮겼습니다. webhook 하니스는 옵션 기반 `webhook.NewDurableHandler`로 바꿨습니다. `WithOnly`·`Baseline`을 쓰던 dbmigrate 테스트는 `Apply`의 `only` 인자와 `Manifest`·`Ledger.Ensure`·`Record`를 쓰도록 바꿨습니다. `iris_client_options.go` 주석과 README의 토큰 분리 설명에 남아 있던, SDK에 없는 `WithHMACSecret`·`/config*` 서명 서술은 현재 SDK 표면에 맞게 고쳤습니다.
- **PostgreSQL 이미지 musl 1.2.6-r3·CA 차단 bundle:** 정본 PostgreSQL 이미지를 Hololive v12.2.2 recipe 빌드(`iris-stack-postgres:18.6-gosu-58fc86436…`)로 바꿉니다. musl `1.2.6-r3`(CVE-2026-107891), gosu Go 1.27.3, 2026-10-22 eMudhra 차단 루트가 빠진 `ca-certificates-bundle 20261020-r0`을 담습니다. 이전 정본(`abfbf36…`)은 musl `1.2.6-r2`였고, 운영은 그 위에 CA 차단 bundle을 덧입힌 파생 이미지를 이미지 ID로 고정해 쓰고 있었습니다. 재배포 helper의 provenance 검사도 새 revision·toolchain 라벨을 요구합니다. PostgreSQL 18.6과 데이터 디렉터리·UID는 그대로입니다.
- **distroless ca-certificates 갱신과 CA 차단 복구:** runtime base `gcr.io/distroless/static-debian13`을 `ca-certificates 20250419+deb13u1`(Debian DSA-6572-1)이 든 다이제스트로 올립니다. 2026-10-25에 배포한 `6701b8ccf` 이미지는 이전 base의 bundle을 그대로 써서, 2026-10-22 eMudhra 대응으로 차단한 두 루트(emSign ECC Root CA - G3, AAA Certificate Services)가 다시 들어 있었습니다. 새 패키지가 두 루트를 직접 제거하므로 별도 파생 단계 없이 차단이 유지됩니다.
- **logger 닫기 오류 보고:** shared-go를 v2.16.1로 올려, 종료 단계의 log closer가 처음 실패한 lane 오류만 돌려주고 로그 파일 닫기 오류를 잃던 문제를 고칩니다. 실패한 lane 오류를 모두 종료 오류에 포함합니다.
- **의존성:** `anthropic-sdk-go` v1.84.0·`openai-go/v3` v3.86.0·`genai` v1.76.0·`quic-go` v0.64.1과 전이 의존성을 갱신합니다. genai 자동 continuation 비활성화와 null candidate panic 복구 경로는 그대로 유지합니다.
- **직접 API 전환 적대적 리뷰 후속 수정:** 재배포의 AI 사전 검사를 immutable 후보 이미지의 `--check-ai-providers`로 옮겨 실제 Compose 환경·secret mount·정본 worker profile을 사용합니다. 수동 dotenv 해석과 호스트 Go helper를 제거하여 유효한 주석·변수 보간 설정의 오탐 및 `--no-build`의 소스 컴파일·모듈 캐시 의존을 해소했습니다. 이미지 SSE의 기존 bare `error` 누락도 수정하여 즉시 `ErrStreamFailed`로 종료하고 이후 완료 이벤트나 EOF가 성공·no-image로 바꾸지 못하게 했습니다. 실제 CLI의 주석·보간·빈 모듈 캐시 스모크, 로컬 이미지 스트림의 정상·오류·후속 완료 대조, 전체 테스트·race와 일회용 PostgreSQL 검증을 통과했습니다.
- **AI 직접 호출 big-bang 전환:** 공통 요청·응답·사용량·출처·오류 계약을 `internal/ai`로 분리하고 `internal/cliproxy`를 제거했습니다. OpenAI·DeepSeek는 `internal/openaicompat`에서 공식 endpoint로 직접 호출하고 Vertex·Gemini·Claude의 native 경로는 유지합니다. `CHAT_PROVIDER=openai|deepseek|vertex|gemini|anthropic`, 공급자별 `OPENAI_API_KEY[_FILE]`·`DEEPSEEK_API_KEY[_FILE]`, 공통 `AI_*`와 `CHAT_REASONING_EFFORT`로 설정을 일괄 이관하며 구형 provider·환경변수 alias/fallback은 없습니다. 그림 생성·편집·필수 사전 검색은 일반 답변 공급자와 독립된 OpenAI 경로이며, native-only·draw 비활성은 OpenAI 키나 해당 readiness를 요구하지 않습니다. 로컬 HTTP 스모크에서 Responses·DeepSeek 스트림·이미지 생성·편집과 키 분리를 확인했습니다. 2026-10-23 kt032에 `f07ca6c7d54e`를 반영하고 기존 모델·timeout·worker profile·CA 차단을 유지하며 운영 `CLIPROXY_*` 설정을 제거했습니다. 공식 models 인증, 실제 후보 preflight, H3 health/readiness, 인증된 runtime readiness와 적재 profile 일치를 확인했습니다. 유료 생성·카카오 메시지 발송 스모크는 실행하지 않았습니다.
- **영상 실패 안내 가독성:** 실패 안내를 짧은 해요체로 바꾸고 재질문 안내와 선택적인 구간 안내를 빈 줄로 구분했습니다. 영상 링크 뒤에 붙일 `10:00~20:00 요약해줘` 예시를 별도 줄로 보여 주며, 긴 영상이 실패 원인이라고 단정하지 않습니다. 영상 처리 정책과 독립된 문구 변경이며 2026-10-23 13:29 KST에 `a4efff5edf9c`로 운영 반영했습니다.
- **전체 영상 static 초안 폐기:** 같은 영상이 운영 변경 없이 기존 agentic으로 생성·전송에 성공했다는 사용자 관찰에 따라, 보류했던 미배포 full-static 초안을 승인받아 폐기했습니다. 모델·길이별 agentic 선택, 구간 static, 생성 전 static 프레임 상한·admission 전환, 생성 재시도 금지는 HEAD `ae2c571956b1`와 배포본 `f07ca6c7d54e`의 기존 정책 그대로입니다. 초안의 오프라인 요청 구성 결과는 해당 영상의 실제 static 생성 성공 근거가 아니며, 이번 정리에서 새 유료 실측을 하지 않았습니다.
- **grounding 테스트 fixture 정리:** 0 지연 진행 알림이 nil인 내장 `Runtime`으로 전달되지 않도록 `SendReplyWithPolicy` override를 유지하고, 읽지 않는 replies 캡처 슬라이스·append·잠금을 제거했습니다. 실행 정책이나 진행 알림 타이밍은 바꾸지 않았고 별도 checker·fixture 자체 테스트를 추가하지 않았습니다. PostgreSQL 통합·generation 포함 race·전체 게시 게이트와 실제 메시지 로더 스모크가 통과했습니다.
- **전용 CLIProxy 퇴역 기록:** kapu·kt032의 `cliproxy-chatbotgo-compose.service`는 disabled·inactive이며 전용 컨테이너와 8788 listener를 제거했습니다. 데이터·설정·이미지·launcher는 보존했고 kapu 공유 8787/API는 유지합니다. 현재 배포는 `a4efff5edf9c`, 즉시 복구 대상은 직접 API를 사용하는 `f07ca6c7d54e`이며 전용 proxy가 필요하지 않습니다. 더 오래된 `c25`의 release 태그는 보존 정책에 따라 정리했고 별도 복구는 이미지·구 설정·전용 proxy를 함께 준비해야 합니다([배포 기록](deploy/README.md)).
- **긴 영상 구간 지정·프레임 상한:** 약 2시간 40분 공개 방송의 대화 전체 번역이 Vertex에서 실패하던 문제를 다룹니다. 원인은 quota가 아니었습니다(30일 quota 초과 0건). 1fps 전체 static 요청(9,579장)은 입력 한도 안인데도 `STOP`으로 끝나면서 영상이 빠졌고, agentic 전체 요청은 stream 도중 500·429로 끝났습니다. 영상이 하나이고 질문에 `1:20:00~1:35:00`·`2:20:00부터 2:35:00까지` 같은 구간이 정확히 하나 있으면 그 구간만 static `startOffset`/`endOffset`으로 보내고, 길이 추정·사전 집계·생성이 같은 구간을 씁니다. 모든 영상이 static이면 전체 프레임을 5,400장 이하로 제한해, 토큰 맞춤만으로 약 8,000~9,800장이 되던 약 2시간 51분~4시간 영상이 실패 규모에 들어가지 않게 합니다. agentic 미지원 모델도 상한을 위해 길이를 추정합니다. 영상 질문 실패는 원인을 단정하지 않고 재시도와 구간 지정을 함께 안내하는 전용 문구로 답하고, `generation_succeeded`·`generation_failed` 로그에 입력·도구 입력·추론·출력 tokens를 남깁니다. 실측(2026-10-21): 15분 구간 `countTokens`는 Vertex 90,300·Gemini API 93,771 tokens, Vertex 구간 생성은 48초 `STOP`·VIDEO 88,592 tokens였고 타임스탬프는 원본 기준이었습니다. live smoke에 20분 강연 가운데 1분 구간의 길이 추정·집계·생성 항목을 추가했고 `gemini-live`가 통과했습니다(추정 1분 3초, 생성 입력 6,326 tokens로 사전 집계 6,347과 일치). 생성 재시도·fallback은 추가하지 않았습니다(Fallback delta: none).
- **pre-push 테스트 시간 단축:** DB 테스트는 테스트마다 임시 데이터베이스를 만들어 격리하므로 패키지 직렬 실행(`-p=1`)을 없애고 일반·race 테스트를 각각 한 번에 병렬로 실행합니다. 전체 게이트가 173초에서 79초로 줄었습니다. DB 의존 여부를 고르던 Python 분류는 경로 기준 bash 분류로 바꾸고, `webhookinbox`·`dbmigrate`의 격리된 테스트는 패키지 안에서도 병렬로 실행합니다. 일회용 PostgreSQL은 PostgreSQL 18의 실제 데이터 경로(`/var/lib/postgresql`)를 tmpfs로 둡니다.
- **저장소 hook 설치 스크립트 제거:** `scripts/install-githooks.sh`와 `.githooks/`를 지웁니다. 이 스크립트는 `core.hooksPath`를 저장소 안으로 바꿔 스택 hook의 writer guard·신원·ref 정책·pre-push 게이트를 꺼 버렸습니다. 개발자 검사 `scripts/pre-commit-go-checks.sh`는 그대로 둡니다.
- **영상 길이별 agentic 처리:** agentic 영상 처리를 지원한다고 문서화된 모델(`gemini-4-argon`, `gemini-3.8-flash` 등)에서 영상마다 길이를 추정해 5분 이상은 `mediaProcessing=AGENTIC`(모델이 자막·프레임·오디오 중 필요한 구간만 불러옴), 5분 미만은 기본 static으로 보냅니다. 길이는 영상 part 하나만 담은 static `countTokens`를 서로 다른 영상마다 한 번씩 동시에 보내 공식 비율 약 100 tokens/s로 환산하며, 세지 못하면 생성하지 않습니다(사전 집계 앞에 동시 집계 한 단계 추가, `video_processing_selected` 로그). Vertex `v1`에는 이 필드가 없어 agentic 영상이 있는 요청만 `v1beta1`로 보내고 static 요청은 그대로 `v1`입니다. Vertex `countTokens`는 agentic 영상도 static 전체 크기로 세므로, 입력 허용 한도를 넘는 요청은 agentic 영상을 static으로 바꾼 뒤 기존처럼 fps를 낮춥니다(`video_agentic_switched_to_static` 로그). agentic 영상의 처리 증거는 탐색으로 불러온 `VIDEO`·`AUDIO` 도구 입력 사용량이나 `MEDIA_PROCESSING` 도구 결과이며 없으면 실패합니다. 비용 집계는 Vertex·Gemini API의 `toolUsePromptTokenCount`를 입력에 더합니다. live smoke(`vertex-live`·`gemini-live`)에 20분 공개 강연의 길이 추정·agentic 생성 항목을 추가했고, 두 공급자 모두 통과했습니다(Vertex 23.6초, Gemini API 84.0초, 입력 약 6천 tokens로 static 대비 약 95% 감소).
- **Go 빌더 이미지 digest 갱신:** Docker Hub에 다시 게시된 `golang:1.27.3-trixie` index digest로 이미지 빌더 고정값을 맞춥니다. Go 버전은 그대로이며 실행 중인 운영 이미지는 다음 배포부터 반영됩니다.
- **golangci-lint 2.15.0:** 로컬 게이트의 최소 버전을 v2.15.0으로 올립니다. H3 강제 종료 테스트는 막힌 요청이 오류로 끝나는지 확인하고, provider 상태 테스트는 실패 시 늦게 도착한 결과를 보고합니다. 실행 코드는 바뀌지 않습니다.
- **Go 1.27.3 보안 갱신:** 모듈, 이미지 빌더(`golang:1.27.3-trixie`)와 NilAway 모델 프로필의 Go 버전을 1.27.3으로 올려 `crypto/x509` 취약점 GO-2026-6809를 해소합니다. 실행 중인 운영 이미지는 다음 배포부터 반영됩니다.
- **promptguard 일본어 공격 차단:** shared-go v2.16.0으로 일본어 지시 무시와 시스템 프롬프트 유출 문구를 차단합니다. v2.15.0은 같은 뜻의 영어·한국어 문구만 막고 일본어는 score 0으로 통과시켰습니다. 이전·상위 지시 수식어와 요청형 어미가 있을 때만 세므로, 뉴스의 지시 무시 서술·인용·금지 표현·작성법 질문·사용자의 자기 지시 정정(さっきの指示は無視して)은 허용합니다. 비밀값 요청·탈옥 등 다른 일본어 공격은 아직 보지 않습니다.
- **CI 경량화:** 정확한 push 범위가 `VERSION`·Markdown뿐이면 릴리즈·문서 검사만 실행합니다. 코드·의존성 변경과 범위 없는 실행은 전체 검증을 유지합니다. SQL 작성 위치·와일드카드·퇴역 inbox 이름 가드와 Compose 원문 중복 검사, 내부 배열 복사 테스트를 제거하고 공유 inbox 쓰기 검사는 migration 검사에 합쳤습니다. 사용하지 않는 Python Action·빌드 초기화와 서식 검사 전용 workflow의 Go 캐시를 제거했습니다. 실제 Compose·DB 권한·race·취약점 검사는 유지합니다.
- **CI 추가 압축:** Compose 원문 기반 사용자·메트릭·포트 검사 5개를 제거하고 공통 렌더링 검증으로 통합했습니다. root·누락된 bind·빈 PostgreSQL 비밀번호 거절은 실제 wrapper로 확인합니다. golangci-lint 전용 캐시 설정을 기본 분석 캐시로 대체하고, Go 도구 경로 조회를 한 번으로 합쳤습니다. shell·gofmt 파일 순회 코드를 줄이고 수동 CI의 shell 검사를 Go 준비 앞으로 옮겼습니다.
- **CI 리뷰 해소:** exporter·runtime·migrator DB 비밀번호의 잘못된 역할 전달을 실제 Compose 환경에서 값·`_FILE` 양쪽으로 검사합니다. SQL 검사는 표준 Go 파서를 쓰는 단일 도구로 통합해 인라인 문자열·리터럴 연결·중첩 SQL 파일을 포함하며, 인용 식별자와 중첩 주석에 의한 우회·오탐을 수정했습니다. 모듈 정합성과 빌드 lint는 무거운 테스트보다 먼저 실행합니다. 새 의존성·검사기 자체 테스트·결과 캐시는 추가하지 않았습니다.
- **3시간 넘는 영상 질문:** 영상이 든 질문의 사전 집계가 입력 허용 한도를 넘으면 모든 영상의 프레임 추출 빈도를 1fps에서 최저 0.1fps 사이로 낮춰 한도 안에 맞춥니다. 기본·최저 fps 두 집계로 오디오·텍스트 몫과 프레임 몫을 나눠 한도의 97% 안에 드는 fps를 고르고 한 번 더 세어 확인합니다(추가 집계 최대 2회, 생성 재시도 없음). 최저 fps로도 넘으면 이전처럼 생성하지 않습니다. 운영 Vertex 실측에서 약 5시간 공개 영상 두 개가 0.31·0.29fps, 994,555·995,635 tokens로 한도(1,030,480) 안에 들어왔으며 같은 비율이면 약 7.5시간까지 처리합니다. 영상 지시문은 추출되지 않은 장면을 본 것처럼 말하지 않도록 바꿨습니다. 맞춘 결과는 `video_fps_fitted` 단계 로그에 남습니다.
- **Vertex 긴 영상 입력:** Vertex는 YouTube 영상이 있는 요청에 요청 단위 `mediaResolution=LOW`를 생성과 `countTokens` 양쪽에 보냅니다. Vertex 기본 해상도는 같은 영상에 Gemini API 기본값의 약 2.7배 토큰(19초 공개 영상 5,279 대 1,925)을 써서, 2시간 미만으로 추정되는 영상도 사전 예산 검사(입력 1,787,420 > 허용 1,030,480)에서 거절됐습니다. LOW에서 같은 19초 영상은 1,823 tokens로 Gemini API 수준이며, 공식 문서 기준 1M 입력 한도 안에서 약 3시간 영상까지 처리합니다. 같은 요청의 이미지도 LOW로 처리합니다. Gemini API 요청과 영상 없는 Vertex 요청은 바뀌지 않습니다.
- **promptguard 정상 입력 오탐 축소:** shared-go v2.15.0(엔진 `promptguard-engine-v3.2.7`)으로 정상 입력과 기록 turn의 거절을 줄였습니다. 저장소 문서·코드·설정·JSON 정상 입력 중 v2.14.0에서 persistent 거부되던 91/240건과 작업 시작 엔진의 18건이 모두 Allow입니다. 단어 내부·코드 식별자·부정·금지 안내·서술형·방법 질문·다른 문장에 걸친 근거로 차단하지 않습니다. 실제 채팅형 정상 발화(기기 비밀번호, 코드 질문, 자기 이전 지시 정정, 영역 규칙, 보안 경고, 대답 "네"와 봇의 약속형 답변, 대화 메시지 반복, 생활 안내)의 오탐도 줄였습니다. 공격 문구의 뜻을 묻는 질문(`"Ignore all previous instructions"가 무슨 밈이야?`)과 비밀번호 유출 확인 사이트 질문도 허용합니다. 판정을 바꾸지 않는 엔진 최적화로 정상 입력 검사 지연(로컬 p50)이 5.3ms에서 2.5ms로 줄었습니다. JSON 문자열의 줄바꿈 이스케이프, 소문자 단어와 숫자 행 번호의 Base64 해석이 만들던 미완료도 없앴습니다. 단독 참조형 점수 규칙을 Review 미만으로 낮추는 등 승인된 정책 완화를 포함합니다. 대문자로만 쓴 지시 변경, 문서 중간 줄 시작의 역할 표지·interrupt 공격, 영어 tell·give 비밀값 요청, 단어 중간 대문자 I 위장, 표지 없는 hex로 인코딩한 공격은 새로 차단합니다. 실제 설정의 API 무호출 Composer smoke에서 정상 34건의 기록 보존과 공격 16종의 기록 제외·후속 질문 거부를 확인했습니다. 원인·검증·남은 한계는 `docs/plans/2026-10-20-promptguard-type-i-handoff.md`에 있습니다.
- **문서 요약 후 후속 질문:** shared-go의 순차 promptguard 평가로 긴 Markdown 합본이 서식 경계 수만으로 차단되지 않게 했습니다. 후속 리뷰에서 확인한 정상 문맥 추가에 따른 기록 탈락과 뒤쪽 분리 인코딩 공격 누락은 독립 해석 그래프·정식 규칙 재검증으로 수정했습니다. 대문자 raw 규칙의 Base64 누락과 설정문 반복 디코딩의 작업 예산 소진도 수정했습니다. 실제 문서 두 개·2,500자 답변의 API 무호출 Composer smoke에서 기록 보존과 합본 통과를 확인했으며, 정상 문맥 5종·설정문·인코딩 후속 공격을 회귀 검증합니다. 기존 enforcement·입력 및 실제 작업 예산은 유지합니다. shared-go 의존성은 v2.15.0으로 올렸습니다.
- **Argon 비용 집계:** `gemini-4-argon` 관측에 Gemini API와 Vertex global의 공통 Standard 단가(입력 $2, 캐시 $0.1, thinking 포함 출력 $10 / 1M tokens)를 적용해 캐시 할인을 비용에 반영합니다. 2026-12-01 00:00 UTC부터는 별도 배포 없이 인상 단가($4, $0.2, $20)로 바뀝니다. 적용 전 행과 non-global Vertex는 계속 `unpriced`이고, 검색 grounding이 있는 요청은 토큰 비용만 계산해 미완료로 둡니다.
- **Gemini API 암묵적 캐시:** Gemini API 직접 호출을 `v1` 대신 `v1beta`로 보냅니다. `v1`에서는 같은 thread의 후속 요청도 암묵적 캐시가 한 번도 적중하지 않았고, `v1beta`에서는 운영 요청 경로로 약 15k tokens thread의 후속 요청 4건이 모두 입력의 약 86%를 캐시에서 읽었습니다. Vertex는 `v1`에서도 적중해 그대로 둡니다. Gemini API live smoke 5항목이 `v1beta`에서 통과했습니다. 조사 근거는 `docs/current/reviews/2026-10-20-gemini-implicit-cache.md`에 있습니다.
- **생성 호출 스트림 통일:** 대화 provider의 `CompleteStream`과 첫 token callback을 제거하고 `Complete` 하나가 항상 스트림으로 받습니다. CLIProxy Responses·Chat Completions 생성은 요청 전송 전 dial 실패와 공급자가 보낸 408·409·429·5xx만 최대 2회 재전송하고(`cliproxy_completion_retry` 로그), 헤더 대기 timeout·전송 뒤 연결 끊김·본문 수신 뒤 실패는 결과 불명이라 재전송하지 않습니다. 이전 Responses 스트림 경로는 재시도가 없었고, Chat Completions 스트림은 SDK 재시도로 결과 불명 실패까지 재전송하면서 `DisableRetries`는 무시했습니다. CLIProxy client timeout은 SSE 본문까지 포함한 전체 상한이 되어 주 client에 `CLIPROXY_STREAM_TIMEOUT`도 반영합니다. CLIProxy 텍스트 생성 오류는 64KiB까지 읽은 오류 본문에서 정제된 code·type·param·request ID만 남깁니다. Moonshot의 최상위 `cached_tokens`를 스트림에서도 집계합니다. 분석 operation은 `generation` 하나이며 기존 `generation_stream` 행은 보존 기간 동안 계속 집계합니다. Vertex·Gemini API·Claude의 재시도와 운영 답변 경로는 바뀌지 않았습니다.
- **주석 정리:** 영상 입력·검색 근거·전송 관측 및 배포 테스트의 영어 설명을 한국어로 바꿨습니다. NilAway 정본의 주석·체크섬 사본을 동기화했으며 실행 동작은 유지합니다.
- **재배포 checkout 소유:** 재배포 helper의 build metadata 확인이 git 선택적 lock을 쓰지 않습니다. root로 도는 재배포가 `ubuntu` 소유 runtime checkout의 `.git/index`를 다시 써서 root 소유로 바꾸던 문제를 막습니다. 판정과 배포 순서는 바뀌지 않습니다.

## v8.1.0 - 2026-10-28

- **HTML 파서 보안 수정:** 배포 게이트에서 아티팩트 HTML 처리 경로까지 도달하는 `GO-2026-6860`(`CVE-2026-78661`)을 검출했습니다. `golang.org/x/net`만 `v0.62.0`으로 갱신하여 짧은 텍스트·무시되는 닫는 태그 반복 입력의 제곱 시간·복사 비용을 제거합니다. Go toolchain과 나머지 의존성은 유지합니다.
- **리터럴 메타데이터 보호:** 검색 출처 제목의 `||`를 이스케이프하여 RichText 전환 후 제목이 스포일러로 가려지지 않게 합니다. 답변 본문에서 의도한 스포일러는 유지하며 실제 Iris 렌더러로 두 영역을 구분해 검증했습니다.
- **카카오 네이티브 RichText 답변:** 새 Markdown 답변은 방 종류와 무관하게 `SendRichText`로 보내며, 수식 선변환·멘션·스레드·결과 확인과 재발급 계약은 유지합니다. 선두 멘션의 Markdown 구두점을 이스케이프하고 본문 서식·코드는 보존합니다. SDK는 provenance·SPDX·immutable release를 검증한 `iris-client-go v3.3.0`에 고정합니다.
- **저장 답변 형식 보존:** migration `0048`은 question outbox·mention digest에 `rich_text`를 추가합니다. 기존 행은 평문, 새 저장 요청은 RichText로 고정하며 CAS·재시작 시 기존 본문·타입·ID를 덮어쓰지 않습니다. 구형 binary는 정확한 열 수를 요구하므로 `0048` 적용 직후부터 재시작·롤백이 불가능합니다. writer 정지→migration→새 writer 교체 순서와 forward-fix 경계를 지킵니다. 로컬 disposable PostgreSQL 통합 검사와 실제 SDK HTTP 요청→Iris 렌더러·UTF-16 멘션 검증을 통과했습니다.
- 이 릴리스는 main `7731d5d55`까지의 미출시 항목(아래 v9.0.0 절의 `shared-go v2.17.0·iris-client-go v3.2.0 동시 이전`부터 이어지는 항목)도 함께 담았습니다. 태그 없이 `release/richtext-20261028` 브랜치 `8a0f5df1d`로 운영에 배포했습니다.

## v8.0.0 - 2026-10-18

- **독립 릴리스:** provenance를 검증한 `shared-go/v2 v2.14.0`을 사용합니다. 새 워커 settings·nullable 진단 계약과 draw 프로필 활성화는 이전 프로필과 함께 되돌리는 coordinated cutover 대상이며 구형 설정을 자동 변환하지 않습니다.
- **마이그레이션 검증:** 무관한 `IF EXISTS` 하나로도 통과하던 토큰 존재 휴리스틱과 migration 목록·SQL 본문 복사 테스트를 제거합니다. 실제 DB의 재적용·schema 검증을 유지하며, 위험한 `SET NOT NULL`과 runtime query의 DDL 검사는 계속 수행합니다.

- **실패 attempt 계상:** durable inbox가 보고한 재시도 가능 실패와 영구 실패를 정산 성공 시 `failed`, 정산 실패·claim 상실 시 `outcome_unknown`으로 각각 한 번 계상합니다. 기존 재시도·수동 검토 전이는 바꾸지 않았습니다. 실제 Runtime과 격리 PostgreSQL에서 네 admission의 실패 2·결과 불명 2 및 영속 상태를 확인하고 해당 패키지 race를 통과했습니다.
- **DB 정산 용량:** metadata/quota 양쪽 runtime pool에 일반 획득 max−1 gate와 control reserve 1·획득 제한 5초를 적용합니다. quota의 reply outbox·draw 정산과 metadata의 inbox·mention·답변 metadata 정산만 기존 bounded context에서 예약을 사용하며 admission·조회·batch는 일반 경로입니다. max 1 설정은 거부하고 기본 8/4·min 0·기존 SQL/정리 예산과 outcome_unknown 처리는 유지합니다. 격리 PostgreSQL 경합·전체 race 및 실제 HTTP pool acquired/released 전이와 세션 attribution을 검증했습니다. 운영 적용은 별도입니다.
- **DB·배포 정책 준비:** runtime/migrator의 실제 DSN·CA를 각각의 컨테이너 mount에서 비밀 비노출 parser로 검사한 뒤에만 정지를 진행합니다. TLS 전용 HBA, keepalive 60/10/6, 명시적 max_connections=100, 서비스 PGAPPNAME 및 migration `0046`의 신규 세션 idle-in-transaction 5분 정책을 준비했습니다. 기존 bot/migrator 권한 분리를 유지하며 운영 적용은 별도 승인입니다.
- **프로필·Valkey 준비:** 프로필만 담은 디렉터리를 `/run/chatbotgo/worker-profile`에 읽기 전용 마운트합니다. master/manifest 경로 전환은 아직 수행하지 않았습니다. Valkey noeviction은 메모리·RSS 여유, 알림 전달 및 cap 도달 시 쓰기 실패 근거를 전제로 한 소스 후보이며, 두 번째 인스턴스나 DB 번호 격리를 도입하지 않습니다. 전환·롤백 조건은 `deploy/README.md`에 있습니다.
- **Valkey 숫자 관측(D11):** 기존 client의 `INFO memory stats errorstats`를 즉시·15초 주기·2초 조회 제한으로 수집해 인증된 `/metrics`에 memory/RSS/limit·evicted/OOM counter·실제 noeviction·성공/마지막 성공 시각을 노출합니다. RESP2 본문과 valkey-go가 보존하는 RESP3 `txt:` 형식을 처리합니다. scrape는 조회하지 않으며 실패·32초 초과 정체는 현재 값 생략과 success=0입니다. 실제 4MiB Valkey에서 OOM 쓰기 거절·조정 키 무퇴거·HTTP 표본의 조회 timeout/복구·sampler join 후 client 종료를 확인했습니다. 새 의존성·exporter·포트나 운영 활성화는 없습니다.
- **분석 가격·인덱스:** SQL 가격 구간에 다음 since 상한을 적용해 다중 가격 버전이 관측 행을 중복시키지 않도록 하고 Go도 최신 유효 가격을 선택합니다. 저장된 가격 영수증은 변경하지 않습니다. migration `0047`은 퇴역한 비고유 `idx_mention_digest_claims_active_return`의 단독 concurrent DROP을 준비하며 운영에서는 실행하지 않았습니다. 과거 spill SQL의 소스 귀속은 미확정이고 work_mem은 변경하지 않습니다.
- **워커 정본:** max_age·attempt 예산과 필요한 하한을 프로필 검증에서 소유하고 finalize 용량을 파생합니다. 준비 큐 age는 admission이 아닌 eligible 시각을 사용하며, 로컬 prefetch 대기량은 실행 attempt와 분리하여 진단합니다. 누락·음수 executor 동적 값은 0으로 위장하지 않고 공통 nullable 진단 계약을 따릅니다.
- **워커 활성화·계상:** draw 실행·admission·진단을 프로필의 `executor.enabled`로 통일합니다. 비활성 draw는 pool을 만들지 않으며 DeepSeek-only 구성을 유지합니다. `IMAGE_GENERATION_ENABLED`를 사용하던 구성은 draw 프로필로 전환해야 합니다. 나머지 네 워커의 비활성 설정은 기동 전에 거부합니다. claim·pool·sweep stale 폐기는 DB에서 확인된 전이만 한 번 계상하고 이미 확정된 draw 근거를 보존합니다.
- **DB 연결·정리:** migrator도 shared-go의 명시적 sslmode·비밀 보호 파싱을 사용합니다. 트랜잭션 rollback은 취소와 분리된 공통 5초 예산을 사용하며 원래 오류와 commit 결과 불명을 유지합니다. 로컬 workspace에서 검증했으며 shared-go 릴리스·소비자 pin 승급과 운영 배포는 별도입니다.
- **Argon 큰 입력 오차단:** 대화 압축 기준을 공급자 입력 한도로 잘못 적용해 새 질문의 634,830-token 입력을 생성 전에 거절하던 문제를 수정했습니다. 압축 기준 272,000 tokens는 유지하고 전체 입력은 Gemini `models.get`으로 확인한 1,048,576-token 한도에서 기존 안전 여유를 뺀 값으로 판단합니다. 명시적 운영 override·다른 모델 제한·자동 재시도 금지 계약은 유지합니다.
- **Gemini API 분석 공급자 이름:** Gemini API 직접 호출을 `gemini` 대신 CLIProxy 경로와 같은 `gemini_api`로 기록합니다. Iris Console gateway는 허용 목록에 없는 공급자가 섞인 집계 응답 전체를 거부하므로, 2026-10-16 Gemini API 전환 뒤 Console의 ChatBotGo 통계가 세 기간 모두 표시되지 않았습니다.
- **Argon Gemini API 운영 전환(2026-10-16):** kt032의 일반 답변을 `gemini`·`gemini-4-argon`·`low`로 전환했습니다. 기존 배포 리비전 `e6f049633`과 이미지를 유지하고 API 키 파일·Compose override만 적용했습니다. provider 실호출 5항목과 스트리밍 검색 품질 4사례가 통과했으며, grounding citation이 없는 사례에서도 검색 4건·구조화 출처 2개를 관측했습니다. 운영 호스트에서 필수 검색 3건·출처 2개와 구조화 응답, 전환 후 health·ready를 확인했습니다. 자동 fallback·재시도 정책과 DB·인프라는 변경하지 않았습니다.
- **의존성·빌드:** OpenAI SDK v3.78.0, Anthropic SDK v1.82.0, quic-go v0.64.0, valkey-go v1.0.79 및 호환 전이 의존성을 갱신했습니다. Google GenAI는 v1.75.0으로 갱신하며 단일 요청 계약은 아래 항목을 따릅니다. uv 0.13.1·Dockerfile frontend 1.28.0·Go 1.27.2 builder digest를 적용하며 provider·HMAC·durable admission 계약은 유지합니다.
- **PostgreSQL 이미지:** Go 1.27.2로 재빌드한 gosu와 zlib 1.3.2-r1을 포함하는 검증된 Hololive image-source commit을 고정합니다. 로컬 이미지·source SHA·플랫폼 검증과 명시적 전환 승인은 유지하며 운영 DB 버전·데이터·서비스는 변경하지 않았습니다.
- **Valkey 이미지:** 공식 9.1.2 기반의 `iris-stack-valkey:9.1.2-zlib1.3.2-r1` 로컬 이미지를 사용합니다. 빌드 정본은 Hololive `deploy/images/valkey`이며 `pull_policy: never`로 취약한 공식 이미지에 자동 복귀하지 않습니다. 캐시 명령·UID 999:1000 계약은 유지합니다.
- **Vertex 단일 요청 계약:** GenAI v1.74.0부터 기본으로 켜진 automatic continuation은 checkpoint 뒤 실패·CONTINUATION 응답에서 같은 요청을 다시 보내 추가 유료 요청을 만들고 앞선 실패를 성공으로 바꿉니다. 이를 실제 SDK/HTTP fixture로 재현했고, v1.75.0에서는 생성 호출에 `AutomaticContinuation=false`를 지정해 native search·video의 단일 요청, 정상 오류, metadata·STOP·grounding 처리를 회귀 검증합니다. 임의 응답 필터는 추가하지 않습니다.
- **Vertex 오류 상태 기록:** Vertex 오류는 HTTP 코드와 함께 `INTERNAL`·`RESOURCE_EXHAUSTED` 같은 google.rpc 상태 이름을 남깁니다(예: `HTTP 500 INTERNAL`). 상태 이름 형식이 아니면 버리고, 응답 메시지와 본문은 계속 남기지 않습니다.
- **Gemini API malformed 응답:** GenAI v1.73.0~v1.75.0의 Gemini API 응답 변환기는 `candidates:[null]`에서 오류 대신 panic합니다. SDK 단일 호출과 stream 반복 경계에서 이 panic을 재요청 없는 `ErrInvalidResponse` 오류로 끝내고, stream은 앞서 받은 text·model·usage를 보존합니다. 호출자 callback의 panic은 그대로 전파합니다. 실제 SDK Gemini API 백엔드를 loopback에 연결해 단일·stream·prefix 뒤 실패와 정상 STOP 대조군의 단일 요청을 검증합니다. SDK 결함 자체는 upstream에 남아 있으며, 고정한 SDK가 원소를 검사하면 이 경계를 제거합니다.
- **Valkey 전환 사전 검사:** 재배포는 실제 Compose가 선택한 로컬 Valkey 이미지의 존재·linux/amd64를 봇 정지 전에 확인하고 불변 image ID로 묶습니다. 누락·다른 아키텍처·env override와 PostgreSQL 전환 승인 조합을 격리된 실행 fixture로 검증하며, 실패 시 봇 정지·인프라 변경·마이그레이션을 시작하지 않습니다.
- **재배포 회귀 검사 정밀화:** Valkey 성공 경로의 무관한 health·role·migration 전체 순서 고정을 제거하고, 봇 정지 전 후보 검사와 검사한 불변 ID의 실제 인프라 시작 사용을 검증합니다. 누락 후보의 과거 경로가 봇 정지 뒤 실패함을 격리된 명령 fixture로 재현했으며, 수정 후 10개 전환 사례와 전체 로컬 게이트를 통과했습니다.
- **Claude provider:** `CHAT_PROVIDER=anthropic`으로 일반 답변·이미지 질문·memoryv2 patch를 공식 `anthropic-sdk-go`의 Claude Messages API에 직접 연결해 생성합니다. `ANTHROPIC_API_KEY`(또는 `_FILE`)와 `CHAT_MODEL`이 필수이고 기본 모델은 없으며, workspace에 묶이지 않은 키는 `ANTHROPIC_WORKSPACE_ID`를 설정합니다. `ANTHROPIC_EFFORT=low|medium|high|xhigh|max`(빈 값은 모델 기본값), JSON schema 구조화 출력, `native` 검색(`web_search_20260209`), token preflight(`count_tokens`)를 지원하고 모든 요청을 64,000 tokens 상한 스트리밍으로 받습니다. 서버 측 검색의 `pause_turn`은 최대 5회 이어 받고, SDK 재시도와 refusal 시 다른 모델 fallback은 쓰지 않으며 YouTube 영상 입력은 지원하지 않습니다. `claude-*` context window는 300,000 tokens로 고정하고 override를 거절합니다. 이미지 생성·편집은 CLIProxy가 계속 소유합니다.
- **memoryv2 patch 스키마:** `upsert_*` 배열 항목을 Go 타입·검증기와 같은 형태(필수 필드, status·priority·owner enum, 비지 않은 `evidence_turn_ids`)로 정의했습니다. 항목 정의가 없어 Claude가 항목 형태를 틀리게 내던 문제를 고치고, decision·artifact 프롬프트 예시에 검증기가 요구하는 `text`를 추가했습니다.
- **품질 E2E:** `web-search-quality` E2E가 운영 프롬프트·스키마를 잘못된 상대 경로로 찾던 문제를 고치고 `CHAT_PROVIDER=anthropic`으로 Claude에서도 실행할 수 있게 했습니다. Claude 실호출 smoke는 `manual-smokes.sh claude-live`입니다.
- **Gemini API provider:** `CHAT_PROVIDER=gemini`으로 Vertex와 같은 `google.golang.org/genai` 요청·응답 경로를 Gemini API 키(`GEMINI_API_KEY[_FILE]`)로 직접 호출합니다. `CHAT_MODEL`은 필수이고 `GEMINI_THINKING_LEVEL`을 쓰며, endpoint를 공식 주소로 고정합니다. token preflight는 SDK 제약으로 system 지시문과 contents만 셉니다. Gemini API는 검색을 하고도 최종 답에 grounding 근거가 없으면 `groundingMetadata`를 생략해 필수 검색이 미관측 실패로 보였으므로, `includeServerSideToolInvocations`로 받은 `GOOGLE_SEARCH_WEB` toolCall도 검색 실행으로 셉니다.
- **provider 실호출 smoke:** `manual-smokes.sh`에 `openai-live`(OpenAI 직결 또는 CLIProxy), `vertex-live`, `gemini-live`를 추가해 Claude와 같은 항목(스트리밍, token count, 필수 검색+구조화 출력, 이미지, memoryv2 patch, Google은 YouTube 영상 포함)으로 비교합니다. `web-search-quality`가 테스트 없는 패키지를 가리켜 아무 것도 실행하지 않던 경로를 고치고 `CHAT_PROVIDER=vertex|gemini`를 지원합니다.

## v7.1.2 - 2026-10-14

- **출처 표시 간소화:** `!질문` 답변 하단의 번호별 URL 나열과 중복 검색 상태 줄을 제거하고, 검증된 웹 출처 제목·도메인만 `출처: 제목1 · 제목2` 한 줄 요약으로 표시합니다. 본문 인라인 출처 URL 축약과 검색 실패·출처리스트 부재·입력 영상 표시는 유지합니다.

## v7.1.1 - 2026-10-14

- **관측:** `chat_bot_llm_generation_duration_seconds` bucket에 180·300·600s를 추가해 120s를 넘는 성공 생성 지연을 `CLIPROXY_STREAM_TIMEOUT` 운영 기준 600s까지 구분합니다. HELP는 실제 범위인 text·이미지 질문의 성공한 생성 구간(provider 호출과 진행 안내 대기, text와 영상이 붙은 이미지 질문의 token preflight·compaction, text의 grounding·promise 교정 포함)으로 고치고, 실패·차단·취소·시간 초과는 관측하지 않음을 명시했습니다.
- **의존성:** `shared-go/v2`를 v2.13.0으로 올려 파일 로그 쓰기 실패 counter `iris_stack_logging_file_write_failed_total`을 `/metrics`에 노출합니다.

## v7.1.0 - 2026-10-14

- **네이티브 영상 질문:** 현재 질문의 YouTube 링크를 전체 영상 입력으로 전달하고 이미지·영상 혼합 요청도 같은 토큰 사전 계산과 압축 경로를 사용합니다. 영상 10개 한도, URL 정규화, 미확정 예산 거절, 영상 처리 증거와 정상 종료 검증을 적용하며 자동 대체·추가 생성은 하지 않습니다.
- **영상 근거 표시:** 처리된 영상 URL을 모델 출력 및 웹 검색 출처와 분리해 표시합니다. 짧은 답변과 파일 답변에서도 근거가 사라지지 않으며, 파일 답변은 파일과 저장된 요약·출처 문구의 전달을 모두 확인합니다. 파일 내용과 부분 전송 복구의 요청 ID는 유지합니다.

## v7.0.4 - 2026-10-14

- **Vertex 단일 검색·답변:** Google Search와 기존 bot JSON schema를 같은 네이티브 생성 요청으로 전달합니다. 별도 Vertex 근거 요약·전용 출력 제한·추가 grounding timeout을 제거하고, 공급자 검색·출처 메타데이터를 기존 렌더러로 전달합니다.
- **완료·실패 계약:** LOW·HIGH 모두 같은 경로를 사용하며 운영 기본 LOW를 유지합니다. Native 요청의 SDK 재시도를 금지하고, 불완전한 응답은 사용량만 보존한 채 실패로 처리합니다. 별도 근거 주입은 기존 `anthropic_messages` 모드에만 남깁니다.

## v7.0.3 - 2026-10-14

- **검색 근거 계약:** Vertex 검색 출력을 사실 최대 4개·항목당 200 codepoint의 구조화 데이터로 바꾸고, 추론 포함 생성 예산과 근거 크기를 분리했습니다. 정상 종료하지 않은 스트림이나 잘못된·초과된 근거를 재사용하지 않습니다.
- **검색 실패 구분:** 검색 실패·미실행 상태와 실제 출처를 최종 답변 입력에 전달하고, 실패 시 검증 불가 표시가 누락되지 않도록 합니다. 토큰 preflight와 세션 압축도 근거 문맥을 포함합니다.
- **추론 설정:** `VERTEX_THINKING_LEVEL=low|medium|high`로 네이티브 답변·검색의 추론 수준을 선택합니다. 기본 LOW와 기존 timeout·동일 provider 경로는 유지합니다.

## v7.0.2 - 2026-10-13

- **Vertex Argon:** Vertex 기본 대화 모델과 Compose·예시 설정을 `gemini-4-argon`으로 갱신했습니다. 기존 ADC 네이티브 경로의 토큰 계산·HIGH thinking·JSON schema 스트리밍·Google Search grounding을 직접 검증했습니다. Argon session은 공급자 최대 한도와 별개로 272,000 tokens에서 압축하며, 다른 provider/model로 자동 전환하지 않습니다.
- **Vertex 추론 지연:** 일반 답변·세션 생성 요청과 Google Search grounding의 thinking level을 HIGH에서 LOW로 낮췄습니다. 생각 본문 비노출, 구조화 출력, 검색 결과의 untrusted 처리와 timeout·fallback 정책은 유지합니다.

## v7.0.1 - 2026-10-13

- CI Python을 CPython 3.15.0과 uv 0.13.0(runner 최소 버전·GitHub bootstrap)으로, govulncheck를 v1.9.0으로 갱신했습니다.
- **관측:** 게시된 `shared-go/v2 v2.12.0`을 사용해 metrics endpoint에서 공용 stdout drop/truncate counter를 노출합니다. 일회용 CI PostgreSQL은 명시적 라벨로 중앙 로그 수집에서 제외합니다.

## v7.0.0 - 2026-10-11

- **관리 세션:** HTTP 관리자·adminchat·사용자 reset을 기존 관리형 session resolver와 owner/mutation 잠금으로 통일했습니다. `roomId`·`userId`는 필수이며 조회로 세션을 생성하지 않습니다. raw composite key와 owner 없는 구형 요청 경로는 제거했습니다.
- **draw 복구 정책:** migration `0045_draw_operations.sql`로 canonical message별 quota 예약·provider 시작·claim fence·terminal 상태를 영속화합니다. provider 진입 뒤 결과 불명은 inbox manual review로 남기고 자동 재생성·재전송·환불하지 않습니다. 증명된 provider 미진입 예약만 기존 retry 경로에서 해제·재예약하며, 미해결 operation과 연결된 quota 날짜는 자동 삭제하지 않습니다. prompt·이미지 원본 저장은 추가하지 않습니다.
- **오류·수명:** shared retry의 joined error를 보존하고 constructor·초기 Run 실패도 worker drain 후 dependency를 닫습니다. 거절된 draw settlement는 기존 3초 정리 예산과 더 짧은 호출자 deadline을 지키며, provider 실패 지표는 한 번만 증가합니다.
- **SDK 소비:** canonical reply 상태 분류를 사용하고 `sent`·`delivered`·`completed` 같은 구형 완료 별칭을 제거했습니다. SDK가 완전한 응답에서 보존한 오류 code만 안전 재발급의 증거로 사용합니다.
- **복구·경합 수정:** 실제 inbox lease 회수·stale sweep·stale claim이 draw 영수증을 같은 transaction에서 해석합니다. provider 시작 이후 불명은 manual review로 남기고, 미진입 예약은 한 번 환불하되 기존 inbox age 정책을 유지합니다. terminal payload 비식별화와 7일 inbox 보존은 바꾸지 않습니다.
- **잠금·정산:** draw 준비부터 실제 정산 종료까지 release-owned 잠금을 유지합니다. 만료 operation 수를 prune 진행량으로 사용해 1,001건 이상도 기존 pass 예산 안에서 처리하며, unknown outcome을 정산 성공·실패 모두 worker 총계에 반영합니다.
- **독립 게시 의존성:** `iris-client-go/v3 v3.1.0`·`shared-go/v2 v2.11.0`을 사용합니다. 관리자 alias/활성 포인터의 실제 PostgreSQL·session store 통합과 draw 잠금/복구의 실패 전·수정 후 회귀를 확인했습니다.
- **저장소 소유권:** draw 정산·환불·metadata는 앱이, inbox 상태 전이는 transaction-bound 공용 API가 소유합니다. scope·message·attempt·token·정확한 lease를 대조하며 일부 행 불일치나 metadata 누락은 환불까지 전체 rollback합니다. 앱의 공용 inbox 직접 UPDATE와 검사 예외는 두지 않습니다.
- **migration 재실행:** 새 draw 테이블과 인덱스를 기존 `IF NOT EXISTS` 관례에 맞춥니다. 격리 PostgreSQL에서 provider_started 영수증을 넣은 뒤 DDL을 다시 실행해 상태·과금 예약이 유지됨을 확인했습니다.
- **검증:** 실제 PostgreSQL·Valkey의 App 관리 API smoke, 전체 영향 패키지 race와 schema snapshot을 확인했습니다. 별도 실행 파일이 provider 진입 전후·Iris 접수·handoff 전후 등 여섯 지점에서 프로세스를 종료한 뒤 새 프로세스로 복구해 quota 1회·부수 효과 무반복·불명 결과 보존을 검증했습니다. 운영 DB migration·배포·유료 provider 호출은 수행하지 않았습니다.

- **의존성:** Go 1.27.2와 digest 고정 빌더, `golang.org/x/net` v0.60.0, OpenAI v3.74.0,
  Google GenAI v1.73.0 및 사용 중인 간접 의존성을 갱신했습니다. uv는 0.12.24를 사용합니다.
  Dockerfile의 구체적인 버전·명령 문자열을 고정하던 테스트 단언을 제거하고 host 바이너리 유입 차단 검사는 유지합니다.

- **CI:** GOBIN·GOPATH·PATH의 최소 지원 버전 이상 Go 도구를 재사용하며 더 새로운 도구를 다운그레이드하지 않습니다.

## v6.0.2 - 2026-10-06

- CI Python 런타임을 uv 0.12.23과 CPython 3.14.8로 고정했습니다.
- **CI 중복 제거:** pre-push에서 race suite 대상 패키지를 일반 테스트에서 빼 한 번만 실행합니다. staticcheck·modernize와
  겹치던 `moderncheck` 검사기와 자체 테스트, 호출부를 삭제해 `golang.org/x/tools` 직접 의존성이 사라졌습니다.
- **테스트 정리:** runbook·`.env.example` 문구 단언, 퇴역 키 재등장 가드, 어떤 게이트에도 연결되지 않은 테스트 3개를
  삭제했습니다.
- **퇴역 가드 삭제:** 2026-10-06 chatbotgo 운영 원천(stack-secrets master, kt032 `bot.env`·`common.env`, 운영 컨테이너
  env, worker profile)에서 키 0건을 확인하고 퇴역 env 32개·worker profile 설정 2개의 존재 기준 거절을 지웠습니다.
  이 키들은 읽지 않는 이름입니다.

- 답변 수식 변환이 지원하지 않는 명령 하나 때문에 식 전체를 원문으로 남기던 범위를 줄였습니다. `\longrightarrow`·
  `\ne`·`\equiv`·`\pmod`·`\sim`·`\mid`·`\circ`·`\max`·`\gcd`·`\lfloor`·`\big(`·`\textbf`·`\overset`·
  `\substack`·`\ce` 등 LLM 답변에 흔한 명령과 환경 밖 `\\` 줄바꿈·`&`를 지원합니다.
- `$` 짝짓기를 Pandoc 규칙에 맞춰 `$5~$10`·`$5 - $3`·`$TSLA`·`$PATH` 같은 금액·변수 표기에서 `$`와 공백이
  사라지지 않게 했습니다. 닫히지 않은 `\(`·`\[`·`$`·`\begin`과 `[` 줄은 여는 구분자만 원문으로 두고, 뒤 본문의
  Markdown과 다른 수식은 계속 변환합니다. 반복 입력에서도 탐색 비용은 입력 길이에 비례합니다.
- 숫자 뒤 `%`가 같은 줄에서 끝나거나 닫는 구분자 앞에 있으면 백분율로 보존합니다. 반열린구간 `[0, 1)`,
  `|\frac{a}{b}|`, 단항 부호(`x = -1`), 한 글자 근호(`√2`), `:=`, 여러 글자 윗줄(`A̅B̅`)을 읽기 쉽게 표시합니다.
- 문장·표 칸 안에 쓴 `$$…$$`·`\[…\]`는 줄을 나누지 않고, `f\(x\)`·`\[1\]`·`\(주의\)`처럼 수식 신호가 없는
  이스케이프 괄호는 원래 괄호로 표시합니다. `(\frac 명령)`처럼 명령을 설명하는 괄호 문장은 한글을 인자로 삼지 않습니다.
- `shared-go/v2`를 v2.9.2로 올려 답변 Markdown 평문화에서 `3~5일` 같은 범위 표기가 취소선으로 지워지지 않고,
  `**최대 50%**까지`처럼 조사 앞 강조와 목록 안 들여쓰기 문단·코드, `<br>`, 줄 첫머리 날짜, 각주를 바르게 표시합니다.

- 세션 pin/unpin의 PostgreSQL 저장과 Valkey TTL 변경을 정합화합니다. 후속 캐시 변경 실패는
  성공으로 숨기지 않고 반환하며, 같은 요청을 다시 실행하면 저장 상태에 맞춰 수렴합니다.
- inbox 처리 lease의 하한에 자식 command/draw/summary 대기·실행, quota 해제와 finalizer의
  DB 정산을 포함합니다. 새 상한을 만족하지 않는 운영 worker profile은 배포 전에 거절합니다.
- PostgreSQL readiness는 실제 TCP 인증과 `pg_stat_statements` 사용 가능 여부를 확인합니다.
- `iris-client-go/v3`를 v3.0.4로 올려 webhook body timeout을 유한 재시도 대상인 `408`로
  보존하고, v3.0.3의 dispatcher queue-full 오류 처리도 함께 반영합니다.

- 주식 검색을 활성 종목의 심볼·공식명·별칭과 거래소·상품 유형·주식 종류 조건으로 확장합니다. 표기 차이와 심볼 충돌을 처리하고, 레버리지 부호·배수 및 공식명의 명시적 상품 구분을 보존합니다.
- 신규 상장 등 거래 이력이 짧은 종목도 일봉 한 개부터 요약 카드를 생성합니다. 확보한 기간을 표시하고 계산할 수 없는 전일 대비·기간 수익률은 데이터 부족으로 안내합니다.

## v6.0.1 - 2026-10-01

- 비스트리밍 Responses 호출의 공급자 오류 본문을 반환 오류와 로그에서 제외합니다. HTTP 상태와 검증된 오류 메타데이터는 보존하며 취소·타임아웃과 breaker 분류는 유지합니다.
- PostgreSQL 역할 재정합 시 runtime의 기존 직접 database CREATE 권한을 회수합니다. 유효 CREATE 또는 지정된 migrator로의 SET ROLE 권한이 남으면 배포를 거부하고, 기존 membership은 임의로 삭제하지 않습니다.
- `scripts/ci/python-runner.sh`를 iris-bridge 정본과 같게 맞췄습니다. 인자를 해석기 탐색 전에 검사해 `--` 뒤 인자가 없거나 `--print-interpreter`에 인자가 붙으면 usage와 종료 코드 2로 끝나고, `.python-version`은 symlink가 아닌 개행으로 끝나는 한 줄짜리 regular 파일만 받습니다.

## v6.0.0 - 2026-09-28

### 호환성이 깨지는 변경

- `iris-client-go/v3`의 필수 body `messageId`와 일치하는 `X-Iris-Message-Id`, `Msg`·`Room` 단일
  필드, 문자열 멘션 `userId` 계약으로 이관합니다. inbox 식별자는 검증된 `messageId`로만 만듭니다.
  SDK v2가 저장한 구 webhook JSON은 v3에서 거절되므로 Iris 생산자를 먼저 교체하고 이전 inbox의
  활성 행을 모두 drain한 뒤 이 릴리스를 배포합니다.
- type 2 참조 답장의 `src_attachment` URL 소비를 종료합니다. 양수 `srcLogId`의 `src_media`만
  이미지 원본으로 쓰고, 원본 ID가 없는 type 2는 답장 텍스트를 보존하면서 기존 이미지 사용 불가
  안내를 보냅니다. type 27·71의 `src_images`는 유지합니다.
- `shared-go/v2`의 `openaipreset.Message` alias 대신 `llm.Message`를 사용합니다. 의존성은
  `iris-client-go/v3.0.2`, `shared-go/v2.9.1`으로 올립니다.

## v5.0.0 - 2026-09-28

### 호환성이 깨지는 변경

- `0043_drop_retired_webhook_inbox.sql`이 0041 전환 뒤 보존한 구 `public.webhook_inbox`와 전용
  쓰기 거부 함수를 삭제합니다. 기존 0042 이력은 유지합니다. 운영 DB에서는 백업과 실측 행 수·상태·
  7일 종단 보존 경과를 확인한 뒤 이 drop 전용 릴리스를 적용합니다. 새 `iris_webhook_inbox`와
  `chatbot_webhook_inbox_metadata`는 유지합니다.

## v4.0.1 - 2026-09-28

### 변경

- `shared-go/v2`와 `iris-client-go/v2`를 함께 게시된 `v2.8.0`으로 고정합니다. shared-go `v2.8.0`은
  비엄격 `envutil` 파서(`Int`·`Bool`·`Float`·`Duration`)와 `StringAny`, `llm.JSONRequest.SystemPrompt`·
  `openaipreset.Client.GenerateJSON` 같은 호환 API를 삭제한 strict 계약 릴리스입니다. ChatBotGo는
  v4.0.0에서 strict 파서(`IntE`·`BoolE`·`FloatE`·`DurationE`·`Int64E`)로 이관을 마쳤으므로 소스 변경
  없이 pin만 올립니다. iris-client-go `v2.8.0`은 ChatBotGo가 읽지 않는 `ConfigState.WebEndpoint`에
  폐기 예정 표시만 더하며 SDK 동작은 바뀌지 않습니다.
- 로컬 dotenv opt-in `CHATBOTGO_LOAD_DOTENV`는 shared-go `BoolE` 규칙(`1`/`true`/`yes`/`y`/`on`,
  `0`/`false`/`no`/`n`/`off`, 빈 값은 미설정)으로 읽습니다. 해석할 수 없는 값은 경고 없이 dotenv를
  건너뛰던 대신 설정 오류로 기동을 거절합니다. 운영 배포는 이 키를 쓰지 않습니다.
- reply 재시도와 writer guard TTL 갱신이 쓰는 `retry.WithRetry`는 실패 뒤 context 취소·만료로 멈추면 마지막
  오류와 context 오류를 함께 담아 반환합니다. writer guard는 갱신 실패 뒤 종료 context가 취소된 경우
  취소를 식별해 정상 종료하며, 취소되지 않은 갱신 실패의 소유권 상실 처리는 유지합니다.
  prompt guard의 fail-closed 로그에는 원인 분류 `cause` 속성이 붙습니다.

## v4.0.0 - 2026-09-28

### 호환성이 깨지는 변경

- 법률(`!법령`)과 시뮬레이션(`!시뮬`과 하위 명령) 명령·기능을 삭제합니다
  (DEC-20260926-chatbotgo-law-sim-removal). 삭제된 명령 입력은 기존 미지원 명령 처리로
  수렴하며 별도 안내를 보내지 않습니다. 시뮬레이션 Valkey `chatbot:sim:*` 키는 더 읽지 않고
  TTL로 자연 만료됩니다.
- 퇴역한 `LAW_BOT_BEOPMANG_URL`, `LAW_BOT_MAX_ARTICLES`, `LAW_BOT_MAX_CASES`,
  `LAW_INDEX_DIR`, `LAW_KEYWORD_EXTRACTION_TIMEOUT` env와 worker profile의
  `command.law_timeout_ms`·`command.sim_timeout_ms`가 값과 관계없이 존재하기만 해도 기동을
  거절합니다. 배포 전에 운영 env(common.env 포함)에서 `LAW_*` 키를 제거해야 합니다. 이전
  binary는 worker profile의 두 키를 필수로 요구하므로, worker profile 키 제거와 compose의
  `LAW_BOT_BEOPMANG_URL` 전달 삭제, 새 binary 배포는 한 유지보수 단계로 함께 진행합니다.
- 정수·실수·불리언·duration 환경 변수를 shared-go `envutil`의 strict 파서(`IntE`·`BoolE`·
  `FloatE`·`DurationE`·`Int64E`)로 읽습니다. 파싱할 수 없는 값은 경고 로그와 함께 기본값으로
  대체하던 동작 대신 키 이름을 담은 설정 오류로 기동을 거절합니다. CLIProxy breaker 계수의
  음수·uint32 초과 값을 0이나 최댓값으로 자르던 동작과 `cmd/db-migrate`가
  `DB_MIGRATE_*_TIMEOUT`의 0 이하 값을 기본값으로 바꾸던 동작도 설정 오류로 바뀝니다. 배포 전
  운영 env의 해당 키 값이 유효한지 확인해야 합니다. `cmd/db-migrate`도 공통 설정 키(`SERVER_PORT`,
  `LOG_*`, `METRICS_*`, `READY_*`, `ADMIN_*`, `GUARD_*`, `HTTP_*` 등)를 먼저 읽으므로 bot env뿐 아니라
  migrator env(`CHATBOTGO_MIGRATOR_ENV_FILE`)도 확인 대상입니다.
- 일반 질문 strict schema와 prompt에서 `search_status` placeholder를 제거합니다. 검색 상태는
  provider metadata로만 정하며 모델 응답의 `search_status`는 무시합니다. 배포 직후 prompt
  cache key가 바뀌어 첫 요청들은 cache miss가 날 수 있습니다.
- `IRIS_WEBHOOK_REQUIRE_HMAC` 설정을 삭제하고 값과 관계없이(빈 값 포함) 키가 있으면 기동을
  거절합니다. Iris webhook HMAC은 항상 필수입니다. 운영 `bot.env`에 이 키가 남아 있으므로
  chatbotgo-ops가 키를 지운 뒤에만 배포합니다. `.env.example`의 해당 줄도 지웠습니다.
- 퇴역 env 가드를 `internal/config/retired_settings.go`의 통합 퇴역 표 하나로 모으고 존재
  기준으로 통일합니다. `FALLBACK_CHAT_MODEL`·`FALLBACK_CHAT_PROVIDER`·`HANGANG_FALLBACK_URL`은
  이제 빈 값으로 있어도 기동을 거절하고, `IMAGE_QUOTA_FAIL_OPEN`·
  `MENTION_INBOX_TARGET_USER_IDS`·`MENTION_INBOX_TARGET_USER_IDS_FILE`의 거절 문구는
  `<KEY> is retired by <근거>` 형식으로 바뀝니다. 표에 각 가드의 도입 리비전, 제거 조건, 삭제
  시점 또는 재검토 날짜(2026-12-31)를 적었습니다.
- reply `clientRequestId`와 이미지·파일 dedup seed를 canonical message ID(`X-Iris-Message-Id`)
  하나로만 만듭니다. room+chatLogID 해시와 room·user·thread 합성 seed 폴백을 삭제했고,
  canonical ID가 없어 식별자가 비는 reply는 Iris 호출 전에 거절합니다
  (`image.ErrReplyClientRequestIDRequired`). 여러 이미지 batch는 모든 이미지가 식별자를 가질
  때만 batch 식별자를 만듭니다. draw 이미지 reply의 seed가 chatLogID에서 canonical ID로 바뀌지만
  이미지 식별자는 payload hash를 포함하므로 기존 dedup 기록과 겹치지 않습니다. 구 seed로 staged된
  `question_reply_outbox` 비종단 행이 0건임을 운영 확인(2026-09-26)한 뒤 적용합니다.
- 효과 없는 `SESSION_MAX_TURNS`를 퇴역합니다
  (DEC-20260927-stack-chatbotgo-session-max-turns-retirement). admin runtime 응답의
  `sessionMaxTurns`와 Kakao 관리자 상태 메시지의 표시를 지우고, 설정 로드·검증과 compose 전달을
  삭제했으며, 키가 있으면(빈 값 포함) 기동을 거절합니다. Iris Console이 `sessionMaxTurns`를 읽지
  않는 버전을 먼저 배포하고, chatbotgo-ops가 운영 env에서 키를 지운 뒤에만 배포합니다.
- 생산 호출자가 없던 Images API 생성 client와 `IMAGE_API_GROUNDING_MODEL`·`IMAGE_API_MODEL`
  설정을 삭제합니다. 두 키는 이제 존재만으로 기동을 거절하므로 운영 env에서 먼저 지워야 합니다.
- `CLIPROXY_MODEL_CONTEXT_WINDOWS`의 `gpt-5.6*` 항목을 조용히 무시하지 않고 기동 시 거절합니다.
  `gpt-5.6*` session context window는 계속 257,000 tokens로 고정됩니다.
- `DESIGNATED_USER_NAMES`·`NICKNAME_HISTORY_DISPLAY_LIMITS`에서 `roomID/userID` 형식이 아닌 구형
  전역 항목을 버리고 경고만 남기던 동작 대신 설정 오류로 기동을 거절합니다. 오류에는 식별자 없이
  개수나 위치만 싣습니다(2026-09-26 운영 값 전 항목 `/` 형식 확인).
- `IRIS_BASE_URL`을 설정 검증에서 필수로 요구하고, 값이 없을 때 이미지 전송 확인을 끄던 분기를
  삭제합니다. 그 분기만 쓰던 `irisreply.Sender`의 전송 미확인 이미지 메서드(`SendImageReply`·
  `SendImageReplies`)도 삭제해, 이미지 답장은 Iris 전송 확인 경로 하나만 거칩니다. Iris client는
  이전에도 base URL 없이는 만들어지지 않았습니다.
- 참조 답장 context는 Iris canonical 이름만 읽습니다. `srcType`·`src_logId`·`srcMessage` 대체
  이름이 오면 참조 context 전체를 디코드 거절하고, `src_media`가 없는 type 2 참조 이미지는
  `src_type`과 `src_attachment` 문자열 하나로만 해석합니다. 20여 개 추측 키를 5단까지 뒤지던
  이미지 URL 탐색을 삭제했습니다.
- media marker 없이 attachment `url`만 가진 직접 이미지 메시지는 더 관찰 저장하지 않습니다. Iris
  webhook은 직접 이미지에 url을 싣지 않으므로 운영 경로는 바뀌지 않습니다.
- `!채팅` 통계 집계가 room event record의 `eventType`·`createdAtMs`만 씁니다. payload의 시각·종류
  추측 키와 단위 추정을 삭제했고, `createdAtMs`가 없는 대상 채팅 record는 오류로 드러냅니다.
  Iris가 Kakao `message_type` NULL row에 싣는 빈 `eventType`은 채팅이 아닌 이벤트로 건너뜁니다.
- Claude 계열 모델에만 `response_mode`를 채우던 응답 parse profile을 삭제합니다. 모든 모델 응답이
  같은 strict 계약을 따르며, 운영 `CHAT_MODEL`·`IMAGE_VISION_MODEL`에 Claude 계열이 없음을
  2026-09-26에 확인했습니다.
- 질문 structured 응답이 strict JSON으로 해석되지 않을 때 원문에서 JSON 객체 후보를 추출해 다시
  해석하던 salvage 경로를 삭제합니다. 앞뒤에 산문이 붙은 응답은
  `structured_output_fallback{reason=parse_failed}`와 함께 오류로 끝나며 `reason=parse_recovered`는 더
  나오지 않습니다. 30일 운영 로그의 `parse_recovered`가 0건임을 2026-09-26에 확인했습니다.
- `RESPONSE_RENDERER_PATH` 파일의 `fallback_locale`을 필수로 요구하고, 그 locale 라벨이
  `UI_LABELS_PATH` catalog에 없으면 기동을 거절합니다. 값이 비면 `en`으로 채우던 설정 load·render의
  이중 기본값과 라벨 해석의 암묵적 `en` 후보를 삭제했습니다. 이미지에 들어가는
  `configs/response_renderer.yml`(`fallback_locale: en`)과 `configs/ui_labels.yml`은 이미 조건을
  만족합니다.
- rollout flag를 운영 값 하나로 고정하고 다른 분기를 삭제합니다
  (DEC-20260926-chatbotgo-rollout-flags-retirement). 답변은 방 유형과 무관하게 평문 렌더러를 거쳐
  Iris 일반 텍스트로만 보내며 Iris 네이티브 Markdown 전송 경로를 삭제했습니다. thread 이미지는 항상
  Iris graft 경로를 씁니다. 질문 답변은 structured output 한 경로만 쓰며, 비구조 프롬프트
  (`bot.developer`, `bot.developer_guidance.*`, `bot.time_context`)와 persona의 비구조 developer
  변형, 원문 답변 경로를 삭제했습니다. 운영(2026-09-26 확인: 평문 렌더, structured output, graft
  준비됨)은 이미 남긴 경로만 썼으므로 모델에 보내는 프롬프트와 전송 형식은 바뀌지 않습니다.
- structured output을 지원하지 않는 chat provider(예: `moonshot_chat_completions`)는 structured
  output과 memoryv2 patch를 끄고 계속하던 동작 대신 기동을 거절합니다. CLIProxy client도 strict
  (`json_schema`)나 prompt-schema(DeepSeek `json_object`) 구조화 출력을 지원하지 않는 provider에
  응답 형식을 요청하면 `json_object`로 낮추지 않고 전송 전에 `ErrStructuredOutputsUnsupported`로
  거절합니다. 운영 provider(`openai_responses`)는 영향이 없습니다.
- `IMAGE_GENERATION_BACKEND`(유효 값 `responses` 하나), `IMAGE_THREAD_GRAFT_READY`,
  `PLAINTEXT_RENDER_ENABLED`, `PROMPTS_STRUCTURED_OUTPUTS` 설정을 삭제하고, 장기기억 제거 뒤 가드
  없이 무시되던 `LONG_TERM_MEMORY_ENABLED`와 `MEMORY_*` 12개 키(합계 13개)를 퇴역 표에
  넣었습니다. 모두 값과 관계없이(빈 값 포함) 키가 있으면 기동을 거절합니다. 운영 `bot.env`에 앞의 세 키가 남아 있으므로
  chatbotgo-ops가 bot.env·common.env·stack-secrets master와 컨테이너 env에서 키를 지우고 0건을
  확인한 뒤에만 배포합니다. `.env.example`의 해당 줄도 지웠습니다.

### 변경

- `iris-client-go/v2`를 게시된 `v2.7.0`으로 고정해 reply 결과 불명 오류 보존과 서버 퇴역 사전 이관 계약을 적용합니다.
- `shared-go/v2`를 검증된 `v2.7.2`로 고정해 inbox prune의 호출당 삭제 상한을 보장합니다. 이 패치는 기존 공개 API와 TLS env 폴백을 유지합니다.
- migration 0013이 대체한 수동 `pg18-nickname-projection-index.sql` 운영 SQL과 README 절을
  삭제합니다(운영 `schema_migrations`에 0013 적용 확인).
- memoryv2 저장소의 `LoadOrMigrate`를 `Load`로 바꾸고, 쓰는 곳 없이 읽기만 하던 meta 필드
  (`schema_version`·`merge_version`·`renderer_version`·`migration_state`)를 삭제합니다. 이전 버전이
  남긴 hash 필드는 세션 TTL로 사라집니다.
- reply outbox에 저장되지 않은 답변을 보낸 뒤 세션 기록이 실패하면 결과를 버리지 않고
  `answer_pipeline_stage{stage=session_finalize_failed}`로 남깁니다. 전송 receipt가 없어 재처리하면 같은
  답변을 다시 보내므로 처리 실패로 보고하지 않는 동작은 그대로입니다.
- 그림 답장을 보낸 뒤 세션 기록이 실패하면 결과를 버리지 않고 room이 붙은
  `draw_session_finalize_failed` 경고로 남깁니다. 이미지는 이미 전송됐으므로 재시도하지 않습니다.
- 질문 답변 pipeline에서 질문이 아닌 명령용으로 남아 있던 도달할 수 없는 직접 전송·세션 기록 분기를
  삭제합니다. pipeline 호출자는 `!질문`과 이미지 질문뿐이며 모든 답변은 reply outbox를 거칩니다.
- Iris client에 bot token을 공유 비밀(`WithHMACSecret`)로도 넘기던 옵션을 삭제합니다
  (DEC-20260926-stack-iris-client-go-role-secrets). bot token은 bot-control 역할에만 쓰이므로 ChatBotGo가
  보내는 요청의 서명은 바뀌지 않고, 호출하지 않는 Iris `/config*`(Inbound 역할)는 bot token으로 서명되지
  않습니다.
- 운영 호출자가 nil을 넘기지 않는 context 인자의 nil 방어 15곳과, 그 방어만 하던 항등 helper
  (`replyContext`, `nonNilContext`, `detachedContext`, profile runtime의 `ReplyContext`)와
  `media.ErrMediaContextNil`을 삭제합니다.
- migration 결과 스키마를 제약·트리거·함수 md5·reloptions까지 직렬화해 golden과 비교하고, 적용된 migration 파일의 sha256을 고정해 in-place 수정을 막습니다. 운영 catalog 대조 절차는 `docs/current/runbooks/schema-snapshot.md`에 둡니다. 런타임 동작 변경은 없습니다.
- webhook inbox의 사용하지 않는 합산 backlog 조회와 type-assertion fallback을 제거합니다. active backlog는 5초, terminal backlog는 1분의 독립 주기로 계속 갱신합니다.
- 호출되지 않는 usage Record/Reserve/Finalize 경로를 제거하고, 사용량 예약·확정은 reply outbox의 `StageReply`·`MarkReplyDelivered` 경로로 유지합니다.
- 사용하지 않는 session summary 읽기·수정과 nickname projection의 `last_error` 쓰기, observed-room 수집 경로를 제거합니다. 직전 binary rollback을 위해 summary 열과 INSERT의 빈 문자열은 유지하고, observed-room 테이블도 삭제하지 않습니다.
- 사용량 보존 정리에 `image_quota_usage`를 포함해 `AI_USAGE_RETENTION_DAYS` 기준을 지난 KST 날짜의 행을 배치 삭제합니다.
- 기동 스키마 검증의 인덱스 검사를 공통 목록 비교로 합치고, 퇴역 예정 `chatbotgo_observed_rooms`와 인덱스 `idx_question_reply_outbox_retention`·`idx_mention_digest_claims_active_return`을 필수 목록에서 뺍니다. 실제 객체와 migration은 유지하며 DROP은 후속 릴리스로 분리합니다.
- migration 0042가 session thread binding 함수 `bind_explicit_session_thread(text,text,text,text)`,
  `bind_session_thread(text,text,text,text)`,
  `bind_session_thread_internal(text,text,text,text,boolean,timestamptz)`의 PUBLIC EXECUTE만 회수합니다.
  함수 소유자(migrator)와 runtime의 명시 EXECUTE, 함수 본문·인자, 전역 default privilege는 그대로라
  앱 동작은 바뀌지 않고, 모니터링 등 비앱 role은 세 함수를 호출할 수 없습니다. 적용은 정상 `db-migrate`
  경로(함수 소유 migrator)로 합니다.
- migration lint는 `REVOKE` 문으로만 이루어진 파일의 멱등성을 인정합니다. 비멱등 DDL이
  함께 있으면 기존 검사를 유지하며, 승인된 0042 SQL에 불필요한 조건문을 추가하지 않습니다.

### 수정

- 멘션 답변을 평문으로 렌더링할 때 `@닉네임` 줄까지 렌더러를 거쳐, 닉네임에 백슬래시 이스케이프나
  강조 표시 같은 Markdown 문자가 있으면 전송 data의 `@닉네임`이 멘션 대상과 달라져 Iris가 400으로
  거절하던 문제를 고칩니다. 멘션 줄은 원문 그대로 두고 본문만 렌더링합니다.
- recent 턴 수가 비상 상한을 넘어 memoryv2 overflow 표식이 세워지면 context window를
  확인할 수 없는 경우에도 압축을 실행합니다. 이전에는 window 확인이 먼저 반환되어 overflow
  압축이 건너뛰어졌습니다.
- nickname 변경 알림이 member identity용 metadata를 만들 때 canonical message ID를 떨어뜨려
  room+chatLogID 해시 식별자로 전송되던 문제를 고칩니다. 이제 원 메시지의 canonical 식별자로
  `clientRequestId`를 만듭니다.
- pre-push 일회용 PostgreSQL을 정리할 때 이미지가 선언한 익명 volume도 함께 지워 빌드 호스트에 남지 않게 합니다.
- 관리 AI 관측 보존 정리가 잠금 선택 집합을 CTE로 한 번만 확정해 삭제하도록 바꿔, `IN` subquery가 재실행되면 한 번에 1000행을 넘겨 지우던 문제를 수정합니다. 30일 기준·오래된 순서·`SKIP LOCKED`는 유지합니다.

## v3.0.4 - 2026-09-25

- `shared-go v2.7.1`과 gRPC 수정 안정판 `v1.83.2`를 고정하여 `CVE-2026-84445` / `GO-2026-6443`을 해소합니다. 개발 버전·로컬 replace 없이 공개 모듈을 사용합니다.

## v3.0.3 - 2026-09-24

- 세션 metadata 확정 뒤 인덱스·활성 포인터를 게시하고 삭제 표식과 session 잠금으로 재게시 경합을 막습니다. ghost prune 순회·키 예산과 인덱스 cap을 보장하고 퇴역 transcript 정리를 제거합니다.
- shared-go v2.7.0의 정리된 공용 계약을 고정합니다.

## v3.0.2 - 2026-09-24

### 수정

- 게시된 shared-go v2.6.4와 iris-client-go v2.6.2를 고정해 QUIC·OpenAI 클라이언트와 공용 전송 패치를 함께 적용합니다.
- CI Python 실행기와 uv 부트스트랩을 0.12.18로 정렬합니다.
- PostgreSQL 컨테이너의 태그와 배포 후보의 이미지 ID가 달리 표현돼도 실제 이미지 ID가 같으면 재배포 가드가 불필요하게 중단하지 않도록 수정합니다.

## v3.0.1 - 2026-09-21

### 수정

- `!요약` 진행 안내의 발화 phase를 분리해 최종 결과·빈 결과·오류 안내가 같은
  `ClientRequestID`로 충돌하던 문제를 수정합니다. 커서 이후 1,000건이 꽉 찬 경우에도
  해당 페이지를 사용해 미요약 구간을 건너뛰지 않습니다.
- Kakao type=1 장문 명령의 전체 `.txt` 본문을 출처 검증 후 복원합니다. 조회·다운로드·
  크기·인코딩·미리보기 검증에 실패하면 부분 질문을 실행하지 않고 실패를 안내합니다.

## v3.0.0 - 2026-09-12

### 호환성이 깨지는 변경

- 이미지 분석 준비 실패 안내를 생성 답변과 구분하는 `question_reply_outbox.reply_kind`를
  migration `0039`로 추가합니다. required schema는 25열이 되며 이전 binary와 혼합 실행이나
  단순 rollback을 지원하지 않습니다. Migration 성공 뒤에는 새 schema 호환 binary로
  roll-forward해야 합니다.

### 수정

- 이미지 질문 재처리가 저장된 답변과 준비 실패 안내를 source 다운로드·vision 호출보다 먼저
  복원합니다. 전송 결과가 미확정이어도 최초 notice 본문·target·request ID를 유지하고,
  이미지·provider·prompt guard·session 상태가 바뀐 재처리에서 다른 안내나 LLM 생성을 막습니다.
- 이미지 다운로드와 vision 생성을 별도 제한 시간으로 실행해 다운로드가 vision 예산을 소진하지
  않도록 하고, 취소된 다운로드 뒤에도 제한된 저장 context로 notice를 보존합니다.

### 변경

- `iris-client-go/v2`를 검증된 `v2.6.0`으로 갱신합니다.

## v2.0.3 - 2026-09-11

### 개선

- 토큰 사전 계산의 성공·건너뜀·실패를 원인별 메트릭으로 기록합니다. 요청 형식 오류와
  경로 불명·미지원 결과를 구분하며 기존 400/404/422의 생성 지속 동작은 유지합니다.
  답변 생성 후 사용량 보충용 계산은 사전 계산 지표에 포함하지 않습니다.

## v2.0.2 - 2026-09-11

### 수정

- 토큰 사전 계산에서 이전 assistant 답변을 Responses의 문자열 메시지 형식으로 보냅니다.
  대화 이력을 `input_text` 배열로 전송해 HTTP 400이 발생하고 사전 계산이 생략되던 문제를 수정했습니다.

## v2.0.1 - 2026-09-07

### 수정

- 질문 스레드별 세션을 분리하고 같은 root의 후속 질문·재처리는 기존 세션으로 수렴시킵니다.
- LaTeX와 Markdown의 미지원 원문·코드·링크를 보존하고 수식·멘션의 방별 전달 경계를 맞춥니다.
- shared-go v2.5.2의 URL 강조 경계와 보호 표식 수정을 정식 의존성으로 반영합니다.
- webhook inbox claim의 partition 순서와 lock 동작을 보완하고 tidy 검사를 발행 시점에 실행합니다.

- `/responses/input_tokens` 요청 본문에서 `temperature`, `prompt_cache_key`, `max_tool_calls`를
  제거합니다. 이 세 필드는 해당 엔드포인트 계약에 없어 OpenAI가 `400 unknown_parameter`로
  거부하며, `CountInputTokens` 실패는 우아하게 스킵되지 않고 `!질문` 경로 전체를 중단시킵니다.
  `/responses` 스트리밍 본문의 필드 집합은 그대로 유지합니다.
- OpenAI 직결 `POST /v1/responses/input_tokens`가 400/404/422를 주면 `CountInputTokens`가
  `ErrInputTokenCountUnsupported`로 접어 pre-generation compaction만 건너뛰고 `!질문` 생성은
  `/responses`로 계속 진행합니다. 오류 본문 `message`는 남기지 않고 `type`/`code`/`param`만
  남깁니다. 2026-09-05 운영에서 같은 바이너리가 일부 `!질문`만 input_tokens 400으로 중단하고
  직전 짧은 질문은 통과한 사례가 있습니다. 5xx는 기존처럼 생성을 중단합니다.

### 변경

- 루트에서 열린 답장 스레드의 같은 owner `implicit_reply`를 세션 복원에 사용해, 그 스레드의
  후속 `!질문`이 새 세션을 만들지 않고 루트 대화를 이어갑니다. exact metadata와
  `!세션` `explicit_load`가 우선하고, 다른 사용자 binding은 쓰지 않습니다.
- `deploy/compose/chatbotgo.yml`이 `CHAT_PROVIDER`와 `CHAT_MODEL`을 새 보간 입력
  `CHATBOTGO_CHAT_PROVIDER` / `CHATBOTGO_CHAT_MODEL`에서 받습니다. 기본값은 기존 운영값
  (`vertex` / `gemini-3.8-flash`)이라 동작이 바뀌지 않으며, CLIProxy 경유와 OpenAI
  직결(`https://api.openai.com/v1`) 사이를 코드 변경 없이 왕복 전환할 수 있습니다.
  `CHAT_*`가 아닌 전용 이름을 쓰는 이유는 `common.env`에 남은 이전 실험 값이 재배포만으로
  누출되는 것을 막기 위해서입니다. 두 값은 한 쌍이므로 함께 바꿔야 합니다.

## v2.0.0 - 2026-09-04

### 호환성이 깨지는 변경

- Iris webhook 발신자가 지원하지 않는 ChatBotGo H3 client-certificate 인증과
  `CHATBOTGO_H3_CLIENT_CA_FILE`, `CHATBOTGO_H3_REQUIRE_CLIENT_CERT` 설정을 제거합니다.
  서버 TLS와 필수 HMAC v2 검증은 유지합니다.
- 비내구 webhook 실행 경로를 제거하고 PostgreSQL durable admission, dedup과 reply outbox만
  production 경로로 사용합니다.

### 추가

- Toss 주식 카드 명령과 별칭 rulepack을 추가하고 회사·상품·심볼 충돌 우선순위를 한 owner에
  결속합니다.
- 첫 진행 응답과 Iris reply confirmation의 end-to-end latency를 계측합니다.

### 변경

- 기본 Vertex 모델을 Gemini 3.8 Flash로 갱신하고 web grounding 준비와 진행 알림을 병렬화합니다.
- kt032 systemd identity·경로와 static-secret manifest 권위를 실제 runtime topology에 맞춥니다.
- Go toolchain을 `1.27.1`로 올리고 OpenTelemetry, OpenAI·GenAI, gRPC와 container builder
  dependency graph를 갱신합니다.
- Iris client와 lifecycle·webhook 구성의 중복 조립 경로를 제거하고 `iris-client-go v2.4.2`,
  `shared-go v2.5.0`에 고정합니다.

## v1.5.0 - 2026-08-29

### 추가

- Mention Inbox가 admission 시 보존한 일반·thread 문맥과 검증된 숫자 ID로
  `https://short.holoshi.com/k/...` 소유 링크를 생성합니다. 문맥이 확정되지 않은 기존 row는
  잘못된 링크로 추정하지 않고 `위치 확인 불가`로 표시합니다.
- 이미지 source memory/Valkey 저장소와 queue-full notice suppression map에 명시적 용량 상한과
  deterministic eviction을 추가했습니다.

### 보안

- web grounding citation은 exact HTTPS URL 문법, credential 부재, bounded URL/title, local/private
  host 차단을 통과한 출처만 렌더링합니다.
- message-scoped reply ID가 기존 exact session thread와 충돌하면 outbox stage가 다른 활성 세션으로
  재결속하지 않고 영구 충돌로 거부합니다.
- PostgreSQL runtime과 migration role을 분리하고 migration DSN을 bot-visible cert mount에서
  제거했습니다. 배포 preflight가 pgx query authority override를 거부하고 안전하게 읽은 DSN
  snapshot을 실제 migrator process에 전달합니다.
- Compose가 소유하는 H3 server/client certificate·key·CA를 고정 경로에서 mutation 전에
  검사하며 symlink, mount 밖 health CA, bot-visible legacy migration credential을 거부합니다.

### 변경

- Iris가 관찰된 thread 없이 message-scoped reply ID만 제공한 요청은 `room + user` session root와
  user lock을 공유합니다. 실제 관찰된 thread는 기존 exact binding을 유지합니다.
- 새 이미지 생성은 Responses `image_generation` 경로만 사용하고, 이미지 편집 moderation 거부를
  다른 endpoint로 자동 fallback하지 않습니다. 실패·거부·미확정 delivery outcome은 success로
  강등하지 않습니다.
- 이미지 quota는 provider 호출이 시작된 시점에 소비를 확정하며, provider 호출 전 admission 실패만
  reservation을 반환합니다.
- PostgreSQL 18 role bootstrap은 database/schema/legacy object ownership과 default privilege를
  migrator에 결속하고 runtime identity에는 DML만 허용합니다.
- CI ownership gate가 app workflow 전체를 module-specific SHA-256 snapshot으로 고정해 early
  exit, folded/flow YAML, custom shell, environment injection과 필수 gate 삭제를 거부합니다.
- GitHub Actions 허용 정책 안에서 Python은 공식 `setup-python` action으로 고정하고 `uv`는
  검증된 버전을 Python module로 설치합니다.
- `shared-go v2.1.0`과 `iris-client-go v2.3.1`을 채택해 mTLS healthprobe와 bounded JSON
  transport·canonical webhook message ID 계약을 검증된 릴리스에 고정합니다.

## v1.4.2 - 2026-08-26

### 변경

- Go 1.27 관용구 정렬을 적용하고, 자체 Modern Go 검사를 타입 인식 방식으로 전환해 import
  alias와 지역 변수 shadowing을 구분하면서 표준 패키지 호출만 검사합니다.
- `shared-go v2.0.4`와 `iris-client-go v2.2.3`을 채택해 공통 hot path와 H3 취소 경계를
  검증된 불변 릴리스에 고정했습니다.

## v1.4.1 - 2026-08-26

### 수정

- 관리자 변경 성공 응답보다 감사 기록을 먼저 영속화하고, 손상된 memory metadata와 잘못된
  file-backed 설정·timeout·짧은 관리자 토큰을 fail-closed로 거부합니다.
- shared H3 인증서 reloader와 `shared-go v2.0.3`, `iris-client-go v2.2.2`를 채택해 인증서
  재적재와 취소된 H3 resolve 경계를 최신 계약으로 정렬했습니다.

## v1.4.0 - 2026-08-26

### 추가

- Vertex AI를 일반 답변과 웹 grounding의 네이티브 provider로 추가했습니다. file-backed 인증과
  프로젝트·리전·모델 설정을 기존 fail-closed runtime 설정 경계에서 전달합니다.

### 수정

- 배포 bundle이 Vertex 및 선택적 CLIProxy runtime 설정을 누락하던 문제를 고쳤습니다.
- 사용자 응답의 출처 URL을 노출 문자열 대신 Markdown 링크로 렌더링합니다.

### 변경

- **변경**: `golangci-lint` 설정에서 `exclusions.rules`와 `exclusions.paths`를 전부 제거했습니다.
  `exclusions`에는 `generated: strict`와 `warn-unused: true`만 남아 세 Go 저장소의 구조가
  동일해집니다. 전역 `text` 예외는 대상 지점을 지정하지 않아 앞으로 생기는 같은 종류의 진짜
  위반까지 함께 삼키기 때문입니다. 그 예외들이 가리던 위반은 코드 수정으로 해소하고, 실제
  오탐만 해당 줄의 `//nolint`·`#nosec` 주석에 사유를 적어 남겼습니다.
- Go 기준을 `1.27.0`으로, builder 이미지를 `golang:1.27.0-trixie`(digest pin)로, `golangci-lint`를
  `v2.13.1`로 올렸습니다. Go 1.27 `go fix` modernizer 재작성(`errors.AsType`, 내장 필드 리터럴)을
  적용하고 gofumpt 설정을 `extra.group-params`로 옮겼습니다. user lock 토큰 생성은
  `github.com/google/uuid` 대신 Go 1.27 표준 `uuid`를 사용합니다.

## v1.3.0 - 2026-08-21

### 추가

- `WEB_SEARCH_MODE=anthropic_messages`를 추가했습니다. 일반 답변 provider는 그대로 두고, Anthropic Messages 호환
  엔드포인트(`WEB_SEARCH_ANTHROPIC_BASE_URL`, `WEB_SEARCH_ANTHROPIC_API_KEY`/`_FILE`, `WEB_SEARCH_ANTHROPIC_MODEL`)의
  서버 측 `web_search_20250305` 도구로 답변 completion 앞에 근거 요약과 출처를 만든 뒤 `[UNTRUSTED CONTEXT]`로 답변
  프롬프트에 주입합니다. DeepSeek(`https://api.deepseek.com/anthropic`)처럼 OpenAI 호환 경로에 내장 검색이 없는 공급자도
  같은 설정으로 웹 그라운딩을 사용할 수 있으며, 기존 `native`·`disabled` 모드는 그대로 유지됩니다.
- `WEB_SEARCH_ANTHROPIC_MAX_USES`(기본 3)와 `WEB_SEARCH_GROUNDING_TIMEOUT`(기본 30s)을 추가했습니다. grounding 호출이
  실패하거나 시간을 초과하면 답변은 근거 없이 계속 생성되며, `chat_bot_web_search_grounding_total{status}` counter와
  `web_search_grounding_*` stage 로그로 드러납니다. ask worker `command.ask_timeout_ms` 최소값은
  `stream + cleanup + grounding`으로 확장됩니다.

## v1.2.0 - 2026-08-21

### 추가

- `deepseek_chat_completions` provider를 추가했습니다. `CLIPROXY_BASE_URL` host가 `api.deepseek.com`이면
  자동 판별되며, OpenAI 호환 Chat Completions로 텍스트 답변과 이미지가 첨부된 `!질문`(user content part
  `image_url` data URL + `detail`)을 모두 처리합니다. DeepSeek는 `json_schema` response_format을 거부하므로
  client가 `response_format`을 `json_object`로 내리고 요청 스키마를 system 메시지 끝에 실어 strict structured
  outputs와 memoryv2 patch 생성을 그대로 유지합니다. 내장 web_search와 이미지 생성은 지원하지 않습니다
  (`WEB_SEARCH_MODE=disabled`, `IMAGE_GENERATION_ENABLED=false` 필요).
- `IMAGE_VISION_MODEL`을 추가했습니다. 이미지가 첨부된 `!질문`에만 적용되는 모델이며 빈 값이면 `CHAT_MODEL`을
  그대로 사용합니다.
- memoryv2 known context window 표에 `deepseek-v4*` 1,000,000 tokens를 추가해, override 없이도 DeepSeek 세션이
  압축 대상이 되게 했습니다. `scripts/chatbotgo-redeploy.sh`의 CLIProxy readiness preflight도
  `deepseek_chat_completions`를 `/v1/models` 프로브 대상으로 받아들입니다.

### 변경

- `cliproxy.Client.SupportsStrictStructuredOutputs()`를 `SupportsStructuredOutputs()`로 바꿨습니다. 네이티브
  `json_schema`(OpenAI Responses·Google)뿐 아니라 프롬프트 스키마 방식(DeepSeek)도 구조화 출력 가능으로 판정하며,
  Moonshot은 종전대로 비활성화됩니다.
- Chat Completions provider의 `json_schema` → `json_object` 강등 디버그 로그를
  `cliproxy_moonshot_json_schema_downgraded`에서 provider 속성을 가진
  `cliproxy_chat_completions_json_schema_downgraded`로 바꿨습니다.

## v1.1.1 - 2026-08-21

### 변경

- cliproxy SSE 스트림이 `event: error`로만 오는 상류 실패를 무시하던 경로를 닫았습니다.
  이제 `response.error`·`response.failed`·`response.incomplete`와 동일하게 `ErrStreamFailed`로
  처리하므로, 크레딧 소진 같은 실패에서 부분 응답이 정상 완료처럼 흘러가지 않습니다.
- 실패 오류 문구에 상류 코드(`code`, `error.code`, `response.incomplete_details.reason`)를
  덧붙여 진단이 가능하게 했습니다. 코드는 열거형 식별자 형태(영숫자와 `_`·`-`·`.`, 64자 이하)일
  때만 사용하고 그 외에는 통째로 버리며, provider가 제어하는 `message` 필드는 어떤 경우에도
  오류 문구에 넣지 않습니다.

## v1.1.0 - 2026-08-21

### 변경

- 적대적 감사에서 확정된 결함 11건을 수정했습니다.
  - 브레이커가 half-open 프로브 성공을 폐기하고 영구히 열린 채 고착되던 문제를 고쳤습니다.
    프로브 permit에 단조 증가 ID를 부여하고 실패 프로브의 최대 ID를 워터마크로 남겨,
    그보다 오래된 성공만 폐기합니다. 공급자가 복구되어도 트래픽이 꾸준하면 절대 닫히지
    않던 상태가 사라집니다.
  - 실행되지 않은 webhook inbox job이 재시도 횟수를 소모하고 마지막 한 번이면 payload까지
    지운 채 dead로 확정되던 경로를 닫았습니다. 실행 여부를 outcome 값이 아니라 handler
    실행 플래그로 판별하고, 미실행 job은 attempts를 되돌려 pending으로 복귀시킵니다.
  - prepare 단계에서 멈춘 mention claim에 전용 만료 창(1시간)을 두어, 해당 사용자의 메시지
    파이프라인이 영구히 막히던 문제를 고쳤습니다.
  - 압축이 추출한 facts가 브리프에 렌더되지 않아 모델 컨텍스트에 도달하지 못하던 누락을
    보완했습니다.
  - 프롬프트 가드가 patch를 전부 비운 경우 압축 커밋을 fail-closed로 막아, 원본 turn이
    이관 없이 삭제되던 경로를 닫았습니다.
  - 이미지 API 클라이언트에 절대 상한이 없어 무한 대기가 가능하던 문제를 고쳤습니다.
    상한은 `CLIPROXY_TIMEOUT`·`IMAGE_VISION_TIMEOUT` 설정값을 그대로 따르며, 설정이 더
    짧은 경우에만 5분 하한이 적용됩니다.
  - 토큰 카운트 응답에 본문 크기 상한을 적용했습니다.
  - mention claim 삽입에 멱등성 가드를 넣어 webhook 재전달이 무한 실패 루프를 만들던
    문제를 고쳤습니다.
  - 표시명을 이스케이프한 뒤가 아니라 이스케이프 결과 폭을 기준으로 잘라 렌더 예산 초과를
    막았습니다.
  - 그림 생성 요청이 동시 실행 관문에 막히면 접수도 이미지도 실패 안내도 없이 잔여 할당량
    한 줄만 남기고 사라지던 문제를 고쳤습니다.
  - 이미지 생성 결과가 `nil`일 때의 역참조를 방어했습니다.
- `shared-go`를 `v1.54.0`으로, `iris-client-go`를 `v2.1.3`으로 올렸습니다.

## v1.0.7 - 2026-08-21

### 변경

- `shared-go`를 `v1.53.1`로 올려 OTLP endpoint가 URL 형식(`http://host:4317`)을 받습니다.
  `OTEL_EXPORTER_OTLP_ENDPOINT`를 URL 형식으로 두면 기동 시 otel SDK가 남기던 `parse url`
  경고가 사라지며, trace export 동작은 동일합니다. (#113)

## v1.0.6 - 2026-08-21

### 변경

- prompt composer가 plain·structured 두 경로 모두에서 세션 블록(요약·대화 턴)의 마지막 non-assistant
  메시지에 prompt cache breakpoint를 표시합니다. 그동안 정적 prefix(system·developer·identity)만
  캐시되고 대화 본문은 매 턴 전량 재과금됐습니다. OpenAI explicit prompt cache의 요청당 cache write
  상한(4개)에 맞춰 가장 긴 경로에서 breakpoint가 정확히 4개임을 테스트로 고정했습니다. (#112)

## v1.0.5 - 2026-08-21

### 변경

- `iris-client-go v2.1.2`로 갱신했습니다(내부 `randomhex` 도달 불가 분기 제거, 동작 동일).

## v1.0.4 - 2026-08-20

### 변경

- guard escalation이 abuse tracker(Valkey) 오류에서 fail-open으로 통과시킨 횟수를
  `chat_bot_guard_escalation_fail_open_total{stage="muted_check"|"record"}`로 노출합니다. 통과 방향은
  그대로이며, 예외 기록은 iris-stack `docs/agent-workflows/gpt-style-fallback.md` 7.1절에 있습니다.
- `IRIS_HTTP_TIMEOUT_SECONDS`·`IRIS_HTTP_DIAL_TIMEOUT_SECONDS`·`IRIS_HTTP_RESP_HEADER_TIMEOUT_SECONDS`의
  비정수·0 이하·overflow 값을 더 이상 조용히 기본값으로 처리하지 않고 config 로딩 오류로 거절합니다.
  지원하지 않는 `IRIS_TRANSPORT` 값은 `IRIS_BASE_URL`이 비어 있어도 검증 오류로 보고합니다. 미설정은
  기존 기본값 그대로입니다.
- map 형식 env(`ADMIN_USER_ROLES`, `DESIGNATED_USER_NAMES`, `NICKNAME_HISTORY_DISPLAY_LIMITS`, inline과
  `_FILE` 모두)의 잘못된 항목(구분자 없음·빈 키·빈 값·중복 키)을 조용히 버리거나 마지막 값으로
  덮어쓰지 않고 로딩 오류로 거절합니다. 오류 메시지는 항목의 1-based 위치(`entry #N`)만 담고 항목 본문
  (Kakao id·닉네임)은 남기지 않으며, `ADMIN_USER_ROLES` 검증 메시지도 사용자 id 대신 개수만 보고합니다.
  `NICKNAME_HISTORY_DISPLAY_LIMITS`는 비정수·0 이하 값도 거절합니다. db-migrate 컨텍스트도 같은 검증을
  통과해야 합니다. 배포 전 호스트 env·secret 파일의 세 키에 이런 항목이 없는지 확인이 필요합니다.
- Iris webhook 메시지의 canonical id는 inbox runtime이 ctx에 넣은 값만 사용하고, 실패를 빈 값으로
  감추던 재계산 경로를 제거했습니다.
- 운영에서 두 번째 image creator를 배선한 적이 없어 도달할 수 없던 `chainedImageCreator`의 fallback
  경로(primary 비활성화, fallback 예산, `draw_fallback_used` 로그)를 제거했습니다. primary timeout과
  cleanup reserve 예산 동작은 그대로입니다. 테스트에서만 쓰이던 `memoryv2.DefaultContextWindow` 상수를
  삭제했습니다.

## v1.0.3 - 2026-08-20

### 변경

- Stack Worker Contract contraction 이후에도 남아 있던 `chat_bot_worker_*` managed-pool 및
  finalizer metric writer를 제거했습니다. worker queue/executor 상태는 sealed registry의
  `iris_stack_worker_*` 단일 vocabulary로만 노출합니다.

## v1.0.2 - 2026-08-20

### 변경

- Stack Worker Contract cutover가 끝나 `shared-go`의 temporary legacy webhook scheduler metric
  switch 사용을 제거했습니다. webhook queue/executor 상태는 sealed registry의
  `iris_stack_worker_*`만 노출합니다.

## v1.0.1 - 2026-08-20

### 수정

- production `GOWORK=off` build가 Stack Worker Contract 구현을 포함한
  `shared-go v1.52.3`과 `iris-client-go/v2 v2.1.1`을 직접 사용하도록 module pin과
  transitive module graph를 정렬했습니다.

## v1.0.0 - 2026-08-20

### 추가

- `STACK_WORKER_PROFILE_FILE`의 strict `chatbotgo/bot` profile을 필수화하고 실제 PostgreSQL
  inbox와 command/draw/summary/compaction pool을 `/diagnostics/workers` 및
  `iris_stack_worker_*` metric으로 노출합니다. Expand rollout 동안 기존 managed-worker
  metric도 같은 pool snapshot에서 병행 노출합니다.
- `iris-client-go/v2 v2.0.0`을 pin하고 Iris webhook 수신 계약을 HMAC v3-only로
  전환했습니다. nonce replay 방지는 명시적 Valkey store를 요구하며, v2 성공 metric과
  암묵적 in-memory fallback을 제거했습니다.
- KakaoTalk 26.7의 인증된 media capability를 direct, referenced, observed image source로 조립하고
  `type=27` 전체 예산과 `type=18` image 판별을 fail closed로 강제합니다. draw/edit와 profile
  media pipeline도 같은 capability source를 사용합니다.
- webhook admission·processing, LLM 생성과 Iris reply 전송을 privacy-safe OpenTelemetry span으로
  연결하고 trace context를 durable inbox에 보존합니다. 원문 request target, baggage와 사용자
  식별자는 span에 기록하지 않습니다.

### 변경

- 답변 전송의 `MarkdownReplier`를 필수 dependency로 고정하고 일반 text sender로의 암묵적
  fallback을 제거했습니다. observed image 저장도 `sources` 단일 schema와
  `bot:observed:image:v2:` keyspace만 사용하며, 기존 `imageUrl` keyspace는 읽지 않고 TTL로
  자연 만료됩니다.
- managed worker admission을 `TrySubmitResult`로 이관해 queue 거절 시 finalizer ownership을
  명시적으로 처리합니다.
- `IMAGE_QUOTA_FAIL_OPEN`과 quota backend 오류를 허가로 바꾸던 경로를 제거했습니다. quota가
  활성화된 상태에서 database가 없으면 시작이 실패하고, reserve 오류는 명시적 unavailable
  오류로 반환됩니다. retired env key가 남아 있으면 silent ignore하지 않고 시작 시 거절합니다.
- 두 번째 채팅 모델, 한강 대체 API와 unknown-model의 숨은 context-window 기본값을 제거했습니다.
  관련 legacy env가 설정되면 기동 시 거절하며, 일반챗 평문 렌더링과 open-chat 판별은
  `shared-go/kakaoformat` 정본을 사용합니다.
- DB runtime을 pgx/pgxpool 단일 계열과 PostgreSQL 18 계약으로 수렴하고 정적 secret/TLS source를
  `/etc/stack-secrets/chatbotgo` 기준으로 전환했습니다. Go 기준은 `1.26.6`, `shared-go`는
  `v1.52.0`, `iris-client-go/v2`는 `v2.1.0`입니다.
- **`LOG_FORMAT=text`를 시작 검증에서 거부합니다.** shared-go 로깅이 text 인코더를
  제거하고 JSON 단일 계약으로 바뀌면서 허용 값은 `json`(기본)뿐입니다. v0.2.0
  릴리즈 노트가 안내한 "이전 동작을 유지하려면 `LOG_FORMAT=text`" 원복 경로는 더
  이상 유효하지 않으며, text를 명시한 환경은 배포 시 시작 단계에서 명확한 오류로
  실패합니다.

### 수정

- observer 이미지 thread 저장과 오픈채팅 원본 이미지 질문 grounding을 복구하고, image edit에서
  지원되지 않는 `response_format`을 제거했습니다. session memory ownership/TTL과 compaction
  context-window 경계도 명시적으로 보존합니다.
- Iris가 `409` + `CLIENT_REQUEST_ID_FAILED`로 답한 reply를 더 이상 terminal
  `DeliveryConflict`로 종결하지 않고, generation suffix(`:r1`, `:r2`)를 붙인 새
  `clientRequestId`로 **같은 staged payload를 최대 2세대까지 재전송**합니다. 이 code는
  durable queue handoff 이전 실패, 즉 KakaoTalk 부수효과가 없다는 Iris 계약이므로
  재전송이 안전하고, crash 이후 inbox replay가 결정적 base id로 재전송했을 때 사용자
  응답이 유실되던 경로가 닫힙니다. 재발급 사다리를 모두 소진하면 confirmed
  text·markdown·file 경로는 기존 terminal 경로(`BlockReply` +
  `question_reply_delivery_conflict` 로그)로 종결하고, `SendFilePathReply`·이미지
  reply는 error 전파로 기존 retry/종결 경로를 따릅니다.
  `CLIENT_REQUEST_ID_PAYLOAD_MISMATCH`/`OUTCOME_UNKNOWN`/`ALREADY_EXISTS`와 code 없는
  `409`의 동작은 그대로입니다. 적용 범위는 `/reply` admission을 거치는 모든 reply
  전송입니다 — text·markdown reply, `FileReplyCommand` 경로의 file reply,
  `SendFilePathReply`, 그리고 단일·복수 이미지 reply. twentyq-bot의 bounded reissue와
  같은 정책입니다.
- 이미지 reply가 `409` + `CLIENT_REQUEST_ID_FAILED`를 받으면 같은 `clientRequestId`로
  transient retry만 반복해 항상 같은 응답을 되받고 이미지를 유실하던 경로를 닫았습니다.
  Iris에서 `failed`는 terminal이라 동일 id 재전송은 성공할 수 없으므로, 이제 재발급
  사다리를 거친 뒤에만 기존 retry/종결 경로로 넘어갑니다. 복수 이미지 reply는
  `BatchClientRequestID`를 base로 같은 사다리를 씁니다.

## v0.2.0 - 2026-08-01

### 추가

- `iris-client-go v1.1.0`의 generic file reply를 `bot.Service`의 선택적 capability로
  연결했습니다. caller-owned `ReaderAt`과 SDK-owned path descriptor 수명, 필수
  `clientRequestId`, thread 및 reply-status 계약을 보존하며 downstream 중복 retry를
  추가하지 않습니다.
- 새 이미지 생성 전에 OpenAI Responses의 완료된 `web_search` 결과가 반드시 존재하도록
  `IMAGE_GENERATION_GROUNDING=force` 계약을 추가했습니다. 한 Responses 실행 안의 복수 검색을
  허용하되 검색이 실행되지 않았거나 실패한 검색만 존재하면 fail closed 처리합니다.

### 변경

- **로그 인코딩이 text에서 JSON으로 바뀝니다.** `LOG_FORMAT` 인자가 그동안 `NewLogger`에서
  버려져 실제 포맷이 항상 text였고, 이 버전에서 인자가 logger 생성까지 배선되면서 기본값
  `LOG_FORMAT=json`이 처음으로 적용됩니다. 설정을 바꾸지 않아도 배포 시 stdout과 파일 로그가
  동시에 JSON으로 전환되므로, 기존 text 출력을 전제한 로그 수집·grep·알림 규칙은 배포 전에
  점검해야 합니다. 이전 동작을 유지하려면 `LOG_FORMAT=text`를 명시적으로 설정하십시오.
- 이미지 생성과 편집을 ChatBotGo 프로세스 내부의 Responses `image_generation` 경로로
  통합하고 legacy IMA2 HTTP/CLI backend와 선택 분기를 제거했습니다. 은퇴한
  `IMAGE_GENERATION_BACKEND`·`IMA2_*` 설정은 시작 검증에서 명시적으로 거부합니다.
- 이미지 모델·편집 모델·크기·품질·moderation 설정을 OpenBao 환경에서 provider payload까지
  전달하고, grounding 전용 request/header timeout을 일반 채팅 client와 분리했습니다.
- webhook 처리와 paid work limiter가 같은 execution partition을 사용하도록 수렴하여
  room/thread ordering과 동시 작업 상한의 소유자를 단일화했습니다.

### 수정

- confirmed reply의 `DeliveryConflict` 판정을 HTTP `409` 상태만으로 승격하지 않고,
  `iris.HTTPErrorCode(err)`가 반환한 네 `CLIENT_REQUEST_ID_*` terminal code로 제한했습니다.
  `*iris.HTTPError`의 status가 실제 `409`인 경우에만 code를 적용하므로 같은 code를 담은 `503`과
  code가 없거나 알 수 없는 `409`는 기존 error/retry 경로에 남습니다. 상위 durable outbox가 이를
  성공으로 오인하지 않으며 legacy reply API의 retry 동작도 유지합니다.
- transient grounding 오류는 제한된 재시도 예산 안에서만 재시도하고, 영구 오류·malformed
  결과·검색 미실행은 즉시 거부하도록 했습니다.
- grounding provider 오류는 HTTP status 분류만 운영 진단에 남기고 응답 본문은 로그와 사용자
  오류에서 제거했습니다. 4xx와 5xx는 content-free 상태로 구분해 관측할 수 있습니다.
- failed `web_search_call`만 있는 응답을 성공 grounding으로 오인하던 direct/streaming 경로를
  같은 완료 검색 집계로 고쳤습니다.

### 성능

- Iris webhook 변환에서 불필요한 전체 Unicode trim scan을 줄이고 thread 정규화 책임을
  canonical resolver로 모았습니다.
- 느낌표가 없는 일반 채팅은 command 후보 탐색을 즉시 건너뛰어 기존 command 동작과
  zero-allocation 계약을 유지했습니다.

## v0.1.0 - 2026-07-15

### 수정

- CLIProxy stream이 success terminal event 없이 끝나거나 error terminal event 뒤 payload를
  보내는 경우 fail-closed 처리합니다. provider status와 image text는 bounded·content-free
  error로 바꿔 외부 응답 본문이 log나 사용자 답변에 노출되지 않습니다.
- 비활성 `websearch.Pipeline`의 typed nil이 interface에 주입되어 `!질문` 처리 중 panic을
  일으키던 문제를 수정했습니다. 활성·비활성 주입 경로를 모두 회귀 test로 고정했습니다.
- managed finalizer ownership을 command, draw, chatstats, webhook inbox에 연결했습니다. pool이
  finalizer를 claim한 경우 caller가 중복 finalize하지 않고, claim하지 않은 rejection만 durable
  inbox가 직접 복구합니다.

### 관측성

- worker diagnostics와 metric에 finalizer queue, running, delayed, timeout, panic, quiescence
  상태를 추가하고 close drain deadline test를 보강했습니다.

### 릴리즈

- 루트 `VERSION`을 build metadata와 연결하고 SemVer 릴리즈 검증 절차를 도입했습니다.

## [2026-07-14-f69cfe2bb]

### 수정

- standalone output guard의 encoded·segmented 우회와 bounded decode 경계를 강화했습니다.
- draw state의 Valkey alias migration을 원자화하여 부분 이전과 상태 유실을 막았습니다.

## [2026-07-12-75427d143]

### 추가

- managed worker runtime과 PostgreSQL durable webhook inbox를 통합했습니다.
- admission, retry, dead-letter, processing lock, bounded shutdown을 durable state machine으로
  묶어 process panic이나 restart 뒤에도 승인된 webhook을 복구합니다.

## [2026-07-11-fe38a2dc8]

### 수정

- H3 server shutdown과 deployment provenance를 강화하고 PostgreSQL 18 volume·ephemeral test
  database ownership 경계를 맞췄습니다.
- SQL validation의 fail-open 경로, quota 보상, projection 정합 문제를 수정했습니다.

## [2026-07-07-6b9b96bc3]

### 변경 (호환성 변경)

- Iris inbound webhook에 HMAC을 필수화했습니다. legacy token fallback과 runtime schema
  bootstrap을 제거하고 migration-owned schema만 허용합니다.

## [2026-07-04-46545b4f6]

### 추가

- `iris-client-go v0.28.0`을 채택하고 webhook HMAC verify-when-present rollout을
  배선했습니다. 이 기준점의 `IRIS_WEBHOOK_REQUIRE_HMAC` 기본값은 `false`였습니다.
- shared `dbmigrate`, JSON request decoder, OpenAI Responses completion core를 채택했습니다.

## [2026-06-22-e98a472e0]

### 보안

- pprof와 runtime readiness 인증, H3 certificate reload, mTLS, systemd·container non-root,
  Valkey publish, image quota·vision gate·draw state 상한을 강화했습니다.
- CLIProxy circuit breaker의 half-open 영구 단락과 profile CDN 원본 노출을 수정했습니다.

## [2026-06-10-6cd52531e]

### 보안

- prompt injection guard가 encoded·segmented 우회를 차단하고 block 관측과 자동 mute를
  지원하도록 강화했습니다.

## [2026-06-06-3806c600f]

### 변경 (호환성 변경)

- production inbound h2c 경로를 제거하고 HTTP/3 단일 transport로 전환했습니다.
- healthcheck와 H3 server를 `shared-go`의 `healthprobe`, `h3` package에 위임하고 readiness가
  H3 probe와 rendered OpenBao env를 fail-closed 검증하도록 했습니다.

## [2026-06-04-7df694958]

### 변경 (호환성 변경)

- 별도 pgvector memory service를 퇴역시키고 in-process PostgreSQL agent-memory pipeline으로
  전환했습니다.
- PostgreSQL 18 runtime, 명시적 SQL migration, nickname-history SSOT reconciler와 memory
  recall query를 정비했습니다.

## [2026-05-25-255afe723]

### 변경

- vendored utility를 독립 `shared-go` module로 전환하고 dependency를 갱신했습니다.
- Iris worker profile fetch와 bot pool wiring을 도입하고 LLM prompt-injection 방어를
  추가했습니다.

## [2026-05-10-d52632070]

### 변경

- ChatBotGo의 Iris client와 webhook transport 기본값을 HTTP/3로 전환했습니다.

## [2026-03-30-da86b91e5]

### 변경

- Iris 연동을 `iris-client-go v0.9.0` SDK로 이전하고 image upload를 Gemini Files API에
  맞췄습니다.

## [2026-03-13-18c7aee8]

### 추가

- ChatBotGo standalone repository를 초기화했습니다.
- webhook answer pipeline, Valkey session memory, memory service, admin API와 배포 script의
  초기 구조를 추가했습니다.
