package sessioncmd

import (
	"context"
	"log/slog"
	"time"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type Controller struct {
	Deps Deps
}

type Deps struct {
	Catalog               Catalog
	MetadataRepo          MetadataRepo
	ReplyOutbox           SessionReplyDeletionCoordinator
	Sessions              SessionStore
	Memory                MemoryContextClient
	Logger                *slog.Logger
	Messages              *messageprovider.Provider
	SessionMaxCount       int
	SessionMaxListSize    int
	SessionMaxPinned      int
	DefaultChatModel      string
	SessionTemperatureMin float64
	SessionTemperatureMax float64
	LongTermMemoryEnabled bool
	Runtime               Runtime
}

type Runtime interface {
	SendSessionReply(ctx context.Context, meta *messageContext, message, failureLog string) bool
	AcquireSessionUserLock(ctx context.Context, meta *messageContext, scope UserLockScope, ttl time.Duration) (func(), bool)
	ResolveActiveSessionUnderLock(ctx context.Context, meta *messageContext) bool
	AcquireAskLockForMutation(ctx context.Context, meta *messageContext) func()
}

type UserLockScope string

const (
	UserLockScopeAsk     UserLockScope = "ask"
	UserLockScopeImage   UserLockScope = "image"
	UserLockScopeSession UserLockScope = "session"
)

//nolint:interfacebloat // 세션 카탈로그의 CRUD + 고정 해제 기능은 모두 필수적이다.
type Catalog interface {
	CreateSession(ctx context.Context, roomID, userID, threadID string) (session.SessionRef, error)
	DeleteSession(ctx context.Context, roomID, userID, sessionID string) error
	ListSessions(ctx context.Context, roomID, userID string, limit int) ([]session.SessionRef, error)
	GetActiveSession(ctx context.Context, roomID, userID string) (string, error)
	SetActiveSession(ctx context.Context, roomID, userID, sessionID string) error
	PinSession(ctx context.Context, sessionID string) error
	UnpinSession(ctx context.Context, sessionID string) error
}

//nolint:interfacebloat // 세션 명령은 메타데이터 저장소의 현재 기능 경계를 그대로 사용한다.
type MetadataRepo interface {
	GetBySessionIDs(ctx context.Context, sessionIDs []string) ([]session.SessionMetadata, error)
	GetBySeq(ctx context.Context, roomID, userID string, seq int) (*session.SessionMetadata, error)
	Upsert(ctx context.Context, meta *session.SessionMetadata) error
	Delete(ctx context.Context, sessionID string) error
	SetPinned(ctx context.Context, sessionID string, pinned bool) error
	CountPinned(ctx context.Context, roomID, userID string) (int, error)
	NextSeq(ctx context.Context, roomID, userID string) (int, error)
	ResetTurnCount(ctx context.Context, sessionID string) error
}

type SessionStore interface {
	Reset(ctx context.Context, roomID, threadID, userID string) error
}

type SessionReplyDeletionCoordinator interface {
	PrepareSessionDeletion(ctx context.Context, sessionID string) error
	CommitSessionDeletion(ctx context.Context, sessionID string) error
	AbortSessionDeletion(ctx context.Context, sessionID string) error
}

type MemoryContextClient interface {
	ResetMemory(ctx context.Context, roomID, userID string) error
	GetChatSettings(ctx context.Context, userID string) (bottypes.UserChatSettings, error)
	SetChatSettings(ctx context.Context, userID string, patch bottypes.UserChatSettingsPatch) (bottypes.UserChatSettings, error)
}

type messageContext = bottypes.MessageContext

type sessionStoreKeys = bottypes.SessionStoreKeys

type UserChatSettings = bottypes.UserChatSettings

type UserChatSettingsPatch = bottypes.UserChatSettingsPatch
