package runtimekit

import (
	"context"
	"errors"
	"fmt"
	"sync/atomic"
	"testing"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/valkeytest"
)

func TestValkeyWriterGuardAcquireFailsWhenHeld(t *testing.T) {
	t.Parallel()

	client, cleanup := newWriterGuardTestClient(t)
	defer cleanup()

	guard, err := AcquireValkeyWriterGuard(t.Context(), client, "chatbot:writer-guard:test", "owner-1", time.Minute)
	if err != nil {
		t.Fatalf("AcquireValkeyWriterGuard(first) error = %v", err)
	}

	defer testutil.CloseNow(t, "guard.Close", func() error { return guard.CloseContext(t.Context()) })

	if _, err := AcquireValkeyWriterGuard(t.Context(), client, "chatbot:writer-guard:test", "owner-2", time.Minute); !errors.Is(err, ErrWriterGuardHeld) {
		t.Fatalf("AcquireValkeyWriterGuard(second) error = %v, want %v", err, ErrWriterGuardHeld)
	}
}

func TestValkeyWriterGuardCloseReleasesOnlyOwnedKey(t *testing.T) {
	t.Parallel()

	client := valkeytest.NewClient(t)
	key := valkeytest.Key(t, "chatbot:writer-guard")

	guard, err := AcquireValkeyWriterGuard(t.Context(), client, key, "owner-1", time.Minute)
	if err != nil {
		t.Fatalf("AcquireValkeyWriterGuard() error = %v", err)
	}

	if closeErr := guard.CloseContext(t.Context()); closeErr != nil {
		t.Fatalf("Close() error = %v", closeErr)
	}

	assertWriterGuardKeyAbsent(t, client, key)

	other, err := AcquireValkeyWriterGuard(t.Context(), client, key, "owner-1", time.Minute)
	if err != nil {
		t.Fatalf("AcquireValkeyWriterGuard(reacquire) error = %v", err)
	}

	setWriterGuardValue(t, client, key, "owner-2", time.Minute)

	if err := other.CloseContext(t.Context()); err != nil {
		t.Fatalf("Close() after takeover error = %v, want nil", err)
	}

	if value := getWriterGuardValue(t, client, key); value != "owner-2" {
		t.Fatalf("Get(%q) after stale Close = %q, want owner-2", key, value)
	}
}

func TestValkeyWriterGuardRenewRestoresTTLForOwner(t *testing.T) {
	t.Parallel()

	client := valkeytest.NewClient(t)
	key := valkeytest.Key(t, "chatbot:writer-guard")

	guard, err := AcquireValkeyWriterGuard(t.Context(), client, key, "owner-1", time.Minute)
	if err != nil {
		t.Fatalf("AcquireValkeyWriterGuard() error = %v", err)
	}

	defer testutil.CloseNow(t, "guard.Close", func() error { return guard.CloseContext(t.Context()) })

	if pexpireErr := client.Do(t.Context(), client.B().Pexpire().Key(key).Milliseconds(2000).Build()).Error(); pexpireErr != nil {
		t.Fatalf("Pexpire(%q) error = %v", key, pexpireErr)
	}

	if renewErr := guard.renewNow(t.Context()); renewErr != nil {
		t.Fatalf("Renew() error = %v", renewErr)
	}

	ttl, err := client.Do(t.Context(), client.B().Pttl().Key(key).Build()).AsInt64()
	if err != nil {
		t.Fatalf("PTTL(%q) error = %v", key, err)
	}

	if ttl <= (30 * time.Second).Milliseconds() {
		t.Fatalf("PTTL(%q) = %dms, want renewed toward 60000ms", key, ttl)
	}

	if value := getWriterGuardValue(t, client, key); value != "owner-1" {
		t.Fatalf("Get(%q) after renew = %q, want owner-1", key, value)
	}
}

