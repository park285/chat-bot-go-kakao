package profile

import (
	"context"
	"errors"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

func (c Controller) HandleProfileTipCommand(ctx context.Context, meta *types.MessageContext, _ parse.ParsedCommand) {
	c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.profile.usage"), types.ReplyPolicy{FailureLog: "send_profile_usage_message_failed"})
}

func (c Controller) HandleProfileCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	mentions := mentionTargets(meta, parsed.Prompt)
	if len(mentions) == 0 {
		c.HandleProfileTipCommand(ctx, meta, parse.ParsedCommand{})

		return
	}

	if c.Deps.ProfileLookup == nil {
		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.profile.unavailable"), types.ReplyPolicy{FailureLog: "send_profile_unavailable_message_failed"})

		return
	}

	targetUserID := strings.TrimSpace(mentions[0].UserID)

	imageURLs, err := c.Deps.ProfileLookup.LookupProfileImages(ctx, meta.RoomID, targetUserID)
	if err != nil {
		c.handleProfileLookupFailure(ctx, meta, err)

		return
	}

	if len(imageURLs) == 0 {
		c.handleProfileLookupFailure(ctx, meta, ErrProfileImageNotFound)

		return
	}

	c.sendProfileImages(ctx, meta, imageURLs)
}

func (c Controller) sendProfileImages(ctx context.Context, meta *types.MessageContext, imageURLs []string) {
	profileCount := len(imageURLs)

	for i, imageURL := range imageURLs {
		if !c.sendProfileImage(ctx, meta, imageURL, i+1, profileCount) {
			return
		}
	}
}

func (c Controller) sendProfileImage(
	ctx context.Context,
	meta *types.MessageContext,
	imageURL string,
	profileIndex int,
	profileCount int,
) bool {
	var result *types.ImageDownloadResult

	var err error

	candidates := profileImageDownloadCandidates(imageURL)
	for candidateIndex, candidateURL := range candidates {
		c.logProfileImageDownloadAttempt(meta, candidateIndex+1, len(candidates), profileIndex, profileCount)

		result, err = c.Deps.Runtime.DownloadProfileMedia(ctx, candidateURL)
		if err == nil {
			break
		}
	}

	if result == nil && err == nil {
		err = ErrProfileImageNotFound
	}

	if err != nil {
		c.handleProfileImageDownloadFailure(ctx, meta, profileIndex, profileCount, err)

		return false
	}

	if result == nil {
		c.handleProfileImageDownloadFailure(ctx, meta, profileIndex, profileCount, ErrProfileImageNotFound)

		return false
	}

	c.logProfileImageDownloadSuccess(meta, result, profileIndex, profileCount)

	if err := c.Deps.Runtime.SendImageReply(ctx, irisreply.ImageReplyCommand(meta, result.Data, result.MIMEType)); err != nil {
		c.handleProfileImageSendFailure(ctx, meta, profileIndex, profileCount, err)

		return false
	}

	return true
}

func (c Controller) logProfileImageDownloadAttempt(
	meta *types.MessageContext,
	candidateIndex int,
	candidateCount int,
	profileIndex int,
	profileCount int,
) {
	if c.Deps.Logger != nil {
		c.Deps.Logger.Info("profile_image_download_attempt",
			slog.String("room", meta.RoomID),
			slog.String("user_id", privacylog.Ref(meta.UserID)),
			slog.String("chat_log_id", meta.ChatLogID),
			slog.Int("profile_index", profileIndex),
			slog.Int("profile_count", profileCount),
			slog.Int("candidate_index", candidateIndex),
			slog.Int("candidate_count", candidateCount),
		)
	}
}

func (c Controller) handleProfileImageDownloadFailure(
	ctx context.Context,
	meta *types.MessageContext,
	profileIndex int,
	profileCount int,
	err error,
) {
	if c.Deps.Logger != nil {
		c.Deps.Logger.Warn("profile_image_download_failed",
			slog.String("room", meta.RoomID),
			slog.String("user_id", privacylog.Ref(meta.UserID)),
			slog.String("chat_log_id", meta.ChatLogID),
			slog.Int("profile_index", profileIndex),
			slog.Int("profile_count", profileCount),
			slog.Any("error", err),
		)
	}

	c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.profile.download_failed"), types.ReplyPolicy{FailureLog: "send_profile_image_download_failure_message_failed"})
}

func (c Controller) logProfileImageDownloadSuccess(
	meta *types.MessageContext,
	result *types.ImageDownloadResult,
	profileIndex int,
	profileCount int,
) {
	if c.Deps.Logger != nil {
		c.Deps.Logger.Info("profile_image_download_success",
			slog.String("room", meta.RoomID),
			slog.String("user_id", privacylog.Ref(meta.UserID)),
			slog.String("chat_log_id", meta.ChatLogID),
			slog.Int("profile_index", profileIndex),
			slog.Int("profile_count", profileCount),
			slog.Int("size_bytes", len(result.Data)),
			slog.String("mime_type", result.MIMEType),
		)
	}
}

func (c Controller) handleProfileImageSendFailure(
	ctx context.Context,
	meta *types.MessageContext,
	profileIndex int,
	profileCount int,
	err error,
) {
	if c.Deps.Logger != nil {
		c.Deps.Logger.Error("profile_image_send_failed",
			slog.String("room", meta.RoomID),
			slog.String("user_id", privacylog.Ref(meta.UserID)),
			slog.String("chat_log_id", meta.ChatLogID),
			slog.Int("profile_index", profileIndex),
			slog.Int("profile_count", profileCount),
			slog.Any("error", err),
		)
	}

	c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.profile.image_send_failed"), types.ReplyPolicy{FailureLog: "send_profile_image_send_failure_message_failed"})
}

func (c Controller) handleProfileLookupFailure(ctx context.Context, meta *types.MessageContext, err error) {
	if c.Deps.Logger != nil {
		c.Deps.Logger.Warn("profile_lookup_failed",
			slog.String("room", meta.RoomID),
			slog.String("user_id", privacylog.Ref(meta.UserID)),
			slog.String("chat_log_id", meta.ChatLogID),
			slog.Any("error", err),
		)
	}

	switch {
	case errors.Is(err, ErrProfileImageNotFound):
		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.profile.not_found"), types.ReplyPolicy{FailureLog: "send_profile_not_found_message_failed"})
	case errors.Is(err, ErrProfileLookupUnavailable):
		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.profile.unavailable"), types.ReplyPolicy{FailureLog: "send_profile_unavailable_message_failed"})
	default:
		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.profile.lookup_failed"), types.ReplyPolicy{FailureLog: "send_profile_lookup_failure_message_failed"})
	}
}
