package bot

import (
	"context"
	"errors"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestMismatchedThreadSourceDoesNotRouteQuestionImage(t *testing.T) {
	t.Parallel()

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubUserPreferences{},
		&stubGenerator{},
		&stubReplier{},
		allowGuard{},
		nil,
		Options{},
	)

	downloadCalls := 0

	svc.downloadImageFn = func(context.Context, string) (*image.ImageDownloadResult, error) {
		downloadCalls++

		return nil, errors.New("unexpected referenced image download")
	}

	handled := svc.handleIncomingReferencedImage(
		t.Context(),
		&types.IncomingMessage{Type: "1", ThreadID: captureTestThreadID, ThreadScope: 2},
		&types.MessageContext{RoomID: captureTestRoomID, UserID: "different-thread-user", ThreadID: captureTestThreadID, ThreadScope: 2},
		parse.ParsedCommand{Accepted: true, Kind: parse.CommandAskImage, Prompt: "현재 질문"},
		referencedReplyContext{
			Applicable:      true,
			ThreadReference: true,
			SourceType:      "2",
			SourceLogID:     "different-thread",
			ImageURLs:       []string{"https://example.test/foreign.jpg"},
			VisualDeclared:  true,
		},
	)

	if handled || downloadCalls != 0 {
		t.Fatalf("implicit thread question image route = handled:%t downloads:%d, want false/0", handled, downloadCalls)
	}
}

func TestCanonicalOpenThreadSourceImageRoutesQuestionImage(t *testing.T) {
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

	const imageURL = "https://dn-m.talk.kakao.com/thread-source.jpg"

	svc.downloadImageFn = func(_ context.Context, gotURL string) (*image.ImageDownloadResult, error) {
		if gotURL != imageURL {
			t.Fatalf("download URL = %q, want canonical thread source", gotURL)
		}

		return &image.ImageDownloadResult{Data: []byte(gotURL), MIMEType: testMIMEImageJPEG}, nil
	}

	svc.HandleIncoming(withInlineCommandJobs(t.Context()), &types.IncomingMessage{
		Text:        "!질문 이 이미지 보여?",
		RoomID:      captureTestRoomID,
		UserID:      captureTestUserID,
		Type:        "1",
		ThreadID:    captureTestThreadID,
		ThreadScope: 3,
		Attachment:  `{"src_type":"2","srcLogId":"` + captureTestThreadID + `","src_attachment":"{\"url\":\"` + imageURL + `\"}"}`,
	})

	if generator.calls != 1 || len(generator.input.InputImages) != 1 {
		t.Fatalf("canonical thread generation = calls:%d images:%d, want 1/1", generator.calls, len(generator.input.InputImages))
	}

	last := generator.input.Messages[len(generator.input.Messages)-1]
	if last.Content != "이 이미지 보여?" {
		t.Fatalf("canonical thread prompt = %q, want current question", last.Content)
	}
}
