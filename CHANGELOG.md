# 변경 이력

현재 릴리즈 버전은 루트 `VERSION`에서 관리하고 Git tag는 `r<version>` 형식을 사용합니다. 번호는 r1.0.0부터 다시 시작했으며, `v<version>` tag와 절은 이전 번호 체계의 기록입니다.
버전은 배포하거나 게시할 때만 올리며, 절차는 [릴리즈 버전 관리](docs/RELEASE_VERSIONING.md)를 따릅니다.
이 문서는 `미출시`와 최근 세 버전 구간(그 사이의 tag 없는 준비 구간은 세지 않음)만 유지하며, 이전 기록은 이 파일의 Git 이력과 tag에서 확인합니다.

## 미출시

- **상태 DB 통계 갱신:** `shared-go/sqlite`를 v1.0.2(`36a1225`)로 올렸습니다. 상태 DB를 열 때, 마이그레이션 뒤, 그리고 한 시간마다 `PRAGMA optimize`가 통계를 만들고 갱신하므로 planner가 실제 행 수와 분포를 보고 계획을 고릅니다. 대표 행을 넣은 시험 DB에서 `classify_inbox.sql`은 inbox 전체를 훑던 계획에서 id별 rowid 검색으로 바뀌었습니다. 통계가 없는 운영 파일을 처음 열 때는 인덱스 크기에 비례하는 분석 시간이 한 번 듭니다. Fallback delta: none.
- **상태 DB 쿼리 최신 문법:** 쿼리 10개의 검색형 `CASE WHEN`을 SQLite 3.49의 N-인자 `iif`로 바꾸고, `count_pending.sql`의 `LIMIT 10000`을 3.46 자릿수 구분자로 `10_000`이라고 적었습니다. 고정 엔진 3.54.1에서 9개 파일은 `EXPLAIN` 바이트코드가 같습니다. 바인딩 값만 쓰는 식인 `refresh_pinned_context_expiry.sql`과 `transition_draw.sql`의 `terminal_at`은 계산이 문장당 한 번 실행되는 `Once` 블록으로 옮겨진 점만 다릅니다. 결과와 저장 데이터는 같습니다. 단순형 `CASE ?3 WHEN`과 적용된 마이그레이션은 바꾸지 않았습니다.
- **inbox 점검 CLI 조건:** webhook inbox runbook의 `sudo sqlite3 -readonly` 안내에 버전 조건을 붙였습니다. WAL-reset 수정이 든 CLI(3.51.3 이상, 또는 3.50.7·3.44.6 백포트)만 쓰고, 그보다 오래된 CLI로는 운영 파일을 열지 않습니다.
- **의존성 최신화:** `anthropic-sdk-go/v2` v2.15.0, `openai-go/v3` v3.108.0, `quic-go` v0.66.0, `miniredis/v2` v2.41.0, `cloud.google.com/go/auth` v0.24.5, `google.golang.org/api` v0.317.0과 간접 의존성을 올렸습니다. Dockerfile의 `golang:1.27.4-trixie`와 `distroless/static-debian13` digest는 같은 태그의 현재 index로 바꿨습니다.

## r1.0.15 - 2026-11-28

- **PostgreSQL 퇴역:** `import-postgres` 하위 명령, `cmd/db-migrate`, PostgreSQL migration·init·HBA 자산, `chatbotgo-postgres`·`chatbotgo-pgdata19`·migration Quadlet unit과 `chatbotgo-migrator.conf`, pgx·`shared-go/postgres` 의존성을 지웠습니다. `chatbotgo-redeploy.sh`의 `--import-postgres`·`--app-only`·`--installed-app-only`·`--infra-only`·`--resume-activation`과 그 전용 lib, `chatbotgo-lineage.sh`·`chatbotgo-installed-writer.sh`도 지웠습니다. 일반 재배포는 상태 DB 파일을 요구하고, `--fresh-install`은 상태 DB가 이미 있으면 writer를 멈추기 전에 거절합니다. `DATABASE_URL` 등 퇴역 env 키는 읽지 않고 필수 키에서도 뺐습니다. Quadlet 설치는 퇴역 unit을 설치 목록에서 빼지만 실행 중인 `chatbotgo-postgres.service`와 볼륨은 건드리지 않습니다. pre-push·CI는 PostgreSQL을 띄우지 않으며, verify 드라이버는 PostgreSQL 컨테이너 대신 Valkey 이미지 sandbox를 네트워크 네임스페이스로 씁니다. PostgreSQL 볼륨을 지운 뒤에는 r1.0.14 이하로 되돌릴 수 없습니다.
- **정산 쓰기 우선순위 복원:** `shared-go/sqlite`를 v1.0.1(`78b8d8a`)로 올리고, PostgreSQL 시절 우선 획득을 쓰던 정산 쓰기 9곳(웹훅 inbox 정산, 멘션 claim 완료·전송 실패·실패 확정, 질문 답장 전달·해제·차단, 그림 정산, 답변 세션 metadata 갱신)에 `sqlitedb.WithWritePriority`를 적용했습니다. 이 쓰기는 대기 중인 일반 쓰기보다 먼저 커밋합니다.
- **작업자 지표 label:** 웹훅 inbox의 `queue_backend` label이 `postgres`에서 `sqlite`로 바뀝니다.

