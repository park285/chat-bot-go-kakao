package memorytransport

import "time"

type ContextRequest struct {
	RoomID           string `json:"roomId"`
	ThreadID         string `json:"threadId,omitempty"`
	UserID           string `json:"userId"`
	Query            string `json:"query"`
	IncludeKnowledge bool   `json:"includeKnowledge"`
}

type SearchHit struct {
	ID    string  `json:"id"`
	Score float64 `json:"score"`
}

type Record struct {
	ID         string    `json:"id"`
	Title      string    `json:"title"`
	Summary    string    `json:"summary"`
	Body       string    `json:"body,omitempty"`
	Importance float64   `json:"importance"`
	CreatedAt  time.Time `json:"createdAt"`
	UpdatedAt  time.Time `json:"updatedAt"`
}

type SearchBlock struct {
	Hits    []SearchHit `json:"hits,omitempty"`
	Records []Record    `json:"records,omitempty"`
}

type ContextResponse struct {
	Personal  SearchBlock `json:"personal"`
	Knowledge SearchBlock `json:"knowledge"`
}
