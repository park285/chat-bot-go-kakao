package memtypes

import "time"

type Role string

const (
	RoleUser      Role = "user"
	RoleAssistant Role = "assistant"
	RoleTool      Role = "tool"
)

type Turn struct {
	TurnID          int64     `json:"turn_id"`
	ExchangeID      int64     `json:"exchange_id"`
	Role            Role      `json:"role"`
	Content         string    `json:"content"`
	CreatedAt       time.Time `json:"created_at"`
	ReplayTokensEst int       `json:"replay_tokens_est"`
}

type RecentMeta struct {
	TurnSeq                      int64     `json:"turn_seq"`
	ExchangeSeq                  int64     `json:"exchange_seq"`
	RecentTurnsExact             int       `json:"recent_turns_exact"`
	RecentExchangesExact         int       `json:"recent_exchanges_exact"`
	RecentReplayTokensEst        int       `json:"recent_replay_tokens_est"`
	LastRequestInputTokens       int       `json:"last_request_input_tokens_actual"`
	LastRequestOutputTokens      int       `json:"last_request_output_tokens_actual"`
	LastRequestCachedInputTokens int       `json:"last_request_cached_input_tokens"`
	LastModel                    string    `json:"last_model"`
	OverflowFlag                 bool      `json:"overflow_flag"`
	UpdatedAt                    time.Time `json:"updated_at"`
}

type CanonicalState struct {
	SchemaVersion int            `json:"schema_version"`
	SessionGoal   *GoalField     `json:"session_goal,omitempty"`
	Facts         []Item         `json:"facts"`
	Constraints   []Item         `json:"constraints"`
	Decisions     []DecisionItem `json:"decisions"`
	OpenItems     []OpenItem     `json:"open_items"`
	Artifacts     []ArtifactItem `json:"artifacts"`
}

type GoalField struct {
	Text            string  `json:"text"`
	Priority        string  `json:"priority"`
	UpdatedTurnID   int64   `json:"updated_turn_id"`
	EvidenceTurnIDs []int64 `json:"evidence_turn_ids"`
}

type Item struct {
	ID                string  `json:"id"`
	Text              string  `json:"text"`
	Status            string  `json:"status"`
	Priority          string  `json:"priority"`
	LastTouchedTurnID int64   `json:"last_touched_turn_id"`
	EvidenceTurnIDs   []int64 `json:"evidence_turn_ids"`
}

type DecisionItem struct {
	Item

	Topic    string `json:"topic"`
	Decision string `json:"decision"`
}

type OpenItem struct {
	Item

	Owner string `json:"owner"`
}

type ArtifactItem struct {
	Item

	Name  string `json:"name"`
	Kind  string `json:"kind"`
	Value string `json:"value"`
}

type StateMeta struct {
	SchemaVersion           int       `json:"schema_version"`
	SummaryVersion          int64     `json:"summary_version"`
	SegmentSeq              int64     `json:"segment_seq"`
	LastCompactedTurnID     int64     `json:"last_compacted_turn_id"`
	LastCompactedExchangeID int64     `json:"last_compacted_exchange_id"`
	StateHash               string    `json:"state_hash"`
	MergeVersion            int       `json:"merge_version"`
	RendererVersion         int       `json:"renderer_version"`
	MigrationState          string    `json:"migration_state"`
	UpdatedAt               time.Time `json:"updated_at"`
}

type Snapshot struct {
	SID        string
	State      CanonicalState
	StateMeta  StateMeta
	Recent     []Turn
	RecentMeta RecentMeta
	Brief      string
}

type RequestUsage struct {
	InputTokens     int
	OutputTokens    int
	TotalTokens     int
	CachedInput     int
	ReasoningOutput int
}
