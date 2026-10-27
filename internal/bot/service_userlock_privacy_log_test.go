package bot

import (
	"bytes"
	"context"
	"errors"
	"log/slog"
	"regexp"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

const (
	userLockCanaryRoom   = "18446744073709551615"
	userLockCanaryUser   = "8691114094424718810"
	userLockCanaryThread = "4611686018427387904"
)

var lockKeyRefPattern = regexp.MustCompile(`"lock_key_ref":"[0-9a-f]{16}"`)

func newUserLockPrivacyLogger() (*slog.Logger, *bytes.Buffer) {
	buf := &bytes.Buffer{}

	return slog.New(slog.NewJSONHandler(buf, nil)), buf
}

func userLockCanaryMeta() *types.MessageContext {
	return &types.MessageContext{
		RoomID:   userLockCanaryRoom,
		UserID:   userLockCanaryUser,
		ThreadID: userLockCanaryThread,
	}
}

func assertLockKeyNotLogged(t *testing.T, logs, event, key string) {
	t.Helper()

	if !strings.Contains(logs, `"msg":"`+event+`"`) {
		t.Fatalf("event %q missing from logs; assertion would be vacuous. logs=%s", event, logs)
	}

	if strings.Contains(logs, key) {
		t.Fatalf("composite lock key %q leaked into logs: %s", key, logs)
	}

	for _, part := range []string{userLockCanaryRoom, userLockCanaryThread, privacylog.Ref(userLockCanaryUser)} {
		if !strings.Contains(logs, part) {
			t.Fatalf("canonical identifier %q dropped; central masking has nothing to mask. logs=%s", part, logs)
		}
	}

	if !lockKeyRefPattern.MatchString(logs) {
		t.Fatalf("lock_key_ref correlation attr missing or malformed. logs=%s", logs)
	}
}

func TestUserLockFailureLogOmitsCompositeLockKey(t *testing.T) {
	t.Parallel()

	logger, buf := newUserLockPrivacyLogger()
	meta := userLockCanaryMeta()

	key := userLockKey(meta, types.LockScopeDraw)
	if key == "" {
		t.Fatal("userLockKey() = \"\", want a composite lock key")
	}

	logUserLockFailure(logger, meta, types.LockScopeDraw, key, "bot_user_lock_acquire_failed", errors.New("valkey unavailable"))

	assertLockKeyNotLogged(t, buf.String(), "bot_user_lock_acquire_failed", key)
}

type failingReleaseHandle struct{}

func (failingReleaseHandle) Release(context.Context) error {
	return errors.New("release rejected")
}

func TestUserLockReleaseFailureLogOmitsCompositeLockKey(t *testing.T) {
	t.Parallel()

	logger, buf := newUserLockPrivacyLogger()
	meta := userLockCanaryMeta()

	key := userLockKey(meta, types.LockScopeImage)
	if key == "" {
		t.Fatal("userLockKey() = \"\", want a composite lock key")
	}

	deps := userLockDeps{logger: logger}

	release := deps.newReleaseFunc(t.Context(), meta, types.LockScopeImage, key, failingReleaseHandle{})
	release()

	assertLockKeyNotLogged(t, buf.String(), "bot_user_lock_release_failed", key)
}
