package pipeline

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func TestRunPipeline_FinalizedTransitionFailureReopensSafely(t *testing.T) {
	t.Parallel()

	clearOK := false
	staged := contracts.StagedReply{CanonicalMessageID: "message:cleanup-transition", ReplyText: "cleanup answer", StorageText: "cleanup storage", Persisted: true, Delivered: true}
	runtime := &stubRuntime{stagedReply: staged, stagedReplyFound: true, clearOK: &clearOK}
	ctrl := Controller{Deps: contracts.Deps{Runtime: runtime, Sessions: &stubSessionStore{}, Guard: &stubGuard{}, Metrics: &stubMetrics{}, Logger: testLogger()}}

	ctrl.runPipeline(t.Context(), testMeta(), "prompt", parse.CommandAsk, time.Second,
		func(context.Context, []cliproxy.Message) (cliproxy.CompletionResult, error) {
			return cliproxy.CompletionResult{}, nil
		})

	assert.Equal(t, 1, runtime.clearCalls)
	assert.Equal(t, 1, runtime.usageFailureReports)
}

func TestRunPipeline_TerminalStageSkipsSendAndSideEffects(t *testing.T) {
	t.Parallel()

	for _, terminal := range []contracts.StagedReply{
		{CanonicalMessageID: "message:finalized", ActiveSessionID: "session-1", Persisted: true, Finalized: true},
		{CanonicalMessageID: "message:canceled", ActiveSessionID: "session-1", Persisted: true, Canceled: true},
		{CanonicalMessageID: "message:unmanaged", RoomID: "room-1", UserID: "user-1", SessionThreadID: "thread-original", Persisted: true, Finalized: true},
	} {
		runtime := &stubRuntime{stagedReply: terminal, stagedReplyFound: true}
		sessions := &recordingIdempotentSessionStore{stubSessionStore: &stubSessionStore{}}
		ctrl := Controller{Deps: contracts.Deps{Runtime: runtime, Sessions: sessions, Guard: &stubGuard{}, Metrics: &stubMetrics{}, Logger: testLogger()}}

		ctrl.runPipeline(t.Context(), testMeta(), "prompt", parse.CommandAsk, time.Second,
			func(context.Context, []cliproxy.Message) (cliproxy.CompletionResult, error) {
				t.Fatal("generation must be skipped for terminal outbox state")

				return cliproxy.CompletionResult{}, nil
			})

		assert.Empty(t, runtime.sentStaged)
		assert.Zero(t, sessions.appendCalls)
		assert.Equal(t, 1, sessions.cleanupCalls)
		assert.Equal(t, terminal.CanonicalMessageID, sessions.lastCleanupID)

		if terminal.ActiveSessionID == "" {
			assert.Equal(t, terminal.SessionThreadID, sessions.lastCleanupThreadID)
		}

		assert.Zero(t, runtime.clearCalls)
	}
}

func TestRunPipeline_FinalizedMarkerCleanupFailureRetriesOnlyCleanup(t *testing.T) {
	t.Parallel()

	staged := contracts.StagedReply{CanonicalMessageID: "message:cleanup", ActiveSessionID: "session-1", Persisted: true, Finalized: true}
	runtime := &stubRuntime{stagedReply: staged, stagedReplyFound: true}
	sessions := &recordingIdempotentSessionStore{stubSessionStore: &stubSessionStore{cleanupErr: errors.New("valkey unavailable")}}
	ctrl := Controller{Deps: contracts.Deps{Runtime: runtime, Sessions: sessions, Guard: &stubGuard{}, Metrics: &stubMetrics{}, Logger: testLogger()}}

	ctrl.runPipeline(t.Context(), testMeta(), "prompt", parse.CommandAsk, time.Second,
		func(context.Context, []cliproxy.Message) (cliproxy.CompletionResult, error) {
			t.Fatal("generation must be skipped")

			return cliproxy.CompletionResult{}, nil
		})

	assert.Zero(t, sessions.appendCalls)
	assert.Equal(t, 1, sessions.cleanupCalls)
	assert.Equal(t, 1, runtime.usageFailureReports)
}
