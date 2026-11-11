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

	messageRoleUser      = "user"
	messageRoleAssistant = "assistant"
)

type controllableImageCreator struct {
	result   *DrawImageResult
	err      error
	delay    time.Duration
	calls    int
	deadline time.Time
}

func (c *controllableImageCreator) GenerateImage(ctx context.Context, _, _ string) (*DrawImageResult, error) {
	c.calls++

	c.deadline, _ = ctx.Deadline()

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

	editResult   *DrawImageResult
	editErr      error
	editDelay    time.Duration
	editCalls    int
	editDeadline time.Time
}

func (c *controllableImageEditor) GenerateImageEdit(ctx context.Context, _ *DrawImageEditRequest) (*DrawImageResult, error) {
	c.editCalls++

	c.editDeadline, _ = ctx.Deadline()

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
