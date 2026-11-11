package bot

import (
	"log/slog"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sessioncmd"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func fixedTestPromptTime() time.Time {
	return time.Date(2026, time.March, 14, 18, 11, 18, 0, time.FixedZone("KST", 9*60*60))
}

func testPromptSession() session.Session {
	return session.Session{
		Turns: []session.Turn{
			{Role: testRoleUser, Content: "previous user"},
			{Role: testRoleAssistant, Content: testPrevAssistant},
			{Role: testRoleSystem, Content: "ignored becomes user"},
			{Role: testRoleAssistant, Content: testWhitespace},
		},
	}
}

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

func assertMessagesPrefix(t *testing.T, got, want []ai.Message) {
	t.Helper()

	for i, expected := range want {
		if got[i] != expected {
			t.Fatalf("messages[%d] = %#v, want %#v", i, got[i], expected)
		}
	}
}

type partialServiceForTest struct {
	catalog            sessioncmd.Catalog
	defaultChatModel   string
	irisClient         replier
	userPreferences    userPreferencesStore
	messages           *messageprovider.Provider
	metadataRepo       sessionMetadataRepo
	metrics            botMetrics
	sessions           sessionStore
	sessionMaxCount    int
	sessionMaxListSize int
	sessionMaxPinned   int
	userLocker         userlock.Locker
}

func newPartialServiceForTest(in partialServiceForTest) *Service {
	if in.catalog == nil {
		in.catalog = &stubCatalogForResolve{}

		if in.metadataRepo == nil {
			in.metadataRepo = &stubMetadataRepoForResolve{}
		}
	}

	logger := slog.New(slog.DiscardHandler)
	metrics := newBotMetrics(in.metrics)
	svc := &Service{
		serviceCoreDeps: &serviceCoreDeps{
			sessions:        in.sessions,
			userPreferences: in.userPreferences,
			irisClient:      in.irisClient,
			messages:        in.messages,
			metrics:         metrics,
			logger:          logger,
		},
		escalationCtl: newEscalationController(nil, metrics, logger),
		paidWork:      newPaidWorkLimiter(defaultPaidWorkMaxWaiters, defaultPaidWorkWait),
		userLocker:    in.userLocker,
		serviceSessionDeps: &serviceSessionDeps{
			catalog:            in.catalog,
			metadataRepo:       in.metadataRepo,
			sessionMaxCount:    in.sessionMaxCount,
			sessionMaxListSize: in.sessionMaxListSize,
			sessionMaxPinned:   in.sessionMaxPinned,
			defaultChatModel:   in.defaultChatModel,
		},
		serviceAsyncDeps:     &serviceAsyncDeps{},
		serviceRuntimeConfig: &serviceRuntimeConfig{},
	}

	svc.userLock = userLockDeps{
		locker:    in.userLocker,
		logger:    logger,
		metrics:   metrics,
		messages:  in.messages,
		sendReply: svc.sendReplyWithPolicy,
	}
	svc.controllers.session = sessioncmd.Controller{Deps: sessionCmdDeps(svc)}

	return svc
}
