package bot

import (
	"context"
	"errors"
	"log/slog"
	"strings"
)

func (s *Service) handleProfileTipCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.profile.usage"), replyPolicy{
		failureLog: "send profile usage message failed",
	})
}

//nolint:gocyclo,funlen,maintidx // 조회, 다운로드, 전송 실패를 사용자 메시지로 분기하는 경로를 한곳에서 유지한다.
func (s *Service) handleProfileCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	targetUserID := strings.TrimSpace(parsed.Prompt)
	if targetUserID == "" {
		s.handleProfileTipCommand(ctx, meta, ParsedCommand{})

		return
	}

	if s.profileLookup == nil || s.imageReplier == nil || s.downloadImageFn == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.profile.unavailable"), replyPolicy{
			failureLog: "send profile unavailable message failed",
		})

		return
	}

	imageURL, err := s.profileLookup.LookupProfileImage(ctx, meta.roomID, targetUserID)
	if err != nil {
		s.handleProfileLookupFailure(ctx, meta, targetUserID, err)

		return
	}

	if s.logger != nil {
		s.logger.Info("profile_image_download_attempt",
			slog.String("room", meta.roomID),
			slog.String("user_id", meta.userID),
			slog.String("target_user_id", targetUserID),
			slog.String("image_url", imageURL),
		)
	}

	result, err := s.downloadImageFn(ctx, imageURL)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("profile_image_download_failed",
				slog.String("room", meta.roomID),
				slog.String("user_id", meta.userID),
				slog.String("target_user_id", targetUserID),
				slog.String("image_url", imageURL),
				slog.Any("error", err),
			)
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.profile.download_failed"), replyPolicy{
			failureLog: "send profile image download failure message failed",
		})

		return
	}

	if s.logger != nil {
		s.logger.Info("profile_image_download_success",
			slog.String("room", meta.roomID),
			slog.String("user_id", meta.userID),
			slog.String("target_user_id", targetUserID),
			slog.Int("size_bytes", len(result.Data)),
			slog.String("mime_type", result.MIMEType),
		)
	}

	replyCtx := replyContext(ctx)
	if err := s.imageReplier.SendImageReply(replyCtx, imageReplyCommand(meta, result.Data)); err != nil {
		if s.logger != nil {
			s.logger.Error("profile_image_send_failed",
				slog.String("room", meta.roomID),
				slog.String("user_id", meta.userID),
				slog.String("target_user_id", targetUserID),
				slog.Any("error", err),
			)
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.profile.image_send_failed"), replyPolicy{
			failureLog: "send profile image send failure message failed",
		})
	}
}

func (s *Service) handleProfileLookupFailure(ctx context.Context, meta *messageContext, targetUserID string, err error) {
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
