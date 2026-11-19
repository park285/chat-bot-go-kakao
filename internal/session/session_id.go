package session

import (
	"crypto/rand"
	"fmt"
	"time"

	"github.com/oklog/ulid/v2"
)

func NewSessionID() (string, error) {
	id, err := ulid.New(ulid.Timestamp(time.Now().UTC()), rand.Reader)
	if err != nil {
		return "", fmt.Errorf("generate session ULID: %w", err)
	}

	return id.String(), nil
}

func ValidateSessionID(id string) bool {
	_, err := ulid.ParseStrict(id)
	return err == nil
}

type SessionRef struct {
	SessionID    string
	LastActivity time.Time
}
