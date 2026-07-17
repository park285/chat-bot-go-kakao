package types

import (
	"crypto/sha256"
	"encoding/hex"
	"strings"
)

const truncatedHashHexChars = 32

func TruncatedHash(input string) string {
	sum := sha256.Sum256([]byte(input))

	return hex.EncodeToString(sum[:])[:truncatedHashHexChars]
}

func TruncatedLogHash(input string) string {
	normalized := strings.Join(strings.Fields(strings.TrimSpace(input)), " ")
	if normalized == "" {
		return ""
	}

	return TruncatedHash(normalized)
}
