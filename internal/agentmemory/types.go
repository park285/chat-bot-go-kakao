package agentmemory

import (
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
)

type Scope struct {
	RoomID   string
	UserID   string
	ThreadID string
}

func (s Scope) Key() string {
	if userID := strings.TrimSpace(s.UserID); userID != "" {
		return "user::" + userID
	}

	if roomID := strings.TrimSpace(s.RoomID); roomID != "" {
		return "room::" + roomID
	}

	return ""
}

type Record struct {
	ID         string
	ScopeKey   string
	RoomID     string
	UserID     string
	ThreadID   string
	Title      string
	Summary    string
	Body       string
	Tags       []string
	Importance float64
	SourceKind string
	Score      float64
	CreatedAt  time.Time
	UpdatedAt  time.Time
}

func (r Record) ToMemcaptureRecord() memcapture.Record {
	return memcapture.Record{
		ID:         r.ID,
		Title:      r.Title,
		Summary:    r.Summary,
		Body:       r.Body,
		Tags:       cloneTags(r.Tags),
		Importance: r.Importance,
		CreatedAt:  r.CreatedAt,
		UpdatedAt:  r.UpdatedAt,
	}
}

func FromMemcaptureRecord(scope Scope, sourceKind string, record memcapture.Record) Record {
	return Record{
		ID:         record.ID,
		ScopeKey:   scope.Key(),
		RoomID:     strings.TrimSpace(scope.RoomID),
		UserID:     strings.TrimSpace(scope.UserID),
		ThreadID:   strings.TrimSpace(scope.ThreadID),
		Title:      record.Title,
		Summary:    record.Summary,
		Body:       record.Body,
		Tags:       cloneTags(record.Tags),
		Importance: record.Importance,
		SourceKind: strings.TrimSpace(sourceKind),
		CreatedAt:  record.CreatedAt,
		UpdatedAt:  record.UpdatedAt,
	}
}

func cloneTags(tags []string) []string {
	if len(tags) == 0 {
		return nil
	}

	out := make([]string, len(tags))
	copy(out, tags)

	return out
}
