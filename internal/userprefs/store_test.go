package userprefs

import "testing"

func TestThreadRepliesEnabledDefaultsTrueWithoutStore(t *testing.T) {
	t.Parallel()

	var store *Store

	enabled, err := store.ThreadRepliesEnabled(t.Context(), "user-1")
	if err != nil || !enabled {
		t.Fatalf("ThreadRepliesEnabled() = %v, %v; want true, nil", enabled, err)
	}
}

func TestReadMethodsReturnDefaultsForBlankUser(t *testing.T) {
	t.Parallel()

	store := NewStore(nil)

	enabled, err := store.ThreadRepliesEnabled(t.Context(), " \t ")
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
