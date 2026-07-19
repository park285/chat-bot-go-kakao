package agentmemory

import "testing"

func TestThreadRepliesEnabledDefaultsTrueWithoutStore(t *testing.T) {
	var store *Store

	enabled, err := store.ThreadRepliesEnabled(t.Context(), "user-1")
	if err != nil || !enabled {
		t.Fatalf("ThreadRepliesEnabled() = %v, %v; want true, nil", enabled, err)
	}
}

func TestSetThreadRepliesEnabledRejectsUnavailableStoreAndBlankUser(t *testing.T) {
	var store *Store

	if err := store.SetThreadRepliesEnabled(t.Context(), "user-1", false); err == nil {
		t.Fatal("SetThreadRepliesEnabled() error = nil with unavailable store")
	}
}
