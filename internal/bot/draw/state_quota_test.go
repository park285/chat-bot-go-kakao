package draw

import (
	"bytes"
	"context"
	"errors"
	"log/slog"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

//nolint:gocyclo,maintidx // 통합 테스트 함수로 다중 경로 검증이 복잡도를 높인다.
func TestControllerSendDrawResultAndQuotaPaths(t *testing.T) {
	replier := &drawTestReplySender{}
	metrics := &drawTestMetrics{}
	replies := make([]string, 0)
	mentions := 0
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ChatLogID: stateTestChatLogID}
	rt := &drawTestRuntime{
		reserveQuota: func(context.Context, string) (int, *QuotaExceeded, bool, error) {
			return 4, nil, false, nil //nolint:nilnil // 테스트 픽스처에서 정상 상태를 나타낸다.
		},
		sendResponseMention: func(context.Context, *types.MessageContext, string) {
			mentions++
		},
		sendReplyWithPolicy: func(_ context.Context, _ *types.MessageContext, message string, _ types.ReplyPolicy) bool {
			replies = append(replies, message)
			return true
		},
		isImageQuotaExemptRoom: func(*types.MessageContext) bool { return false },
		isImageQuotaExemptUser: func(*types.MessageContext) bool { return false },
	}
	ctrl := Controller{Deps: Deps{
		Logger:       slog.New(slog.DiscardHandler),
		Runtime:      rt,
		Operations:   &testDrawOperations{runtime: rt},
		ImageReplier: replier,
		Metrics:      metrics,
		QuotaLimit:   5,
	}}

	drawCtx := context.WithValue(t.Context(), drawOperationContextKey{}, quota.DrawOperation{})
	if !ctrl.sendDrawResult(drawCtx, meta, &DrawImageResult{ImageData: []byte("png")}) {
		t.Fatal("sendDrawResult() = false, want true for image")
	}

	if replier.calls != 1 || mentions != 1 || !bytes.Equal(replier.command.ImageData, []byte("png")) {
		t.Fatalf("sendDrawResult() replier=%#v mentions=%d, want image send", replier, mentions)
	}

	if ctrl.sendDrawResult(t.Context(), meta, &DrawImageResult{}) {
		t.Fatal("sendDrawResult(empty) = true, want false")
	}

	if replies[len(replies)-1] != "bot.draw.no_image" {
		t.Fatalf("empty image reply = %q, want bot.draw.no_image", replies[len(replies)-1])
	}

	reservation, ok := ctrl.reserveDrawQuota(t.Context(), meta)
	if !ok || reservation.Remaining != 4 {
		t.Fatalf("reserveDrawQuota(success) = (%d, %v), want (4, true)", reservation.Remaining, ok)
	}

	rt.reserveQuota = func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return -1, &QuotaExceeded{Used: 5, Limit: 5}, false, errors.New("quota exceeded") //nolint:nilnil // 테스트 픽스처에서 할당량 초과 상태를 나타낸다.
	}

	if _, ok := ctrl.reserveDrawQuota(t.Context(), meta); ok {
		t.Fatal("reserveDrawQuota(quota exceeded) ok = true, want false")
	}

	if replies[len(replies)-1] != "bot.draw.quota_exceeded" {
		t.Fatalf("quota exceeded reply = %q, want bot.draw.quota_exceeded", replies[len(replies)-1])
	}

	rt.reserveQuota = func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return -1, nil, true, errors.New("unavailable")
	}

	if _, ok := ctrl.reserveDrawQuota(t.Context(), meta); ok {
		t.Fatal("reserveDrawQuota(unavailable) ok = true, want false")
	}

	if replies[len(replies)-1] != "bot.draw.quota_unavailable" {
		t.Fatalf("quota unavailable reply = %q, want bot.draw.quota_unavailable", replies[len(replies)-1])
	}

	rt.reserveQuota = func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return -1, nil, false, errors.New("generic")
	}

	if _, ok := ctrl.reserveDrawQuota(t.Context(), meta); ok {
		t.Fatal("reserveDrawQuota(generic error) ok = true, want false")
	}

	if metrics.generationFailures != 1 || replies[len(replies)-1] != "bot.draw.failed" {
		t.Fatalf("generic quota error metrics=%d reply=%q, want generation failure and draw failed", metrics.generationFailures, replies[len(replies)-1])
	}

	replyCount := len(replies)

	ctrl.sendDrawQuotaRemainingIfKnown(t.Context(), meta, 3)

	if len(replies) != replyCount+1 || replies[len(replies)-1] != "bot.draw.quota_remaining" {
		t.Fatalf("quota remaining replies = %#v, want quota remaining", replies)
	}
}
