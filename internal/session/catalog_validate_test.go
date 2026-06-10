package session

import (
	"errors"
	"testing"
	"time"
)

func TestCatalogSessionIDBoundaryRejectsNonULID(t *testing.T) {
	t.Parallel()

	catalog := NewValkeySessionCatalog(nil, time.Minute)
	ctx := t.Context()

	cases := map[string]func(sessionID string) error{
		"pin":   func(id string) error { return catalog.PinSession(ctx, id) },
		"unpin": func(id string) error { return catalog.UnpinSession(ctx, id) },
		"delete": func(id string) error {
			return catalog.DeleteSession(ctx, "room", "user", id)
		},
		"set_active": func(id string) error {
			return catalog.SetActiveSession(ctx, "room", "user", id)
		},
	}

	for name, call := range cases {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			for _, badID := range []string{"", "   ", "  not-a-ulid  ", "session-1"} {
				if err := call(badID); !errors.Is(err, errInvalidSessionID) {
					t.Fatalf("%s(%q) error = %v, want errInvalidSessionID", name, badID, err)
				}
			}
		})
	}
}

func TestCatalogSessionIDBoundaryAcceptsULID(t *testing.T) {
	t.Parallel()

	catalog := NewValkeySessionCatalog(nil, time.Minute)
	sessionID := mustNewSessionID(t)

	// ULID는 가드를 통과해 client 부재 단계까지 도달해야 한다.
	if err := catalog.PinSession(t.Context(), sessionID); !errors.Is(err, errCatalogUnavailable) {
		t.Fatalf("PinSession(ULID) error = %v, want errCatalogUnavailable", err)
	}

	if err := catalog.SetActiveSession(t.Context(), "room", "user", sessionID); !errors.Is(err, errCatalogUnavailable) {
		t.Fatalf("SetActiveSession(ULID) error = %v, want errCatalogUnavailable", err)
	}
}
