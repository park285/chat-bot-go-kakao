package userlock

import (
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"
)

type valkeyLockerHarness struct {
	locker *ValkeyLocker
	client valkey.Client
}

func newValkeyLockerHarness(t *testing.T) valkeyLockerHarness {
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

	return valkeyLockerHarness{
		locker: NewValkeyLocker(client),
		client: client,
	}
}

func TestValkeyLocker_AcquireRelease(t *testing.T) {
	t.Parallel()

	h := newValkeyLockerHarness(t)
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

func TestValkeyLocker_ForeignReleaseDoesNotDelete(t *testing.T) {
	t.Parallel()

	h := newValkeyLockerHarness(t)
	key := "bot:lock:ask:room-1:thread-1:user-1"

	handle, ok, err := h.locker.Acquire(t.Context(), key, time.Minute)
	if err != nil {
		t.Fatalf("Acquire() error = %v", err)
	}

	if !ok || handle == nil {
		t.Fatal("Acquire() should succeed")
	}

	foreign := &valkeyHandle{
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

func TestValkeyLocker_SecondAcquireFailsUntilRelease(t *testing.T) {
	t.Parallel()

	h := newValkeyLockerHarness(t)
	key := "bot:lock:draw:room-1:thread-1:user-1"

	if strings.TrimSpace(key) == "" {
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

func TestValkeyLocker_AcquireRejectsEmptyKey(t *testing.T) {
	t.Parallel()

	h := newValkeyLockerHarness(t)

	handle, ok, err := h.locker.Acquire(t.Context(), "", time.Minute)
	if !errors.Is(err, ErrKeyUnavailable) {
		t.Fatalf("Acquire() error = %v, want %v", err, ErrKeyUnavailable)
	}

	if ok {
		t.Fatal("Acquire() ok = true, want false")
	}

	if handle != nil {
		t.Fatalf("Acquire() handle = %#v, want nil", handle)
	}
}

func TestValkeyLocker_AcquireRejectsNilBackend(t *testing.T) {
	t.Parallel()

	locker := NewValkeyLocker(nil)

	handle, ok, err := locker.Acquire(t.Context(), "bot:lock:ask:room-1:thread-1:user-1", time.Minute)
	if !errors.Is(err, ErrBackendUnavailable) {
		t.Fatalf("Acquire() error = %v, want %v", err, ErrBackendUnavailable)
	}

	if ok {
		t.Fatal("Acquire() ok = true, want false")
	}

	if handle != nil {
		t.Fatalf("Acquire() handle = %#v, want nil", handle)
	}
}