func TestValkeyWriterGuardRenewLossLeavesOtherOwnerUntouched(t *testing.T) {
	t.Parallel()

	client := valkeytest.NewClient(t)
	key := valkeytest.Key(t, "chatbot:writer-guard")

	guard, err := AcquireValkeyWriterGuard(t.Context(), client, key, "owner-1", time.Minute)
	if err != nil {
		t.Fatalf("AcquireValkeyWriterGuard() error = %v", err)
	}

	defer testutil.CloseNow(t, "guard.Close", func() error { return guard.CloseContext(t.Context()) })

	setWriterGuardValue(t, client, key, "owner-2", 5*time.Second)

	if renewErr := guard.renewNow(t.Context()); !errors.Is(renewErr, ErrWriterGuardLost) {
		t.Fatalf("Renew() error = %v, want %v", renewErr, ErrWriterGuardLost)
	}

	if lossErr := guard.Err(); !errors.Is(lossErr, ErrWriterGuardLost) {
		t.Fatalf("Err() = %v, want %v", lossErr, ErrWriterGuardLost)
	}

	select {
	case <-guard.Lost():
	case <-time.After(time.Second):
		t.Fatal("Lost channel did not close after renew loss")
	}

	if value := getWriterGuardValue(t, client, key); value != "owner-2" {
		t.Fatalf("Get(%q) after lost renew = %q, want owner-2", key, value)
	}

	ttl, err := client.Do(t.Context(), client.B().Pttl().Key(key).Build()).AsInt64()
	if err != nil {
		t.Fatalf("PTTL(%q) error = %v", key, err)
	}

	if ttl <= 0 || ttl > (5*time.Second).Milliseconds() {
		t.Fatalf("PTTL(%q) = %dms, want other owner's 5s TTL kept", key, ttl)
	}
}

func TestValkeyWriterGuardRenewLossDoesNotRecreateExpiredKey(t *testing.T) {
	t.Parallel()

	client := valkeytest.NewClient(t)
	key := valkeytest.Key(t, "chatbot:writer-guard")

	guard, err := AcquireValkeyWriterGuard(t.Context(), client, key, "owner-1", time.Minute)
	if err != nil {
		t.Fatalf("AcquireValkeyWriterGuard() error = %v", err)
	}

	defer testutil.CloseNow(t, "guard.Close", func() error { return guard.CloseContext(t.Context()) })

	if delErr := client.Do(t.Context(), client.B().Del().Key(key).Build()).Error(); delErr != nil {
		t.Fatalf("Del(%q) error = %v", key, delErr)
	}

	if renewErr := guard.renewNow(t.Context()); !errors.Is(renewErr, ErrWriterGuardLost) {
		t.Fatalf("Renew() error = %v, want %v", renewErr, ErrWriterGuardLost)
	}

	// 상실한 갱신은 key를 다시 만들면 안 된다.
	assertWriterGuardKeyAbsent(t, client, key)
}

func setWriterGuardValue(t *testing.T, client valkey.Client, key, value string, ttl time.Duration) {
	t.Helper()

	if err := client.Do(t.Context(), client.B().Set().Key(key).Value(value).Px(ttl).Build()).Error(); err != nil {
		t.Fatalf("Set(%q) error = %v", key, err)
	}
}

func assertWriterGuardKeyAbsent(t *testing.T, client valkey.Client, key string) {
	t.Helper()

	exists, err := client.Do(t.Context(), client.B().Exists().Key(key).Build()).AsInt64()
	if err != nil {
		t.Fatalf("Exists(%q) error = %v", key, err)
	}

	if exists != 0 {
		t.Fatalf("Exists(%q) = %d, want 0", key, exists)
	}
}

func getWriterGuardValue(t *testing.T, client valkey.Client, key string) string {
	t.Helper()

	value, err := client.Do(t.Context(), client.B().Get().Key(key).Build()).ToString()
	if err != nil {
		t.Fatalf("Get(%q) error = %v", key, err)
	}

	return value
}

