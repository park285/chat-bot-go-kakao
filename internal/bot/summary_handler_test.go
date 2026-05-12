package bot

import (
	"context"
	"errors"
	"strconv"
	"strings"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"
)

const (
	chatSummaryTestThreadID = "thread-alpha"
	chatSummaryTestReply    = "요약 본문"
	chatSummaryUnusedReply  = "unused"
)

type stubChatAnalyticsClient struct {
	recentReq   iris.QueryRecentMessagesRequest
	recentReqs  []iris.QueryRecentMessagesRequest
	recentResp  *iris.RecentMessagesResponse
	recentResps []*iris.RecentMessagesResponse
	recentErr   error

	membersChatID int64
	membersResp   *iris.MemberListResponse
	membersErr    error

	statsReq  iris.QueryMemberStatsRequest
	statsResp *iris.StatsResponse
	statsErr  error

	eventReqs  []stubRoomEventRequest
	eventResps [][]iris.RoomEventRecord
	eventErr   error
}

type stubRoomEventRequest struct {
	chatID int64
	userID int64
	limit  int
	after  int64
}

func (s *stubChatAnalyticsClient) QueryRecentMessages(_ context.Context, req iris.QueryRecentMessagesRequest) (*iris.RecentMessagesResponse, error) {
	req = cloneQueryRecentMessagesRequest(req)

	s.recentReq = req
	s.recentReqs = append(s.recentReqs, req)

	if s.recentErr != nil {
		return nil, s.recentErr
	}

	if len(s.recentResps) > 0 {
		resp := s.recentResps[0]

		s.recentResps = s.recentResps[1:]

		return resp, nil
	}

	return s.recentResp, nil
}

func cloneQueryRecentMessagesRequest(req iris.QueryRecentMessagesRequest) iris.QueryRecentMessagesRequest {
	if req.AfterID != nil {
		afterID := *req.AfterID

		req.AfterID = &afterID
	}

	if req.BeforeID != nil {
		beforeID := *req.BeforeID

		req.BeforeID = &beforeID
	}

	if req.SinceCreatedAt != nil {
		sinceCreatedAt := *req.SinceCreatedAt

		req.SinceCreatedAt = &sinceCreatedAt
	}

	if req.UntilCreatedAt != nil {
		untilCreatedAt := *req.UntilCreatedAt

		req.UntilCreatedAt = &untilCreatedAt
	}

	if req.ThreadID != nil {
		threadID := *req.ThreadID

		req.ThreadID = &threadID
	}

	return req
}

func (s *stubChatAnalyticsClient) GetMembers(_ context.Context, chatID int64) (*iris.MemberListResponse, error) {
	s.membersChatID = chatID
	if s.membersErr != nil {
		return nil, s.membersErr
	}

	return s.membersResp, nil
}

func (s *stubChatAnalyticsClient) QueryMemberStats(_ context.Context, req iris.QueryMemberStatsRequest) (*iris.StatsResponse, error) {
	s.statsReq = req
	if s.statsErr != nil {
		return nil, s.statsErr
	}

	return s.statsResp, nil
}

func (s *stubChatAnalyticsClient) GetRoomEvents(_ context.Context, chatID int64, limit int, after int64) ([]iris.RoomEventRecord, error) {
	s.eventReqs = append(s.eventReqs, stubRoomEventRequest{chatID: chatID, limit: limit, after: after})
	return s.nextRoomEvents()
}

func (s *stubChatAnalyticsClient) GetRoomUserEvents(_ context.Context, chatID, userID int64, limit int, after int64) ([]iris.RoomEventRecord, error) {
	s.eventReqs = append(s.eventReqs, stubRoomEventRequest{chatID: chatID, userID: userID, limit: limit, after: after})
	return s.nextRoomEvents()
}

func (s *stubChatAnalyticsClient) nextRoomEvents() ([]iris.RoomEventRecord, error) {
	if s.eventErr != nil {
		return nil, s.eventErr
	}

	if len(s.eventResps) == 0 {
		return nil, nil
	}

	resp := s.eventResps[0]
	s.eventResps = s.eventResps[1:]

	return append([]iris.RoomEventRecord(nil), resp...), nil
}

