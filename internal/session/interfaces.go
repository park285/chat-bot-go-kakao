package session

import "time"

type ThreadBinding struct {
	RoomID    string
	UserID    string
	ThreadID  string
	SessionID string
}

type ThreadResolutionSource string

const (
	ThreadResolutionExactMetadata  ThreadResolutionSource = "exact_metadata"
	ThreadResolutionDurableBinding ThreadResolutionSource = "durable_binding"
	ThreadResolutionImplicitReply  ThreadResolutionSource = "implicit_reply"
)

func (source ThreadResolutionSource) Valid() bool {
	switch source {
	case ThreadResolutionExactMetadata, ThreadResolutionDurableBinding, ThreadResolutionImplicitReply:
		return true
	default:
		return false
	}
}

type ThreadResolution struct {
	Metadata SessionMetadata
	Source   ThreadResolutionSource
}

type TurnCountApplyResult struct {
	SessionFound bool
	Applied      bool
}

type SessionMetadata struct {
	SessionID string    `json:"session_id"`
	RoomID    string    `json:"room_id"`
	UserID    string    `json:"user_id"`
	ThreadID  string    `json:"thread_id"`
	Seq       int       `json:"seq"`
	Preview   string    `json:"preview"`
	TurnCount int       `json:"turn_count"`
	Pinned    bool      `json:"pinned"`
	CreatedAt time.Time `json:"created_at"`
	UpdatedAt time.Time `json:"updated_at"`
}
