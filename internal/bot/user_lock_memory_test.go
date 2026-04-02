package bot

import (
	"errors"
	"testing"
	"time"
)

func TestInMemoryUserLocker_AcquireRejectsEmptyKey(t *testing.T) {
	t.Parallel()

	locker := newInMemoryUserLocker()

	handle, ok, err := locker.Acquire(t.Context(), "", time.Minute)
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

func TestInMemoryUserLocker_AcquireRejectsNilBackend(t *testing.T) {
	t.Parallel()

	var locker *inMemoryUserLocker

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
