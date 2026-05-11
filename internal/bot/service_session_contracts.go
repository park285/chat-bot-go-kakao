package bot

import (
	"context"
	"strings"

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
	MigrateLegacySession(ctx context.Context, roomID, threadID, userID string) (session.SessionRef, error)
	PinSession(ctx context.Context, sessionID string) error
	UnpinSession(ctx context.Context, sessionID string) error
}

// sessionMetadataRepo는 세션 메타데이터를 조회한다.
//
//nolint:interfacebloat // 세션 메타데이터 저장소는 현재 기능 경계를 그대로 반영한다.
type sessionMetadataRepo interface {
	GetBySessionIDs(ctx context.Context, sessionIDs []string) ([]session.SessionMetadata, error)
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

type messageContext struct {
	roomID             string
	threadID           string   // Iris reply용 실제 webhook thread
	activeSessionID    string   // 세션 연산용 session_id (resolveActiveSession 결과)
	activeThreadID     string   // 세션의 origin thread (메모리 연속성)
	sessionModel       string   // 세션별 모델 오버라이드 (빈 = 기본값)
	sessionTemperature *float64 // 세션별 temperature 오버라이드 (nil = 기본값)
	threadScope        int
	observedThreadID   string
	chatLogID          string
	roomType           string
	roomLinkID         string
	userID             string
	senderName         string
	mentions           []IncomingMentionTarget
	memoryEnabled      bool
}

type sessionStoreKeys struct {
	roomID   string
	threadID string
	userID   string
}

func (m *messageContext) sessionKeyArgs() sessionStoreKeys {
	if m.activeSessionID != "" {
		return sessionStoreKeys{roomID: m.activeSessionID}
	}

	return sessionStoreKeys{
		roomID:   m.roomID,
		threadID: m.sessionThreadKey(),
		userID:   m.userID,
	}
}

// captureThreadID는 메모리 캡처에 사용할 thread ID를 반환한다.
// 세션의 origin thread (activeThreadID)가 있으면 사용, 없으면 webhook thread를 사용한다.
func (m *messageContext) captureThreadID() string {
	if m.activeThreadID != "" {
		return m.activeThreadID
	}

	return m.sessionThreadKey()
}

func (m *messageContext) sessionThreadKey() string {
	if m == nil {
		return ""
	}

	return strings.TrimSpace(m.threadID)
}
