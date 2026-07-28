package runtimekit

import (
	"context"
	"errors"
	"testing"
	"time"
)

func TestWriterGuard_RenewPanic_bb0c9786(t *testing.T) {
	t.Parallel()

	guard := &ValkeyWriterGuard{
		key:   defaultWriterGuardKey,
		token: "owner-1",
		ttl:   30 * time.Millisecond,
		stop:  make(chan struct{}),
		done:  make(chan struct{}),
		lost:  make(chan struct{}),
	}

	guard.renewOwnedKey = func(context.Context) error {
		panic("renew panic")
	}

	go RecoverLogged(nil, "valkey_writer_guard_renew", func() {
		guard.renewLoop(t.Context())
	})

	select {
	case <-guard.Lost():
	case <-time.After(2 * time.Second):
		t.Fatal("renew panic did not mark the guard as lost; split-brain risk")
	}

	if err := guard.Err(); !errors.Is(err, ErrWriterGuardLost) {
		t.Fatalf("Err() = %v, want %v after renew panic", err, ErrWriterGuardLost)
	}

	select {
	case <-guard.Done():
	case <-time.After(2 * time.Second):
		t.Fatal("renew loop did not close done after panic")
	}
}
