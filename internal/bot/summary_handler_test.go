package bot

import (
	"context"
	"fmt"
	"strings"
	"testing"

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

	events, err := s.nextRoomEvents()
	if err != nil {
		return nil, fmt.Errorf("stub get room events: %w", err)
	}

	return events, nil
}

func (s *stubChatAnalyticsClient) GetRoomUserEvents(_ context.Context, chatID, userID int64, limit int, after int64) ([]iris.RoomEventRecord, error) {
	s.eventReqs = append(s.eventReqs, stubRoomEventRequest{chatID: chatID, userID: userID, limit: limit, after: after})

	events, err := s.nextRoomEvents()
	if err != nil {
		return nil, fmt.Errorf("stub get room user events: %w", err)
	}

	return events, nil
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
