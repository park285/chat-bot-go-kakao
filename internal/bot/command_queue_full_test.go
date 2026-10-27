package bot

import (
	"bytes"
	"context"
	"log/slog"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v4/webhook"
	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

type rejectingTaskQueue struct {
	submits int
}

func (q *rejectingTaskQueue) TrySubmitResult(task workerpool.JobSpec) workerpool.ManagedSubmitResult {
	q.submits++

	if task.Finalize != nil {
		task.Finalize(context.Background(), workerpool.JobOutcomeRejected)
	}

	return workerpool.ManagedSubmitResult{FinalizerClaimed: task.Finalize != nil}
}

func (q *rejectingTaskQueue) CloseContext(context.Context) error { return nil }

func TestEnqueueCommandJobQueueFullLogsWarnAndCountsMetric(t *testing.T) {
	t.Parallel()

	var buf bytes.Buffer

	metrics := &stubMetrics{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{reply: testActionAnswer}, &stubReplier{}, allowGuard{}, metrics, Options{GenerationTimeout: time.Second, AsyncOptions: AsyncOptions{}})

	svc.logger = slog.New(slog.NewJSONHandler(&buf, nil))
	svc.inlineCommandJobs = false
	svc.commandPool = &rejectingTaskQueue{}

	meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}

	ok := enqueueCommandJob(t.Context(), svc, string(parse.CommandAsk), meta, nil, func(context.Context, *types.MessageContext) {})
	if ok {
		t.Fatal("enqueueCommandJob() = true, want false")
	}

	entries := logEntries(t, &buf)
	if len(entries) != 1 {
		t.Fatalf("log entries = %#v, want single command_queue_full entry", entries)
	}

	entry := entries[0]
	if entry["msg"] != "command_queue_full" {
		t.Fatalf("msg = %#v, want command_queue_full", entry["msg"])
	}

	if entry["level"] != "WARN" {
		t.Fatalf("level = %#v, want WARN", entry["level"])
	}

	if entry["command_kind"] != string(parse.CommandAsk) {
		t.Fatalf("command_kind = %#v, want ask", entry["command_kind"])
	}

	if entry["room"] != captureTestRoomID {
		t.Fatalf("room = %#v, want %q", entry["room"], captureTestRoomID)
	}

	if entry["user_id"] != privacylog.Ref(captureTestUserID) {
		t.Fatalf("user_id = %#v, want hashed %q", entry["user_id"], captureTestUserID)
	}

	if metrics.commandQueueFull != 1 {
		t.Fatalf("commandQueueFull = %d, want 1", metrics.commandQueueFull)
	}
}

func TestHandleAskCommandQueueFullRepliesQueueFullAndSkipsAskAccepted(t *testing.T) {
	t.Parallel()

	metrics := &stubMetrics{}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{reply: testActionAnswer}, replier, allowGuard{}, metrics, Options{GenerationTimeout: time.Second, AsyncOptions: AsyncOptions{}})

	svc.inlineCommandJobs = false
	svc.commandPool = &rejectingTaskQueue{}

	incoming := incomingMessageFromIris(&webhook.Message{
		Msg:  "!질문 안녕",
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{UserID: captureTestUserID},
	})
	svc.HandleIncoming(t.Context(), &incoming)

	if len(replier.messages) != 1 || replier.messages[0] != "queue_full" {
		t.Fatalf("replies = %#v, want [queue_full]", replier.messages)
	}

	if metrics.askAccepted != 0 {
		t.Fatalf("askAccepted = %d, want 0 on queue full", metrics.askAccepted)
	}

	if metrics.commandQueueFull != 1 {
		t.Fatalf("commandQueueFull = %d, want 1", metrics.commandQueueFull)
	}
}

func TestHandleAskCommandObservesAskAcceptedAfterEnqueueSuccess(t *testing.T) {
	t.Parallel()

	metrics := &stubMetrics{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{reply: testActionAnswer}, &stubReplier{}, allowGuard{}, metrics, Options{GenerationTimeout: time.Second, AsyncOptions: AsyncOptions{}})

	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  "!질문 안녕",
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{UserID: captureTestUserID},
	})

	if metrics.askAccepted != 1 {
		t.Fatalf("askAccepted = %d, want 1 after successful enqueue", metrics.askAccepted)
	}

	if metrics.commandQueueFull != 0 {
		t.Fatalf("commandQueueFull = %d, want 0", metrics.commandQueueFull)
	}
}
