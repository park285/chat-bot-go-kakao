package bot

import (
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func TestHandleChatSummaryCommand_ReturnsEmptyWhenStoredCursorAlreadyAtLatest(t *testing.T) {
	t.Parallel()

	storedCursor := int64(1100)
	analytics := &stubChatAnalyticsClient{
		recentResps: []*iris.RecentMessagesResponse{
			{ChatID: 42, Messages: nil},
			{ChatID: 42, Messages: []iris.RecentMessage{makeChatSummaryMessage(storedCursor)}},
		},
	}
	cursorStore := &stubChatSummaryCursorStore{
		values: map[chatSummaryScope]int64{
			{RoomID: "42", UserID: captureTestUserID}: storedCursor,
		},
	}
	generator := &stubGenerator{reply: chatSummaryTestReply}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{
		ChatAnalytics:          analytics,
		ChatSummaryCursorStore: cursorStore,
		GenerationTimeout:      time.Second,
		CaptureTimeout:         time.Second,
		LongTermMemoryEnabled:  false,
	})

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{RoomID: "42", UserID: captureTestUserID}, parse.ParsedCommand{})

	waitForChatSummaryJobs(t, svc)

	assertChatSummaryAfterRequest(t, analytics.recentReqs[0], storedCursor, "")
	assertChatSummaryLatestProbeRequest(t, analytics.recentReqs[1], "")

	if generator.calls != 0 {
		t.Fatalf("generator calls = %d, want 0 for empty summary", generator.calls)
	}

	if len(cursorStore.updates) != 0 {
		t.Fatalf("cursor updates = %#v, want none", cursorStore.updates)
	}

	if len(replier.messages) != 2 || replier.messages[0] != "chat_summary_progress" || replier.messages[1] != "chat_summary_empty" {
		t.Fatalf("messages = %#v, want progress then empty", replier.messages)
	}
}

func TestHandleChatSummaryCommand_ProbesBeforeCursorContinuationWhenLatestPageIsFull(t *testing.T) {
	t.Parallel()

	analytics := &stubChatAnalyticsClient{
		recentResps: []*iris.RecentMessagesResponse{
			{ChatID: 42, Messages: makeChatSummaryMessagesDescending(101, 1100)},
		},
	}
	cursorStore := &stubChatSummaryCursorStore{}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryTestReply}, replier, allowGuard{}, nil, Options{
		ChatAnalytics:          analytics,
		ChatSummaryCursorStore: cursorStore,
		GenerationTimeout:      time.Second,
		CaptureTimeout:         time.Second,
		LongTermMemoryEnabled:  false,
	})

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{RoomID: "42", UserID: captureTestUserID}, parse.ParsedCommand{})

	waitForChatSummaryJobs(t, svc)

	assertChatSummaryPagedBeforeRequests(t, analytics.recentReqs, []int64{0, 101}, []int{1000, 1000})

	assertChatSummaryCursorUpdate(t, cursorStore.updates, chatSummaryScope{RoomID: "42", UserID: captureTestUserID}, 1100)
}

func TestHandleChatSummaryCommand_ContinuesBeforeCursorWhenIrisClampsInitialPageLimit(t *testing.T) {
	t.Parallel()

	analytics := &stubChatAnalyticsClient{
		recentResps: []*iris.RecentMessagesResponse{
			{ChatID: 42, Messages: makeChatSummaryMessagesDescending(801, 1100)},
			{ChatID: 42, Messages: makeChatSummaryMessagesDescending(501, 800)},
			{ChatID: 42, Messages: makeChatSummaryMessagesDescending(201, 500)},
			{ChatID: 42, Messages: makeChatSummaryMessagesDescending(101, 200)},
		},
	}
	cursorStore := &stubChatSummaryCursorStore{}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryTestReply}, replier, allowGuard{}, nil, Options{
		ChatAnalytics:          analytics,
		ChatSummaryCursorStore: cursorStore,
		GenerationTimeout:      time.Second,
		CaptureTimeout:         time.Second,
		LongTermMemoryEnabled:  false,
	})

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{RoomID: "42", UserID: captureTestUserID}, parse.ParsedCommand{})

	waitForChatSummaryJobs(t, svc)

	assertChatSummaryPagedBeforeRequests(t, analytics.recentReqs, []int64{0, 801, 501, 201, 101}, []int{1000, 1000, 1000, 1000, 1000})
	assertChatSummaryCursorUpdate(t, cursorStore.updates, chatSummaryScope{RoomID: "42", UserID: captureTestUserID}, 1100)
}

func TestHandleChatSummaryCommand_UsesUpstreamSafePromptCacheKey(t *testing.T) {
	t.Parallel()

	threadID := "3827480083096971266"
	analytics := &stubChatAnalyticsClient{
		recentResp: &iris.RecentMessagesResponse{
			ChatID: 18219201472247343,
			Messages: []iris.RecentMessage{
				{
					SequenceID: 1001,
					ChatID:     18219201472247343,
					UserID:     9202117570623786224,
					Message:    "요약 대상",
					Type:       1,
					CreatedAt:  1001,
					ThreadID:   &threadID,
				},
			},
		},
	}
	generator := &stubGenerator{reply: chatSummaryTestReply}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{
		ChatAnalytics:          analytics,
		GenerationTimeout:      time.Second,
		CaptureTimeout:         time.Second,
		LongTermMemoryEnabled:  false,
		ChatSummaryCursorStore: &stubChatSummaryCursorStore{},
	})

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{
		RoomID:   "18219201472247343",
		UserID:   "9202117570623786224",
		ThreadID: "3827480083096971266",
	}, parse.ParsedCommand{})
	waitForChatSummaryJobs(t, svc)

	if len(generator.input.CacheKey) > 64 {
		t.Fatalf("summary cache key length = %d, want <= 64 (key=%q)", len(generator.input.CacheKey), generator.input.CacheKey)
	}
}
