package bot

import (
	"bytes"
	"context"
	"errors"
	"fmt"
	"log/slog"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

type stubImageCreator struct {
	result      *DrawImageResult
	err         error
	calls       int
	deadline    time.Time
	hasDeadline bool
}

func (s *stubImageCreator) GenerateImage(ctx context.Context, _, _ string) (*DrawImageResult, error) {
	s.calls++

	s.deadline, s.hasDeadline = ctx.Deadline()

	if s.err != nil {
		return nil, s.err
	}

	return s.result, nil
}

type stubImageReplier struct {
	commands []ImageReplyCommand
	err      error
}

func (s *stubImageReplier) SendImageReply(_ context.Context, cmd ImageReplyCommand) error {
	s.commands = append(s.commands, cmd)

	return s.err
}

func newDrawTestService(t *testing.T, replier *stubReplier, imgCreator *stubImageCreator, imgReplier *stubImageReplier, guard promptGuard, metrics botMetrics) *Service {
	t.Helper()

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   imgCreator,
		ImageReplier:   imgReplier,
	}

	return newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, guard, metrics, opts)
}

func assertDrawImageCommandSuccess(t *testing.T, commandText string) {
	t.Helper()

	imageData := []byte("fake-png-data")
	imgCreator := &stubImageCreator{result: &DrawImageResult{
		Text: "고양이 이미지", ImageData: imageData, MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: commandText, RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, 1, imgCreator.calls)
	assert.Empty(t, replier.messages)
	require.Len(t, imgReplier.commands, 1)
	assert.Equal(t, imageData, imgReplier.commands[0].ImageData)
	assert.Equal(t, "room-1", imgReplier.commands[0].RoomID)
}

func TestHandleDrawImage_Success_TextAndImage(t *testing.T) {
	t.Parallel()

	assertDrawImageCommandSuccess(t, "!그림 귀여운 고양이")
}

func TestHandleQuestionDrawImage_Success(t *testing.T) {
	t.Parallel()

	assertDrawImageCommandSuccess(t, "!질문 그림 귀여운 고양이")
}

func TestHandleDrawImage_Success_ImageOnly(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Empty(t, replier.messages)
	require.Len(t, imgReplier.commands, 1)
}

func TestHandleDrawImage_UsesTenMinuteGenerationTimeout(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	if !imgCreator.hasDeadline {
		t.Fatal("image generation context deadline missing")
	}

	remaining := time.Until(imgCreator.deadline)
	if remaining <= 9*time.Minute || remaining > 10*time.Minute {
		t.Fatalf("image generation timeout remaining = %v, want 9m < remaining <= 10m", remaining)
	}
}

func TestHandleDrawImage_GuardBlocked(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: []byte("img"), MIMEType: "image/png"}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, blockedGuard{}, nil)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 bad", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, 0, imgCreator.calls)
	assertSingleReply(t, replier.messages, "safety_blocked")
	assert.Empty(t, imgReplier.commands)
}

func TestHandleDrawImage_GenerationFailed(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{err: errors.New("gen failed")}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assertSingleReply(t, replier.messages, "draw_failed")
	assert.Empty(t, imgReplier.commands)
}

func TestHandleDrawImage_ImageCreatorNil(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newDrawTestService(t, replier, nil, &stubImageReplier{}, allowGuard{}, nil)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assertSingleReply(t, replier.messages, "draw_unavailable")
}

func TestHandleDrawImage_ImageReplierNil(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: []byte("img"), MIMEType: "image/png"}}
	replier := &stubReplier{}
	svc := newDrawTestService(t, replier, imgCreator, nil, allowGuard{}, nil)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assertSingleReply(t, replier.messages, "draw_unavailable")
}

func TestHandleDrawImage_ImageSendFails(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		Text: "desc", ImageData: []byte("img"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{err: errors.New("send failed")}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assertSingleReply(t, replier.messages, "image_send_failed")
}

func TestHandleDrawImage_NoImageData(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		Text: "text only",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assertSingleReply(t, replier.messages, "draw_no_image")
	assert.Empty(t, imgReplier.commands)
}

func TestHandleDrawImage_NoImagePartLogsWarning(t *testing.T) {
	t.Parallel()

	var buf bytes.Buffer

	imgCreator := &stubImageCreator{err: fmt.Errorf("generate image: %w", gemini.ErrNoImagePart)}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)

	svc.logger = slog.New(slog.NewJSONHandler(&buf, nil))

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assertSingleReply(t, replier.messages, "draw_no_image")
	assert.Empty(t, imgReplier.commands)

	entries := logEntries(t, &buf)
	if len(entries) == 0 {
		t.Fatal("expected log entry")
	}

	entry := entries[len(entries)-1]
	if entry["msg"] != "draw_generation_no_image" {
		t.Fatalf("msg = %#v", entry["msg"])
	}

	if entry["reason"] != "no_image_part" {
		t.Fatalf("reason = %#v", entry["reason"])
	}

	if entry["room"] != "room-1" {
		t.Fatalf("room = %#v", entry["room"])
	}

	if _, exists := entry["error"]; exists {
		t.Fatalf("error should be absent: %#v", entry["error"])
	}
}

