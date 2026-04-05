//nolint:wsl_v5 // 스트리밍 알림 테스트는 서비스 필드 설정과 검증을 인접하게 둔다.
package bot

import (
	"context"
	"fmt"
	"sync"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

type stubStreamGenerator struct {
	mu     sync.Mutex
	answer string
	err    error
	delay  time.Duration
	calls  int
}

func (s *stubStreamGenerator) Complete(ctx context.Context, _ cliproxy.CompletionRequest) (string, error) {
	s.mu.Lock()
	s.calls++
	s.mu.Unlock()

	if s.delay > 0 {
		select {
		case <-time.After(s.delay):
		case <-ctx.Done():
			return "", fmt.Errorf("stub stream generator complete: %w", ctx.Err())
		}
	}

	return s.answer, s.err
}

func (s *stubStreamGenerator) CompleteStream(ctx context.Context, _ cliproxy.CompletionRequest, onFirstToken cliproxy.FirstTokenFunc) (string, error) {
	s.mu.Lock()
	s.calls++
	s.mu.Unlock()

	if onFirstToken != nil {
		onFirstToken()
	}

	if s.delay > 0 {
		select {
		case <-time.After(s.delay):
		case <-ctx.Done():
			return "", fmt.Errorf("stub stream generator stream: %w", ctx.Err())
		}
	}

	return s.answer, s.err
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

//nolint:dupl // 타이밍 조건별 분기를 명시적으로 검증하기 위해 테스트 구조를 반복한다.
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

//nolint:dupl // 타이밍 조건별 분기를 명시적으로 검증하기 위해 테스트 구조를 반복한다.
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

// newMinimalServiceWithStreamGen은 스트리밍 관련 테스트를 위한 최소 서비스를 생성한다
func newMinimalServiceWithStreamGen(t *testing.T, replier *stubReplier, gen *stubStreamGenerator) *Service {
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
		&Options{},
		nil,
	)
	if err != nil {
		t.Fatalf("NewService() error = %v", err)
	}

	return svc
}
