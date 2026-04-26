package admin

import (
	"strings"
	"time"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/memory"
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

func SanitizeMemoryRecords(records []memory.Record) []MemoryPreview {
	if len(records) == 0 {
		return nil
	}

	items := make([]MemoryPreview, 0, len(records))
	for i := range records {
		record := &records[i]
		bodyPreview, _ := PreviewText(record.Body, 160)

		items = append(items, MemoryPreview{
			ID:          record.ID,
			ScopeKey:    record.ScopeKey,
			RoomID:      record.RoomID,
			UserID:      record.UserID,
			ThreadID:    record.ThreadID,
			Title:       record.Title,
			Summary:     record.Summary,
			BodyPreview: bodyPreview,
			BodyLength:  utf8.RuneCountInString(record.Body),
			Tags:        append([]string(nil), record.Tags...),
			Importance:  record.Importance,
			SourceKind:  record.SourceKind,
			CreatedAt:   record.CreatedAt,
			UpdatedAt:   record.UpdatedAt,
		})
	}

	return items
}