func TestHandleDrawImage_AlreadyProcessing(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}
	metrics := &stubMetrics{}
	locker := newInMemoryUserLocker()
	handle := locker.mustAcquireForTest(t.Context(), userLockKey(&messageContext{userID: "user-1"}, userLockScopeDraw), drawImageTimeout+userLockSlack)
	t.Cleanup(func() {
		if err := handle.Release(t.Context()); err != nil {
			t.Fatalf("Release() error = %v", err)
		}
	})

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   imgCreator,
		ImageReplier:   imgReplier,
		UserLocker:     locker,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, metrics, opts)

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, 0, imgCreator.calls)
	assertSingleReply(t, replier.messages, "already_processing")
	assert.Equal(t, 1, metrics.alreadyProcessing)
	assert.Equal(t, 0, metrics.askAccepted)
}

func TestHandleDrawImage_BannedUser(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: []byte("img"), MIMEType: "image/png"}}
	replier := &stubReplier{}
	metrics := &stubMetrics{}

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   imgCreator,
		ImageReplier:   &stubImageReplier{},
		BannedUserIDs:  []string{"banned"},
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, metrics, opts)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "banned",
	})

	assert.Equal(t, 0, imgCreator.calls)
	assert.Empty(t, replier.messages)
	assert.Equal(t, 1, metrics.ignored)
}

func TestHandleDrawImage_ThreadedSkippedWhenGraftNotReady(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}
	metrics := &stubMetrics{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, metrics)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
		ThreadID: "thread-99", ThreadScope: 2,
	})

	assert.Equal(t, 0, imgCreator.calls)
	assert.Empty(t, replier.messages)
	assert.Empty(t, imgReplier.commands)
	assert.Equal(t, 0, metrics.ignored)
}

func TestHandleDrawImage_ThreadPropagationWhenGraftReady(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	opts := Options{
		CaptureTimeout:        50 * time.Millisecond,
		ImageCreator:          imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, opts)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
		ThreadID: "thread-99", ThreadScope: 2,
	})

	require.Len(t, imgReplier.commands, 1)
	assert.Equal(t, "thread-99", imgReplier.commands[0].ThreadID)
	assert.Equal(t, 2, imgReplier.commands[0].ThreadScope)
}

func TestHandleDrawImageTip(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newDrawTestService(t, replier, &stubImageCreator{}, &stubImageReplier{}, allowGuard{}, nil)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림", RoomID: "room-1", UserID: "user-1",
	})

	assertSingleReply(t, replier.messages, "draw_usage")
}

func TestHandleDrawImageTip_BannedUser(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   &stubImageCreator{},
		ImageReplier:   &stubImageReplier{},
		BannedUserIDs:  []string{"banned"},
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, metrics, opts)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림", RoomID: "room-1", UserID: "banned",
	})

	assert.Empty(t, replier.messages)
	assert.Equal(t, 1, metrics.ignored)
}

func TestHandleDrawImage_QuotaExceeded(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: []byte("img"), MIMEType: "image/png"}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	repo := &stubQuotaRepo{usage: 5}
	enforcer := NewQuotaEnforcer(repo, 5, nullLogger())

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   imgCreator,
		ImageReplier:   imgReplier,
		QuotaEnforcer:  enforcer,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, opts)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, 0, imgCreator.calls, "imageCreator must not be called when quota is exceeded")
	assertSingleReply(t, replier.messages, "quota_exceeded")
	assert.Empty(t, imgReplier.commands)
}

func TestHandleDrawImage_QuotaExemptRoom_BypassesQuota(t *testing.T) {
	t.Parallel()

	runQuotaExemptDrawTest(t, quotaExemptDrawCase{
		roomID: "room-exempt",
		userID: "user-1",
		want:   "rooms",
		options: func(opts *Options) {
			opts.ImageQuotaExemptRoomIDs = []string{"room-exempt"}
		},
	})
}

