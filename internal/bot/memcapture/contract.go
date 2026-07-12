package memcapture

import "time"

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
