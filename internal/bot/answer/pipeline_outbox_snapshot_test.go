package answer

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

const (
	exactStagedReplyText   = "exact reply"
	exactStagedStorageText = "exact storage"
)

//nolint:wsl_v5 // 재시도의 현재 context와 영속 snapshot을 의도적으로 다르게 구성한다.
func TestRunPipeline_StagedRetryUsesOriginalSessionAndMemorySnapshot(t *testing.T) {
	t.Parallel()
	staged := StagedReply{
		CanonicalMessageID: "message:snapshot-retry", ReplyText: exactStagedReplyText, StorageText: exactStagedStorageText, UserID: "user-original", RoomID: "room-original",
		ActiveSessionID: "session-original", SessionThreadID: "session-thread-original",
		CaptureThreadID: "capture-thread-original", MemoryEnabled: true,
		Model: "model-original", Persisted: true, Delivered: true,
	}
	runtime := &stubRuntime{stagedReply: staged, stagedReplyFound: true}
	sessions := &stubSessionStore{}
	idempotentSessions := &recordingIdempotentSessionStore{stubSessionStore: sessions}
	metadata := &stubMetadataRepo{}
	capture := &stubMemoryCapture{}
	ctrl := Controller{Deps: Deps{
		Runtime: runtime, Sessions: idempotentSessions, MetadataRepo: metadata, MemoryCapture: capture,
		Memory: &stubMemoryClient{}, Guard: &stubGuard{}, Metrics: &stubMetrics{}, Logger: testLogger(),
	}}
	meta := testMetaManaged("session-newly-active")
	meta.RoomID = "room-retry"
	meta.UserID = "user-retry"
	meta.ActiveThreadID = "capture-thread-retry"
	meta.MemoryEnabled = false

	ctrl.runPipeline(t.Context(), meta, "original prompt", parse.CommandAsk, time.Second,
		func(context.Context, []cliproxy.Message) (cliproxy.CompletionResult, error) {
			t.Fatal("generation must be skipped")
			return cliproxy.CompletionResult{}, nil
		})

	assert.Equal(t, 1, sessions.managedCalls)
	assert.Equal(t, "session-original", sessions.lastManagedID)
	assert.Equal(t, "room-original", sessions.lastRoomID)
	assert.Equal(t, "user-original", sessions.lastUserID)
	assert.Equal(t, "session-original", metadata.sessionID)
	assert.Equal(t, 1, capture.calls)
	assert.Equal(t, "room-original", capture.roomID)
	assert.Equal(t, "user-original", capture.userID)
	assert.Equal(t, "capture-thread-original", capture.threadID)
}

func TestRunPipeline_CaptureFailureRetainsDeliveredOutbox(t *testing.T) {
	t.Parallel()

	staged := StagedReply{
		CanonicalMessageID: "message:capture-failure", ReplyText: exactStagedReplyText, StorageText: exactStagedStorageText,
		UserID: "user-original", RoomID: "room-original", SessionThreadID: "thread-original",
		CaptureThreadID: "capture-original", MemoryEnabled: true, Persisted: true, Delivered: true,
	}
	runtime := &stubRuntime{stagedReply: staged, stagedReplyFound: true}
	capture := &stubMemoryCapture{err: errors.New("publish failed")}
	ctrl := Controller{Deps: Deps{
		Runtime: runtime, Sessions: &recordingIdempotentSessionStore{stubSessionStore: &stubSessionStore{}}, MemoryCapture: capture,
		Memory: &stubMemoryClient{}, Guard: &stubGuard{}, Metrics: &stubMetrics{}, Logger: testLogger(),
	}}

	ctrl.runPipeline(t.Context(), testMeta(), "original prompt", parse.CommandAsk, time.Second,
		func(context.Context, []cliproxy.Message) (cliproxy.CompletionResult, error) {
			t.Fatal("generation must be skipped")

			return cliproxy.CompletionResult{}, nil
		})

	assert.Equal(t, 0, runtime.clearCalls)
	assert.Equal(t, 1, runtime.usageFailureReports)
}

func TestRunPipeline_StagedRetryPreservesDisabledMemoryDecisionAndSessionThread(t *testing.T) {
	t.Parallel()

	staged := StagedReply{
		ReplyText: exactStagedReplyText, StorageText: exactStagedStorageText, UserID: "user-original", RoomID: "room-original",
		SessionThreadID: "session-thread-original", CaptureThreadID: "capture-thread-original",
		MemoryEnabled: false, Model: "model-original", Persisted: true, Delivered: true,
	}
	runtime := &stubRuntime{stagedReply: staged, stagedReplyFound: true}
	sessions := &stubSessionStore{}
	capture := &stubMemoryCapture{}
	ctrl := Controller{Deps: Deps{
		Runtime: runtime, Sessions: sessions, MemoryCapture: capture,
		Memory: &stubMemoryClient{}, Guard: &stubGuard{}, Metrics: &stubMetrics{}, Logger: testLogger(),
	}}
	meta := testMeta()

	meta.ThreadID = "session-thread-retry"
	meta.MemoryEnabled = true

	ctrl.runPipeline(t.Context(), meta, "original prompt", parse.CommandAsk, time.Second,
		func(context.Context, []cliproxy.Message) (cliproxy.CompletionResult, error) {
			t.Fatal("generation must be skipped")

			return cliproxy.CompletionResult{}, nil
		})

	assert.Equal(t, 1, sessions.appendCalls)
	assert.Equal(t, "session-thread-original", sessions.lastThreadID)
	assert.Equal(t, 0, capture.calls)
}
