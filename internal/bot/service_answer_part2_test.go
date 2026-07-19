package bot

import (
	"bytes"
	"context"
	"errors"
	"log/slog"
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/plaintext"
)

type mentionFailingReplier struct {
	commands   []ReplyCommand
	messages   []string
	mentionErr error
}

func (r *mentionFailingReplier) SendReply(_ context.Context, command ReplyCommand) error {
	r.commands = append(r.commands, command)
	r.messages = append(r.messages, command.Message)

	if command.Mention != nil {
		return r.mentionErr
	}

	return nil
}

func assertMentionReplyCommand(t *testing.T, command ReplyCommand, wantRoom, wantNickname string, wantUserID int64) {
	t.Helper()

	if command.RoomID != wantRoom {
		t.Fatalf("mention room = %q, want %q", command.RoomID, wantRoom)
	}

	wantMessage := "@" + wantNickname + " "
	if command.Message != wantMessage {
		t.Fatalf("mention message = %q, want %q", command.Message, wantMessage)
	}

	if command.Mention == nil {
		t.Fatal("mention command target = nil")
	}

	if command.Mention.UserID != wantUserID || command.Mention.Nickname != wantNickname {
		t.Fatalf("mention target = %+v, want user %d nickname %q", command.Mention, wantUserID, wantNickname)
	}
}

func equalStringSlices(a, b []string) bool {
	if len(a) != len(b) {
		return false
	}

	for i := range a {
		if a[i] != b[i] {
			return false
		}
	}

	return true
}

func TestServiceAppliesPlaintextRendererBeforeReplyAndPersist(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{}
	generator := &stubGenerator{reply: "# 제목\n- **강조** 항목\n> 인용\n$\\frac{x+1}{\\sqrt{2}}$"}
	replier := &stubReplier{}
	svc := newTestService(t, sessions, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, AnswerRenderer: plaintext.Render})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskTestCommand, Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID}})

	if len(replier.messages) != 1 {
		t.Fatalf("reply count = %d, want 1", len(replier.messages))
	}

	if got := sessions.appendedAnswer; got != "# 제목\n- **강조** 항목\n> 인용\n$\\frac{x+1}{\\sqrt{2}}$" {
		t.Fatalf("persisted answer = %q, want raw answer", got)
	}

	for _, want := range []string{testTitleHeading, "⦁ **강조** 항목", "`‖ 인용`", "(x + 1)/√(2)"} {
		if !strings.Contains(replier.messages[0], want) {
			t.Fatalf("reply = %q, want substring %q", replier.messages[0], want)
		}
	}
}

func TestServiceSkipsUsageReplyForBannedUser(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "ok"}, replier, allowGuard{}, metrics, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, BannedUserIDs: []string{testBannedUser}})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskBare, Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: testBannedUser}})

	if len(replier.messages) != 0 || metrics.ignored != 1 || metrics.askAccepted != 0 {
		t.Fatalf("messages=%#v ignored=%d askAccepted=%d", replier.messages, metrics.ignored, metrics.askAccepted)
	}
}

func TestServiceSkipsAskForBannedUser(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: "ok"}
	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, metrics, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, BannedUserIDs: []string{testBannedUser}})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskCommand, Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: testBannedUser}})

	if generator.calls != 0 || len(replier.messages) != 0 || metrics.ignored != 1 || metrics.askAccepted != 0 {
		t.Fatalf("generator=%d messages=%#v ignored=%d askAccepted=%d", generator.calls, replier.messages, metrics.ignored, metrics.askAccepted)
	}
}

func TestServiceGenerationFailureUsesDetachedReplyContext(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{err: errors.New("boom")}
	replier := &ctxAwareReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	ctx, cancel := context.WithCancel(t.Context())
	cancel()
	handleIrisMessage(ctx, svc, &webhook.Message{Msg: testAskCommand, Room: captureTestRoomID})

	if generator.calls != 1 || len(replier.messages) != 1 || replier.messages[0] != testGenerationFailedMessage {
		t.Fatalf("generator=%d messages=%#v", generator.calls, replier.messages)
	}
}

func TestServiceGenerationFailureLogIncludesSafeContext(t *testing.T) {
	t.Parallel()

	var buf bytes.Buffer

	logger := slog.New(slog.NewJSONHandler(&buf, nil))
	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{err: context.DeadlineExceeded},
		&stubReplier{},
		allowGuard{},
		nil,
		Options{GenerationTimeout: 2 * time.Second, AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}},
	)

	svc.logger = logger

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!질문 아주 긴 질문은 아니지만 실패 로그에 preview만 남아야 합니다", Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID}})

	entries := logEntries(t, &buf)
	if len(entries) < 2 {
		t.Fatalf("expected parse + failure logs, got %d", len(entries))
	}

	failure := entries[len(entries)-1]
	if failure["msg"] != testGenerationFailedMessage {
		t.Fatalf("msg = %#v", failure["msg"])
	}

	if failure["failure_class"] != "deadline_exceeded" {
		t.Fatalf("failure_class = %#v", failure["failure_class"])
	}

	if failure["generation_timeout"] == nil {
		t.Fatalf("generation_timeout missing: %#v", failure)
	}

	if _, exists := failure["question_text"]; exists {
		t.Fatalf("question_text should not be logged: %#v", failure["question_text"])
	}

	if _, exists := failure["question_hash"]; exists {
		t.Fatalf("question_hash should not be logged: %#v", failure["question_hash"])
	}

	if _, exists := failure["question_preview"]; exists {
		t.Fatalf("question_preview should not be logged: %#v", failure["question_preview"])
	}
}
