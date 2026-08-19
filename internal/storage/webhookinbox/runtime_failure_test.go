package webhookinbox

import (
	"errors"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v2/webhook"
)

func TestRuntimePanickedJobIsRetried(t *testing.T) {
	store := newFakeStore()

	store.claims = [][]Item{{{
		ID: 2, MessageID: "message:2", Message: webhook.Message{Msg: "panic", Room: testInboxRoom}, Attempts: 1, CreatedAt: time.Now(),
	}}}

	runtime, err := NewRuntime(t.Context(), store, &recordingHandler{panicNow: true}, testRuntimeConfig())
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })
	waitForStoreResult(t, store)
	store.mu.Lock()
	defer store.mu.Unlock()

	if len(store.retried) != 1 || len(store.succeeded) != 0 {
		t.Fatalf("retried=%d succeeded=%d, want 1/0", len(store.retried), len(store.succeeded))
	}
}

func TestRuntimeOldClaimIsMarkedStaleWithoutExecution(t *testing.T) {
	store := newFakeStore()

	store.claims = [][]Item{{{
		ID: 3, MessageID: "message:3", Message: webhook.Message{Msg: "old", Room: testInboxRoom}, Attempts: 1, CreatedAt: time.Now().Add(-time.Minute),
	}}}

	handler := &recordingHandler{called: make(chan *webhook.Message, 1)}

	runtime, err := NewRuntime(t.Context(), store, handler, testRuntimeConfig())
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })
	waitForStoreResult(t, store)

	select {
	case <-handler.called:
		t.Fatal("stale claimed item was executed")
	default:
	}

	store.mu.Lock()
	defer store.mu.Unlock()

	if len(store.stale) != 1 {
		t.Fatalf("stale = %d, want 1", len(store.stale))
	}
}

func TestRuntimeRejectsMissingDependencies(t *testing.T) {
	_, err := NewRuntime(t.Context(), nil, &recordingHandler{}, testRuntimeConfig())
	if err == nil {
		t.Fatal("NewRuntime(nil store) error = nil")
	}

	_, err = NewRuntime(t.Context(), newFakeStore(), nil, testRuntimeConfig())
	if err == nil {
		t.Fatal("NewRuntime(nil handler) error = nil")
	}

	store := newFakeStore()

	store.admitErr = errors.New("db unavailable")

	runtime, err := NewRuntime(t.Context(), store, &recordingHandler{}, testRuntimeConfig())
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	if err := runtime.AdmitMessage(t.Context(), &webhook.Message{}); !errors.Is(err, store.admitErr) {
		t.Fatalf("AdmitMessage() error = %v, want wrapped store error", err)
	}
}