func TestHandleDrawImage_QuotaExemptUser_BypassesQuota(t *testing.T) {
	t.Parallel()

	runQuotaExemptDrawTest(t, quotaExemptDrawCase{
		roomID: "room-1",
		userID: "243338321",
		want:   "users",
		options: func(opts *Options) {
			opts.ImageQuotaExemptUserIDs = []string{"243338321"}
		},
	})
}

type quotaExemptDrawCase struct {
	roomID  string
	userID  string
	want    string
	options func(*Options)
}

func runQuotaExemptDrawTest(t *testing.T, tc quotaExemptDrawCase) {
	t.Helper()

	imageData := []byte("fake-png-data")
	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: imageData, MIMEType: "image/png"}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   imgCreator,
		ImageReplier:   imgReplier,
		QuotaEnforcer:  NewQuotaEnforcer(&stubQuotaRepo{usage: 5}, 5, nullLogger()),
	}

	tc.options(&opts)

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, opts)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: tc.roomID, UserID: tc.userID,
	})

	assert.Equal(t, 1, imgCreator.calls, "imageCreator must be called for exempt "+tc.want)
	require.Len(t, imgReplier.commands, 1, "image must be sent")
	assert.Empty(t, replier.messages, "quota messages must be skipped for exempt "+tc.want)
}

func TestHandleDrawImage_QuotaSuccess_ShowsRemaining(t *testing.T) {
	t.Parallel()

	imageData := []byte("fake-png-data")
	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: imageData, MIMEType: "image/png"}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	repo := &stubQuotaRepo{usage: 2}
	enforcer := NewQuotaEnforcer(repo, 5, nullLogger())

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   imgCreator,
		ImageReplier:   imgReplier,
		QuotaEnforcer:  enforcer,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, opts)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, 1, imgCreator.calls)
	require.Len(t, imgReplier.commands, 1, "image must be sent")
	require.Len(t, replier.messages, 1, "quota remaining message must be sent")
	assert.Equal(t, "quota_remaining", replier.messages[0])
}

func TestHandleDrawImage_QuotaGenerationFailed_ShowsRemaining(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{err: errors.New("gen failed")}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	repo := &stubQuotaRepo{usage: 2}
	enforcer := NewQuotaEnforcer(repo, 5, nullLogger())

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   imgCreator,
		ImageReplier:   imgReplier,
		QuotaEnforcer:  enforcer,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, opts)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, []string{"draw_failed", "quota_remaining"}, replier.messages)
	assert.Empty(t, imgReplier.commands)
}

func TestHandleDrawImage_QuotaImageSendFailed_ShowsRemaining(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{err: errors.New("send failed")}

	repo := &stubQuotaRepo{usage: 2}
	enforcer := NewQuotaEnforcer(repo, 5, nullLogger())

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   imgCreator,
		ImageReplier:   imgReplier,
		QuotaEnforcer:  enforcer,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, opts)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, []string{"image_send_failed", "quota_remaining"}, replier.messages)
}

func TestHandleDrawImage_QuotaNoImage_ShowsRemaining(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{Text: "text only"}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	repo := &stubQuotaRepo{usage: 2}
	enforcer := NewQuotaEnforcer(repo, 5, nullLogger())

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   imgCreator,
		ImageReplier:   imgReplier,
		QuotaEnforcer:  enforcer,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, opts)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, []string{"draw_no_image", "quota_remaining"}, replier.messages)
	assert.Empty(t, imgReplier.commands)
}

func TestHandleDrawImage_QuotaNil_NoQuotaLogic(t *testing.T) {
	t.Parallel()

	imageData := []byte("fake-png-data")
	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: imageData, MIMEType: "image/png"}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, 1, imgCreator.calls)
	assert.Empty(t, replier.messages, "no quota messages when enforcer is nil")
	require.Len(t, imgReplier.commands, 1)
}

func TestHandleDrawImage_QuotaBackendUnavailable_StrictMode(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: []byte("img"), MIMEType: "image/png"}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   imgCreator,
		ImageReplier:   imgReplier,
		QuotaEnforcer:  NewUnavailableQuotaEnforcer(5, false, nullLogger()),
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, opts)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, 0, imgCreator.calls)
	assertSingleReply(t, replier.messages, "quota_unavailable")
	assert.Empty(t, imgReplier.commands)
}
