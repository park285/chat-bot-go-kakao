package privacylog

import (
	"crypto/sha256"
	"encoding/hex"
)

func Ref(value string) string {
	if value == "" {
		return ""
	}

	sum := sha256.Sum256([]byte(value))

	return hex.EncodeToString(sum[:8])
}
