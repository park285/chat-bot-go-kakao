package bot

import (
	"errors"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

func TestHandleDrawImage_QuotaExceeded(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: []byte("img"), MIMEType: testMIMEImagePNG}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	repo := &stubQuotaRepo{usage: 5}
	enforcer := NewQuotaEnforcer(repo, 5, nullLogger())

	opts := Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier: imgReplier}, QuotaEnforcer: enforcer,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, opts)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: testDrawCommand, RoomID: captureTestRoomID, UserID: captureTestUserID,
	})

	assert.Equal(t, 0, imgCreator.calls, "imageCreator must not be called when quota is exceeded")
	assert.Equal(t, []string{"quota_exceeded"}, replier.messages)
	assert.Empty(t, imgReplier.commands)
}

func TestHandleIncomingImageDrawEdit_QuotaExceededDoesNotSendAccepted(t *testing.T) {
	t.Parallel()

	server := newStaticImageServer(t, "image/jpeg", "inline-upload")
	defer server.Close()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("inline-edited"), MIMEType: testMIMEImagePNG,
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	repo := &stubQuotaRepo{usage: 5}
	enforcer := NewQuotaEnforcer(repo, 5, nullLogger())

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true}, QuotaEnforcer: enforcer,
	})

	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text:        "!그림 더 선명하게",
		RoomID:      captureTestRoomID,
		UserID:      captureTestUserID,
		ThreadID:    captureTestThreadID,
		ThreadScope: 2,
		Type:        imageMessageType,
		Attachment:  `{"url":"` + server.URL + `/image.jpg"}`,
	})

	assert.Equal(t, 0, imgCreator.editCalls, "image editor must not be called when quota is exceeded")
	assert.Equal(t, []string{"quota_exceeded"}, replier.messages)
	assert.Empty(t, imgReplier.commands)
}

func TestHandleDrawImage_QuotaExemptRoom_BypassesQuota(t *testing.T) {
	t.Parallel()

	runQuotaExemptDrawTest(t, quotaExemptDrawCase{
		roomID: "room-exempt",
		userID: captureTestUserID,
		want:   "rooms",
		options: func(opts *Options) {
			opts.ImageQuotaExemptRoomIDs = []string{"room-exempt"}
		},
	})
}

func TestHandleDrawImage_QuotaExemptUser_BypassesQuota(t *testing.T) {
	t.Parallel()

	runQuotaExemptDrawTest(t, quotaExemptDrawCase{
		roomID: captureTestRoomID,
		userID: "243338321",
		want:   "users",
		options: func(opts *Options) {
			opts.ImageQuotaExemptUserIDs = []string{"243338321"}
		},
	})
}

func TestHandleDrawImage_QuotaSuccess_ShowsRemaining(t *testing.T) {
	t.Parallel()

	imageData := []byte("fake-png-data")
	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: imageData, MIMEType: testMIMEImagePNG}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	repo := &stubQuotaRepo{usage: 2}
	enforcer := NewQuotaEnforcer(repo, 5, nullLogger())

	opts := Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier: imgReplier}, QuotaEnforcer: enforcer,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, opts)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: testDrawCommand, RoomID: captureTestRoomID, UserID: captureTestUserID,
	})

	assert.Equal(t, 1, imgCreator.calls)
	require.Len(t, imgReplier.commands, 1, "image must be sent")
	assert.Equal(t, []string{testActionDrawAccepted, "quota_remaining"}, replier.messages)
}

func TestHandleDrawImage_QuotaGenerationFailed_ShowsRemaining(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{err: errors.New("gen failed")}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	repo := &stubQuotaRepo{usage: 2}
	enforcer := NewQuotaEnforcer(repo, 5, nullLogger())

	opts := Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier: imgReplier}, QuotaEnforcer: enforcer,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, opts)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: testDrawCommand, RoomID: captureTestRoomID, UserID: captureTestUserID,
	})

	assert.Equal(t, []string{testActionDrawAccepted, "draw_failed", "quota_remaining"}, replier.messages)
	assert.Empty(t, imgReplier.commands)
}

func TestHandleDrawImage_QuotaImageSendFailed_ShowsRemaining(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: testMIMEImagePNG,
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{err: errors.New("send failed")}

	repo := &stubQuotaRepo{usage: 2}
	enforcer := NewQuotaEnforcer(repo, 5, nullLogger())

	opts := Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier: imgReplier}, QuotaEnforcer: enforcer,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, opts)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: testDrawCommand, RoomID: captureTestRoomID, UserID: captureTestUserID,
	})

	assert.Equal(t, []string{testActionDrawAccepted, "image_send_failed", "quota_remaining"}, replier.messages)
}

func TestHandleDrawImage_QuotaNoImage_ShowsRemaining(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{Text: "text only"}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	repo := &stubQuotaRepo{usage: 2}
	enforcer := NewQuotaEnforcer(repo, 5, nullLogger())

	opts := Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier: imgReplier}, QuotaEnforcer: enforcer,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, opts)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: testDrawCommand, RoomID: captureTestRoomID, UserID: captureTestUserID,
	})

	assert.Equal(t, []string{testActionDrawAccepted, "draw_no_image", "quota_remaining"}, replier.messages)
	assert.Empty(t, imgReplier.commands)
}

func TestHandleDrawImage_QuotaNil_NoQuotaLogic(t *testing.T) {
	t.Parallel()

	imageData := []byte("fake-png-data")
	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: imageData, MIMEType: testMIMEImagePNG}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: testDrawCommand, RoomID: captureTestRoomID, UserID: captureTestUserID,
	})

	assert.Equal(t, 1, imgCreator.calls)
	assertSingleReply(t, replier.messages, testActionDrawAccepted)
	require.Len(t, imgReplier.commands, 1)
}

func TestHandleDrawImage_QuotaBackendUnavailable_StrictMode(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: []byte("img"), MIMEType: testMIMEImagePNG}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	opts := Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier: imgReplier}, QuotaEnforcer: NewUnavailableQuotaEnforcer(5, false, nullLogger()),
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, opts)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: testDrawCommand, RoomID: captureTestRoomID, UserID: captureTestUserID,
	})

	assert.Equal(t, 0, imgCreator.calls)
	assert.Equal(t, []string{"quota_unavailable"}, replier.messages)
	assert.Empty(t, imgReplier.commands)
}
