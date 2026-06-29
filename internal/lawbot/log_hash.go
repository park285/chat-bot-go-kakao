package lawbot

import (
	"crypto/sha256"
	"encoding/hex"
	"strings"
)

func normalizeForLog(value string) string {
	return strings.Join(strings.Fields(strings.TrimSpace(value)), " ")
}

func hashForLog(value string) string {
	normalized := normalizeForLog(value)
	if normalized == "" {
		return ""
	}

	sum := sha256.Sum256([]byte(normalized))

	return hex.EncodeToString(sum[:])
}
