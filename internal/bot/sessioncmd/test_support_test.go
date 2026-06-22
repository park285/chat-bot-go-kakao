package sessioncmd

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type ReplyCommand = bottypes.ReplyCommand

type IncomingMessage = bottypes.IncomingMessage

const userLockScopeImage = UserLockScopeImage

func assertSingleReply(t *testing.T, messages []string, want string) {
	t.Helper()

	if len(messages) != 1 || messages[0] != want {
		t.Fatalf("messages = %#v, want single reply %q", messages, want)
	}
}

func assertNoReplies(t *testing.T, messages []string) {
	t.Helper()

	if len(messages) != 0 {
		t.Fatalf("messages = %#v, want no replies", messages)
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
	catalog              Catalog
	defaultChatModel     string
	irisClient           replier
	memory               MemoryContextClient
	messages             *messageprovider.Provider
	metadataRepo         MetadataRepo
	metrics              *stubMetrics
	sessions             SessionStore
	sessionAllowedModels []string
	sessionMaxCount      int
	sessionMaxListSize   int
	sessionMaxPinned     int
	userLocker           userLocker
}

type testService struct {
	in partialServiceForTest
}

func newPartialServiceForTest(in partialServiceForTest) *testService {
	return &testService{in: in}
}

func (s *testService) Deps() Deps {
	deps := Deps{
		Catalog:              s.in.catalog,
		MetadataRepo:         s.in.metadataRepo,
		Sessions:             s.in.sessions,
		Memory:               s.in.memory,
		Messages:             s.in.messages,
		SessionMaxCount:      s.in.sessionMaxCount,
		SessionMaxListSize:   s.in.sessionMaxListSize,
		SessionMaxPinned:     s.in.sessionMaxPinned,
		SessionAllowedModels: s.in.sessionAllowedModels,
		DefaultChatModel:     s.in.defaultChatModel,
	}

	deps.Runtime = testSessionRuntime{deps: &deps, replier: s.in.irisClient, locker: s.in.userLocker}

	return deps
}

func (s *testService) HandleIncoming(ctx context.Context, msg *IncomingMessage) {
	parsed := parse.ParseCommand(msg.Text)
	meta := &messageContext{RoomID: msg.RoomID, ThreadID: msg.ThreadID, UserID: msg.UserID}
	controller := Controller{Deps: s.Deps()}

	switch parsed.Kind {
	case parse.CommandSessionModelSet:
		controller.HandleSessionModelSetCommand(ctx, meta, parsed)
	case parse.CommandSessionModel:
		controller.HandleSessionModelCommand(ctx, meta, parsed)
	case parse.CommandSessionLoad:
		if s.in.metrics != nil {
			s.in.metrics.ignored++
		}
	default:
		if s.in.metrics != nil {
			s.in.metrics.ignored++
		}
	}
}

type testSessionRuntime struct {
	deps    *Deps
	replier replier
	locker  userLocker
}

func (r testSessionRuntime) SendSessionReply(ctx context.Context, meta *messageContext, message, _ string) bool {
	if r.replier == nil {
		return true
	}

	_ = r.replier.SendReply(ctx, ReplyCommand{RoomID: meta.RoomID, Message: message})

	return true
}

func (r testSessionRuntime) AcquireSessionUserLock(ctx context.Context, meta *messageContext, scope UserLockScope, ttl time.Duration) (func(), bool) {
	if r.locker == nil {
		return func() {}, true
	}

	handle, ok, err := r.locker.Acquire(ctx, userLockKey(meta, scope), ttl)
	if err != nil || !ok {
		return nil, false
	}

	return func() { _ = handle.Release(ctx) }, true
}

func (r testSessionRuntime) ResolveActiveSessionUnderLock(ctx context.Context, meta *messageContext) bool {
	if r.deps == nil {
		return true
	}

	return (Controller{Deps: *r.deps}).ResolveActiveSession(ctx, meta) == nil
}

func (r testSessionRuntime) AcquireAskLockForMutation(context.Context, *messageContext) func() {
	return func() {}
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

func (s *stubSessionStore) AppendTurnPair(context.Context, string, string, string, string, string, cliproxy.TokenUsage, string) error {
	return nil
}

func (s *stubSessionStore) AppendTurnPairManaged(context.Context, string, string, string, string, string, cliproxy.TokenUsage, string) error {
	return nil
}

func (s *stubSessionStore) Reset(_ context.Context, roomID, threadID, userID string) error {
	s.resetCalls++

	s.resetRoom = roomID
	s.resetThread = threadID
	s.resetUser = userID

	return s.resetErr
}

type stubMemoryContextClient struct {
	chatSettings    UserChatSettings
	chatSettingsErr error
	chatSetCalls    int
	chatSetPatch    UserChatSettingsPatch
	resetErr        error
	resetCalls      int
}

func (s *stubMemoryContextClient) ResetMemory(context.Context, string, string) error {
	s.resetCalls++

	return s.resetErr
}

func (s *stubMemoryContextClient) GetChatSettings(context.Context, string) (UserChatSettings, error) {
	return s.chatSettings, s.chatSettingsErr
}

func (s *stubMemoryContextClient) SetChatSettings(_ context.Context, _ string, patch UserChatSettingsPatch) (UserChatSettings, error) {
	s.chatSetCalls++

	s.chatSetPatch = patch

	if s.chatSettingsErr != nil {
		return UserChatSettings{}, s.chatSettingsErr
	}

	if patch.ClearModel {
		s.chatSettings.Model = ""
	}

	if patch.Model != nil {
		s.chatSettings.Model = *patch.Model
	}

	if patch.ClearTemperature {
		s.chatSettings.Temperature = nil
	}

	if patch.Temperature != nil {
		temp := *patch.Temperature

		s.chatSettings.Temperature = &temp
	}

	return s.chatSettings, nil
}

type stubMetrics struct {
	ignored int
}

func userLockKey(meta *messageContext, scope UserLockScope) string {
	if meta == nil {
		return ""
	}

	userID := strings.TrimSpace(meta.UserID)
	if userID == "" {
		return ""
	}

	userID = userlock.EscapeLockKeyPart(userID)

	roomID := userlock.NormalizeLockKeyPart(meta.RoomID, "room-root")

	if scope == UserLockScopeSession {
		return "bot:lock:" + string(scope) + ":" + roomID + ":" + userID
	}

	if (scope == UserLockScopeAsk || scope == UserLockScopeImage) && meta.ActiveSessionID != "" {
		sessionPart := userlock.EscapeLockKeyPart(meta.ActiveSessionID)
		return "bot:lock:" + string(scope) + ":" + roomID + ":" + sessionPart + ":" + userID
	}

	threadID := userlock.NormalizeLockKeyPart(meta.SessionThreadKey(), "thread-root")

	return "bot:lock:" + string(scope) + ":" + roomID + ":" + threadID + ":" + userID
}

func promptCacheKey(meta *messageContext) string {
	if meta.ActiveSessionID != "" {
		parts := []string{meta.ActiveSessionID}
		if meta.SessionModel != "" {
			parts = append(parts, meta.SessionModel)
		}

		return "kakao:" + truncatedHash(strings.Join(parts, ":"))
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

	return "kakao:" + truncatedHash(strings.Join(filtered, ":"))
}

func truncatedHash(input string) string {
	const maxHexChars = 32

	normalized := strings.Join(strings.Fields(strings.TrimSpace(input)), " ")
	if normalized == "" {
		return ""
	}

	sum := sha256.Sum256([]byte(normalized))
	encoded := hex.EncodeToString(sum[:])

	if len(encoded) <= maxHexChars {
		return encoded
	}

	return encoded[:maxHexChars]
}
