package bot

import (
	"context"
	"log/slog"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

type userLockDeps struct {
	locker    userlock.Locker
	logger    *slog.Logger
	metrics   botMetrics
	messages  *messageprovider.Provider
	sendReply func(context.Context, *types.MessageContext, string, types.ReplyPolicy) bool
}

func resolveUserLockKey(meta *types.MessageContext, scope types.LockScope) (string, error) {
	key := userLockKey(meta, scope)
	if key == "" {
		return "", userlock.ErrKeyUnavailable
	}

	return key, nil
}

// userLockKey는 문맥의 스레드별 분리와 무관하게 세션 변경·유료 작업을 room/user로 제한하여 병렬 과금을 막는다.
func userLockKey(meta *types.MessageContext, scope types.LockScope) string {
	if meta == nil {
		return ""
	}

	userID := strings.TrimSpace(meta.UserID)
	if userID == "" {
		return ""
	}

	userID = userlock.EscapeLockKeyPart(userID)

	roomID := userlock.NormalizeLockKeyPart(meta.RoomID, "room-root")

	if scope == types.LockScopeSession || isPaidUserLockScope(scope) {
		return "bot:lock:" + string(scope) + ":" + roomID + ":" + userID
	}

	threadID := userlock.NormalizeLockKeyPart(meta.SessionThreadKey(), "thread-root")

	return "bot:lock:" + string(scope) + ":" + roomID + ":" + threadID + ":" + userID
}

func isPaidUserLockScope(scope types.LockScope) bool {
	return scope == types.LockScopeAsk || scope == types.LockScopeImage || scope == types.LockScopeDraw || scope == types.LockScopeSummary
}

const userLockSlack = 15 * time.Second

// sessionCommandLockTimeout은 세션 명령과 관리 대상 변경이 함께 잡는 Ask·Image 잠금의 만료 시간이다.
// Session·Draw 잠금은 acquire가 만료 없이 release까지 유지한다.
const sessionCommandLockTimeout = 30 * time.Second

func (s *Service) acquireUserLock(ctx context.Context, meta *types.MessageContext, scope types.LockScope, ttl time.Duration) (func(), bool) {
	return s.userLock.acquire(ctx, meta, scope, ttl)
}

func (d *userLockDeps) acquire(ctx context.Context, meta *types.MessageContext, scope types.LockScope, ttl time.Duration) (func(), bool) {
	key, err := resolveUserLockKey(meta, scope)
	if err != nil {
		return d.rejectFailure(ctx, meta, scope, "", "bot_user_lock_key_unavailable", err)
	}

	lockTTL := ttl

	if scope == types.LockScopeSession || scope == types.LockScopeDraw {
		// 세션 변경과 draw는 준비/자식 작업의 실제 종료 후 release까지 소유권을 유지한다.
		lockTTL = 0
	}

	handle, ok, err := d.locker.Acquire(ctx, key, lockTTL)
	if err != nil {
		return d.rejectFailure(ctx, meta, scope, key, "bot_user_lock_acquire_failed", err)
	}

	if !ok {
		return rejectAlreadyProcessing(
			ctx,
			meta,
			scope,
			d.logger,
			d.metrics,
			d.messages.Get("bot.errors.already_processing"),
			d.sendReply,
		)
	}

	return d.newReleaseFunc(ctx, meta, scope, key, handle), true
}

func (d *userLockDeps) rejectFailure(
	ctx context.Context,
	meta *types.MessageContext,
	scope types.LockScope,
	key, event string,
	err error,
) (func(), bool) {
	logUserLockFailure(d.logger, meta, scope, key, event, err)
	d.sendReply(ctx, meta,
		d.messages.Get("bot.errors.generation_failed"),
		types.ReplyPolicy{FailureLog: "send_user_lock_failure_message_failed"},
	)

	return nil, false
}

func logUserLockFailure(logger *slog.Logger, meta *types.MessageContext, scope types.LockScope, key, event string, err error) {
	if logger == nil {
		return
	}

	attrs := []any{
		slog.String("room", meta.RoomID),
		slog.String("user_id", privacylog.Ref(meta.UserID)),
		slog.String("thread_id", meta.ThreadID),
		slog.String("session_thread_id", meta.SessionThreadKey()),
		slog.String("scope", string(scope)),
		slog.Any("error", err),
	}

	if key != "" {
		attrs = append(attrs, slog.String("lock_key_ref", privacylog.Ref(key)))
	}

	logger.Warn(event, attrs...)
}

func rejectAlreadyProcessing(
	ctx context.Context,
	meta *types.MessageContext,
	scope types.LockScope,
	logger *slog.Logger,
	metrics botMetrics,
	message string,
	sendReplyWithPolicy func(context.Context, *types.MessageContext, string, types.ReplyPolicy) bool,
) (func(), bool) {
	metrics.ObserveBotAlreadyProcessing()

	if logger != nil {
		logger.Info("bot_ask_rejected_already_processing",
			slog.String("room", meta.RoomID),
			slog.String("user_id", privacylog.Ref(meta.UserID)),
			slog.String("thread_id", meta.ThreadID),
			slog.String("session_thread_id", meta.SessionThreadKey()),
			slog.String("scope", string(scope)),
		)
	}

	sendReplyWithPolicy(ctx, meta,
		message,
		types.ReplyPolicy{FailureLog: "send_already_processing_message_failed"},
	)

	return nil, false
}

func (d *userLockDeps) newReleaseFunc(
	ctx context.Context,
	meta *types.MessageContext,
	scope types.LockScope,
	key string,
	handle userlock.Handle,
) func() {
	return func() {
		releaseCtx, cancel := withDetachedCleanupTimeout(ctx, time.Second)
		defer cancel()

		if releaseErr := handle.Release(releaseCtx); releaseErr != nil && d.logger != nil {
			d.logger.Warn("bot_user_lock_release_failed",
				slog.String("room", meta.RoomID),
				slog.String("user_id", privacylog.Ref(meta.UserID)),
				slog.String("thread_id", meta.ThreadID),
				slog.String("session_thread_id", meta.SessionThreadKey()),
				slog.String("lock_key_ref", privacylog.Ref(key)),
				slog.String("scope", string(scope)),
				slog.Any("error", releaseErr),
			)
		}
	}
}
