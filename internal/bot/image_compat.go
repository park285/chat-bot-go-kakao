package bot

import (
	"context"
	"fmt"
	"log/slog"
	"net/http"
	"time"

	iris "github.com/park285/iris-client-go/iris"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
)

type ImageDownloadResult = image.ImageDownloadResult

type pendingImageRepository = image.PendingRepository

type observedImageRepository = image.ObservedRepository

type ConfirmedIrisImageReplySender = image.ConfirmedIrisImageReplySender

type ValkeyPendingImageStore = image.ValkeyPendingStore

type ValkeyObservedImageStore = image.ValkeyObservedStore

const imageMessageType = image.ImageMessageType

func NewConfirmedIrisImageReplySender(sender iris.Sender, logger *slog.Logger) *ConfirmedIrisImageReplySender {
	return image.NewConfirmedIrisImageReplySender(sender, logger)
}

func NewValkeyPendingImageStore(client valkey.Client, ttl time.Duration, logger *slog.Logger) *ValkeyPendingImageStore {
	return image.NewValkeyPendingStore(client, ttl, logger)
}

func NewValkeyObservedImageStore(client valkey.Client, ttl time.Duration, logger *slog.Logger) *ValkeyObservedImageStore {
	return image.NewValkeyObservedStore(client, ttl, logger)
}

func extractImageURL(msg *IncomingMessage) string {
	if msg == nil {
		return ""
	}

	return image.ExtractImageURL(msg.Type, msg.Attachment)
}

func extractReferencedImageURL(msg *IncomingMessage) string {
	if msg == nil {
		return ""
	}

	return image.ExtractReferencedImageURL(msg.Type, msg.Attachment, msg.ThreadID, msg.ThreadScope)
}

func downloadImage(ctx context.Context, imageURL string) (*ImageDownloadResult, error) {
	result, err := image.DownloadImage(ctx, imageURL)
	if err != nil {
		return nil, fmt.Errorf("download image: %w", err)
	}

	return result, nil
}

const (
	defaultImageReplyPollInterval = image.DefaultImageReplyPollInterval
	defaultImageReplyPollTimeout  = image.DefaultImageReplyPollTimeout
)

func normalizeReplyAcceptedResponse(accepted *iris.ReplyAcceptedResponse) {
	image.NormalizeReplyAcceptedResponse(accepted)
}

func shouldPollReplyStatus(delivery string) bool {
	return image.ShouldPollReplyStatus(delivery)
}

type irisReplyStatusGetterCompat interface {
	GetReplyStatus(ctx context.Context, requestID string) (*iris.ReplyStatusSnapshot, error)
}

func waitForIrisReplyDelivery(ctx context.Context, statusGetter irisReplyStatusGetterCompat, pollInterval, pollTimeout time.Duration, requestID, replyKind string) error {
	if err := image.WaitForIrisReplyDelivery(ctx, statusGetter, pollInterval, pollTimeout, requestID, replyKind); err != nil {
		return fmt.Errorf("wait for iris reply delivery: %w", err)
	}

	return nil
}

func downloadImageWithClient(ctx context.Context, imageURL string, client *http.Client) (*ImageDownloadResult, error) {
	result, err := image.DownloadImageWithClient(ctx, imageURL, client)
	if err != nil {
		return nil, fmt.Errorf("download image with client: %w", err)
	}

	return result, nil
}
