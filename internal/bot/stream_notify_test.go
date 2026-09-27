package bot

import (
	"context"
	"errors"
	"fmt"
	"sync"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v2/webhook"

	answerpipeline "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/pipeline"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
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

	(answerpipeline.Controller{Deps: answerDepsVal(svc)}).RunStreamNotifiers(t.Context(), &types.MessageContext{UserID: captureTestUserID, RoomID: captureTestRoomID}, doneCh)
	assertNoReplies(t, replier.messages)
}

func TestRunStreamNotifiers_FirstNotifyOnly(t *testing.T) {
	t.Parallel()

	assertStreamNotifierCount(t, 10*time.Millisecond, time.Hour, 1)
}

func TestRunStreamNotifiers_BothNotifies(t *testing.T) {
	t.Parallel()

	assertStreamNotifierCount(t, 10*time.Millisecond, 30*time.Millisecond, 2)
}

func assertStreamNotifierCount(t *testing.T, firstDelay, secondDelay time.Duration, wantMessages int) {
	t.Helper()

	replier := &stubReplier{started: make(chan struct{}, wantMessages)}
	svc := newMinimalServiceWithStreamGen(t, replier, &stubStreamGenerator{answer: "ok"})

	svc.streamNotifyFirstDelay = firstDelay
	svc.streamNotifySecondDelay = secondDelay

	doneCh := make(chan struct{})
	finished := make(chan struct{})

	go func() {
		(answerpipeline.Controller{Deps: answerDepsVal(svc)}).RunStreamNotifiers(t.Context(), &types.MessageContext{UserID: captureTestUserID, RoomID: captureTestRoomID}, doneCh)
		close(finished)
	}()

	for range wantMessages {
		select {
		case <-replier.started:
		case <-time.After(time.Second):
			t.Fatal("timed out waiting for stream notification")
		}
	}

	close(doneCh)

	select {
	case <-finished:
	case <-time.After(time.Second):
		t.Fatal("stream notifier did not stop after completion")
	}

	if len(replier.messages) != wantMessages {
		t.Fatalf("messages = %d, want %d", len(replier.messages), wantMessages)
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
	(answerpipeline.Controller{Deps: answerDepsVal(svc)}).RunStreamNotifiers(ctx, &types.MessageContext{UserID: captureTestUserID, RoomID: captureTestRoomID}, doneCh)
	assertNoReplies(t, replier.messages)
}

func TestRunWithProgressNotifiersJoinsInFlightReply(t *testing.T) {
	replier := &stubReplier{started: make(chan struct{}, 1), release: make(chan struct{})}
	svc := newMinimalServiceWithStreamGen(t, replier, &stubStreamGenerator{answer: "ok"})

	svc.streamNotifyFirstDelay = time.Millisecond
	svc.streamNotifySecondDelay = time.Second

	result := make(chan error, 1)

	go func() {
		_, err := (answerpipeline.Controller{Deps: answerDepsVal(svc)}).RunWithProgressNotifiers(
			t.Context(),
			&types.MessageContext{UserID: captureTestUserID, RoomID: captureTestRoomID},
			func() (cliproxy.CompletionResult, error) {
				select {
				case <-replier.started:
				case <-time.After(time.Second):
					return cliproxy.CompletionResult{}, errors.New("notifier did not start")
				}

				return cliproxy.CompletionResult{Text: "ok"}, nil
			},
		)
		result <- err
	}()

	select {
	case err := <-result:
		t.Fatalf("RunWithProgressNotifiers() returned before notifier joined: %v", err)
	case <-time.After(20 * time.Millisecond):
	}

	close(replier.release)

	select {
	case err := <-result:
		if err != nil {
			t.Fatalf("RunWithProgressNotifiers() error = %v", err)
		}
	case <-time.After(time.Second):
		t.Fatal("RunWithProgressNotifiers() did not return after notifier completed")
	}
}

func newMinimalServiceWithStreamGen(t *testing.T, replier *stubReplier, gen *stubStreamGenerator) *Service {
	t.Helper()

	return newMinimalServiceWithStreamGenOptions(t, replier, gen, &Options{})
}

func newMinimalServiceWithStreamGenOptions(t *testing.T, replier *stubReplier, gen *stubStreamGenerator, opts *Options) *Service {
	t.Helper()
	applyTestWorkerOptions(opts)
	applyTestMemoryStores(opts)

	if opts.StructuredOutputSchema == nil && opts.StructuredOutputRenderer == nil {
		applyStructuredOutputTestOptions(t, opts)
	}

	if opts.MarkdownReplier == nil {
		opts.MarkdownReplier = testMarkdownReplierAdapter{replier: replier}
	}

	msgs := testMessages(t)

	svc, err := NewService(
		&stubSessionStore{session: testPromptSession()},
		&stubUserPreferences{},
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
		InputImages:     cloneInputImages(req.InputImages),
		CacheKey:        req.CacheKey,
		AllowWebSearch:  req.AllowWebSearch,
		ReasoningEffort: req.ReasoningEffort,
		Model:           req.Model,
		Temperature:     req.Temperature,
		ResponseFormat:  cloneResponseFormat(req.ResponseFormat),
	}

	return cloned
}

func TestHandleAskUsesStructuredOutputsWithStreamGenerator(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	gen := &stubStreamGenerator{answer: structuredAnswerPayload(t, "stream answer")}
	opts := &Options{}
	applyStructuredOutputTestOptions(t, opts)

	svc := newMinimalServiceWithStreamGenOptions(t, replier, gen, opts)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskCommand, Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID}})

	if gen.input.ResponseFormat == nil || gen.input.ResponseFormat.Name != structuredBotResponseFormatName || !gen.input.ResponseFormat.Strict {
		t.Fatalf("gen.input.ResponseFormat = %#v, want strict bot schema for ask stream path", gen.input.ResponseFormat)
	}
}
