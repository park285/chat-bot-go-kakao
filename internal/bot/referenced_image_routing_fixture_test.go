package bot

import (
	"context"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	imageobserved "github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type unresolvedReplyFixture struct {
	svc           *Service
	replier       *stubReplier
	observed      *referencedImageRoutingObservedStore
	drawStates    *referencedImageRoutingDrawStateStore
	creator       *referencedImageRoutingCreator
	imageReplier  *referencedImageRoutingImageReplier
	downloadCalls int
}

func newUnresolvedReplyFixture(t *testing.T) *unresolvedReplyFixture {
	t.Helper()

	const (
		roomID   = "reply-routing-room"
		threadID = "reply-routing-thread"
		userID   = "reply-routing-user"
	)

	baseObservedStore := imageobserved.NewInMemoryStore()
	meta := &types.MessageContext{
		RoomID:           roomID,
		ThreadID:         threadID,
		ObservedThreadID: threadID,
		ThreadScope:      3,
		UserID:           userID,
	}

	source, err := media.NewURLSource("https://dn-m.talk.kakao.com/floor-dimensions.jpg")
	if err != nil {
		t.Fatalf("create observed image source: %v", err)
	}

	if err := baseObservedStore.StoreSources(t.Context(), meta, []media.ImageSource{source}); err != nil {
		t.Fatalf("seed observed image: %v", err)
	}

	fixture := &unresolvedReplyFixture{
		replier:      &stubReplier{},
		observed:     &referencedImageRoutingObservedStore{store: baseObservedStore},
		drawStates:   &referencedImageRoutingDrawStateStore{state: &draw.ImageState{Prompt: "hedgehog", Image: types.ImageDownloadResult{Data: []byte("hedgehog"), MIMEType: testMIMEImagePNG}}},
		creator:      &referencedImageRoutingCreator{},
		imageReplier: &referencedImageRoutingImageReplier{},
	}

	fixture.svc = newTestService(t,
		&stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{},
		fixture.replier, allowGuard{}, &stubMetrics{},
		Options{
			ImageCreator:       fixture.creator,
			ImageReplier:       fixture.imageReplier,
			ObservedImageStore: fixture.observed,
			DrawStateStore:     fixture.drawStates,
		},
	)
	fixture.svc.downloadImageFn = func(context.Context, string) (*types.ImageDownloadResult, error) {
		fixture.downloadCalls++

		return &types.ImageDownloadResult{Data: []byte("floor-dimensions"), MIMEType: testMIMEImageJPEG}, nil
	}

	return fixture
}

func (f *unresolvedReplyFixture) run(t *testing.T) {
	t.Helper()

	f.svc.HandleIncoming(t.Context(), &types.IncomingMessage{
		Text:        "!그림 이거 해상도 너무 구려 업스케일링해줘",
		RoomID:      "reply-routing-room",
		UserID:      "reply-routing-user",
		ThreadID:    "reply-routing-thread",
		ThreadScope: 3,
		Type:        image.ReplyMessageType,
	})

	closeRoutingService(t, f.svc)
}

func (f *unresolvedReplyFixture) assertRoute(t *testing.T) {
	t.Helper()

	if len(f.replier.messages) != 1 || f.replier.messages[0] != "reference_unavailable" {
		t.Fatalf("text replies = %#v, want reference_unavailable only", f.replier.messages)
	}

	if gets, stores := f.observed.counts(); gets != 0 || stores != 0 {
		t.Fatalf("observed store calls = (get=%d, store=%d), want zero", gets, stores)
	}

	if gets, stores := f.drawStates.counts(); gets != 0 || stores != 0 {
		t.Fatalf("draw state calls = (get=%d, store=%d), want zero", gets, stores)
	}

	if generates, edits, _ := f.creator.snapshot(); generates != 0 || edits != 0 {
		t.Fatalf("creator calls = (generate=%d, edit=%d), want zero", generates, edits)
	}

	if f.imageReplier.callCount() != 0 || f.downloadCalls != 0 {
		t.Fatalf("image path calls = (reply=%d, download=%d), want zero", f.imageReplier.callCount(), f.downloadCalls)
	}
}

type resolvedReplyFixture struct {
	svc                         *Service
	observed                    *referencedImageRoutingObservedStore
	drawStates                  *referencedImageRoutingDrawStateStore
	creator                     *referencedImageRoutingCreator
	imageReplier                *referencedImageRoutingImageReplier
	downloadCalls               int
	downloadedExpectedReference bool
}

func newResolvedReplyFixture(t *testing.T) *resolvedReplyFixture {
	t.Helper()

	fixture := &resolvedReplyFixture{
		observed:     &referencedImageRoutingObservedStore{store: imageobserved.NewInMemoryStore()},
		drawStates:   &referencedImageRoutingDrawStateStore{state: &draw.ImageState{Prompt: "unrelated previous state", Image: types.ImageDownloadResult{Data: []byte("previous-state"), MIMEType: testMIMEImagePNG}}},
		creator:      &referencedImageRoutingCreator{called: make(chan struct{}, 1)},
		imageReplier: &referencedImageRoutingImageReplier{},
	}

	fixture.svc = newTestService(t,
		&stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{},
		&stubReplier{}, allowGuard{}, &stubMetrics{},
		Options{
			ImageCreator:       fixture.creator,
			ImageReplier:       fixture.imageReplier,
			ObservedImageStore: fixture.observed,
			DrawStateStore:     fixture.drawStates,
		},
	)
	installRoutingDrawOperations(fixture.svc)

	fixture.svc.downloadImageFn = func(_ context.Context, imageURL string) (*types.ImageDownloadResult, error) {
		fixture.downloadCalls++

		fixture.downloadedExpectedReference = imageURL == "https://dn-m.talk.kakao.com/replied-source.jpg"

		return &types.ImageDownloadResult{Data: []byte("explicit-reply-source"), MIMEType: testMIMEImageJPEG}, nil
	}

	return fixture
}

