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
	TTL       = 72 * time.Hour
	KeyPrefix = "bot:observed:image:"
)

var ErrAnchorKey = errors.New("observed image anchor key unavailable")

type Record struct {
	Sources  []media.ImageSource `json:"sources,omitempty"`
	ImageURL string              `json:"imageUrl,omitempty"`
	Meta     MessageSnapshot     `json:"meta"`
	StoredAt time.Time           `json:"storedAt"`
}

func NewRecord(imageURL string, meta *types.MessageContext, now time.Time) Record {
	source, _ := media.NewURLSource(imageURL)
	record, _ := NewSourceRecord([]media.ImageSource{source}, meta, now)

	return record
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

func (record Record) ImageSources() ([]media.ImageSource, error) {
	if len(record.Sources) > 0 {
		if strings.TrimSpace(record.ImageURL) != "" {
			return nil, media.ErrInvalidImageSource
		}

		if err := media.ValidateImageSourceSet(record.Sources); err != nil {
			return nil, fmt.Errorf("validate stored observed image sources: %w", err)
		}

		return media.CloneImageSources(record.Sources), nil
	}

	if legacyURL := strings.TrimSpace(record.ImageURL); legacyURL != "" {
		source, err := media.NewURLSource(legacyURL)
		if err != nil {
			return nil, fmt.Errorf("create legacy observed URL source: %w", err)
		}

		return []media.ImageSource{source}, nil
	}

	return nil, media.ErrInvalidImageSource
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
