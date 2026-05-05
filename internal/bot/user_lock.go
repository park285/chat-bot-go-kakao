package bot

import (
	"context"
	"errors"
	"net/url"
	"strings"
	"time"
)

type userLockScope string

const (
	userLockScopeAsk     userLockScope = "ask"
	userLockScopeImage   userLockScope = "image"
	userLockScopeSim     userLockScope = "sim"
	userLockScopeDraw    userLockScope = "draw"
	userLockScopeSession userLockScope = "session" // 세션 변경 직렬화 (room:user 단위)
)

var (
	ErrUserLockKeyUnavailable     = errors.New("user lock key unavailable")
	ErrUserLockBackendUnavailable = errors.New("user lock backend unavailable")
)

type userLockHandle interface {
	Release(ctx context.Context) error
}

type userLocker interface {
	Acquire(ctx context.Context, key string, ttl time.Duration) (userLockHandle, bool, error)
}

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

	userID := strings.TrimSpace(meta.userID)
	if userID == "" {
		return ""
	}

	userID = escapeUserLockKeyPart(userID)

	roomID := normalizeUserLockKeyPart(meta.roomID, "room-root")

	// 세션 변경 락: room + user 단위 (threadID 불필요)
	if scope == userLockScopeSession {
		return "bot:lock:" + string(scope) + ":" + roomID + ":" + userID
	}

	// 세션에 답변을 쓰는 락: activeSessionID가 있으면 session 기반, 없으면 thread 기반 (레거시 호환)
	if isSessionAnswerLockScope(scope) && meta.activeSessionID != "" {
		sessionPart := escapeUserLockKeyPart(meta.activeSessionID)
		return "bot:lock:" + string(scope) + ":" + roomID + ":" + sessionPart + ":" + userID
	}

	threadID := normalizeUserLockKeyPart(meta.sessionThreadKey(), "thread-root")

	return "bot:lock:" + string(scope) + ":" + roomID + ":" + threadID + ":" + userID
}

func isSessionAnswerLockScope(scope userLockScope) bool {
	return scope == userLockScopeAsk || scope == userLockScopeImage
}

func normalizeUserLockKeyPart(raw, fallback string) string {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		trimmed = fallback
	}

	return escapeUserLockKeyPart(trimmed)
}

func escapeUserLockKeyPart(raw string) string {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return ""
	}

	return url.QueryEscape(trimmed)
}
