package bot

import (
	"context"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	canonicalType27Attachment              = `{"src_type":"27","srcLogId":"source-rich","src_message":"비교 대상","src_images":[{"url":"https://dn-m.talk.kakao.com/one.jpg"},{"url":"https://dn-m.talk.kakao.com/two.jpg"}],"src_images_truncated":false}`
	canonicalType71Attachment              = `{"src_type":"71","srcLogId":"source-search","src_message":"검색 결과 원문","src_images":[{"url":"https://search1.kakaocdn.net/first-thumbnail.jpg"},{"url":"https://search1.kakaocdn.net/second-thumbnail.jpg"}],"src_images_truncated":false}`
	canonicalType71ThumbnailOnlyAttachment = `{"src_type":71,"srcLogId":"source-search","src_images":[{"url":"https://search1.kakaocdn.net/thumbnail-only.jpg"}],"src_images_truncated":false}`
	askCompareCommand                      = "!질문 비교"
)

func TestReferencedSourceTypeCompatibility(t *testing.T) {
	t.Parallel()

	for _, sourceType := range []string{"1", "2", "27", "71"} {
		for _, raw := range []string{sourceType, `"` + sourceType + `"`} {
			if got := referencedSourceType([]byte(raw)); got != sourceType {
				t.Fatalf("referencedSourceType(%q) = %q, want %q", raw, got, sourceType)
			}
		}
	}
}

func TestReferencedSourceLogIDValue(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name string
		raw  string
		want string
	}{
		{name: "canonical", raw: `"source-1"`, want: "source-1"},
		{name: "trimmed", raw: `" source-2 "`, want: "source-2"},
		{name: "absent"},
		{name: "non-string fails closed", raw: `42`},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			if got := referencedSourceLogIDValue([]byte(tt.raw)); got != tt.want {
				t.Fatalf("referencedSourceLogIDValue(%q) = %q, want %q", tt.raw, got, tt.want)
			}
		})
	}
}

// TestParseReferencedReplyContextRejectsRetiredAliases는 Iris가 내보내지 않는 대체 이름(srcType·src_logId·srcMessage)이
// 조용히 무시되거나 canonical 값 대신 선택되지 않고, 참조 wire 전체가 디코드 거절되는지 고정한다.
func TestParseReferencedReplyContextRejectsRetiredAliases(t *testing.T) {
	t.Parallel()

	for _, attachment := range []string{
		`{"srcType":"1","srcLogId":"source-2","srcMessage":" quoted text "}`,
		`{"src_type":"1","src_logId":"source-1","src_message":"quoted"}`,
		`{"src_type":"1","srcLogId":"source-1","src_message":"quoted","srcMessage":null}`,
		`{"src_type":"2","srcType":"2","src_attachment":"{\"url\":\"https://dn-m.talk.kakao.com/source.jpg\"}"}`,
	} {
		got := parseReferencedReplyContext(&types.IncomingMessage{Type: image.ReplyMessageType, Attachment: attachment})
		if !got.Applicable || got.SourceType != "" || got.SourceLogID != "" || got.SourceText != "" || len(got.ImageURLs) != 0 || got.VisualDeclared {
			t.Fatalf("parseReferencedReplyContext(%s) = %#v, want rejected wire without source fields", attachment, got)
		}
	}
}

// srcLogId가 없는 type 2는 원문만 남기고 이미지 사용 불가로 처리한다.
func TestParseReferencedReplyContextType2UnavailableWithoutMarker(t *testing.T) {
	t.Parallel()

	for _, attachment := range []string{
		`{"src_type":"2","src_message":"답장 원문","src_images":[],"src_images_truncated":true}`,
		`{"src_type":"2","src_message":"답장 원문","src_attachment":"{\"url\":\"https://dn-m.talk.kakao.com/old.jpg\"}"}`,
		`{"src_type":"2","src_message":"답장 원문","src_images":[{"url":"https://dn-m.talk.kakao.com/guessed.jpg"}]}`,
	} {
		t.Run(attachment, func(t *testing.T) {
			t.Parallel()

			got := parseReferencedReplyContext(&types.IncomingMessage{Type: image.ReplyMessageType, Attachment: attachment})
			if got.SourceType != "2" || got.SourceText != "답장 원문" || !got.VisualDeclared || !got.Truncated ||
				len(got.ImageURLs) != 0 || len(got.ImageSources) != 0 {
				t.Fatalf("type 2 unavailable context = %#v", got)
			}
		})
	}
}

