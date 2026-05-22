package draw

import (
	"context"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

type drawEditPromptSnapshot struct {
	prompt            string
	systemInstruction string
}

func (s Controller) handleIncomingDrawImageEdit(ctx context.Context, meta *MessageMeta, imageURL, promptText string, observeAccepted bool) {
	if s.rejectIfBanned(meta) {
		return
	}

	if s.skipThreadedImageIfGraftNotReady(meta) {
		return
	}

	userID := strings.TrimSpace(meta.UserID)
	if userID == "" {
		s.observeIgnoredCommand()

		return
	}

	if isNilDependency(s.imageCreator) || isNilDependency(s.imageReplier) {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.unavailable"), ReplyPolicy{
			FailureLog: "send draw unavailable message failed",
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

	release, locked := s.userLock(ctx, meta, LockScopeDraw, drawImageTimeout+lockSlack)
	if !locked {
		return
	}

	if !s.enqueueDrawEdit(ctx, meta, promptText, request, release, observeAccepted) {
		release()
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.queue_full"), ReplyPolicy{
			FailureLog: "send draw queue full message failed",
		})

		return
	}
}

func (s Controller) HandleIncomingDrawImageEdit(ctx context.Context, meta *MessageMeta, imageURL, promptText string, observeAccepted bool) {
	s.handleIncomingDrawImageEdit(ctx, meta, imageURL, promptText, observeAccepted)
}

func (s Controller) buildDrawEditPromptSnapshot(ctx context.Context, meta *MessageMeta, promptText string) (drawEditPromptSnapshot, bool) {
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

func (s Controller) downloadDrawEditBaseImage(ctx context.Context, meta *MessageMeta, imageURL string) (DrawImageBlob, bool) {
	if s.logger != nil {
		s.logger.Debug("image_download_attempt",
			slog.String("room", meta.RoomID),
			slog.String("user_id", meta.UserID),
			slog.String("image_url", imageURL),
		)
	}

	result, err := s.downloadImageFn(ctx, imageURL)
	if err != nil {
		s.logImageDownloadFailure(meta.UserID, err, imageURL)
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.image.download_failed"), ReplyPolicy{
			FailureLog: "send draw edit image download failure message failed",
		})

		return DrawImageBlob{}, false
	}

	if s.logger != nil {
		s.logger.Debug("image_download_success",
			slog.String("room", meta.RoomID),
			slog.String("user_id", meta.UserID),
			slog.Int("size_bytes", len(result.Data)),
			slog.String("mime_type", result.MIMEType),
		)
	}

	return DrawImageBlob{
		Data:     append([]byte(nil), result.Data...),
		MIMEType: result.MIMEType,
	}, true
}

func (s Controller) reserveDrawQuota(ctx context.Context, meta *MessageMeta) (int, bool) {
	if s.reserveQuota == nil || s.isImageQuotaExemptRoom(meta) || s.isImageQuotaExemptUser(meta) {
		return -1, true
	}

	remaining, qe, unavailable, err := s.reserveQuota(ctx, meta.UserID)
	if err == nil {
		return remaining, true
	}

	if qe != nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.quota_exceeded",
			messageprovider.P("Used", qe.Used),
			messageprovider.P("Limit", qe.Limit),
		), ReplyPolicy{
			FailureLog: "send draw quota exceeded message failed",
		})

		return -1, false
	}

	if unavailable {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.quota_unavailable"), ReplyPolicy{
			FailureLog: "send draw quota unavailable message failed",
		})

		return -1, false
	}

	s.handleDrawGenerationError(ctx, meta, err)

	return -1, false
}
