package bot

import (
	"context"
	"log/slog"
	"time"
)

func logUserLockFailure(logger *slog.Logger, meta *messageContext, scope userLockScope, key, event string, err error) {
	if logger == nil {
		return
	}

	attrs := []any{
		slog.String("room", meta.RoomID),
		slog.String("user_id", meta.UserID),
		slog.String("thread_id", meta.ThreadID),
		slog.String("session_thread_id", meta.SessionThreadKey()),
		slog.String("scope", string(scope)),
		slog.Any("error", err),
	}

	if key != "" {
		attrs = append(attrs, slog.String("key", key))
	}

	logger.Warn(event, attrs...)
}

func rejectAlreadyProcessing(
	ctx context.Context,
	meta *messageContext,
	scope userLockScope,
	logger *slog.Logger,
	metrics botMetrics,
	message string,
	sendReplyWithPolicy func(context.Context, *messageContext, string, replyPolicy) bool,
) (func(), bool) {
	metrics.ObserveBotAlreadyProcessing()

	if logger != nil {
		logger.Info("bot_ask_rejected_already_processing",
			slog.String("room", meta.RoomID),
			slog.String("user_id", meta.UserID),
			slog.String("thread_id", meta.ThreadID),
			slog.String("session_thread_id", meta.SessionThreadKey()),
			slog.String("scope", string(scope)),
		)
	}

	sendReplyWithPolicy(ctx, meta,
		message,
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
				slog.String("room", meta.RoomID),
				slog.String("user_id", meta.UserID),
				slog.String("thread_id", meta.ThreadID),
				slog.String("session_thread_id", meta.SessionThreadKey()),
				slog.String("key", key),
				slog.String("scope", string(scope)),
				slog.Any("error", releaseErr),
			)
		}
	}
}
