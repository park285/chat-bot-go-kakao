package runtimekit

import (
	"context"
	"errors"
	"fmt"
	"slices"
	"strings"
	"sync/atomic"
	"testing"
	"testing/synctest"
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

// 실제 miniredis 응답을 bubble 밖에서 만들어 두고 synctest bubble 안에서는 네트워크 없이 차례로 돌려준다.
type renewScript struct {
	ok        valkey.ValkeyResult
	ownerLost valkey.ValkeyResult
	transient valkey.ValkeyResult
	timedOut  valkey.ValkeyResult
	client    valkey.Client
}

func newRenewScript(t *testing.T) renewScript {
	t.Helper()

	server := testutil.RunMiniredis(t)

	client, err := valkey.NewClient(valkey.ClientOption{InitAddress: []string{server.Addr()}, DisableCache: true})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	t.Cleanup(client.Close)

	ok := client.Do(t.Context(), client.B().Set().Key("renew-script").Value("owner-1").Build())
	ownerLost := client.Do(t.Context(), client.B().Get().Key("renew-script-missing").Build())

	server.SetError("ERR temporary valkey failure")

	transient := client.Do(t.Context(), client.B().Ping().Build())

	server.SetError("")

	expired, cancel := context.WithDeadline(t.Context(), time.Now())
	timedOut := client.Do(expired, client.B().Ping().Build())

	cancel()

	script := renewScript{client: client, ok: ok, ownerLost: ownerLost, transient: transient, timedOut: timedOut}

	if script.ok.Error() != nil || !valkey.IsValkeyNil(script.ownerLost.Error()) || script.transient.Error() == nil ||
		!errors.Is(script.timedOut.Error(), context.DeadlineExceeded) {
		t.Fatalf("renew script = ok:%v lost:%v transient:%v timedOut:%v",
			script.ok.Error(), script.ownerLost.Error(), script.transient.Error(), script.timedOut.Error())
	}

	return script
}

// 각 step의 time.Sleep은 synctest의 가짜 시계를 움직여 Valkey 왕복 동안 흐른 시간을 흉내 낸다.
type scriptedRenewClient struct {
	valkey.Client

	steps []func(context.Context) valkey.ValkeyResult
	calls atomic.Int32
}

func (c *scriptedRenewClient) Do(ctx context.Context, _ valkey.Completed) valkey.ValkeyResult {
	call := int(c.calls.Add(1)) - 1
	if call >= len(c.steps) {
		panic(fmt.Sprintf("unexpected renew call %d", call+1))
	}

	return c.steps[call](ctx)
}

func respond(result valkey.ValkeyResult) func(context.Context) valkey.ValkeyResult {
	return func(context.Context) valkey.ValkeyResult { return result }
}

func newScriptedWriterGuard(script renewScript, ttl time.Duration, steps ...func(context.Context) valkey.ValkeyResult) (*ValkeyWriterGuard, *scriptedRenewClient) {
	client := &scriptedRenewClient{Client: script.client, steps: steps}

	return &ValkeyWriterGuard{
		client:        client,
		key:           "chatbot:writer-guard:retry-test",
		token:         "owner-1",
		ttl:           ttl,
		stop:          make(chan struct{}),
		done:          make(chan struct{}),
		lost:          make(chan struct{}),
		leaseDeadline: time.Now().Add(ttl),
	}, client
}

func TestValkeyWriterGuardRenewRetriesTransientFailure(t *testing.T) {
	t.Parallel()

	script := newRenewScript(t)

	synctest.Test(t, func(t *testing.T) {
		guard, client := newScriptedWriterGuard(script, time.Minute, respond(script.transient), respond(script.ok))

		if err := guard.renewNow(t.Context()); err != nil {
			t.Fatalf("Renew() error = %v", err)
		}

		if got := client.calls.Load(); got != 2 {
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
	})
}

func TestValkeyWriterGuardRenewPersistentFailureLosesWithinLeaseTTL(t *testing.T) {
	t.Parallel()

	const ttl = 30 * time.Second

	script := newRenewScript(t)

	synctest.Test(t, func(t *testing.T) {
		startedAt := time.Now()
		guard, client := newScriptedWriterGuard(script, ttl,
			slices.Repeat([]func(context.Context) valkey.ValkeyResult{respond(script.transient)}, 3)...)

		if err := guard.renewNow(t.Context()); err == nil || !strings.Contains(err.Error(), "temporary valkey failure") {
			t.Fatalf("Renew() error = %v, want the persistent Valkey error", err)
		}

		if got := client.calls.Load(); got != 3 {
			t.Fatalf("renew attempts = %d, want 3", got)
		}

		if lostAt := time.Now(); lostAt.After(startedAt.Add(ttl)) {
			t.Fatalf("loss recorded at %s, after lease deadline %s", lostAt, startedAt.Add(ttl))
		}

		select {
		case <-guard.Lost():
		default:
			t.Fatal("Lost channel remained open after persistent renew failures")
		}
	})
}

func TestValkeyWriterGuardRenewOwnerMismatchLosesWithoutRetry(t *testing.T) {
	t.Parallel()

	script := newRenewScript(t)

	synctest.Test(t, func(t *testing.T) {
		guard, client := newScriptedWriterGuard(script, time.Minute, respond(script.ownerLost))

		if err := guard.renewNow(t.Context()); !errors.Is(err, ErrWriterGuardLost) {
			t.Fatalf("Renew() error = %v, want %v", err, ErrWriterGuardLost)
		}

		if got := client.calls.Load(); got != 1 {
			t.Fatalf("renew attempts = %d, want 1", got)
		}

		select {
		case <-guard.Lost():
		default:
			t.Fatal("Lost channel remained open after owner mismatch")
		}
	})
}

func TestValkeyWriterGuardRenewExpiredLeaseDoesNotAttemptCAS(t *testing.T) {
	t.Parallel()

	script := newRenewScript(t)

	synctest.Test(t, func(t *testing.T) {
		guard, client := newScriptedWriterGuard(script, time.Minute)

		guard.leaseDeadline = time.Now()

		if err := guard.renewNow(t.Context()); !errors.Is(err, ErrWriterGuardLost) {
			t.Fatalf("Renew() error = %v, want %v", err, ErrWriterGuardLost)
		}

		if got := client.calls.Load(); got != 0 {
			t.Fatalf("renew attempts = %d, want 0 after lease expiry", got)
		}
	})
}

func TestValkeyWriterGuardRenewSuccessAfterLeaseExpiryIsLost(t *testing.T) {
	t.Parallel()

	const ttl = 30 * time.Second

	script := newRenewScript(t)

	synctest.Test(t, func(t *testing.T) {
		guard, _ := newScriptedWriterGuard(script, ttl, func(context.Context) valkey.ValkeyResult {
			time.Sleep(ttl)

			return script.ok
		})

		if err := guard.renewNow(t.Context()); !errors.Is(err, ErrWriterGuardLost) {
			t.Fatalf("Renew() error = %v, want %v", err, ErrWriterGuardLost)
		}

		select {
		case <-guard.Lost():
		default:
			t.Fatal("Lost channel remained open after renew completed beyond the lease deadline")
		}
	})
}

func TestValkeyWriterGuardRenewLoopKeepsGuardThroughStallWithinLease(t *testing.T) {
	t.Parallel()

	const (
		ttl   = 30 * time.Second
		stall = 15 * time.Second
	)

	script := newRenewScript(t)

	synctest.Test(t, func(t *testing.T) {
		stalled := func(ctx context.Context) valkey.ValkeyResult {
			select {
			case <-time.After(stall):
				return script.ok
			case <-ctx.Done():
				return script.timedOut
			}
		}
		guard, client := newScriptedWriterGuard(script, ttl, stalled, respond(script.ok))

		go guard.renewLoop(t.Context())

		time.Sleep(ttl/3 + stall)
		synctest.Wait()

		if err := guard.Err(); err != nil {
			t.Fatalf("Err() = %v, want nil while the lease outlived a %s Valkey stall", err, stall)
		}

		close(guard.stop)
		<-guard.Done()

		if got := client.calls.Load(); got != 2 {
			t.Fatalf("renew attempts = %d, want the stalled renewal and the queued tick", got)
		}
	})
}

func TestValkeyWriterGuardRenewDoesNotRetryWithoutDelayBudget(t *testing.T) {
	t.Parallel()

	const ttl = 30 * time.Second

	script := newRenewScript(t)

	synctest.Test(t, func(t *testing.T) {
		guard, client := newScriptedWriterGuard(script, ttl, func(context.Context) valkey.ValkeyResult {
			time.Sleep(ttl - ttl/writerGuardRenewRetryDivisor)

			return script.transient
		})

		if err := guard.renewNow(t.Context()); err == nil || !strings.Contains(err.Error(), "temporary valkey failure") {
			t.Fatalf("Renew() error = %v, want the Valkey error without retry", err)
		}

		if got := client.calls.Load(); got != 1 {
			t.Fatalf("renew attempts = %d, want 1 without retry delay budget", got)
		}
	})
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

func (g *ValkeyWriterGuard) renewNow(ctx context.Context) error {
	if err := g.renew(ctx); err != nil {
		g.recordLoss(err)

		return fmt.Errorf("renew valkey writer guard: %w", err)
	}

	return nil
}
