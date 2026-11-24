package audit

import (
	jsonv2 "encoding/json/v2"
	"strings"
	"time"
)

func parseAuditCreatedAt(raw string) (time.Time, bool) {
	createdAt, err := time.Parse(time.RFC3339Nano, strings.TrimSpace(raw))
	if err != nil {
		return time.Time{}, false
	}

	return createdAt.UTC(), true
}

func decodeAuditValue(value string) (AuditEntry, time.Time, bool) {
	var entry AuditEntry

	if err := jsonv2.Unmarshal([]byte(value), &entry); err != nil {
		return AuditEntry{}, time.Time{}, false
	}

	createdAt, ok := parseAuditCreatedAt(entry.CreatedAt)
	if !ok {
		return AuditEntry{}, time.Time{}, false
	}

	return entry, createdAt, true
}
