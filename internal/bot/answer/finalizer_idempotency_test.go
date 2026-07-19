package answer

import (
	"context"
	"errors"
	"fmt"
	"testing"

	"github.com/stretchr/testify/assert"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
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
	ctrl := Controller{Deps: Deps{Runtime: &stubRuntime{}, Sessions: sessions, Logger: testLogger()}}
	staged := StagedReply{
		CanonicalMessageID: "message:canonical-1", RoomID: idempotencyTestRoomID, UserID: idempotencyTestUserID,
		SessionThreadID: idempotencyTestThreadID, StorageText: testAnswerText, Model: testModel,
	}

	if ok := ctrl.finalizeStagedAnswer(t.Context(), staged, "prompt"); !ok {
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
	ctrl := Controller{Deps: Deps{Runtime: &stubRuntime{}, Sessions: sessions, Metrics: metrics, Logger: testLogger()}}
	staged := StagedReply{
		CanonicalMessageID: "message:canonical-2", RoomID: idempotencyTestRoomID, UserID: idempotencyTestUserID,
		SessionThreadID: idempotencyTestThreadID, StorageText: testAnswerText, Model: testModel,
	}

	if ok := ctrl.finalizeStagedAnswer(t.Context(), staged, "prompt"); ok {
		t.Fatal("finalizeStagedAnswer() = true, want fail-closed result")
	}

	assert.Zero(t, inner.appendCalls)
	assert.Equal(t, 1, metrics.sessionAppendFailed)
}

func TestFinalizeStagedAnswerCapturesOnceAfterCommittedThenErrorRecovery(t *testing.T) {
	t.Parallel()

	sessions := &ambiguousIdempotentSessionStore{stubSessionStore: &stubSessionStore{}}
	capture := &stubMemoryCapture{}
	ctrl := Controller{Deps: Deps{
		Runtime: &stubRuntime{}, Sessions: sessions, MemoryCapture: capture, Logger: testLogger(),
	}}
	staged := StagedReply{
		CanonicalMessageID: "message:ambiguous", RoomID: idempotencyTestRoomID, UserID: idempotencyTestUserID,
		SessionThreadID: idempotencyTestThreadID, CaptureThreadID: "capture-1", MemoryEnabled: true,
		StorageText: testAnswerText, Model: testModel,
	}

	if ok := ctrl.finalizeStagedAnswer(t.Context(), staged, "prompt"); ok {
		t.Fatal("first finalizeStagedAnswer() = true after ambiguous error, want retry")
	}

	if ok := ctrl.finalizeStagedAnswer(t.Context(), staged, "prompt"); !ok {
		t.Fatal("retry finalizeStagedAnswer() = false, want applied marker recovery")
	}

	assert.Equal(t, 1, sessions.appendCalls)
	assert.Equal(t, 1, capture.calls)
}

func TestFinalizeStagedAnswerRetryReusesCanonicalCaptureID(t *testing.T) {
	t.Parallel()

	sessions := &recordingIdempotentSessionStore{stubSessionStore: &stubSessionStore{}}
	capture := &stubMemoryCapture{}
	ctrl := Controller{Deps: Deps{Runtime: &stubRuntime{}, Sessions: sessions, MemoryCapture: capture, Logger: testLogger()}}
	staged := StagedReply{
		CanonicalMessageID: "message:capture-retry", RoomID: idempotencyTestRoomID, UserID: idempotencyTestUserID,
		SessionThreadID: idempotencyTestThreadID, CaptureThreadID: "capture-1", MemoryEnabled: true,
		StorageText: testAnswerText, Model: testModel,
	}

	for range 2 {
		if ok := ctrl.finalizeStagedAnswer(t.Context(), staged, "prompt"); !ok {
			t.Fatal("finalizeStagedAnswer() = false, want retry-safe success")
		}
	}

	assert.Len(t, capture.captureIDs, 2)
	assert.NotEmpty(t, capture.captureIDs[0])
	assert.Equal(t, capture.captureIDs[0], capture.captureIDs[1])
}

func TestFinalizeStagedAnswerReturnsFailureWhenDurableCaptureFails(t *testing.T) {
	t.Parallel()

	sessions := &recordingIdempotentSessionStore{stubSessionStore: &stubSessionStore{}}
	capture := &stubMemoryCapture{err: errors.New("capture unavailable")}
	ctrl := Controller{Deps: Deps{Runtime: &stubRuntime{}, Sessions: sessions, MemoryCapture: capture, Logger: testLogger()}}
	staged := StagedReply{
		CanonicalMessageID: "message:capture-failure", RoomID: idempotencyTestRoomID, UserID: idempotencyTestUserID,
		SessionThreadID: idempotencyTestThreadID, CaptureThreadID: "capture-1", MemoryEnabled: true,
		StorageText: testAnswerText, Model: testModel,
	}

	if ok := ctrl.finalizeStagedAnswer(t.Context(), staged, "prompt"); ok {
		t.Fatal("finalizeStagedAnswer() = true, want capture failure to retain retry state")
	}

	assert.Len(t, capture.captureIDs, 1)
}

func TestFinalizeStagedAnswerIncrementsManagedMetadataOnceAcrossRetry(t *testing.T) {
	t.Parallel()

	sessions := &recordingIdempotentSessionStore{stubSessionStore: &stubSessionStore{}}
	metadata := &stubMetadataRepo{}
	ctrl := Controller{Deps: Deps{Runtime: &stubRuntime{}, Sessions: sessions, MetadataRepo: metadata, Logger: testLogger()}}
	staged := StagedReply{
		CanonicalMessageID: "message:metadata-once", ActiveSessionID: "session-1",
		RoomID: idempotencyTestRoomID, UserID: idempotencyTestUserID,
		StorageText: testAnswerText, Model: testModel,
	}

	for range 2 {
		if ok := ctrl.finalizeStagedAnswer(t.Context(), staged, "prompt"); !ok {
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
	capture := &stubMemoryCapture{}
	ctrl := Controller{Deps: Deps{
		Runtime:      &stubRuntime{},
		Sessions:     &recordingIdempotentSessionStore{stubSessionStore: &stubSessionStore{}},
		MetadataRepo: metadata, MemoryCapture: capture, Logger: testLogger(),
	}}
	staged := StagedReply{
		CanonicalMessageID: "message:deleted-session", ActiveSessionID: "session-deleted",
		RoomID: idempotencyTestRoomID, UserID: idempotencyTestUserID,
		MemoryEnabled: true, StorageText: testAnswerText, Model: testModel,
	}

	if ok := ctrl.finalizeStagedAnswer(t.Context(), staged, "prompt"); ok {
		t.Fatal("finalizeStagedAnswer() = true, want missing session failure")
	}

	assert.Equal(t, 1, metadata.calls)
	assert.Zero(t, capture.calls)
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

type ambiguousIdempotentSessionStore struct {
	*stubSessionStore

	applied bool
}

func (s *ambiguousIdempotentSessionStore) AppendTurnPairIdempotent(_ context.Context, _, _, _, _, _ string, _ cliproxy.TokenUsage, _, _ string) error {
	if !s.applied {
		s.applied = true
		s.appendCalls++

		return errors.New("ambiguous response after commit")
	}

	return nil
}

func (s *ambiguousIdempotentSessionStore) AppendTurnPairManagedIdempotent(ctx context.Context, _, roomID, userID, prompt, answer string, usage cliproxy.TokenUsage, model, idempotencyKey string) error {
	if err := s.AppendTurnPairIdempotent(ctx, roomID, "", userID, prompt, answer, usage, model, idempotencyKey); err != nil {
		return fmt.Errorf("recover ambiguous managed append: %w", err)
	}

	return nil
}
