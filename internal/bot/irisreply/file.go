package irisreply

import (
	"context"
	"errors"
	"fmt"
	"io"
	"mime"
	"os"
	"path/filepath"
	"strings"

	iris "github.com/park285/iris-client-go/v3/iris"
	"github.com/park285/shared-go/v2/pkg/reflectutil"
	"go.opentelemetry.io/otel"
	"go.opentelemetry.io/otel/attribute"
	"go.opentelemetry.io/otel/codes"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

var (
	ErrFileReplyCapabilityUnavailable   = errors.New("irisreply: file reply capability is unavailable")
	ErrFileReplyClientRequestIDRequired = errors.New("irisreply: file reply clientRequestId is required")
)

const (
	replyKindFile               = "file"
	defaultFileReplyContentType = "application/octet-stream"
	maxFilePathReplyBytes       = 30 * 1024 * 1024
	filePathSnapshotReadBytes   = 32 * 1024
)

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
//
//nolint:wsl_v5 // span status and bounded outcome stay adjacent to their matching terminal branch.
func (a *Sender) SendFileReplyConfirmed(
	ctx context.Context,
	command bottypes.FileReplyCommand,
) (DeliveryOutcome, error) {
	ctx, span := otel.Tracer("chatbotgo/reply").Start(ctx, "iris.reply.send")
	defer span.End()

	outcome, err := a.sendFileReplyResult(ctx, command, true)
	if err != nil {
		span.SetStatus(codes.Error, "reply send failed")
		return DeliveryUnknown, fmt.Errorf("send confirmed iris file reply: %w", err)
	}
	span.SetAttributes(attribute.String("iris.reply.outcome", outcome.String()))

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

	file := iris.NewReplyFile(command.FileName, command.ContentType, command.ByteLength, command.ReaderAt)
	opts := image.NewReplySendOptions(
		command.ClientRequestID,
		buildFileSendOptions(command.ThreadID, command.ClientRequestID),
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
			if reportOutcome && image.IsUnrecoverableClientRequestIDConflict(err) {
				outcome = DeliveryConflict

				return nil
			}

			return fmt.Errorf("send iris file reply attempt: %w", err)
		}

		if reportOutcome && accepted == nil {
			return errors.New("confirm iris file reply attempt: missing accepted response")
		}

		if reportOutcome {
			outcome = mergeDeliveryOutcome(outcome, deliveryOutcomeFromAccepted(accepted))
		}

		if err := a.confirmFileReply(attemptCtx, accepted); err != nil {
			return fmt.Errorf("confirm iris file reply attempt: %w", err)
		}

		return nil
	}); err != nil {
		return DeliveryUnknown, fmt.Errorf("send confirmed iris file reply result: %w", err)
	}

	return outcome, nil
}

func (a *Sender) SendFilePathReply(ctx context.Context, command bottypes.FilePathReplyCommand) error {
	client, resolveErr := a.resolveIrisFileSender()
	if resolveErr != nil {
		return fmt.Errorf("resolve Iris file path sender: %w", resolveErr)
	}

	if validationErr := validateFilePathReplyCommand(command); validationErr != nil {
		return fmt.Errorf("validate iris file path reply command: %w", validationErr)
	}

	file, snapshotErr := snapshotFilePathReply(ctx, command)
	if snapshotErr != nil {
		return fmt.Errorf("snapshot stable Iris file path reply: %w", snapshotErr)
	}

	opts := image.NewReplySendOptions(
		command.ClientRequestID,
		buildFileSendOptions(command.ThreadID, command.ClientRequestID),
	)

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
			return fmt.Errorf("send iris file path reply attempt: %w", err)
		}

		if err := a.confirmFileReply(attemptCtx, accepted); err != nil {
			return fmt.Errorf("confirm iris file path reply attempt: %w", err)
		}

		return nil
	}); err != nil {
		return fmt.Errorf("send confirmed iris file path reply: %w", err)
	}

	return nil
}

func snapshotFilePathReply(ctx context.Context, command bottypes.FilePathReplyCommand) (file iris.ReplyFile, err error) {
	if ctxErr := ctx.Err(); ctxErr != nil {
		return iris.ReplyFile{}, fmt.Errorf("prepare iris reply file snapshot: %w", ctxErr)
	}

	opened, openErr := os.Open(command.Path)
	if openErr != nil {
		return iris.ReplyFile{}, fmt.Errorf("open iris reply file: %w", openErr)
	}

	defer func() {
		if closeErr := opened.Close(); closeErr != nil {
			err = errors.Join(err, fmt.Errorf("close iris reply file after snapshot: %w", closeErr))
		}
	}()

	info, statErr := opened.Stat()
	if statErr != nil {
		return iris.ReplyFile{}, fmt.Errorf("stat iris reply file: %w", statErr)
	}

	if !info.Mode().IsRegular() {
		return iris.ReplyFile{}, errors.New("irisreply: reply file path must reference a regular file")
	}

	if info.Size() <= 0 {
		return iris.ReplyFile{}, errors.New("irisreply: reply file path payload is empty")
	}

	if info.Size() > maxFilePathReplyBytes {
		return iris.ReplyFile{}, fmt.Errorf("irisreply: reply file path payload exceeds %d bytes", maxFilePathReplyBytes)
	}

	payload, readErr := readFilePathReplySnapshot(ctx, opened, info.Size())
	if readErr != nil {
		return iris.ReplyFile{}, fmt.Errorf("read iris reply file snapshot: %w", readErr)
	}

	return iris.NewReplyFileBytes(
		filepath.Base(command.Path),
		filePathContentType(command.Path, command.ContentType),
		payload,
	), nil
}

func readFilePathReplySnapshot(ctx context.Context, opened *os.File, size int64) ([]byte, error) {
	if ctxErr := ctx.Err(); ctxErr != nil {
		return nil, fmt.Errorf("check iris reply file snapshot context: %w", ctxErr)
	}

	payload := make([]byte, size)
	for offset := 0; offset < len(payload); {
		if ctxErr := ctx.Err(); ctxErr != nil {
			return nil, fmt.Errorf("read iris reply file snapshot: %w", ctxErr)
		}

		end := min(offset+filePathSnapshotReadBytes, len(payload))
		read, readErr := opened.Read(payload[offset:end])

		offset += read

		if readErr != nil {
			if errors.Is(readErr, io.EOF) && offset == len(payload) {
				break
			}

			return nil, fmt.Errorf("read iris reply file chunk: %w", readErr)
		}

		if read == 0 {
			return nil, io.ErrNoProgress
		}
	}

	return payload, nil
}

func filePathContentType(path, configured string) string {
	if contentType := strings.TrimSpace(configured); contentType != "" {
		return contentType
	}

	inferred := mime.TypeByExtension(strings.ToLower(filepath.Ext(path)))
	if inferred == "" {
		return defaultFileReplyContentType
	}

	mediaType, _, err := mime.ParseMediaType(inferred)
	if err != nil || strings.TrimSpace(mediaType) == "" {
		return defaultFileReplyContentType
	}

	return mediaType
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
	if err := validateFileReplyClientRequestID(command.ClientRequestID); err != nil {
		return fmt.Errorf("validate file reply clientRequestId: %w", err)
	}

	if reflectutil.IsNil(command.ReaderAt) {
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
