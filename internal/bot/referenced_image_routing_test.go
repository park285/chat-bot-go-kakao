package bot

import (
	"context"
	"sync"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
)

type referencedImageRoutingObservedStore struct {
	store image.ObservedRepository

	mu         sync.Mutex
	getCalls   int
	storeCalls int
}

func (s *referencedImageRoutingObservedStore) Store(ctx context.Context, meta *image.MessageMeta, imageURL string) error {
	s.mu.Lock()

	s.storeCalls++
	s.mu.Unlock()

	return s.store.Store(ctx, meta, imageURL) //nolint:wrapcheck // test spy는 저장소 계약을 그대로 전달한다.
}

func (s *referencedImageRoutingObservedStore) Get(ctx context.Context, meta *image.MessageMeta) (string, bool, error) {
	s.mu.Lock()

	s.getCalls++
	s.mu.Unlock()

	return s.store.Get(ctx, meta) //nolint:wrapcheck // test spy는 저장소 계약을 그대로 전달한다.
}

func (s *referencedImageRoutingObservedStore) counts() (int, int) {
	s.mu.Lock()
	defer s.mu.Unlock()

	return s.getCalls, s.storeCalls
}

type referencedImageRoutingDrawStateStore struct {
	mu         sync.Mutex
	state      *draw.ImageState
	states     []*draw.ImageState
	getCalls   int
	storeCalls int
}

func (s *referencedImageRoutingDrawStateStore) Store(_ context.Context, _ *draw.ImageState, _ *draw.MessageMeta) error {
	s.mu.Lock()
	defer s.mu.Unlock()

	s.storeCalls++

	return nil
}

func (s *referencedImageRoutingDrawStateStore) Get(_ context.Context, _ *draw.MessageMeta) (*draw.ImageState, bool, error) {
	s.mu.Lock()
	defer s.mu.Unlock()

	s.getCalls++
	if len(s.states) > 0 {
		index := min(s.getCalls-1, len(s.states)-1)
		state := s.states[index]

		return state, state != nil, nil
	}

	return s.state, s.state != nil, nil
}

func (s *referencedImageRoutingDrawStateStore) counts() (int, int) {
	s.mu.Lock()
	defer s.mu.Unlock()

	return s.getCalls, s.storeCalls
}

type referencedImageRoutingCreator struct {
	mu            sync.Mutex
	generateCalls int
	editCalls     int
	lastEditBase  []byte
	called        chan struct{}
}

func (c *referencedImageRoutingCreator) GenerateImage(context.Context, string, string) (*DrawImageResult, error) {
	c.mu.Lock()
	defer c.mu.Unlock()

	c.generateCalls++
	c.signalCalled()

	return &DrawImageResult{ImageData: []byte("generated"), MIMEType: testMIMEImagePNG}, nil
}

func (c *referencedImageRoutingCreator) GenerateImageEdit(_ context.Context, request *DrawImageEditRequest) (*DrawImageResult, error) {
	c.mu.Lock()
	defer c.mu.Unlock()

	c.editCalls++

	if request != nil {
		c.lastEditBase = append([]byte(nil), request.BaseImage.Data...)
	}

	c.signalCalled()

	return &DrawImageResult{ImageData: []byte("edited"), MIMEType: testMIMEImagePNG}, nil
}

func (c *referencedImageRoutingCreator) snapshot() (int, int, []byte) {
	c.mu.Lock()
	defer c.mu.Unlock()

	return c.generateCalls, c.editCalls, append([]byte(nil), c.lastEditBase...)
}

func (c *referencedImageRoutingCreator) signalCalled() {
	if c.called == nil {
		return
	}

	select {
	case c.called <- struct{}{}:
	default:
	}
}

func (c *referencedImageRoutingCreator) waitForCall(t *testing.T) {
	t.Helper()

	select {
	case <-c.called:
	case <-time.After(time.Second):
		t.Fatal("image creator was not called before timeout")
	}
}

type referencedImageRoutingImageReplier struct {
	mu    sync.Mutex
	calls int
}

func (r *referencedImageRoutingImageReplier) SendImageReply(context.Context, ImageReplyCommand) error {
	r.mu.Lock()
	defer r.mu.Unlock()

	r.calls++

	return nil
}

func (r *referencedImageRoutingImageReplier) callCount() int {
	r.mu.Lock()
	defer r.mu.Unlock()

	return r.calls
}

func TestReplyDrawWithoutResolvedSourceNeverUsesPreviousDrawState(t *testing.T) {
	fixture := newUnresolvedReplyFixture(t)
	fixture.run(t)
	fixture.assertRoute(t)
}

func TestResolvedReplyDrawUsesReferencedImage(t *testing.T) {
	fixture := newResolvedReplyFixture(t)
	fixture.run(t)
	fixture.assertRoute(t)
}
