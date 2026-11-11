package session

import "time"

// ThreadBinding은 사용자가 명시적으로 불러온 세션을 현재 reply thread에 불변으로 연결한다.
type ThreadBinding struct {
	RoomID    string
	UserID    string
	ThreadID  string
	SessionID string
}

// ThreadResolutionSource는 thread가 어느 영속 경로에서 해석됐는지 나타낸다.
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

// ThreadResolution은 해석된 metadata와 선택된 영속 경로를 함께 반환한다.
type ThreadResolution struct {
	Metadata SessionMetadata
	Source   ThreadResolutionSource
}

// TurnCountApplyResult는 canonical message 단위 turn_count 반영 결과를 구분한다.
type TurnCountApplyResult struct {
	SessionFound bool
	Applied      bool
}

// SessionMetadata는 PostgreSQL에 영속되는 세션 메타데이터를 나타낸다.
type SessionMetadata struct {
	SessionID string    `json:"session_id"`
	RoomID    string    `json:"room_id"`
	UserID    string    `json:"user_id"`
	ThreadID  string    `json:"thread_id"`  // 생성 시점의 origin thread
	Seq       int       `json:"seq"`        // per-(room,user) 단조증가 정수
	Preview   string    `json:"preview"`    // 첫 user 메시지 40자
	TurnCount int       `json:"turn_count"` // 대화 쌍 수
	Pinned    bool      `json:"pinned"`     // 핀 여부
	CreatedAt time.Time `json:"created_at"`
	UpdatedAt time.Time `json:"updated_at"`
}