## r1.0.14 - 2026-11-28

- **상태 저장소 PostgreSQL → SQLite 전환:** bot의 영속 상태 전체(웹훅 inbox·nonce, 세션·thread binding, 답변 outbox·사용량 원장, 이미지 quota·draw 원장, 멘션 inbox, 감사·제재, 분석, 사용자 설정)를 `STATE_DB_PATH`의 SQLite 파일 하나(운영 `/var/lib/chat-bot-go-kakao/state/chatbotgo-state.db`)로 옮겼습니다. 상태 파일의 flock이 PostgreSQL writer lease를 대신하고, bot runtime은 PostgreSQL에 연결하지 않습니다. 기동하려면 SQLite `chatbot_state_origin` 영수증이 필요합니다. 첫 전환은 `chatbotgo-redeploy.sh --import-postgres`(`chat-bot import-postgres -target-id`), 새 호스트는 `--fresh-install`입니다. `import-postgres -rehearse`는 bot을 멈추지 않고 임시 SQLite에서 같은 이관을 실행한 뒤 롤백합니다. 이관은 PostgreSQL `chatbot_writer_lease`를 `sqlite-handoff`로 영구 점유해 구 image writer를 막고, 시각은 µs에서 ms로 절단합니다. 복사하는 동안에는 SQLite 트리거를 내렸다가 같은 transaction에서 원문 그대로 다시 만들어, 트리거가 생기기 전에 쌓인 행(같은 thread를 가리키는 2026-07 이전 세션 등)도 그대로 옮깁니다. runtime `DATABASE_*` 풀 설정과 배포 풀 예산 검사, `chat_bot_db_pool_*` 지표, `resolve-webhook-inbox-dead.sql`을 제거했고 dead 해소는 `chat-bot resolve-webhook-inbox-dead`가 맡습니다. readiness 의존성 필드는 `valkey`·`stateDB`·`iris`입니다. 전환 뒤 구 image로 되돌리면 이관 이후 SQLite 쓰기를 잃습니다.

## r1.0.13 - 2026-11-27

- **XML 지시 계층·한국어 4축 역역할 프롬프팅·비공개 `active_stance` 이중 처리 도입:** `configs/prompts.ko.yml`과 `Composer` 지침을 `<security_boundary>`, `<response_envelope>`, `<output_contract>`, `<grounding_and_search>`, `<output_hygiene>` XML 블록으로 구조화하고, `configs/personas.yml`의 3개 페르소나(`default`·`sosuke`·`miku`)를 한국어 네이티브 6슬롯(`<identity>`, `<relational_stance>`, `<anti_assistant_boundary>`, `<voice_style>`, `<reality_boundary>`, `<dialog_examples>`)으로 재편해 성향 수준 역역할 프롬프팅(RRP)과 `outputguard` 중첩 임계값 미만의 단문 소수샷 예시로 RLHF 기본 어시스턴트 온기 회귀와 보호 문구 오탐을 함께 차단했습니다. `configs/schemas/bot.json`에 `answer_body`보다 먼저 생성되는 비공개 `active_stance` 필드를 추가해 캐릭터 내면 태도와 단일 종결 어미를 선행 고정하고, `response.Parse` 및 `correctPromiseOnly` 검증 경계에서 이를 제외해 사용자 답장·세션 기록 유출과 비공개 필드 오탐을 막았습니다. Fallback delta: none.
- **기본 프롬프트와 페르소나 완전 분리 및 일상 대화 응대 고도화:** `configs/prompts.ko.yml`에서 카푸봇 정체성·문체·대화 습관과 `[[developer_shared]]` 경계를 제거해 보안·스키마·근거·검색·언어·원문 보존 등 페르소나 중립 계약만 남기고, `configs/personas.yml`에 기본 카푸봇(`persona.default.anchor`)을 포함한 3개 페르소나(`default`·`sosuke`·`miku`)를 동일 4섹션 구조로 일원화했습니다. `persona.Registry`·`Composer`·`service_persona`가 공유 prefix 캐시 경계를 유지한 채 활성 페르소나 앵커만 identity 슬롯에 주입하며, `sosuke`의 일상 잡담 퉁명 명령 차단·온화한 여유 응대와 `miku`·`default`의 일상 호응·해요체 일관성을 보강했습니다. Fallback delta: none.
- **`--installed-app-only` 기동 시각 파싱 수정:** `scripts/lib/chatbotgo-installed-app.sh`가 `podman inspect`의 `State.StartedAt`을 Go 기본 `String()` 형식 대신 UTC RFC3339Nano(`2006-01-02T15:04:05.000000000Z`)로 조회·검증하도록 고쳐 GNU `find -newerct`의 `+0000 UTC` 파싱 실패와 zero 시각 수용을 막았습니다. 가짜 `podman` 테스트도 실제 Go `text/template`과 `time.Time` 렌더링으로 검증합니다. Fallback delta: none.
