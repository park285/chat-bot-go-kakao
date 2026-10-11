package draw

import (
	"context"
	"errors"
	"fmt"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
)

type recordingFinalDrawOperations struct {
	quota.DrawOperations

	state     quota.DrawState
	operation quota.DrawOperation
}

func (r *recordingFinalDrawOperations) FinishDraw(ctx context.Context, op quota.DrawOperation, state quota.DrawState) error {
	r.state = state
	r.operation = op

	if err := r.DrawOperations.FinishDraw(ctx, op, state); err != nil {
		return fmt.Errorf("record draw finalization: %w", err)
	}

	return nil
}

func TestDrawProviderFailureCountsOnceAndFinalizesUnknown(t *testing.T) {
	h := newDrawHandlerHarness(t)
	metrics := observability.NewMetrics()

	h.ctrl.Deps.Metrics = metrics

	operations := &recordingFinalDrawOperations{DrawOperations: h.ctrl.Deps.Operations}

	h.ctrl.Deps.Operations = operations
	h.creator.err = errors.New("provider response lost")

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	if h.creator.calls != 1 || len(h.replier.snapshot()) != 0 || operations.state != quota.DrawUnknown {
		t.Fatalf("provider calls=%d image replies=%d final state=%s", h.creator.calls, len(h.replier.snapshot()), operations.state)
	}

	recorder := httptest.NewRecorder()
	metrics.Handler().ServeHTTP(recorder, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody))

	if !strings.Contains(recorder.Body.String(), "chat_bot_bot_generation_failures_total 1\n") {
		t.Fatalf("one provider failure must increment the exported counter exactly once:\n%s", recorder.Body.String())
	}
}