func TestParseReferencedReplyContextType2CanonicalMedia(t *testing.T) {
	t.Parallel()

	generation := int64(0)
	rawSourceLogID := int64(101)
	sourceLogID := int64(202)
	message := &types.IncomingMessage{
		RoomID:             "505",
		ChatLogID:          "404",
		MessageID:          "outer-type2-message",
		SourceGenerationID: &generation,
		RawSourceLogID:     &rawSourceLogID,
		SourceLogID:        &sourceLogID,
		Type:               image.ReplyMessageType,
		Attachment:         `{"src_type":"2","srcLogId":"303","src_message":"답장 원문","src_media":{"version":1,"type":"2","count":1,"items":[{"index":0}]}}`,
	}

	got := parseReferencedReplyContext(message)
	if got.SourceType != "2" || got.SourceLogID != "303" || got.SourceText != "답장 원문" ||
		!got.MediaDeclared || !got.VisualDeclared || got.Truncated || len(got.ImageSources) != 1 || len(got.ImageURLs) != 0 {
		t.Fatalf("canonical type 2 context = %#v", got)
	}
}

func TestParseReferencedReplyContextType71CanonicalImages(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name       string
		attachment string
		wantText   string
		wantURLs   []string
	}{
		{
			name:       "ordered canonical thumbnails preserve order",
			attachment: canonicalType71Attachment,
			wantText:   "검색 결과 원문",
			wantURLs: []string{
				"https://search1.kakaocdn.net/first-thumbnail.jpg",
				"https://search1.kakaocdn.net/second-thumbnail.jpg",
			},
		},
		{
			name:       "thumbnail only",
			attachment: canonicalType71ThumbnailOnlyAttachment,
			wantURLs:   []string{"https://search1.kakaocdn.net/thumbnail-only.jpg"},
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := parseReferencedReplyContext(&types.IncomingMessage{
				Type:       image.ReplyMessageType,
				Attachment: tt.attachment,
			})

			if !got.Applicable || !got.ExplicitReply || got.SourceType != "71" ||
				got.SourceText != tt.wantText || !got.VisualDeclared || got.Truncated {
				t.Fatalf("reference metadata = %#v", got)
			}

			if strings.Join(got.ImageURLs, "\n") != strings.Join(tt.wantURLs, "\n") {
				t.Fatalf("image URLs = %#v, want %#v", got.ImageURLs, tt.wantURLs)
			}
		})
	}
}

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

	for _, sourceType := range []string{"27", "71"} {
		attachment := `{"src_type":"` + sourceType + `","src_images":[` + strings.Join(append(images, images[0]), ",") + `]}`
		got := parseReferencedReplyContext(&types.IncomingMessage{Type: image.ReplyMessageType, Attachment: attachment})

		if len(got.ImageURLs) != 0 || !got.Truncated {
			t.Fatalf("source type %s partial context = %#v, want fail-closed empty images", sourceType, got)
		}
	}
}

func TestServiceGroundsCanonicalTextAndImagesForExplicitReply(t *testing.T) {
	sources := []struct {
		name       string
		attachment string
		wantPrompt string
		wantURLs   []string
	}{
		{
			name:       "type 27",
			attachment: canonicalType27Attachment,
			wantPrompt: "[답장한 원문]\n비교 대상\n\n[답장 이미지: 2개]\n\n[현재 질문]\n동일조건으로 비교",
			wantURLs: []string{
				"https://dn-m.talk.kakao.com/one.jpg",
				"https://dn-m.talk.kakao.com/two.jpg",
			},
		},
		{
			name:       "type 71",
			attachment: canonicalType71Attachment,
			wantPrompt: "[답장한 원문]\n검색 결과 원문\n\n[답장 이미지: 2개]\n\n[현재 질문]\n동일조건으로 비교",
			wantURLs: []string{
				"https://search1.kakaocdn.net/first-thumbnail.jpg",
				"https://search1.kakaocdn.net/second-thumbnail.jpg",
			},
		},
	}

	for _, source := range sources {
		t.Run(source.name, func(t *testing.T) {
			assertCanonicalReferenceGrounding(t, source.attachment, source.wantPrompt, source.wantURLs)
		})
	}
}

