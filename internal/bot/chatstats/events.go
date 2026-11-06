package chatstats

import (
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/v5/iris"

	types "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

// chatStatsEventPayload는 Iris room event payload에서 통계에 쓰는 본문 필드만 읽는다. 이벤트 종류와 시각은
// payload가 아니라 record의 eventType·createdAtMs가 정본이다(Iris sqlite/read_model/event_payload.rs는 payload에
// 시각 키를 싣지 않는다).
type chatStatsEventPayload struct {
	Text       string  `json:"text"`
	Attachment *string `json:"attachment"`
}

var errChatStatsEventTimeMissing = errors.New("room event createdAtMs is missing")

func decodeChatStatsEventPayload(raw string) chatStatsEventPayload {
	var payload chatStatsEventPayload

	if err := jsonv2.Unmarshal([]byte(raw), &payload); err != nil {
		return chatStatsEventPayload{}
	}

	return payload
}

// chatStatsEventTime은 Iris가 millisecond로 채우는 record.CreatedAtMs만 쓴다. 값이 없으면 현재 시각이나
// epoch로 대신하지 않고 오류를 돌려준다.
func chatStatsEventTime(record iris.RoomEventRecord) (time.Time, error) {
	if record.CreatedAtMs <= 0 {
		return time.Time{}, fmt.Errorf("room event %d: %w", record.ID, errChatStatsEventTimeMissing)
	}

	return time.UnixMilli(record.CreatedAtMs).In(types.KSTZone), nil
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
