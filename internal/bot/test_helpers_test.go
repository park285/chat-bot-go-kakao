package bot

import (
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/promptcomposer"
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

func testPersonalHits() []memcapture.Hit {
	return []memcapture.Hit{
		{ID: "m1", Score: 0.91},
		{ID: "m2", Score: 0.87},
	}
}

func testPersonalRecords() []memcapture.Record {
	return []memcapture.Record{
		{ID: "m1", Title: "Title 1", Summary: "Summary 1", Importance: 0.7, CreatedAt: time.Date(2026, time.March, 10, 0, 0, 0, 0, time.UTC)},
		{ID: "m2", Title: "Title 2", Summary: "Summary 2", Body: "Body 2", Importance: 0.9, CreatedAt: time.Date(2026, time.March, 11, 0, 0, 0, 0, time.UTC)},
	}
}

func testMemoryContext() memcapture.Context {
	return memcapture.Context{
		PersonalHits:    testPersonalHits(),
		PersonalRecords: testPersonalRecords(),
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

func waitForPublisherRequests(t *testing.T, publisher *stubPublisher, want int) {
	t.Helper()

	deadline := time.Now().Add(500 * time.Millisecond)
	for publisher.requestCount() < want && time.Now().Before(deadline) {
		time.Sleep(10 * time.Millisecond)
	}

	if got := publisher.snapshotRequests(); len(got) != want {
		t.Fatalf("publisher.requests = %#v, want %d requests", got, want)
	}
}

func assertMessagesPrefix(t *testing.T, got, want []cliproxy.Message) {
	t.Helper()

	for i, expected := range want {
		if got[i] != expected {
			t.Fatalf("messages[%d] = %#v, want %#v", i, got[i], expected)
		}
	}
}

func assertPromptContextMemoryBlock(t *testing.T, got []cliproxy.Message) {
	t.Helper()

	for _, message := range got {
		if message.Role == promptcomposer.MessageRoleUser && strings.Contains(message.Content, "memory header") {
			return
		}
	}

	t.Fatalf("prompt memory block missing from %#v", got)
}

func assertPenultimateUserMessage(t *testing.T, got []cliproxy.Message, want string) {
	t.Helper()

	if len(got) < 2 {
		t.Fatalf("len(messages) = %d, want at least 2", len(got))
	}

	message := got[len(got)-2]
	if message.Role != promptcomposer.MessageRoleUser || message.Content != want {
		t.Fatalf("penultimate message = %#v, want user message %q", message, want)
	}
}

type partialServiceForTest struct {
	catalog              sessionCatalog
	defaultChatModel     string
	irisClient           replier
	memory               memoryContextClient
	messages             *messageprovider.Provider
	metadataRepo         sessionMetadataRepo
	metrics              botMetrics
	sessions             sessionStore
	sessionAllowedModels []string
	sessionMaxCount      int
	sessionMaxListSize   int
	sessionMaxPinned     int
	userLocker           userLocker
}

func newPartialServiceForTest(in partialServiceForTest) *Service {
	return &Service{
		serviceCoreDeps: &serviceCoreDeps{
			sessions:   in.sessions,
			memory:     in.memory,
			irisClient: in.irisClient,
			messages:   in.messages,
			metrics:    in.metrics,
		},
		serviceFeatureDeps: &serviceFeatureDeps{
			userLocker: in.userLocker,
		},
		serviceSessionDeps: &serviceSessionDeps{
			catalog:              in.catalog,
			metadataRepo:         in.metadataRepo,
			sessionMaxCount:      in.sessionMaxCount,
			sessionMaxListSize:   in.sessionMaxListSize,
			sessionMaxPinned:     in.sessionMaxPinned,
			sessionAllowedModels: in.sessionAllowedModels,
			defaultChatModel:     in.defaultChatModel,
		},
		serviceAsyncDeps:     &serviceAsyncDeps{},
		serviceRuntimeConfig: &serviceRuntimeConfig{},
	}
}
