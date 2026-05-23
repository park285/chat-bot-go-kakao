package image

import (
	"errors"
	"fmt"
	"strings"
	"time"
)

const (
	ObservedTTL       = 72 * time.Hour
	ObservedKeyPrefix = "bot:observed:image:"
)

var ErrObservedAnchorKey = errors.New("observed image anchor key unavailable")

type ObservedRecord struct {
	ImageURL string      `json:"imageUrl"`
	Meta     PendingMeta `json:"meta"`
	StoredAt time.Time   `json:"storedAt"`
}

func NewObservedRecord(imageURL string, meta *MessageMeta, now time.Time) ObservedRecord {
	return ObservedRecord{
		ImageURL: strings.TrimSpace(imageURL),
		Meta:     SnapshotPendingMeta(meta),
		StoredAt: now,
	}
}

func ObservedStoreKey(meta *MessageMeta) (string, error) {
	key, err := ObservedKey(meta, observedStoreAnchor(meta))
	if err != nil {
		return "", fmt.Errorf("resolve observed image store anchor: %w", err)
	}

	return key, nil
}

func ObservedLookupKey(meta *MessageMeta) (string, error) {
	key, err := ObservedKey(meta, observedLookupAnchor(meta))
	if err != nil {
		return "", fmt.Errorf("resolve observed image lookup anchor: %w", err)
	}

	return key, nil
}

func ObservedKey(meta *MessageMeta, anchor string) (string, error) {
	if meta == nil {
		return "", ErrObservedAnchorKey
	}

	roomID := strings.TrimSpace(meta.RoomID)

	anchor = strings.TrimSpace(anchor)

	if roomID == "" || anchor == "" {
		return "", ErrObservedAnchorKey
	}

	return fmt.Sprintf("%s%s:anchor:%s",
		ObservedKeyPrefix,
		EscapeKeyPart(roomID),
		EscapeKeyPart(anchor),
	), nil
}

func observedStoreAnchor(meta *MessageMeta) string {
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

func observedLookupAnchor(meta *MessageMeta) string {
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
