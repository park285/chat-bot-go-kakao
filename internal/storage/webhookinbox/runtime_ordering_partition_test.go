package webhookinbox

import (
	"context"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v5/webhook"
)

type partitionBlockingHandler struct {
	started  chan string
	releases map[string]<-chan struct{}
}

func (h *partitionBlockingHandler) HandleMessage(ctx context.Context, message *webhook.Message) {
	messageID := ""

	if message != nil && message.JSON != nil {
		messageID = message.JSON.MessageID
	}

	h.started <- messageID

	if release := h.releases[messageID]; release != nil {
		select {
		case <-release:
		case <-ctx.Done():
		}
	}
}

func TestRuntimeStartsIndependentExecutionPartitionsBeforeBlockedJobCompletes(t *testing.T) {
	for _, test := range []struct {
		name       string
		firstUser  string
		firstLane  string
		secondUser string
		secondLane string
	}{
		{name: "cross user standard", firstUser: partitionTestUserA, firstLane: partitionTestStandardLane, secondUser: partitionTestUserB, secondLane: partitionTestStandardLane},
		{name: "same user cross lane", firstUser: partitionTestUserA, firstLane: partitionTestStandardLane, secondUser: partitionTestUserA, secondLane: partitionTestDrawLane},
	} {
		t.Run(test.name, func(t *testing.T) {
			repo, _ := newTestRepository(t, WithOrderingPartitionKeyResolver(testExecutionOrderingPartition))
			admitPartitionMessage(t, repo, "first", test.firstUser, test.firstLane)
			admitPartitionMessage(t, repo, "second", test.secondUser, test.secondLane)

			releaseFirst := make(chan struct{})
			handler := &partitionBlockingHandler{
				started: make(chan string, 2),
				releases: map[string]<-chan struct{}{
					"first": releaseFirst,
				},
			}

			runtime, err := NewRuntime(t.Context(), repo, handler, partitionRuntimeConfig())
			if err != nil {
				t.Fatalf("NewRuntime() error = %v", err)
			}

			t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

			started := map[string]bool{
				awaitPartitionHandlerStart(t, handler.started): true,
				awaitPartitionHandlerStart(t, handler.started): true,
			}

			if !started["first"] || !started["second"] {
				t.Fatalf("started jobs = %#v, want first and second before first release", started)
			}

			close(releaseFirst)
		})
	}
}

func TestRuntimeDoesNotStartLaterSameLaneJobBeforeFirstCompletes(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t, WithOrderingPartitionKeyResolver(testExecutionOrderingPartition))
	admitPartitionMessage(t, repo, "first", partitionTestUserA, partitionTestStandardLane)
	admitPartitionMessage(t, repo, "second", partitionTestUserA, partitionTestStandardLane)

	releaseFirst := make(chan struct{})
	handler := &partitionBlockingHandler{
		started: make(chan string, 2),
		releases: map[string]<-chan struct{}{
			"first": releaseFirst,
		},
	}

	runtime, err := NewRuntime(t.Context(), repo, handler, partitionRuntimeConfig())
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	if got := awaitPartitionHandlerStart(t, handler.started); got != "first" {
		t.Fatalf("first started job = %q, want first", got)
	}

	var secondStatus string

	if err := db.QueryRow(t.Context(), `SELECT status FROM iris_webhook_inbox WHERE message_id = 'message:second'`).Scan(&secondStatus); err != nil {
		t.Fatalf("query second row status: %v", err)
	}

	if secondStatus != testInboxStatusPending {
		t.Fatalf("second row status = %q while first blocked, want pending", secondStatus)
	}

	select {
	case got := <-handler.started:
		t.Fatalf("same-lane job %q started before first completed", got)
	default:
	}

	close(releaseFirst)

	if got := awaitPartitionHandlerStart(t, handler.started); got != "second" {
		t.Fatalf("next started job = %q, want second", got)
	}
}

func partitionRuntimeConfig() RuntimeConfig {
	config := testRuntimeConfig()

	config.Workers = 2
	config.QueueSize = 4
	config.ClaimBatchSize = 4
	config.JobTimeout = 2 * time.Second
	config.MaxQueueAge = 2 * time.Second
	config.ProcessingLease = 10 * time.Second

	return config
}

func awaitPartitionHandlerStart(t *testing.T, started <-chan string) string {
	t.Helper()

	select {
	case messageID := <-started:
		return messageID
	case <-time.After(2 * time.Second):
		t.Fatal("timed out waiting for partition handler start")

		return ""
	}
}
