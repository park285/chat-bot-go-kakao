package bot

import (
	"strings"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func TestHandleChatSummaryCommand_UsesThreadScopeAndUpdatesAfterFinalReply(t *testing.T) {
	t.Parallel()

	alice := "Alice"
	bob := "Bob"
	storedCursor := int64(100)
	threadID := chatSummaryTestThreadID
	analytics := &stubChatAnalyticsClient{
		recentResp: &iris.RecentMessagesResponse{
			ChatID: 42,
			Messages: []iris.RecentMessage{
				{SequenceID: 101, ChatID: 42, UserID: 10, Message: "첫 번째 이야기", Type: 1, CreatedAt: 1001, ThreadID: &threadID},
				{SequenceID: 102, ChatID: 42, UserID: 20, Message: "두 번째 이야기", Type: 1, CreatedAt: 1002, ThreadID: &threadID},
			},
		},
		membersResp: &iris.MemberListResponse{
			ChatID: 42,
			Members: []iris.MemberInfo{
				{UserID: 10, Nickname: &alice},
				{UserID: 20, Nickname: &bob},
			},
		},
	}
	cursorStore := &stubChatSummaryCursorStore{
		values: map[chatSummaryScope]int64{
			{RoomID: "42", UserID: captureTestUserID, ThreadID: chatSummaryTestThreadID}: storedCursor,
		},
	}
	generator := &stubGenerator{reply: "주제별 요약 본문"}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{
		ChatAnalytics:           analytics,
		ChatSummaryCursorStore:  cursorStore,
		GenerationTimeout:       time.Second,
		SessionAppendTimeout:    time.Second,
		CaptureTimeout:          time.Second,
		LongTermMemoryEnabled:   false,
		StreamNotifyFirstDelay:  time.Hour,
		StreamNotifySecondDelay: time.Hour,
	})

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: captureTestUserID, threadID: chatSummaryTestThreadID, observedThreadID: chatSummaryTestThreadID, threadScope: 2}, parse.ParsedCommand{})

	waitForChatSummaryJobs(t, svc)

	assertChatSummaryAfterRequest(t, analytics.recentReqs[0], storedCursor, threadID)
	assertChatSummaryMembersRequest(t, analytics.membersChatID)
	assertChatSummaryGenerationInput(t, generator)
	assertChatSummaryReplies(t, replier.messages, "주제별 요약 본문")
	assertChatSummaryCursorUpdate(t, cursorStore.updates, chatSummaryScope{RoomID: "42", UserID: captureTestUserID, ThreadID: chatSummaryTestThreadID}, 102)
}

func TestHandleChatSummaryCommand_UsesRoomScopeWhenThreadScopeIsOne(t *testing.T) {
	t.Parallel()

	storedCursor := int64(100)
	analytics := &stubChatAnalyticsClient{
		recentResp: &iris.RecentMessagesResponse{
			ChatID: 42,
			Messages: []iris.RecentMessage{
				{SequenceID: 101, ChatID: 42, UserID: 10, Message: "방 전체 요약 대상", Type: 1, CreatedAt: 1001},
			},
		},
	}
	cursorStore := &stubChatSummaryCursorStore{
		values: map[chatSummaryScope]int64{
			{RoomID: "42", UserID: captureTestUserID}: storedCursor,
		},
	}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryTestReply}, replier, allowGuard{}, nil, Options{
		ChatAnalytics:          analytics,
		ChatSummaryCursorStore: cursorStore,
		GenerationTimeout:      time.Second,
		CaptureTimeout:         time.Second,
		LongTermMemoryEnabled:  false,
	})

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: captureTestUserID, threadID: "9001", observedThreadID: "9001", threadScope: 1}, parse.ParsedCommand{})

	waitForChatSummaryJobs(t, svc)

	firstReq := analytics.recentReqs[0]
	if firstReq.AfterID == nil || *firstReq.AfterID != storedCursor || firstReq.BeforeID != nil {
		t.Fatalf("first request = %#v, want after stored cursor %d", firstReq, storedCursor)
	}

	if firstReq.ThreadID != nil {
		t.Fatalf("first request ThreadID = %#v, want nil for threadScope=1 room summary", firstReq.ThreadID)
	}

	assertChatSummaryCursorUpdate(t, cursorStore.updates, chatSummaryScope{RoomID: "42", UserID: captureTestUserID}, 101)
}

