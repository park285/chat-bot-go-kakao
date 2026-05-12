package bot

import (
	"strings"
	"time"
	"unicode/utf8"

	iris "github.com/park285/iris-client-go/iris"
)

func summarizeChatStatsEvents(records []iris.RoomEventRecord, targetUserID int64, now time.Time) chatStatsResult {
	var stats chatStatsResult

	for i := range records {
		record := records[i]
		if record.UserID != targetUserID {
			continue
		}

		payload := decodeChatStatsEventPayload(record.Payload)
		eventType := chatStatsEventType(record, payload)
		if !chatStatsIsChatMessageEvent(eventType) {
			continue
		}

		eventTime := chatStatsEventTime(record, payload)
		charCount := utf8.RuneCountInString(strings.TrimSpace(payload.Text))
		fileCount := 0
		if chatStatsIsFileEvent(eventType, payload.Attachment) {
			fileCount = 1
		}

		applyChatStatsCounters(&stats.total, charCount, fileCount)
		stats.hourly[eventTime.Hour()]++
		stats.weekday[int(eventTime.Weekday())]++

		if sameChatStatsDay(eventTime, now) {
			applyChatStatsCounters(&stats.today, charCount, fileCount)
		}
	}

	return stats
}

func sameChatStatsDay(left, right time.Time) bool {
	left = left.In(chatStatsTimeZone)
	right = right.In(chatStatsTimeZone)

	return left.Year() == right.Year() && left.YearDay() == right.YearDay()
}

func applyChatStatsCounters(counters *chatStatsPeriodCounters, charCount, fileCount int) {
	counters.messageCount++
	counters.charCount += charCount
	counters.fileCount += fileCount
}
