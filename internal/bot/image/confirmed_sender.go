package image

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/v5/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/deliverylatency"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
)

const (
	DefaultImageReplyPollInterval = 300 * time.Millisecond
	DefaultImageReplyPollTimeout  = 12 * time.Second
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

func (s *ConfirmedIrisImageReplySender) SendImageReply(ctx context.Context, command bottypes.ImageReplyCommand) (returnErr error) {
	if s == nil {
		return nil
	}

	if s.sender == nil {
		return errors.New("confirmed iris image sender sender is nil")
	}

	opts := NewReplySendOptions(
		command.ClientRequestID,
		BuildIrisImageSendOptions(command.ThreadID, command.ClientRequestID, command.MIMEType),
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

	first := commands[0]
	images := make([][]byte, len(commands))

	for i, command := range commands {
		images[i] = command.ImageData
	}

	batchClientRequestID := draw.BatchClientRequestID(commands)
	// SendMultipleImages는 per-image content type override를 거부한다.
	opts := NewReplySendOptions(
		batchClientRequestID,
		BuildIrisSendOptions(first.ThreadID, batchClientRequestID),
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

//nolint:wsl_v5 // 각 최종 입장 분기에서 대응하는 확인 결과를 즉시 기록한다.
func (s *ConfirmedIrisImageReplySender) confirmAccepted(ctx context.Context, accepted *iris.ReplyAcceptedResponse) error {
	if accepted == nil {
		ObserveImmediateIrisReplyConfirmation(ctx)
		return fmt.Errorf("%w: missing accepted response", iris.ErrRetryable)
	}

	if !accepted.Success {
		ObserveImmediateIrisReplyConfirmation(ctx)
		return fmt.Errorf("send iris image reply not accepted: delivery=%s request_id=%s", accepted.Delivery, accepted.RequestID)
	}

	switch iris.ClassifyReplyStatus(accepted.Delivery) {
	case iris.ReplyStatusHandoffCompleted:
		ObserveImmediateIrisReplyConfirmation(ctx)
		return nil
	case iris.ReplyStatusPending:
	case iris.ReplyStatusFailed:
		return fmt.Errorf("iris image delivery failed: %s", accepted.Delivery)
	case iris.ReplyStatusUnknown:
		return fmt.Errorf("iris image delivery outcome_unknown: %s", accepted.Delivery)
	}

	requestID := strings.TrimSpace(accepted.RequestID)
	if requestID == "" {
		ObserveImmediateIrisReplyConfirmation(ctx)
		s.logger.Warn("draw_image_status_unavailable", slog.String("reason", "missing_request_id"))

		return fmt.Errorf("%w: missing request_id for %s delivery", iris.ErrRetryable, strings.TrimSpace(accepted.Delivery))
	}

	if err := WaitForIrisReplyDelivery(ctx, s.sender, s.pollInterval, s.pollTimeout, requestID, "image"); err != nil {
		return fmt.Errorf("confirm iris image delivery: %w", err)
	}

	return nil
}

func WaitForIrisReplyDelivery(
	ctx context.Context,
	statusGetter irisReplyStatusGetter,
	pollInterval time.Duration,
	pollTimeout time.Duration,
	requestID string,
	replyKind string,
) error {
	startedAt := time.Now()

	defer func() { deliverylatency.Add(ctx, answermetrics.DeliveryPhaseIrisConfirmation, time.Since(startedAt)) }()

	if statusGetter == nil {
		return fmt.Errorf("get iris %s reply status: status getter is nil", replyKind)
	}

	pollCtx, cancel := WithOptionalTimeout(ctx, pollTimeout)
	defer cancel()

	ticker := time.NewTicker(pollInterval)
	defer ticker.Stop()

	for {
		status, err := statusGetter.GetReplyStatus(pollCtx, requestID)
		if err != nil {
			return fmt.Errorf("get iris reply status: %w", err)
		}

		if status == nil {
			return fmt.Errorf("get iris reply status: empty response for %s", requestID)
		}

		switch iris.ClassifyReplyStatus(status.State) {
		case iris.ReplyStatusHandoffCompleted:
			return nil
		case iris.ReplyStatusPending:
		case iris.ReplyStatusFailed:
			return fmt.Errorf("iris %s delivery failed: state=%s detail=%s", replyKind, status.State, ReplyStatusDetail(status))
		case iris.ReplyStatusUnknown:
			return fmt.Errorf("iris %s delivery outcome_unknown: state=%s detail=%s", replyKind, status.State, ReplyStatusDetail(status))
		}

		select {
		case <-pollCtx.Done():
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

func ReplyStatusDetail(status *iris.ReplyStatusSnapshot) string {
	if status == nil || status.Detail == nil {
		return ""
	}

	return strings.TrimSpace(*status.Detail)
}

// BuildIrisSendOptions는 이미지 전송 옵션을 만든다. Iris는 threadId가 있으면 항상 thread 범위로 전달하므로
// threadScope는 보내지 않는다.
func BuildIrisSendOptions(threadID, clientRequestID string) []iris.SendOption {
	var opts []iris.SendOption

	if t := strings.TrimSpace(threadID); t != "" {
		opts = append(opts, iris.WithThreadID(t))
	}

	if c := strings.TrimSpace(clientRequestID); c != "" {
		opts = append(opts, iris.WithClientRequestID(c))
	}

	return opts
}

func BuildIrisImageSendOptions(threadID, clientRequestID, mimeType string) []iris.SendOption {
	opts := BuildIrisSendOptions(threadID, clientRequestID)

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