type stubChatSummaryCursorStore struct {
	values  map[chatSummaryScope]int64
	updates []chatSummaryCursorUpdate
	loadErr error
	saveErr error
}

type chatSummaryCursorUpdate struct {
	scope  chatSummaryScope
	cursor int64
}

//nolint:gocritic // 테스트 더블도 커서 store 계약과 동일한 반환 형태를 유지한다.
func (s *stubChatSummaryCursorStore) Load(_ context.Context, scope chatSummaryScope) (int64, bool, error) {
	if s.loadErr != nil {
		return 0, false, s.loadErr
	}

	value, ok := s.values[scope]

	return value, ok, nil
}

func (s *stubChatSummaryCursorStore) Store(_ context.Context, scope chatSummaryScope, cursor int64) error {
	if s.saveErr != nil {
		return s.saveErr
	}

	s.updates = append(s.updates, chatSummaryCursorUpdate{scope: scope, cursor: cursor})
	if s.values == nil {
		s.values = map[chatSummaryScope]int64{}
	}

	s.values[scope] = cursor

	return nil
}

func TestRenderChatSummaryReplyUsesFixedFrame(t *testing.T) {
	t.Parallel()

	summary := "🎮 게임 플레이 성향 이야기\n참가자들이 게임 플레이 성향을 이야기했습니다."
	got := renderChatSummaryReply(32, "\n"+summary+"\n")
	want := "✅ 채팅 32건의 요약 완료\n\n════════════════════\n\n\n" +
		summary +
		"\n\n════════════════════"

	if got != want {
		t.Fatalf("renderChatSummaryReply() = %q, want %q", got, want)
	}
}

func TestRenderChatSummaryReplyOmitsLatestLimitNotice(t *testing.T) {
	t.Parallel()

	got := renderChatSummaryReply(1000, chatSummaryTestReply)

	if strings.Contains(got, "최신 1000건까지만 요약했습니다.") || strings.Contains(got, "1000건을 초과할 수 있어") {
		t.Fatalf("renderChatSummaryReply() = %q, want no latest-limit notice", got)
	}

	if strings.Contains(got, "다음 !요약에서 이어서 처리") {
		t.Fatalf("renderChatSummaryReply() = %q, want no continuation notice", got)
	}
}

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

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: captureTestUserID, threadID: chatSummaryTestThreadID, observedThreadID: chatSummaryTestThreadID, threadScope: 2}, ParsedCommand{})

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

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: captureTestUserID, threadID: "9001", observedThreadID: "9001", threadScope: 1}, ParsedCommand{})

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

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: captureTestUserID, sessionModel: sessionModel}, ParsedCommand{})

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

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: "requester"}, ParsedCommand{})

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

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: captureTestUserID}, ParsedCommand{})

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

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: captureTestUserID}, ParsedCommand{})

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

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: captureTestUserID}, ParsedCommand{})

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

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: captureTestUserID}, ParsedCommand{})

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

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: captureTestUserID}, ParsedCommand{})

	assertChatSummaryAfterRequest(t, analytics.recentReqs[0], legacyCursor, "")
	assertChatSummaryLatestProbeRequest(t, analytics.recentReqs[1], "")
	assertChatSummaryPagedBeforeRequests(t, analytics.recentReqs[2:], []int64{0, 101}, []int{1000, 1000})
	assertChatSummaryReplies(t, replier.messages, chatSummaryTestReply)
	assertChatSummaryCursorUpdate(t, cursorStore.updates, chatSummaryScope{RoomID: "42", UserID: captureTestUserID}, 1100)
}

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

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: captureTestUserID}, ParsedCommand{})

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

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: captureTestUserID}, ParsedCommand{})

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

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: captureTestUserID}, ParsedCommand{})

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
		roomID:   "18219201472247343",
		userID:   "9202117570623786224",
		threadID: "3827480083096971266",
	}, ParsedCommand{})

	if len(generator.input.CacheKey) > 64 {
		t.Fatalf("summary cache key length = %d, want <= 64 (key=%q)", len(generator.input.CacheKey), generator.input.CacheKey)
	}
}

