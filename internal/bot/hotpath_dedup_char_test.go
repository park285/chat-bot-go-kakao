package bot

import (
	"context"
	"testing"

	"github.com/park285/iris-client-go/v2/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func newHotPathTestService(t *testing.T, replier *stubReplier, metrics *stubMetrics) *Service {
	t.Helper()

	svc := newTestService(t,
		&stubSessionStore{},
		&stubUserPreferences{},
		&stubGenerator{reply: testActionAnswer},
		replier,
		allowGuard{},
		metrics,
		Options{},
	)
	testutil.CloseOnCleanup(t, "svc.Close", svc.Close)

	svc.downloadImageFn = func(context.Context, string) (*image.ImageDownloadResult, error) {
		return &image.ImageDownloadResult{Data: []byte("png-bytes"), MIMEType: testMIMEImagePNG}, nil
	}

	return svc
}

func TestHandleIncomingPlainCommandPathCharacterization(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newHotPathTestService(t, replier, metrics)

	svc.HandleIncoming(withInlineCommandJobs(t.Context()), &types.IncomingMessage{
		Text:   testAskHello,
		RoomID: captureTestRoomID,
		UserID: captureTestUserID,
	})

	if metrics.askAccepted != 1 {
		t.Fatalf("askAccepted = %d, want 1 (plain ask command accepted)", metrics.askAccepted)
	}

	if metrics.ignored != 0 {
		t.Fatalf("ignored = %d, want 0", metrics.ignored)
	}
}

func TestHandleIncomingAttachedImageAskPathCharacterization(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newHotPathTestService(t, replier, metrics)

	svc.HandleIncoming(withInlineCommandJobs(t.Context()), &types.IncomingMessage{
		Text:       "!질문 이 사진 뭐야",
		RoomID:     captureTestRoomID,
		UserID:     captureTestUserID,
		Type:       image.ImageMessageType,
		Attachment: `{"url":"https://dn.kakaocdn.net/x.jpg"}`,
	})

	if metrics.askAccepted != 1 {
		t.Fatalf("askAccepted = %d, want 1 (attached-image ask enqueued)", metrics.askAccepted)
	}
}

func TestIrisMessageHandlerDirectChatAttachedImageAskPathCharacterization(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newHotPathTestService(t, replier, metrics)

	NewIrisMessageHandler(svc).HandleMessage(irisIdentityContext(t), &webhook.Message{
		Msg:  "!질문 이 사진 뭐야",
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			Route:      testPrimaryRoute,
			ChatID:     captureTestRoomID,
			UserID:     captureTestUserID,
			ChatLogID:  "direct-chat-image-log",
			RoomType:   testRoomTypeDirectChat,
			Type:       image.ImageMessageType,
			Attachment: `{"url":"https://dn.kakaocdn.net/direct-chat.jpg"}`,
		},
	})

	if metrics.askAccepted != 1 {
		t.Fatalf("askAccepted = %d, want 1 (DirectChat attached-image ask enqueued once)", metrics.askAccepted)
	}
}

func TestIrisMessageHandlerDirectChatAttachedImageAskContinuesWhenObservationStoreFails(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newHotPathTestService(t, replier, metrics)
	observedImages := newFailOnceObservedImageStore()

	svc.observedImages = observedImages

	NewIrisMessageHandler(svc).HandleMessage(irisIdentityContext(t), &webhook.Message{
		Msg:  "!질문 이 사진 뭐야",
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			Route:      testPrimaryRoute,
			ChatID:     captureTestRoomID,
			UserID:     captureTestUserID,
			ChatLogID:  "direct-chat-image-store-failure-log",
			RoomType:   testRoomTypeDirectChat,
			Type:       image.ImageMessageType,
			Attachment: `{"url":"https://dn.kakaocdn.net/direct-chat-store-failure.jpg"}`,
		},
	})

	if calls := observedImages.calls(); calls != 1 {
		t.Fatalf("observed image store calls = %d, want 1 failed best-effort attempt", calls)
	}

	if metrics.askAccepted != 1 {
		t.Fatalf("askAccepted = %d, want 1 despite DirectChat observation store failure", metrics.askAccepted)
	}
}

