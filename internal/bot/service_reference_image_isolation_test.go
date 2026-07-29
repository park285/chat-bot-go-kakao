package bot

import (
	"context"
	"errors"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestImplicitThreadReferenceDoesNotRouteQuestionImage(t *testing.T) {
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
			ImageURLs:       []string{"https://example.test/foreign.jpg"},
			VisualDeclared:  true,
		},
	)

	if handled || downloadCalls != 0 {
		t.Fatalf("implicit thread question image route = handled:%t downloads:%d, want false/0", handled, downloadCalls)
	}
}
