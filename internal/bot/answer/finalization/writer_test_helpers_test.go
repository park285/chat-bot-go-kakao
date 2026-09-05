package finalization

import (
	"context"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const (
	writerRoom    = "finalizer-room"
	writerThread  = "finalizer-thread"
	writerUser    = "finalizer-user"
	writerSession = "finalizer-session"
	writerKey     = "finalizer-canonical"
	writerPrompt  = "finalizer-prompt"
	writerAnswer  = "finalizer-storage"
	writerModel   = "finalizer-model"
)

type appendRecord struct {
	sessionID string
	roomID    string
	threadID  string
	userID    string
	prompt    string
	answer    string
	model     string
	key       string
	usage     cliproxy.TokenUsage
}

type recordingAppender struct {
	calls    []appendRecord
	contexts []context.Context
	events   *[]string
	err      error
	onAppend func(context.Context) error
}

var _ SessionAppender = (*recordingAppender)(nil)

func (s *recordingAppender) record(ctx context.Context, entry appendRecord) error {
	s.calls = append(s.calls, entry)
	s.contexts = append(s.contexts, ctx)

	if s.events != nil {
		*s.events = append(*s.events, "append")
	}

	if s.onAppend != nil {
		return s.onAppend(ctx)
	}

	if err := ctx.Err(); err != nil {
		return fmt.Errorf("append context: %w", err)
	}

	return s.err
}

func (s *recordingAppender) AppendTurnPairIdempotent(ctx context.Context, roomID, threadID, userID, prompt, answer string, usage cliproxy.TokenUsage, model, idempotencyKey string) error {
	return s.record(ctx, appendRecord{roomID: roomID, threadID: threadID, userID: userID, prompt: prompt, answer: answer, usage: usage, model: model, key: idempotencyKey})
}

func (s *recordingAppender) AppendTurnPairManagedIdempotent(ctx context.Context, sessionID, roomID, userID, prompt, answer string, usage cliproxy.TokenUsage, model, idempotencyKey string) error {
	return s.record(ctx, appendRecord{sessionID: sessionID, roomID: roomID, userID: userID, prompt: prompt, answer: answer, usage: usage, model: model, key: idempotencyKey})
}

type recordingMetadata struct {
	calls    [][3]string
	contexts []context.Context
	events   *[]string
	err      error
	missing  bool
}

func (m *recordingMetadata) IncrementTurnCountOnce(ctx context.Context, sessionID, key, prompt string) (session.TurnCountApplyResult, error) {
	m.calls = append(m.calls, [3]string{sessionID, key, prompt})
	m.contexts = append(m.contexts, ctx)

	if m.events != nil {
		*m.events = append(*m.events, "metadata")
	}

	return session.TurnCountApplyResult{SessionFound: !m.missing}, m.err
}

type appendMetrics struct{ failures int }

func (m *appendMetrics) ObserveBotSessionAppendFailure() { m.failures++ }

type recordingCleaner struct {
	*recordingAppender

	calls        []appendRecord
	contexts     []context.Context
	errorsAtCall []error
	err          error
}

func (s *recordingCleaner) RemoveAppliedExchange(ctx context.Context, roomID, threadID, userID, key string) error {
	s.calls = append(s.calls, appendRecord{roomID: roomID, threadID: threadID, userID: userID, key: key})
	s.contexts = append(s.contexts, ctx)
	s.errorsAtCall = append(s.errorsAtCall, ctx.Err())

	return s.err
}

func (s *recordingCleaner) RemoveManagedAppliedExchange(ctx context.Context, sessionID, key string) error {
	s.calls = append(s.calls, appendRecord{sessionID: sessionID, key: key})
	s.contexts = append(s.contexts, ctx)
	s.errorsAtCall = append(s.errorsAtCall, ctx.Err())

	return s.err
}
