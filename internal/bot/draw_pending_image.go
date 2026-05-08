package bot

import (
	"context"
	"errors"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

type drawEditPromptSnapshot struct {
	prompt            string
	systemInstruction string
}

func (s drawController) handleIncomingDrawImageEdit(ctx context.Context, meta *messageContext, imageURL, promptText string, observeAccepted bool) {
	if s.rejectIfBanned(meta) {
		return
	}

	if s.skipThreadedImageIfGraftNotReady(meta) {
		return
	}

	userID := strings.TrimSpace(meta.userID)
	if userID == "" {
		s.observeIgnoredCommand()

		return
	}

	if isNilDependency(s.imageCreator) || isNilDependency(s.imageReplier) {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.unavailable"), replyPolicy{
			failureLog: "send draw unavailable message failed",
		})

		return
	}

	if err := s.guard.EnsureSafeFrom(promptText, "user_prompt"); err != nil {
		s.handleGuardFailure(ctx, meta, err)

		return
	}

	if !s.resolveActiveSessionUnderLock(ctx, meta) {
		return
	}

	snapshot, ok := s.buildDrawEditPromptSnapshot(ctx, meta, promptText)
	if !ok {
		return
	}

	baseImage, ok := s.downloadDrawEditBaseImage(ctx, meta, imageURL)
	if !ok {
		return
	}

	request := s.buildUploadedDrawEditRequest(snapshot.prompt, snapshot.systemInstruction, baseImage)

	release, locked := s.acquireUserLock(ctx, meta, userLockScopeDraw, drawImageTimeout+userLockSlack)
	if !locked {
		return
	}

	if !s.enqueueDrawEdit(ctx, meta, promptText, request, release, observeAccepted) {
		release()
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.queue_full"), replyPolicy{
			failureLog: "send draw queue full message failed",
		})

		return
	}
}

func (s drawController) buildDrawEditPromptSnapshot(ctx context.Context, meta *messageContext, promptText string) (drawEditPromptSnapshot, bool) {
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

func (s drawController) downloadDrawEditBaseImage(ctx context.Context, meta *messageContext, imageURL string) (DrawImageBlob, bool) {
	if s.logger != nil {
		s.logger.Debug("image_download_attempt",
			slog.String("room", meta.roomID),
			slog.String("user_id", meta.userID),
			slog.String("image_url", imageURL),
		)
	}

	result, err := s.downloadImageFn(ctx, imageURL)
	if err != nil {
		(imageController(s)).logImageDownloadFailure(meta.userID, err, imageURL)
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.image.download_failed"), replyPolicy{
			failureLog: "send draw edit image download failure message failed",
		})

		return DrawImageBlob{}, false
	}

	if s.logger != nil {
		s.logger.Debug("image_download_success",
			slog.String("room", meta.roomID),
			slog.String("user_id", meta.userID),
			slog.Int("size_bytes", len(result.Data)),
			slog.String("mime_type", result.MIMEType),
		)
	}

	return DrawImageBlob{
		Data:     append([]byte(nil), result.Data...),
		MIMEType: result.MIMEType,
	}, true
}

func (s drawController) reserveDrawQuota(ctx context.Context, meta *messageContext) (int, bool) {
	if s.quotaEnforcer == nil || s.isImageQuotaExemptRoom(meta) || s.isImageQuotaExemptUser(meta) {
		return -1, true
	}

	var qe *QuotaExceededError

	remaining, err := s.quotaEnforcer.Reserve(ctx, meta.userID)
	if err == nil {
		return remaining, true
	}

	if errors.As(err, &qe) {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.quota_exceeded",
			messageprovider.P("Used", qe.Used),
			messageprovider.P("Limit", qe.Limit),
		), replyPolicy{
			failureLog: "send draw quota exceeded message failed",
		})

		return -1, false
	}

	if errors.Is(err, ErrQuotaUnavailable) {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.quota_unavailable"), replyPolicy{
			failureLog: "send draw quota unavailable message failed",
		})

		return -1, false
	}

	s.handleDrawGenerationError(ctx, meta, err)

	return -1, false
}
