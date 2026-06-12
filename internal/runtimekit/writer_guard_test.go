package runtimekit

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"
)

func TestValkeyWriterGuardAcquireFailsWhenHeld(t *testing.T) {
	t.Parallel()

	client, cleanup := newWriterGuardTestClient(t)
	defer cleanup()

	guard, err := AcquireValkeyWriterGuard(t.Context(), client, "chatbot:writer-guard:test", "owner-1", time.Minute)
	if err != nil {
		t.Fatalf("AcquireValkeyWriterGuard(first) error = %v", err)
	}

	defer func() { _ = guard.Close() }()

	if _, err := AcquireValkeyWriterGuard(t.Context(), client, "chatbot:writer-guard:test", "owner-2", time.Minute); !errors.Is(err, ErrWriterGuardHeld) {
		t.Fatalf("AcquireValkeyWriterGuard(second) error = %v, want %v", err, ErrWriterGuardHeld)
	}
}

func TestValkeyWriterGuardCloseReleasesOwnedKey(t *testing.T) {
	t.Parallel()

	client, cleanup := newWriterGuardTestClient(t)
	defer cleanup()

	key := "chatbot:writer-guard:test"

	guard, err := AcquireValkeyWriterGuard(t.Context(), client, key, "owner-1", time.Minute)
	if err != nil {
		t.Fatalf("AcquireValkeyWriterGuard() error = %v", err)
	}

	if err := guard.Close(); err != nil {
		t.Fatalf("Close() error = %v", err)
	}

	if exists, err := client.Do(t.Context(), client.B().Exists().Key(key).Build()).AsInt64(); err != nil {
		t.Fatalf("Exists(%q) error = %v", key, err)
	} else if exists != 0 {
		t.Fatalf("Exists(%q) = %d, want 0 after Close", key, exists)
	}
}

func TestValkeyWriterGuardRenewExtendsTTL(t *testing.T) {
	t.Parallel()

	client, cleanup := newWriterGuardTestClient(t)
	defer cleanup()

	key := "chatbot:writer-guard:test"

	guard, err := AcquireValkeyWriterGuard(t.Context(), client, key, "owner-1", time.Second)
	if err != nil {
		t.Fatalf("AcquireValkeyWriterGuard() error = %v", err)
	}

	defer func() { _ = guard.Close() }()

	if renewErr := guard.Renew(t.Context()); renewErr != nil {
		t.Fatalf("Renew() error = %v", renewErr)
	}

	ttl, err := client.Do(t.Context(), client.B().Ttl().Key(key).Build()).AsInt64()
	if err != nil {
		t.Fatalf("TTL(%q) error = %v", key, err)
	}

	if ttl <= 0 {
		t.Fatalf("TTL(%q) = %d, want positive ttl after renew", key, ttl)
	}
}

func TestValkeyWriterGuardRecordsRenewLoss(t *testing.T) {
	t.Parallel()

	client, cleanup := newWriterGuardTestClient(t)
	defer cleanup()

	key := "chatbot:writer-guard:test"

	guard, err := AcquireValkeyWriterGuard(t.Context(), client, key, "owner-1", time.Minute)
	if err != nil {
		t.Fatalf("AcquireValkeyWriterGuard() error = %v", err)
	}

	defer func() { _ = guard.Close() }()

	if err := client.Do(t.Context(), client.B().Set().Key(key).Value("owner-2").Build()).Error(); err != nil {
		t.Fatalf("Set(%q) error = %v", key, err)
	}

	if err := guard.Renew(t.Context()); !errors.Is(err, ErrWriterGuardLost) {
		t.Fatalf("Renew() error = %v, want %v", err, ErrWriterGuardLost)
	}

	if err := guard.Err(); !errors.Is(err, ErrWriterGuardLost) {
		t.Fatalf("Err() = %v, want %v", err, ErrWriterGuardLost)
	}

	select {
	case <-guard.Lost():
	case <-time.After(time.Second):
		t.Fatal("Lost channel did not close after renew loss")
	}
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

	server := miniredis.RunT(t)

	client, err := valkey.NewClient(valkey.ClientOption{InitAddress: []string{server.Addr()}, DisableCache: true})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	return client, func() {
		client.Close()
		server.Close()
	}
}
