package bot

import (
	"context"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const canonicalType27Attachment = `{"src_type":"27","srcLogId":"source-rich","src_message":"비교 대상","src_images":[{"url":"https://dn-m.talk.kakao.com/one.jpg"},{"url":"https://dn-m.talk.kakao.com/two.jpg"}],"src_images_truncated":false}`

func TestParseReferencedReplyContextType27GeneralAndOpen(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name     string
		message  *types.IncomingMessage
		explicit bool
		thread   bool
	}{
		{
			name: "general explicit reply",
			message: &types.IncomingMessage{
				Type: image.ReplyMessageType, Attachment: canonicalType27Attachment,
			},
			explicit: true,
		},
		{
			name: "open thread reply",
			message: &types.IncomingMessage{
				Type: "1", ThreadID: "source-rich", ThreadScope: 3, Attachment: canonicalType27Attachment,
			},
			thread: true,
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := parseReferencedReplyContext(tt.message)
			if !got.Applicable || got.ExplicitReply != tt.explicit || got.ThreadReference != tt.thread {
				t.Fatalf("reference routing = %#v", got)
			}

			if got.SourceType != "27" || got.SourceText != "비교 대상" || !got.VisualDeclared || got.Truncated {
				t.Fatalf("reference metadata = %#v", got)
			}

			if len(got.ImageURLs) != 2 || !strings.HasSuffix(got.ImageURLs[0], "/one.jpg") || !strings.HasSuffix(got.ImageURLs[1], "/two.jpg") {
				t.Fatalf("image URLs = %#v", got.ImageURLs)
			}
		})
	}
}

func TestParseReferencedReplyContextBoundsAndDeduplicatesImages(t *testing.T) {
	t.Parallel()

	images := make([]string, 0, maxReferencedImages+2)
	for index := range maxReferencedImages + 1 {
		images = append(images, `{"url":"https://dn-m.talk.kakao.com/`+string(rune('a'+index))+`.jpg"}`)
	}

	attachment := `{"src_type":"27","src_images":[` + strings.Join(append(images, images[0]), ",") + `]}`
	got := parseReferencedReplyContext(&types.IncomingMessage{Type: image.ReplyMessageType, Attachment: attachment})

	if len(got.ImageURLs) != maxReferencedImages || !got.Truncated {
		t.Fatalf("bounded context = %#v", got)
	}
}

func TestServiceGroundsType27TextAndAllImagesForGeneralAndOpen(t *testing.T) {
	for _, tt := range []struct {
		name    string
		message *types.IncomingMessage
	}{
		{
			name: "general",
			message: &types.IncomingMessage{
				Text: "!질문 동일조건으로 비교", RoomID: captureTestRoomID, UserID: captureTestUserID,
				Type: image.ReplyMessageType, Attachment: canonicalType27Attachment,
			},
		},
		{
			name: "open",
			message: &types.IncomingMessage{
				Text: "!질문 동일조건으로 비교", RoomID: captureTestRoomID, UserID: captureTestUserID,
				Type: "1", ThreadID: "source-rich", ThreadScope: 3, Attachment: canonicalType27Attachment,
			},
		},
	} {
		t.Run(tt.name, func(t *testing.T) {
			generator := &stubGenerator{reply: testActionAnswer}
			svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, &stubReplier{}, allowGuard{}, nil, Options{})

			svc.downloadImageFn = func(_ context.Context, imageURL string) (*image.ImageDownloadResult, error) {
				return &image.ImageDownloadResult{Data: []byte(imageURL), MIMEType: testMIMEImageJPEG}, nil
			}

			svc.HandleIncoming(withInlineCommandJobs(t.Context()), tt.message)

			if generator.calls != 1 || len(generator.input.InputImages) != 2 {
				t.Fatalf("generator calls = %d, images = %d", generator.calls, len(generator.input.InputImages))
			}

			if string(generator.input.InputImages[0].Data) != "https://dn-m.talk.kakao.com/one.jpg" ||
				string(generator.input.InputImages[1].Data) != "https://dn-m.talk.kakao.com/two.jpg" {
				t.Fatalf("input images = %#v", generator.input.InputImages)
			}

			wantPrompt := "[답장한 원문]\n비교 대상\n\n[답장 이미지: 2개]\n\n[현재 질문]\n동일조건으로 비교"
			last := generator.input.Messages[len(generator.input.Messages)-1]

			if last.Content != wantPrompt {
				t.Fatalf("prompt = %q, want %q", last.Content, wantPrompt)
			}
		})
	}
}

func TestServiceFailsClosedWhenType27HasNoUsableImages(t *testing.T) {
	for _, message := range []*types.IncomingMessage{
		{
			Text: "!질문 비교", RoomID: captureTestRoomID, UserID: captureTestUserID, Type: image.ReplyMessageType,
			Attachment: `{"src_type":"27","src_message":"비교 대상","src_images":[],"src_images_truncated":false}`,
		},
		{
			Text: "!질문 비교", RoomID: captureTestRoomID, UserID: captureTestUserID, Type: "1",
			ThreadID: "source-rich", ThreadScope: 3,
			Attachment: `{"src_type":"27","src_message":"비교 대상","src_images":[],"src_images_truncated":false}`,
		},
	} {
		generator := &stubGenerator{reply: testActionAnswer}
		replier := &stubReplier{}
		svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{})
		svc.HandleIncoming(withInlineCommandJobs(t.Context()), message)

		if generator.calls != 0 {
			t.Fatalf("generator calls = %d, want 0", generator.calls)
		}

		assertSingleReply(t, replier.messages, "image_reference_unavailable")
	}
}
