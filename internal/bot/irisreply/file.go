package irisreply

import (
	"context"
	"errors"
	"fmt"
	"strings"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/park285/shared-go/v2/pkg/reflectutil"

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
	opts := NewReplySendOptions(
		command.ClientRequestID,
		buildSendOptions(command.ThreadID, command.ClientRequestID),
	)
	outcome := DeliveryUnknown

	var accepted *iris.ReplyAcceptedResponse

	// 접수 전 재시도만 같은 ReaderAt을 읽으며 접수 후에는 같은 reply의 상태만 확인한다.
	if err := a.withTransientReplyRetry(ctx, func(attemptCtx context.Context) error {
		if accepted == nil {
			response, err := ObserveIrisReplyAdmission(attemptCtx, func(admissionCtx context.Context) (*iris.ReplyAcceptedResponse, error) {
				return SendWithClientRequestIDReissue(
					admissionCtx,
					opts,
					func(sendCtx context.Context, sendOpts []iris.SendOption) (*iris.ReplyAcceptedResponse, error) {
						return client.SendFile(sendCtx, command.RoomID, file, sendOpts...)
					},
				)
			})
			if err != nil {
				if iris.IsUnrecoverableClientRequestIDConflict(err) {
					outcome = DeliveryConflict

					return nil
				}

				return fmt.Errorf("send iris file reply attempt: %w", err)
			}

			accepted = response
		}

		if accepted == nil {
			return errors.New("confirm iris file reply attempt: missing accepted response")
		}

		outcome = deliveryOutcomeFromAccepted(accepted)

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
