# 장기기억 제거 작업 인계

이 draft PR은 장기기억 구현의 소유 파일과 데이터베이스 객체를 제거하는 작업을 원격에 보존하기 위한 중간 체크포인트입니다. 아직 merge 가능한 상태가 아닙니다.

## 포함된 변경

- `internal/agentmemory`의 장기기억 저장, recall, capture, prune 구현과 테스트 제거
- `internal/memcapture` 및 Gemini memory extraction 구현과 테스트 제거
- 장기기억 전용 app wiring, command, prompt renderer, metric, benchmark, DB maintenance 경로 제거
- `0028_drop_long_term_memory.sql` 추가 및 migration manifest 등록
- `memories`, `memory_capture_runs`, `user_preferences.memory_enabled`, exact-reply outbox의 memory snapshot 열, `pg_trgm` 제거
- 쓰레드 답장과 chat 설정을 보존하기 위한 `internal/userprefs.Store` 초안 추가
- migration 적용 후 은퇴한 장기기억 스키마가 남지 않았는지 확인하는 gate 추가

## 반드시 마무리할 코드 연결

삭제된 타입과 field를 참조하는 production 경로를 최신 `main` 기준으로 정리해야 합니다.

- `internal/app/bot_runtime.go`
- `internal/app/bot_builder_clients.go`
- `internal/app/bot_builder_options.go`
- `internal/app/bot_builder_admin.go`
- `internal/app/app_routes.go`
- `internal/bot/service.go`
- `internal/bot/service_interfaces.go`
- `internal/bot/service_deps.go`
- `internal/bot/service_factories.go`
- `internal/bot/service_options.go`
- `internal/bot/service_adapters.go`
- `internal/bot/service_runtime_adapters.go`
- `internal/bot/service_session_adapters.go`
- `internal/bot/service_question_status.go`
- `internal/bot/command_dispatch.go`
- `internal/bot/answer/deps.go`
- `internal/bot/answer/pipeline.go`
- `internal/bot/answer/finalizer.go`
- `internal/bot/types/context.go`
- `internal/bot/sessioncmd/session_deps.go`
- `internal/bot/sessioncmd/service_answer.go`
- `internal/bot/usage/repository.go`
- `internal/bot/service_runtime_outbox.go`
- `internal/bot/service_question_usage.go`
- `internal/admin/*`의 memory status 및 관리자 memory command surface
- `internal/config/*`의 `LONG_TERM_MEMORY_ENABLED`, `MEMORY_*`, Gemini index, capture pool 설정
- `internal/dbmigrate/queries/verify_required_schema.sql` 및 관련 contract test
- `configs/prompts.ko.yml`, `configs/messages.ko.yml`, help catalog와 생성 asset
- worker profile, perf budget, deploy/redeploy script의 capture lane 및 memory index gate

`internal/userprefs.Store`를 app/bot preference 경계에 연결하고, 기존 `agentmemory.Store`에 함께 있던 쓰레드 답장 및 chat 설정 계약만 보존해야 합니다.

## 보존할 invariant

- Iris HMAC v2 검증과 `X-Iris-Message-Id` canonical identity
- PostgreSQL `webhook_inbox` durable commit 후 성공 응답, commit 실패 시 `503`
- pending/processing/retry 복구와 room/thread ordering
- exact-reply 및 session append idempotency
- bounded worker admission과 shutdown drain
- Valkey `chatbot:writer-guard` single-writer
- `IMAGE_THREAD_GRAFT_READY=false` fail-closed
- OpenBao-rendered production secret 경로

## 로컬 검증

repository root에서 아래 순서로 실행해야 합니다.

```bash
./scripts/pre-commit-go-checks.sh
go test ./internal/userprefs ./internal/bot/answer ./internal/bot ./internal/app ./internal/config ./internal/dbmigrate
PRE_PUSH_MODE=full ./scripts/ci/pre-push-gate.sh
```

full gate가 통과하기 전에는 ready-for-review 또는 merge 상태로 전환하지 마십시오.

## 운영 적용 순서

1. production DB 백업을 생성합니다.
2. OpenBao가 렌더링하는 worker profile에서 capture pool을 제거합니다.
3. `LONG_TERM_MEMORY_ENABLED`, `MEMORY_*`, Gemini index/GCP memory 설정을 제거합니다.
4. 새 바이너리와 migration 0028을 같은 change wave로 배포합니다.
5. `scripts/db/check-memory-recall-indexes.sh`와 readiness를 확인합니다.

migration 0028은 destructive forward-only 변경입니다. 적용 후 장기기억 스키마를 요구하는 이전 바이너리로 단순 롤백할 수 없습니다. 이전 바이너리로 되돌릴 때는 migration 적용 전 DB 백업 복원이 필요합니다.
