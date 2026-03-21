package bot

import (
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const testThreadID = "thread-1"

func fixedTestPromptTime() time.Time {
	return time.Date(2026, time.March, 14, 18, 11, 18, 0, time.FixedZone("KST", 9*60*60))
}

func testPromptSession() session.Session {
	return session.Session{
		Turns: []session.Turn{
			{Role: "user", Content: "previous user"},
			{Role: "assistant", Content: "previous assistant"},
			{Role: "system", Content: "ignored becomes user"},
			{Role: "assistant", Content: "   "},
		},
	}
}

func testPersonalHits() []MemoryHit {
	return []MemoryHit{
		{ID: "m1", Score: 0.91},
		{ID: "m2", Score: 0.87},
	}
}

func testPersonalRecords() []MemoryRecord {
	return []MemoryRecord{
		{ID: "m1", Title: "Title 1", Summary: "Summary 1", Importance: 0.7, CreatedAt: time.Date(2026, time.March, 10, 0, 0, 0, 0, time.UTC)},
		{ID: "m2", Title: "Title 2", Summary: "Summary 2", Body: "Body 2", Importance: 0.9, CreatedAt: time.Date(2026, time.March, 11, 0, 0, 0, 0, time.UTC)},
	}
}

func testKnowledgeHits() []MemoryHit {
	return []MemoryHit{{ID: "k1", Score: 0.73}}
}

func testKnowledgeRecords() []MemoryRecord {
	return []MemoryRecord{{ID: "k1", Title: "Hololive News", Summary: "New concert announced", Importance: 0.8, CreatedAt: time.Date(2026, time.March, 12, 0, 0, 0, 0, time.UTC)}}
}

func testMemoryContext() MemoryContext {
	return MemoryContext{
		PersonalHits:    testPersonalHits(),
		PersonalRecords: testPersonalRecords(),
		KnowledgeHits:   []MemoryHit{{ID: "k1", Score: 0.74}},
		Knowledge:       testKnowledgeRecords(),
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
	for len(publisher.requests) < want && time.Now().Before(deadline) {
		time.Sleep(10 * time.Millisecond)
	}

	if len(publisher.requests) != want {
		t.Fatalf("publisher.requests = %#v, want %d requests", publisher.requests, want)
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

func assertPromptContextTail(t *testing.T, got []cliproxy.Message) {
	t.Helper()

	if got[6].Role != messageRoleSystem || !strings.Contains(got[6].Content, "memory header") || got[7].Role != messageRoleSystem || !strings.Contains(got[7].Content, "knowledge header") {
		t.Fatalf("prompt context tail = %#v", got[6:8])
	}
}
