package webhookinbox

import (
	"context"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v3/webhook"
	"github.com/park285/shared-go/v2/pkg/workerpool"
	"go.opentelemetry.io/otel"
	sdktrace "go.opentelemetry.io/otel/sdk/trace"
	"go.opentelemetry.io/otel/sdk/trace/tracetest"
)

func TestRuntimeProcessSpanEndsAfterManagedChildAndFinalize(t *testing.T) {
	recorder := tracetest.NewSpanRecorder()
	provider := sdktrace.NewTracerProvider(
		sdktrace.WithSampler(sdktrace.AlwaysSample()),
		sdktrace.WithSpanProcessor(recorder),
	)

	previous := otel.GetTracerProvider()

	otel.SetTracerProvider(provider)

	t.Cleanup(func() {
		otel.SetTracerProvider(previous)

		if err := provider.Shutdown(context.WithoutCancel(t.Context())); err != nil {
			t.Errorf("Shutdown() error = %v", err)
		}
	})

	store := newFakeStore()

	store.claims = [][]Item{{{
		ID:        41,
		MessageID: "message:41",
		Message:   webhook.Message{Msg: "async span", Room: testInboxRoom},
		Attempts:  1,
		CreatedAt: time.Now(),
	}}}

	handler := &trackedChildHandler{
		started: make(chan struct{}),
		done:    make(chan func(workerpool.JobOutcome), 1),
	}

	runtime, err := NewRuntime(t.Context(), store, handler, testRuntimeConfig())
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	select {
	case <-handler.started:
	case <-time.After(time.Second):
		t.Fatal("timed out waiting for managed child")
	}

	select {
	case <-store.resultReady:
		t.Fatal("inbox finalized before managed child")
	case <-time.After(20 * time.Millisecond):
	}

	if got := len(recorder.Ended()); got != 0 {
		t.Fatalf("ended process spans before child completion = %d, want 0", got)
	}

	finish := <-handler.done
	finish(workerpool.JobOutcomeSuccess)
	waitForStoreResult(t, store)

	deadline := time.Now().Add(time.Second)

	for len(recorder.Ended()) != 1 {
		if time.Now().After(deadline) {
			t.Fatalf("ended process spans = %d, want 1 after durable finalize", len(recorder.Ended()))
		}

		time.Sleep(time.Millisecond)
	}
}
