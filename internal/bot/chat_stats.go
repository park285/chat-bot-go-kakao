package bot

import (
	"context"
	"encoding/json"
	"fmt"
	"log/slog"
	"strconv"
	"strings"
	"time"
	"unicode/utf8"

	iris "github.com/park285/iris-client-go/iris"
)

const (
	chatStatsEventPageLimit = 500
	chatStatsBarWidth       = 12
	chatStatsUsageMessage   = "사용법: !채팅 @닉네임"
)

var chatStatsTimeZone = time.FixedZone("KST", 9*60*60)

type chatStatsPeriodCounters struct {
	messageCount int
	charCount    int
	fileCount    int
}

type chatStatsResult struct {
	nickname string
	today    chatStatsPeriodCounters
	total    chatStatsPeriodCounters
	hourly   [24]int
	weekday  [7]int
	history  []NicknameHistoryEntry
}

type chatStatsEventPayload struct {
	Text           string          `json:"text"`
	Type           json.RawMessage `json:"type"`
	Attachment     *string         `json:"attachment"`
	CreatedAt      json.RawMessage `json:"createdAt"`
	CreatedAtMs    json.RawMessage `json:"createdAtMs"`
	CreatedAtSnake json.RawMessage `json:"created_at"`
	Timestamp      json.RawMessage `json:"timestamp"`
}

func (s summaryController) handleChatStatsCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	if s.chatAnalytics == nil {
		s.sendChatAnalyticsError(ctx, meta, "chat analytics client is nil")

		return
	}

	target, ok := chatStatsMentionTarget(meta, parsed.Prompt)
	if !ok {
		s.sendReplyWithPolicy(ctx, meta, chatStatsUsageMessage, replyPolicy{failureLog: "send chat stats usage failed"})

		return
	}

	roomID, err := parseSummaryInt64(meta.roomID, "room id")
	if err != nil {
		s.sendChatAnalyticsError(ctx, meta, err.Error())

		return
	}

	targetUserID, err := parseSummaryInt64(target.UserID, "mention user id")
	if err != nil {
		s.sendReplyWithPolicy(ctx, meta, "멘션 대상의 userId를 확인할 수 없습니다.", replyPolicy{failureLog: "send chat stats invalid mention failed"})

		return
	}

	stats, err := s.buildMentionChatStats(ctx, meta, roomID, targetUserID, target)
	if err != nil {
		s.sendChatAnalyticsError(ctx, meta, fmt.Sprintf("load chat stats: %v", err))

		return
	}

	s.sendReplyWithPolicy(ctx, meta, renderMentionChatStats(stats), replyPolicy{failureLog: "send chat stats reply failed"})
}

func chatStatsMentionTarget(meta *messageContext, prompt string) (IncomingMentionTarget, bool) {
	if meta == nil {
		return IncomingMentionTarget{}, false
	}

	mentions := incomingMentionTargetsWithPromptNames(prompt, meta.mentions)
	if len(mentions) == 0 {
		return IncomingMentionTarget{}, false
	}

	return mentions[0], true
}

func (s summaryController) buildMentionChatStats(
	ctx context.Context,
	meta *messageContext,
	roomID int64,
	targetUserID int64,
	target IncomingMentionTarget,
) (chatStatsResult, error) {
	records, err := s.loadChatStatsRoomEvents(ctx, roomID, targetUserID)
	if err != nil {
		return chatStatsResult{}, err
	}

	stats := summarizeChatStatsEvents(records, targetUserID, time.Now().In(chatStatsTimeZone))
	stats.history = s.loadChatStatsNicknameHistory(ctx, meta, target.UserID)
	stats.nickname = strings.TrimSpace(target.Nickname)
	if stats.nickname == "" {
		stats.nickname = latestNicknameFromHistory(stats.history)
	}
	if stats.nickname == "" {
		stats.nickname = "user:" + strings.TrimSpace(target.UserID)
	}

	return stats, nil
}

func (s summaryController) loadChatStatsRoomEvents(ctx context.Context, roomID, targetUserID int64) ([]iris.RoomEventRecord, error) {
	records := make([]iris.RoomEventRecord, 0)
	after := int64(0)

	for {
		page, err := s.chatAnalytics.GetRoomUserEvents(ctx, roomID, targetUserID, chatStatsEventPageLimit, after)
		if err != nil {
			return nil, fmt.Errorf("get room events after %d: %w", after, err)
		}

		records = append(records, page...)
		if len(page) < chatStatsEventPageLimit {
			return records, nil
		}

		nextAfter := maxRoomEventID(page)
		if nextAfter <= after {
			return records, nil
		}

		after = nextAfter
	}
}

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

func decodeChatStatsEventPayload(raw string) chatStatsEventPayload {
	var payload chatStatsEventPayload
	if err := json.Unmarshal([]byte(raw), &payload); err != nil {
		return chatStatsEventPayload{}
	}

	return payload
}