func (f *resolvedReplyFixture) run(t *testing.T) {
	t.Helper()

	f.svc.HandleIncoming(t.Context(), &types.IncomingMessage{
		Text:               "!그림 더 선명하게 해줘",
		RoomID:             "resolved-reply-room",
		UserID:             "resolved-reply-user",
		ThreadID:           "resolved-reply-thread",
		ThreadScope:        3,
		Type:               image.ReplyMessageType,
		Attachment:         `{"src_type":"71","src_images":[{"url":"https://dn-m.talk.kakao.com/replied-source.jpg"}]}`,
		CanonicalMessageID: "message:resolved-reply-draw",
	})
	f.creator.waitForCall(t)
	closeRoutingService(t, f.svc)
}

func (f *resolvedReplyFixture) assertRoute(t *testing.T) {
	t.Helper()

	if f.downloadCalls != 1 || !f.downloadedExpectedReference {
		t.Fatalf("reference downloads = %d and expected=%t, want (1,true)", f.downloadCalls, f.downloadedExpectedReference)
	}

	if gets, _ := f.drawStates.counts(); gets != 0 {
		t.Fatalf("draw state gets = %d, want zero for explicit reply", gets)
	}

	if gets, _ := f.observed.counts(); gets != 0 {
		t.Fatalf("observed image gets = %d, want zero for explicit reply", gets)
	}

	if generates, edits, base := f.creator.snapshot(); generates != 0 || edits != 1 || string(base) != "explicit-reply-source" {
		t.Fatalf("creator route = (generate=%d, edit=%d, expected_base=%t), want (0,1,true)", generates, edits, string(base) == "explicit-reply-source")
	}

	if f.imageReplier.callCount() != 1 {
		t.Fatalf("image replies = %d, want 1", f.imageReplier.callCount())
	}
}

func closeRoutingService(t *testing.T, svc *Service) {
	t.Helper()

	if err := svc.Close(); err != nil {
		t.Fatalf("Close() error = %v", err)
	}
}

type threadStateFixture struct {
	svc          *Service
	observed     *referencedImageRoutingObservedStore
	drawStates   *referencedImageRoutingDrawStateStore
	creator      *referencedImageRoutingCreator
	imageReplier *referencedImageRoutingImageReplier
	downloads    int
}

func newThreadStateFixture(t *testing.T) *threadStateFixture {
	t.Helper()

	fixture := &threadStateFixture{
		observed: &referencedImageRoutingObservedStore{store: imageobserved.NewInMemoryStore()},
		drawStates: &referencedImageRoutingDrawStateStore{states: []*draw.ImageState{
			{Prompt: "latest generated hedgehog", Image: types.ImageDownloadResult{Data: []byte("latest-generated-state"), MIMEType: testMIMEImagePNG}},
			{Prompt: "unexpected second lookup", Image: types.ImageDownloadResult{Data: []byte("unexpected-second-state"), MIMEType: testMIMEImagePNG}},
		}},
		creator:      &referencedImageRoutingCreator{called: make(chan struct{}, 1)},
		imageReplier: &referencedImageRoutingImageReplier{},
	}

	fixture.svc = newTestService(t,
		&stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{},
		&stubReplier{}, allowGuard{}, &stubMetrics{},
		Options{
			ImageCreator:       fixture.creator,
			ImageReplier:       fixture.imageReplier,
			ObservedImageStore: fixture.observed,
			DrawStateStore:     fixture.drawStates,
		},
	)
	installRoutingDrawOperations(fixture.svc)

	fixture.svc.downloadImageFn = func(context.Context, string) (*types.ImageDownloadResult, error) {
		fixture.downloads++

		return &types.ImageDownloadResult{Data: []byte("thread-root-source"), MIMEType: testMIMEImageJPEG}, nil
	}

	return fixture
}

func (f *threadStateFixture) run(t *testing.T) {
	t.Helper()

	f.svc.HandleIncoming(t.Context(), &types.IncomingMessage{
		Text:               "!그림 배경을 밤하늘로 바꿔줘",
		RoomID:             "thread-chain-room",
		UserID:             "thread-chain-user",
		ThreadID:           "thread-chain-thread",
		ThreadScope:        3,
		Type:               "1",
		Attachment:         `{"src_type":"27","src_images":[{"url":"https://dn-m.talk.kakao.com/thread-root.jpg"}]}`,
		CanonicalMessageID: "message:thread-chain-draw",
	})
	f.creator.waitForCall(t)
	closeRoutingService(t, f.svc)
}

func (f *threadStateFixture) assertRoute(t *testing.T) {
	t.Helper()

	if f.downloads != 0 {
		t.Fatalf("thread root downloads = %d, want zero when DrawState exists", f.downloads)
	}

	if gets, _ := f.drawStates.counts(); gets != 1 {
		t.Fatalf("draw state gets = %d, want exactly one", gets)
	}

	if gets, _ := f.observed.counts(); gets != 0 {
		t.Fatalf("observed image gets = %d, want zero for typed thread reference", gets)
	}

	if generates, edits, base := f.creator.snapshot(); generates != 0 || edits != 1 || string(base) != "latest-generated-state" {
		t.Fatalf("creator route = (generate=%d, edit=%d, latest_base=%t), want (0,1,true)", generates, edits, string(base) == "latest-generated-state")
	}

	if f.imageReplier.callCount() != 1 {
		t.Fatalf("image replies = %d, want 1", f.imageReplier.callCount())
	}
}
