package bot

import (
	"strconv"
	"strings"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func buildChatStatsTestFixture(t *testing.T) (*stubChatAnalyticsClient, *stubNicknameHistoryStore, *stubReplier, int64, string) {
	t.Helper()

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

	return analytics, store, &stubReplier{}, targetUserID, targetNickname
}

func TestHandleChatStatsCommand_RendersMentionTargetStatsFromRoomEvents(t *testing.T) {
	t.Parallel()

	analytics, store, replier, targetUserID, targetNickname := buildChatStatsTestFixture(t)
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{
		ChatAnalytics:        analytics,
		NicknameHistoryStore: store, AsyncOptions: AsyncOptions{CaptureTimeout: time.Second},
	})

	(chatstats.Controller{Deps: svc.chatstatsDepsVal()}).HandleChatStatsCommand(t.Context(), chatstatsMetaFromMessageContext(&messageContext{
		RoomID: "42",
		UserID: captureTestUserID,
		Mentions: []IncomingMentionTarget{
			{UserID: "123456789", Nickname: targetNickname},
		},
	}), parse.ParsedCommand{Kind: parse.CommandChatStats, Prompt: "@" + targetNickname})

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
		NicknameHistoryStore: store, AsyncOptions: AsyncOptions{CaptureTimeout: time.Second},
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

	if stats.Today.MessageCount != 1 {
		t.Fatalf("today.MessageCount = %d, want payload-createdAt message counted today", stats.Today.MessageCount)
	}

	if stats.Hourly[18] != 1 || stats.Hourly[9] != 0 {
		t.Fatalf("hourly[18]=%d hourly[9]=%d, want payload time instead of record createdAt", stats.Hourly[18], stats.Hourly[9])
	}

	if stats.Weekday[int(time.Tuesday)] != 1 || stats.Weekday[int(time.Thursday)] != 0 {
		t.Fatalf("weekday Tuesday=%d Thursday=%d, want payload date instead of record createdAt", stats.Weekday[int(time.Tuesday)], stats.Weekday[int(time.Thursday)])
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

	if stats.Today.MessageCount != 1 {
		t.Fatalf("today.MessageCount = %d, want createdAtMs message counted today", stats.Today.MessageCount)
	}

	if stats.Hourly[18] != 1 || stats.Hourly[9] != 0 {
		t.Fatalf("hourly[18]=%d hourly[9]=%d, want createdAtMs instead of legacy zero CreatedAt", stats.Hourly[18], stats.Hourly[9])
	}

	if stats.Weekday[int(time.Tuesday)] != 1 || stats.Weekday[int(time.Thursday)] != 0 {
		t.Fatalf("weekday Tuesday=%d Thursday=%d, want createdAtMs date instead of Unix epoch", stats.Weekday[int(time.Tuesday)], stats.Weekday[int(time.Thursday)])
	}
}

func TestHandleChatStatsCommand_ShowsUsageWithoutMention(t *testing.T) {
	t.Parallel()

	analytics := &stubChatAnalyticsClient{}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{
		ChatAnalytics: analytics, AsyncOptions: AsyncOptions{CaptureTimeout: time.Second},
	})

	(chatstats.Controller{Deps: svc.chatstatsDepsVal()}).HandleChatStatsCommand(t.Context(), chatstatsMetaFromMessageContext(&messageContext{RoomID: "42", UserID: captureTestUserID}), parse.ParsedCommand{Kind: parse.CommandChatStats})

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
