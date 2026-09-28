package image

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/v3/iris"
	"go.opentelemetry.io/otel"
	"go.opentelemetry.io/otel/attribute"
	"go.opentelemetry.io/otel/codes"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/deliverylatency"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
)

const (
	DefaultImageReplyPollInterval = 300 * time.Millisecond
	DefaultImageReplyPollTimeout  = 12 * time.Second
	replyDeliveryAccepted         = "accepted"
	replyDeliveryAsync            = "async"
	replyDeliveryPending          = "pending"
	replyDeliveryQueued           = "queued"
)

type ConfirmedIrisImageReplySender struct {
	sender       iris.Sender
	logger       *slog.Logger
	pollInterval time.Duration
	pollTimeout  time.Duration
}

var _ bottypes.OrderedImageReplySender = (*ConfirmedIrisImageReplySender)(nil)

type irisReplyStatusGetter interface {
	GetReplyStatus(ctx context.Context, requestID string) (*iris.ReplyStatusSnapshot, error)
}

func NewConfirmedIrisImageReplySender(sender iris.Sender, logger *slog.Logger) *ConfirmedIrisImageReplySender {
	if logger == nil {
		logger = slog.Default()
	}

	return &ConfirmedIrisImageReplySender{
		sender:       sender,
		logger:       logger,
		pollInterval: DefaultImageReplyPollInterval,
		pollTimeout:  DefaultImageReplyPollTimeout,
	}
}

//nolint:wsl_v5 // span lifecycle and its bounded outcome state stay adjacent to the guarded send.
func (s *ConfirmedIrisImageReplySender) SendImageReply(ctx context.Context, command bottypes.ImageReplyCommand) (returnErr error) {
	if s == nil {
		return nil
	}

	if s.sender == nil {
		return errors.New("confirmed iris image sender sender is nil")
	}
	ctx, span := otel.Tracer("chatbotgo/reply").Start(ctx, "iris.reply.send")
	defer func() {
		outcome := "success"
		if returnErr != nil {
			outcome = "error"
			span.SetStatus(codes.Error, "reply send failed")
		}
		span.SetAttributes(attribute.String("iris.reply.outcome", outcome))
		span.End()
	}()

	opts := NewReplySendOptions(
		command.ClientRequestID,
		BuildIrisImageSendOptions(command.ThreadID, command.ThreadScope, command.ClientRequestID, command.MIMEType),
	)

	accepted, err := ObserveIrisReplyAdmission(ctx, func(admissionCtx context.Context) (*iris.ReplyAcceptedResponse, error) {
		return SendWithClientRequestIDReissue(
			admissionCtx,
			opts,
			func(sendCtx context.Context, sendOpts []iris.SendOption) (*iris.ReplyAcceptedResponse, error) {
				return s.sender.SendImage(sendCtx, command.RoomID, command.ImageData, sendOpts...)
			},
		)
	})
	if err != nil {
		return fmt.Errorf("send confirmed iris image reply: %w", err)
	}

	if err := s.confirmAccepted(ctx, accepted); err != nil {
		return fmt.Errorf("confirm confirmed iris image reply: %w", err)
	}

	return nil
}

