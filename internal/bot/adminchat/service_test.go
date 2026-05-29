package adminchat

import (
	"context"
	"errors"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

// --- 테스트 stub ---

type stubAuditLogger struct {
	appendCalls []audit.AuditEntry
	appendErr   error
	listPage    audit.AuditListPage
	listErr     error
}

func (s *stubAuditLogger) Append(_ context.Context, entry *audit.AuditEntry) error {
	if entry != nil {
		s.appendCalls = append(s.appendCalls, *entry)
	}

	return s.appendErr
}

func (s *stubAuditLogger) List(_ context.Context, _ audit.AuditListOptions) (audit.AuditListPage, error) {
	return s.listPage, s.listErr
}

type stubMemoryManager struct {
	listResult MemoryListResult
	listErr    error
	deleteErr  error
	migrateRes MemoryMigrationResult
	migrateErr error
	dlqItems   []DLQItem
	dlqErr     error
	requeueErr error

	deletedID    string
	requeuedID   string
	migrateCalls int
}

func (s *stubMemoryManager) ListMemories(_ context.Context, _, _, _ string, _ int) (MemoryListResult, error) {
	return s.listResult, s.listErr
}

func (s *stubMemoryManager) DeleteMemory(_ context.Context, _, id string) error {
	s.deletedID = id
	return s.deleteErr
}

func (s *stubMemoryManager) MigrateMemoryScope(_ context.Context, _, _, _ string) (MemoryMigrationResult, error) {
	s.migrateCalls++
	return s.migrateRes, s.migrateErr
}

func (s *stubMemoryManager) ListCaptureDLQ(_ context.Context, _ string, _ int) ([]DLQItem, error) {
	return s.dlqItems, s.dlqErr
}

func (s *stubMemoryManager) RequeueCaptureDLQ(_ context.Context, _, id string) error {
	s.requeuedID = id
	return s.requeueErr
}

type stubSessionStore struct {
	loadSession session.Session
	loadErr     error
	resetErr    error
	resetCalls  int
}

func (s *stubSessionStore) Load(_ context.Context, _, _, _ string) (session.Session, error) {
	return s.loadSession, s.loadErr
}

func (s *stubSessionStore) Reset(_ context.Context, _, _, _ string) error {
	s.resetCalls++
	return s.resetErr
}

// --- 헬퍼 ---

type replyCapture struct {
	messages []string
}

func (r *replyCapture) sendReply(_ context.Context, _ *MessageMeta, message string, _ ReplyPolicy) bool {
	r.messages = append(r.messages, message)
	return true
}

func newTestChat(roomIDs []string, users []string, roleOverrides map[string]string) *Chat {
	return NewChat(&Options{
		RoomIDs:    roomIDs,
		Authorizer: testAuthorizer(users, roleOverrides),
	})
}

func newTestController(chat *Chat, sessions SessionStore, memory MemoryManager, auditLog AuditLogger, reply *replyCapture) Controller {
	c := chat
	if c != nil {
		c.audit = auditLog
		c.memory = memory
	}

	return NewController(Dependencies{
		Chat:                c,
		Sessions:            sessions,
		SendReplyWithPolicy: reply.sendReply,
	})
}

// --- HandleAdminCommand 진입 게이트 ---

func TestHandleAdminCommand_NilCommand_SendsInvalidMessage(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"u1"}, nil),
		&stubSessionStore{}, nil, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "u1"}, nil)

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "bot.admin.errors.invalid")
}

func TestHandleAdminCommand_DisabledChat_NoReply(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	// nil authorizer → Enabled() == false
	chat := NewChat(&Options{RoomIDs: []string{"room-1"}})
	ctrl := NewController(Dependencies{
		Chat:                chat,
		SendReplyWithPolicy: reply.sendReply,
	})

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "u1"}, &parse.AdminCommand{Action: parse.AdminActionStatus})
	assert.Empty(t, reply.messages)
}

func TestHandleAdminCommand_DisallowedRoom_NoReply(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"u1"}, nil),
		&stubSessionStore{}, nil, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-other", UserID: "u1"}, &parse.AdminCommand{Action: parse.AdminActionStatus})
	assert.Empty(t, reply.messages)
}

func TestHandleAdminCommand_UnauthorizedUser_NoReply(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"u1"}, nil),
		&stubSessionStore{}, nil, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "stranger"}, &parse.AdminCommand{Action: parse.AdminActionStatus})
	assert.Empty(t, reply.messages)
}

