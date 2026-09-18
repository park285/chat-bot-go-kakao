package draw

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"
	"github.com/park285/shared-go/v2/pkg/reflectutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

type drawEditPromptSnapshot struct {
	prompt            string
	systemInstruction string
}

var (
	errDrawImageInputEmpty       = errors.New("draw image input is empty")
	errDrawImageDownloadNoResult = errors.New("draw image download returned no result")
)

func (s Controller) handleIncomingDrawImageEdit(ctx context.Context, meta *types.MessageContext, imageURL, promptText string, observeAccepted bool) {
	s.handleIncomingDrawImageEditWithLoader(ctx, meta, promptText, observeAccepted, func(loadCtx context.Context) (types.ImageDownloadResult, error) {
		result, err := s.Deps.Runtime.DownloadDrawImage(loadCtx, imageURL)
		if err != nil {
			return types.ImageDownloadResult{}, fmt.Errorf("download draw edit image: %w", err)
		}

		if result == nil {
			return types.ImageDownloadResult{}, errDrawImageDownloadNoResult
		}

		return types.ImageDownloadResult{Data: result.Data, MIMEType: result.MIMEType}, nil
	}, imageURL, true)
}

func (s Controller) handleIncomingDrawImageEditWithLoader(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	observeAccepted bool,
	loader DrawImageLoader,
	failureURL string,
	validationAsGenerationFailure bool,
) {
	if s.Deps.Runtime.RejectIfBanned(meta) {
		return
	}

	if s.Deps.Runtime.SkipThreadedImageIfGraftNotReady(meta) {
		return
	}

	userID := strings.TrimSpace(meta.UserID)
	if userID == "" {
		s.Deps.Runtime.ObserveIgnoredCommand()

		return
	}

	if reflectutil.IsNil(s.Deps.ImageCreator) || reflectutil.IsNil(s.Deps.ImageReplier) {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.draw.unavailable"), types.ReplyPolicy{
			FailureLog: "send_draw_unavailable_message_failed",
		})

		return
	}

	if err := checkDrawGuard(s.Deps.Guard, promptText, promptguard.SourceImagePrompt, promptguard.EnforcementInteractive); err != nil {
		s.Deps.Runtime.HandleGuardFailure(ctx, meta, err)

		return
	}

	if !s.Deps.Runtime.ResolveActiveSessionUnderLock(ctx, meta) {
		return
	}

	snapshot, ok := s.buildDrawEditPromptSnapshot(ctx, meta, promptText)
	if !ok {
		return
	}

	baseImage, ok := s.loadDrawEditBaseImage(ctx, meta, loader, failureURL, validationAsGenerationFailure)
	if !ok {
		return
	}

	request := s.buildUploadedDrawEditRequest(snapshot.prompt, snapshot.systemInstruction, baseImage)

	release, locked := s.Deps.Runtime.AcquireUserLock(ctx, meta, types.LockScopeDraw, s.Deps.Runtime.DrawLockTimeout())
	if !locked {
		return
	}

	if !s.enqueueDrawEdit(ctx, meta, promptText, request, release, observeAccepted) {
		s.Deps.Runtime.NotifyDrawQueueFull(ctx, meta, "send_draw_queue_full_message_failed")

		return
	}
}

func (s Controller) HandleIncomingDrawImageEdit(ctx context.Context, meta *types.MessageContext, imageURL, promptText string, observeAccepted bool) {
	s.handleIncomingDrawImageEdit(ctx, meta, imageURL, promptText, observeAccepted)
}

func (s Controller) HandleIncomingDrawImageEditBlob(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	observeAccepted bool,
	loader DrawImageLoader,
) {
	s.handleIncomingDrawImageEditWithLoader(ctx, meta, promptText, observeAccepted, loader, "", false)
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
	if s.Deps.Logger != nil {
		s.Deps.Logger.Debug("image_download_attempt",
			slog.String("room", meta.RoomID),
			slog.String("user_id", meta.UserID),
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

	if s.Deps.Logger != nil {
		s.Deps.Logger.Debug("image_download_success",
			slog.String("room", meta.RoomID),
			slog.String("user_id", meta.UserID),
			slog.Int("size_bytes", len(result.Data)),
			slog.String("mime_type", result.MIMEType),
		)
	}

	if err := validateGeneratedDrawImage(&DrawImageResult{ImageData: result.Data}, defaultDrawStateLimits()); err != nil {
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

func (s Controller) reserveDrawQuota(ctx context.Context, meta *types.MessageContext) (QuotaReservation, bool) {
	if s.Deps.Runtime.IsImageQuotaExemptRoom(meta) || s.Deps.Runtime.IsImageQuotaExemptUser(meta) {
		return QuotaReservation{Remaining: -1}, true
	}

	reservation, qe, unavailable, err := s.Deps.Runtime.ReserveQuota(ctx, meta.UserID)
	if err == nil {
		return reservation, true
	}

	if qe != nil {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.draw.quota_exceeded",
			messageprovider.P("Used", qe.Used),
			messageprovider.P("Limit", qe.Limit),
		), types.ReplyPolicy{
			FailureLog: "send_draw_quota_exceeded_message_failed",
		})

		return QuotaReservation{Remaining: -1}, false
	}

	if unavailable {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.draw.quota_unavailable"), types.ReplyPolicy{
			FailureLog: "send_draw_quota_unavailable_message_failed",
		})

		return QuotaReservation{Remaining: -1}, false
	}

	s.handleDrawGenerationError(ctx, meta, err)

	return QuotaReservation{Remaining: -1}, false
}
