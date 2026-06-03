package admin

import (
	"strings"
	"time"
	"unicode/utf8"
)

type MemoryPreview struct {
	ID          string    `json:"id"`
	ScopeKey    string    `json:"scopeKey"`
	RoomID      string    `json:"roomId"`
	UserID      string    `json:"userId"`
	ThreadID    string    `json:"threadId"`
	Title       string    `json:"title"`
	Summary     string    `json:"summary"`
	BodyPreview string    `json:"bodyPreview"`
	BodyLength  int       `json:"bodyLength"`
	Tags        []string  `json:"tags"`
	Importance  float64   `json:"importance"`
	SourceKind  string    `json:"sourceKind"`
	CreatedAt   time.Time `json:"createdAt"`
	UpdatedAt   time.Time `json:"updatedAt"`
}

func PreviewText(input string, maxRunes int) (string, bool) {
	input = strings.TrimSpace(input)

	if maxRunes <= 0 {
		return "", input != ""
	}

	if utf8.RuneCountInString(input) <= maxRunes {
		return input, false
	}

	runes := []rune(input)

	return strings.TrimSpace(string(runes[:maxRunes])), true
}
