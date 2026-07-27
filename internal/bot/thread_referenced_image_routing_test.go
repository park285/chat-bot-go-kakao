package bot

import (
	"context"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	imageobserved "github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestThreadResolvedReferencePreservesLatestDrawState(t *testing.T) {
	fixture := newThreadStateFixture(t)
	fixture.run(t)
	fixture.assertRoute(t)
}

func TestThreadResolvedReferenceBlockedByGateSkipsDrawState(t *testing.T) {
	const (
		roomID   = "thread-blocked-room"
		threadID = "thread-blocked-thread"
		userID   = "thread-blocked-user"
	)

	drawStates := &referencedImageRoutingDrawStateStore{state: &draw.ImageState{
		Prompt: "must not be read",
		Image:  draw.DrawImageBlob{Data: []byte("must-not-be-read"), MIMEType: testMIMEImagePNG},
	}}
	creator := &referencedImageRoutingCreator{}
	downloadCalls := 0
	svc := newTestService(t,
		&stubSessionStore{},
		&stubUserPreferences{},
		&stubGenerator{},
		&stubReplier{},
		allowGuard{},
		&stubMetrics{},
		Options{
			BannedUserIDs: []string{userID},
			ImageOptions: ImageOptions{
				ImageCreator:          creator,
				ImageReplier:          &referencedImageRoutingImageReplier{},
				ObservedImageStore:    imageobserved.NewInMemoryStore(),
				DrawStateStore:        drawStates,
				ImageThreadGraftReady: true,
			},
		},
	)

	svc.downloadImageFn = func(context.Context, string) (*image.ImageDownloadResult, error) {
		downloadCalls++

		return &image.ImageDownloadResult{Data: []byte("unexpected-download"), MIMEType: testMIMEImageJPEG}, nil
	}

	svc.HandleIncoming(t.Context(), &types.IncomingMessage{
		Text:        "!그림 수정해줘",
		RoomID:      roomID,
		UserID:      userID,
		ThreadID:    threadID,
		ThreadScope: 3,
		Type:        "1",
		Attachment:  `{"src_type":2,"src_attachment":"{\"url\":\"https://dn-m.talk.kakao.com/thread-root.jpg\"}"}`,
	})

	if err := svc.Close(); err != nil {
		t.Fatalf("Close() error = %v", err)
	}

	if stateGets, stateStores := drawStates.counts(); stateGets != 0 || stateStores != 0 {
		t.Fatalf("draw state calls = (get=%d, store=%d), want zero", stateGets, stateStores)
	}

	if generates, edits, _ := creator.snapshot(); generates != 0 || edits != 0 || downloadCalls != 0 {
		t.Fatalf("blocked image path = (generate=%d, edit=%d, download=%d), want zero", generates, edits, downloadCalls)
	}
}

func TestThreadResolvedReferenceWithoutDrawStateUsesRootURL(t *testing.T) {
	const (
		roomID   = "thread-root-room"
		threadID = "thread-root-thread"
		userID   = "thread-root-user"
	)

	observed := &referencedImageRoutingObservedStore{store: imageobserved.NewInMemoryStore()}
	drawStates := &referencedImageRoutingDrawStateStore{}
	creator := &referencedImageRoutingCreator{called: make(chan struct{}, 1)}
	imageReplier := &referencedImageRoutingImageReplier{}
	downloadCalls := 0
	downloadedExpectedReference := false
	svc := newTestService(t,
		&stubSessionStore{},
		&stubUserPreferences{},
		&stubGenerator{},
		&stubReplier{},
		allowGuard{},
		&stubMetrics{},
		Options{ImageOptions: ImageOptions{
			ImageCreator:          creator,
			ImageReplier:          imageReplier,
			ObservedImageStore:    observed,
			DrawStateStore:        drawStates,
			ImageThreadGraftReady: true,
		}},
	)

	svc.downloadImageFn = func(_ context.Context, imageURL string) (*image.ImageDownloadResult, error) {
		downloadCalls++

		downloadedExpectedReference = imageURL == "https://dn-m.talk.kakao.com/thread-root.jpg"

		return &image.ImageDownloadResult{Data: []byte("thread-root-source"), MIMEType: testMIMEImageJPEG}, nil
	}

	svc.HandleIncoming(t.Context(), &types.IncomingMessage{
		Text:        "!그림 처음 수정해줘",
		RoomID:      roomID,
		UserID:      userID,
		ThreadID:    threadID,
		ThreadScope: 3,
		Type:        "1",
		Attachment:  `{"src_type":2,"src_attachment":"{\"url\":\"https://dn-m.talk.kakao.com/thread-root.jpg\"}"}`,
	})
	creator.waitForCall(t)

	if err := svc.Close(); err != nil {
		t.Fatalf("Close() error = %v", err)
	}

	if downloadCalls != 1 || !downloadedExpectedReference {
		t.Fatalf("thread root downloads = %d and expected=%t, want (1,true)", downloadCalls, downloadedExpectedReference)
	}

	if stateGets, _ := drawStates.counts(); stateGets != 1 {
		t.Fatalf("draw state gets = %d, want 1", stateGets)
	}

	if observedGets, _ := observed.counts(); observedGets != 0 {
		t.Fatalf("observed image gets = %d, want zero for typed thread reference", observedGets)
	}

	if generates, edits, base := creator.snapshot(); generates != 0 || edits != 1 || string(base) != "thread-root-source" {
		t.Fatalf("creator route = (generate=%d, edit=%d, root_base=%t), want (0,1,true)", generates, edits, string(base) == "thread-root-source")
	}

	if imageReplier.callCount() != 1 {
		t.Fatalf("image replies = %d, want 1", imageReplier.callCount())
	}
}
