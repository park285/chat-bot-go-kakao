package chatstats

import (
	"context"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"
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

func (s mentionStatsAnalyticsStub) GetRoomUserEvents(context.Context, int64, int64, int, int64) ([]iris.RoomEventRecord, error) {
	return append([]iris.RoomEventRecord(nil), s.events...), nil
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
		&MessageMeta{RoomID: "123"},
		roomID,
		targetUserID,
		MentionTarget{UserID: "456"},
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
		Analytics: mentionStatsAnalyticsStub{
			members: []iris.MemberInfo{{UserID: targetUserID, Nickname: &unresolvedNickname}},
			events:  []iris.RoomEventRecord{},
		},
		ProfileHistory: &stubProfileHistoryLookup{history: []NicknameHistoryEntry{{
			OldNickname: "예전닉",
			NewNickname: historyNickname,
			Timestamp:   time.Now().UnixMilli(),
		}}},
	}}

	stats, err := ctrl.buildMentionChatStats(
		t.Context(),
		&MessageMeta{RoomID: "123"},
		roomID,
		targetUserID,
		MentionTarget{UserID: "456"},
	)
	if err != nil {
		t.Fatalf("buildMentionChatStats() error = %v", err)
	}

	if stats.Nickname != historyNickname {
		t.Fatalf("Nickname = %q, want history nickname %q after unresolved member nickname", stats.Nickname, historyNickname)
	}
}
