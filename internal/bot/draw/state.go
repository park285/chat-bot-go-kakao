package draw

import (
	"context"
	"errors"
	"fmt"
	"net/url"
	"strings"
	"time"
	"unicode/utf8"
)

const (
	drawStateTTL        = 24 * time.Hour
	drawStateKeyPrefix  = "bot:draw:state:"
	drawStateMaxRecords = 2000
)

var ErrDrawStateCoordinationKey = errors.New("draw state coordination key unavailable")

type ImageState struct {
	Prompt    string
	Image     DrawImageBlob
	EditCount int
	StoredAt  time.Time
}

type StateRepository interface {
	Store(ctx context.Context, state *ImageState, meta *MessageMeta) error
	Get(ctx context.Context, meta *MessageMeta) (*ImageState, bool, error)
}

type drawStateMeta struct {
	RoomID           string `json:"roomId"`
	ThreadID         string `json:"threadId"`
	ThreadScope      int    `json:"threadScope"`
	ObservedThreadID string `json:"observedThreadId"`
	ChatLogID        string `json:"chatLogId"`
	RoomType         string `json:"roomType"`
	RoomLinkID       string `json:"roomLinkId"`
	UserID           string `json:"userId"`
}

type drawStateImageRecord struct {
	Data     []byte `json:"data"`
	MIMEType string `json:"mimeType"`
}

type drawStateRecord struct {
	Prompt    string               `json:"prompt"`
	Image     drawStateImageRecord `json:"image"`
	EditCount int                  `json:"editCount"`
	Meta      drawStateMeta        `json:"meta"`
	StoredAt  time.Time            `json:"storedAt"`
}

func newDrawStateRecord(state *ImageState, meta *MessageMeta, now time.Time) drawStateRecord {
	if state == nil {
		state = &ImageState{}
	}

	return drawStateRecord{
		Prompt: truncateDrawStatePrompt(state.Prompt),
		Image: drawStateImageRecord{
			Data:     append([]byte(nil), state.Image.Data...),
			MIMEType: strings.TrimSpace(state.Image.MIMEType),
		},
		EditCount: state.EditCount,
		Meta:      snapshotDrawStateMeta(meta),
		StoredAt:  now,
	}
}

func (r *drawStateRecord) toState() *ImageState {
	if r == nil {
		return nil
	}

	return &ImageState{
		Prompt: r.Prompt,
		Image: DrawImageBlob{
			Data:     append([]byte(nil), r.Image.Data...),
			MIMEType: r.Image.MIMEType,
		},
		EditCount: r.EditCount,
		StoredAt:  r.StoredAt,
	}
}

func snapshotDrawStateMeta(meta *MessageMeta) drawStateMeta {
	if meta == nil {
		return drawStateMeta{}
	}

	return drawStateMeta{
		RoomID:           meta.RoomID,
		ThreadID:         meta.ThreadID,
		ThreadScope:      meta.ThreadScope,
		ObservedThreadID: meta.ObservedThreadID,
		ChatLogID:        meta.ChatLogID,
		RoomType:         meta.RoomType,
		RoomLinkID:       meta.RoomLinkID,
		UserID:           meta.UserID,
	}
}

func drawStateStoreKeys(meta *MessageMeta) ([]string, error) {
	keys, err := drawStateScopes(meta)
	if err != nil {
		return nil, fmt.Errorf("resolve draw state store keys: %w", err)
	}

	return keys, nil
}

func drawStateLookupScopes(meta *MessageMeta) ([]string, error) {
	keys, err := drawStateScopes(meta)
	if err != nil {
		return nil, fmt.Errorf("resolve draw state lookup scopes: %w", err)
	}

	return keys, nil
}

func drawStateScopes(meta *MessageMeta) ([]string, error) {
	if meta == nil {
		return nil, ErrDrawStateCoordinationKey
	}

	room := strings.TrimSpace(meta.RoomID)
	user := strings.TrimSpace(meta.UserID)

	if room == "" || user == "" {
		return nil, ErrDrawStateCoordinationKey
	}

	encodedRoom := escapeDrawStateKeyPart(room)
	encodedUser := escapeDrawStateKeyPart(user)

	build := func(scope string) string {
		return drawStateKeyPrefix + encodedRoom + ":" + scope + ":" + encodedUser
	}

	if tid := strings.TrimSpace(meta.ObservedThreadID); tid != "" {
		keys := []string{build(pendingScopeThread + escapeDrawStateKeyPart(tid))}

		if isOpenChat(meta) {
			keys = append(keys, build(pendingScopeAnchor+escapeDrawStateKeyPart(tid)))
		}

		return keys, nil
	}

	if tid := strings.TrimSpace(meta.ThreadID); tid != "" {
		return []string{build(pendingScopeThread + escapeDrawStateKeyPart(tid))}, nil
	}

	if isOpenChat(meta) {
		if anchor := strings.TrimSpace(meta.ChatLogID); anchor != "" {
			return []string{build(pendingScopeAnchor + escapeDrawStateKeyPart(anchor))}, nil
		}
	}

	return []string{build(pendingScopeRoomRoot)}, nil
}

func escapeDrawStateKeyPart(raw string) string {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return ""
	}

	return url.QueryEscape(trimmed)
}

func truncateDrawStatePrompt(prompt string) string {
	const maxRunes = 4000

	if utf8.RuneCountInString(prompt) <= maxRunes {
		return strings.TrimSpace(prompt)
	}

	runes := []rune(prompt)

	return strings.TrimSpace(string(runes[:maxRunes]))
}
