# Phase 02. user lock 경계 정리

## 목표

`internal/bot/userlock` 하위 패키지에 이미 존재하는 lock 계약/구현을 그대로 사용하고, bot 루트에는 “bot-specific lock key 정책”만 남깁니다.

현재 문제는 다음과 같습니다.

```text
internal/bot/userlock/userlock.go     // 순수 lock 계약
internal/bot/userlock/memory.go       // memory 구현
internal/bot/userlock/valkey.go       // valkey 구현

internal/bot/user_lock.go             // bot-specific key policy
internal/bot/user_lock_memory.go      // 얇은 wrapper
internal/bot/user_lock_valkey.go      // 얇은 wrapper
internal/bot/service_user_lock.go     // service acquire/reject/release 일부
internal/bot/service_runtime.go       // acquireUserLock 일부
```

정리 후 구조는 아래가 됩니다.

```text
internal/bot/service_userlock.go
internal/bot/userlock/userlock.go
internal/bot/userlock/memory.go
internal/bot/userlock/valkey.go
```

## 생성 파일

`patch_templates/service_userlock.go`를 기준으로 생성합니다.

```bash
cp patch_templates/service_userlock.go internal/bot/service_userlock.go
```

## `service_runtime.go`에서 제거할 코드

`service_runtime.go`에서는 아래를 제거합니다.

```go
const userLockSlack = 15 * time.Second
const sessionResolveLockTimeout = 5 * time.Second
func (s *Service) acquireUserLock(...)
func (s *Service) rejectUserLockFailure(...)
```

단, 아래 함수는 `service_runtime.go`에 남겨도 됩니다.

```go
func (s *Service) resolveActiveSessionUnderLock(...)
func (s *Service) acquireAskLockForMutation(...)
```

이 두 함수는 ask/session runtime flow와 직접 연결되어 있기 때문입니다.

## wrapper 삭제

```bash
rm internal/bot/user_lock.go
rm internal/bot/user_lock_memory.go
rm internal/bot/user_lock_valkey.go
```

`internal/bot/service_user_lock.go`는 새 `service_userlock.go`에 흡수되므로 삭제합니다.

```bash
rm internal/bot/service_user_lock.go
```

## `service_options_defaults.go` 수정

기존 코드:

```go
if opts.UserLocker == nil {
	opts.UserLocker = newInMemoryUserLocker()
}
```

변경 코드:

```go
if opts.UserLocker == nil {
	opts.UserLocker = userlock.NewInMemoryLocker()
}
```

import 추가:

```go
"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
```

## `internal/app/bot_runtime.go` 수정

기존 타입:

```go
UserLocker *bot.ValkeyUserLocker
```

변경 타입:

```go
UserLocker *userlock.ValkeyLocker
```

import 추가:

```go
"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
```

## `internal/app/bot_builder_image.go` 수정

기존 코드:

```go
runtime.UserLocker = bot.NewValkeyUserLocker(in.ValkeyClient)
```

변경 코드:

```go
runtime.UserLocker = userlock.NewValkeyLocker(in.ValkeyClient)
```

import 추가:

```go
"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
```

## 검증

```bash
gofmt -w \
  internal/bot/service_userlock.go \
  internal/bot/service_runtime.go \
  internal/bot/service_options_defaults.go \
  internal/app/bot_runtime.go \
  internal/app/bot_builder_image.go

go test ./internal/bot/...
go test ./internal/app/...
go test ./...
scripts/check-responsibility-gate.sh
```

## 검색 검증

```bash
rg -n "newInMemoryUserLocker|NewValkeyUserLocker|ValkeyUserLocker" internal
```

결과가 없어야 합니다.

```bash
rg -n "func \(s \*Service\) acquireUserLock|func \(s \*Service\) rejectUserLockFailure|userLockSlack|sessionResolveLockTimeout" internal/bot/service_runtime.go
```

결과가 없어야 합니다.

```bash
rg -n "userlock.NewInMemoryLocker|userlock.NewValkeyLocker" internal
```

이 결과는 남아야 정상입니다.

## 금지 변경

이 페이즈에서는 아래를 바꾸지 않습니다.

```text
lock key format
scope 이름
already_processing 응답 메시지
lock TTL 계산 로직
Valkey release Lua script
```

특히 lock key format은 기존 운영 중인 lock과 충돌/분리 문제를 만들 수 있으므로 절대 변경하지 않습니다.

## 롤백

```bash
git checkout -- \
  internal/bot/user_lock.go \
  internal/bot/user_lock_memory.go \
  internal/bot/user_lock_valkey.go \
  internal/bot/service_user_lock.go \
  internal/bot/service_runtime.go \
  internal/bot/service_options_defaults.go \
  internal/app/bot_runtime.go \
  internal/app/bot_builder_image.go

rm -f internal/bot/service_userlock.go
```