func TestHandleAdminCommand_UnknownAction_SendsUsage(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"u1"}, nil),
		&stubSessionStore{}, nil, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "u1"}, &parse.AdminCommand{Action: "bogus"})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "bot.admin.usage")
}

// --- 상태 ---

func TestHandleAdminCommand_Status_NoDependencyStatus(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"u1"}, nil),
		&stubSessionStore{}, nil, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "u1"}, &parse.AdminCommand{Action: parse.AdminActionStatus})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "bot.admin.errors.unavailable")
}

func TestHandleAdminCommand_Status_WithDeps(t *testing.T) {
	t.Parallel()

	chat := newTestChat([]string{"room-1"}, []string{"u1"}, nil)
	chat.dependencyStatus = func(_ context.Context) (admin.DependencyStatus, []string) {
		return admin.DependencyStatus{Valkey: true, Iris: true}, nil
	}

	reply := &replyCapture{}
	ctrl := NewController(Dependencies{
		Chat:                chat,
		SendReplyWithPolicy: reply.sendReply,
	})

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "u1"}, &parse.AdminCommand{Action: parse.AdminActionStatus})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "관리자 상태: ready")
}

// --- 감사 ---

func TestHandleAdminCommand_Audit_Success(t *testing.T) {
	t.Parallel()

	auditLog := &stubAuditLogger{
		listPage: audit.AuditListPage{
			Items:      []audit.AuditEntry{{Action: "session_reset", AdminUserID: "u1"}},
			TotalCount: 1,
		},
	}

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"u1"}, nil),
		&stubSessionStore{}, nil, auditLog, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "u1"}, &parse.AdminCommand{
		Action:  parse.AdminActionAudit,
		Options: map[string]string{"limit": "5"},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "관리자 감사")
}

func TestHandleAdminCommand_Audit_InvalidLimit(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"u1"}, nil),
		&stubSessionStore{}, nil, &stubAuditLogger{}, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "u1"}, &parse.AdminCommand{
		Action:  parse.AdminActionAudit,
		Options: map[string]string{"limit": "-1"},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "limit")
}

func TestHandleAdminCommand_Audit_ListError(t *testing.T) {
	t.Parallel()

	auditLog := &stubAuditLogger{listErr: errors.New("valkey down")}

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"u1"}, nil),
		&stubSessionStore{}, nil, auditLog, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "u1"}, &parse.AdminCommand{
		Action:  parse.AdminActionAudit,
		Options: map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "감사 로그 조회 실패")
}

// --- 세션 ---

func TestHandleAdminCommand_Session_MissingRoomID(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"u1"}, nil),
		&stubSessionStore{}, nil, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "u1"}, &parse.AdminCommand{
		Action:  parse.AdminActionSession,
		Options: map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "roomId is required")
}

func TestHandleAdminCommand_Session_Success(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"u1"}, nil),
		&stubSessionStore{loadSession: session.Session{Turns: nil}},
		nil, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "u1"}, &parse.AdminCommand{
		Action:      parse.AdminActionSession,
		Positionals: []string{"target-room"},
		Options:     map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "세션 조회")
}

// --- 세션리셋 ---

func TestHandleAdminCommand_SessionReset_ViewerDenied(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"v1"}, map[string]string{"v1": "viewer"}),
		&stubSessionStore{}, nil, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "v1"}, &parse.AdminCommand{
		Action:      parse.AdminActionSessionReset,
		Positionals: []string{"target-room"},
		Options:     map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "forbidden")
}

func TestHandleAdminCommand_SessionReset_Success(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{}
	auditLog := &stubAuditLogger{}
	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"op1"}, map[string]string{"op1": "operator"}),
		sessions, nil, auditLog, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "op1"}, &parse.AdminCommand{
		Action:      parse.AdminActionSessionReset,
		Positionals: []string{"target-room", "t1", "u2"},
		Options:     map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "세션 리셋 완료")
	assert.Equal(t, 1, sessions.resetCalls)
	require.Len(t, auditLog.appendCalls, 1)
	assert.Equal(t, "session_reset", auditLog.appendCalls[0].Action)
}

func TestHandleAdminCommand_SessionReset_MissingRoomID(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"op1"}, map[string]string{"op1": "operator"}),
		&stubSessionStore{}, nil, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "op1"}, &parse.AdminCommand{
		Action:  parse.AdminActionSessionReset,
		Options: map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "roomId is required")
}