func assertChatSummaryPagedBeforeRequests(t *testing.T, reqs []iris.QueryRecentMessagesRequest, beforeIDs []int64, limits []int) {
	t.Helper()

	if len(reqs) != len(beforeIDs) || len(reqs) != len(limits) {
		t.Fatalf("recent requests = %#v, want %d requests", reqs, len(beforeIDs))
	}

	expected := make([]chatSummaryExpectedBeforeRequest, 0, len(beforeIDs))
	for i := range beforeIDs {
		expected = append(expected, chatSummaryExpectedBeforeRequest{beforeID: beforeIDs[i], limit: limits[i]})
	}

	for i, req := range reqs {
		want := expected[i]
		if req.ChatID != 42 || req.Limit != want.limit {
			t.Fatalf("request %d = %#v, want chat 42 limit %d", i, req, want.limit)
		}

		assertChatSummaryBeforeID(t, i, req.BeforeID, want.beforeID)

		if req.AfterID != nil {
			t.Fatalf("request %d AfterID = %#v, want nil", i, req.AfterID)
		}
	}
}

func assertChatSummaryPagedAfterRequests(t *testing.T, reqs []iris.QueryRecentMessagesRequest, afterIDs []int64, limits []int) {
	t.Helper()

	if len(reqs) != len(afterIDs) || len(reqs) != len(limits) {
		t.Fatalf("recent requests = %#v, want %d requests", reqs, len(afterIDs))
	}

	expected := make([]chatSummaryExpectedAfterRequest, 0, len(afterIDs))
	for i := range afterIDs {
		expected = append(expected, chatSummaryExpectedAfterRequest{afterID: afterIDs[i], limit: limits[i]})
	}

	for i, req := range reqs {
		want := expected[i]
		if req.ChatID != 42 || req.Limit != want.limit {
			t.Fatalf("request %d = %#v, want chat 42 limit %d", i, req, want.limit)
		}

		if req.AfterID == nil || *req.AfterID != want.afterID {
			t.Fatalf("request %d AfterID = %#v, want %d", i, req.AfterID, want.afterID)
		}

		if req.BeforeID != nil {
			t.Fatalf("request %d BeforeID = %#v, want nil", i, req.BeforeID)
		}
	}
}

func assertChatSummaryNoTimeWindow(t *testing.T, req iris.QueryRecentMessagesRequest) {
	t.Helper()

	if req.SinceCreatedAt != nil || req.UntilCreatedAt != nil {
		t.Fatalf("recent request = %#v, want no createdAt window", req)
	}
}

func assertChatSummaryTimeWindow(t *testing.T, req iris.QueryRecentMessagesRequest, sinceCreatedAt, untilCreatedAt int64) {
	t.Helper()

	if req.SinceCreatedAt == nil || *req.SinceCreatedAt != sinceCreatedAt {
		t.Fatalf("SinceCreatedAt = %#v, want %d", req.SinceCreatedAt, sinceCreatedAt)
	}

	if req.UntilCreatedAt == nil || *req.UntilCreatedAt != untilCreatedAt {
		t.Fatalf("UntilCreatedAt = %#v, want %d", req.UntilCreatedAt, untilCreatedAt)
	}
}

type chatSummaryExpectedAfterRequest struct {
	afterID int64
	limit   int
}

type chatSummaryExpectedBeforeRequest struct {
	beforeID int64
	limit    int
}

func assertChatSummaryBeforeID(t *testing.T, index int, got *int64, want int64) {
	t.Helper()

	if want == 0 {
		if got != nil {
			t.Fatalf("request %d BeforeID = %#v, want nil", index, got)
		}

		return
	}

	if got == nil || *got != want {
		t.Fatalf("request %d BeforeID = %#v, want %d", index, got, want)
	}
}

func assertChatSummaryLatestProbeRequest(t *testing.T, req iris.QueryRecentMessagesRequest, threadID string) {
	t.Helper()

	assertChatSummaryLatestRequestWithLimit(t, req, threadID, 1)
}

