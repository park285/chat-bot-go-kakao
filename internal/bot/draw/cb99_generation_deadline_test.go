package draw

import (
	"context"
	"testing"
	"time"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func boundedGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	if deadline, ok := bottypes.DetachedRequestDeadline(ctx); ok {
		if remaining := time.Until(deadline); remaining > 0 && (timeout <= 0 || remaining < timeout) {
			timeout = remaining
		}
	}

	return context.WithTimeout(context.WithoutCancel(ctx), timeout)
}

func TestCB99DrawDetachedJobBoundedByRequestDeadline_e26dd55a(t *testing.T) {
	t.Parallel()

	creator := &stubImageCreator{result: &DrawImageResult{Text: "ok", ImageData: []byte("img"), MIMEType: testImageMimePng}}

	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.imageCreator = creator
		h.newGenerationContext = boundedGenerationContext
		h.reserveQuota = func(context.Context, string) (QuotaReservation, *QuotaExceeded, bool, error) {
			return QuotaReservation{Remaining: 4}, nil, false, nil //nolint:nilnil // reserveQuota 계약: 한도 미초과 시 detail nil + err nil.
		}
	})

	inbound, cancel := context.WithDeadline(t.Context(), time.Now().Add(5*time.Second))
	t.Cleanup(cancel)

	h.ctrl.HandleDrawImageCommand(inbound, &MessageMeta{RoomID: "room-1", UserID: "user-1"}, parseDrawCommand("a red apple"))
	h.wait(t)

	if creator.calls != 1 {
		t.Fatalf("GenerateImage calls = %d, want 1", creator.calls)
	}

	if !creator.hasDeadline {
		t.Fatal("draw generation ctx has no deadline; detached job is unbounded past request deadline")
	}

	remaining := time.Until(creator.deadline)
	if remaining > 6*time.Second {
		t.Fatalf("draw generation deadline remaining = %v, want clamped to ~5s request deadline (min(deadline, drawImageTimeout))", remaining)
	}
}

func TestCB99DrawDetachedJobUsesTimeoutWhenRequestDeadlineLonger_e26dd55a(t *testing.T) {
	t.Parallel()

	creator := &stubImageCreator{result: &DrawImageResult{Text: "ok", ImageData: []byte("img"), MIMEType: testImageMimePng}}

	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.imageCreator = creator
		h.newGenerationContext = boundedGenerationContext
		h.reserveQuota = func(context.Context, string) (QuotaReservation, *QuotaExceeded, bool, error) {
			return QuotaReservation{Remaining: 4}, nil, false, nil //nolint:nilnil // reserveQuota 계약: 한도 미초과 시 detail nil + err nil.
		}
	})

	inbound, cancel := context.WithDeadline(t.Context(), time.Now().Add(30*time.Minute))
	t.Cleanup(cancel)

	h.ctrl.HandleDrawImageCommand(inbound, &MessageMeta{RoomID: "room-2", UserID: "user-2"}, parseDrawCommand("a blue car"))
	h.wait(t)

	if !creator.hasDeadline {
		t.Fatal("draw generation ctx has no deadline; expected drawImageTimeout upper bound")
	}

	remaining := time.Until(creator.deadline)
	if remaining <= drawImageTimeout-time.Minute || remaining > drawImageTimeout {
		t.Fatalf("draw generation deadline remaining = %v, want bounded by drawImageTimeout %v when request deadline is longer", remaining, drawImageTimeout)
	}
}
