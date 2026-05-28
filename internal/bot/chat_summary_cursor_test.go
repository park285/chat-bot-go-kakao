package bot

import (
	"strings"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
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
		ChatAnalytics:          analytics,
		ChatSummaryCursorStore: cursorStore,
		GenerationTimeout:      time.Second,
		SessionAppendTimeout:   time.Second, AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, LongTermMemoryEnabled: false, StreamOptions: StreamOptions{StreamNotifyFirstDelay: time.Hour,
			StreamNotifySecondDelay: time.Hour},
	})

	(chatstats.Controller{Deps: svc.chatstatsDepsVal()}).HandleChatSummaryCommand(t.Context(), chatstatsMetaFromMessageContext(&messageContext{RoomID: "42", UserID: captureTestUserID, ThreadID: chatSummaryTestThreadID, ObservedThreadID: chatSummaryTestThreadID, ThreadScope: 2}), parse.ParsedCommand{})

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
		GenerationTimeout:      time.Second, AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, LongTermMemoryEnabled: false,
	})

	(chatstats.Controller{Deps: svc.chatstatsDepsVal()}).HandleChatSummaryCommand(t.Context(), chatstatsMetaFromMessageContext(&messageContext{RoomID: "42", UserID: captureTestUserID, ThreadID: "9001", ObservedThreadID: "9001", ThreadScope: 1}), parse.ParsedCommand{})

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
		GenerationTimeout:      time.Second, AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, LongTermMemoryEnabled: false,
	})

	(chatstats.Controller{Deps: svc.chatstatsDepsVal()}).HandleChatSummaryCommand(t.Context(), chatstatsMetaFromMessageContext(&messageContext{RoomID: "42", UserID: captureTestUserID, SessionModel: sessionModel}), parse.ParsedCommand{})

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
		GenerationTimeout:      time.Second, AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, LongTermMemoryEnabled: false,
	})

	(chatstats.Controller{Deps: svc.chatstatsDepsVal()}).HandleChatSummaryCommand(t.Context(), chatstatsMetaFromMessageContext(&messageContext{RoomID: "42", UserID: "requester"}), parse.ParsedCommand{})

	waitForChatSummaryJobs(t, svc)

	firstReq := analytics.recentReqs[0]
	if firstReq.AfterID != nil || firstReq.BeforeID != nil {
		t.Fatalf("request = %#v, want latest page without another user's cursor", firstReq)
	}

	assertChatSummaryCursorUpdate(t, cursorStore.updates, chatSummaryScope{RoomID: "42", UserID: "requester"}, 101)
}

func TestHandleChatSummaryCommand_FallsBackToLatestWhenAfterCursorReturnsFullPage(t *testing.T) {
	t.Parallel()

	latestMessages := makeChatSummaryMessagesDescending(501, 1500)

	analytics := &stubChatAnalyticsClient{
		recentResps: []*iris.RecentMessagesResponse{
			{ChatID: 42, Messages: makeChatSummaryMessagesRange(101, 1100, false)},
			{ChatID: 42, Messages: latestMessages},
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
		GenerationTimeout:      time.Second, AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, LongTermMemoryEnabled: false,
	})

	(chatstats.Controller{Deps: svc.chatstatsDepsVal()}).HandleChatSummaryCommand(t.Context(), chatstatsMetaFromMessageContext(&messageContext{RoomID: "42", UserID: captureTestUserID}), parse.ParsedCommand{})

	waitForChatSummaryJobs(t, svc)

	if len(analytics.recentReqs) != 2 {
		t.Fatalf("recent requests = %d, want 2 (after-cursor + latest)", len(analytics.recentReqs))
	}

	if analytics.recentReqs[0].AfterID == nil || *analytics.recentReqs[0].AfterID != 100 {
		t.Fatalf("request 0 AfterID = %#v, want 100", analytics.recentReqs[0].AfterID)
	}

	if analytics.recentReqs[1].AfterID != nil {
		t.Fatalf("request 1 AfterID = %#v, want nil (latest mode)", analytics.recentReqs[1].AfterID)
	}

	assertChatSummaryReplies(t, replier.messages, chatSummaryTestReply)

	if !strings.Contains(replier.messages[1], "✅ 채팅 1000건의 요약 완료") {
		t.Fatalf("final reply = %q, want 1000 summarized messages", replier.messages[1])
	}

	assertChatSummaryCursorUpdate(t, cursorStore.updates, chatSummaryScope{RoomID: "42", UserID: captureTestUserID}, 1500)
}

func TestHandleChatSummaryCommand_ReturnsIncrementalWhenAfterCursorFitsInOnePage(t *testing.T) {
	t.Parallel()

	analytics := &stubChatAnalyticsClient{
		recentResps: []*iris.RecentMessagesResponse{
			{ChatID: 42, Messages: makeChatSummaryMessagesRange(101, 400, false)},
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
		GenerationTimeout:      time.Second, AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, LongTermMemoryEnabled: false,
	})

	(chatstats.Controller{Deps: svc.chatstatsDepsVal()}).HandleChatSummaryCommand(t.Context(), chatstatsMetaFromMessageContext(&messageContext{RoomID: "42", UserID: captureTestUserID}), parse.ParsedCommand{})

	waitForChatSummaryJobs(t, svc)

	if len(analytics.recentReqs) != 1 {
		t.Fatalf("recent requests = %d, want 1 (single after-cursor page)", len(analytics.recentReqs))
	}

	if analytics.recentReqs[0].AfterID == nil || *analytics.recentReqs[0].AfterID != 100 {
		t.Fatalf("request AfterID = %#v, want 100", analytics.recentReqs[0].AfterID)
	}

	assertChatSummaryReplies(t, replier.messages, chatSummaryTestReply)

	if !strings.Contains(replier.messages[1], "✅ 채팅 300건의 요약 완료") {
		t.Fatalf("final reply = %q, want 300 summarized messages", replier.messages[1])
	}

	assertChatSummaryCursorUpdate(t, cursorStore.updates, chatSummaryScope{RoomID: "42", UserID: captureTestUserID}, 400)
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
		GenerationTimeout:      time.Second, AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, LongTermMemoryEnabled: false,
	})

	(chatstats.Controller{Deps: svc.chatstatsDepsVal()}).HandleChatSummaryCommand(t.Context(), chatstatsMetaFromMessageContext(&messageContext{RoomID: "42", UserID: captureTestUserID}), parse.ParsedCommand{})

	waitForChatSummaryJobs(t, svc)

	if len(analytics.recentReqs) != 3 {
		t.Fatalf("recent requests = %d, want 3 (after-cursor, fallback probe, latest)", len(analytics.recentReqs))
	}

	assertChatSummaryAfterRequest(t, analytics.recentReqs[0], legacyCursor, "")
	assertChatSummaryLatestProbeRequest(t, analytics.recentReqs[1], "")

	if analytics.recentReqs[2].AfterID != nil || analytics.recentReqs[2].BeforeID != nil {
		t.Fatalf("request 2 = %#v, want latest mode", analytics.recentReqs[2])
	}

	assertChatSummaryReplies(t, replier.messages, chatSummaryTestReply)
	assertChatSummaryCursorUpdate(t, cursorStore.updates, chatSummaryScope{RoomID: "42", UserID: captureTestUserID}, 1100)
}
