package draw

import (
	"context"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestDrawJobBudgetStartsAtDequeueAndIgnoresInboundDeadline(t *testing.T) {
	t.Parallel()

	creator := &stubImageCreator{result: &DrawImageResult{Text: "ok", ImageData: []byte("img"), MIMEType: testImageMimePng}}

	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.imageCreator = creator
		h.reserveQuota = func(context.Context, string) (QuotaReservation, *QuotaExceeded, bool, error) {
			return QuotaReservation{Remaining: 4}, nil, false, nil //nolint:nilnil // reserveQuota 계약: 한도 미초과 시 detail nil + err nil.
		}
	})

	inbound, cancel := context.WithDeadline(t.Context(), time.Now().Add(5*time.Second))
	t.Cleanup(cancel)

	h.ctrl.HandleDrawImageCommand(inbound, &types.MessageContext{RoomID: testRoomID, UserID: testUserID}, parseDrawCommand("a red apple"))
	h.wait(t)

	if creator.calls != 1 {
		t.Fatalf("GenerateImage calls = %d, want 1", creator.calls)
	}

	if !creator.hasDeadline {
		t.Fatal("draw generation ctx has no deadline; managed job budget is missing")
	}

	remaining := time.Until(creator.deadline)
	if remaining < drawImageTimeout-time.Minute || remaining > drawImageTimeout {
		t.Fatalf("draw generation deadline remaining = %v, want dequeue-time draw budget %v without webhook deadline leakage", remaining, drawImageTimeout)
	}
}

func TestCB99DrawDetachedJobUsesTimeoutWhenRequestDeadlineLonger_e26dd55a(t *testing.T) {
	t.Parallel()

	creator := &stubImageCreator{result: &DrawImageResult{Text: "ok", ImageData: []byte("img"), MIMEType: testImageMimePng}}

	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.imageCreator = creator
		h.reserveQuota = func(context.Context, string) (QuotaReservation, *QuotaExceeded, bool, error) {
			return QuotaReservation{Remaining: 4}, nil, false, nil //nolint:nilnil // reserveQuota 계약: 한도 미초과 시 detail nil + err nil.
		}
	})

	inbound, cancel := context.WithDeadline(t.Context(), time.Now().Add(30*time.Minute))
	t.Cleanup(cancel)

	h.ctrl.HandleDrawImageCommand(inbound, &types.MessageContext{RoomID: "room-2", UserID: "user-2"}, parseDrawCommand("a blue car"))
	h.wait(t)

	if !creator.hasDeadline {
		t.Fatal("draw generation ctx has no deadline; expected drawImageTimeout upper bound")
	}

	remaining := time.Until(creator.deadline)
	if remaining <= drawImageTimeout-time.Minute || remaining > drawImageTimeout {
		t.Fatalf("draw generation deadline remaining = %v, want bounded by drawImageTimeout %v when request deadline is longer", remaining, drawImageTimeout)
	}
}