func TestHandleIncomingAttachedImageNoCommandPathCharacterization(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newHotPathTestService(t, replier, metrics)

	svc.HandleIncoming(withInlineCommandJobs(t.Context()), &types.IncomingMessage{
		Text:       "그냥 사진",
		RoomID:     captureTestRoomID,
		UserID:     captureTestUserID,
		Type:       image.ImageMessageType,
		Attachment: `{"url":"https://dn.kakaocdn.net/x.jpg"}`,
	})

	if metrics.askAccepted != 0 {
		t.Fatalf("askAccepted = %d, want 0 (no command on attached image)", metrics.askAccepted)
	}

	if metrics.ignored != 0 {
		t.Fatalf("ignored = %d, want 0 (attached image without command is observed, not ignored-counted)", metrics.ignored)
	}
}

func TestHandleIncomingReferencedImageAskPathCharacterization(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newHotPathTestService(t, replier, metrics)

	svc.HandleIncoming(withInlineCommandJobs(t.Context()), &types.IncomingMessage{
		Text:        "!질문 원본 이미지 분석",
		RoomID:      captureTestRoomID,
		UserID:      captureTestUserID,
		Type:        image.ReplyMessageType,
		Attachment:  `{"src_type":"image","src_url":"https://dn.kakaocdn.net/ref.jpg"}`,
		ThreadID:    captureTestThreadID,
		ThreadScope: 2,
	})

	if metrics.askAccepted != 1 {
		t.Fatalf("askAccepted = %d, want 1 (referenced-image ask enqueued)", metrics.askAccepted)
	}
}

func TestMessageContextMentionAttachmentFallbackCharacterization(t *testing.T) {
	t.Parallel()

	attachment := `{"mentions":[{"user_id":"8691114094424718810","name":"카푸치노","at":[4],"len":4}]}`

	fromAttachment := messageContextFromIncoming(&types.IncomingMessage{
		Text:       "!누구 @카푸치노",
		RoomID:     captureTestRoomID,
		UserID:     testOperatorID,
		Attachment: attachment,
	})

	if len(fromAttachment.Mentions) != 1 {
		t.Fatalf("attachment-only Mentions len = %d, want 1 (fallback parse)", len(fromAttachment.Mentions))
	}

	if got := fromAttachment.Mentions[0]; got.UserID != "8691114094424718810" || got.Nickname != "카푸치노" || got.Len != 4 {
		t.Fatalf("attachment-only Mentions[0] = %#v, want attachment-derived mention", got)
	}

	explicit := messageContextFromIncoming(&types.IncomingMessage{
		Text:       "@x",
		RoomID:     captureTestRoomID,
		UserID:     testOperatorID,
		Attachment: attachment,
		Mentions: []types.IncomingMentionTarget{
			{UserID: "222", Nickname: "fromExplicit", At: []int{0}, Len: 1},
		},
	})

	if len(explicit.Mentions) != 1 {
		t.Fatalf("explicit Mentions len = %d, want 1", len(explicit.Mentions))
	}

	if got := explicit.Mentions[0]; got.UserID != "222" || got.Nickname != "fromExplicit" {
		t.Fatalf("explicit Mentions[0] = %#v, want explicit mention preserved over attachment", got)
	}

	none := messageContextFromIncoming(&types.IncomingMessage{
		Text:   "hello",
		RoomID: captureTestRoomID,
		UserID: testOperatorID,
	})

	if none.Mentions != nil {
		t.Fatalf("no-mention Mentions = %#v, want nil", none.Mentions)
	}

	malformed := messageContextFromIncoming(&types.IncomingMessage{
		Text:       "hello",
		RoomID:     captureTestRoomID,
		UserID:     testOperatorID,
		Attachment: `{not json`,
	})

	if malformed.Mentions != nil {
		t.Fatalf("malformed-attachment Mentions = %#v, want nil", malformed.Mentions)
	}
}

func TestHandleIncomingReferencedImageNonCommandFallsThroughCharacterization(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newHotPathTestService(t, replier, metrics)

	svc.HandleIncoming(withInlineCommandJobs(t.Context()), &types.IncomingMessage{
		Text:        "그냥 답글",
		RoomID:      captureTestRoomID,
		UserID:      captureTestUserID,
		Type:        image.ReplyMessageType,
		Attachment:  `{"src_type":"image","src_url":"https://dn.kakaocdn.net/ref.jpg"}`,
		ThreadID:    captureTestThreadID,
		ThreadScope: 2,
	})

	if metrics.askAccepted != 0 {
		t.Fatalf("askAccepted = %d, want 0 (referenced image without command)", metrics.askAccepted)
	}

	if metrics.ignored != 1 {
		t.Fatalf("ignored = %d, want 1 (referenced non-command falls through to ignored)", metrics.ignored)
	}
}
