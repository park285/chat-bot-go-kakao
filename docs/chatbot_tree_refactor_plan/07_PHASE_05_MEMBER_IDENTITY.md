# Phase 05. member identity 파일 rename

## 목표

`member_identity_handler.go`를 adapter 통합 대상에서 제외하고, 파일명만 책임에 맞게 바꿉니다.

```text
internal/bot/member_identity_handler.go
  -> internal/bot/member_identity_events.go
```

## 이유

이 파일은 단순 adapter가 아닙니다. 다음 책임을 함께 가지고 있습니다.

```text
member nickname updated event 처리
profile change event 처리
nickname event dedupe
nickname history 저장
이벤트 payload decode
timestamp normalize/format
decode failure logging
```

따라서 `service_adapters.go`에 넣으면 adapter 파일이 도메인 이벤트 처리 파일로 오염됩니다. 이 작업의 핵심은 파일 수를 무조건 줄이는 것이 아니라, 책임 경계를 더 명확하게 만드는 것입니다.

## 작업

```bash
git mv internal/bot/member_identity_handler.go internal/bot/member_identity_events.go

gofmt -w internal/bot/member_identity_events.go
```

Go는 파일명을 import하지 않기 때문에 package가 그대로라면 코드 변경은 필요 없습니다.

## 검증

```bash
go test ./internal/bot/...
go test ./...
scripts/check-responsibility-gate.sh
```

## 검색 검증

```bash
test ! -f internal/bot/member_identity_handler.go
test -f internal/bot/member_identity_events.go

rg -n "handleMemberIdentityEvent|nicknameEventDeduper|decodeMemberIdentityEvent" internal/bot
```

결과는 `member_identity_events.go`와 실제 호출부만 나와야 합니다.

## 다음 리팩터링 후보

이번 작업에서는 더 나누지 않습니다. 다만 다음 PR에서 정리한다면 아래처럼 분리할 수 있습니다.

```text
member_identity_events.go
  handleMemberIdentityEvent
  handleMemberNicknameUpdated
  handleIncomingProfileChange

member_identity_store.go
  saveNicknameUpdate
  logNicknameHistorySaveFailure

member_identity_format.go
  decodeMemberIdentityEvent
  normalizeEventTimestamp
  formatNicknameHistoryTimestamp
```

이 추가 분리는 이번 “트리 정리” PR에 포함하지 않는 것을 권장합니다. 변경 범위가 커지면 리뷰 난이도가 올라갑니다.

## 롤백

```bash
git mv internal/bot/member_identity_events.go internal/bot/member_identity_handler.go
```
