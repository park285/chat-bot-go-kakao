package draw

import (
	"context"
	"time"
)

const (
	testImageMimePng = "image/png"
	testRoomID       = "room"
	testUserID       = "user"
	testActionEdit   = "edit"
)

type controllableImageCreator struct {
	result *DrawImageResult
	err    error
	delay  time.Duration
	calls  int
}

//nolint:wrapcheck // 테스트 stub은 실제 취소 동작을 재현하려고 context 에러를 그대로 통과시킨다.
func (c *controllableImageCreator) GenerateImage(ctx context.Context, _, _ string) (*DrawImageResult, error) {
	c.calls++

	if c.delay > 0 {
		select {
		case <-time.After(c.delay):
		case <-ctx.Done():
			return nil, ctx.Err()
		}
	}

	if c.err != nil {
		return nil, c.err
	}

	return c.result, nil
}

type controllableImageEditor struct {
	controllableImageCreator

	editResult *DrawImageResult
	editErr    error
	editDelay  time.Duration
	editCalls  int
}

//nolint:wrapcheck // 테스트 stub은 실제 취소 동작과 주입된 sentinel을 그대로 재현한다.
func (c *controllableImageEditor) GenerateImageEdit(ctx context.Context, _ *DrawImageEditRequest) (*DrawImageResult, error) {
	c.editCalls++

	if c.editDelay > 0 {
		select {
		case <-time.After(c.editDelay):
		case <-ctx.Done():
			return nil, ctx.Err()
		}
	}

	if c.editErr != nil {
		return nil, c.editErr
	}

	if c.editResult != nil {
		return c.editResult, nil
	}

	return c.result, nil
}

func newTestResult() *DrawImageResult {
	return &DrawImageResult{MIMEType: testImageMimePng, ImageData: []byte("fake-png")}
}
