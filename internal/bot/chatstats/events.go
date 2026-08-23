package chatstats

import (
	"encoding/json/jsontext"
	jsonv2 "encoding/json/v2"
	"strconv"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/v2/iris"

	types "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type chatStatsEventPayload struct {
	Text           string         `json:"text"`
	Type           jsontext.Value `json:"type"`
	Attachment     *string        `json:"attachment"`
	CreatedAt      jsontext.Value `json:"createdAt"`
	CreatedAtMs    jsontext.Value `json:"createdAtMs"`
	CreatedAtSnake jsontext.Value `json:"created_at"`
	Timestamp      jsontext.Value `json:"timestamp"`
}

func decodeChatStatsEventPayload(raw string) chatStatsEventPayload {
	var payload chatStatsEventPayload

	if err := jsonv2.Unmarshal([]byte(raw), &payload); err != nil {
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

func chatStatsRawString(raw jsontext.Value) string {
	trimmed := strings.TrimSpace(string(raw))
	if trimmed == "" || trimmed == "null" {
		return ""
	}

	var text string

	if err := jsonv2.Unmarshal(raw, &text); err == nil {
		return strings.TrimSpace(text)
	}

	unquoted := strings.Trim(trimmed, `"`)
	if _, err := strconv.ParseFloat(unquoted, 64); err == nil {
		return unquoted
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

	return chatStatsUnixTime(0)
}

func chatStatsPayloadTimestamp(payload chatStatsEventPayload) (int64, bool) {
	for _, raw := range []jsontext.Value{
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

func chatStatsRawInt64(raw jsontext.Value) (int64, bool) {
	trimmed := strings.TrimSpace(string(raw))
	if trimmed == "" || trimmed == "null" {
		return 0, false
	}

	var value int64

	if err := jsonv2.Unmarshal(raw, &value); err == nil {
		return value, true
	}

	var text string

	if err := jsonv2.Unmarshal(raw, &text); err == nil {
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
		return time.Unix(0, timestamp).In(types.KSTZone)
	case absTimestamp >= 100_000_000_000_000:
		return time.UnixMicro(timestamp).In(types.KSTZone)
	case absTimestamp >= 100_000_000_000:
		return time.UnixMilli(timestamp).In(types.KSTZone)
	default:
		return time.Unix(timestamp, 0).In(types.KSTZone)
	}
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
