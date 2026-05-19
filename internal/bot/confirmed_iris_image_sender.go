package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/iris"
)

const (
	defaultImageReplyPollInterval = 300 * time.Millisecond
	defaultImageReplyPollTimeout  = 12 * time.Second
)

type ConfirmedIrisImageReplySender struct {
	sender       iris.Sender
	logger       *slog.Logger
	pollInterval time.Duration
	pollTimeout  time.Duration
}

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
		pollInterval: defaultImageReplyPollInterval,
		pollTimeout:  defaultImageReplyPollTimeout,
	}
}

func (s *ConfirmedIrisImageReplySender) SendImageReply(ctx context.Context, command ImageReplyCommand) error {
	if s == nil {
		return nil
	}

	if s.sender == nil {
		return errors.New("confirmed iris image sender sender is nil")
	}

	opts := buildIrisSendOptions(command.ThreadID, command.ThreadScope, command.ClientRequestID)

	accepted, err := s.sender.SendImage(ctx, command.RoomID, command.ImageData, opts...)
	if err != nil {
		return fmt.Errorf("send confirmed iris image reply: %w", err)
	}

	normalizeReplyAcceptedResponse(accepted)

	if accepted == nil {
		return nil
	}

	if !accepted.Success {
		return fmt.Errorf("send iris image reply not accepted: delivery=%s request_id=%s", accepted.Delivery, accepted.RequestID)
	}

	if !shouldPollReplyStatus(accepted.Delivery) {
		return nil
	}

	requestID := strings.TrimSpace(accepted.RequestID)
	if requestID == "" {
		s.logger.Warn("draw_image_status_unavailable", slog.String("reason", "missing_request_id"))
		return nil
	}

	if err := waitForIrisReplyDelivery(ctx, s.sender, s.pollInterval, s.pollTimeout, requestID, "image"); err != nil {
		return fmt.Errorf("confirm iris image delivery: %w", err)
	}

	return nil
}

func waitForIrisReplyDelivery(
	ctx context.Context,
	statusGetter irisReplyStatusGetter,
	pollInterval time.Duration,
	pollTimeout time.Duration,
	requestID string,
	replyKind string,
) error {
	if statusGetter == nil {
		return fmt.Errorf("get iris %s reply status: status getter is nil", replyKind)
	}

	pollCtx, cancel := withOptionalTimeout(ctx, pollTimeout)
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

		if isDeliveredReplyState(status.State) {
			return nil
		}

		if !isPendingReplyState(status.State) {
			return fmt.Errorf("iris %s delivery failed: state=%s detail=%s", replyKind, strings.TrimSpace(status.State), replyStatusDetail(status))
		}

		select {
		case <-pollCtx.Done():
			return fmt.Errorf("wait for iris %s delivery: %w", replyKind, pollCtx.Err())
		case <-ticker.C:
		}
	}
}

func withOptionalTimeout(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	if timeout <= 0 {
		return context.WithCancel(ctx)
	}

	if deadline, ok := ctx.Deadline(); ok && time.Until(deadline) <= timeout {
		return context.WithCancel(ctx)
	}

	return context.WithTimeout(ctx, timeout)
}

func isDeliveredReplyState(state string) bool {
	switch strings.ToLower(strings.TrimSpace(state)) {
	case "delivered", "sent", "success", "succeeded", "completed", "handoff_completed":
		return true
	default:
		return false
	}
}

func isPendingReplyState(state string) bool {
	switch strings.ToLower(strings.TrimSpace(state)) {
	case "", "pending", "accepted", "queued", "processing", "dispatching", "inflight", "sending", "preparing", "prepared":
		return true
	default:
		return false
	}
}

func replyStatusDetail(status *iris.ReplyStatusSnapshot) string {
	if status == nil || status.Detail == nil {
		return ""
	}

	return strings.TrimSpace(*status.Detail)
}

func shouldPollReplyStatus(delivery string) bool {
	switch strings.ToLower(strings.TrimSpace(delivery)) {
	case "async", "queued", "pending", "accepted":
		return true
	default:
		return false
	}
}

func normalizeReplyAcceptedResponse(accepted *iris.ReplyAcceptedResponse) {
	if accepted == nil {
		return
	}

	requestID := strings.TrimSpace(accepted.RequestID)
	if requestID == "" {
		return
	}

	if strings.TrimSpace(accepted.Delivery) == "" {
		accepted.Delivery = "queued"
	}

	if !accepted.Success {
		accepted.Success = true
	}
}
