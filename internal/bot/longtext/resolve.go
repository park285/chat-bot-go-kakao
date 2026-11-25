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

	iris "github.com/park285/iris-client-go/v6/iris"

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

type EventReader interface {
	GetRoomUserEventsBefore(ctx context.Context, chatID, userID int64, limit int, before int64) ([]iris.RoomEventRecord, error)
}

type Resolver struct {
	Events EventReader
	Client *http.Client
}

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
