package mentioninbox

import (
	"crypto/sha256"
	"encoding/hex"
	"strconv"
	"strings"
)

func CanonicalPositiveID(raw string) (string, bool) {
	value, err := strconv.ParseInt(strings.TrimSpace(raw), 10, 64)
	if err != nil || value <= 0 {
		return "", false
	}

	return strconv.FormatInt(value, 10), true
}

func ClaimID(roomID, targetUserID, returnMessageID string) string {
	canonical := strings.TrimSpace(roomID) + "\x1f" + strings.TrimSpace(targetUserID) + "\x1f" + strings.TrimSpace(returnMessageID)
	digest := sha256.Sum256([]byte(canonical))

	return hex.EncodeToString(digest[:])
}

func ClientRequestID(claimID string) string {
	claimID = strings.TrimSpace(claimID)
	if len(claimID) > 32 {
		claimID = claimID[:32]
	}

	return "chatbotgo:mentions:" + claimID
}

func MarkdownSHA256(body string) string {
	digest := sha256.Sum256([]byte(body))

	return hex.EncodeToString(digest[:])
}

func ShortClaimID(claimID string) string {
	claimID = strings.TrimSpace(claimID)
	if len(claimID) > 12 {
		return claimID[:12]
	}

	return claimID
}
