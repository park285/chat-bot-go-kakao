package pipeline

import (
	"context"
	"fmt"
	"testing"

	"github.com/stretchr/testify/assert"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/finalization"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const (
	idempotencyTestRoomID   = "room-1"
	idempotencyTestThreadID = "thread-1"
	idempotencyTestUserID   = "user-1"
)

func TestFinalizeStagedAnswerPropagatesCanonicalIdempotencyKey(t *testing.T) {
	t.Parallel()

	sessions := &recordingIdempotentSessionStore{stubSessionStore: &stubSessionStore{}}
	ctrl := Controller{Deps: contracts.Deps{Runtime: &stubRuntime{}, Sessions: sessions, Logger: testLogger()}}
	staged := contracts.StagedReply{
		CanonicalMessageID: "message:canonical-1", RoomID: idempotencyTestRoomID, UserID: idempotencyTestUserID,
		SessionThreadID: idempotencyTestThreadID, StorageText: testAnswerText, Model: testModel,
	}

	if ok := (finalization.Writer{Deps: ctrl.Deps}).FinalizeStaged(t.Context(), staged, "prompt"); !ok {
		t.Fatal("finalizeStagedAnswer() = false, want success")
	}

	assert.Equal(t, "message:canonical-1", sessions.lastIdempotencyKey)
	assert.Equal(t, 1, sessions.appendCalls)
}

func TestFinalizeStagedAnswerFailsClosedWithoutIdempotentSessionCapability(t *testing.T) {
	t.Parallel()

	inner := &stubSessionStore{}
	sessions := &nonIdempotentSessionStore{inner: inner}
	metrics := &stubMetrics{}
	ctrl := Controller{Deps: contracts.Deps{Runtime: &stubRuntime{}, Sessions: sessions, Metrics: metrics, Logger: testLogger()}}
	staged := contracts.StagedReply{
		CanonicalMessageID: "message:canonical-2", RoomID: idempotencyTestRoomID, UserID: idempotencyTestUserID,
		SessionThreadID: idempotencyTestThreadID, StorageText: testAnswerText, Model: testModel,
	}

	if ok := (finalization.Writer{Deps: ctrl.Deps}).FinalizeStaged(t.Context(), staged, "prompt"); ok {
		t.Fatal("finalizeStagedAnswer() = true, want fail-closed result")
	}

	assert.Zero(t, inner.appendCalls)
	assert.Equal(t, 1, metrics.sessionAppendFailed)
}

func TestFinalizeStagedAnswerIncrementsManagedMetadataOnceAcrossRetry(t *testing.T) {
	t.Parallel()

	sessions := &recordingIdempotentSessionStore{stubSessionStore: &stubSessionStore{}}
	metadata := &stubMetadataRepo{}
	ctrl := Controller{Deps: contracts.Deps{Runtime: &stubRuntime{}, Sessions: sessions, MetadataRepo: metadata, Logger: testLogger()}}
	staged := contracts.StagedReply{
		CanonicalMessageID: "message:metadata-once", ActiveSessionID: "session-1",
		RoomID: idempotencyTestRoomID, UserID: idempotencyTestUserID,
		StorageText: testAnswerText, Model: testModel,
	}

	for range 2 {
		if ok := (finalization.Writer{Deps: ctrl.Deps}).FinalizeStaged(t.Context(), staged, "prompt"); !ok {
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
	ctrl := Controller{Deps: contracts.Deps{
		Runtime:      &stubRuntime{},
		Sessions:     &recordingIdempotentSessionStore{stubSessionStore: &stubSessionStore{}},
		MetadataRepo: metadata, Logger: testLogger(),
	}}
	staged := contracts.StagedReply{
		CanonicalMessageID: "message:deleted-session", ActiveSessionID: "session-deleted",
		RoomID: idempotencyTestRoomID, UserID: idempotencyTestUserID,
		StorageText: testAnswerText, Model: testModel,
	}

	if ok := (finalization.Writer{Deps: ctrl.Deps}).FinalizeStaged(t.Context(), staged, "prompt"); ok {
		t.Fatal("finalizeStagedAnswer() = true, want missing session failure")
	}

	assert.Equal(t, 1, metadata.calls)
}

type recordingIdempotentSessionStore struct {
	*stubSessionStore

	lastIdempotencyKey string
}

func (s *recordingIdempotentSessionStore) AppendTurnPairIdempotent(ctx context.Context, roomID, threadID, userID, prompt, answer string, usage cliproxy.TokenUsage, model, idempotencyKey string) error {
	s.lastIdempotencyKey = idempotencyKey

	if err := s.AppendTurnPair(ctx, roomID, threadID, userID, prompt, answer, usage, model); err != nil {
		return fmt.Errorf("record idempotent append: %w", err)
	}

	return nil
}

func (s *recordingIdempotentSessionStore) AppendTurnPairManagedIdempotent(ctx context.Context, sessionID, roomID, userID, prompt, answer string, usage cliproxy.TokenUsage, model, idempotencyKey string) error {
	s.lastIdempotencyKey = idempotencyKey

	if err := s.AppendTurnPairManaged(ctx, sessionID, roomID, userID, prompt, answer, usage, model); err != nil {
		return fmt.Errorf("record managed idempotent append: %w", err)
	}

	return nil
}

type nonIdempotentSessionStore struct {
	inner *stubSessionStore
}

func (s *nonIdempotentSessionStore) Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error) {
	loaded, err := s.inner.Load(ctx, roomID, threadID, userID)
	if err != nil {
		return session.Session{}, fmt.Errorf("load non-idempotent session: %w", err)
	}

	return loaded, nil
}

func (s *nonIdempotentSessionStore) AppendTurnPair(ctx context.Context, roomID, threadID, userID, prompt, answer string, usage cliproxy.TokenUsage, model string) error {
	if err := s.inner.AppendTurnPair(ctx, roomID, threadID, userID, prompt, answer, usage, model); err != nil {
		return fmt.Errorf("append non-idempotent session: %w", err)
	}

	return nil
}

func (s *nonIdempotentSessionStore) AppendTurnPairManaged(ctx context.Context, sessionID, roomID, userID, prompt, answer string, usage cliproxy.TokenUsage, model string) error {
	if err := s.inner.AppendTurnPairManaged(ctx, sessionID, roomID, userID, prompt, answer, usage, model); err != nil {
		return fmt.Errorf("append managed non-idempotent session: %w", err)
	}

	return nil
}

func (s *nonIdempotentSessionStore) Reset(ctx context.Context, roomID, threadID, userID string) error {
	if err := s.inner.Reset(ctx, roomID, threadID, userID); err != nil {
		return fmt.Errorf("reset non-idempotent session: %w", err)
	}

	return nil
}
