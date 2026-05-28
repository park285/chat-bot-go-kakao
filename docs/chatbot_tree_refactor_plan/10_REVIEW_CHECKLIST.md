# Review Checklist

이 체크리스트는 PR 본문에 그대로 붙여 넣어 사용할 수 있습니다.

## 공통 체크

- [ ] `go test ./...` 통과
- [ ] `go vet ./...` 통과
- [ ] `scripts/check-responsibility-gate.sh` 통과
- [ ] `gofmt -w` 적용
- [ ] 새 동작 로직 추가 없음
- [ ] public API 변경 없음, 단 `bot.NewValkeyUserLocker` wrapper 제거는 app 내부 사용처까지 함께 수정
- [ ] lock key format 변경 없음
- [ ] command handler mapping 변경 없음
- [ ] `HandleIncoming` 처리 순서 변경 없음

## PR 1. service_utils.go

- [ ] `service_utils.go` 생성
- [ ] `contextutil.go` 삭제
- [ ] `error_reply.go` 삭제
- [ ] `capture_queue.go` 삭제
- [ ] `transport_contract.go` 삭제
- [ ] `withDetachedTimeout` 동작 동일
- [ ] `withoutCancelWithRequestDeadlineValue` 동작 동일
- [ ] `sendLoggedFailureReply` 동작 동일
- [ ] type alias 동일

## PR 2. userlock

- [ ] `service_userlock.go` 생성
- [ ] `user_lock.go` 삭제
- [ ] `user_lock_memory.go` 삭제
- [ ] `user_lock_valkey.go` 삭제
- [ ] `service_user_lock.go` 삭제
- [ ] `service_runtime.go`에서 `acquireUserLock` 제거
- [ ] `service_runtime.go`에서 `rejectUserLockFailure` 제거
- [ ] `service_options_defaults.go`에서 `userlock.NewInMemoryLocker()` 직접 사용
- [ ] `internal/app/bot_runtime.go`에서 `*userlock.ValkeyLocker` 직접 사용
- [ ] `internal/app/bot_builder_image.go`에서 `userlock.NewValkeyLocker()` 직접 사용
- [ ] `rg -n "newInMemoryUserLocker|NewValkeyUserLocker|ValkeyUserLocker" internal` 결과 없음

## PR 3. command_dispatch

- [ ] `command_dispatch.go` 생성
- [ ] `command_router.go` 삭제
- [ ] `command_jobs.go` 삭제
- [ ] `command_lock.go` 삭제
- [ ] `commandHandlers` map 내용 변경 없음
- [ ] `enqueueCommandJob` lock release 순서 변경 없음
- [ ] `commandLockTimeout` 계산식 변경 없음
- [ ] inline command job 테스트 경로 유지

## PR 4. adapters split

- [ ] `service_runtime_adapters.go` 생성
- [ ] `service_adapters.go` 생성
- [ ] `answer_runtime_adapter.go` 삭제
- [ ] `profile_runtime_adapter.go` 삭제
- [ ] `session_runtime_adapter.go` 삭제
- [ ] `sim_runtime_adapter.go` 삭제
- [ ] `adminchat_adapter.go` 삭제
- [ ] `hangang_handler.go` 삭제
- [ ] `convert_handler.go` 삭제
- [ ] `controllers.go` 삭제
- [ ] memory command handler가 `service_runtime.go`에서 `service_adapters.go`로 이동
- [ ] `law_adapter.go`는 유지
- [ ] `draw_adapter.go`는 유지
- [ ] `image_adapter.go`는 유지
- [ ] `chatstats_adapter.go`는 유지
- [ ] `iris_adapter.go`는 유지
- [ ] 두 adapter aggregate 파일이 각각 400줄 미만

## PR 5. member identity rename + final cleanup

- [ ] `member_identity_handler.go` -> `member_identity_events.go`
- [ ] 코드 내용 변경 없음
- [ ] `service_runtime.go`에 runtime entrypoint 책임만 남음
- [ ] forbidden files 전체 삭제 확인
- [ ] required files 전체 존재 확인

## 최종 PR 본문 템플릿

```markdown
## Summary

`internal/bot` 루트의 소형 유틸, user lock wrapper, command dispatch, adapter glue 산재를 정리했습니다.

## Changes

- `service_utils.go`로 작은 유틸/alias 통합
- `service_userlock.go`로 bot-specific lock 정책 통합
- `userlock/` 하위 패키지 구현 직접 사용
- `command_dispatch.go`로 command router/job/lock 통합
- `service_adapters.go`, `service_runtime_adapters.go`로 adapter glue 정리
- `member_identity_handler.go`를 `member_identity_events.go`로 rename

## Non-goals

- command behavior 변경 없음
- lock key format 변경 없음
- message reply policy 변경 없음
- `HandleIncoming` 우선순위 변경 없음
- law/draw/image/chatstats/iris adapter 재구성 없음

## Verification

- [ ] `go test ./...`
- [ ] `go vet ./...`
- [ ] `scripts/check-responsibility-gate.sh`
```
