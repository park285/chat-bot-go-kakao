//nolint:interfacebloat // 세션 계약은 런타임 기능 경계를 그대로 반영한다.
package session

import (
	"context"
	"time"
)

// Catalog는 유저별 세션 인덱스(Valkey ZSET)와 활성 세션 포인터를 관리한다.
type Catalog interface {
	CreateSession(ctx context.Context, roomID, userID, threadID string) (SessionRef, error)
	DeleteSession(ctx context.Context, roomID, userID, sessionID string) error
	ListSessions(ctx context.Context, roomID, userID string, limit int) ([]SessionRef, error)
	GetActiveSession(ctx context.Context, roomID, userID string) (string, error)
	SetActiveSession(ctx context.Context, roomID, userID, sessionID string) error
	ClearActiveSession(ctx context.Context, roomID, userID string) error
}

// Pinner는 세션의 핀(고정) 상태를 관리한다.
type Pinner interface {
	Pin(ctx context.Context, sessionID string) error
	Unpin(ctx context.Context, sessionID string, ttl time.Duration) error
}

// MetadataRepo는 PostgreSQL 세션 메타데이터 CRUD를 담당한다.
type MetadataRepo interface {
	Upsert(ctx context.Context, meta *SessionMetadata) error
	GetBySessionIDs(ctx context.Context, sessionIDs []string) ([]SessionMetadata, error)
	ResolveThread(ctx context.Context, roomID, userID, threadID string) (ThreadResolution, error)
	BindThread(ctx context.Context, binding ThreadBinding) (bool, error)
	DeleteThreadBinding(ctx context.Context, binding ThreadBinding) error
	GetBySeq(ctx context.Context, roomID, userID string, seq int) (*SessionMetadata, error)
	Delete(ctx context.Context, sessionID string) error
	SetPinned(ctx context.Context, sessionID string, pinned bool) error
	NextSeq(ctx context.Context, roomID, userID string) (int, error)
	UpdateModel(ctx context.Context, sessionID, model string) error
	UpdateTemperature(ctx context.Context, sessionID string, temperature *float64) error
	CountPinned(ctx context.Context, roomID, userID string) (int, error)
	ResetTurnCount(ctx context.Context, sessionID string) error
	IncrementTurnCount(ctx context.Context, sessionID, preview string) error
	IncrementTurnCountOnce(ctx context.Context, sessionID, canonicalMessageID, preview string) (TurnCountApplyResult, error)
	UpdateSummary(ctx context.Context, sessionID, summary string) error
}

// ThreadBinding은 관찰된 reply thread를 managed session에 불변으로 연결한다.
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
)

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
	SessionID   string    `json:"session_id"`
	RoomID      string    `json:"room_id"`
	UserID      string    `json:"user_id"`
	ThreadID    string    `json:"thread_id"`   // 생성 시점의 origin thread
	Seq         int       `json:"seq"`         // per-(room,user) 단조증가 정수
	Preview     string    `json:"preview"`     // 첫 user 메시지 40자
	Summary     string    `json:"summary"`     // 압축 요약 영속 사본
	TurnCount   int       `json:"turn_count"`  // 대화 쌍 수
	Pinned      bool      `json:"pinned"`      // 핀 여부
	Model       string    `json:"model"`       // 세션별 모델 (빈 = 기본값)
	Temperature *float64  `json:"temperature"` // 세션별 temperature (nil = 기본값)
	CreatedAt   time.Time `json:"created_at"`
	UpdatedAt   time.Time `json:"updated_at"`
}