func assertCanonicalReferenceGrounding(
	t *testing.T,
	attachment string,
	wantPrompt string,
	wantURLs []string,
) {
	t.Helper()

	message := &types.IncomingMessage{
		Text:       "!질문 동일조건으로 비교",
		RoomID:     captureTestRoomID,
		UserID:     captureTestUserID,
		Type:       image.ReplyMessageType,
		Attachment: attachment,
	}

	generator := &stubGenerator{reply: testActionAnswer}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, &stubReplier{}, allowGuard{}, nil, Options{})

	svc.downloadImageFn = func(_ context.Context, imageURL string) (*types.ImageDownloadResult, error) {
		return &types.ImageDownloadResult{Data: []byte(imageURL), MIMEType: testMIMEImageJPEG}, nil
	}

	svc.HandleIncoming(withInlineCommandJobs(t.Context()), message)

	if generator.calls != 1 || len(generator.input.InputImages) != len(wantURLs) {
		t.Fatalf("generator calls = %d, images = %d", generator.calls, len(generator.input.InputImages))
	}

	for index, wantURL := range wantURLs {
		if string(generator.input.InputImages[index].Data) != wantURL {
			t.Fatalf("input images = %#v", generator.input.InputImages)
		}
	}

	last := generator.input.Messages[len(generator.input.Messages)-1]

	if last.Content != wantPrompt {
		t.Fatalf("prompt = %q, want %q", last.Content, wantPrompt)
	}
}

func TestServiceGroundsMatchingThreadTextWithoutCompositeImages(t *testing.T) {
	t.Parallel()

	for _, source := range []struct {
		threadID   string
		attachment string
	}{
		{threadID: "source-rich", attachment: canonicalType27Attachment},
		{threadID: "source-search", attachment: canonicalType71Attachment},
		{threadID: "source-rich", attachment: `{"src_type":"27","srcLogId":"source-rich","src_message":"비교 대상","src_images":[],"src_images_truncated":false}`},
		{threadID: "source-search", attachment: `{"src_type":"71","srcLogId":"source-search","src_message":"검색 결과 원문","src_images":[],"src_images_truncated":false}`},
	} {
		generator := &stubGenerator{reply: testActionAnswer}
		svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, &stubReplier{}, allowGuard{}, nil, Options{})

		svc.HandleIncoming(withInlineCommandJobs(t.Context()), &types.IncomingMessage{
			Text:        "!질문 동일조건으로 비교",
			RoomID:      captureTestRoomID,
			UserID:      captureTestUserID,
			Type:        "1",
			ThreadID:    source.threadID,
			ThreadScope: 3,
			Attachment:  source.attachment,
		})

		if generator.calls != 1 || len(generator.input.InputImages) != 0 {
			t.Fatalf("implicit thread generation = calls:%d images:%d, want 1/0", generator.calls, len(generator.input.InputImages))
		}

		last := generator.input.Messages[len(generator.input.Messages)-1]
		wantText := "비교 대상"

		if source.threadID == "source-search" {
			wantText = "검색 결과 원문"
		}

		wantPrompt := quotedReplyHeader + "\n" + wantText + "\n\n" + currentQuestionHeader + "\n동일조건으로 비교"
		if last.Content != wantPrompt {
			t.Fatalf("thread prompt = %q, want %q", last.Content, wantPrompt)
		}
	}
}

