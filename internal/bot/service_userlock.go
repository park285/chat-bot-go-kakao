package bot

import (
	"context"
	"log/slog"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
)

type userLockHandle = userlock.Handle

type userLocker = userlock.Locker

type userLockScope string

const (
	userLockScopeAsk     userLockScope = "ask"
	userLockScopeImage   userLockScope = "image"
	userLockScopeSim     userLockScope = "sim"
	userLockScopeDraw    userLockScope = "draw"
	userLockScopeSummary userLockScope = "summary"
	userLockScopeSession userLockScope = "session"
)

var (
	ErrUserLockKeyUnavailable     = userlock.ErrKeyUnavailable
	ErrUserLockBackendUnavailable = userlock.ErrBackendUnavailable
)

func resolveUserLockKey(meta *messageContext, scope userLockScope) (string, error) {
	key := userLockKey(meta, scope)
	if key == "" {
		return "", ErrUserLockKeyUnavailable
	}

	return key, nil
}

func userLockKey(meta *messageContext, scope userLockScope) string {
	if meta == nil {
		return ""
	}

	userID := strings.TrimSpace(meta.UserID)
	if userID == "" {
		return ""
	}

	userID = userlock.EscapeLockKeyPart(userID)

	roomID := userlock.NormalizeLockKeyPart(meta.RoomID, "room-root")

	if scope == userLockScopeSession {
		return "bot:lock:" + string(scope) + ":" + roomID + ":" + userID
	}

	if isSessionAnswerLockScope(scope) && meta.ActiveSessionID != "" {
		sessionPart := userlock.EscapeLockKeyPart(meta.ActiveSessionID)
		return "bot:lock:" + string(scope) + ":" + roomID + ":" + sessionPart + ":" + userID
	}

	if scope == userLockScopeAsk || scope == userLockScopeSummary {
		return "bot:lock:" + string(scope) + ":" + roomID + ":" + userID
	}

	threadID := userlock.NormalizeLockKeyPart(meta.SessionThreadKey(), "thread-root")

	return "bot:lock:" + string(scope) + ":" + roomID + ":" + threadID + ":" + userID
}

func isSessionAnswerLockScope(scope userLockScope) bool {
	return scope == userLockScopeAsk || scope == userLockScopeImage
}

const userLockSlack = 15 * time.Second

const sessionResolveLockTimeout = 5 * time.Second

func (s *Service) acquireUserLock(ctx context.Context, meta *messageContext, scope userLockScope, ttl time.Duration) (func(), bool) {
	key, err := resolveUserLockKey(meta, scope)
	if err != nil {
		return s.rejectUserLockFailure(ctx, meta, scope, "", "bot_user_lock_key_unavailable", err)
	}

	handle, ok, err := s.userLocker.Acquire(ctx, key, positiveDuration(ttl, time.Minute))
	if err != nil {
		return s.rejectUserLockFailure(ctx, meta, scope, key, "bot_user_lock_acquire_failed", err)
	}

	if !ok {
		return rejectAlreadyProcessing(
			ctx,
			meta,
			scope,
			s.logger,
			s.metrics,
			s.messages.Get("bot.errors.already_processing"),
			s.sendReplyWithPolicy,
		)
	}

	return s.newUserLockReleaseFunc(ctx, meta, scope, key, handle), true
}

func (s *Service) rejectUserLockFailure(
	ctx context.Context,
	meta *messageContext,
	scope userLockScope,
	key, event string,
	err error,
) (func(), bool) {
	logUserLockFailure(s.logger, meta, scope, key, event, err)
	s.sendReplyWithPolicy(ctx, meta,
		s.messages.Get("bot.errors.generation_failed"),
		replyPolicy{failureLog: "send_user_lock_failure_message_failed"},
	)

	return nil, false
}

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
		replyPolicy{failureLog: "send_already_processing_message_failed"},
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
		releaseCtx, cancel := withDetachedCleanupTimeout(ctx, time.Second)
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
