package session

import (
	"fmt"
	"testing"
)

func TestSessionLifecycleKeysExcludeBareTranscript(t *testing.T) {
	t.Parallel()

	sessionID := "sess-lifecycle"
	bare := fmt.Sprintf("chatbot:session:{%s}", sessionID)

	for _, key := range sessionLifecycleKeys(sessionID) {
		if key == bare {
			t.Fatalf("sessionLifecycleKeys includes retired bare transcript key %q", key)
		}
	}
}
