package memcapture

import (
	"crypto/sha256"
	"encoding/hex"
	"strings"
	"time"
)

type Hit struct {
	ID    string
	Score float64
}

type Record struct {
	ID         string
	Title      string
	Summary    string
	Body       string
	Tags       []string
	Importance float64
	CreatedAt  time.Time
	UpdatedAt  time.Time
}

type Context struct {
	PersonalHits    []Hit
	PersonalRecords []Record
}

type CaptureRequest struct {
	CaptureID     string
	RoomID        string
	UserID        string
	ThreadID      string
	Prompt        string
	Answer        string
	Model         string
	When          time.Time
	CommitReserve time.Duration
}

// CanonicalCaptureID는 durable message identity를 bounded capture identity로 변환한다.
func CanonicalCaptureID(canonicalMessageID string) string {
	canonicalMessageID = strings.TrimSpace(canonicalMessageID)
	if canonicalMessageID == "" {
		return ""
	}

	sum := sha256.Sum256([]byte(canonicalMessageID))

	return "cap-" + hex.EncodeToString(sum[:])
}
