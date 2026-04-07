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
	Tags       []string
	Importance float64
	CreatedAt  time.Time
	UpdatedAt  time.Time
}

type MemoryContext struct {
	PersonalHits    []MemoryHit
	PersonalRecords []MemoryRecord
}

type MemoryCaptureRequest struct {
	CaptureID   string
	RoomID      string
	UserID      string
	ThreadID    string
	Prompt      string
	Answer      string
	ModelAnswer string
	Model       string
	When        time.Time
}