func TestValkeyWriterGuardRenewRetriesTransientFailure(t *testing.T) {
	t.Parallel()

	guard, cleanup := newWriterGuardRetryTestGuard(t, time.Minute)
	defer cleanup()

	var attempts atomic.Int32

	guard.renewOwnedKey = func(context.Context) error {
		if attempts.Add(1) == 1 {
			return errors.New("temporary valkey failure")
		}

		return nil
	}

	if err := guard.renewNow(t.Context()); err != nil {
		t.Fatalf("Renew() error = %v", err)
	}

	if got := attempts.Load(); got != 2 {
		t.Fatalf("renew attempts = %d, want 2", got)
	}

	if err := guard.Err(); err != nil {
		t.Fatalf("Err() = %v, want nil", err)
	}

	select {
	case <-guard.Lost():
		t.Fatal("Lost channel closed after a recovered transient failure")
	default:
	}
}

func TestValkeyWriterGuardRenewPersistentFailureLosesWithinLeaseTTL(t *testing.T) {
	t.Parallel()

	const ttl = 30 * time.Second

	guard, cleanup := newWriterGuardRetryTestGuard(t, ttl)

	defer cleanup()

	startedAt := time.Unix(1_700_000_000, 0)
	currentTime := startedAt

	guard.now = func() time.Time { return currentTime }
	guard.leaseDeadline = startedAt.Add(ttl)
	guard.renewRetryWait = func(_ context.Context, delay time.Duration) error {
		currentTime = currentTime.Add(delay)

		return nil
	}

	var attempts atomic.Int32

	persistentErr := errors.New("valkey unavailable")

	guard.renewOwnedKey = func(context.Context) error {
		attempts.Add(1)

		return persistentErr
	}

	if err := guard.renewNow(t.Context()); !errors.Is(err, persistentErr) {
		t.Fatalf("Renew() error = %v, want %v", err, persistentErr)
	}

	if got := attempts.Load(); got != 3 {
		t.Fatalf("renew attempts = %d, want 3", got)
	}

	if currentTime.After(startedAt.Add(ttl)) {
		t.Fatalf("loss recorded at %s, after lease deadline %s", currentTime, startedAt.Add(ttl))
	}

	select {
	case <-guard.Lost():
	default:
		t.Fatal("Lost channel remained open after persistent renew failures")
	}
}

func TestValkeyWriterGuardRenewOwnerMismatchLosesWithoutRetry(t *testing.T) {
	t.Parallel()

	guard, cleanup := newWriterGuardRetryTestGuard(t, time.Minute)
	defer cleanup()

	var attempts atomic.Int32

	guard.renewOwnedKey = func(context.Context) error {
		attempts.Add(1)

		return ErrWriterGuardLost
	}

	if err := guard.renewNow(t.Context()); !errors.Is(err, ErrWriterGuardLost) {
		t.Fatalf("Renew() error = %v, want %v", err, ErrWriterGuardLost)
	}

	if got := attempts.Load(); got != 1 {
		t.Fatalf("renew attempts = %d, want 1", got)
	}

	select {
	case <-guard.Lost():
	default:
		t.Fatal("Lost channel remained open after owner mismatch")
	}
}

func TestValkeyWriterGuardRenewExpiredLeaseDoesNotAttemptCAS(t *testing.T) {
	t.Parallel()

	guard, cleanup := newWriterGuardRetryTestGuard(t, time.Minute)
	defer cleanup()

	expiredAt := time.Unix(1_700_000_000, 0)

	guard.leaseDeadline = expiredAt
	guard.now = func() time.Time { return expiredAt }

	var attempts atomic.Int32

	guard.renewOwnedKey = func(context.Context) error {
		attempts.Add(1)

		return nil
	}

	if err := guard.renewNow(t.Context()); !errors.Is(err, ErrWriterGuardLost) {
		t.Fatalf("Renew() error = %v, want %v", err, ErrWriterGuardLost)
	}

	if got := attempts.Load(); got != 0 {
		t.Fatalf("renew attempts = %d, want 0 after lease expiry", got)
	}
}

