package bot

import (
	"context"
	"errors"
	"net/http"
	"net/http/httptest"
	"sync/atomic"
	"testing"
	"time"
)

func TestHandleProfileCommandDownloadsAndSendsImage(t *testing.T) {
	t.Parallel()

	var hits atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		hits.Add(1)
		w.Header().Set("Content-Type", testMIMEImagePNG)
		w.WriteHeader(http.StatusOK)

		if _, err := w.Write([]byte("png-bytes")); err != nil {
			t.Fatalf("Write() error = %v", err)
		}
	}))
	defer server.Close()

	imgReplier := &stubImageReplier{}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{
		ImageReplier:   imgReplier,
		ProfileLookup:  &stubProfileLookup{imageURL: server.URL + "/profile.png"},
		CaptureTimeout: 50 * time.Millisecond,
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:   "!프로필 1234567890",
		RoomID: "18219201472247343",
		UserID: testOperatorID,
	})

	assertNoReplies(t, replier.messages)

	if len(imgReplier.commands) != 1 {
		t.Fatalf("imgReplier.commands = %#v, want 1 image reply", imgReplier.commands)
	}

	if imgReplier.commands[0].RoomID != "18219201472247343" {
		t.Fatalf("image reply = %#v, want room preserved", imgReplier.commands[0])
	}

	if got := hits.Load(); got != 1 {
		t.Fatalf("profile image server hits = %d, want 1", got)
	}
}

func TestHandleProfileCommandReportsNotFound(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{
		ImageReplier:   &stubImageReplier{},
		ProfileLookup:  &stubProfileLookup{imageErr: errProfileImageNotFound},
		CaptureTimeout: 50 * time.Millisecond,
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:   "!프로필 1234567890",
		RoomID: "18219201472247343",
		UserID: testOperatorID,
	})

	assertSingleReply(t, replier.messages, "profile_not_found")
}

func TestHandleProfileCommandReportsDownloadFailure(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{
		ImageReplier:   &stubImageReplier{},
		ProfileLookup:  &stubProfileLookup{imageURL: "http://example.com/profile.png"},
		CaptureTimeout: 50 * time.Millisecond,
	})

	svc.downloadImageFn = func(context.Context, string) (*ImageDownloadResult, error) {
		return nil, errors.New("boom")
	}

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:   "!프로필 1234567890",
		RoomID: "18219201472247343",
		UserID: testOperatorID,
	})

	assertSingleReply(t, replier.messages, "profile_download_failed")
}

func TestHandleProfileCommandMatchesNicknameTarget(t *testing.T) {
	t.Parallel()

	imgReplier := &stubImageReplier{}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{
		ImageReplier:   imgReplier,
		ProfileLookup:  &stubProfileLookup{imageURL: "http://example.com/profile.png"},
		CaptureTimeout: 50 * time.Millisecond,
	})

	svc.downloadImageFn = func(context.Context, string) (*ImageDownloadResult, error) {
		return &ImageDownloadResult{Data: []byte("img"), MIMEType: testMIMEImagePNG}, nil
	}

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:   "!프로필 카푸",
		RoomID: "18219201472247343",
		UserID: testOperatorID,
	})

	assertNoReplies(t, replier.messages)

	if len(imgReplier.commands) != 1 {
		t.Fatalf("imgReplier.commands = %#v, want 1 image reply", imgReplier.commands)
	}
}

func TestHandleProfileCommandSendsAllDuplicateNicknameProfiles(t *testing.T) {
	t.Parallel()

	imgReplier := &stubImageReplier{}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{
		ImageReplier: imgReplier,
		ProfileLookup: &stubProfileLookup{imageURLs: []string{
			"https://example.com/first.png",
			"https://example.com/second.png",
		}},
		CaptureTimeout: 50 * time.Millisecond,
	})

	svc.downloadImageFn = func(_ context.Context, imageURL string) (*ImageDownloadResult, error) {
		return &ImageDownloadResult{Data: []byte(imageURL), MIMEType: testMIMEImagePNG}, nil
	}

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:   "!프로필 카푸",
		RoomID: "18219201472247343",
		UserID: testOperatorID,
	})

	assertNoReplies(t, replier.messages)

	if len(imgReplier.commands) != 2 {
		t.Fatalf("imgReplier.commands = %#v, want 2 image replies", imgReplier.commands)
	}

	if string(imgReplier.commands[0].ImageData) != "https://example.com/first.png" {
		t.Fatalf("first image reply = %#v, want first profile image", imgReplier.commands[0])
	}

	if string(imgReplier.commands[1].ImageData) != "https://example.com/second.png" {
		t.Fatalf("second image reply = %#v, want second profile image", imgReplier.commands[1])
	}
}
