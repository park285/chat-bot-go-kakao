package observed

import (
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	TTL       = 72 * time.Hour
	KeyPrefix = "bot:observed:image:"
)

var ErrAnchorKey = errors.New("observed image anchor key unavailable")

type Record struct {
	ImageURL string          `json:"imageUrl"`
	Meta     MessageSnapshot `json:"meta"`
	StoredAt time.Time       `json:"storedAt"`
}

func NewRecord(imageURL string, meta *types.MessageContext, now time.Time) Record {
	return Record{
		ImageURL: strings.TrimSpace(imageURL),
		Meta:     SnapshotMessage(meta),
		StoredAt: now,
	}
}

func StoreKey(meta *types.MessageContext) (string, error) {
	key, err := Key(meta, storeAnchor(meta))
	if err != nil {
		return "", fmt.Errorf("resolve observed image store anchor: %w", err)
	}

	return key, nil
}

func LookupKey(meta *types.MessageContext) (string, error) {
	key, err := Key(meta, lookupAnchor(meta))
	if err != nil {
		return "", fmt.Errorf("resolve observed image lookup anchor: %w", err)
	}

	return key, nil
}

func Key(meta *types.MessageContext, anchor string) (string, error) {
	if meta == nil {
		return "", ErrAnchorKey
	}

	roomID := strings.TrimSpace(meta.RoomID)

	anchor = strings.TrimSpace(anchor)

	if roomID == "" || anchor == "" {
		return "", ErrAnchorKey
	}

	return fmt.Sprintf("%s%s:anchor:%s",
		KeyPrefix,
		EscapeKeyPart(roomID),
		EscapeKeyPart(anchor),
	), nil
}

func storeAnchor(meta *types.MessageContext) string {
	if meta == nil {
		return ""
	}

	for _, candidate := range []string{meta.ChatLogID, meta.ObservedThreadID, meta.ThreadID} {
		if trimmed := strings.TrimSpace(candidate); trimmed != "" {
			return trimmed
		}
	}

	return ""
}

func lookupAnchor(meta *types.MessageContext) string {
	if meta == nil {
		return ""
	}

	for _, candidate := range []string{meta.ObservedThreadID, meta.ThreadID} {
		if trimmed := strings.TrimSpace(candidate); trimmed != "" {
			return trimmed
		}
	}

	return ""
}
