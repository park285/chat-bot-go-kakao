package sessioncmd

import (
	"context"
	"fmt"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type Controller struct {
	Deps Deps
}

type Deps struct {
	// Catalog는 필수다. 모든 질문·그림 답변이 관리형 세션 ID를 갖는 근거이며 bot.NewService가 nil을 거절한다.
	Catalog            Catalog
	MetadataRepo       MetadataRepo
	ReplyOutbox        SessionReplyDeletionCoordinator
	Sessions           SessionStore
	Logger             *slog.Logger
	Messages           *messageprovider.Provider
	SessionMaxCount    int
	SessionMaxListSize int
	SessionMaxPinned   int
	Runtime            Runtime
}

// CommandLockTimeout은 세션 명령과 채팅 관리 대상 변경이 함께 잡는 Ask·Image 잠금의 만료 시간이다.
// Session·Draw 잠금은 acquire가 만료 없이 release까지 유지한다.
const CommandLockTimeout = 30 * time.Second

type Runtime interface {
	types.PolicyReplier
	AcquireUserLock(ctx context.Context, meta *types.MessageContext, scope types.LockScope, ttl time.Duration) (func(), bool)
	ResolveActiveSessionUnderLock(ctx context.Context, meta *types.MessageContext) bool
	// AcquireTargetLock은 관리 대상 변경 잠금을 얻는다. 점유는 ErrSessionTargetBusy를 감싸고, 키 해석·backend 오류는
	// 그 원인을 감싸 돌려줘야 호출자가 정상 경쟁과 장애를 구분한다.
	AcquireTargetLock(ctx context.Context, meta *types.MessageContext, scope types.LockScope) (func(), error)
}

//nolint:interfacebloat // 세션 카탈로그의 CRUD + 고정 해제 기능은 모두 필수적이다.
type Catalog interface {
	CreateSession(ctx context.Context, roomID, userID, sessionID string) (session.SessionRef, error)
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
}

type SessionStore interface {
	Reset(ctx context.Context, sessionID string) error
}

type SessionReplyDeletionCoordinator interface {
	CheckSessionReplyAllowed(ctx context.Context, sessionID string) error
	PrepareSessionDeletion(ctx context.Context, sessionID string) error
	CommitSessionDeletion(ctx context.Context, sessionID string) error
	AbortSessionDeletion(ctx context.Context, sessionID string) error
}

func (s Controller) checkSessionPublicationAllowed(ctx context.Context, sessionID string) error {
	if s.Deps.ReplyOutbox == nil {
		return nil
	}

	if err := s.Deps.ReplyOutbox.CheckSessionReplyAllowed(ctx, sessionID); err != nil {
		return fmt.Errorf("check session publication: %w", err)
	}

	return nil
}
