package observed

import (
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	TTL                   = 72 * time.Hour
	KeyPrefix             = "bot:observed:image:v2:{records}:"
	defaultRecordCapacity = 10_000
	maxImageClockSkew     = 2 * time.Minute
)

var ErrAnchorKey = errors.New("observed image anchor key unavailable")

type Record struct {
	Sources  []media.ImageSource `json:"sources,omitempty"`
	Meta     MessageSnapshot     `json:"meta"`
	StoredAt time.Time           `json:"storedAt"`
}

func NewSourceRecord(sources []media.ImageSource, meta *types.MessageContext, now time.Time) (Record, error) {
	if err := media.ValidateImageSourceSet(sources); err != nil {
		return Record{}, fmt.Errorf("validate observed image sources: %w", err)
	}

	return Record{
		Sources:  media.CloneImageSources(sources),
		Meta:     SnapshotMessage(meta),
		StoredAt: now,
	}, nil
}

func (record *Record) validateScope(key string, now time.Time) error {
	meta := record.Meta.ToMessageMeta()
	canonical, err := StoreKey(&meta)

	if err != nil || canonical != key || record.StoredAt.IsZero() || record.StoredAt.After(now.Add(maxImageClockSkew)) {
		return media.ErrInvalidImageSource
	}

	if err := media.ValidateImageSourceSet(record.Sources); err != nil {
		return fmt.Errorf("invalid observed source set: %w", err)
	}

	return nil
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
