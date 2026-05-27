package profile

import (
	"context"
	"errors"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func (c Controller) HandleProfileTipCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.profile.usage"), "send profile usage message failed")
}

func (c Controller) HandleProfileCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	if c.Deps.Runtime.RejectIfBanned(meta) {
		return
	}

	mentions := mentionTargets(c.Deps.Runtime, meta, parsed.Prompt)
	if len(mentions) == 0 {
		c.HandleProfileTipCommand(ctx, meta, parse.ParsedCommand{})

		return
	}

	if c.Deps.ProfileLookup == nil {
		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.profile.unavailable"), "send profile unavailable message failed")

		return
	}

	targetUserID := strings.TrimSpace(mentions[0].UserID)

	imageURLs, err := c.Deps.ProfileLookup.LookupProfileImages(ctx, meta.RoomID, targetUserID)
	if err != nil {
		c.handleProfileLookupFailure(ctx, meta, targetUserID, err)

		return
	}

	if len(imageURLs) == 0 {
		c.handleProfileLookupFailure(ctx, meta, targetUserID, ErrProfileImageNotFound)

		return
	}

	c.sendProfileImages(ctx, meta, targetUserID, imageURLs)
}

func (c Controller) sendProfileImages(ctx context.Context, meta *messageContext, targetUserID string, imageURLs []string) {
	replyCtx := c.Deps.Runtime.ReplyContext(ctx)
	profileCount := len(imageURLs)

	for i, imageURL := range imageURLs {
		if !c.sendProfileImage(ctx, replyCtx, meta, targetUserID, imageURL, i+1, profileCount) {
			return
		}
	}
}

func (c Controller) sendProfileImage(
	ctx context.Context,
	replyCtx context.Context,
	meta *messageContext,
	targetUserID string,
	imageURL string,
	profileIndex int,
	profileCount int,
) bool {
	c.logProfileImageDownloadAttempt(meta, targetUserID, imageURL, profileIndex, profileCount)

	result, err := c.Deps.Runtime.DownloadImage(ctx, imageURL)
	if err != nil {
		c.handleProfileImageDownloadFailure(ctx, meta, targetUserID, imageURL, profileIndex, profileCount, err)

		return false
	}

	c.logProfileImageDownloadSuccess(meta, targetUserID, result, profileIndex, profileCount)

	if err := c.Deps.Runtime.SendImageReply(replyCtx, c.Deps.Runtime.ImageReplyCommand(meta, result.Data)); err != nil {
		c.handleProfileImageSendFailure(ctx, meta, targetUserID, profileIndex, profileCount, err)

		return false
	}

	return true
}

func (c Controller) logProfileImageDownloadAttempt(
	meta *messageContext,
	targetUserID string,
	imageURL string,
	profileIndex int,
	profileCount int,
) {
	if c.Deps.Logger != nil {
		c.Deps.Logger.Info("profile_image_download_attempt",
			slog.String("room", meta.RoomID),
			slog.String("user_id", meta.UserID),
			slog.String("target_user_id", targetUserID),
			slog.Int("profile_index", profileIndex),
			slog.Int("profile_count", profileCount),
			slog.String("image_url", imageURL),
		)
	}
}

func (c Controller) handleProfileImageDownloadFailure(
	ctx context.Context,
	meta *messageContext,
	targetUserID string,
	imageURL string,
	profileIndex int,
	profileCount int,
	err error,
) {
	if c.Deps.Logger != nil {
		c.Deps.Logger.Warn("profile_image_download_failed",
			slog.String("room", meta.RoomID),
			slog.String("user_id", meta.UserID),
			slog.String("target_user_id", targetUserID),
			slog.Int("profile_index", profileIndex),
			slog.Int("profile_count", profileCount),
			slog.String("image_url", imageURL),
			slog.Any("error", err),
		)
	}

	c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.profile.download_failed"), "send profile image download failure message failed")
}

func (c Controller) logProfileImageDownloadSuccess(
	meta *messageContext,
	targetUserID string,
	result *ImageDownloadResult,
	profileIndex int,
	profileCount int,
) {
	if c.Deps.Logger != nil {
		c.Deps.Logger.Info("profile_image_download_success",
			slog.String("room", meta.RoomID),
			slog.String("user_id", meta.UserID),
			slog.String("target_user_id", targetUserID),
			slog.Int("profile_index", profileIndex),
			slog.Int("profile_count", profileCount),
			slog.Int("size_bytes", len(result.Data)),
			slog.String("mime_type", result.MIMEType),
		)
	}
}

func (c Controller) handleProfileImageSendFailure(
	ctx context.Context,
	meta *messageContext,
	targetUserID string,
	profileIndex int,
	profileCount int,
	err error,
) {
	if c.Deps.Logger != nil {
		c.Deps.Logger.Error("profile_image_send_failed",
			slog.String("room", meta.RoomID),
			slog.String("user_id", meta.UserID),
			slog.String("target_user_id", targetUserID),
			slog.Int("profile_index", profileIndex),
			slog.Int("profile_count", profileCount),
			slog.Any("error", err),
		)
	}

	c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.profile.image_send_failed"), "send profile image send failure message failed")
}

func (c Controller) handleProfileLookupFailure(ctx context.Context, meta *messageContext, targetUserID string, err error) {
	if c.Deps.Logger != nil {
		c.Deps.Logger.Warn("profile_lookup_failed",
			slog.String("room", meta.RoomID),
			slog.String("user_id", meta.UserID),
			slog.String("target_user_id", targetUserID),
			slog.Any("error", err),
		)
	}

	switch {
	case errors.Is(err, ErrProfileImageNotFound):
		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.profile.not_found"), "send profile not found message failed")
	case errors.Is(err, ErrProfileLookupUnavailable):
		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.profile.unavailable"), "send profile unavailable message failed")
	default:
		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.profile.lookup_failed"), "send profile lookup failure message failed")
	}
}
