# 변경 이력

현재 릴리즈 버전은 루트 `VERSION`에서 관리하고 Git tag는 `r<version>` 형식을 사용합니다. 번호는 r1.0.0부터 다시 시작했으며, `v<version>` tag와 절은 이전 번호 체계의 기록입니다.
버전은 배포하거나 게시할 때만 올리며, 절차는 [릴리즈 버전 관리](docs/RELEASE_VERSIONING.md)를 따릅니다.
이 문서는 `미출시`와 최근 세 버전 구간(그 사이의 tag 없는 준비 구간은 세지 않음)만 유지하며, 이전 기록은 이 파일의 Git 이력과 tag에서 확인합니다.

## 미출시

- **Go 소스 제거:** `cmd/`, `internal/`, `go.mod`, `go.sum`, `scripts/*.go`, `scripts/verify/wire/*.go`를 지웠습니다. Rust가 읽는 SQL·마이그레이션·자산·시험 자료 186개는 내용을 바꾸지 않고 각 Rust 모듈 옆(`chatbot/src/**/queries/`, `chatbot/src/storage/statedb/migrations/` 등)으로 옮겼습니다. 저장 DB 스키마와 SQL 바이트는 같습니다. Iris 부하 측정과 프로필 이미지 점검은 `chatbot-tools http3-loadtest`·`iris-profile-media-smoke`가 맡습니다. TLA+ 모델의 COVERAGE 대응표는 Rust 함수와 경로로 다시 썼습니다.
- **빌드·배포·검사 경로의 Rust 전환:** 운영 이미지는 `deploy/docker/Dockerfile`이 Rust workspace를 `cargo auditable build --locked --release`로 `$BUILDPLATFORM`에서 `linux/arm64`·`linux/amd64`로 교차 컴파일해 만들고, 실행 image는 digest로 고정한 `gcr.io/distroless/cc-debian13`입니다. 각 바이너리는 의존성 목록과 빌드에 쓴 `Cargo.lock`의 SHA-256을 담으며, `scripts/chatbotgo-redeploy.sh`는 후보 이미지를 바인딩한 직후 호스트를 바꾸기 전에 `chat-bot`·`healthcheck`를 `scripts/lib/chatbotgo-binary-provenance.py`로 checkout의 `Cargo.lock`과 대조합니다. 일치하지 않으면 writer를 멈추기 전에 거절합니다. 호스트 Go 빌드와 `go version -m` 검사, 개발용 `bot-workspace` target, `/app/build-modules.txt`는 없앴고 호스트 요구 도구는 `go` 대신 `python3`입니다. pre-push는 scan·formal·`chatbot-tools check-sql`·Rust 게이트·`cargo audit`·`cargo deny`를 실행하고, `ci`·`security` workflow도 Rust 검사로 바꿨습니다. 런타임 검증 스크립트는 고정한 Rust Alpine image에서 정적 musl `chat-bot`·`chatbot-tools`를 빌드해 씁니다. 수동 스모크 runner는 Rust 대응 테스트가 있는 `claude-live`·`openai-live`·`vertex-live`·`gemini-live`만 남겼습니다. Quadlet runtime 설정에서 Rust 봇이 읽지 않는 `GOMEMLIMIT`·`GOMAXPROCS`를 뺐습니다. Fallback delta: none.
- **주석 금지 검사와 formal 게이트 정본 동기화:** ast-grep에 `no-hidden-comments-kotlin` 규칙을 더했습니다. Kotlin 파서가 구문 노드로 만들지 않는 블록 주석과 KDoc(앞에 다른 코드가 있을 때 `enum`·`annotation`·`expect`·`actual`·`external`·`abstract`로 시작하는 선언 바로 앞)도 이제 검사에 걸리며, 여러 줄 문자열 안의 `/*`는 걸리지 않습니다. `scripts/ci/verify-tools.sh formal`은 `verification/tla/<Model>/`의 `<Model>.cfg`만이 아니라 그 폴더의 모든 `.cfg`로 TLC를 실행합니다. `AGENTS.md`와 `README.md`에 `fast-gate`가 PR이 아니라 수동 실행으로 돈다는 점을 반영하고, 추적하지 않는 `CLAUDE.md`가 `@AGENTS.md`를 import해야 하는 이유를 적었습니다.
- **형식 검증:** 이미지 생성 할당량과 공급자 호출 1회를 검사하는 TLA+ 모델 `DrawQuota`, 그리고 웹훅 inbox의 lease 회수·재시도·수동 검토 정산이 이전 실행의 늦은 결과에 덮이지 않는지 검사하는 `WebhookInboxRecovery`를 더했습니다. `WebhookInbox`의 범위 밖 설명은 새 모델을 가리킵니다.

## r1.0.21 - 2026-12-01

