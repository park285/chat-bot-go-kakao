package userlock

import (
	"errors"
	"testing"
	"time"
)

func TestInMemoryLocker_AcquireRejectsEmptyKey(t *testing.T) {
	t.Parallel()

	locker := NewInMemoryLocker()

	handle, ok, err := locker.Acquire(t.Context(), "", time.Minute)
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

func TestInMemoryLocker_AcquireRejectsNilBackend(t *testing.T) {
	t.Parallel()

	var locker *InMemoryLocker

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
