package draw

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"
	"github.com/park285/shared-go/v2/pkg/reflectutil"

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

	release, locked := s.Deps.Runtime.AcquireUserLock(ctx, meta, types.LockScopeDraw, 0)
	if !locked {
		return
	}

	defer func() { releaseDrawLock(release) }()

	snapshot, ok := s.buildDrawEditPromptSnapshot(ctx, meta, promptText)
	if !ok {
		return
	}

	baseImage, ok := s.loadDrawEditBaseImage(ctx, meta, loader, failureURL, validationAsGenerationFailure)
	if !ok {
		return
	}

	request := s.buildUploadedDrawEditRequest(snapshot.prompt, snapshot.systemInstruction, baseImage)

	jobRelease := release

	release = nil

	if !s.enqueueDrawEdit(ctx, meta, promptText, request, jobRelease, observeAccepted) {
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

func (s Controller) reserveDrawQuota(ctx context.Context, meta *types.MessageContext) (quota.DrawOperation, bool) {
	exempt := s.Deps.Runtime.IsImageQuotaExemptRoom(meta) || s.Deps.Runtime.IsImageQuotaExemptUser(meta)

	var reservation quota.DrawOperation

	err := quota.ErrUnavailable

	if s.Deps.Operations != nil {
		// 영속 claim lease는 worker 예산을 유지하고 release 소유 draw 잠금과 분리한다.
		lease := s.Deps.MaxQueueAge + s.Deps.JobTimeout + max(s.Deps.CleanupTimeout, 0) + lockSlack

		reservation, err = s.Deps.Operations.ReserveDraw(ctx, meta, exempt, lease)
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
