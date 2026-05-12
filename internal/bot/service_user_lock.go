package bot

import (
	"context"
	"log/slog"
	"time"
)

func (s *Service) logUserLockFailure(meta *messageContext, scope userLockScope, key, event string, err error) {
	if s.logger == nil {
		return
	}

	attrs := []any{
		slog.String("room", meta.roomID),
		slog.String("user_id", meta.userID),
		slog.String("thread_id", meta.threadID),
		slog.String("session_thread_id", meta.sessionThreadKey()),
		slog.String("scope", string(scope)),
		slog.Any("error", err),
	}

	if key != "" {
		attrs = append(attrs, slog.String("key", key))
	}

	s.logger.Warn(event, attrs...)
}

func (s *Service) rejectAlreadyProcessing(ctx context.Context, meta *messageContext, scope userLockScope) (func(), bool) {
	s.metrics.ObserveBotAlreadyProcessing()

	if s.logger != nil {
		s.logger.Info("bot_ask_rejected_already_processing",
			slog.String("room", meta.roomID),
			slog.String("user_id", meta.userID),
			slog.String("thread_id", meta.threadID),
			slog.String("session_thread_id", meta.sessionThreadKey()),
			slog.String("scope", string(scope)),
		)
	}

	s.sendReplyWithPolicy(ctx, meta,
		s.messages.Get("bot.errors.already_processing"),
		replyPolicy{failureLog: "send already-processing message failed"},
	)

	return nil, false
}

func (s *Service) newUserLockReleaseFunc(
	ctx context.Context,
	meta *messageContext,
	scope userLockScope,
	key string,
	handle userLockHandle,
) func() {
	return func() {
		releaseCtx, cancel := withDetachedTimeout(ctx, time.Second)
		defer cancel()

		if releaseErr := handle.Release(releaseCtx); releaseErr != nil && s.logger != nil {
			s.logger.Warn("bot_user_lock_release_failed",
				slog.String("room", meta.roomID),
				slog.String("user_id", meta.userID),
				slog.String("thread_id", meta.threadID),
				slog.String("session_thread_id", meta.sessionThreadKey()),
				slog.String("key", key),
				slog.String("scope", string(scope)),
				slog.Any("error", releaseErr),
			)
		}
	}
}