func assertChatSummaryLatestRequestWithLimit(t *testing.T, req iris.QueryRecentMessagesRequest, threadID string, limit int) {
	t.Helper()

	if req.ChatID != 42 || req.Limit != limit {
		t.Fatalf("recent request = %#v, want chat 42 limit %d", req, limit)
	}

	if req.AfterID != nil || req.BeforeID != nil {
		t.Fatalf("recent request = %#v, want latest page without cursor", req)
	}

	if threadID == "" && req.ThreadID != nil {
		t.Fatalf("ThreadID = %#v, want nil", req.ThreadID)
	}

	if threadID != "" && (req.ThreadID == nil || *req.ThreadID != threadID) {
		t.Fatalf("ThreadID = %#v, want %s", req.ThreadID, threadID)
	}
}

func assertChatSummaryAfterRequest(t *testing.T, req iris.QueryRecentMessagesRequest, afterID int64, threadID string) {
	t.Helper()

	if req.ChatID != 42 || req.Limit != 1000 {
		t.Fatalf("recent request = %#v, want chat 42 limit 1000", req)
	}

	if req.AfterID == nil || *req.AfterID != afterID || req.BeforeID != nil {
		t.Fatalf("recent request = %#v, want afterID %d and no beforeID", req, afterID)
	}

	if threadID == "" && req.ThreadID != nil {
		t.Fatalf("ThreadID = %#v, want nil", req.ThreadID)
	}

	if threadID != "" && (req.ThreadID == nil || *req.ThreadID != threadID) {
		t.Fatalf("ThreadID = %#v, want %s", req.ThreadID, threadID)
	}
}

func makeChatSummaryMessagesDescending(firstID, lastID int64) []iris.RecentMessage {
	return makeChatSummaryMessagesRange(firstID, lastID, true)
}

func makeChatSummaryMessagesRange(firstID, lastID int64, descending bool) []iris.RecentMessage {
	if lastID < firstID {
		return nil
	}

	out := make([]iris.RecentMessage, 0, lastID-firstID+1)

	if descending {
		for id := lastID; id >= firstID; id-- {
			out = append(out, makeChatSummaryMessage(id))
		}

		return out
	}

	for id := firstID; id <= lastID; id++ {
		out = append(out, makeChatSummaryMessage(id))
	}

	return out
}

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
	if !strings.Contains(userPrompt, "Alice: 첫 번째 이야기") || !strings.Contains(userPrompt, "Bob: 두 번째 이야기") {
		t.Fatalf("summary prompt = %q, want nickname-enriched messages", userPrompt)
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

	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: captureTestUserID}, ParsedCommand{})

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

	(summaryController{svc}).handleChatVolumeCommand(t.Context(), &messageContext{roomID: "42", userID: captureTestUserID}, ParsedCommand{})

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

