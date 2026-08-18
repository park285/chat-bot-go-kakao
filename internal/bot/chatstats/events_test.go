package chatstats

import (
	"testing"

	iris "github.com/park285/iris-client-go/v2/iris"
)

func TestChatStatsEventTimeUsesRoomEventCreatedAtMs(t *testing.T) {
	t.Parallel()

	timestamp := int64(1778226335000)
	got := chatStatsEventTime(
		iris.RoomEventRecord{CreatedAtMs: timestamp},
		chatStatsEventPayload{},
	)
	want := chatStatsUnixTime(timestamp)

	if !got.Equal(want) {
		t.Fatalf("chatStatsEventTime() = %v, want %v", got, want)
	}
}
