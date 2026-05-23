package audit

import (
	"strings"
	"time"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

func parseAuditCreatedAt(raw string) (time.Time, bool) {
	createdAt, err := time.Parse(time.RFC3339Nano, strings.TrimSpace(raw))
	if err != nil {
		return time.Time{}, false
	}

	return createdAt.UTC(), true
}

func includeAuditEntry(value string, since time.Time, pruneExpired bool, cutoff time.Time) (AuditEntry, bool) {
	entry, createdAt, ok := decodeAuditValue(value)
	if !ok {
		return AuditEntry{}, false
	}

	if pruneExpired && createdAt.Before(cutoff) {
		return AuditEntry{}, false
	}

	if !since.IsZero() && createdAt.Before(since) {
		return AuditEntry{}, false
	}

	return entry, true
}

func decodeAuditValue(value string) (AuditEntry, time.Time, bool) {
	var entry AuditEntry
	if err := jsonx.Unmarshal([]byte(value), &entry); err != nil {
		return AuditEntry{}, time.Time{}, false
	}

	createdAt, ok := parseAuditCreatedAt(entry.CreatedAt)
	if !ok {
		return AuditEntry{}, time.Time{}, false
	}

	return entry, createdAt, true
}
