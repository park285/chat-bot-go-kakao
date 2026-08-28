package image

import (
	"context"
	"time"

	iris "github.com/park285/iris-client-go/v2/iris"
	"go.opentelemetry.io/otel"
	"go.opentelemetry.io/otel/attribute"
	"go.opentelemetry.io/otel/codes"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/deliverylatency"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
)

type ImmediateReplyConfirmationOutcome string

const (
	ImmediateReplyConfirmationDelivered   ImmediateReplyConfirmationOutcome = "delivered"
	ImmediateReplyConfirmationFailed      ImmediateReplyConfirmationOutcome = "failed"
	ImmediateReplyConfirmationInvalid     ImmediateReplyConfirmationOutcome = "invalid"
	ImmediateReplyConfirmationNotRequired ImmediateReplyConfirmationOutcome = "not_required"
)

//nolint:wsl_v5 // span lifecycle and bounded admission outcome stay adjacent to the send result.
func ObserveIrisReplyAdmission(
	ctx context.Context,
	send func(context.Context) (*iris.ReplyAcceptedResponse, error),
) (*iris.ReplyAcceptedResponse, error) {
	spanCtx, span := otel.Tracer("chatbotgo/reply").Start(ctx, "iris.reply.admit")
	startedAt := time.Now()
	accepted, err := send(spanCtx)
	deliverylatency.Add(ctx, answermetrics.DeliveryPhaseIrisAdmission, time.Since(startedAt))

	outcome := "fresh"
	switch {
	case err != nil:
		outcome = "error"
		span.SetStatus(codes.Error, "admission_failed")
	case accepted == nil:
		outcome = "unknown"
	case accepted.Duplicate != nil && *accepted.Duplicate:
		outcome = "duplicate"
	}
	span.SetAttributes(attribute.String("iris.reply.outcome", outcome))
	span.End()

	return accepted, err //nolint:nilnil,wrapcheck // preserve the wrapped sender's exact response/error tuple.
}

//nolint:wsl_v5 // this short helper keeps the phase and span observation as one atomic-looking block.
func ObserveImmediateIrisReplyConfirmation(
	ctx context.Context,
	outcome ImmediateReplyConfirmationOutcome,
	failed bool,
) {
	outcome = boundedImmediateReplyConfirmationOutcome(outcome)
	ctx, span := otel.Tracer("chatbotgo/reply").Start(ctx, "iris.reply.confirm")
	startedAt := time.Now()
	deliverylatency.Add(ctx, answermetrics.DeliveryPhaseIrisConfirmation, time.Since(startedAt))
	span.SetAttributes(
		attribute.Int("iris.reply.poll_count", 0),
		attribute.String("iris.reply.outcome", string(outcome)),
	)
	if failed {
		span.SetStatus(codes.Error, "confirmation_failed")
	}
	span.End()
}

func boundedImmediateReplyConfirmationOutcome(
	outcome ImmediateReplyConfirmationOutcome,
) ImmediateReplyConfirmationOutcome {
	switch outcome {
	case ImmediateReplyConfirmationDelivered,
		ImmediateReplyConfirmationFailed,
		ImmediateReplyConfirmationInvalid,
		ImmediateReplyConfirmationNotRequired:
		return outcome
	default:
		return ImmediateReplyConfirmationInvalid
	}
}
