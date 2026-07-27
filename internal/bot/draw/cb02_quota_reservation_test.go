package draw

import (
	"context"
	"errors"
	"sync/atomic"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestCB02DrawCommandReservesQuotaBeforeBackend_884e2c0e(t *testing.T) {
	t.Parallel()

	var (
		seq          atomic.Int64
		reserveOrder atomic.Int64
		backendOrder atomic.Int64
		reserveCalls atomic.Int64
	)

	creator := &orderRecordingImageCreator{
		result: &DrawImageResult{Text: "ok", ImageData: []byte("img"), MIMEType: testImageMimePng},
		onCall: func() { backendOrder.Store(seq.Add(1)) },
	}

	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.imageCreator = creator
		h.reserveQuota = func(context.Context, string) (QuotaReservation, *QuotaExceeded, bool, error) {
			reserveCalls.Add(1)
			reserveOrder.Store(seq.Add(1))

			return QuotaReservation{Remaining: 4}, nil, false, nil //nolint:nilnil // reserveQuota 계약: 한도 미초과 시 detail nil + err nil.
		}
	})

	h.handleDraw(t, "a red apple", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	if reserveCalls.Load() != 1 {
		t.Fatalf("reserveQuota calls = %d, want 1", reserveCalls.Load())
	}

	if backendOrder.Load() == 0 {
		t.Fatal("backend was never called")
	}

	if reserveOrder.Load() >= backendOrder.Load() {
		t.Fatalf("quota reserved at seq %d but backend called at seq %d; reservation must precede backend", reserveOrder.Load(), backendOrder.Load())
	}
}

func TestCB02DrawQuotaExceededSkipsBackend_884e2c0e(t *testing.T) {
	t.Parallel()

	creator := &orderRecordingImageCreator{
		result: &DrawImageResult{Text: "ok", ImageData: []byte("img"), MIMEType: testImageMimePng},
	}

	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.imageCreator = creator
		h.reserveQuota = func(context.Context, string) (QuotaReservation, *QuotaExceeded, bool, error) {
			return QuotaReservation{Remaining: -1}, &QuotaExceeded{Used: 5, Limit: 5}, false, errors.New("reserve draw quota: quota exceeded") //nolint:nilnil // reserveQuota 계약: 초과 시 detail+err 동반 반환.
		}
	})

	h.handleDraw(t, "a red apple", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	if creator.calls.Load() != 0 {
		t.Fatalf("backend called %d times after quota exceeded, want 0", creator.calls.Load())
	}
}

type orderRecordingImageCreator struct {
	result *DrawImageResult
	err    error
	calls  atomic.Int64
	onCall func()
}

func (c *orderRecordingImageCreator) GenerateImage(context.Context, string, string) (*DrawImageResult, error) {
	c.calls.Add(1)

	if c.onCall != nil {
		c.onCall()
	}

	if c.err != nil {
		return nil, c.err
	}

	return c.result, nil
}

func (c *orderRecordingImageCreator) GenerateImageEdit(context.Context, *DrawImageEditRequest) (*DrawImageResult, error) {
	c.calls.Add(1)

	if c.onCall != nil {
		c.onCall()
	}

	if c.err != nil {
		return nil, c.err
	}

	return c.result, nil
}
