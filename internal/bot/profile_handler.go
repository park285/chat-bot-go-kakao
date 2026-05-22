package bot

import (
	"context"
	"errors"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func (s profileController) handleProfileTipCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.profile.usage"), replyPolicy{
		failureLog: "send profile usage message failed",
	})
}

func (s profileController) handleProfileCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	targetUserID := strings.TrimSpace(parsed.Prompt)
	if targetUserID == "" {
		s.handleProfileTipCommand(ctx, meta, parse.ParsedCommand{})

		return
	}

	if s.profileLookup == nil || s.imageReplier == nil || s.downloadImageFn == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.profile.unavailable"), replyPolicy{
			failureLog: "send profile unavailable message failed",
		})

		return
	}

	imageURLs, err := s.profileLookup.LookupProfileImages(ctx, meta.roomID, targetUserID)
	if err != nil {
		s.handleProfileLookupFailure(ctx, meta, targetUserID, err)

		return
	}

	if len(imageURLs) == 0 {
		s.handleProfileLookupFailure(ctx, meta, targetUserID, errProfileImageNotFound)

		return
	}

	s.sendProfileImages(ctx, meta, targetUserID, imageURLs)
}

func (s profileController) sendProfileImages(ctx context.Context, meta *messageContext, targetUserID string, imageURLs []string) {
	replyCtx := replyContext(ctx)
	profileCount := len(imageURLs)

	for i, imageURL := range imageURLs {
		if !s.sendProfileImage(ctx, replyCtx, meta, targetUserID, imageURL, i+1, profileCount) {
			return
		}
	}
}

func (s profileController) sendProfileImage(
	ctx context.Context,
	replyCtx context.Context,
	meta *messageContext,
	targetUserID string,
	imageURL string,
	profileIndex int,
	profileCount int,
) bool {
	s.logProfileImageDownloadAttempt(meta, targetUserID, imageURL, profileIndex, profileCount)

	result, err := s.downloadImageFn(ctx, imageURL)
	if err != nil {
		s.handleProfileImageDownloadFailure(ctx, meta, targetUserID, imageURL, profileIndex, profileCount, err)

		return false
	}

	s.logProfileImageDownloadSuccess(meta, targetUserID, result, profileIndex, profileCount)

	if err := s.imageReplier.SendImageReply(replyCtx, imageReplyCommand(meta, result.Data)); err != nil {
		s.handleProfileImageSendFailure(ctx, meta, targetUserID, profileIndex, profileCount, err)

		return false
	}

	return true
}

func (s profileController) logProfileImageDownloadAttempt(
	meta *messageContext,
	targetUserID string,
	imageURL string,
	profileIndex int,
	profileCount int,
) {
	if s.logger != nil {
		s.logger.Info("profile_image_download_attempt",
			slog.String("room", meta.roomID),
			slog.String("user_id", meta.userID),
			slog.String("target_user_id", targetUserID),
			slog.Int("profile_index", profileIndex),
			slog.Int("profile_count", profileCount),
			slog.String("image_url", imageURL),
		)
	}
}

func (s profileController) handleProfileImageDownloadFailure(
	ctx context.Context,
	meta *messageContext,
	targetUserID string,
	imageURL string,
	profileIndex int,
	profileCount int,
	err error,
) {
	if s.logger != nil {
		s.logger.Warn("profile_image_download_failed",
			slog.String("room", meta.roomID),
			slog.String("user_id", meta.userID),
			slog.String("target_user_id", targetUserID),
			slog.Int("profile_index", profileIndex),
			slog.Int("profile_count", profileCount),
			slog.String("image_url", imageURL),
			slog.Any("error", err),
		)
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.profile.download_failed"), replyPolicy{
		failureLog: "send profile image download failure message failed",
	})
}

func (s profileController) logProfileImageDownloadSuccess(
	meta *messageContext,
	targetUserID string,
	result *ImageDownloadResult,
	profileIndex int,
	profileCount int,
) {
	if s.logger != nil {
		s.logger.Info("profile_image_download_success",
			slog.String("room", meta.roomID),
			slog.String("user_id", meta.userID),
			slog.String("target_user_id", targetUserID),
			slog.Int("profile_index", profileIndex),
			slog.Int("profile_count", profileCount),
			slog.Int("size_bytes", len(result.Data)),
			slog.String("mime_type", result.MIMEType),
		)
	}
}

func (s profileController) handleProfileImageSendFailure(
	ctx context.Context,
	meta *messageContext,
	targetUserID string,
	profileIndex int,
	profileCount int,
	err error,
) {
	if s.logger != nil {
		s.logger.Error("profile_image_send_failed",
			slog.String("room", meta.roomID),
			slog.String("user_id", meta.userID),
			slog.String("target_user_id", targetUserID),
			slog.Int("profile_index", profileIndex),
			slog.Int("profile_count", profileCount),
			slog.Any("error", err),
		)
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.profile.image_send_failed"), replyPolicy{
		failureLog: "send profile image send failure message failed",
	})
}

func (s profileController) handleProfileLookupFailure(ctx context.Context, meta *messageContext, targetUserID string, err error) {
	if s.logger != nil {
		s.logger.Warn("profile_lookup_failed",
			slog.String("room", meta.roomID),
			slog.String("user_id", meta.userID),
			slog.String("target_user_id", targetUserID),
			slog.Any("error", err),
		)
	}

	switch {
	case errors.Is(err, errProfileImageNotFound):
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.profile.not_found"), replyPolicy{
			failureLog: "send profile not found message failed",
		})
	case errors.Is(err, errProfileLookupUnavailable):
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.profile.unavailable"), replyPolicy{
			failureLog: "send profile unavailable message failed",
		})
	default:
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.profile.lookup_failed"), replyPolicy{
			failureLog: "send profile lookup failure message failed",
		})
	}
}
