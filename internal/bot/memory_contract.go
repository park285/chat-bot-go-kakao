package bot

import "time"

type MemoryHit struct {
	ID    string
	Score float64
}

type MemoryRecord struct {
	ID         string
	Title      string
	Summary    string
	Body       string
	Importance float64
	CreatedAt  time.Time
	UpdatedAt  time.Time
}

type MemoryContext struct {
	PersonalHits    []MemoryHit
	PersonalRecords []MemoryRecord
	KnowledgeHits   []MemoryHit
	Knowledge       []MemoryRecord
}

type MemoryCaptureRequest struct {
	RoomID   string
	UserID   string
	ThreadID string
	Prompt   string
	Answer   string
	When     time.Time
}
