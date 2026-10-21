package webhookinbox

import (
	"testing"
	"time"

	"github.com/park285/iris-client-go/v3/webhook"
)

func TestRuntimePropagatesExactClaimedCanonicalMessageID(t *testing.T) {
	t.Parallel()

	store := newFakeStore()

	store.claims = [][]Item{{{
		ID:        41,
		MessageID: "source-room:room-1:7:99",
		Message:   webhook.Message{Room: "different-payload-room", JSON: &webhook.MessageJSON{MessageID: "different-payload-id"}},
		Attempts:  1,
		CreatedAt: time.Now(),
	}}}

	handler := &recordingHandler{identity: make(chan string, 1)}

	runtime, err := NewRuntime(t.Context(), store, handler, testRuntimeConfig())
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	select {
	case got := <-handler.identity:
		if got != "source-room:room-1:7:99" {
			t.Fatalf("CanonicalMessageID() = %q, want exact Item.MessageID", got)
		}
	case <-time.After(time.Second):
		t.Fatal("timed out waiting for canonical message identity")
	}
}
