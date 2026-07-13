package draw

import (
	"context"
	"log/slog"
	"strings"

	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

type drawEditPromptSnapshot struct {
	prompt            string
	systemInstruction string
}

func (s Controller) handleIncomingDrawImageEdit(ctx context.Context, meta *MessageMeta, imageURL, promptText string, observeAccepted bool) {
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

	if isNilDependency(s.Deps.ImageCreator) || isNilDependency(s.Deps.ImageReplier) {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.draw.unavailable"), ReplyPolicy{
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

	baseImage, ok := s.downloadDrawEditBaseImage(ctx, meta, imageURL)
	if !ok {
		return
	}

	request := s.buildUploadedDrawEditRequest(snapshot.prompt, snapshot.systemInstruction, baseImage)

	release, locked := s.Deps.Runtime.AcquireUserLock(ctx, meta, LockScopeDraw, s.Deps.Runtime.DrawLockTimeout())
	if !locked {
		return
	}

	if !s.enqueueDrawEdit(ctx, meta, promptText, request, release, observeAccepted) {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.draw.queue_full"), ReplyPolicy{
			FailureLog: "send_draw_queue_full_message_failed",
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
	if s.Deps.Logger != nil {
		s.Deps.Logger.Debug("image_download_attempt",
			slog.String("room", meta.RoomID),
			slog.String("user_id", meta.UserID),
			slog.String("image_url", imageURL),
		)
	}

	result, err := s.Deps.Runtime.DownloadImage(ctx, imageURL)
	if err != nil {
		s.Deps.Runtime.LogImageDownloadFailure(meta.UserID, err, imageURL)
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.image.download_failed"), ReplyPolicy{
			FailureLog: "send_draw_edit_image_download_failure_message_failed",
		})

		return DrawImageBlob{}, false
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
		s.handleDrawGenerationError(ctx, meta, err)

		return DrawImageBlob{}, false
	}

	return DrawImageBlob{
		Data:     append([]byte(nil), result.Data...),
		MIMEType: result.MIMEType,
	}, true
}

func (s Controller) reserveDrawQuota(ctx context.Context, meta *MessageMeta) (QuotaReservation, bool) {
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
		), ReplyPolicy{
			FailureLog: "send_draw_quota_exceeded_message_failed",
		})

		return QuotaReservation{Remaining: -1}, false
	}

	if unavailable {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.draw.quota_unavailable"), ReplyPolicy{
			FailureLog: "send_draw_quota_unavailable_message_failed",
		})

		return QuotaReservation{Remaining: -1}, false
	}

	s.handleDrawGenerationError(ctx, meta, err)

	return QuotaReservation{Remaining: -1}, false
}
