package userlock

import (
	"errors"
	"testing"
	"testing/synctest"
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

func TestInMemoryLocker_AcquireExpiresHeldLockAfterTTL(t *testing.T) {
	t.Parallel()
	synctest.Test(t, func(t *testing.T) {
		locker := NewInMemoryLocker()

		const key = "bot:lock:ask:room-1:thread-1:user-1"

		handle, ok, err := locker.Acquire(t.Context(), key, time.Millisecond)
		if err != nil {
			t.Fatalf("first Acquire() error = %v", err)
		}

		if !ok {
			t.Fatal("first Acquire() ok = false, want true")
		}

		t.Cleanup(func() {
			if handle == nil {
				return
			}

			if releaseErr := handle.Release(t.Context()); releaseErr != nil {
				t.Errorf("Release() error = %v", releaseErr)
			}
		})

		synctest.Sleep(time.Millisecond - time.Nanosecond)

		if _, acquired, acquireErr := locker.Acquire(t.Context(), key, time.Minute); acquireErr != nil || acquired {
			t.Fatalf("Acquire() before TTL = %v, %v, want false, nil", acquired, acquireErr)
		}

		synctest.Sleep(time.Nanosecond)

		second, ok, err := locker.Acquire(t.Context(), key, time.Minute)
		if err != nil {
			t.Fatalf("second Acquire() error = %v", err)
		}

		if !ok {
			t.Fatal("second Acquire() ok = false, want true after TTL expiry")
		}

		if second == nil {
			t.Fatal("second Acquire() handle = nil, want handle")
		}

		if err := second.Release(t.Context()); err != nil {
			t.Fatalf("second Release() error = %v", err)
		}
	})
}

func TestInMemoryLocker_ExpiredHandleReleaseDoesNotDeleteRenewedLock(t *testing.T) {
	t.Parallel()
	synctest.Test(t, func(t *testing.T) {
		locker := NewInMemoryLocker()

		const key = "bot:lock:ask:room-1:thread-1:user-1"

		expired, ok, err := locker.Acquire(t.Context(), key, time.Millisecond)
		if err != nil {
			t.Fatalf("first Acquire() error = %v", err)
		}

		if !ok || expired == nil {
			t.Fatal("first Acquire() should return a held lock")
		}

		synctest.Sleep(5 * time.Millisecond)

		renewed, ok, err := locker.Acquire(t.Context(), key, time.Minute)
		if err != nil {
			t.Fatalf("second Acquire() error = %v", err)
		}

		if !ok || renewed == nil {
			t.Fatal("second Acquire() should renew expired lock")
		}

		t.Cleanup(func() {
			if err := renewed.Release(t.Context()); err != nil {
				t.Errorf("Release() error = %v", err)
			}
		})

		if err := expired.Release(t.Context()); err != nil {
			t.Fatalf("expired Release() error = %v", err)
		}

		if _, ok, err := locker.Acquire(t.Context(), key, time.Minute); err != nil {
			t.Fatalf("third Acquire() error = %v", err)
		} else if ok {
			t.Fatal("third Acquire() ok = true, want false while renewed lock is still held")
		}
	})
}
