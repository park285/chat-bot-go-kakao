//nolint:dupl // stream notify timing tests intentionally mirror each other across the file.
package bot

import (
	"context"
	"fmt"
	"sync"
	"testing"
	"time"

	"github.com/park285/iris-client-go/iris/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

type stubStreamGenerator struct {
	mu     sync.Mutex
	answer string
	err    error
	delay  time.Duration
	calls  int
	input  cliproxy.CompletionRequest
}

func (s *stubStreamGenerator) Complete(ctx context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error) {
	s.mu.Lock()
	s.calls++

	s.input = cloneStreamRequest(req)
	s.mu.Unlock()

	if s.delay > 0 {
		select {
		case <-time.After(s.delay):
		case <-ctx.Done():
			return cliproxy.CompletionResult{}, fmt.Errorf("stub stream generator complete: %w", ctx.Err())
		}
	}

	return cliproxy.CompletionResult{Text: s.answer}, s.err
}

func (s *stubStreamGenerator) CompleteStream(ctx context.Context, req *cliproxy.CompletionRequest, onFirstToken cliproxy.FirstTokenFunc) (cliproxy.CompletionResult, error) {
	s.mu.Lock()
	s.calls++

	s.input = cloneStreamRequest(req)
	s.mu.Unlock()

	if onFirstToken != nil {
		onFirstToken()
	}

	if s.delay > 0 {
		select {
		case <-time.After(s.delay):
		case <-ctx.Done():
			return cliproxy.CompletionResult{}, fmt.Errorf("stub stream generator stream: %w", ctx.Err())
		}
	}

	return cliproxy.CompletionResult{Text: s.answer}, s.err
}

func TestRunStreamNotifiers_NoNotifyWhenDoneBeforeFirst(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newMinimalServiceWithStreamGen(t, replier, &stubStreamGenerator{answer: "fast", delay: 0})

	svc.streamNotifyFirstDelay = 50 * time.Millisecond
	svc.streamNotifySecondDelay = 100 * time.Millisecond

	doneCh := make(chan struct{})
	close(doneCh) // 즉시 완료

	svc.runStreamNotifiers(t.Context(), &messageContext{userID: "user-1", roomID: "room-1"}, doneCh)
	assertNoReplies(t, replier.messages)
}

func TestRunStreamNotifiers_FirstNotifyOnly(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newMinimalServiceWithStreamGen(t, replier, &stubStreamGenerator{answer: "ok"})

	svc.streamNotifyFirstDelay = 10 * time.Millisecond
	svc.streamNotifySecondDelay = 200 * time.Millisecond

	doneCh := make(chan struct{})

	go func() {
		time.Sleep(50 * time.Millisecond) // 1차 이후, 2차 이전에 종료
		close(doneCh)
	}()

	svc.runStreamNotifiers(t.Context(), &messageContext{userID: "user-1", roomID: "room-1"}, doneCh)

	if len(replier.messages) != 1 {
		t.Fatalf("messages = %d, want 1 (first notify only)", len(replier.messages))
	}
}

func TestRunStreamNotifiers_BothNotifies(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newMinimalServiceWithStreamGen(t, replier, &stubStreamGenerator{answer: "ok"})

	svc.streamNotifyFirstDelay = 10 * time.Millisecond
	svc.streamNotifySecondDelay = 30 * time.Millisecond

	doneCh := make(chan struct{})

	go func() {
		time.Sleep(100 * time.Millisecond) // 두 알림 모두 발송 후 종료
		close(doneCh)
	}()

	svc.runStreamNotifiers(t.Context(), &messageContext{userID: "user-1", roomID: "room-1"}, doneCh)

	if len(replier.messages) != 2 {
		t.Fatalf("messages = %d, want 2 (both notifies)", len(replier.messages))
	}
}

func TestRunStreamNotifiers_ContextCancelStops(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newMinimalServiceWithStreamGen(t, replier, &stubStreamGenerator{answer: "ok"})

	svc.streamNotifyFirstDelay = 200 * time.Millisecond
	svc.streamNotifySecondDelay = 400 * time.Millisecond

	ctx, cancel := context.WithCancel(t.Context())
	cancel() // 즉시 취소

	doneCh := make(chan struct{})
	svc.runStreamNotifiers(ctx, &messageContext{userID: "user-1", roomID: "room-1"}, doneCh)
	assertNoReplies(t, replier.messages)
}

func newMinimalServiceWithStreamGen(t *testing.T, replier *stubReplier, gen *stubStreamGenerator) *Service {
	t.Helper()

	return newMinimalServiceWithStreamGenOptions(t, replier, gen, &Options{})
}

func newMinimalServiceWithStreamGenOptions(t *testing.T, replier *stubReplier, gen *stubStreamGenerator, opts *Options) *Service {
	t.Helper()

	msgs := testMessages(t)

	svc, err := NewService(
		&stubSessionStore{session: testPromptSession()},
		&stubMemoryContextClient{context: testMemoryContext()},
		&stubPublisher{},
		gen,
		replier,
		allowGuard{},
		msgs,
		testPrompts(t),
		nil,
		opts,
		nil,
	)
	if err != nil {
		t.Fatalf("NewService() error = %v", err)
	}

	return svc
}

func cloneStreamRequest(req *cliproxy.CompletionRequest) cliproxy.CompletionRequest {
	if req == nil {
		return cliproxy.CompletionRequest{}
	}

	cloned := cliproxy.CompletionRequest{
		Messages:        append([]cliproxy.Message(nil), req.Messages...),
		CacheKey:        req.CacheKey,
		AllowWebSearch:  req.AllowWebSearch,
		ReasoningEffort: req.ReasoningEffort,
		Model:           req.Model,
		Temperature:     req.Temperature,
	}

	cloned.ResponseFormat = cloneResponseFormat(req.ResponseFormat)

	return cloned
}

func TestHandleAskUsesStructuredOutputsWithStreamGenerator(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	gen := &stubStreamGenerator{answer: `{"response_mode":"answer","answer_body":"stream answer","search_status":"not_applicable","related_concepts":[],"sources":[]}`}
	opts := &Options{}
	applyStructuredOutputTestOptions(t, opts)

	svc := newMinimalServiceWithStreamGenOptions(t, replier, gen, opts)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!질문 hello", Room: "room-1", JSON: &webhook.MessageJSON{UserID: "user-1"}})

	if gen.input.ResponseFormat == nil {
		t.Fatal("gen.input.ResponseFormat = nil, want structured output request on stream path")
	}

	if got := gen.input.ResponseFormat.Name; got != structuredResponseFormatName {
		t.Fatalf("ResponseFormat.Name = %q, want %q", got, structuredResponseFormatName)
	}
}
