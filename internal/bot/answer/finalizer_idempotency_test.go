package answer

import (
	"context"
	"fmt"
	"testing"

	"github.com/stretchr/testify/assert"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
)

const (
	idempotencyTestRoomID   = "room-1"
	idempotencyTestThreadID = "thread-1"
	idempotencyTestUserID   = "user-1"
)

func TestFinalizeStagedAnswerPropagatesCanonicalIdempotencyKey(t *testing.T) {
	t.Parallel()

	sessions := &recordingIdempotentSessionStore{stubSessionStore: &stubSessionStore{}}
	ctrl := Controller{Deps: Deps{Sessions: sessions, Logger: testLogger()}}
	staged := usage.StagedReply{
		CanonicalMessageID: "message:canonical-1", RoomID: idempotencyTestRoomID, UserID: idempotencyTestUserID,
		SessionThreadID: idempotencyTestThreadID, StorageText: testAnswerText, Model: testModel,
	}

	if ok := finalizationWriterForTest(ctrl.Deps).finalizeStaged(t.Context(), staged, "prompt"); !ok {
		t.Fatal("finalizeStagedAnswer() = false, want success")
	}

	assert.Equal(t, "message:canonical-1", sessions.lastIdempotencyKey)
	assert.Equal(t, 1, sessions.appendCalls)
}

func TestFinalizeStagedAnswerFailsClosedWithoutIdempotencyKey(t *testing.T) {
	t.Parallel()

	sessions := &recordingIdempotentSessionStore{stubSessionStore: &stubSessionStore{}}
	metrics := &stubMetrics{}
	ctrl := Controller{Deps: Deps{Sessions: sessions, Metrics: metrics, Logger: testLogger()}}
	staged := usage.StagedReply{
		RoomID: idempotencyTestRoomID, UserID: idempotencyTestUserID,
		SessionThreadID: idempotencyTestThreadID, StorageText: testAnswerText, Model: testModel,
	}

	if ok := finalizationWriterForTest(ctrl.Deps).finalizeStaged(t.Context(), staged, "prompt"); ok {
		t.Fatal("finalizeStaged() = true, want fail-closed result")
	}

	assert.Zero(t, sessions.appendCalls)
	assert.Equal(t, 1, metrics.sessionAppendFailed)
}

func TestFinalizeStagedAnswerIncrementsManagedMetadataOnceAcrossRetry(t *testing.T) {
	t.Parallel()

	sessions := &recordingIdempotentSessionStore{stubSessionStore: &stubSessionStore{}}
	metadata := &stubMetadataRepo{}
	ctrl := Controller{Deps: Deps{Sessions: sessions, MetadataRepo: metadata, Logger: testLogger()}}
	staged := usage.StagedReply{
		CanonicalMessageID: "message:metadata-once", ActiveSessionID: "session-1",
		RoomID: idempotencyTestRoomID, UserID: idempotencyTestUserID,
		StorageText: testAnswerText, Model: testModel,
	}

	for range 2 {
		if ok := finalizationWriterForTest(ctrl.Deps).finalizeStaged(t.Context(), staged, "prompt"); !ok {
			t.Fatal("finalizeStagedAnswer() = false, want retry-safe success")
		}
	}

	assert.Equal(t, 2, metadata.calls)
	assert.Equal(t, 1, metadata.appliedCalls)
}

func TestFinalizeStagedAnswerStopsWhenManagedSessionWasDeleted(t *testing.T) {
	t.Parallel()

	found := false
	metadata := &stubMetadataRepo{onceSessionFound: &found}
	ctrl := Controller{Deps: Deps{
		Sessions:     &recordingIdempotentSessionStore{stubSessionStore: &stubSessionStore{}},
		MetadataRepo: metadata, Logger: testLogger(),
	}}
	staged := usage.StagedReply{
		CanonicalMessageID: "message:deleted-session", ActiveSessionID: "session-deleted",
		RoomID: idempotencyTestRoomID, UserID: idempotencyTestUserID,
		StorageText: testAnswerText, Model: testModel,
	}

	if ok := finalizationWriterForTest(ctrl.Deps).finalizeStaged(t.Context(), staged, "prompt"); ok {
		t.Fatal("finalizeStagedAnswer() = true, want missing session failure")
	}

	assert.Equal(t, 1, metadata.calls)
}

type recordingIdempotentSessionStore struct {
	*stubSessionStore

	lastIdempotencyKey string
}

func (s *recordingIdempotentSessionStore) AppendTurnPairIdempotent(ctx context.Context, roomID, threadID, userID, prompt, answer string, tokenUsage ai.TokenUsage, model, idempotencyKey string) error {
	s.lastIdempotencyKey = idempotencyKey

	if err := s.AppendTurnPair(ctx, roomID, threadID, userID, prompt, answer, tokenUsage, model); err != nil {
		return fmt.Errorf("record idempotent append: %w", err)
	}

	return nil
}

func (s *recordingIdempotentSessionStore) AppendTurnPairManagedIdempotent(ctx context.Context, sessionID, roomID, userID, prompt, answer string, tokenUsage ai.TokenUsage, model, idempotencyKey string) error {
	s.lastIdempotencyKey = idempotencyKey

	if err := s.AppendTurnPairManaged(ctx, sessionID, roomID, userID, prompt, answer, tokenUsage, model); err != nil {
		return fmt.Errorf("record managed idempotent append: %w", err)
	}

	return nil
}
