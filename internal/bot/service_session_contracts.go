package bot

import (
	"context"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

// sessionCatalog는 세션 인덱스와 활성 포인터를 관리한다.
//
//nolint:interfacebloat // 세션 카탈로그는 현재 기능 경계를 그대로 반영한다.
type sessionCatalog interface {
	CreateSession(ctx context.Context, roomID, userID, threadID string) (session.SessionRef, error)
	DeleteSession(ctx context.Context, roomID, userID, sessionID string) error
	ListSessions(ctx context.Context, roomID, userID string, limit int) ([]session.SessionRef, error)
	GetActiveSession(ctx context.Context, roomID, userID string) (string, error)
	SetActiveSession(ctx context.Context, roomID, userID, sessionID string) error
	PinSession(ctx context.Context, sessionID string) error
	UnpinSession(ctx context.Context, sessionID string) error
}

// sessionMetadataRepo는 세션 메타데이터를 조회한다.
//
//nolint:interfacebloat // 세션 메타데이터 저장소는 현재 기능 경계를 그대로 반영한다.
type sessionMetadataRepo interface {
	GetBySessionIDs(ctx context.Context, sessionIDs []string) ([]session.SessionMetadata, error)
	ResolveThread(ctx context.Context, roomID, userID, threadID string) (session.ThreadResolution, error)
	BindThread(ctx context.Context, binding session.ThreadBinding) (bool, error)
	DeleteThreadBinding(ctx context.Context, binding session.ThreadBinding) error
	GetBySeq(ctx context.Context, roomID, userID string, seq int) (*session.SessionMetadata, error)
	Upsert(ctx context.Context, meta *session.SessionMetadata) error
	Delete(ctx context.Context, sessionID string) error
	SetPinned(ctx context.Context, sessionID string, pinned bool) error
	CountPinned(ctx context.Context, roomID, userID string) (int, error)
	NextSeq(ctx context.Context, roomID, userID string) (int, error)
	ResetTurnCount(ctx context.Context, sessionID string) error
	IncrementTurnCount(ctx context.Context, sessionID, preview string) error
	UpdateSummary(ctx context.Context, sessionID, summary string) error
	UpdateModel(ctx context.Context, sessionID, model string) error
	UpdateTemperature(ctx context.Context, sessionID string, temperature *float64) error
}

type messageContext = bottypes.MessageContext
