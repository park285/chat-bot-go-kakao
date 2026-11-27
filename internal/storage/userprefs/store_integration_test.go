package userprefs

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestPreferencesPersistAfterLongTermMemoryRemovalIntegration(t *testing.T) {
	store := NewStore(statedbtest.Open(t))

	enabled, err := threadRepliesOf(t.Context(), store, "user-1")
	if err != nil || !enabled {
		t.Fatalf("default thread preference = %v, %v; want true, nil", enabled, err)
	}

	if setErr := store.SetThreadRepliesEnabled(t.Context(), "user-1", false); setErr != nil {
		t.Fatalf("SetThreadRepliesEnabled() error = %v", setErr)
	}

	enabled, err = threadRepliesOf(t.Context(), store, "user-1")
	if err != nil || enabled {
		t.Fatalf("stored thread preference = %v, %v; want false, nil", enabled, err)
	}
}
