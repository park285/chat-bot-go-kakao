package bot

import (
	"strings"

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

	userID := strings.TrimSpace(meta.userID)
	if userID == "" {
		return ""
	}

	userID = userlock.EscapeLockKeyPart(userID)

	roomID := userlock.NormalizeLockKeyPart(meta.roomID, "room-root")

	if scope == userLockScopeSession {
		return "bot:lock:" + string(scope) + ":" + roomID + ":" + userID
	}

	if isSessionAnswerLockScope(scope) && meta.activeSessionID != "" {
		sessionPart := userlock.EscapeLockKeyPart(meta.activeSessionID)
		return "bot:lock:" + string(scope) + ":" + roomID + ":" + sessionPart + ":" + userID
	}

	threadID := userlock.NormalizeLockKeyPart(meta.sessionThreadKey(), "thread-root")

	return "bot:lock:" + string(scope) + ":" + roomID + ":" + threadID + ":" + userID
}

func isSessionAnswerLockScope(scope userLockScope) bool {
	return scope == userLockScopeAsk || scope == userLockScopeImage
}