//nolint:wsl_v5 // span lifecycle and its bounded outcome state stay adjacent to the guarded send.
func (s *ConfirmedIrisImageReplySender) SendImageReplies(ctx context.Context, commands []bottypes.ImageReplyCommand) (returnErr error) {
	if s == nil || len(commands) == 0 {
		return nil
	}

	if len(commands) == 1 {
		if err := s.SendImageReply(ctx, commands[0]); err != nil {
			return fmt.Errorf("send confirmed iris single image reply: %w", err)
		}

		return nil
	}

	if s.sender == nil {
		return errors.New("confirmed iris image sender sender is nil")
	}
	ctx, span := otel.Tracer("chatbotgo/reply").Start(ctx, "iris.reply.send")
	defer func() {
		outcome := "success"
		if returnErr != nil {
			outcome = "error"
			span.SetStatus(codes.Error, "reply send failed")
		}
		span.SetAttributes(attribute.String("iris.reply.outcome", outcome))
		span.End()
	}()

	first := commands[0]
	images := make([][]byte, len(commands))

	for i, command := range commands {
		images[i] = command.ImageData
	}

	batchClientRequestID := draw.BatchClientRequestID(commands)
	// SendMultipleImages는 per-image content type override를 거부한다.
	opts := NewReplySendOptions(
		batchClientRequestID,
		BuildIrisSendOptions(first.ThreadID, first.ThreadScope, batchClientRequestID),
	)

	accepted, err := ObserveIrisReplyAdmission(ctx, func(admissionCtx context.Context) (*iris.ReplyAcceptedResponse, error) {
		return SendWithClientRequestIDReissue(
			admissionCtx,
			opts,
			func(sendCtx context.Context, sendOpts []iris.SendOption) (*iris.ReplyAcceptedResponse, error) {
				return s.sender.SendMultipleImages(sendCtx, first.RoomID, images, sendOpts...)
			},
		)
	})
	if err != nil {
		return fmt.Errorf("send confirmed iris multiple images reply: %w", err)
	}

	if err := s.confirmAccepted(ctx, accepted); err != nil {
		return fmt.Errorf("confirm confirmed iris multiple images reply: %w", err)
	}

	return nil
}

//nolint:wsl_v5 // each terminal admission branch records its matching confirmation immediately.
func (s *ConfirmedIrisImageReplySender) confirmAccepted(ctx context.Context, accepted *iris.ReplyAcceptedResponse) error {
	NormalizeReplyAcceptedResponse(accepted)

	if accepted == nil {
		ObserveImmediateIrisReplyConfirmation(ctx, ImmediateReplyConfirmationInvalid, true)
		return fmt.Errorf("%w: missing accepted response", iris.ErrRetryable)
	}

	if !accepted.Success {
		ObserveImmediateIrisReplyConfirmation(ctx, ImmediateReplyConfirmationFailed, true)
		return fmt.Errorf("send iris image reply not accepted: delivery=%s request_id=%s", accepted.Delivery, accepted.RequestID)
	}

	if !ShouldPollReplyStatus(accepted.Delivery) {
		ObserveImmediateIrisReplyConfirmation(ctx, ImmediateReplyConfirmationDelivered, false)
		return nil
	}

	requestID := strings.TrimSpace(accepted.RequestID)
	if requestID == "" {
		ObserveImmediateIrisReplyConfirmation(ctx, ImmediateReplyConfirmationInvalid, true)
		s.logger.Warn("draw_image_status_unavailable", slog.String("reason", "missing_request_id"))

		return fmt.Errorf("%w: missing request_id for %s delivery", iris.ErrRetryable, strings.TrimSpace(accepted.Delivery))
	}

	if err := WaitForIrisReplyDelivery(ctx, s.sender, s.pollInterval, s.pollTimeout, requestID, "image"); err != nil {
		return fmt.Errorf("confirm iris image delivery: %w", err)
	}

	return nil
}

//nolint:wsl_v5 // polling state and bounded telemetry updates intentionally stay next to each transition.
func WaitForIrisReplyDelivery(
	ctx context.Context,
	statusGetter irisReplyStatusGetter,
	pollInterval time.Duration,
	pollTimeout time.Duration,
	requestID string,
	replyKind string,
) (returnErr error) {
	ctx, span := otel.Tracer("chatbotgo/reply").Start(ctx, "iris.reply.confirm")
	startedAt := time.Now()
	pollCount := 0
	outcome := "unknown"
	defer func() {
		deliverylatency.Add(ctx, answermetrics.DeliveryPhaseIrisConfirmation, time.Since(startedAt))
		span.SetAttributes(
			attribute.Int("iris.reply.poll_count", pollCount),
			attribute.String("iris.reply.outcome", outcome),
		)
		if returnErr != nil {
			span.SetStatus(codes.Error, "confirmation_failed")
		}
		span.End()
	}()

	if statusGetter == nil {
		outcome = "invalid"
		return fmt.Errorf("get iris %s reply status: status getter is nil", replyKind)
	}

	pollCtx, cancel := WithOptionalTimeout(ctx, pollTimeout)
	defer cancel()

	ticker := time.NewTicker(pollInterval)
	defer ticker.Stop()

	for {
		status, err := statusGetter.GetReplyStatus(pollCtx, requestID)
		pollCount++
		if err != nil {
			outcome = "status_error"
			return fmt.Errorf("get iris reply status: %w", err)
		}

		if status == nil {
			outcome = "empty_status"
			return fmt.Errorf("get iris reply status: empty response for %s", requestID)
		}

		if IsDeliveredReplyState(status.State) {
			outcome = "delivered"
			return nil
		}

		if !IsPendingReplyState(status.State) {
			outcome = "failed"
			return fmt.Errorf("iris %s delivery failed: state=%s detail=%s", replyKind, strings.TrimSpace(status.State), ReplyStatusDetail(status))
		}

		select {
		case <-pollCtx.Done():
			outcome = "timeout"
			return fmt.Errorf("wait for iris %s delivery: %w", replyKind, pollCtx.Err())
		case <-ticker.C:
		}
	}
}

