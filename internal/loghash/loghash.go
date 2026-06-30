package loghash

import (
	"crypto/hmac"
	"crypto/rand"
	"crypto/sha256"
	"encoding/hex"
	"io"
	"strings"

	"github.com/park285/shared-go/pkg/envutil"
)

const KeyEnv = "CHATBOTGO_LOG_HASH_HMAC_KEY"

type Hasher struct {
	key []byte
}

func New(key []byte) *Hasher {
	dup := make([]byte, len(key))
	copy(dup, key)

	return &Hasher{key: dup}
}

func Normalize(value string) string {
	return strings.Join(strings.Fields(strings.TrimSpace(value)), " ")
}

func (h *Hasher) Hash(value string) string {
	normalized := Normalize(value)
	if normalized == "" {
		return ""
	}

	mac := hmac.New(sha256.New, h.key)
	mac.Write([]byte(normalized))

	return hex.EncodeToString(mac.Sum(nil))
}

var defaultHasher = fromEnv()

func Hash(value string) string {
	return defaultHasher.Hash(value)
}

func fromEnv() *Hasher {
	if key, err := envutil.StringOrSecretFile(KeyEnv, ""); err == nil && key != "" {
		return New([]byte(key))
	}

	random := make([]byte, 32)
	if _, err := io.ReadFull(rand.Reader, random); err != nil {
		panic("loghash: crypto/rand unavailable: " + err.Error())
	}

	return New(random)
}