func TestValkeyWriterGuardRenewSuccessAfterLeaseExpiryIsLost(t *testing.T) {
	t.Parallel()

	const ttl = 30 * time.Second

	guard, cleanup := newWriterGuardRetryTestGuard(t, ttl)

	defer cleanup()

	startedAt := time.Unix(1_700_000_000, 0)
	currentTime := startedAt

	guard.leaseDeadline = startedAt.Add(ttl)
	guard.now = func() time.Time { return currentTime }
	guard.renewOwnedKey = func(context.Context) error {
		currentTime = startedAt.Add(ttl)

		return nil
	}

	if err := guard.renewNow(t.Context()); !errors.Is(err, ErrWriterGuardLost) {
		t.Fatalf("Renew() error = %v, want %v", err, ErrWriterGuardLost)
	}

	select {
	case <-guard.Lost():
	default:
		t.Fatal("Lost channel remained open after renew completed beyond the lease deadline")
	}
}

func TestValkeyWriterGuardRenewDoesNotRetryWithoutDelayBudget(t *testing.T) {
	t.Parallel()

	const ttl = 30 * time.Second

	guard, cleanup := newWriterGuardRetryTestGuard(t, ttl)

	defer cleanup()

	startedAt := time.Unix(1_700_000_000, 0)
	currentTime := startedAt

	guard.leaseDeadline = startedAt.Add(ttl)
	guard.now = func() time.Time { return currentTime }

	var attempts atomic.Int32

	persistentErr := errors.New("valkey unavailable")

	guard.renewOwnedKey = func(context.Context) error {
		attempts.Add(1)

		currentTime = startedAt.Add(ttl - ttl/writerGuardRenewRetryDivisor)

		return persistentErr
	}

	if err := guard.renewNow(t.Context()); !errors.Is(err, persistentErr) {
		t.Fatalf("Renew() error = %v, want %v", err, persistentErr)
	}

	if got := attempts.Load(); got != 1 {
		t.Fatalf("renew attempts = %d, want 1 without retry delay budget", got)
	}
}

func newWriterGuardRetryTestGuard(t *testing.T, ttl time.Duration) (*ValkeyWriterGuard, func()) {
	t.Helper()

	client, cleanup := newWriterGuardTestClient(t)
	now := time.Now()

	return &ValkeyWriterGuard{
		client:        client,
		key:           "chatbot:writer-guard:retry-test",
		token:         "owner-1",
		ttl:           ttl,
		stop:          make(chan struct{}),
		done:          make(chan struct{}),
		lost:          make(chan struct{}),
		leaseDeadline: now.Add(ttl),
		now:           time.Now,
		renewRetryWait: func(context.Context, time.Duration) error {
			return nil
		},
	}, cleanup
}

func TestValkeyWriterGuardCloseContextHonorsContextWhileRenewLoopIsBlocked(t *testing.T) {
	t.Parallel()

	client, cleanup := newWriterGuardTestClient(t)
	defer cleanup()

	guard := &ValkeyWriterGuard{
		client: client,
		key:    "chatbot:writer-guard:test",
		token:  "owner-1",
		ttl:    time.Minute,
		stop:   make(chan struct{}),
		done:   make(chan struct{}),
		lost:   make(chan struct{}),
	}

	ctx, cancel := context.WithTimeout(t.Context(), 20*time.Millisecond)
	defer cancel()

	done := make(chan error, 1)

	go func() {
		done <- guard.CloseContext(ctx)
	}()

	select {
	case err := <-done:
		if !errors.Is(err, context.DeadlineExceeded) {
			t.Fatalf("CloseContext() error = %v, want %v", err, context.DeadlineExceeded)
		}
	case <-time.After(200 * time.Millisecond):
		t.Fatal("CloseContext did not return after context deadline")
	}
}

func newWriterGuardTestClient(t *testing.T) (valkey.Client, func()) {
	t.Helper()

	server := testutil.RunMiniredis(t)

	client, err := valkey.NewClient(valkey.ClientOption{InitAddress: []string{server.Addr()}, DisableCache: true})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	return client, func() {
		client.Close()
		server.Close()
	}
}

// renewNow는 renew loop의 한 회차를 즉시 실행해 갱신·상실 의미를 테스트에서 직접 구동한다.
func (g *ValkeyWriterGuard) renewNow(ctx context.Context) error {
	if err := g.renew(ctx); err != nil {
		g.recordLoss(err)

		return fmt.Errorf("renew valkey writer guard: %w", err)
	}

	return nil
}