func TestHandleChatSummaryCommand_PassesSessionModelToGenerator(t *testing.T) {
	t.Parallel()

	const sessionModel = "gemini-3.1-pro-preview"

	analytics := &stubChatAnalyticsClient{
		recentResp: &iris.RecentMessagesResponse{
			ChatID: 42,
			Messages: []iris.RecentMessage{
				{SequenceID: 101, ChatID: 42, UserID: 10, Message: "모델 설정 대상 요약", Type: 1, CreatedAt: 1001},
			},
		},
	}
	generator := &stubGenerator{reply: chatSummaryTestReply}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{
		ChatAnalytics:          analytics,
		ChatSummaryCursorStore: &stubChatSummaryCursorStore{},
		GenerationTimeout:      time.Second,
		CaptureTimeout:         time.Second,
		LongTermMemoryEnabled:  false,
	})

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: captureTestUserID, sessionModel: sessionModel}, parse.ParsedCommand{})

	waitForChatSummaryJobs(t, svc)

	if generator.input.Model != sessionModel {
		t.Fatalf("summary generation model = %q, want %q", generator.input.Model, sessionModel)
	}
}

func TestHandleChatSummaryCommand_DoesNotReuseAnotherUsersCursor(t *testing.T) {
	t.Parallel()

	analytics := &stubChatAnalyticsClient{
		recentResp: &iris.RecentMessagesResponse{
			ChatID: 42,
			Messages: []iris.RecentMessage{
				{SequenceID: 101, ChatID: 42, UserID: 10, Message: "개인별 커서 대상", Type: 1, CreatedAt: 1001},
			},
		},
	}
	cursorStore := &stubChatSummaryCursorStore{
		values: map[chatSummaryScope]int64{
			{RoomID: "42", UserID: "other-user"}: 500,
		},
	}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryTestReply}, replier, allowGuard{}, nil, Options{
		ChatAnalytics:          analytics,
		ChatSummaryCursorStore: cursorStore,
		GenerationTimeout:      time.Second,
		CaptureTimeout:         time.Second,
		LongTermMemoryEnabled:  false,
	})

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: "requester"}, parse.ParsedCommand{})

	waitForChatSummaryJobs(t, svc)

	firstReq := analytics.recentReqs[0]
	if firstReq.AfterID != nil || firstReq.BeforeID != nil {
		t.Fatalf("request = %#v, want latest page without another user's cursor", firstReq)
	}

	assertChatSummaryCursorUpdate(t, cursorStore.updates, chatSummaryScope{RoomID: "42", UserID: "requester"}, 101)
}

func TestHandleChatSummaryCommand_ProbesAfterCursorContinuationWhenPageIsFull(t *testing.T) {
	t.Parallel()

	analytics := &stubChatAnalyticsClient{
		recentResps: []*iris.RecentMessagesResponse{
			{ChatID: 42, Messages: makeChatSummaryMessagesRange(101, 1100, false)},
		},
	}
	cursorStore := &stubChatSummaryCursorStore{
		values: map[chatSummaryScope]int64{
			{RoomID: "42", UserID: captureTestUserID}: 100,
		},
	}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryTestReply}, replier, allowGuard{}, nil, Options{
		ChatAnalytics:          analytics,
		ChatSummaryCursorStore: cursorStore,
		GenerationTimeout:      time.Second,
		CaptureTimeout:         time.Second,
		LongTermMemoryEnabled:  false,
	})

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: captureTestUserID}, parse.ParsedCommand{})

	waitForChatSummaryJobs(t, svc)

	assertChatSummaryPagedAfterRequests(t, analytics.recentReqs, []int64{100, 1100}, []int{1000, 1000})
	assertChatSummaryReplies(t, replier.messages, chatSummaryTestReply)

	if !strings.Contains(replier.messages[1], "✅ 채팅 1000건의 요약 완료") {
		t.Fatalf("final reply = %q, want 1000 summarized messages", replier.messages[1])
	}

	assertChatSummaryCursorUpdate(t, cursorStore.updates, chatSummaryScope{RoomID: "42", UserID: captureTestUserID}, 1100)
}

