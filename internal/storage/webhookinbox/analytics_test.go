package webhookinbox

import (
	"context"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v4/webhook"
	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

type analyticsRecorder struct{ observations chan analytics.Observation }

func (r analyticsRecorder) Record(_ context.Context, o analytics.Observation) { r.observations <- o }
func (analyticsRecorder) Prune(context.Context) error                         { return nil }

func TestAnalyticsWaitsForChildAndKeepsFailedProcessing(t *testing.T) {
	t.Parallel()

	store := newFakeStore()

	store.claims = [][]Item{{{ID: 4, MessageID: "private-message", Message: webhook.Message{Msg: "private body", Room: testInboxRoom}, Attempts: 1, CreatedAt: time.Now()}}}

	handler := &trackedChildHandler{started: make(chan struct{}), done: make(chan func(workerpool.JobOutcome), 1)}
	recorder := analyticsRecorder{observations: make(chan analytics.Observation, 2)}
	config := testRuntimeConfig()

	config.Analytics = recorder

	runtime, err := NewRuntime(t.Context(), store, handler, config)
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	finish := <-handler.done

	select {
	case <-recorder.observations:
		t.Fatal("recorded before child completion")
	default:
	}

	finish(JobOutcomeFailed)
	finish(workerpool.JobOutcomeSuccess)

	select {
	case o := <-recorder.observations:
		if o.Outcome != "failed" || o.Operation != "request" || o.Model != "webhook" || o.Duration <= 0 {
			t.Fatalf("observation=%+v", o)
		}
	case <-time.After(time.Second):
		t.Fatal("no analytics after child completion")
	}
}
