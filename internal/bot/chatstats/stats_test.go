package chatstats

import (
	"context"
	"log/slog"
	"slices"
	"strings"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v5/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type mentionStatsAnalyticsStub struct {
	members []iris.MemberInfo
	events  []iris.RoomEventRecord
}

func (s mentionStatsAnalyticsStub) QueryRecentMessages(context.Context, iris.QueryRecentMessagesRequest) (*iris.RecentMessagesResponse, error) {
	return &iris.RecentMessagesResponse{}, nil
}

func (s mentionStatsAnalyticsStub) QueryMemberStats(context.Context, iris.QueryMemberStatsRequest) (*iris.StatsResponse, error) {
	return &iris.StatsResponse{}, nil
}

func (s mentionStatsAnalyticsStub) GetMembers(context.Context, int64) (*iris.MemberListResponse, error) {
	return &iris.MemberListResponse{Members: s.members}, nil
}

func (s mentionStatsAnalyticsStub) GetRoomUserEventsBefore(context.Context, int64, int64, int, int64) ([]iris.RoomEventRecord, error) {
	return append([]iris.RoomEventRecord(nil), s.events...), nil
}

type pagedMentionStatsAnalyticsStub struct {
	events []iris.RoomEventRecord
}

func (s pagedMentionStatsAnalyticsStub) QueryRecentMessages(context.Context, iris.QueryRecentMessagesRequest) (*iris.RecentMessagesResponse, error) {
	return &iris.RecentMessagesResponse{}, nil
}

func (s pagedMentionStatsAnalyticsStub) QueryMemberStats(context.Context, iris.QueryMemberStatsRequest) (*iris.StatsResponse, error) {
	return &iris.StatsResponse{}, nil
}

func (s pagedMentionStatsAnalyticsStub) GetMembers(context.Context, int64) (*iris.MemberListResponse, error) {
	return &iris.MemberListResponse{}, nil
}

func (s pagedMentionStatsAnalyticsStub) GetRoomUserEventsBefore(_ context.Context, _, _ int64, limit int, before int64) ([]iris.RoomEventRecord, error) {
	out := make([]iris.RoomEventRecord, 0, limit)

	for _, event := range slices.Backward(s.events) {
		if before > 0 && event.ID >= before {
			continue
		}

		out = append(out, event)

		if len(out) == limit {
			break
		}
	}

	return out, nil
}

func TestBuildMentionChatStatsUsesCurrentRoomMemberNicknameWhenMentionNameMissing(t *testing.T) {
	t.Parallel()

	const (
		roomID       int64 = 123
		targetUserID int64 = 456
	)

	currentNickname := "현재닉"
	now := time.Now().UnixMilli()
	ctrl := Controller{Deps: Deps{
		Logger: slog.New(slog.DiscardHandler),
		Analytics: mentionStatsAnalyticsStub{
			members: []iris.MemberInfo{{UserID: targetUserID, Nickname: &currentNickname}},
			events: []iris.RoomEventRecord{{
				ID:          1,
				ChatID:      roomID,
				EventType:   "text",
				UserID:      targetUserID,
				Payload:     `{"text":"hello"}`,
				CreatedAtMs: now,
			}},
		},
	}}

	stats, err := ctrl.buildMentionChatStats(
		t.Context(),
		&types.MessageContext{RoomID: "123"},
		roomID,
		targetUserID,
		types.IncomingMentionTarget{UserID: "456"},
	)
	if err != nil {
		t.Fatalf("buildMentionChatStats() error = %v", err)
	}

	if stats.Nickname != currentNickname {
		t.Fatalf("Nickname = %q, want current room member nickname %q", stats.Nickname, currentNickname)
	}
}

func TestBuildMentionChatStatsIgnoresUnresolvedMemberNicknameBeforeHistory(t *testing.T) {
	t.Parallel()

	const (
		roomID       int64 = 123
		targetUserID int64 = 456
	)

	unresolvedNickname := "456"
	historyNickname := "이력닉"
	ctrl := Controller{Deps: Deps{
		Logger: slog.New(slog.DiscardHandler),
		Analytics: mentionStatsAnalyticsStub{
			members: []iris.MemberInfo{{UserID: targetUserID, Nickname: &unresolvedNickname}},
			events:  []iris.RoomEventRecord{},
		},
		ProfileHistory: &stubProfileHistoryLookup{history: []profile.NicknameHistoryEntry{{
			OldNickname: "예전닉",
			NewNickname: historyNickname,
			Timestamp:   time.Now().UnixMilli(),
		}}},
	}}

	stats, err := ctrl.buildMentionChatStats(
		t.Context(),
		&types.MessageContext{RoomID: "123"},
		roomID,
		targetUserID,
		types.IncomingMentionTarget{UserID: "456"},
	)
	if err != nil {
		t.Fatalf("buildMentionChatStats() error = %v", err)
	}

	if stats.Nickname != historyNickname {
		t.Fatalf("Nickname = %q, want history nickname %q after unresolved member nickname", stats.Nickname, historyNickname)
	}
}

func TestBuildMentionChatStatsMarksTruncatedWhenHistoryExceedsCap(t *testing.T) {
	t.Parallel()

	createdAtMs := time.Now().UnixMilli()
	events := make([]iris.RoomEventRecord, chatStatsMaxTotalEvents+1)

	for i := range events {
		events[i] = iris.RoomEventRecord{ID: int64(i + 1), UserID: 456, EventType: "1", Payload: `{"text":"message"}`, CreatedAtMs: createdAtMs}
	}

	ctrl := Controller{Deps: Deps{Logger: slog.New(slog.DiscardHandler), Analytics: pagedMentionStatsAnalyticsStub{events: events}}}

	stats, err := ctrl.buildMentionChatStats(
		t.Context(),
		&types.MessageContext{RoomID: "123"},
		123,
		456,
		types.IncomingMentionTarget{UserID: "456"},
	)
	if err != nil {
		t.Fatalf("buildMentionChatStats() error = %v", err)
	}

	if !stats.Truncated {
		t.Fatal("Truncated = false, want true when events exceed cap")
	}

	if got := RenderMentionChatStats(stats); !strings.Contains(got, "최대 10,000건 기준") {
		t.Fatalf("RenderMentionChatStats() missing cap note:\n%s", got)
	}
}

func TestBuildMentionChatStatsIncludesTodayInsideLatestCappedWindow(t *testing.T) {
	t.Parallel()

	now := time.Now().In(types.KSTZone)
	events := make([]iris.RoomEventRecord, chatStatsMaxTotalEvents+1)

	for i := range events {
		eventTime := now.AddDate(0, 0, -1)

		if i == len(events)-1 {
			eventTime = now
		}

		events[i] = iris.RoomEventRecord{
			ID:          int64(i + 1),
			UserID:      456,
			EventType:   "1",
			Payload:     `{"text":"message"}`,
			CreatedAtMs: eventTime.UnixMilli(),
		}
	}

	ctrl := Controller{Deps: Deps{Logger: slog.New(slog.DiscardHandler), Analytics: pagedMentionStatsAnalyticsStub{events: events}}}

	stats, err := ctrl.buildMentionChatStats(
		t.Context(),
		&types.MessageContext{RoomID: "123"},
		123,
		456,
		types.IncomingMentionTarget{UserID: "456"},
	)
	if err != nil {
		t.Fatalf("buildMentionChatStats() error = %v", err)
	}

	if stats.Today.MessageCount != 1 {
		t.Fatalf("Today.MessageCount = %d, want latest today's message included", stats.Today.MessageCount)
	}

	if stats.Total.MessageCount != chatStatsMaxTotalEvents {
		t.Fatalf("Total.MessageCount = %d, want capped %d", stats.Total.MessageCount, chatStatsMaxTotalEvents)
	}

	if !stats.Truncated {
		t.Fatal("Truncated = false, want true when an older event exists beyond the latest window")
	}
}