func WithOptionalTimeout(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	if timeout <= 0 {
		return context.WithCancel(ctx)
	}

	if deadline, ok := ctx.Deadline(); ok && time.Until(deadline) <= timeout {
		return context.WithCancel(ctx)
	}

	return context.WithTimeout(ctx, timeout)
}

func IsDeliveredReplyState(state string) bool {
	switch strings.ToLower(strings.TrimSpace(state)) {
	case "delivered", "sent", "success", "succeeded", "completed", "handoff_completed":
		return true
	default:
		return false
	}
}

func IsPendingReplyState(state string) bool {
	switch strings.ToLower(strings.TrimSpace(state)) {
	case "", replyDeliveryPending, replyDeliveryAccepted, replyDeliveryQueued, "processing", "dispatching", "inflight", "sending", "preparing", "prepared":
		return true
	default:
		return false
	}
}

func ReplyStatusDetail(status *iris.ReplyStatusSnapshot) string {
	if status == nil || status.Detail == nil {
		return ""
	}

	return strings.TrimSpace(*status.Detail)
}

func ShouldPollReplyStatus(delivery string) bool {
	switch strings.ToLower(strings.TrimSpace(delivery)) {
	case replyDeliveryAsync, replyDeliveryQueued, replyDeliveryPending, replyDeliveryAccepted:
		return true
	default:
		return false
	}
}

func NormalizeReplyAcceptedResponse(accepted *iris.ReplyAcceptedResponse) {
	if accepted == nil {
		return
	}

	requestID := strings.TrimSpace(accepted.RequestID)
	if requestID == "" {
		return
	}

	if strings.TrimSpace(accepted.Delivery) != "" {
		return
	}

	accepted.Delivery = replyDeliveryQueued

	if !accepted.Success {
		accepted.Success = true
	}
}

func BuildIrisSendOptions(threadID string, threadScope int, clientRequestID string) []iris.SendOption {
	var opts []iris.SendOption

	if t := strings.TrimSpace(threadID); t != "" {
		opts = append(opts, iris.WithThreadID(t))

		if threadScope > 0 {
			opts = append(opts, iris.WithThreadScope(threadScope))
		}
	}

	if c := strings.TrimSpace(clientRequestID); c != "" {
		opts = append(opts, iris.WithClientRequestID(c))
	}

	return opts
}

func BuildIrisImageSendOptions(threadID string, threadScope int, clientRequestID, mimeType string) []iris.SendOption {
	opts := BuildIrisSendOptions(threadID, threadScope, clientRequestID)

	if normalizedMIMEType := strings.TrimSpace(mimeType); normalizedMIMEType != "" {
		opts = append(opts, iris.WithImageContentType(normalizedMIMEType))
	}

	return opts
}

func (s *ConfirmedIrisImageReplySender) SetPollInterval(d time.Duration) {
	s.pollInterval = d
}

func (s *ConfirmedIrisImageReplySender) SetPollTimeout(d time.Duration) {
	s.pollTimeout = d
}
