package bot

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	"fmt"
	"strings"

	"github.com/park285/shared-go/v2/pkg/stringutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func cloneMessageContext(meta *types.MessageContext) *types.MessageContext {
	if meta == nil {
		return &types.MessageContext{}
	}

	cloned := *meta

	return &cloned
}

func imageReplyCommandWithMIME(meta *types.MessageContext, imageData []byte, mimeType string) types.ImageReplyCommand {
	if meta == nil {
		return types.ImageReplyCommand{ImageData: append([]byte(nil), imageData...), MIMEType: mimeType}
	}

	threadID, threadScope := meta.OutboundThread()

	return types.ImageReplyCommand{
		RoomID:          meta.RoomID,
		ImageData:       append([]byte(nil), imageData...),
		MIMEType:        mimeType,
		ClientRequestID: imageReplyClientRequestID(meta, imageData),
		ThreadID:        threadID,
		ThreadScope:     threadScope,
	}
}

func imageReplyClientRequestID(meta *types.MessageContext, imageData []byte) string {
	if meta == nil {
		return ""
	}

	seed := irisreply.ContentReplyIdentity(meta)
	if seed == "" {
		return ""
	}

	sum := sha256.Sum256(imageData)

	return strings.Join([]string{"chatbotgo", stringutil.TruncatedLogHash(seed), "image", stringutil.TruncatedLogHash(hex.EncodeToString(sum[:]))}, ":")
}

func (r serviceRuntime) DownloadDrawImage(ctx context.Context, imageURL string) (*types.ImageDownloadResult, error) {
	result, err := r.downloadImageFn(ctx, imageURL)
	if err != nil {
		return nil, fmt.Errorf("download draw image: %w", err)
	}

	return result, nil
}

func (r serviceRuntime) NotifyDrawQueueFull(ctx context.Context, meta *types.MessageContext, failureLog string) {
	notifyQueueFull(ctx, r.Service, meta, "bot.draw.queue_full", failureLog)
}

func (r serviceRuntime) IsImageQuotaExemptRoom(meta *types.MessageContext) bool {
	return isImageQuotaExemptRoom(r.imageQuotaExemptRooms, meta)
}

func (r serviceRuntime) IsImageQuotaExemptUser(meta *types.MessageContext) bool {
	return isImageQuotaExemptUser(r.imageQuotaExemptUsers, meta)
}

func drawDepsVal(s *Service) draw.Deps {
	quotaLimit := 0

	if s.quotaEnforcer != nil {
		quotaLimit = s.quotaEnforcer.Limit()
	}

	return draw.Deps{
		Runtime: serviceRuntime{s},

		Sessions:     s.sessions,
		ImageCreator: s.imageCreator,
		ImageReplier: s.imageReplier,
		Guard:        s.guard,
		Messages:     s.messages,
		Prompts:      s.prompts,
		Metrics:      s.metrics,
		Logger:       s.logger,
		DrawPool:     s.drawPool,
		DrawStates:   s.drawStates,
		Operations:   s.quotaEnforcer,
		AcquirePaidWork: func(ctx context.Context, meta *types.MessageContext) (func(), bool) {
			return acquirePaidWork(ctx, s, meta, types.ExecutionLaneDraw)
		},
		JobTimeout:     s.workerPolicy.drawJobTimeout,
		MaxQueueAge:    s.workerPolicy.drawMaxQueueAge,
		CleanupTimeout: s.workerPolicy.drawCleanupTimeout,
		QuotaLimit:     quotaLimit,
		AskLockTimeout: askLockTimeout(s),
	}
}

var _ draw.Runtime = serviceRuntime{}

func newDrawPackageController(s *Service) draw.Controller {
	return draw.Controller{Deps: drawDepsVal(s)}
}
