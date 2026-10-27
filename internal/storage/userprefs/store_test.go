package userprefs

import (
	"context"
	"testing"
)

func threadRepliesOf(ctx context.Context, store *Store, userID string) (bool, error) {
	prefs, err := store.Preferences(ctx, userID)

	return prefs.ThreadRepliesEnabled, err
}

func personaIDOf(ctx context.Context, store *Store, userID string) (string, error) {
	prefs, err := store.Preferences(ctx, userID)

	return prefs.PersonaID, err
}

func TestThreadRepliesEnabledDefaultsTrueWithoutStore(t *testing.T) {
	t.Parallel()

	var store *Store

	enabled, err := threadRepliesOf(t.Context(), store, "user-1")
	if err != nil || !enabled {
		t.Fatalf("ThreadRepliesEnabled() = %v, %v; want true, nil", enabled, err)
	}
}

func TestReadMethodsReturnDefaultsForBlankUser(t *testing.T) {
	t.Parallel()

	store := NewStore(nil)

	enabled, err := threadRepliesOf(t.Context(), store, " \t ")
	if err != nil || !enabled {
		t.Fatalf("ThreadRepliesEnabled(blank) = %v, %v; want true, nil", enabled, err)
	}
}

func TestWriteMethodsRejectUnavailableStore(t *testing.T) {
	t.Parallel()

	var store *Store

	if err := store.SetThreadRepliesEnabled(t.Context(), "user-1", false); err == nil {
		t.Fatal("SetThreadRepliesEnabled() error = nil with unavailable store")
	}
}

func TestPersonaIDFailsOpenWithoutUsableStore(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name   string
		store  *Store
		userID string
	}{
		{name: "nil store", store: nil, userID: "user-1"},
		{name: "nil pool", store: NewStore(nil), userID: "user-1"},
		{name: "blank user id", store: NewStore(nil), userID: " \t "},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			personaID, err := personaIDOf(t.Context(), tc.store, tc.userID)
			if err != nil {
				t.Fatalf("PersonaID() error = %v, want nil", err)
			}

			if personaID != "" {
				t.Fatalf("PersonaID() = %q, want empty default", personaID)
			}
		})
	}
}

func TestSetPersonaIDRejectsUnavailableStore(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name      string
		store     *Store
		personaID string
	}{
		{name: "nil store", store: nil, personaID: personaSosuke},
		{name: "nil pool", store: NewStore(nil), personaID: personaSosuke},
		{name: "nil pool with default persona", store: NewStore(nil), personaID: ""},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			if err := tc.store.SetPersonaID(t.Context(), "user-1", tc.personaID); err == nil {
				t.Fatal("SetPersonaID() error = nil with unavailable store")
			}
		})
	}
}
