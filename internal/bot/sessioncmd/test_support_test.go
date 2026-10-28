package sessioncmd

import (
	"context"
	"fmt"
	"log/slog"
	"strings"
	"testing"
	"time"

	stringutil "github.com/park285/shared-go/v2/pkg/stringutil"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type ReplyCommand = types.ReplyCommand

type IncomingMessage = types.IncomingMessage

const userLockScopeImage = types.LockScopeImage

func assertSingleReply(t *testing.T, messages []string, want string) {
	t.Helper()

	if len(messages) != 1 || messages[0] != want {
		t.Fatalf("messages = %#v, want single reply %q", messages, want)
	}
}

type replier interface {
	SendReply(context.Context, ReplyCommand) error
}

type userLockHandle interface {
	Release(context.Context) error
}

type userLocker interface {
	Acquire(context.Context, string, time.Duration) (userLockHandle, bool, error)
}

type partialServiceForTest struct {
	catalog            Catalog
	irisClient         replier
	messages           *messageprovider.Provider
	metadataRepo       MetadataRepo
	replyOutbox        SessionReplyDeletionCoordinator
	metrics            *stubMetrics
	sessions           SessionStore
	sessionMaxCount    int
	sessionMaxListSize int
	sessionMaxPinned   int
	userLocker         userLocker
}

type testService struct {
	in partialServiceForTest
}

func newPartialServiceForTest(in partialServiceForTest) *testService {
	return &testService{in: in}
}

func (s *testService) Deps() Deps {
	deps := Deps{
		Catalog:            s.in.catalog,
		MetadataRepo:       s.in.metadataRepo,
		ReplyOutbox:        s.in.replyOutbox,
		Sessions:           s.in.sessions,
		Messages:           s.in.messages,
		SessionMaxCount:    s.in.sessionMaxCount,
		SessionMaxListSize: s.in.sessionMaxListSize,
		SessionMaxPinned:   s.in.sessionMaxPinned,
	}

	deps.Runtime = testSessionRuntime{deps: &deps, replier: s.in.irisClient, locker: s.in.userLocker}

	return deps
}

func (s *testService) HandleIncoming(_ context.Context, _ *IncomingMessage) {
	if s.in.metrics != nil {
		s.in.metrics.ignored++
	}
}

type testSessionRuntime struct {
	deps    *Deps
	replier replier
	locker  userLocker
}

func (r testSessionRuntime) SendSessionReply(ctx context.Context, meta *types.MessageContext, message, _ string) bool {
	if r.replier == nil {
		return true
	}

	return r.replier.SendReply(ctx, ReplyCommand{RoomID: meta.RoomID, Message: message}) == nil
}

func (r testSessionRuntime) AcquireSessionUserLock(ctx context.Context, meta *types.MessageContext, scope types.LockScope, ttl time.Duration) (func(), bool) {
	if r.locker == nil {
		return func() {}, true
	}

	handle, ok, err := r.locker.Acquire(ctx, userLockKey(meta, scope), ttl)
	if err != nil || !ok {
		return nil, false
	}

	return func() {
		if err := handle.Release(ctx); err != nil && r.deps.Logger != nil {
			r.deps.Logger.Warn("bot_user_lock_release_failed", slog.String("error", err.Error()))
		}
	}, true
}

func (r testSessionRuntime) ResolveActiveSessionUnderLock(ctx context.Context, meta *types.MessageContext) bool {
	if r.deps == nil {
		return true
	}

	return (Controller{Deps: *r.deps}).ResolveActiveSession(ctx, meta) == nil
}

func (r testSessionRuntime) AcquireTargetLock(ctx context.Context, meta *types.MessageContext, scope types.LockScope) (func(), error) {
	release, ok := r.AcquireSessionUserLock(ctx, meta, scope, SessionLockTimeout)
	if !ok {
		return nil, fmt.Errorf("%s lock: %w", scope, ErrSessionTargetBusy)
	}

	return release, nil
}

type stubSessionStore struct {
	session     session.Session
	loadErr     error
	resetErr    error
	resetCalls  int
	resetRoom   string
	resetThread string
	resetUser   string
}

func (s *stubSessionStore) Load(context.Context, string, string, string) (session.Session, error) {
	return s.session, s.loadErr
}

func (s *stubSessionStore) AppendTurnPair(context.Context, string, string, string, string, string, ai.TokenUsage, string) error {
	return nil
}

func (s *stubSessionStore) AppendTurnPairManaged(context.Context, string, string, string, string, string, ai.TokenUsage, string) error {
	return nil
}

func (s *stubSessionStore) Reset(_ context.Context, roomID, threadID, userID string) error {
	s.resetCalls++

	s.resetRoom = roomID
	s.resetThread = threadID
	s.resetUser = userID

	return s.resetErr
}

type stubMetrics struct {
	ignored int
}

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

	if scope == types.LockScopeSession {
		return "bot:lock:" + string(scope) + ":" + roomID + ":" + userID
	}

	if (scope == types.LockScopeAsk || scope == types.LockScopeImage) && meta.ActiveSessionID != "" {
		sessionPart := userlock.EscapeLockKeyPart(meta.ActiveSessionID)
		return "bot:lock:" + string(scope) + ":" + roomID + ":" + sessionPart + ":" + userID
	}

	threadID := userlock.NormalizeLockKeyPart(meta.SessionThreadKey(), "thread-root")

	return "bot:lock:" + string(scope) + ":" + roomID + ":" + threadID + ":" + userID
}

func promptCacheKey(meta *types.MessageContext) string {
	if meta.ActiveSessionID != "" {
		return "kakao:" + stringutil.TruncatedLogHash(meta.ActiveSessionID)
	}

	parts := []string{strings.TrimSpace(meta.RoomID), meta.SessionThreadKey(), strings.TrimSpace(meta.UserID)}
	filtered := make([]string, 0, len(parts))

	for _, part := range parts {
		if part != "" {
			filtered = append(filtered, part)
		}
	}

	if len(filtered) == 0 {
		return ""
	}

	return "kakao:" + stringutil.TruncatedLogHash(strings.Join(filtered, ":"))
}
