package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"sync"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v5/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	botanswer "github.com/kapu/chat-bot-go-kakao/internal/bot/answer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type stubStreamGenerator struct {
	mu     sync.Mutex
	answer string
	err    error
	delay  time.Duration
	calls  int
	input  ai.CompletionRequest
}

func (s *stubStreamGenerator) Complete(ctx context.Context, req *ai.CompletionRequest) (ai.CompletionResult, error) {
	s.mu.Lock()

	s.calls++

	s.input = cloneStreamRequest(req)
	s.mu.Unlock()

	if s.delay > 0 {
		select {
		case <-time.After(s.delay):
		case <-ctx.Done():
			return ai.CompletionResult{}, fmt.Errorf("stub stream generator complete: %w", ctx.Err())
		}
	}

	return ai.CompletionResult{Text: s.answer}, s.err
}

func TestRunStreamNotifiers_NoNotifyWhenDoneBeforeFirst(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newMinimalServiceWithStreamGen(t, replier, &stubStreamGenerator{answer: "fast", delay: 0})

	svc.streamNotifyFirstDelay = 50 * time.Millisecond
	svc.streamNotifySecondDelay = 100 * time.Millisecond

	// 생성이 첫 안내 전에 즉시 끝난다.
	_, err := (botanswer.ProgressNotifier{Deps: answerDepsVal(svc)}).Run(t.Context(), &types.MessageContext{UserID: captureTestUserID, RoomID: captureTestRoomID},
		func() (ai.CompletionResult, error) { return ai.CompletionResult{}, nil })
	if err != nil {
		t.Fatalf("Run() error = %v", err)
	}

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

	finished := make(chan error, 1)

	go func() {
		_, err := (botanswer.ProgressNotifier{Deps: answerDepsVal(svc)}).Run(t.Context(), &types.MessageContext{UserID: captureTestUserID, RoomID: captureTestRoomID},
			func() (ai.CompletionResult, error) {
				for range wantMessages {
					select {
					case <-replier.started:
					case <-time.After(time.Second):
						return ai.CompletionResult{}, errors.New("timed out waiting for stream notification")
					}
				}

				return ai.CompletionResult{}, nil
			})
		finished <- err
	}()

	select {
	case err := <-finished:
		if err != nil {
			t.Fatalf("Run() error = %v", err)
		}
	case <-time.After(time.Duration(wantMessages+1) * time.Second):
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

	_, err := (botanswer.ProgressNotifier{Deps: answerDepsVal(svc)}).Run(ctx, &types.MessageContext{UserID: captureTestUserID, RoomID: captureTestRoomID},
		func() (ai.CompletionResult, error) {
			<-ctx.Done()

			return ai.CompletionResult{}, nil
		})
	if err != nil {
		t.Fatalf("Run() error = %v", err)
	}

	assertNoReplies(t, replier.messages)
}

func TestProgressNotifierRunJoinsInFlightReply(t *testing.T) {
	replier := &stubReplier{started: make(chan struct{}, 1), release: make(chan struct{})}
	svc := newMinimalServiceWithStreamGen(t, replier, &stubStreamGenerator{answer: "ok"})

	svc.streamNotifyFirstDelay = time.Millisecond
	svc.streamNotifySecondDelay = time.Second

	result := make(chan error, 1)

	go func() {
		_, err := (botanswer.ProgressNotifier{Deps: answerDepsVal(svc)}).Run(
			t.Context(),
			&types.MessageContext{UserID: captureTestUserID, RoomID: captureTestRoomID},
			func() (ai.CompletionResult, error) {
				select {
				case <-replier.started:
				case <-time.After(time.Second):
					return ai.CompletionResult{}, errors.New("notifier did not start")
				}

				return ai.CompletionResult{Text: "ok"}, nil
			},
		)
		result <- err
	}()

	select {
	case err := <-result:
		t.Fatalf("Run() returned before notifier joined: %v", err)
	case <-time.After(20 * time.Millisecond):
	}

	close(replier.release)

	select {
	case err := <-result:
		if err != nil {
			t.Fatalf("Run() error = %v", err)
		}
	case <-time.After(time.Second):
		t.Fatal("Run() did not return after notifier completed")
	}
}

func newMinimalServiceWithStreamGen(t *testing.T, replier *stubReplier, gen *stubStreamGenerator) *Service {
	t.Helper()

	return newMinimalServiceWithStreamGenOptions(t, replier, gen, &Options{})
}

func newMinimalServiceWithStreamGenOptions(t *testing.T, replier *stubReplier, gen *stubStreamGenerator, opts *Options) *Service {
	t.Helper()
	applyTestWorkerOptions(opts)
	applyTestStateStores(t, opts)

	if opts.StructuredOutputSchema == nil && opts.StructuredOutputRenderer == nil {
		applyStructuredOutputTestOptions(t, opts)
	}

	if opts.MarkdownReplier == nil {
		opts.MarkdownReplier = testMarkdownReplierAdapter{replier: replier}
	}

	if opts.AnswerRenderer == nil {
		opts.AnswerRenderer = identityAnswerRenderer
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
		slog.New(slog.DiscardHandler),
	)
	if err != nil {
		t.Fatalf("NewService() error = %v", err)
	}

	svc.commandPool = finalizeAwaitingCommandPool{managedTaskQueue: svc.commandPool}

	return svc
}

func cloneStreamRequest(req *ai.CompletionRequest) ai.CompletionRequest {
	if req == nil {
		return ai.CompletionRequest{}
	}

	cloned := ai.CompletionRequest{
		Messages:        append([]ai.Message(nil), req.Messages...),
		InputImages:     cloneInputImages(req.InputImages),
		CacheKey:        req.CacheKey,
		AllowWebSearch:  req.AllowWebSearch,
		ReasoningEffort: req.ReasoningEffort,
		Model:           req.Model,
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
