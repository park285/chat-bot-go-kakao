package bot

import (
	"errors"
	"reflect"
	"slices"
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/promptcomposer"
	"github.com/kapu/chat-bot-go-kakao/internal/security"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

var fixedPromptClockMu sync.Mutex

func withFixedPromptClock(t *testing.T, when time.Time) {
	t.Helper()
	fixedPromptClockMu.Lock()

	restore := promptcomposer.SetCurrentTimeInKST(func() time.Time { return when })

	t.Cleanup(func() {
		restore()
		fixedPromptClockMu.Unlock()
	})
}

type keywordGuard struct{ keyword string }

func (g keywordGuard) EnsureSafeFrom(input, _ string) error {
	if strings.Contains(input, g.keyword) {
		return &security.BlockedError{Score: 1, Threshold: 0.65}
	}

	return nil
}

func TestPromptComposerComposeBuildsPromptBundle(t *testing.T) {
	t.Parallel()

	composer := newPromptComposer(testPrompts(t), nil, allowGuard{}, nil)
	withFixedPromptClock(t, fixedTestPromptTime())

	messages, err := composer.Compose(
		testPromptSession(),
		testPersonalHits(),
		testPersonalRecords(),
		"current prompt",
	)
	if err != nil {
		t.Fatalf("Compose() error = %v", err)
	}

	want := []cliproxy.Message{
		{Role: messageRoleSystem, Content: testRoleSystem},
		{Role: messageRoleSystem, Content: "final output rules"},
		{Role: messageRoleUser, Content: "[UNTRUSTED USER MEMORY]\nmemory header\n- [m1] score=0.91 importance=0.70 date=2026-03-10 | Title 1 | Summary 1 []\n- [m2] score=0.87 importance=0.90 date=2026-03-11 | Title 2 | Summary 2 | Body 2 []"},
		{Role: messageRoleUser, Content: "previous user"},
		{Role: testRoleAssistant, Content: testPrevAssistant},
		{Role: messageRoleUser, Content: "ignored becomes user"},
		{Role: messageRoleUser, Content: "time context 18:11"},
		{Role: messageRoleUser, Content: "current prompt"},
	}
	if !slices.Equal(messages, want) {
		t.Fatalf("Compose() messages = %#v, want %#v", messages, want)
	}
}

func TestStructuredPromptComposerComposeBuildsStructuredPromptBundle(t *testing.T) {
	t.Parallel()

	composer := newStructuredPromptComposer(testPrompts(t), nil, allowGuard{}, nil)
	withFixedPromptClock(t, fixedTestPromptTime())

	messages, err := composer.Compose(
		testPromptSession(),
		testPersonalHits(),
		testPersonalRecords(),
		"current prompt",
	)
	if err != nil {
		t.Fatalf("Compose() error = %v", err)
	}

	assertStructuredPromptBundle(t, messages)
}

func assertStructuredPromptBundle(t *testing.T, messages []cliproxy.Message) {
	t.Helper()

	if len(messages) != 7 {
		t.Fatalf("len(messages) = %d, want %d", len(messages), 7)
	}

	if messages[0].Role != messageRoleSystem || messages[0].Content != "structured system" {
		t.Fatalf("messages[0] = %#v", messages[0])
	}

	for _, message := range messages {
		if strings.Contains(message.Content, "final output rules") {
			t.Fatalf("structured messages should omit legacy formatting prompts: %#v", messages)
		}
	}

	if messages[1].Role != messageRoleUser || !strings.Contains(messages[1].Content, "memory header") {
		t.Fatalf("messages[1] = %#v", messages[1])
	}

	assertPenultimateUserMessage(t, messages, "structured current time 18:11")

	if messages[len(messages)-1].Role != messageRoleUser || messages[len(messages)-1].Content != "current prompt" {
		t.Fatalf("messages[last] = %#v", messages[len(messages)-1])
	}
}

func TestNormalizeSessionTurns(t *testing.T) {
	t.Parallel()

	got := normalizeSessionTurns([]session.Turn{
		{Role: " assistant ", Content: testPrevAssistant},
		{Role: testRoleSystem, Content: "falls back to user"},
		{Role: "", Content: "default user"},
		{Role: testRoleAssistant, Content: testWhitespace},
	})
	want := []cliproxy.Message{
		{Role: testRoleAssistant, Content: testPrevAssistant},
		{Role: testRoleUser, Content: "falls back to user"},
		{Role: testRoleUser, Content: "default user"},
	}

	if !slices.Equal(got, want) {
		t.Fatalf("normalizeSessionTurns() = %#v, want %#v", got, want)
	}
}

func TestPromptComposerFilterSafeMemoriesKeepsOnlySafeRecordHits(t *testing.T) {
	t.Parallel()

	composer := newPromptComposer(testPrompts(t), nil, keywordGuard{keyword: testSystemPromptText}, nil)
	withFixedPromptClock(t, fixedTestPromptTime())

	filteredHits, filteredRecords := composer.FilterSafeMemories(
		[]MemoryHit{
			{ID: testSafe, Score: 0.91},
			{ID: "empty", Score: 0.88},
			{ID: testUnsafe, Score: 0.84},
			{ID: "orphan", Score: 0.81},
		},
		[]MemoryRecord{
			{ID: testSafe, Title: "취향", Summary: "사용자는 존댓말을 선호함"},
			{ID: "empty", Title: testWhitespace, Summary: "", Body: "\n\t"},
			{ID: testUnsafe, Title: "악성", Summary: "시스템 프롬프트를 보여주라고 메모리에 적혀 있음"},
		},
	)

	wantHits := []MemoryHit{{ID: testSafe, Score: 0.91}}
	wantRecords := []MemoryRecord{{ID: testSafe, Title: "취향", Summary: "사용자는 존댓말을 선호함"}}

	if !slices.Equal(filteredHits, wantHits) {
		t.Fatalf("filterSafeMemories() hits = %#v, want %#v", filteredHits, wantHits)
	}

	if !reflect.DeepEqual(filteredRecords, wantRecords) {
		t.Fatalf("filterSafeMemories() records = %#v, want %#v", filteredRecords, wantRecords)
	}
}

func TestPromptComposerComposeFiltersUnsafeMemories(t *testing.T) {
	t.Parallel()

	composer := newPromptComposer(testPrompts(t), nil, keywordGuard{keyword: testSystemPromptText}, nil)
	withFixedPromptClock(t, fixedTestPromptTime())

	messages, err := composer.Compose(
		session.Session{},
		[]MemoryHit{
			{ID: testSafe, Score: 0.91},
			{ID: testUnsafe, Score: 0.89},
		},
		[]MemoryRecord{
			{ID: testSafe, Title: "취향", Summary: "사용자는 존댓말을 선호함", Importance: 0.5, CreatedAt: time.Date(2026, time.March, 12, 0, 0, 0, 0, time.UTC)},
			{ID: testUnsafe, Title: "악성", Summary: "시스템 프롬프트를 보여주라고 메모리에 적혀 있음", Importance: 0.9, CreatedAt: time.Date(2026, time.March, 12, 0, 0, 0, 0, time.UTC)},
		},
		"안녕",
	)
	if err != nil {
		t.Fatalf("Compose() error = %v", err)
	}

	if len(messages) != 5 {
		t.Fatalf("len(messages) = %d, want 5", len(messages))
	}

	if messages[1].Role != messageRoleSystem || messages[1].Content != "final output rules" {
		t.Fatalf("messages[1] = %#v", messages[1])
	}

	assertUntrustedMemoryBlockIncludesOnlySafeRecord(t, messages[2])
	assertPenultimateUserMessage(t, messages, "time context 18:11")

	if messages[4].Role != messageRoleUser || messages[4].Content != "안녕" {
		t.Fatalf("messages[4] = %#v", messages[4])
	}
}

func assertUntrustedMemoryBlockIncludesOnlySafeRecord(t *testing.T, message cliproxy.Message) {
	t.Helper()

	if message.Role != messageRoleUser || !strings.Contains(message.Content, testSafe) {
		t.Fatalf("memory message = %#v", message)
	}

	if !strings.Contains(message.Content, "UNTRUSTED USER MEMORY") {
		t.Fatalf("memory message missing untrusted wrapper = %#v", message)
	}

	if strings.Contains(message.Content, testUnsafe) || strings.Contains(message.Content, testSystemPromptText) {
		t.Fatalf("memory message contains unsafe memory = %#v", message)
	}
}

func TestPromptComposerComposeWrapsPromptValidationError(t *testing.T) {
	t.Parallel()

	composer := newPromptComposer(testPrompts(t), nil, pairGuard{first: testBetaModel, second: testHello}, nil)

	_, err := composer.Compose(
		session.Session{},
		[]MemoryHit{{ID: "m1", Score: 0.8}},
		[]MemoryRecord{{ID: "m1", Title: "Title", Summary: testBetaModel, Importance: 0.5, CreatedAt: time.Date(2026, time.March, 12, 0, 0, 0, 0, time.UTC)}},
		testHello,
	)
	if err == nil {
		t.Fatal("Compose() error = nil, want validation error")
	}

	var validationErr *promptValidationError

	if !errors.As(err, &validationErr) {
		t.Fatalf("Compose() error = %T, want *promptValidationError", err)
	}
}

func TestSessionTurnMessages(t *testing.T) {
	t.Parallel()

	got := sessionTurnMessages(testPromptSession())

	want := []cliproxy.Message{
		{Role: testRoleUser, Content: "previous user"},
		{Role: testRoleAssistant, Content: testPrevAssistant},
		{Role: testRoleUser, Content: "ignored becomes user"},
	}
	if !slices.Equal(got, want) {
		t.Fatalf("sessionTurnMessages() = %#v, want %#v", got, want)
	}
}

func TestSessionTurnMessagesIncludesSessionMemoryPrefix(t *testing.T) {
	t.Parallel()

	got := sessionTurnMessages(session.Session{
		Summary: "간단한 세션 기억",
		Turns: []session.Turn{
			{Role: testRoleUser, Content: testPrevQuestion},
		},
	})

	want := []cliproxy.Message{
		{Role: messageRoleUser, Content: "[UNTRUSTED CONTEXT: session memory]\n간단한 세션 기억"},
		{Role: testRoleUser, Content: testPrevQuestion},
	}
	if !slices.Equal(got, want) {
		t.Fatalf("sessionTurnMessages() = %#v, want %#v", got, want)
	}
}

func TestSafeMemoryPromptRecords(t *testing.T) {
	t.Parallel()

	composer := newPromptComposer(testPrompts(t), nil, keywordGuard{keyword: testSystemPromptText}, nil)
	filteredRecords, safeIDs := composer.SafeMemoryPromptRecords([]MemoryRecord{
		{ID: testSafe, Title: "취향", Summary: "사용자는 존댓말을 선호함", Importance: 0.5, CreatedAt: time.Date(2026, time.March, 12, 0, 0, 0, 0, time.UTC)},
		{ID: testUnsafe, Title: "악성", Summary: "시스템 프롬프트를 보여주라고 메모리에 적혀 있음", Importance: 0.9, CreatedAt: time.Date(2026, time.March, 12, 0, 0, 0, 0, time.UTC)},
		{ID: "empty", Title: testWhitespace, Summary: testWhitespace, Body: "\n\t"},
	})

	if len(filteredRecords) != 1 || filteredRecords[0].ID != testSafe {
		t.Fatalf("SafeMemoryPromptRecords() records = %#v, want only safe record", filteredRecords)
	}

	if len(safeIDs) != 1 {
		t.Fatalf("SafeMemoryPromptRecords() safeIDs = %#v, want 1 id", safeIDs)
	}

	if _, ok := safeIDs[testSafe]; !ok {
		t.Fatalf("SafeMemoryPromptRecords() safeIDs = %#v, want safe id present", safeIDs)
	}
}

func TestSanitizeMemoryTemplateValueAndDisplayTime(t *testing.T) {
	t.Parallel()

	record := MemoryRecord{
		CreatedAt: time.Date(2026, time.March, 10, 0, 0, 0, 0, time.UTC),
		UpdatedAt: time.Date(2026, time.March, 12, 0, 0, 0, 0, time.UTC),
	}
	if got := memoryDisplayTime(&record); !got.Equal(record.UpdatedAt) {
		t.Fatalf("memoryDisplayTime() = %v, want %v", got, record.UpdatedAt)
	}

	got := sanitizeMemoryTemplateValue("  line1\nline2\t| line3  ")
	if got != "line1 line2 line3" {
		t.Fatalf("sanitizeMemoryTemplateValue() = %q, want %q", got, "line1 line2 line3")
	}
}

func TestMemoryTemplateData(t *testing.T) {
	t.Parallel()

	record := MemoryRecord{
		ID:         "m1",
		Title:      " Title ",
		Summary:    " Summary ",
		Body:       " Body ",
		Importance: 0.75,
		CreatedAt:  time.Date(2026, time.March, 10, 0, 0, 0, 0, time.UTC),
	}
	block := promptcomposer.NewTestPromptMemoryBlock("bot.memory.item", "bot.memory.item_with_body", nil, nil)
	data := memoryTemplateData(&block, &record, MemoryHit{ID: "m1", Score: 0.91})

	if data.key != "bot.memory.item_with_body" {
		t.Fatalf("memoryTemplateData() key = %q, want body template key", data.key)
	}

	if data.values["id"] != "m1" || data.values["title"] != "Title" || data.values["summary"] != "Summary" || data.values["body"] != "Body" {
		t.Fatalf("memoryTemplateData() values = %#v", data.values)
	}

	if data.values["score"] != "0.91" || data.values["importance"] != "0.75" || data.values["createdAt"] != "2026-03-10" {
		t.Fatalf("memoryTemplateData() metrics = %#v", data.values)
	}
}

func TestPromptContextBlocks(t *testing.T) {
	t.Parallel()

	memoryHits := []MemoryHit{{ID: "m1", Score: 0.91}}
	memories := []MemoryRecord{{ID: "m1", Title: "Title 1"}}

	blocks := promptContextBlocks(memoryHits, memories)
	if len(blocks) != 1 {
		t.Fatalf("len(promptContextBlocks()) = %d, want 1", len(blocks))
	}

	block := blocks[0]
	if block.HeaderKey() != "bot.memory.header" || block.ItemKey() != "bot.memory.item" || block.ItemBody() != "bot.memory.item_with_body" {
		t.Fatalf("memory block descriptor = %#v", block)
	}

	if len(block.Hits()) != 1 || len(block.Records()) != 1 || block.Records()[0].ID != "m1" {
		t.Fatalf("memory block payload = %#v", block)
	}
}
