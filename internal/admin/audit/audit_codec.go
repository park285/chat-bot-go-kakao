package audit

import (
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