func TestHandleChatStatsCommand_RendersMentionTargetStatsFromRoomEvents(t *testing.T) {
	t.Parallel()

	now := time.Now().In(chatStatsTimeZone)
	todayMorning := time.Date(now.Year(), now.Month(), now.Day(), 9, 10, 0, 0, chatStatsTimeZone)
	todayEvening := time.Date(now.Year(), now.Month(), now.Day(), 18, 20, 0, 0, chatStatsTimeZone)
	previous := todayMorning.AddDate(0, 0, -2)
	targetUserID := int64(123456789)
	targetNickname := "밝은하늘을보라"

	analytics := &stubChatAnalyticsClient{
		eventResps: [][]iris.RoomEventRecord{
			{
				chatStatsTestEvent(1, targetUserID, todayMorning, "0", "안녕하세요", ""),
				chatStatsTestEvent(5, targetUserID, todayMorning, "1", "텍스트", `{"ignored":"for text"}`),
				{
					ID:        6,
					ChatID:    42,
					EventType: memberNicknameUpdatedEventType,
					UserID:    targetUserID,
					Payload:   `{"type":"member_nickname_updated","previousDisplayName":"초보","currentDisplayName":"밝은하늘을보라"}`,
					CreatedAt: todayMorning.UnixMilli(),
				},
				chatStatsTestEvent(2, 999, todayMorning, "0", "다른 사람", ""),
				chatStatsTestEvent(3, targetUserID, todayEvening, "12", "", `{"name":"memo.txt"}`),
				chatStatsTestEvent(7, targetUserID, todayEvening, "26", "답장", `{"src_type":2,"src_attachment":"{\"url\":\"https://dn-m.talk.kakao.com/source.jpg\"}"}`),
				chatStatsTestEvent(4, targetUserID, previous, "0", "지난 기록", ""),
			},
		},
	}
	store := &stubNicknameHistoryStore{
		history: []NicknameHistoryEntry{
			{OldNickname: "초보", NewNickname: targetNickname, Timestamp: todayMorning.Unix()},
		},
	}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{
		ChatAnalytics:        analytics,
		NicknameHistoryStore: store,
		CaptureTimeout:       time.Second,
	})

	(summaryController{svc}).handleChatStatsCommand(t.Context(), &messageContext{
		roomID: "42",
		userID: captureTestUserID,
		mentions: []IncomingMentionTarget{
			{UserID: "123456789", Nickname: targetNickname},
		},
	}, ParsedCommand{Kind: CommandChatStats, Prompt: "@" + targetNickname})

	if got, want := analytics.eventReqs, []stubRoomEventRequest{{chatID: 42, userID: targetUserID, limit: chatStatsEventPageLimit, after: 0}}; len(got) != len(want) || got[0] != want[0] {
		t.Fatalf("event requests = %#v, want %#v", got, want)
	}

	if len(replier.messages) != 1 {
		t.Fatalf("messages = %#v, want one stats reply", replier.messages)
	}

	reply := replier.messages[0]
	for _, want := range []string{
		"📊 밝은하늘을보라님의 채팅 통계 📊",
		"💬 채팅: 4회",
		"🅰️ 글자: 10자",
		"📁 파일: 1개",
		"💬 총 채팅: 5회",
		"🔤 누적 글자: 15자",
		"🅰️ 평균 글자: 3.0자",
		"09시",
		"18시",
		"요일별 통계",
		"닉네임 이력",
		"초보",
		targetNickname,
	} {
		if !strings.Contains(reply, want) {
			t.Fatalf("reply = %q, want contains %q", reply, want)
		}
	}
}

func TestHandleChatStatsCommandUsesAttachmentMentionUserIDAndTextMentionName(t *testing.T) {
	t.Parallel()

	now := time.Now().In(chatStatsTimeZone)
	targetUserID := int64(123456789)
	textMentionName := "텍스트 표시명"
	storedNickname := "저장된 닉네임"
	analytics := &stubChatAnalyticsClient{
		eventResps: [][]iris.RoomEventRecord{{
			chatStatsTestEvent(1, targetUserID, now, "0", "안녕하세요", ""),
		}},
	}
	store := &stubNicknameHistoryStore{
		history: []NicknameHistoryEntry{
			{OldNickname: "이전", NewNickname: storedNickname, Timestamp: now.Add(-time.Hour).Unix()},
		},
	}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{
		ChatAnalytics:        analytics,
		NicknameHistoryStore: store,
		CaptureTimeout:       time.Second,
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:       "!채팅 @" + textMentionName + " 뒤쪽 텍스트",
		RoomID:     "42",
		UserID:     captureTestUserID,
		Attachment: `{"mentions":[{"user_id":123456789,"at":[1],"len":7}]}`,
	})

	if got, want := analytics.eventReqs, []stubRoomEventRequest{{chatID: 42, userID: targetUserID, limit: chatStatsEventPageLimit, after: 0}}; len(got) != len(want) || got[0] != want[0] {
		t.Fatalf("event requests = %#v, want %#v", got, want)
	}
	if len(replier.messages) != 1 {
		t.Fatalf("messages = %#v, want one stats reply", replier.messages)
	}
	reply := replier.messages[0]
	if !strings.Contains(reply, "📊 "+textMentionName+"님의 채팅 통계 📊") {
		t.Fatalf("reply = %q, want text mention name %q in title", reply, textMentionName)
	}
	if strings.Contains(reply, "📊 "+storedNickname+"님의 채팅 통계 📊") {
		t.Fatalf("reply title used stored nickname instead of text mention name: %q", reply)
	}
}

