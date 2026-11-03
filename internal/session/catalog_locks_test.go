package session

import (
	"context"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

func TestCatalogSessionMutationsShareMemoryV2SessionLocker(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name string
		run  func(context.Context, *ValkeySessionCatalog, string) error
	}{
		{
			name: "delete",
			run: func(ctx context.Context, catalog *ValkeySessionCatalog, sessionID string) error {
				return catalog.DeleteSession(ctx, "room", "user", sessionID)
			},
		},
		{
			name: "pin",
			run: func(ctx context.Context, catalog *ValkeySessionCatalog, sessionID string) error {
				return catalog.PinSession(ctx, sessionID)
			},
		},
		{
			name: "unpin",
			run: func(ctx context.Context, catalog *ValkeySessionCatalog, sessionID string) error {
				return catalog.UnpinSession(ctx, sessionID)
			},
		},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			catalog, _, client := newTestCatalog(t)
			ctx := t.Context()
			sessionID := mustNewSessionID(t)
			seedManagedSessionBundle(ctx, t, client, sessionID, 30)

			locker := memoryv2.DefaultSessionLocker()
			locker.Lock(sessionID)

			locked := true

			defer func() {
				if locked {
					locker.Unlock(sessionID)
				}
			}()

			done := make(chan error, 1)

			go func() {
				done <- tc.run(ctx, catalog, sessionID)
			}()

			select {
			case err := <-done:
				t.Fatalf("%s completed while memoryv2 session lock is held: %v", tc.name, err)
			case <-time.After(50 * time.Millisecond):
			}

			locker.Unlock(sessionID)

			locked = false

			select {
			case err := <-done:
				if err != nil {
					t.Fatalf("%s mutation error = %v", tc.name, err)
				}
			case <-time.After(time.Second):
				t.Fatalf("%s mutation did not complete after memoryv2 session lock release", tc.name)
			}
		})
	}
}
