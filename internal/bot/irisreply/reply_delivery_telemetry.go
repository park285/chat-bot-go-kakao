package irisreply

import (
	"context"
	"time"

	iris "github.com/park285/iris-client-go/v6/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/deliverylatency"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
)

func ObserveIrisReplyAdmission(
	ctx context.Context,
	send func(context.Context) (*iris.ReplyAcceptedResponse, error),
) (*iris.ReplyAcceptedResponse, error) {
	startedAt := time.Now()
	accepted, err := send(ctx)
	deliverylatency.Add(ctx, answermetrics.DeliveryPhaseIrisAdmission, time.Since(startedAt))

	return accepted, err //nolint:nilnil // 감싼 전송자의 응답·오류 쌍을 그대로 보존한다.
}

func ObserveImmediateIrisReplyConfirmation(ctx context.Context) {
	deliverylatency.Add(ctx, answermetrics.DeliveryPhaseIrisConfirmation, 0)
}
