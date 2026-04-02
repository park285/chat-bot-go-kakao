package bot

import (
	"context"
	"net/url"
	"strings"
	"time"
)

type userLockScope string

const (
	userLockScopeAsk   userLockScope = "ask"
	userLockScopeImage userLockScope = "image"
	userLockScopeSim   userLockScope = "sim"
	userLockScopeDraw  userLockScope = "draw"
)

type userLockHandle interface {
	Release(ctx context.Context) error
}

type userLocker interface {
	Acquire(ctx context.Context, key string, ttl time.Duration) (userLockHandle, bool, error)
}

type noopUserLockHandle struct{}

func (noopUserLockHandle) Release(context.Context) error { return nil }

func userLockKey(meta *messageContext, scope userLockScope) string {
	if meta == nil {
		return ""
	}

	userID := strings.TrimSpace(meta.userID)
	if userID == "" {
		return ""
	}

	userID = escapeUserLockKeyPart(userID)

	if scope == userLockScopeDraw {
		return "bot:lock:draw:" + userID
	}

	roomID := normalizeUserLockKeyPart(meta.roomID, "room-root")
	threadID := normalizeUserLockKeyPart(meta.threadID, "thread-root")

	return "bot:lock:" + string(scope) + ":" + roomID + ":" + threadID + ":" + userID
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