func TestServiceGroundsType71ThumbnailOnly(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: testActionAnswer}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, &stubReplier{}, allowGuard{}, nil, Options{})

	svc.downloadImageFn = func(_ context.Context, imageURL string) (*types.ImageDownloadResult, error) {
		return &types.ImageDownloadResult{Data: []byte(imageURL), MIMEType: testMIMEImageJPEG}, nil
	}

	svc.HandleIncoming(withInlineCommandJobs(t.Context()), &types.IncomingMessage{
		Text:       askCompareCommand,
		RoomID:     captureTestRoomID,
		UserID:     captureTestUserID,
		Type:       image.ReplyMessageType,
		Attachment: canonicalType71ThumbnailOnlyAttachment,
	})

	if generator.calls != 1 || len(generator.input.InputImages) != 1 {
		t.Fatalf("generator calls = %d, images = %d", generator.calls, len(generator.input.InputImages))
	}

	last := generator.input.Messages[len(generator.input.Messages)-1]
	wantPrompt := "[답장 이미지: 1개]\n\n[현재 질문]\n비교"

	if last.Content != wantPrompt {
		t.Fatalf("prompt = %q, want %q", last.Content, wantPrompt)
	}
}

func TestServiceFailsClosedWhenType27HasNoUsableImages(t *testing.T) {
	generator := &stubGenerator{reply: testActionAnswer}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{})
	svc.HandleIncoming(withInlineCommandJobs(t.Context()), &types.IncomingMessage{
		Text: askCompareCommand, RoomID: captureTestRoomID, UserID: captureTestUserID, Type: image.ReplyMessageType,
		Attachment: `{"src_type":"27","src_message":"비교 대상","src_images":[],"src_images_truncated":false}`,
	})

	if generator.calls != 0 {
		t.Fatalf("generator calls = %d, want 0", generator.calls)
	}

	assertSingleReply(t, replier.messages, "image_reference_unavailable")
}

func TestServiceFailsClosedWhenType2SourceIDUnavailable(t *testing.T) {
	generator := &stubGenerator{reply: testActionAnswer}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{})
	svc.HandleIncoming(withInlineCommandJobs(t.Context()), &types.IncomingMessage{
		Text:       askCompareCommand,
		RoomID:     captureTestRoomID,
		UserID:     captureTestUserID,
		Type:       image.ReplyMessageType,
		Attachment: `{"src_type":"2","src_message":"비교 대상","src_images":[],"src_images_truncated":true}`,
	})

	if generator.calls != 0 {
		t.Fatalf("generator calls = %d, want 0", generator.calls)
	}

	assertSingleReply(t, replier.messages, "image_reference_unavailable")
}

func TestServiceFailsClosedWhenType71CanonicalImagesUnavailable(t *testing.T) {
	attachment := `{"src_type":"71","src_message":"검색 결과 원문","src_images":[],"src_images_truncated":false,` +
		`"C":{"THL":[{"TH":{"THU":"https://raw.example/thumb.jpg"}}]},"P":{"L":"https://raw.example/other.jpg"}}`
	generator := &stubGenerator{reply: testActionAnswer}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{})
	svc.HandleIncoming(withInlineCommandJobs(t.Context()), &types.IncomingMessage{
		Text: askCompareCommand, RoomID: captureTestRoomID, UserID: captureTestUserID,
		Type: image.ReplyMessageType, Attachment: attachment,
	})

	if generator.calls != 0 {
		t.Fatalf("generator calls = %d, want 0", generator.calls)
	}

	assertSingleReply(t, replier.messages, "image_reference_unavailable")
}

func TestServiceFailsClosedWhenMalformedReferencedMediaAttachment(t *testing.T) {
	tests := []struct {
		name       string
		attachment string
	}{
		{
			name:       "truncated marker",
			attachment: `{"src_type":"2","srcLogId":"900","src_media":`,
		},
		{
			name:       "duplicate marker with truncated value",
			attachment: `{"src_type":"2","srcLogId":"900","src_media":{"version":1,"type":"2","count":1,"items":[{"index":0}]},"src_media":`,
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			generator := &stubGenerator{reply: testActionAnswer}
			replier := &stubReplier{}
			svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{})
			svc.HandleIncoming(withInlineCommandJobs(t.Context()), &types.IncomingMessage{
				Text: askCompareCommand, RoomID: captureTestRoomID, UserID: captureTestUserID,
				Type: image.ReplyMessageType, Attachment: tt.attachment,
			})

			if generator.calls != 0 {
				t.Fatalf("generator calls = %d, want 0", generator.calls)
			}

			assertSingleReply(t, replier.messages, "image_reference_unavailable")
		})
	}
}
