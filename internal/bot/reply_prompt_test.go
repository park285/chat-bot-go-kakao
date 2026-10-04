package bot

import (
	"context"
	"strconv"
	"strings"
	"testing"
	"unicode/utf8"

	"github.com/park285/iris-client-go/v3/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestReferencedReplyText(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name        string
		messageType string
		attachment  string
		want        string
		truncated   bool
	}{
		{
			name:        "numeric text type",
			messageType: image.ReplyMessageType,
			attachment:  `{"src_type":1,"srcLogId":"source-1","src_message":"[workspace]\nmembers = [\"iris-runtime\"]"}`,
			want:        "[workspace]\nmembers = [\"iris-runtime\"]",
		},
		{
			name:        "string text type",
			messageType: " " + image.ReplyMessageType + " ",
			attachment:  `{"src_type":"1","srcLogId":"source-2","src_message":" quoted text "}`,
			want:        "quoted text",
		},
		{
			name:        "retired camel case aliases are rejected",
			messageType: image.ReplyMessageType,
			attachment:  `{"srcType":"1","srcLogId":"source-2","srcMessage":" quoted text "}`,
		},
		{name: "ordinary text message", messageType: image.ImageMessageType, attachment: `{"src_type":1,"src_message":"quoted"}`},
		{name: "image reply text", messageType: image.ReplyMessageType, attachment: `{"src_type":2,"src_message":"photo"}`, want: "photo"},
		{name: "blank source", messageType: image.ReplyMessageType, attachment: `{"src_type":1,"src_message":"  "}`},
		{name: "malformed attachment", messageType: image.ReplyMessageType, attachment: `{`},
		{name: "missing source type", messageType: image.ReplyMessageType, attachment: `{"src_message":"quoted"}`},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			replyContext := parseReferencedReplyContext(&types.IncomingMessage{Type: tt.messageType, Attachment: tt.attachment})
			got, truncated := boundedReferencedReplyText(replyContext.SourceText)

			if got != tt.want || truncated != tt.truncated {
				t.Fatalf("referencedReplyText() = (%q, %t), want (%q, %t)", got, truncated, tt.want, tt.truncated)
			}
		})
	}
}

func TestReferencedReplyTextBoundsQuotedContext(t *testing.T) {
	t.Parallel()

	atLimit := strings.Repeat("가", maxQuotedReplyRunes)
	got, truncated := boundedReferencedReplyText(atLimit)

	if got != atLimit || truncated {
		t.Fatalf("at-limit reply = (runes=%d, truncated=%t), want (%d, false)", utf8.RuneCountInString(got), truncated, maxQuotedReplyRunes)
	}

	overLimit := atLimit + "끝"

	got, truncated = boundedReferencedReplyText(overLimit)

	if utf8.RuneCountInString(got) != maxQuotedReplyRunes || got != atLimit || !truncated {
		t.Fatalf("over-limit reply = (runes=%d, truncated=%t), want (%d, true)", utf8.RuneCountInString(got), truncated, maxQuotedReplyRunes)
	}
}

func quotedTextAttachment(text string) string {
	return `{"src_type":1,"src_message":` + strconv.Quote(text) + `}`
}

func TestServiceAskIncludesReferencedReplyText(t *testing.T) {
	t.Parallel()

	const (
		sourceText = "[workspace]\nmembers = [\"iris-runtime\", \"iris-bridge-core\"]"
		question   = "이거 풀어서 설명"
	)

	sessions := &stubSessionStore{}
	generator := &stubGenerator{reply: structuredAnswerPayload(t, testActionAnswer)}
	replier := &stubReplier{}
	svc := newTestService(t, sessions, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{})

	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  "!질문 " + question,
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			UserID:     captureTestUserID,
			Type:       "26",
			Attachment: `{"srcLogId":"source-text","src_type":1,"src_message":"[workspace]\nmembers = [\"iris-runtime\", \"iris-bridge-core\"]"}`,
		},
	})

	wantPrompt := quotedReplyHeader + "\n" + sourceText + "\n\n" + currentQuestionHeader + "\n" + question
	if sessions.appendedPrompt != wantPrompt {
		t.Fatalf("persisted prompt = %q, want %q", sessions.appendedPrompt, wantPrompt)
	}

	if len(generator.input.Messages) == 0 {
		t.Fatal("generator received no prompt messages")
	}

	last := generator.input.Messages[len(generator.input.Messages)-1]
	if last.Content != wantPrompt {
		t.Fatalf("generator user prompt = %q, want %q", last.Content, wantPrompt)
	}
}