func TestHandleChatSummaryCommand_ContinuesAfterCursorBeyond1000WithinTwoDays(t *testing.T) {
	t.Parallel()

	analytics := &stubChatAnalyticsClient{
		recentResps: []*iris.RecentMessagesResponse{
			{ChatID: 42, Messages: makeChatSummaryMessagesRange(101, 1100, false)},
			{ChatID: 42, Messages: makeChatSummaryMessagesRange(1101, 1600, false)},
		},
	}
	cursorStore := &stubChatSummaryCursorStore{
		values: map[chatSummaryScope]int64{
			{RoomID: "42", UserID: captureTestUserID}: 100,
		},
	}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryTestReply}, replier, allowGuard{}, nil, Options{
		ChatAnalytics:          analytics,
		ChatSummaryCursorStore: cursorStore,
		GenerationTimeout:      time.Second,
		CaptureTimeout:         time.Second,
		LongTermMemoryEnabled:  false,
	})

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: captureTestUserID}, parse.ParsedCommand{})

	waitForChatSummaryJobs(t, svc)

	assertChatSummaryPagedAfterRequests(t, analytics.recentReqs, []int64{100, 1100, 1600}, []int{1000, 1000, 1000})
	assertChatSummaryNoTimeWindow(t, analytics.recentReqs[0])
	assertChatSummaryTimeWindow(t, analytics.recentReqs[1], 101, 101+chatSummaryWindow)
	assertChatSummaryTimeWindow(t, analytics.recentReqs[2], 101, 101+chatSummaryWindow)
	assertChatSummaryReplies(t, replier.messages, chatSummaryTestReply)

	if !strings.Contains(replier.messages[1], "✅ 채팅 1500건의 요약 완료") {
		t.Fatalf("final reply = %q, want 1500 summarized messages", replier.messages[1])
	}

	assertChatSummaryCursorUpdate(t, cursorStore.updates, chatSummaryScope{RoomID: "42", UserID: captureTestUserID}, 1600)
}

func TestHandleChatSummaryCommand_StopsAfterCursorAtTwoDayWindow(t *testing.T) {
	t.Parallel()

	const baseCreatedAt = 1_800_000_000

	analytics := &stubChatAnalyticsClient{
		recentResps: []*iris.RecentMessagesResponse{
			{ChatID: 42, Messages: makeChatSummaryMessagesRangeWithCreatedAtStep(101, 1100, false, baseCreatedAt, 60)},
			{ChatID: 42, Messages: makeChatSummaryMessagesRangeWithCreatedAtStep(1101, 2100, false, baseCreatedAt+1000*60, 60)},
			{ChatID: 42, Messages: makeChatSummaryMessagesRangeWithCreatedAtStep(2101, 3100, false, baseCreatedAt+2000*60, 60)},
		},
	}
	cursorStore := &stubChatSummaryCursorStore{
		values: map[chatSummaryScope]int64{
			{RoomID: "42", UserID: captureTestUserID}: 100,
		},
	}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryTestReply}, replier, allowGuard{}, nil, Options{
		ChatAnalytics:          analytics,
		ChatSummaryCursorStore: cursorStore,
		GenerationTimeout:      time.Second,
		CaptureTimeout:         time.Second,
		LongTermMemoryEnabled:  false,
	})

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: captureTestUserID}, parse.ParsedCommand{})

	waitForChatSummaryJobs(t, svc)

	assertChatSummaryPagedAfterRequests(t, analytics.recentReqs, []int64{100, 1100, 2100}, []int{1000, 1000, 1000})
	assertChatSummaryNoTimeWindow(t, analytics.recentReqs[0])
	assertChatSummaryTimeWindow(t, analytics.recentReqs[1], baseCreatedAt, baseCreatedAt+chatSummaryWindow)
	assertChatSummaryTimeWindow(t, analytics.recentReqs[2], baseCreatedAt, baseCreatedAt+chatSummaryWindow)

	if !strings.Contains(replier.messages[1], "✅ 채팅 2881건의 요약 완료") {
		t.Fatalf("final reply = %q, want 2881 summarized messages inside two-day window", replier.messages[1])
	}

	assertChatSummaryCursorUpdate(t, cursorStore.updates, chatSummaryScope{RoomID: "42", UserID: captureTestUserID}, 2981)
}

