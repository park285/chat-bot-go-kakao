package bot

import (
	"errors"
	"strings"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func makeChatSummaryMessagesRangeWithCreatedAtStep(firstID, lastID int64, descending bool, firstCreatedAt, step int64) []iris.RecentMessage {
	messages := makeChatSummaryMessagesRange(firstID, lastID, descending)
	if len(messages) == 0 {
		return nil
	}

	for i := range messages {
		offset := messages[i].SequenceID - firstID

		messages[i].CreatedAt = firstCreatedAt + offset*step
	}

	return messages
}

func makeChatSummaryMessage(id int64) iris.RecentMessage {
	return iris.RecentMessage{
		SequenceID: id,
		ChatID:     42,
		UserID:     10,
		Message:    "요약 대상",
		Type:       1,
		CreatedAt:  id,
	}
}

func assertChatSummaryMembersRequest(t *testing.T, chatID int64) {
	t.Helper()

	if chatID != 42 {
		t.Fatalf("membersChatID = %d, want 42", chatID)
	}
}

func assertChatSummaryGenerationInput(t *testing.T, generator *stubGenerator) {
	t.Helper()

	if generator.calls != 1 {
		t.Fatalf("generator calls = %d, want 1", generator.calls)
	}

	userPrompt := generator.input.Messages[len(generator.input.Messages)-1].Content
	if !strings.Contains(userPrompt, `"Alice"`) || !strings.Contains(userPrompt, "첫 번째 이야기") || !strings.Contains(userPrompt, `"Bob"`) || !strings.Contains(userPrompt, "두 번째 이야기") {
		t.Fatalf("summary prompt = %q, want nickname-enriched JSON messages", userPrompt)
	}
}

func assertChatSummaryReplies(t *testing.T, messages []string, summary string) {
	t.Helper()

	if len(messages) != 2 || messages[0] != "chat_summary_progress" {
		t.Fatalf("messages = %#v, want progress and final", messages)
	}

	if !strings.Contains(messages[1], "✅ 채팅 ") || !strings.Contains(messages[1], "건의 요약 완료") || !strings.Contains(messages[1], summary) {
		t.Fatalf("final reply = %q, want count and generated summary", messages[1])
	}
}

func assertChatSummaryCursorUpdate(t *testing.T, updates []chatSummaryCursorUpdate, scope chatSummaryScope, cursor int64) {
	t.Helper()

	if len(updates) != 1 || updates[0].scope != scope || updates[0].cursor != cursor {
		t.Fatalf("cursor updates = %#v, want scope %#v cursor %d", updates, scope, cursor)
	}
}

func waitForChatSummaryJobs(t *testing.T, svc *Service) {
	t.Helper()

	if svc == nil || svc.chatSummaryPool == nil {
		return
	}

	svc.chatSummaryPool.StopAndWait()

	svc.chatSummaryPool = nil
}

func TestHandleChatSummaryCommandReturnsWhileSummaryJobRuns(t *testing.T) {
	started := make(chan struct{}, 1)
	unblock := make(chan struct{})
	generator := &blockingGenerator{reply: chatSummaryTestReply, started: started, unblock: unblock}
	replier := &stubReplier{}
	analytics := &stubChatAnalyticsClient{
		recentResp: &iris.RecentMessagesResponse{
			Messages: []iris.RecentMessage{
				{SequenceID: 101, ChatID: 42, UserID: 10, Message: "요약 대상", Type: 1, CreatedAt: 1001},
			},
		},
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{
		ChatAnalytics: analytics,
	})

	defer func() {
		close(unblock)

		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	}()

	done := make(chan struct{})

	go func() {
		defer close(done)

		(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{RoomID: "42", UserID: captureTestUserID}, parse.ParsedCommand{})
	}()

	select {
	case <-done:
	case <-time.After(200 * time.Millisecond):
		t.Fatal("handleChatSummaryCommand did not return while summary generation was still running")
	}

	select {
	case <-started:
	case <-time.After(time.Second):
		t.Fatal("summary job did not start")
	}

	assertSingleReply(t, replier.messages, "chat_summary_progress")
}

func TestHandleChatSummaryCommand_GenerationFailureDoesNotUpdateCursor(t *testing.T) {
	t.Parallel()

	analytics := &stubChatAnalyticsClient{
		recentResp: &iris.RecentMessagesResponse{
			ChatID:   42,
			Messages: []iris.RecentMessage{{SequenceID: 101, ChatID: 42, UserID: 10, Message: "요약 대상", Type: 1, CreatedAt: 1001}},
		},
	}
	cursorStore := &stubChatSummaryCursorStore{}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{err: errors.New("boom")}, replier, allowGuard{}, nil, Options{
		ChatAnalytics:          analytics,
		ChatSummaryCursorStore: cursorStore,
		GenerationTimeout:      time.Second,
		CaptureTimeout:         time.Second,
	})

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{RoomID: "42", UserID: captureTestUserID}, parse.ParsedCommand{})
	waitForChatSummaryJobs(t, svc)

	if len(cursorStore.updates) != 0 {
		t.Fatalf("cursor updates = %#v, want none", cursorStore.updates)
	}

	if len(replier.messages) != 2 || replier.messages[1] != testGenerationFailedMessage {
		t.Fatalf("messages = %#v, want progress then generation_failed", replier.messages)
	}
}

func TestHandleChatVolumeCommand_RendersTop10Stats(t *testing.T) {
	t.Parallel()

	alice := "Alice"
	period := "7d"
	analytics := &stubChatAnalyticsClient{
		statsResp: &iris.StatsResponse{
			ChatID:        42,
			Period:        iris.PeriodRange{From: 1, To: 2},
			TotalMessages: 10,
			ActiveMembers: 2,
			TopMembers: []iris.MemberStats{
				{UserID: 10, Nickname: &alice, MessageCount: 7},
				{UserID: 20, MessageCount: 3},
			},
		},
	}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{
		ChatAnalytics:  analytics,
		CaptureTimeout: time.Second,
	})

	(summaryController{svc}).handleChatVolumeCommand(t.Context(), &messageContext{RoomID: "42", UserID: captureTestUserID}, parse.ParsedCommand{})

	if analytics.statsReq.ChatID != 42 || analytics.statsReq.Limit != 10 || analytics.statsReq.Period == nil || *analytics.statsReq.Period != period {
		t.Fatalf("stats request = %#v, want chat 42 period 7d limit 10", analytics.statsReq)
	}

	if len(replier.messages) != 1 {
		t.Fatalf("messages = %#v, want one reply", replier.messages)
	}

	for _, want := range []string{"최근 7일 채팅량 Top 10", "1. Alice - 7건", "2. user:20 - 3건"} {
		if !strings.Contains(replier.messages[0], want) {
			t.Fatalf("reply = %q, want %q", replier.messages[0], want)
		}
	}
}
