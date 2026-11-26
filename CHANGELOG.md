# 변경 이력

현재 릴리즈 버전은 루트 `VERSION`에서 관리하고 Git tag는 `r<version>` 형식을 사용합니다. 번호는 r1.0.0부터 다시 시작했으며, `v<version>` tag와 절은 이전 번호 체계의 기록입니다.
버전은 배포하거나 게시할 때만 올리며, 절차는 [릴리즈 버전 관리](docs/RELEASE_VERSIONING.md)를 따릅니다.
이 문서는 `미출시`와 최근 세 버전 구간(그 사이의 tag 없는 준비 구간은 세지 않음)만 유지하며, 이전 기록은 이 파일의 Git 이력과 tag에서 확인합니다.

## 미출시

- **이미지 생성 거절 분류:** Responses 이미지 생성 스트림이 `response.failed`의 `response.error.code`로 `image_content_policy_violation`(또는 `moderation_blocked`)을 보내면 스트림 실패가 아니라 `ErrImageGenerationRefused`로 끝납니다. 사용자 입력 때문에 거절된 요청이 circuit breaker 실패로 세어지지 않고, 사용자에게는 거절 안내가 갑니다. 이미지 편집 스트림도 같은 두 code를 거절로 봅니다. 거절 code는 `image_generation_refused`·`image_edit_refused` 경고 로그에 남습니다(HTTP 400 거절의 `image_edit_moderation_blocked` 로그는 그대로이며 `code`가 더해집니다). 스트림 실패 설명에도 `response.error.code`가 들어갑니다. grounding 스트림의 텍스트 delta는 블록마다 `strings.Builder`로 모읍니다. Fallback delta: none.
- **첨부 파일 응답 실패 시 본문 전달:** 모델이 첨부 파일 응답을 고르면 파일을 먼저 보내고 본문은 파일 전송이 확인된 뒤에만 보냈습니다. 그래서 KakaoTalk이 파일 전송을 실패로 끝내면(2026-11-26 `ChatSendingLogRequest file send failed terminal=exception`) 사용자는 멘션만 받고 답을 받지 못했습니다. 이제 파일 전송이 실패해도 본문을 `artifact-summary` 요청 ID로 보냅니다. 응답 결과는 그대로 파일의 실패이므로 inbox 재시도와 dead 처리, 경고는 바뀌지 않습니다. 재시도에서 본문은 같은 요청 ID라 Iris가 중복으로 처리해 다시 나가지 않습니다. Fallback delta: none.
- **pre-push 셸 구문 검사 중복 제거:** 스택 pre-push hook은 저장소 gate를 부르기 전에 모든 `*.sh`에 ShellCheck를 돌리고, ShellCheck는 구문 오류를 error로 막습니다. 그래서 hook으로 push할 때 같은 파일을 다시 읽던 `bash -n` 순회를 gate에서 지웠습니다. hook 없이 gate를 직접 실행하면 셸 구문 검사는 돌지 않습니다. ShellCheck가 없는 GitHub CI의 `bash -n` 단계는 그대로 둡니다.
- **LLM 호출 SSE 통일:** 남아 있던 비스트리밍 생성 호출 두 곳을 SSE로 바꿨습니다. `/v1/images/edits`는 `stream=true`로 호출하고 `image_edit.completed` 이벤트의 이미지와 사용량을 씁니다. 완료 이벤트 없이 끝나면 `ErrIncompleteImageStream`, `error` 이벤트면 `ErrStreamFailed`입니다. 스트림 안의 `moderation_blocked` 오류는 HTTP 400과 같이 `ErrImageGenerationRefused`로, 10 MiB를 넘는 이벤트는 이전 본문 상한과 같이 `ErrResponseOutputTooLarge`로 끝나 circuit breaker 판정이 바뀌지 않습니다. `WEB_SEARCH_MODE=anthropic_messages` grounding은 `stream: true`로 보내고 `message_stop`까지 블록을 모으며, 사용량은 마지막 `message_delta.usage`로 정합니다. 이벤트 하나는 1 MiB, SSE 이벤트 틀(`event:`·`data:` 줄, ping)을 포함한 스트림 전체는 2 MiB로 제한합니다. 출력 2048 token을 token마다 delta로 받아도 이벤트 틀은 약 230 KB이므로, 이전 1 MiB 본문 상한보다 내용 여유가 줄지 않습니다. 사용량은 `message_delta`를 받은 뒤에만 보고된 값으로 기록하고, 그 전에 실패하면 미보고로 남깁니다. 두 경로 모두 2xx 응답이 `text/event-stream`이 아니면 `ErrMalformedProviderEnvelope`로 끝납니다. 이미지 편집은 `image_edit.completed`를 받은 뒤 스트림이 깨져도 사용량 영수증을 오류와 함께 돌려주고, 스트림 안의 거절도 HTTP 거절처럼 `code`·`moderation_stage`·`categories`를 로그에 남깁니다. `type` 없이 `error` 객체만 있는 프레임은 OpenAI 스트림 전체에서 형식 오류가 아니라 `ErrStreamFailed`이고, 이미지 편집에서는 `moderation_blocked`나 `image_content_policy_violation`이면 거절(`ErrImageGenerationRefused`)입니다. OpenAI Responses·이미지 생성 스트림과 두 경로의 SSE 프레임 해석은 shared-go `pkg/sse`로 옮겼고, 이벤트 크기·줄 수 상한과 `[DONE]`·종료 순서 규칙은 바뀌지 않습니다. shared-go v2 루트를 v2.26.0으로 올렸습니다. Fallback delta: none.

