package bot

import (
	"context"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/convert"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

type stubMarkdownReplier struct {
	calls    int
	messages []string
	commands []MarkdownReplyCommand
	err      error
}

func (s *stubMarkdownReplier) SendMarkdownReply(_ context.Context, command MarkdownReplyCommand) error {
	s.calls++

	s.messages = append(s.messages, command.Markdown)
	s.commands = append(s.commands, command)

	return s.err
}

func TestHandleConvertTipCommand(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newTestService(t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: "ok"},
		replier,
		allowGuard{},
		metrics,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}},
	)

	meta := &messageContext{RoomID: captureTestRoomID}
	(convert.Controller{Deps: svc.convertDepsVal()}).HandleConvertTipCommand(t.Context(), convertMetaFrom(meta), parse.ParsedCommand{})

	assertSingleReply(t, replier.messages, "convert_usage")

	if metrics.usageReplies != 1 {
		t.Fatalf("usageReplies = %d, want 1", metrics.usageReplies)
	}
}

func TestHandleConvertTipCommand_Banned(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newTestService(t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: "ok"},
		replier,
		allowGuard{},
		metrics,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, BannedUserIDs: []string{"banned-1"}},
	)

	meta := &messageContext{RoomID: captureTestRoomID, UserID: "banned-1"}
	(convert.Controller{Deps: svc.convertDepsVal()}).HandleConvertTipCommand(t.Context(), convertMetaFrom(meta), parse.ParsedCommand{})

	assertNoReplies(t, replier.messages)

	if metrics.ignored != 1 {
		t.Fatalf("ignored = %d, want 1", metrics.ignored)
	}
}

func TestHandleConvertCommand_Banned(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newTestService(t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: "ok"},
		replier,
		allowGuard{},
		metrics,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, BannedUserIDs: []string{"banned-1"}},
	)

	meta := &messageContext{RoomID: captureTestRoomID, UserID: "banned-1"}
	(convert.Controller{Deps: svc.convertDepsVal()}).HandleConvertCommand(t.Context(), convertMetaFrom(meta), parse.ParsedCommand{Prompt: "# 제목"})

	assertNoReplies(t, replier.messages)

	if metrics.ignored != 1 {
		t.Fatalf("ignored = %d, want 1", metrics.ignored)
	}
}

func TestHandleConvertCommand_UsesMarkdownReplier(t *testing.T) {
	t.Parallel()

	mdReplier := &stubMarkdownReplier{}
	plainReplier := &stubReplier{}
	svc := newTestService(t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: "ok"},
		plainReplier,
		allowGuard{},
		nil,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, MarkdownReplier: mdReplier},
	)

	meta := &messageContext{RoomID: captureTestRoomID, ThreadID: captureTestThreadID, ThreadScope: 2}
	(convert.Controller{Deps: svc.convertDepsVal()}).HandleConvertCommand(t.Context(), convertMetaFrom(meta), parse.ParsedCommand{Prompt: "# 제목\n**굵게**"})

	// 마크다운 리플라이어로 전송되어야 한다.
	if len(mdReplier.messages) != 1 {
		t.Fatalf("markdown replier count = %d, want 1", len(mdReplier.messages))
	}

	// 일반 리플라이어로는 전송되지 않아야 한다.
	assertNoReplies(t, plainReplier.messages)

	reply := mdReplier.messages[0]

	for _, want := range []string{testTitleHeading, "**굵게**"} {
		if !strings.Contains(reply, want) {
			t.Fatalf("reply = %q, want substring %q", reply, want)
		}
	}

	// thread 정보가 전달되어야 한다.
	cmd := mdReplier.commands[0]
	if cmd.RoomID != captureTestRoomID || cmd.ThreadID != captureTestThreadID || cmd.ThreadScope != 2 {
		t.Fatalf("command = %+v, want room=room-1 thread=thread-1 scope=2", cmd)
	}
}

func TestHandleConvertCommand_FallsBackToPlainReply(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newTestService(t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: "ok"},
		replier,
		allowGuard{},
		nil,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}},
	)

	meta := &messageContext{RoomID: captureTestRoomID}
	(convert.Controller{Deps: svc.convertDepsVal()}).HandleConvertCommand(t.Context(), convertMetaFrom(meta), parse.ParsedCommand{Prompt: "# 제목\n**굵게**"})

	// MarkdownReplier가 nil이면 일반 replier로 폴백한다.
	if len(replier.messages) != 1 {
		t.Fatalf("reply count = %d, want 1", len(replier.messages))
	}

	reply := replier.messages[0]

	for _, want := range []string{testTitleHeading, "**굵게**"} {
		if !strings.Contains(reply, want) {
			t.Fatalf("reply = %q, want substring %q", reply, want)
		}
	}
}

func TestHandleConvertCommand_ComplexMarkdown(t *testing.T) {
	t.Parallel()

	mdReplier := &stubMarkdownReplier{}
	svc := newTestService(t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: "ok"},
		&stubReplier{},
		allowGuard{},
		nil,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, MarkdownReplier: mdReplier},
	)

	input := "# 제목\n- **항목 1**\n- 항목 2\n> 인용문\n~~취소선~~"
	meta := &messageContext{RoomID: captureTestRoomID}
	(convert.Controller{Deps: svc.convertDepsVal()}).HandleConvertCommand(t.Context(), convertMetaFrom(meta), parse.ParsedCommand{Prompt: input})

	if len(mdReplier.messages) != 1 {
		t.Fatalf("reply count = %d, want 1", len(mdReplier.messages))
	}

	reply := mdReplier.messages[0]

	for _, want := range []string{testTitleHeading, "⦁ **항목 1**", "⦁ 항목 2", "`‖ 인용문`"} {
		if !strings.Contains(reply, want) {
			t.Fatalf("reply = %q, want substring %q", reply, want)
		}
	}

	// 취소선은 유니코드 combining strikethrough로 변환된다.
	if !strings.Contains(reply, "\u0336") {
		t.Fatalf("reply = %q, want strikethrough combining character", reply)
	}
}
