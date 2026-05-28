package bot

import (
	"bytes"
	"log/slog"
	"strings"
	"testing"
	"time"
)

func TestServiceLogsAttachedDrawImageCommand(t *testing.T) {
	t.Parallel()

	var buf bytes.Buffer

	server := newStaticImageServer(t, "image/jpeg", "inline-upload")
	defer server.Close()

	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: []byte("inline-edited"), MIMEType: testMIMEImagePNG}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 1)}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true},
	})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	prompt := "더 선명하게"

	svc.logger = slog.New(slog.NewJSONHandler(&buf, nil))

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:        "!그림 " + prompt,
		RoomID:      captureTestRoomID,
		UserID:      captureTestUserID,
		ThreadID:    captureTestThreadID,
		ThreadScope: 2,
		Type:        imageMessageType,
		Attachment:  `{"url":"` + server.URL + `/image.jpg"}`,
	})

	waitForImageReply(t, imgReplier)
	assertDrawCommandLog(t, &buf, prompt)
}

func TestServiceLogsReferencedDrawImageCommand(t *testing.T) {
	t.Parallel()

	var buf bytes.Buffer

	server := newStaticImageServer(t, "image/jpeg", "referenced-problem")
	defer server.Close()

	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: []byte("comic-image"), MIMEType: testMIMEImagePNG}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 1)}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true},
	})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	prompt := "이 공지를 한국어로 번역해줘"

	svc.logger = slog.New(slog.NewJSONHandler(&buf, nil))

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:        "!그림 " + prompt,
		RoomID:      captureTestRoomID,
		UserID:      captureTestUserID,
		ThreadID:    captureTestThreadID,
		ThreadScope: 2,
		Type:        "26",
		Attachment:  referencedImageAttachment(server.URL + "/problem.jpg"),
	})

	waitForImageReply(t, imgReplier)
	assertDrawCommandLog(t, &buf, prompt)
}

func assertDrawCommandLog(t *testing.T, buf *bytes.Buffer, rawPrompt string) {
	t.Helper()

	entries := logEntries(t, buf)
	if len(entries) != 1 {
		t.Fatalf("log entries = %#v, want exactly one image command log entry", entries)
	}

	if strings.Contains(buf.String(), rawPrompt) {
		t.Fatalf("raw prompt should not be logged: %q", rawPrompt)
	}

	entry := entries[0]
	if entry["msg"] != "bot_message_received" {
		t.Fatalf("msg = %#v", entry["msg"])
	}

	if entry["command_accepted"] != true {
		t.Fatalf("command_accepted = %#v, want true", entry["command_accepted"])
	}

	if entry["command_kind"] != "draw_image" {
		t.Fatalf("command_kind = %#v, want draw_image", entry["command_kind"])
	}

	if entry["question_received"] != false {
		t.Fatalf("question_received = %#v, want false", entry["question_received"])
	}

	if _, exists := entry["question_hash"]; exists {
		t.Fatalf("question_hash should be absent: %#v", entry["question_hash"])
	}
}
