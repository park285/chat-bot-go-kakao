package chatstats

import (
	"strings"
	"time"
	"unicode/utf8"

	iris "github.com/park285/iris-client-go/v2/iris"

	types "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func SummarizeChatStatsEvents(records []iris.RoomEventRecord, targetUserID int64, now time.Time) (ChatStatsResult, error) {
	var stats ChatStatsResult

	for i := range records {
		record := records[i]
		if record.UserID != targetUserID {
			continue
		}

		// Iris는 Kakao message_type이 NULL인 row의 eventType을 빈 문자열로 싣는다. 빈 값은 채팅 메시지
		// 종류가 아니므로 chatStatsIsChatMessageEvent가 건너뛰고, payload type으로 종류를 추측하지 않는다.
		eventType := record.EventType
		if !chatStatsIsChatMessageEvent(eventType) {
			continue
		}

		eventTime, err := chatStatsEventTime(record)
		if err != nil {
			return ChatStatsResult{}, err
		}

		payload := decodeChatStatsEventPayload(record.Payload)
		charCount := utf8.RuneCountInString(strings.TrimSpace(payload.Text))
		fileCount := 0

		if chatStatsIsFileEvent(eventType, payload.Attachment) {
			fileCount = 1
		}

		applyChatStatsCounters(&stats.Total, charCount, fileCount)

		stats.Hourly[eventTime.Hour()]++

		stats.Weekday[int(eventTime.Weekday())]++

		if sameChatStatsDay(eventTime, now) {
			applyChatStatsCounters(&stats.Today, charCount, fileCount)
		}
	}

	return stats, nil
}

func sameChatStatsDay(left, right time.Time) bool {
	left = left.In(types.KSTZone)
	right = right.In(types.KSTZone)

	return left.Year() == right.Year() && left.YearDay() == right.YearDay()
}

func applyChatStatsCounters(counters *ChatStatsPeriodCounters, charCount, fileCount int) {
	counters.MessageCount++

	counters.CharCount += charCount
	counters.FileCount += fileCount
}