## r1.0.5 - 2026-11-26

- **TwentyQ 퇴역:** 스택에서 TwentyQ를 내리면서 렌더한 `.golangci.yml`의 twentyq 경계 규칙과, 임시 PostgreSQL helper `scripts/ci/lib/ephemeral-postgres.sh`가 만들던 TwentyQ 소유권 표식·sentinel·`TWENTYQ_*` 환경 변수를 지웠습니다.
- **완료된 전환 경로 퇴역:** PostgreSQL 18→19 전환과 내부 PgBouncer 퇴역이 운영에서 끝나, `chatbotgo-redeploy.sh`의 `--pg-major-upgrade` 모드와 `scripts/lib/chatbotgo-pg-major.sh`, `scripts/db/maintenance/pg-major-*.sql`, `.pg-major.pending` 거부, PgBouncer 정지·writer 보류 검사와 그 시험을 지웠습니다. 과거 migration(0024~0048) 본문만 다시 적용하던 dbmigrate 시험도 지웠습니다. 그 가운데 현재 schema 계약을 지키던 부분(세션 바인딩 함수의 PUBLIC EXECUTE 회수, notice 무효과 제약과 검증기, 바인딩 trigger·FK 누락 검출)은 현재 schema 기준 시험으로 남겼습니다. hololive-seoul의 `/var/lib/chat-bot-go-kakao/{pgbouncer,pgbouncer.rollback,pg-major}`는 2026-11-25에 `/var/lib/iris-stack-retired-20261125/`로 옮겼습니다.
- **Valkey 상태 이관기 퇴역:** 운영 DB가 `imported` 영수증을 받아 이관이 끝났으므로 `chat-bot --import-valkey-state`·`--verify-valkey-source`, `internal/storage/valkeyimport`와 영역별 importer, 배포 helper의 `--source-run-id`·이관 secret·`stage.py record-source` 기록, 설치 앱 경로의 이관용 incumbent 검사, 런타임 검증의 `--released-db`·`--released-app` 모드를 지웠습니다. 새 DB는 `chat-bot --fresh-install --target-id=<uuid>`(배포 helper `--fresh-install`)로 초기화하고, `imported`·`fresh` 영수증이 있는 DB의 재배포는 그대로입니다. 이관 전 백업(`pending_legacy`)으로 복구한 DB는 이 버전으로 기동할 수 없습니다. `--installed-app missing-db-default`가 migration 자격 불일치와 틀린 암호·CA 거절도 확인합니다.

## r1.0.4 - 2026-11-25

- **PostgreSQL healthcheck:** `pg_hba.conf`가 컨테이너 healthcheck(`127.0.0.1`에서 `chatbot_runtime`으로 접속하는 `pg_isready`)를 `hostssl` `scram-sha-256`으로 받습니다. #182에서 `chatbot_runtime` TCP 접속을 pooler 주소로 좁힌 뒤로 이 접속이 `host all chatbot_runtime all reject`에 걸려 30초마다 `pg_hba.conf rejects connection` FATAL 로그를 남겼습니다. `pg_isready`는 거부도 응답으로 보므로 health 판정은 바뀌지 않습니다.
- **봇 계정이 없는 방의 답장 실패:** Iris `/reply-status`가 `failed`와 `reason: room_not_joined`를 돌려주면(미참가·나가기·강퇴·계정 변경) 답장 확인이 `iris.ErrPermanent`로 끝납니다. 멘션 요약은 재시도 예산을 쓰지 않고 바로 실패로 닫힙니다. iris-client-go를 v6.0.0으로 올렸습니다. Fallback delta: none.

## r1.0.3 - 2026-11-25

- **PostgreSQL 코드 규칙:** 운영 SQL을 모두 `shared-go/postgres` v1.0.4의 `pgxdb.Statement`로 읽고 `pgxdb.Exec`·`Query`·`QueryRow`·`Queue`로 실행합니다. 원시 SQL 문자열을 받던 지역 인터페이스는 `pgxdb.Querier`로 바꿨으며 실행하는 SQL은 바뀌지 않습니다. 스택 ast-grep 규칙 `go-postgres-conventions.yml` 대신 golangci-lint forbidigo가 pgx·pgxpool의 SQL 직접 실행, `BeginFunc`, 트랜잭션 직접 `Rollback`, `pgxpool.New`를 거부합니다. 실행 시점에 SQL이 정해지는 migration 파일 본문·요구 조건 실행, `SET CONSTRAINTS` 복원, cutover 테이블 잠금과 shared-go dbmigrate 세션 설정 콜백만 줄 단위 `nolint`로 둡니다.
- **형식 검증 동기화:** `WebhookInbox` 모델의 동기화 커밋을 `5179c5e36`과 `shared-go/postgres` v1.0.4로 옮겼습니다. 모델은 바뀌지 않았고, 정상 모델 통과와 순서 비교를 되돌린 복사본의 위반을 다시 확인했습니다.
