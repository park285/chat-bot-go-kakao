// Package longtext는 Kakao 장문 미리보기와 같은 출처의 전체 본문을 복원한다.
package longtext

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"math"
	"net/http"
	"strconv"
	"strings"
	"time"
	"unicode/utf16"

	iris "github.com/park285/iris-client-go/v5/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	previewUnits   = 3999
	maxBytes       = 256 << 10
	resolveTimeout = 15 * time.Second
)

var (
	ErrSource     = errors.New("long text source unavailable or mismatched")
	ErrAttachment = errors.New("long text attachment invalid")
	ErrDownload   = errors.New("long text download failed")
	ErrContent    = errors.New("long text content invalid or incomplete")
)

// EventReader는 인증된 Iris API에서 사용자별 원문 이벤트를 조회한다.
type EventReader interface {
	GetRoomUserEventsBefore(ctx context.Context, chatID, userID int64, limit int, before int64) ([]iris.RoomEventRecord, error)
}

// Resolver는 원문 출처를 확인한 뒤 제한된 단일 CDN GET으로 장문을 읽는다.
// Client의 인증 헤더를 사용하지 않으며 redirect는 항상 거절한다.
type Resolver struct {
	Events EventReader
	Client *http.Client
}

// IsCandidate는 type=1의 UTF-16 장문 경계만 판정한다. 실제 절단 여부는 원문의 sd가 정한다.
func IsCandidate(message *types.IncomingMessage) bool {
	if message == nil || message.Type != "1" {
		return false
	}

	units := 0

	for _, r := range message.Text {
		units += utf16.RuneLen(r)
		if units >= previewUnits {
			return true
		}
	}

	return false
}

type sourcePayload struct {
	SourceLogID        int64  `json:"sourceLogId"`
	RawSourceLogID     *int64 `json:"rawSourceLogId"`
	SourceGenerationID *int64 `json:"sourceGenerationId"`
	ChatLogID          string `json:"chatLogId"`
	Text               string `json:"text"`
	Type               string `json:"type"`
	Attachment         string `json:"attachment"`
}

type attachment struct {
	Sliced bool   `json:"sd"`
	Path   string `json:"path"`
	Size   int64  `json:"s"`
}

// Resolve는 입력 객체를 변경하지 않고 전체 본문 또는 미절단 원문을 반환한다.
// 출처·첨부·다운로드가 불명확하면 오류를 반환하며 미리보기로 대체하지 않는다.
func (r Resolver) Resolve(ctx context.Context, message *types.IncomingMessage) (string, error) {
	ctx, cancel := context.WithTimeout(ctx, resolveTimeout)
	defer cancel()

	payload, err := r.source(ctx, message)
	if err != nil {
		return "", err
	}

	if strings.TrimSpace(payload.Attachment) == "" {
		return message.Text, nil
	}

	var metadata attachment

	if err := jsonv2.Unmarshal([]byte(payload.Attachment), &metadata); err != nil {
		return "", ErrAttachment
	}

	if !metadata.Sliced {
		return message.Text, nil
	}

	return r.download(ctx, metadata, message.Text)
}

func (r Resolver) source(ctx context.Context, message *types.IncomingMessage) (sourcePayload, error) {
	if r.Events == nil || !hasSourceIdentity(message) {
		return sourcePayload{}, ErrSource
	}

	roomID, roomErr := strconv.ParseInt(message.RoomID, 10, 64)
	userID, userErr := strconv.ParseInt(message.UserID, 10, 64)

	if roomErr != nil || userErr != nil || roomID <= 0 || userID <= 0 {
		return sourcePayload{}, ErrSource
	}

	events, err := r.Events.GetRoomUserEventsBefore(ctx, roomID, userID, 1, *message.SourceLogID+1)
	if err != nil || len(events) != 1 {
		return sourcePayload{}, ErrSource
	}

	event := events[0]

	var payload sourcePayload

	if event.ID != *message.SourceLogID || event.ChatID != roomID || event.UserID != userID ||
		event.EventType != "1" || jsonv2.Unmarshal([]byte(event.Payload), &payload) != nil {
		return sourcePayload{}, ErrSource
	}

	if !payload.matches(message, event.ID) {
		return sourcePayload{}, ErrSource
	}

	return payload, nil
}

func hasSourceIdentity(message *types.IncomingMessage) bool {
	return message != nil && message.SourceLogID != nil &&
		*message.SourceLogID > 0 && *message.SourceLogID < math.MaxInt64 &&
		message.RawSourceLogID != nil && *message.RawSourceLogID > 0 &&
		message.SourceGenerationID != nil && *message.SourceGenerationID >= 0 && message.ChatLogID != ""
}

func (payload sourcePayload) matches(message *types.IncomingMessage, eventID int64) bool {
	if payload.SourceLogID != eventID || payload.RawSourceLogID == nil || payload.SourceGenerationID == nil ||
		*payload.RawSourceLogID != *message.RawSourceLogID || *payload.SourceGenerationID != *message.SourceGenerationID ||
		payload.ChatLogID != message.ChatLogID || payload.Type != "1" ||
		strings.TrimSpace(payload.Text) != strings.TrimSpace(message.Text) {
		return false
	}

	return true
}