- **`/ready/runtime` 확인 명령:** 운영 호스트의 curl은 HTTP/3를 지원하지 않고 컨테이너의 healthcheck는 관리자 header를 보낼 수 없어, 런북의 인증된 `/ready/runtime` 확인을 실행할 수 없었습니다. `chat-bot probe-ready-runtime`이 컨테이너 안에서 봇 설정으로 이 요청을 보내고 HTTP 상태·의존성·worker profile만 출력합니다. 관리자 ID와 토큰은 출력하지 않습니다. 시험용 localhost 인증서 helper는 `internal/testsupport/testutil`로 옮겨 `internal/app` 시험과 함께 씁니다. Fallback delta: none.

## r1.0.20 - 2026-12-01

- **관찰 이미지 저장의 writer 점유:** 관찰 이미지를 저장할 때마다 같은 쓰기 transaction에서 `trim_observed_sources.sql`이 살아 있는 행을 모두 훑어 상한(10,000개)을 넘은 행을 찾았습니다. 살아 있는 행이 상한에 이르면 저장 1건마다 이 정리가 writer를 약 7.3ms 점유했습니다. 이제 만료 index로 살아 있는 행을 센 뒤 넘친 개수만큼만 `observed_image_context_age`를 오래된 순으로 읽어 지우므로, 같은 조건에서 약 0.66ms입니다. 운영(2026-12-01) 규모인 살아 있는 행 297개에서는 약 0.28ms에서 0.10ms로 줄었습니다. 같은 시각에 저장된 행은 이전처럼 key가 작은 행부터 지우고, 만료된 행은 상한 계산에 넣지 않습니다. 두 동작을 확인하는 시험을 더했습니다. Fallback delta: none.
- **세션 문맥의 ordinal 조회:** `read_append_window.sql`·`trim_segments.sql`·`verify_compaction_prefix.sql`은 `recent`·`segments` 항목의 처음과 끝 `ordinal`을 찾을 때 `ordinal IS NOT NULL` 조건이 없어 부분 index `session_context_item_order`를 쓰지 못하고 세션의 항목을 모두 읽어 정렬했습니다. 두 part의 `ordinal`은 CHECK 제약으로 항상 값이 있으므로 조건을 더해도 결과는 같고, 이제 index에서 바로 찾습니다. 세션당 항목이 300개(`recent` 비상 상한 400)일 때 대화 반영 창 조회는 1회 약 320µs에서 167µs로, 압축 확인 조회는 약 281µs에서 108µs로, segment 자르기는 약 475µs에서 318µs로 줄었습니다. 운영(2026-12-01) 세션은 `recent` 항목이 최대 6개인데, 이 규모에서는 대화 반영 창 조회가 약 143µs에서 154µs로 오히려 11µs가량 느려지고 나머지 두 쿼리는 측정 오차 안입니다. 세션이 길어질 때 세션 항목 전체를 정렬하던 비용을 없애기 위한 변경입니다. 세 쿼리가 이 index를 쓰는지 확인하는 계획 시험을 더했습니다. Fallback delta: none.
- **PGO 끄기:** `bot` 운영 build가 `cmd/bot/default.pgo`를 요구하던 것을 없애고, hololive 운영 build와 같이 `-pgo=off`로 빌드합니다. 그 profile은 2026-06-12에 `parse.test` 벤치마크를 2.5초 돌려 만든 것이라 운영 workload를 대표하지 않았습니다. 운영 r1.0.19에서 600초 동안 받은 CPU profile은 webhook 10건만 처리한 거의 유휴 구간이었고(CPU 0.077%, LLM 요청 0건) PGO의 성능 이득이 측정되지 않았습니다. `default.pgo`와 metadata, `scripts/build-go-binaries.sh`의 `GO_PGO_FILE`·PGO 필수 검사, Dockerfile의 `-pgo=` 검사를 지웠습니다. arm64 `bot` binary는 이전 profile로 빌드할 때보다 65,246 bytes 작아집니다. 다음 release build부터 적용됩니다. Fallback delta: none.

## r1.0.19 - 2026-11-30

- **CI 수동 실행 전용:** `ci`의 `fast-gate`를 `main` 대상 PR에서 실행하지 않고 `workflow_dispatch`에서만 실행합니다. `main` ruleset의 required check도 없앴습니다. 병합 전 검증은 로컬 pre-push가 맡습니다.

- **의존성 갱신:** 간접 의존성 `gorilla/websocket`을 v1.5.3의 GO-2026-6278(WebSocket mask key를 약한 난수로 만듦)이 고쳐진 커밋 `v1.5.4-0.20240701034025-d67f41855da4`로 고정했습니다. 정식 수정 tag는 아직 없고, `google.golang.org/genai`를 거쳐 들어오며 코드가 취약 함수를 호출하지는 않습니다. Fallback delta: none.
