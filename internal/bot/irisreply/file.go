package irisreply

import (
	"context"
	"errors"
	"fmt"
	"reflect"
	"strings"

	iris "github.com/park285/iris-client-go/iris"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

var (
	ErrFileReplyCapabilityUnavailable   = errors.New("irisreply: file reply capability is unavailable")
	ErrFileReplyClientRequestIDRequired = errors.New("irisreply: file reply clientRequestId is required")
)

const replyKindFile = "file"

type filePathSender interface {
	SendFilePath(
		ctx context.Context,
		room string,
		path string,
		contentType string,
		opts ...iris.SendOption,
	) (*iris.ReplyAcceptedResponse, error)
}

type fileReplySender interface {
	SendFileReply(context.Context, bottypes.FileReplyCommand) error
	SendFilePathReply(context.Context, bottypes.FilePathReplyCommand) error
}

var _ fileReplySender = (*Sender)(nil)

func (a *Sender) SendFileReply(ctx context.Context, command bottypes.FileReplyCommand) error {
	_, err := a.sendFileReplyResult(ctx, command, false)
	if err != nil {
		return fmt.Errorf("send iris file reply: %w", err)
	}

	return nil
}

// SendFileReplyConfirmed는 file reply의 확인된 admission 결과를 반환한다.
func (a *Sender) SendFileReplyConfirmed(
	ctx context.Context,
	command bottypes.FileReplyCommand,
) (DeliveryOutcome, error) {
	outcome, err := a.sendFileReplyResult(ctx, command, true)
	if err != nil {
		return DeliveryUnknown, fmt.Errorf("send confirmed iris file reply: %w", err)
	}

	return outcome, nil
}

func (a *Sender) sendFileReplyResult(
	ctx context.Context,
	command bottypes.FileReplyCommand,
	reportOutcome bool,
) (DeliveryOutcome, error) {
	client, resolveErr := a.resolveIrisFileSender()
	if resolveErr != nil {
		return DeliveryUnknown, fmt.Errorf("resolve Iris file sender: %w", resolveErr)
	}

	if validationErr := validateFileReplyCommand(command); validationErr != nil {
		return DeliveryUnknown, fmt.Errorf("validate iris file reply command: %w", validationErr)
	}

	// 제한된 429 및 멱등 transport retry는 iris-client-go가 소유합니다.
	accepted, err := client.SendFile(
		ctx,
		command.RoomID,
		iris.NewReplyFile(command.FileName, command.ContentType, command.ByteLength, command.ReaderAt),
		buildSendOptions(command.ThreadID, command.ThreadScope, command.ClientRequestID)...,
	)
	if err != nil {
		if reportOutcome && isAlreadyAdmittedConflict(err) {
			return DeliveryConflict, nil
		}

		return DeliveryUnknown, fmt.Errorf("send iris file reply: %w", err)
	}

	if err := a.confirmFileReply(ctx, accepted); err != nil {
		return DeliveryUnknown, fmt.Errorf("confirm iris file reply: %w", err)
	}

	if reportOutcome {
		return deliveryOutcomeFromAccepted(accepted), nil
	}

	return DeliveryUnknown, nil
}

func (a *Sender) SendFilePathReply(ctx context.Context, command bottypes.FilePathReplyCommand) error {
	client, resolveErr := a.resolveIrisFilePathSender()
	if resolveErr != nil {
		return fmt.Errorf("resolve Iris file path sender: %w", resolveErr)
	}

	if validationErr := validateFilePathReplyCommand(command); validationErr != nil {
		return fmt.Errorf("validate iris file path reply command: %w", validationErr)
	}

	// Descriptor 수명과 제한된 429 및 멱등 transport retry는 iris-client-go가 소유합니다.
	accepted, err := client.SendFilePath(
		ctx,
		command.RoomID,
		command.Path,
		command.ContentType,
		buildSendOptions(command.ThreadID, command.ThreadScope, command.ClientRequestID)...,
	)
	if err != nil {
		return fmt.Errorf("send iris file path reply: %w", err)
	}

	if err := a.confirmFileReply(ctx, accepted); err != nil {
		return fmt.Errorf("confirm iris file path reply: %w", err)
	}

	return nil
}

func (a *Sender) resolveIrisFileSender() (iris.FileSender, error) {
	if a == nil || isNilFileReplyValue(a.client) {
		return nil, fmt.Errorf("%w: iris client is nil", ErrFileReplyCapabilityUnavailable)
	}

	client, ok := a.client.(iris.FileSender)
	if !ok || isNilFileReplyValue(client) {
		return nil, ErrFileReplyCapabilityUnavailable
	}

	return client, nil
}

func (a *Sender) resolveIrisFilePathSender() (filePathSender, error) {
	if a == nil || isNilFileReplyValue(a.client) {
		return nil, fmt.Errorf("%w: iris client is nil", ErrFileReplyCapabilityUnavailable)
	}

	client, ok := a.client.(filePathSender)
	if !ok || isNilFileReplyValue(client) {
		return nil, ErrFileReplyCapabilityUnavailable
	}

	return client, nil
}

func validateFileReplyCommand(command bottypes.FileReplyCommand) error {
	if err := validateFileReplyClientRequestID(command.ClientRequestID); err != nil {
		return fmt.Errorf("validate file reply clientRequestId: %w", err)
	}

	if isNilFileReplyValue(command.ReaderAt) {
		return errors.New("irisreply: file reply ReaderAt is required")
	}

	return nil
}

func validateFilePathReplyCommand(command bottypes.FilePathReplyCommand) error {
	if err := validateFileReplyClientRequestID(command.ClientRequestID); err != nil {
		return fmt.Errorf("validate file path reply clientRequestId: %w", err)
	}

	if strings.TrimSpace(command.Path) == "" {
		return errors.New("irisreply: file reply path is required")
	}

	return nil
}

func validateFileReplyClientRequestID(clientRequestID string) error {
	if strings.TrimSpace(clientRequestID) == "" {
		return ErrFileReplyClientRequestIDRequired
	}

	return nil
}

func (a *Sender) confirmFileReply(ctx context.Context, accepted *iris.ReplyAcceptedResponse) error {
	if accepted == nil {
		return errors.New("missing accepted response")
	}

	if err := a.confirmAcceptedDelivery(ctx, accepted, replyKindFile); err != nil {
		return fmt.Errorf("confirm accepted file delivery: %w", err)
	}

	return nil
}

func isNilFileReplyValue(value any) bool {
	if value == nil {
		return true
	}

	reflected := reflect.ValueOf(value)
	switch reflected.Kind() {
	case reflect.Chan, reflect.Func, reflect.Interface, reflect.Map, reflect.Pointer, reflect.Slice:
		return reflected.IsNil()
	default:
		return false
	}
}