func TestSummarizeChatStatsEventsUsesPayloadCreatedAtBeforeRecordCreatedAt(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.May, 12, 20, 0, 0, 0, chatStatsTimeZone)
	actualMessageTime := time.Date(2026, time.May, 12, 18, 20, 0, 0, chatStatsTimeZone)
	ingestTime := time.Date(2026, time.May, 7, 9, 10, 0, 0, chatStatsTimeZone)
	targetUserID := int64(123456789)
	records := []iris.RoomEventRecord{{
		ID:        1,
		ChatID:    42,
		EventType: "0",
		UserID:    targetUserID,
		Payload:   `{"text":"오늘 메시지","type":"0","attachment":null,"createdAt":` + strconv.FormatInt(actualMessageTime.UnixMilli(), 10) + `}`,
		CreatedAt: ingestTime.UnixMilli(),
	}}

	stats := summarizeChatStatsEvents(records, targetUserID, now)

	if stats.today.messageCount != 1 {
		t.Fatalf("today.messageCount = %d, want payload-createdAt message counted today", stats.today.messageCount)
	}
	if stats.hourly[18] != 1 || stats.hourly[9] != 0 {
		t.Fatalf("hourly[18]=%d hourly[9]=%d, want payload time instead of record createdAt", stats.hourly[18], stats.hourly[9])
	}
	if stats.weekday[int(time.Tuesday)] != 1 || stats.weekday[int(time.Thursday)] != 0 {
		t.Fatalf("weekday Tuesday=%d Thursday=%d, want payload date instead of record createdAt", stats.weekday[int(time.Tuesday)], stats.weekday[int(time.Thursday)])
	}
}

func TestSummarizeChatStatsEventsUsesRecordCreatedAtMsBeforeLegacyCreatedAt(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.May, 12, 20, 0, 0, 0, chatStatsTimeZone)
	actualMessageTime := time.Date(2026, time.May, 12, 18, 20, 0, 0, chatStatsTimeZone)
	legacyZeroTime := int64(0)
	targetUserID := int64(123456789)
	records := []iris.RoomEventRecord{{
		ID:          1,
		ChatID:      42,
		EventType:   "1",
		UserID:      targetUserID,
		Payload:     `{"text":"오늘 메시지","type":"1","attachment":null}`,
		CreatedAt:   legacyZeroTime,
		CreatedAtMs: actualMessageTime.UnixMilli(),
	}}

	stats := summarizeChatStatsEvents(records, targetUserID, now)

	if stats.today.messageCount != 1 {
		t.Fatalf("today.messageCount = %d, want createdAtMs message counted today", stats.today.messageCount)
	}
	if stats.hourly[18] != 1 || stats.hourly[9] != 0 {
		t.Fatalf("hourly[18]=%d hourly[9]=%d, want createdAtMs instead of legacy zero CreatedAt", stats.hourly[18], stats.hourly[9])
	}
	if stats.weekday[int(time.Tuesday)] != 1 || stats.weekday[int(time.Thursday)] != 0 {
		t.Fatalf("weekday Tuesday=%d Thursday=%d, want createdAtMs date instead of Unix epoch", stats.weekday[int(time.Tuesday)], stats.weekday[int(time.Thursday)])
	}
}

func TestHandleChatStatsCommand_ShowsUsageWithoutMention(t *testing.T) {
	t.Parallel()

	analytics := &stubChatAnalyticsClient{}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{
		ChatAnalytics:  analytics,
		CaptureTimeout: time.Second,
	})

	(summaryController{svc}).handleChatStatsCommand(t.Context(), &messageContext{roomID: "42", userID: captureTestUserID}, ParsedCommand{Kind: CommandChatStats})

	if len(analytics.eventReqs) != 0 {
		t.Fatalf("event requests = %#v, want none without mention", analytics.eventReqs)
	}

	assertSingleReply(t, replier.messages, "사용법: !채팅 @닉네임")
}

func chatStatsTestEvent(id, userID int64, at time.Time, eventType, text, attachment string) iris.RoomEventRecord {
	payload := `{"text":"` + text + `","type":"` + eventType + `","attachment":null}`
	if attachment != "" {
		payload = `{"text":"` + text + `","type":"` + eventType + `","attachment":` + strconv.Quote(attachment) + `}`
	}

	return iris.RoomEventRecord{
		ID:        id,
		ChatID:    42,
		EventType: eventType,
		UserID:    userID,
		Payload:   payload,
		CreatedAt: at.UnixMilli(),
	}
}
