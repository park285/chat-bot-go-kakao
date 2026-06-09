package bot

import (
	"context"
	"testing"
	"time"

	"github.com/park285/iris-client-go/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/abuse"
)

type fakeTracker struct {
	muted        bool
	recordCalls  int
	recordResult abuse.Result
}

func (f *fakeTracker) Muted(context.Context, string) (bool, error) {
	return f.muted, nil
}

func (f *fakeTracker) Record(context.Context, string) (abuse.Result, error) {
	f.recordCalls++

	return f.recordResult, nil
}

func TestServiceIgnoresMutedUser(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: "ok"}
	replier := &stubReplier{}
	tracker := &fakeTracker{muted: true}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{
		AsyncOptions:      AsyncOptions{CaptureTimeout: time.Second},
		EscalationTracker: tracker,
	})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskCommand, Room: captureTestRoomID})

	if generator.calls != 0 {
		t.Fatalf("generator.calls = %d, want 0 for muted user", generator.calls)
	}

	if len(replier.messages) != 0 {
		t.Fatalf("messages = %#v, want none (muted users are silently ignored)", replier.messages)
	}
}

func TestServiceRecordsViolationOnGuardBlock(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: "ok"}
	replier := &stubReplier{}
	tracker := &fakeTracker{recordResult: abuse.Result{Muted: true, Duration: 5 * time.Minute}}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, contextBlockedGuard{}, nil, Options{
		AsyncOptions:      AsyncOptions{CaptureTimeout: time.Second},
		EscalationTracker: tracker,
	})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskCommand, Room: captureTestRoomID})

	if tracker.recordCalls != 1 {
		t.Fatalf("recordCalls = %d, want 1 on guard block", tracker.recordCalls)
	}
}

func TestServiceAllowsUnmutedUser(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: "ok"}
	replier := &stubReplier{}
	tracker := &fakeTracker{muted: false}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{
		AsyncOptions:      AsyncOptions{CaptureTimeout: time.Second},
		EscalationTracker: tracker,
	})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskCommand, Room: captureTestRoomID})

	if generator.calls != 1 {
		t.Fatalf("generator.calls = %d, want 1 for unmuted user", generator.calls)
	}
}

var _ abuse.Tracker = (*fakeTracker)(nil)
