# 변경 이력

현재 릴리즈 버전은 루트 `VERSION`에서 관리하고 Git tag는 `r<version>` 형식을 사용합니다. 번호는 r1.0.0부터 다시 시작했으며, `v<version>` tag와 절은 이전 번호 체계의 기록입니다.
버전은 배포하거나 게시할 때만 올리며, 절차는 [릴리즈 버전 관리](docs/RELEASE_VERSIONING.md)를 따릅니다.
이 문서는 `미출시`와 최근 세 버전 구간(그 사이의 tag 없는 준비 구간은 세지 않음)만 유지하며, 이전 기록은 이 파일의 Git 이력과 tag에서 확인합니다.

## 미출시

- **PostgreSQL 퇴역:** `import-postgres` 하위 명령, `cmd/db-migrate`, PostgreSQL migration·init·HBA 자산, `chatbotgo-postgres`·`chatbotgo-pgdata19`·migration Quadlet unit과 `chatbotgo-migrator.conf`, pgx·`shared-go/postgres` 의존성을 지웠습니다. `chatbotgo-redeploy.sh`의 `--import-postgres`·`--app-only`·`--installed-app-only`·`--infra-only`·`--resume-activation`과 그 전용 lib, `chatbotgo-lineage.sh`·`chatbotgo-installed-writer.sh`도 지웠습니다. 일반 재배포는 상태 DB 파일을 요구하고, `--fresh-install`은 상태 DB가 이미 있으면 writer를 멈추기 전에 거절합니다. `DATABASE_URL` 등 퇴역 env 키는 읽지 않고 필수 키에서도 뺐습니다. Quadlet 설치는 퇴역 unit을 설치 목록에서 빼지만 실행 중인 `chatbotgo-postgres.service`와 볼륨은 건드리지 않습니다. pre-push·CI는 PostgreSQL을 띄우지 않으며, verify 드라이버는 PostgreSQL 컨테이너 대신 Valkey 이미지 sandbox를 네트워크 네임스페이스로 씁니다. PostgreSQL 볼륨을 지운 뒤에는 r1.0.14 이하로 되돌릴 수 없습니다.
- **정산 쓰기 우선순위 복원:** `shared-go/sqlite`를 v1.0.1(`78b8d8a`)로 올리고, PostgreSQL 시절 우선 획득을 쓰던 정산 쓰기 9곳(웹훅 inbox 정산, 멘션 claim 완료·전송 실패·실패 확정, 질문 답장 전달·해제·차단, 그림 정산, 답변 세션 metadata 갱신)에 `sqlitedb.WithWritePriority`를 적용했습니다. 이 쓰기는 대기 중인 일반 쓰기보다 먼저 커밋합니다.
- **작업자 지표 label:** 웹훅 inbox의 `queue_backend` label이 `postgres`에서 `sqlite`로 바뀝니다.

## r1.0.14 - 2026-11-28

- **상태 저장소 PostgreSQL → SQLite 전환:** bot의 영속 상태 전체(웹훅 inbox·nonce, 세션·thread binding, 답변 outbox·사용량 원장, 이미지 quota·draw 원장, 멘션 inbox, 감사·제재, 분석, 사용자 설정)를 `STATE_DB_PATH`의 SQLite 파일 하나(운영 `/var/lib/chat-bot-go-kakao/state/chatbotgo-state.db`)로 옮겼습니다. 상태 파일의 flock이 PostgreSQL writer lease를 대신하고, bot runtime은 PostgreSQL에 연결하지 않습니다. 기동하려면 SQLite `chatbot_state_origin` 영수증이 필요합니다. 첫 전환은 `chatbotgo-redeploy.sh --import-postgres`(`chat-bot import-postgres -target-id`), 새 호스트는 `--fresh-install`입니다. `import-postgres -rehearse`는 bot을 멈추지 않고 임시 SQLite에서 같은 이관을 실행한 뒤 롤백합니다. 이관은 PostgreSQL `chatbot_writer_lease`를 `sqlite-handoff`로 영구 점유해 구 image writer를 막고, 시각은 µs에서 ms로 절단합니다. 복사하는 동안에는 SQLite 트리거를 내렸다가 같은 transaction에서 원문 그대로 다시 만들어, 트리거가 생기기 전에 쌓인 행(같은 thread를 가리키는 2026-07 이전 세션 등)도 그대로 옮깁니다. runtime `DATABASE_*` 풀 설정과 배포 풀 예산 검사, `chat_bot_db_pool_*` 지표, `resolve-webhook-inbox-dead.sql`을 제거했고 dead 해소는 `chat-bot resolve-webhook-inbox-dead`가 맡습니다. readiness 의존성 필드는 `valkey`·`stateDB`·`iris`입니다. 전환 뒤 구 image로 되돌리면 이관 이후 SQLite 쓰기를 잃습니다.

## r1.0.13 - 2026-11-27

