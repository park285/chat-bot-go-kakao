package draw

import (
	"context"
	"errors"
	"fmt"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

type drawEditPromptSnapshot struct {
	prompt            string
	systemInstruction string
}

var (
	errDrawImageInputEmpty       = errors.New("draw image input is empty")
	errDrawImageDownloadNoResult = errors.New("draw image download returned no result")
)

func (s Controller) HandleIncomingDrawImageEdit(ctx context.Context, meta *types.MessageContext, imageURL, promptText string) {
	s.handleUploadedDrawEdit(ctx, meta, promptText, func(loadCtx context.Context) (types.ImageDownloadResult, bool) {
		return s.downloadDrawEditBaseImage(loadCtx, meta, imageURL)
	})
}

func (s Controller) HandleIncomingDrawImageEditBlob(ctx context.Context, meta *types.MessageContext, promptText string, loader DrawImageLoader) {
	s.handleUploadedDrawEdit(ctx, meta, promptText, func(loadCtx context.Context) (types.ImageDownloadResult, bool) {
		return s.loadDrawEditBaseImage(loadCtx, meta, loader, "", false)
	})
}

func (s Controller) handleUploadedDrawEdit(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	loadImage func(context.Context) (types.ImageDownloadResult, bool),
) {
	if s.rejectMissingDrawUser(meta) {
		return
	}

	s.admitDraw(ctx, meta, promptText, func(ctx context.Context) (drawGenerationRequest, bool) {
		snapshot, ok := s.buildDrawEditPromptSnapshot(ctx, meta, promptText)
		if !ok {
			return drawGenerationRequest{}, false
		}

		baseImage, ok := loadImage(ctx)
		if !ok {
			return drawGenerationRequest{}, false
		}

		return s.buildUploadedDrawEditRequest(snapshot.prompt, snapshot.systemInstruction, baseImage), true
	})
}

func (s Controller) buildDrawEditPromptSnapshot(ctx context.Context, meta *types.MessageContext, promptText string) (drawEditPromptSnapshot, bool) {
	release, ok := s.acquireDrawSnapshotLock(ctx, meta)
	if !ok {
		return drawEditPromptSnapshot{}, false
	}

	defer release()

	return drawEditPromptSnapshot{
		prompt:            s.buildDrawPromptWithSessionContext(ctx, meta, promptText),
		systemInstruction: s.loadDrawSystemInstruction(),
	}, true
}

func (s Controller) downloadDrawEditBaseImage(ctx context.Context, meta *types.MessageContext, imageURL string) (types.ImageDownloadResult, bool) {
	return s.loadDrawEditBaseImage(ctx, meta, func(loadCtx context.Context) (types.ImageDownloadResult, error) {
		result, err := s.Deps.Runtime.DownloadDrawImage(loadCtx, imageURL)
		if err != nil {
			return types.ImageDownloadResult{}, fmt.Errorf("download draw edit base image: %w", err)
		}

		if result == nil {
			return types.ImageDownloadResult{}, errDrawImageDownloadNoResult
		}

		return types.ImageDownloadResult{Data: result.Data, MIMEType: result.MIMEType}, nil
	}, imageURL, true)
}

func (s Controller) loadDrawEditBaseImage(ctx context.Context, meta *types.MessageContext, loader DrawImageLoader, failureURL string, validationAsGenerationFailure bool) (types.ImageDownloadResult, bool) {
	// Debug가 꺼져 있으면 privacylog.Ref의 해시 계산까지 건너뛴다.
	if s.Deps.Logger != nil && s.Deps.Logger.Enabled(ctx, slog.LevelDebug) {
		s.Deps.Logger.Debug("image_download_attempt",
			slog.String("room", meta.RoomID),
			slog.String("user_id", privacylog.Ref(meta.UserID)),
		)
	}

	if loader == nil {
		s.handleDrawInputError(ctx, meta, errDrawImageInputEmpty, failureURL)

		return types.ImageDownloadResult{}, false
	}

	result, err := loader(ctx)
	if err != nil {
		s.handleDrawInputError(ctx, meta, err, failureURL)

		return types.ImageDownloadResult{}, false
	}

	if len(result.Data) == 0 {
		s.handleDrawInputError(ctx, meta, errDrawImageInputEmpty, failureURL)

		return types.ImageDownloadResult{}, false
	}

	if s.Deps.Logger != nil && s.Deps.Logger.Enabled(ctx, slog.LevelDebug) {
		s.Deps.Logger.Debug("image_download_success",
			slog.String("room", meta.RoomID),
			slog.String("user_id", privacylog.Ref(meta.UserID)),
			slog.Int("size_bytes", len(result.Data)),
			slog.String("mime_type", result.MIMEType),
		)
	}

	if err := validateGeneratedDrawImage(&DrawImageResult{ImageData: result.Data}); err != nil {
		if validationAsGenerationFailure {
			s.handleDrawGenerationError(ctx, meta, err)
		} else {
			s.handleDrawInputError(ctx, meta, err, failureURL)
		}

		return types.ImageDownloadResult{}, false
	}

	return types.ImageDownloadResult{
		Data:     append([]byte(nil), result.Data...),
		MIMEType: result.MIMEType,
	}, true
}

func (s Controller) handleDrawInputError(ctx context.Context, meta *types.MessageContext, err error, failureURL string) {
	s.Deps.Runtime.LogImageDownloadFailure(meta.UserID, err, failureURL)
	s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.image.download_failed"), types.ReplyPolicy{
		FailureLog: "send_draw_edit_image_download_failure_message_failed",
	})
}

func (s Controller) reserveDrawQuota(ctx context.Context, meta *types.MessageContext) (quota.DrawOperation, bool) {
	exempt := s.Deps.Runtime.IsImageQuotaExemptRoom(meta) || s.Deps.Runtime.IsImageQuotaExemptUser(meta)

	var reservation quota.DrawOperation

	err := quota.ErrUnavailable

	if s.Deps.Operations != nil {
		reservation, err = s.Deps.Operations.ReserveDraw(ctx, meta, exempt, s.Deps.QuotaLease)
	}

	if err == nil {
		return reservation, true
	}

	if qe, ok := errors.AsType[*quota.ExceededError](err); ok {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.draw.quota_exceeded",
			messageprovider.P("Used", qe.Used),
			messageprovider.P("Limit", qe.Limit),
		), types.ReplyPolicy{
			FailureLog: "send_draw_quota_exceeded_message_failed",
		})

		return quota.DrawOperation{}, false
	}

	if errors.Is(err, quota.ErrUnavailable) {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.draw.quota_unavailable"), types.ReplyPolicy{
			FailureLog: "send_draw_quota_unavailable_message_failed",
		})

		return quota.DrawOperation{}, false
	}

	s.handleDrawGenerationError(ctx, meta, err)

	return quota.DrawOperation{}, false
}
