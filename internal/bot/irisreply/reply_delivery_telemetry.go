package irisreply

import (
	"context"
	"time"

	iris "github.com/park285/iris-client-go/v5/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/deliverylatency"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
)

// ObserveIrisReplyAdmission은 Iris reply 입장 요청 시간을 전달 지연 단계로 기록한다.
func ObserveIrisReplyAdmission(
	ctx context.Context,
	send func(context.Context) (*iris.ReplyAcceptedResponse, error),
) (*iris.ReplyAcceptedResponse, error) {
	startedAt := time.Now()
	accepted, err := send(ctx)
	deliverylatency.Add(ctx, answermetrics.DeliveryPhaseIrisAdmission, time.Since(startedAt))

	return accepted, err //nolint:nilnil // 감싼 전송자의 응답·오류 쌍을 그대로 보존한다.
}

// ObserveImmediateIrisReplyConfirmation은 폴링 없이 확정된 reply의 확인 단계를 0으로 기록한다.
func ObserveImmediateIrisReplyConfirmation(ctx context.Context) {
	deliverylatency.Add(ctx, answermetrics.DeliveryPhaseIrisConfirmation, 0)
}