- **XML 지시 계층·한국어 4축 역역할 프롬프팅·비공개 `active_stance` 이중 처리 도입:** `configs/prompts.ko.yml`과 `Composer` 지침을 `<security_boundary>`, `<response_envelope>`, `<output_contract>`, `<grounding_and_search>`, `<output_hygiene>` XML 블록으로 구조화하고, `configs/personas.yml`의 3개 페르소나(`default`·`sosuke`·`miku`)를 한국어 네이티브 6슬롯(`<identity>`, `<relational_stance>`, `<anti_assistant_boundary>`, `<voice_style>`, `<reality_boundary>`, `<dialog_examples>`)으로 재편해 성향 수준 역역할 프롬프팅(RRP)과 `outputguard` 중첩 임계값 미만의 단문 소수샷 예시로 RLHF 기본 어시스턴트 온기 회귀와 보호 문구 오탐을 함께 차단했습니다. `configs/schemas/bot.json`에 `answer_body`보다 먼저 생성되는 비공개 `active_stance` 필드를 추가해 캐릭터 내면 태도와 단일 종결 어미를 선행 고정하고, `response.Parse` 및 `correctPromiseOnly` 검증 경계에서 이를 제외해 사용자 답장·세션 기록 유출과 비공개 필드 오탐을 막았습니다. Fallback delta: none.
- **기본 프롬프트와 페르소나 완전 분리 및 일상 대화 응대 고도화:** `configs/prompts.ko.yml`에서 카푸봇 정체성·문체·대화 습관과 `[[developer_shared]]` 경계를 제거해 보안·스키마·근거·검색·언어·원문 보존 등 페르소나 중립 계약만 남기고, `configs/personas.yml`에 기본 카푸봇(`persona.default.anchor`)을 포함한 3개 페르소나(`default`·`sosuke`·`miku`)를 동일 4섹션 구조로 일원화했습니다. `persona.Registry`·`Composer`·`service_persona`가 공유 prefix 캐시 경계를 유지한 채 활성 페르소나 앵커만 identity 슬롯에 주입하며, `sosuke`의 일상 잡담 퉁명 명령 차단·온화한 여유 응대와 `miku`·`default`의 일상 호응·해요체 일관성을 보강했습니다. Fallback delta: none.
- **`--installed-app-only` 기동 시각 파싱 수정:** `scripts/lib/chatbotgo-installed-app.sh`가 `podman inspect`의 `State.StartedAt`을 Go 기본 `String()` 형식 대신 UTC RFC3339Nano(`2006-01-02T15:04:05.000000000Z`)로 조회·검증하도록 고쳐 GNU `find -newerct`의 `+0000 UTC` 파싱 실패와 zero 시각 수용을 막았습니다. 가짜 `podman` 테스트도 실제 Go `text/template`과 `time.Time` 렌더링으로 검증합니다. Fallback delta: none.

## r1.0.12 - 2026-11-27

- **lint 행렬 정본 동기화:** `integration` 태그 설정은 모듈 전체(1,321개 파일) 대신 `integration` 제약 파일이 있는 여섯 패키지(270개 파일)만 검사합니다. 기본 설정은 그대로 모듈 전체를 검사하고, 커버리지도 1,326/1,326으로 같습니다.
- **페르소나 문체 경계 분리 및 Gemini 프롬프트·스키마 고도화:** 기본 카푸봇의 정체성 고정·권한 경계와 전용 문체 규칙을 `bot.structured.developer`의 `[[developer_shared]]` 앞으로 옮기고, `bot.final_output_rules`는 페르소나 중립 공통 응답 규칙과 답변 내 종결 어미 일관성·후속 제안 금지로 정리했습니다. `configs/personas.yml`의 `sosuke`·`miku` 앵커를 동일한 4개 섹션 구조로 통일해 `miku`의 한국어 해요체 고정·어미 혼용과 설정어 반복 방지, `sosuke`의 인격 사칭 거절·기능 범위 제한·명령형 및 거절 상투어 억제 규칙을 명시했습니다. `configs/schemas/bot.json` 필드 `description`을 보완하고 `Schema rules:` 순서를 스키마 필드 순서에 맞췄으며, 웹 검색 원칙에 현재 KST 날짜·연도 기준 검색 구성과 `desired_output` 최종 검증 요약을 반영했습니다. Fallback delta: none.
- **구형 `SendMarkdown` 테스트 스텁 제거 및 SDK 갱신:** `iris-client-go`를 `v6.1.0`으로 올리고 퇴역한 `SendMarkdown` 테스트 스텁을 정리했습니다. 서식 응답은 기존과 같이 `SendRichText` 경로를 사용합니다. Fallback delta: none.
- **pre-push 순서 정리:** 린트와 바이너리 빌드가 끝난 뒤 PostgreSQL·Valkey를 기동하고 session 시험을 race 분할에서 한 번 실행합니다. `build-go-binaries.sh --build-only`를 추가했습니다. PR CI가 일회용 PostgreSQL에서 session race를 실행하고 skip을 실패로 봅니다. 선행 `go mod download`와 퇴역한 `pg18-observe-chatbotgo.sql`을 지웠습니다.