func TestServiceAskIncludesMatchingThreadReferenceInPersistedPrompt(t *testing.T) {
	t.Parallel()

	const question = "내 질문만 설명"

	sessions := &stubSessionStore{}
	generator := &stubGenerator{reply: structuredAnswerPayload(t, testActionAnswer)}
	svc := newTestService(t, sessions, &stubUserPreferences{}, generator, &stubReplier{}, allowGuard{}, nil, Options{})

	svc.HandleIncoming(withInlineCommandJobs(t.Context()), &types.IncomingMessage{
		Text:               "!질문 " + question,
		RoomID:             captureTestRoomID,
		UserID:             "different-thread-user",
		ThreadID:           captureTestThreadID,
		ThreadScope:        2,
		Type:               "1",
		Attachment:         `{"src_type":"1","srcLogId":"` + captureTestThreadID + `","src_message":"다른 사용자의 thread 원문"}`,
		CanonicalMessageID: "message:implicit-thread-isolation",
	})

	wantPrompt := quotedReplyHeader + "\n다른 사용자의 thread 원문\n\n" + currentQuestionHeader + "\n" + question
	if sessions.appendedPrompt != wantPrompt {
		t.Fatalf("persisted prompt = %q, want %q", sessions.appendedPrompt, wantPrompt)
	}

	if len(generator.input.Messages) == 0 {
		t.Fatal("generator received no prompt messages")
	}

	if got := generator.input.Messages[len(generator.input.Messages)-1].Content; got != wantPrompt {
		t.Fatalf("generator user prompt = %q, want %q", got, wantPrompt)
	}
}

func TestServiceAskImageIncludesReferencedReplyText(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: testActionAnswer}
	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubUserPreferences{},
		generator,
		&stubReplier{},
		allowGuard{},
		nil,
		Options{},
	)

	svc.downloadImageFn = func(_ context.Context, imageURL string) (*types.ImageDownloadResult, error) {
		return &types.ImageDownloadResult{Data: []byte(imageURL), MIMEType: testMIMEImageJPEG}, nil
	}

	svc.HandleIncoming(withInlineCommandJobs(t.Context()), &types.IncomingMessage{
		Text:       "!질문 이미지 동일조건으로 비교",
		RoomID:     captureTestRoomID,
		UserID:     captureTestUserID,
		Type:       image.ReplyMessageType,
		Attachment: `{"src_type":"27","src_message":"비교 대상","src_images":[{"url":"https://dn-m.talk.kakao.com/source.jpg"}]}`,
	})

	if generator.calls != 1 || len(generator.input.InputImages) != 1 {
		t.Fatalf("generator calls = %d, images = %d", generator.calls, len(generator.input.InputImages))
	}

	wantPrompt := "[답장한 원문]\n비교 대상\n\n[답장 이미지: 1개]\n\n[현재 질문]\n동일조건으로 비교"
	last := generator.input.Messages[len(generator.input.Messages)-1]

	if last.Content != wantPrompt {
		t.Fatalf("prompt = %q, want %q", last.Content, wantPrompt)
	}
}

func TestApplyQuotedReplyMarksTruncatedContext(t *testing.T) {
	t.Parallel()

	parsed := parse.ParseCommand("!질문 설명해줘")
	replyContext := parseReferencedReplyContext(&types.IncomingMessage{
		Type:       image.ReplyMessageType,
		Attachment: quotedTextAttachment(strings.Repeat("가", maxQuotedReplyRunes+1)),
	})
	applyReferencedReplyContext(&parsed, replyContext)

	if !strings.HasPrefix(parsed.Prompt, truncatedQuotedReplyHeader+"\n") {
		t.Fatalf("prompt prefix = %q, want truncated reply header", parsed.Prompt[:min(len(parsed.Prompt), 80)])
	}

	if !strings.HasSuffix(parsed.Prompt, "\n\n"+currentQuestionHeader+"\n설명해줘") {
		t.Fatalf("prompt suffix missing current question: %q", parsed.Prompt[len(parsed.Prompt)-min(len(parsed.Prompt), 80):])
	}
}

func TestServiceAskGuardsCombinedReplyContext(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: testActionAnswer}
	replier := &stubReplier{}
	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubUserPreferences{},
		generator,
		replier,
		pairGuard{first: "quoted sentinel", second: "current sentinel"},
		nil,
		Options{},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  "!질문 current sentinel",
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			UserID:     captureTestUserID,
			Type:       "26",
			Attachment: `{"src_type":"1","src_message":"quoted sentinel"}`,
		},
	})

	if generator.calls != 0 {
		t.Fatalf("generator calls = %d, want 0 for blocked combined prompt", generator.calls)
	}

	if len(replier.messages) != 1 || !strings.Contains(replier.messages[0], "safety_blocked") {
		t.Fatalf("replies = %#v, want safety block reply", replier.messages)
	}
}
