package bot

import (
	"errors"
	"fmt"
	"strings"
	"time"
)

const (
	observedImageTTL       = 72 * time.Hour
	observedImageKeyPrefix = "bot:observed:image:"
)

var ErrObservedImageAnchorKey = errors.New("observed image anchor key unavailable")

type observedImageRecord struct {
	ImageURL string           `json:"imageUrl"`
	Meta     pendingImageMeta `json:"meta"`
	StoredAt time.Time        `json:"storedAt"`
}

func newObservedImageRecord(imageURL string, meta *messageContext, now time.Time) observedImageRecord {
	return observedImageRecord{
		ImageURL: strings.TrimSpace(imageURL),
		Meta:     snapshotPendingImageMeta(meta),
		StoredAt: now,
	}
}

func observedImageStoreKey(meta *messageContext) (string, error) {
	key, err := observedImageKey(meta, observedImageStoreAnchor(meta))
	if err != nil {
		return "", fmt.Errorf("resolve observed image store anchor: %w", err)
	}

	return key, nil
}

func observedImageLookupKey(meta *messageContext) (string, error) {
	key, err := observedImageKey(meta, observedImageLookupAnchor(meta))
	if err != nil {
		return "", fmt.Errorf("resolve observed image lookup anchor: %w", err)
	}

	return key, nil
}

func observedImageKey(meta *messageContext, anchor string) (string, error) {
	if meta == nil {
		return "", ErrObservedImageAnchorKey
	}

	roomID := strings.TrimSpace(meta.roomID)

	anchor = strings.TrimSpace(anchor)

	if roomID == "" || anchor == "" {
		return "", ErrObservedImageAnchorKey
	}

	return fmt.Sprintf("%s%s:anchor:%s",
		observedImageKeyPrefix,
		escapePendingImageKeyPart(roomID),
		escapePendingImageKeyPart(anchor),
	), nil
}

func observedImageStoreAnchor(meta *messageContext) string {
	if meta == nil {
		return ""
	}

	for _, candidate := range []string{meta.chatLogID, meta.observedThreadID, meta.threadID} {
		if trimmed := strings.TrimSpace(candidate); trimmed != "" {
			return trimmed
		}
	}

	return ""
}

func observedImageLookupAnchor(meta *messageContext) string {
	if meta == nil {
		return ""
	}

	for _, candidate := range []string{meta.observedThreadID, meta.threadID} {
		if trimmed := strings.TrimSpace(candidate); trimmed != "" {
			return trimmed
		}
	}

	return ""
}
