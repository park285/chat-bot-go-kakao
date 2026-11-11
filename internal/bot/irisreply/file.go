package irisreply

import (
	"context"
	"errors"
	"fmt"
	"strings"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/park285/shared-go/v2/pkg/reflectutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

var (
	ErrFileReplyCapabilityUnavailable   = errors.New("irisreply: file reply capability is unavailable")
	ErrFileReplyClientRequestIDRequired = errors.New("irisreply: file reply clientRequestId is required")
)

const replyKindFile = "file"

func (a *Sender) SendFileReplyConfirmed(
	ctx context.Context,
	command bottypes.FileReplyCommand,
) (DeliveryOutcome, error) {
	client, resolveErr := a.resolveIrisFileSender()
	if resolveErr != nil {
		return DeliveryUnknown, fmt.Errorf("send confirmed iris file reply: resolve Iris file sender: %w", resolveErr)
	}

	if validationErr := validateFileReplyCommand(command); validationErr != nil {
		return DeliveryUnknown, fmt.Errorf("send confirmed iris file reply: validate iris file reply command: %w", validationErr)
	}

	file := iris.NewReplyFile(command.FileName, command.ContentType, command.ByteLength, command.ReaderAt)
	opts := image.NewReplySendOptions(
		command.ClientRequestID,
		buildSendOptions(command.ThreadID, command.ClientRequestID),
	)
	outcome := DeliveryUnknown

	// admission과 delivery 확인을 하나의 재시도 단위로 묶는다. 같은 ClientRequestID와
	// caller-owned ReaderAt을 재사용하므로 Iris의 semantic dedup 계약이 각 시도에 유지된다.
	if err := a.withTransientReplyRetry(ctx, func(attemptCtx context.Context) error {
		accepted, err := image.ObserveIrisReplyAdmission(attemptCtx, func(admissionCtx context.Context) (*iris.ReplyAcceptedResponse, error) {
			return image.SendWithClientRequestIDReissue(
				admissionCtx,
				opts,
				func(sendCtx context.Context, sendOpts []iris.SendOption) (*iris.ReplyAcceptedResponse, error) {
					return client.SendFile(sendCtx, command.RoomID, file, sendOpts...)
				},
			)
		})
		if err != nil {
			if image.IsUnrecoverableClientRequestIDConflict(err) {
				outcome = DeliveryConflict

				return nil
			}

			return fmt.Errorf("send iris file reply attempt: %w", err)
		}

		if accepted == nil {
			return errors.New("confirm iris file reply attempt: missing accepted response")
		}

		outcome = mergeDeliveryOutcome(outcome, deliveryOutcomeFromAccepted(accepted))

		if err := a.confirmAcceptedDelivery(attemptCtx, accepted, replyKindFile); err != nil {
			return fmt.Errorf("confirm iris file reply attempt: confirm accepted file delivery: %w", err)
		}

		return nil
	}); err != nil {
		return DeliveryUnknown, fmt.Errorf("send confirmed iris file reply: send confirmed iris file reply result: %w", err)
	}

	return outcome, nil
}

func (a *Sender) resolveIrisFileSender() (iris.FileSender, error) {
	if a == nil || reflectutil.IsNil(a.client) {
		return nil, fmt.Errorf("%w: iris client is nil", ErrFileReplyCapabilityUnavailable)
	}

	client, ok := a.client.(iris.FileSender)
	if !ok || reflectutil.IsNil(client) {
		return nil, ErrFileReplyCapabilityUnavailable
	}

	return client, nil
}

func validateFileReplyCommand(command bottypes.FileReplyCommand) error {
	if strings.TrimSpace(command.ClientRequestID) == "" {
		return fmt.Errorf("validate file reply clientRequestId: %w", ErrFileReplyClientRequestIDRequired)
	}

	if reflectutil.IsNil(command.ReaderAt) {
		return errors.New("irisreply: file reply ReaderAt is required")
	}

	return nil
}
