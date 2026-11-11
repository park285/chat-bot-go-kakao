package answer

import (
	"context"
	"testing"

	"github.com/stretchr/testify/assert"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
)

const (
	idempotencyTestRoomID    = "room-1"
	idempotencyTestSessionID = "session-1"
	idempotencyTestUserID    = "user-1"
)

func TestFinalizeStagedAnswerPropagatesCanonicalIdempotencyKey(t *testing.T) {
	t.Parallel()

	sessions := &recordingIdempotentSessionStore{stubSessionStore: &stubSessionStore{}}
	ctrl := Controller{Deps: Deps{Sessions: sessions, Logger: testLogger()}}
	staged := usage.StagedReply{
		CanonicalMessageID: "message:canonical-1", RoomID: idempotencyTestRoomID, UserID: idempotencyTestUserID,
		ActiveSessionID: idempotencyTestSessionID, StorageText: testAnswerText, Model: testModel,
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
		ActiveSessionID: idempotencyTestSessionID, StorageText: testAnswerText, Model: testModel,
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
		CanonicalMessageID: "message:metadata-once", ActiveSessionID: idempotencyTestSessionID,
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

func (s *recordingIdempotentSessionStore) AppendTurnPairIdempotent(ctx context.Context, sessionID, roomID, userID, prompt, answer string, tokenUsage ai.TokenUsage, model, idempotencyKey string) error {
	s.lastIdempotencyKey = idempotencyKey

	return s.stubSessionStore.AppendTurnPairIdempotent(ctx, sessionID, roomID, userID, prompt, answer, tokenUsage, model, idempotencyKey)
}
