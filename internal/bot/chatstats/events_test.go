package chatstats

import (
	"errors"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v5/iris"

	types "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestChatStatsEventTimeUsesRoomEventCreatedAtMs(t *testing.T) {
	t.Parallel()

	timestamp := int64(1778226335000)

	got, err := chatStatsEventTime(iris.RoomEventRecord{CreatedAtMs: timestamp})
	if err != nil {
		t.Fatalf("chatStatsEventTime() error = %v", err)
	}

	if want := time.UnixMilli(timestamp).In(types.KSTZone); !got.Equal(want) {
		t.Fatalf("chatStatsEventTime() = %v, want %v", got, want)
	}
}

func TestSummarizeChatStatsEventsUsesRecordFieldsOnly(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.September, 27, 15, 0, 0, 0, types.KSTZone)
	records := []iris.RoomEventRecord{{
		ID:          1,
		UserID:      7,
		EventType:   "1",
		Payload:     `{"text":"hello","type":"photo","createdAt":1,"timestamp":1}`,
		CreatedAtMs: now.UnixMilli(),
	}}

	stats, err := SummarizeChatStatsEvents(records, 7, now)
	if err != nil {
		t.Fatalf("SummarizeChatStatsEvents() error = %v", err)
	}

	if stats.Today.MessageCount != 1 || stats.Hourly[15] != 1 || stats.Today.FileCount != 0 {
		t.Fatalf("stats = today %d hourly[15] %d files %d, want record createdAtMs/eventType only", stats.Today.MessageCount, stats.Hourly[15], stats.Today.FileCount)
	}
}

// Kakao chat_logs의 message_type이 NULL이면 Iris가 eventType을 빈 문자열로 싣는다(direct_rows.rs·ingress/poller/decode.rs의
// unwrap_or_default). 그런 record는 종류를 payload type으로 추측하지 않고 건너뛴다.
func TestSummarizeChatStatsEventsSkipsEmptyEventType(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.September, 27, 15, 0, 0, 0, types.KSTZone)
	records := []iris.RoomEventRecord{
		{ID: 1, UserID: 7, EventType: "1", Payload: `{"text":"hello","type":"1"}`, CreatedAtMs: now.UnixMilli()},
		{ID: 2, UserID: 7, EventType: "", Payload: `{"text":"x","type":null}`, CreatedAtMs: now.UnixMilli()},
		{ID: 3, UserID: 7, EventType: "", Payload: `{"text":"guess","type":"1"}`, CreatedAtMs: now.UnixMilli()},
	}

	stats, err := SummarizeChatStatsEvents(records, 7, now)
	if err != nil {
		t.Fatalf("SummarizeChatStatsEvents() error = %v", err)
	}

	if stats.Total.MessageCount != 1 || stats.Today.MessageCount != 1 {
		t.Fatalf("stats = total %d today %d, want only the typed record counted", stats.Total.MessageCount, stats.Today.MessageCount)
	}
}

// Iris는 NOT NULL created_at으로 createdAtMs를 채우므로 값이 없으면 계약 위반이다.
func TestSummarizeChatStatsEventsRejectsMissingCreatedAtMs(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.September, 27, 15, 0, 0, 0, types.KSTZone)
	record := iris.RoomEventRecord{ID: 3, UserID: 7, EventType: "1", Payload: `{"text":"x","createdAt":1778226335000}`}

	if _, err := SummarizeChatStatsEvents([]iris.RoomEventRecord{record}, 7, now); !errors.Is(err, errChatStatsEventTimeMissing) {
		t.Fatalf("SummarizeChatStatsEvents() error = %v, want %v", err, errChatStatsEventTimeMissing)
	}
}