func chatStatsEventType(record iris.RoomEventRecord, payload chatStatsEventPayload) string {
	if eventType := strings.TrimSpace(record.EventType); eventType != "" {
		return eventType
	}

	return chatStatsRawString(payload.Type)
}

func chatStatsRawString(raw json.RawMessage) string {
	trimmed := strings.TrimSpace(string(raw))
	if trimmed == "" || trimmed == "null" {
		return ""
	}

	var text string
	if err := json.Unmarshal(raw, &text); err == nil {
		return strings.TrimSpace(text)
	}

	var number json.Number
	if err := json.Unmarshal(raw, &number); err == nil {
		return number.String()
	}

	return ""
}

func chatStatsEventTime(record iris.RoomEventRecord, payload chatStatsEventPayload) time.Time {
	if timestamp, ok := chatStatsPayloadTimestamp(payload); ok {
		return chatStatsUnixTime(timestamp)
	}
	if record.CreatedAtMs != 0 {
		return chatStatsUnixTime(record.CreatedAtMs)
	}

	return chatStatsUnixTime(record.CreatedAt)
}

func chatStatsPayloadTimestamp(payload chatStatsEventPayload) (int64, bool) {
	for _, raw := range []json.RawMessage{
		payload.CreatedAt,
		payload.CreatedAtMs,
		payload.CreatedAtSnake,
		payload.Timestamp,
	} {
		if value, ok := chatStatsRawInt64(raw); ok {
			return value, true
		}
	}

	return 0, false
}

func chatStatsRawInt64(raw json.RawMessage) (int64, bool) {
	trimmed := strings.TrimSpace(string(raw))
	if trimmed == "" || trimmed == "null" {
		return 0, false
	}

	var value int64
	if err := json.Unmarshal(raw, &value); err == nil {
		return value, true
	}

	var text string
	if err := json.Unmarshal(raw, &text); err == nil {
		parsed, err := strconv.ParseInt(strings.TrimSpace(text), 10, 64)
		if err == nil {
			return parsed, true
		}
	}

	return 0, false
}

func chatStatsUnixTime(timestamp int64) time.Time {
	absTimestamp := timestamp
	if absTimestamp < 0 {
		absTimestamp = -absTimestamp
	}

	switch {
	case absTimestamp >= 100_000_000_000_000_000:
		return time.Unix(0, timestamp).In(chatStatsTimeZone)
	case absTimestamp >= 100_000_000_000_000:
		return time.UnixMicro(timestamp).In(chatStatsTimeZone)
	case absTimestamp >= 100_000_000_000:
		return time.UnixMilli(timestamp).In(chatStatsTimeZone)
	default:
		return time.Unix(timestamp, 0).In(chatStatsTimeZone)
	}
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

func chatStatsIsChatMessageEvent(eventType string) bool {
	normalized := strings.ToLower(strings.TrimSpace(eventType))
	if normalized == "" {
		return false
	}

	for _, ch := range normalized {
		if ch < '0' || ch > '9' {
			return chatStatsKnownMessageType(normalized)
		}
	}

	return true
}

func chatStatsIsFileEvent(eventType string, attachment *string) bool {
	normalized := strings.ToLower(strings.TrimSpace(eventType))
	if attachment == nil || strings.TrimSpace(*attachment) == "" {
		return false
	}

	switch normalized {
	case "2", "3", "12", "27", "photo", "image", "video", "voice", "file", "multi_photo":
		return true
	default:
		return false
	}
}

func chatStatsKnownMessageType(eventType string) bool {
	switch eventType {
	case "text", "photo", "image", "video", "voice", "file", "emoticon", "reply", "multi_photo", "other":
		return true
	default:
		return false
	}
}

func (s summaryController) loadChatStatsNicknameHistory(ctx context.Context, meta *messageContext, userID string) []NicknameHistoryEntry {
	if s.nicknameHistoryStore != nil {
		history, err := s.nicknameHistoryStore.ListNicknameHistory(ctx, meta.roomID, userID, 0)
		if err == nil && len(history) > 0 {
			return history
		}
		if err != nil {
			s.logChatStatsNicknameHistoryFailure(meta, userID, err)
		}
	}

	if s.profileLookup == nil {
		return nil
	}

	history, err := s.profileLookup.ListNicknameHistory(ctx, meta.roomID, userID, 0)
	if err != nil {
		s.logChatStatsNicknameHistoryFailure(meta, userID, err)

		return nil
	}

	return history
}

func (s summaryController) logChatStatsNicknameHistoryFailure(meta *messageContext, userID string, err error) {
	if s.logger == nil {
		return
	}

	s.logger.Warn(
		"chat_stats_nickname_history_lookup_failed",
		slog.String("room", meta.roomID),
		slog.String("user_id", userID),
		slog.Any("error", err),
	)
}