func TestHandleChatSummaryCommand_ContinuesAfterCursorWhenStoredCursorAndIrisClampsPageLimit(t *testing.T) {
	t.Parallel()

	analytics := &stubChatAnalyticsClient{
		recentResps: []*iris.RecentMessagesResponse{
			{ChatID: 42, Messages: makeChatSummaryMessagesRange(101, 400, false)},
			{ChatID: 42, Messages: makeChatSummaryMessagesRange(401, 700, false)},
			{ChatID: 42, Messages: makeChatSummaryMessagesRange(701, 1000, false)},
			{ChatID: 42, Messages: makeChatSummaryMessagesRange(1001, 1100, false)},
		},
	}
	cursorStore := &stubChatSummaryCursorStore{
		values: map[chatSummaryScope]int64{
			{RoomID: "42", UserID: captureTestUserID}: 100,
		},
	}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryTestReply}, replier, allowGuard{}, nil, Options{
		ChatAnalytics:          analytics,
		ChatSummaryCursorStore: cursorStore,
		GenerationTimeout:      time.Second,
		CaptureTimeout:         time.Second,
		LongTermMemoryEnabled:  false,
	})

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: captureTestUserID}, parse.ParsedCommand{})

	waitForChatSummaryJobs(t, svc)

	assertChatSummaryPagedAfterRequests(t, analytics.recentReqs, []int64{100, 400, 700, 1000, 1100}, []int{1000, 1000, 1000, 1000, 1000})
	assertChatSummaryReplies(t, replier.messages, chatSummaryTestReply)

	if !strings.Contains(replier.messages[1], "✅ 채팅 1000건의 요약 완료") {
		t.Fatalf("final reply = %q, want 1000 summarized messages", replier.messages[1])
	}

	assertChatSummaryCursorUpdate(t, cursorStore.updates, chatSummaryScope{RoomID: "42", UserID: captureTestUserID}, 1100)
}

func TestHandleChatSummaryCommand_FallsBackToLatestWindowWhenStoredCursorIsAheadOfLatest(t *testing.T) {
	t.Parallel()

	legacyCursor := int64(999001)
	analytics := &stubChatAnalyticsClient{
		recentResps: []*iris.RecentMessagesResponse{
			{ChatID: 42, Messages: nil},
			{ChatID: 42, Messages: []iris.RecentMessage{makeChatSummaryMessage(1100)}},
			{ChatID: 42, Messages: makeChatSummaryMessagesDescending(101, 1100)},
		},
	}
	cursorStore := &stubChatSummaryCursorStore{
		values: map[chatSummaryScope]int64{
			{RoomID: "42", UserID: captureTestUserID}: legacyCursor,
		},
	}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryTestReply}, replier, allowGuard{}, nil, Options{
		ChatAnalytics:          analytics,
		ChatSummaryCursorStore: cursorStore,
		GenerationTimeout:      time.Second,
		CaptureTimeout:         time.Second,
		LongTermMemoryEnabled:  false,
	})

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: captureTestUserID}, parse.ParsedCommand{})

	waitForChatSummaryJobs(t, svc)

	assertChatSummaryAfterRequest(t, analytics.recentReqs[0], legacyCursor, "")
	assertChatSummaryLatestProbeRequest(t, analytics.recentReqs[1], "")
	assertChatSummaryPagedBeforeRequests(t, analytics.recentReqs[2:], []int64{0, 101}, []int{1000, 1000})
	assertChatSummaryReplies(t, replier.messages, chatSummaryTestReply)
	assertChatSummaryCursorUpdate(t, cursorStore.updates, chatSummaryScope{RoomID: "42", UserID: captureTestUserID}, 1100)
}
