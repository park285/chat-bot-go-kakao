package chatstats

import (
	"context"
	"log/slog"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v5/iris"
)

type cappingAnalyticsStub struct {
	pageCalls int
}

type stalledAnalyticsStub struct {
	cappingAnalyticsStub
}

func (s *stalledAnalyticsStub) GetRoomUserEventsBefore(_ context.Context, _, _ int64, limit int, _ int64) ([]iris.RoomEventRecord, error) {
	s.pageCalls++

	page := make([]iris.RoomEventRecord, limit)
	for i := range page {
		page[i] = iris.RoomEventRecord{ID: int64(limit - i)}
	}

	return page, nil
}

func (s *cappingAnalyticsStub) QueryRecentMessages(context.Context, iris.QueryRecentMessagesRequest) (*iris.RecentMessagesResponse, error) {
	return &iris.RecentMessagesResponse{}, nil
}

func (s *cappingAnalyticsStub) QueryMemberStats(context.Context, iris.QueryMemberStatsRequest) (*iris.StatsResponse, error) {
	return &iris.StatsResponse{}, nil
}

func (s *cappingAnalyticsStub) GetMembers(context.Context, int64) (*iris.MemberListResponse, error) {
	return &iris.MemberListResponse{}, nil
}

func (s *cappingAnalyticsStub) GetRoomUserEventsBefore(_ context.Context, _, _ int64, limit int, before int64) ([]iris.RoomEventRecord, error) {
	s.pageCalls++

	if before <= 0 {
		before = chatStatsMaxTotalEvents + 2
	}

	page := make([]iris.RoomEventRecord, 0, limit)
	for id := before - 1; id > 0 && len(page) < limit; id-- {
		page = append(page, iris.RoomEventRecord{ID: id})
	}

	return page, nil
}

func TestCB03aChatStatsHistoryScanHasTotalCap_d5b92e71(t *testing.T) {
	t.Parallel()

	stub := &cappingAnalyticsStub{}
	ctrl := Controller{Deps: Deps{Logger: slog.New(slog.DiscardHandler), Analytics: stub}}

	records, truncated, err := ctrl.loadChatStatsRoomEvents(t.Context(), 1, 2)
	if err != nil {
		t.Fatalf("loadChatStatsRoomEvents() error = %v", err)
	}

	if !truncated {
		t.Fatal("truncated = false, want true when an additional row exists after cap")
	}

	if len(records) > chatStatsMaxTotalEvents {
		t.Fatalf("scanned %d records, want <= %d (unbounded scan)", len(records), chatStatsMaxTotalEvents)
	}

	maxPages := (chatStatsMaxTotalEvents / ChatStatsEventPageLimit) + 2
	if stub.pageCalls > maxPages {
		t.Fatalf("page calls = %d, want <= %d (cap not enforced)", stub.pageCalls, maxPages)
	}
}

func TestLoadChatStatsRoomEventsStopsWhenBeforeCursorDoesNotMove(t *testing.T) {
	t.Parallel()

	stub := &stalledAnalyticsStub{}
	ctrl := Controller{Deps: Deps{Logger: slog.New(slog.DiscardHandler), Analytics: stub}}

	records, truncated, err := ctrl.loadChatStatsRoomEvents(t.Context(), 1, 2)
	if err != nil {
		t.Fatalf("loadChatStatsRoomEvents() error = %v", err)
	}

	if truncated {
		t.Fatal("truncated = true, want false when the upstream page cursor stalls before the cap")
	}

	if len(records) != 2*ChatStatsEventPageLimit {
		t.Fatalf("records = %d, want two observed pages", len(records))
	}

	if stub.pageCalls != 2 {
		t.Fatalf("page calls = %d, want 2 before stopping stalled pagination", stub.pageCalls)
	}
}

func TestCB03aChatSummaryRecencyFilter_f943d851(t *testing.T) {
	t.Parallel()

	now := time.Now().Unix()
	old := time.Now().Add(-chatSummaryMaxLookback - time.Hour).Unix()

	messages := []iris.RecentMessage{
		{SequenceID: 1, CreatedAt: old},
		{SequenceID: 2, CreatedAt: now},
		{SequenceID: 3, CreatedAt: old},
	}

	filtered := filterChatSummaryRecency(messages, time.Now().Add(-chatSummaryMaxLookback).Unix())

	if len(filtered) != 1 || filtered[0].SequenceID != 2 {
		t.Fatalf("recency filter = %#v, want only recent message (SequenceID 2)", filtered)
	}
}
