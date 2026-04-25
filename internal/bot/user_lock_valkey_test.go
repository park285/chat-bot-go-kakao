package bot

import (
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"
)

type valkeyUserLockerHarness struct {
	locker *ValkeyUserLocker
	client valkey.Client
}

func newValkeyUserLockerHarness(t *testing.T) valkeyUserLockerHarness {
	t.Helper()

	server := miniredis.RunT(t)

	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	t.Cleanup(func() {
		client.Close()
		server.Close()
	})

	return valkeyUserLockerHarness{
		locker: NewValkeyUserLocker(client),
		client: client,
	}
}

func TestValkeyUserLocker_AcquireRelease(t *testing.T) {
	t.Parallel()

	h := newValkeyUserLockerHarness(t)
	key := "bot:lock:ask:room-1:thread-1:user-1"

	handle, ok, err := h.locker.Acquire(t.Context(), key, time.Minute)
	if err != nil {
		t.Fatalf("Acquire() error = %v", err)
	}

	if !ok || handle == nil {
		t.Fatalf("Acquire() = (%#v, %v), want non-nil handle and ok=true", handle, ok)
	}

	if releaseErr := handle.Release(t.Context()); releaseErr != nil {
		t.Fatalf("Release() error = %v", releaseErr)
	}

	second, ok, err := h.locker.Acquire(t.Context(), key, time.Minute)
	if err != nil {
		t.Fatalf("Acquire() after release error = %v", err)
	}

	if !ok || second == nil {
		t.Fatal("second Acquire() should succeed after release")
	}
}

func TestValkeyUserLocker_ForeignReleaseDoesNotDelete(t *testing.T) {
	t.Parallel()

	h := newValkeyUserLockerHarness(t)
	key := "bot:lock:ask:room-1:thread-1:user-1"

	handle, ok, err := h.locker.Acquire(t.Context(), key, time.Minute)
	if err != nil {
		t.Fatalf("Acquire() error = %v", err)
	}

	if !ok || handle == nil {
		t.Fatal("Acquire() should succeed")
	}

	foreign := &valkeyUserLockHandle{
		client: h.client,
		key:    key,
		token:  "foreign-token",
	}
	if err := foreign.Release(t.Context()); err != nil {
		t.Fatalf("foreign Release() error = %v", err)
	}

	if _, ok, err := h.locker.Acquire(t.Context(), key, time.Minute); err != nil {
		t.Fatalf("Acquire() after foreign release error = %v", err)
	} else if ok {
		t.Fatal("lock should still be held after foreign release")
	}

	if releaseErr := handle.Release(t.Context()); releaseErr != nil {
		t.Fatalf("Release() error = %v", releaseErr)
	}

	if _, ok, err := h.locker.Acquire(t.Context(), key, time.Minute); err != nil {
		t.Fatalf("Acquire() after owner release error = %v", err)
	} else if !ok {
		t.Fatal("lock should be acquirable after owner release")
	}
}

func TestValkeyUserLocker_SecondAcquireFailsUntilRelease(t *testing.T) {
	t.Parallel()

	h := newValkeyUserLockerHarness(t)
	key := userLockKey(&messageContext{roomID: "room-1", threadID: "thread-1", userID: "user-1"}, userLockScopeDraw)

	if key == "" {
		t.Fatal("draw lock key is empty")
	}

	handle, ok, err := h.locker.Acquire(t.Context(), key, time.Minute)
	if err != nil {
		t.Fatalf("Acquire() error = %v", err)
	}

	if !ok || handle == nil {
		t.Fatal("first Acquire() should succeed")
	}

	if _, ok, err := h.locker.Acquire(t.Context(), key, time.Minute); err != nil {
		t.Fatalf("second Acquire() error = %v", err)
	} else if ok {
		t.Fatal("second Acquire() should fail while lock is held")
	}

	if releaseErr := handle.Release(t.Context()); releaseErr != nil {
		t.Fatalf("Release() error = %v", releaseErr)
	}
}

func TestValkeyUserLocker_AcquireRejectsEmptyKey(t *testing.T) {
	t.Parallel()

	h := newValkeyUserLockerHarness(t)

	handle, ok, err := h.locker.Acquire(t.Context(), "", time.Minute)
	if !errors.Is(err, ErrUserLockKeyUnavailable) {
		t.Fatalf("Acquire() error = %v, want %v", err, ErrUserLockKeyUnavailable)
	}

	if ok {
		t.Fatal("Acquire() ok = true, want false")
	}

	if handle != nil {
		t.Fatalf("Acquire() handle = %#v, want nil", handle)
	}
}

func TestValkeyUserLocker_AcquireRejectsNilBackend(t *testing.T) {
	t.Parallel()

	locker := NewValkeyUserLocker(nil)

	handle, ok, err := locker.Acquire(t.Context(), "bot:lock:ask:room-1:thread-1:user-1", time.Minute)
	if !errors.Is(err, ErrUserLockBackendUnavailable) {
		t.Fatalf("Acquire() error = %v, want %v", err, ErrUserLockBackendUnavailable)
	}

	if ok {
		t.Fatal("Acquire() ok = true, want false")
	}

	if handle != nil {
		t.Fatalf("Acquire() handle = %#v, want nil", handle)
	}
}

func TestUserLockKey_ScopeAndEscaping(t *testing.T) {
	t.Parallel()

	drawA := userLockKey(&messageContext{roomID: "room:1", threadID: "thread/1", userID: "user 1"}, userLockScopeDraw)

	drawB := userLockKey(&messageContext{roomID: "room:2", threadID: "thread/2", userID: "user 1"}, userLockScopeDraw)
	if drawA == drawB {
		t.Fatalf("draw keys should differ by room/thread: %q vs %q", drawA, drawB)
	}

	askA := userLockKey(&messageContext{roomID: "room:1", threadID: "thread/1", userID: "user 1"}, userLockScopeAsk)

	askB := userLockKey(&messageContext{roomID: "room:1", threadID: "thread/2", userID: "user 1"}, userLockScopeAsk)
	if askA == askB {
		t.Fatalf("ask keys should differ by thread: %q vs %q", askA, askB)
	}

	for _, got := range []string{drawA, askA} {
		for _, raw := range []string{"room:1", "thread/1", "user 1"} {
			if strings.Contains(got, raw) {
				t.Fatalf("key = %q, contains raw segment %q", got, raw)
			}
		}
	}
}
