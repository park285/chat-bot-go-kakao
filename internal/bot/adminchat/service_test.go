package adminchat

import (
	"context"
	"errors"
	"fmt"
	"strings"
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

	deletedID   string
	requeuedID  string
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

// --- 메모리 ---

func TestHandleAdminCommand_Memory_MissingScope(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"u1"}, nil),
		&stubSessionStore{}, &stubMemoryManager{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "u1"}, &parse.AdminCommand{
		Action:  parse.AdminActionMemory,
		Options: map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "roomId or userId is required")
}

func TestHandleAdminCommand_Memory_ListSuccess(t *testing.T) {
	t.Parallel()

	mem := &stubMemoryManager{
		listResult: MemoryListResult{
			ScopeKey: "room:r1",
			Items: []MemoryItem{
				{ID: "m1", Title: "title1", Summary: "sum1", Importance: 0.8},
			},
		},
	}
	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"u1"}, nil),
		&stubSessionStore{}, mem, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "u1"}, &parse.AdminCommand{
		Action:  parse.AdminActionMemory,
		Options: map[string]string{"roomId": "r1"},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "관리자 메모리")
	assert.Contains(t, reply.messages[0], "m1")
}

// --- 메모리삭제 ---

func TestHandleAdminCommand_MemoryDelete_ViewerDenied(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"v1"}, map[string]string{"v1": "viewer"}),
		&stubSessionStore{}, &stubMemoryManager{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "v1"}, &parse.AdminCommand{
		Action:      parse.AdminActionMemoryDelete,
		Positionals: []string{"m1"},
		Options:     map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "forbidden")
}

func TestHandleAdminCommand_MemoryDelete_Success(t *testing.T) {
	t.Parallel()

	mem := &stubMemoryManager{}
	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"op1"}, map[string]string{"op1": "operator"}),
		&stubSessionStore{}, mem, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "op1"}, &parse.AdminCommand{
		Action:      parse.AdminActionMemoryDelete,
		Positionals: []string{"mem-123"},
		Options:     map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "메모리 삭제 완료")
	assert.Equal(t, "mem-123", mem.deletedID)
}

func TestHandleAdminCommand_MemoryDelete_MissingID(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"op1"}, map[string]string{"op1": "operator"}),
		&stubSessionStore{}, &stubMemoryManager{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "op1"}, &parse.AdminCommand{
		Action:  parse.AdminActionMemoryDelete,
		Options: map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "id is required")
}

// --- 메모리이관 ---

func TestHandleAdminCommand_MemoryMigrate_ViewerDenied(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"v1"}, map[string]string{"v1": "viewer"}),
		&stubSessionStore{}, &stubMemoryManager{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "v1"}, &parse.AdminCommand{
		Action:      parse.AdminActionMemoryMigrate,
		Positionals: []string{"r1", "u2"},
		Options:     map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "forbidden")
}

func TestHandleAdminCommand_MemoryMigrate_OperatorDenied(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"op1"}, map[string]string{"op1": "operator"}),
		&stubSessionStore{}, &stubMemoryManager{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "op1"}, &parse.AdminCommand{
		Action:      parse.AdminActionMemoryMigrate,
		Positionals: []string{"r1", "u2"},
		Options:     map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "forbidden")
}

func TestHandleAdminCommand_MemoryMigrate_AdminSuccess(t *testing.T) {
	t.Parallel()

	mem := &stubMemoryManager{
		migrateRes: MemoryMigrationResult{FromScope: "room:old", ToScope: "user:new", Processed: 5, Deleted: 3},
	}
	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"admin1"}, nil),
		&stubSessionStore{}, mem, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "admin1"}, &parse.AdminCommand{
		Action:      parse.AdminActionMemoryMigrate,
		Positionals: []string{"r1", "u2"},
		Options:     map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "메모리 이관 완료")
	assert.Equal(t, 1, mem.migrateCalls)
}

func TestHandleAdminCommand_MemoryMigrate_MissingArgs(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"admin1"}, nil),
		&stubSessionStore{}, &stubMemoryManager{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "admin1"}, &parse.AdminCommand{
		Action:      parse.AdminActionMemoryMigrate,
		Positionals: []string{"r1"},
		Options:     map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "roomId and userId are required")
}

// --- DLQ ---

func TestHandleAdminCommand_DLQ_ViewerDenied(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"v1"}, map[string]string{"v1": "viewer"}),
		&stubSessionStore{}, &stubMemoryManager{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "v1"}, &parse.AdminCommand{
		Action:  parse.AdminActionDLQ,
		Options: map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "forbidden")
}

func TestHandleAdminCommand_DLQ_ListSuccess(t *testing.T) {
	t.Parallel()

	mem := &stubMemoryManager{
		dlqItems: []DLQItem{{ID: "dlq-1", RoomID: "r1", UserID: "u1", Attempts: 2, LastError: "timeout", PromptPreview: "hello"}},
	}
	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"op1"}, map[string]string{"op1": "operator"}),
		&stubSessionStore{}, mem, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "op1"}, &parse.AdminCommand{
		Action:  parse.AdminActionDLQ,
		Options: map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "DLQ 조회")
	assert.Contains(t, reply.messages[0], "dlq-1")
}

// --- DLQ 재시도 ---

func TestHandleAdminCommand_DLQRequeue_Success(t *testing.T) {
	t.Parallel()

	mem := &stubMemoryManager{}
	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"op1"}, map[string]string{"op1": "operator"}),
		&stubSessionStore{}, mem, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "op1"}, &parse.AdminCommand{
		Action:      parse.AdminActionDLQRequeue,
		Positionals: []string{"dlq-99"},
		Options:     map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "DLQ 재시도 요청 완료")
	assert.Equal(t, "dlq-99", mem.requeuedID)
}

func TestHandleAdminCommand_DLQRequeue_MissingID(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"op1"}, map[string]string{"op1": "operator"}),
		&stubSessionStore{}, &stubMemoryManager{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "op1"}, &parse.AdminCommand{
		Action:  parse.AdminActionDLQRequeue,
		Options: map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "id is required")
}

func TestHandleAdminCommand_DLQRequeue_ActionError(t *testing.T) {
	t.Parallel()

	mem := &stubMemoryManager{requeueErr: errors.New("connection refused")}
	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"op1"}, map[string]string{"op1": "operator"}),
		&stubSessionStore{}, mem, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "op1"}, &parse.AdminCommand{
		Action:      parse.AdminActionDLQRequeue,
		Positionals: []string{"dlq-1"},
		Options:     map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "DLQ 재시도 실패")
}

// --- usage action ---

func TestHandleAdminCommand_UsageAction(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"u1"}, nil),
		&stubSessionStore{}, nil, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "u1"}, &parse.AdminCommand{
		Action:  parse.AdminActionUsage,
		Options: map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "bot.admin.usage")
}

// --- adminMessage fallback ---

func TestAdminMessage_NilMessagesProvider(t *testing.T) {
	t.Parallel()

	ctrl := NewController(Dependencies{})
	assert.Equal(t, "bot.admin.usage", ctrl.adminUsageMessage())
	assert.Contains(t, ctrl.adminErrorMessage("forbidden"), "bot.admin.errors.forbidden")
	assert.Contains(t, ctrl.adminInvalidMessage(), "bot.admin.errors.invalid")
}

// --- executeAdminCommand 전체 action 커버리지 (dispatch 확인) ---

func TestExecuteAdminCommand_AllActions_Dispatch(t *testing.T) {
	t.Parallel()

	mem := &stubMemoryManager{
		listResult: MemoryListResult{ScopeKey: "room:r1"},
		dlqItems:   []DLQItem{},
	}
	auditLog := &stubAuditLogger{
		listPage: audit.AuditListPage{},
	}
	sessions := &stubSessionStore{loadSession: session.Session{}}

	chat := newTestChat([]string{"room-1"}, []string{"admin1"}, nil)
	chat.dependencyStatus = func(_ context.Context) (admin.DependencyStatus, []string) {
		return admin.DependencyStatus{}, nil
	}
	chat.audit = auditLog
	chat.memory = mem

	ctrl := NewController(Dependencies{
		Chat:     chat,
		Sessions: sessions,
	})

	adminPrincipal := admin.Principal{UserID: "admin1", Role: admin.RoleAdmin}

	tests := []struct {
		action  parse.AdminAction
		command *parse.AdminCommand
		contain string
	}{
		{
			action:  parse.AdminActionUsage,
			command: &parse.AdminCommand{Action: parse.AdminActionUsage, Options: map[string]string{}},
			contain: "bot.admin.usage",
		},
		{
			action:  parse.AdminActionStatus,
			command: &parse.AdminCommand{Action: parse.AdminActionStatus, Options: map[string]string{}},
			contain: "관리자 상태",
		},
		{
			action:  parse.AdminActionAudit,
			command: &parse.AdminCommand{Action: parse.AdminActionAudit, Options: map[string]string{}},
			contain: "관리자 감사",
		},
		{
			action:  parse.AdminActionSession,
			command: &parse.AdminCommand{Action: parse.AdminActionSession, Options: map[string]string{"roomId": "r1"}},
			contain: "세션 조회",
		},
		{
			action:  parse.AdminActionSessionReset,
			command: &parse.AdminCommand{Action: parse.AdminActionSessionReset, Positionals: []string{"r1"}, Options: map[string]string{}},
			contain: "세션 리셋 완료",
		},
		{
			action:  parse.AdminActionMemory,
			command: &parse.AdminCommand{Action: parse.AdminActionMemory, Options: map[string]string{"roomId": "r1"}},
			contain: "관리자 메모리",
		},
		{
			action:  parse.AdminActionMemoryDelete,
			command: &parse.AdminCommand{Action: parse.AdminActionMemoryDelete, Positionals: []string{"m1"}, Options: map[string]string{}},
			contain: "메모리 삭제 완료",
		},
		{
			action:  parse.AdminActionMemoryMigrate,
			command: &parse.AdminCommand{Action: parse.AdminActionMemoryMigrate, Positionals: []string{"r1", "u1"}, Options: map[string]string{}},
			contain: "메모리 이관 완료",
		},
		{
			action:  parse.AdminActionDLQ,
			command: &parse.AdminCommand{Action: parse.AdminActionDLQ, Options: map[string]string{}},
			contain: "DLQ 조회",
		},
		{
			action:  parse.AdminActionDLQRequeue,
			command: &parse.AdminCommand{Action: parse.AdminActionDLQRequeue, Positionals: []string{"dlq-1"}, Options: map[string]string{}},
			contain: "DLQ 재시도 요청 완료",
		},
	}

	for _, tt := range tests {
		t.Run(string(tt.action), func(t *testing.T) {
			t.Parallel()

			msg, err := ctrl.executeAdminCommand(t.Context(), adminPrincipal, tt.command)
			require.NoError(t, err, "action %s", tt.action)
			assert.Contains(t, msg, tt.contain, "action %s message mismatch", tt.action)
		})
	}
}

// --- 에러 전파 확인 ---

func TestHandleAdminCommand_ErrorPropagation(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name    string
		action  parse.AdminAction
		opts    map[string]string
		pos     []string
		mem     *stubMemoryManager
		sess    *stubSessionStore
		contain string
	}{
		{
			name:    "session load error",
			action:  parse.AdminActionSession,
			opts:    map[string]string{"roomId": "r1"},
			sess:    &stubSessionStore{loadErr: errors.New("valkey timeout")},
			mem:     &stubMemoryManager{},
			contain: "세션 조회 실패",
		},
		{
			name:    "session reset error",
			action:  parse.AdminActionSessionReset,
			pos:     []string{"r1"},
			opts:    map[string]string{},
			sess:    &stubSessionStore{resetErr: errors.New("write failed")},
			mem:     &stubMemoryManager{},
			contain: "세션 리셋 실패",
		},
		{
			name:    "memory list error",
			action:  parse.AdminActionMemory,
			opts:    map[string]string{"roomId": "r1"},
			sess:    &stubSessionStore{},
			mem:     &stubMemoryManager{listErr: errors.New("pg down")},
			contain: "메모리 조회 실패",
		},
		{
			name:    "memory delete error",
			action:  parse.AdminActionMemoryDelete,
			pos:     []string{"m1"},
			opts:    map[string]string{},
			sess:    &stubSessionStore{},
			mem:     &stubMemoryManager{deleteErr: errors.New("not found")},
			contain: "메모리 삭제 실패",
		},
		{
			name:    "memory migrate error",
			action:  parse.AdminActionMemoryMigrate,
			pos:     []string{"r1", "u1"},
			opts:    map[string]string{},
			sess:    &stubSessionStore{},
			mem:     &stubMemoryManager{migrateErr: errors.New("conflict")},
			contain: "메모리 이관 실패",
		},
		{
			name:    "dlq list error",
			action:  parse.AdminActionDLQ,
			opts:    map[string]string{},
			sess:    &stubSessionStore{},
			mem:     &stubMemoryManager{dlqErr: errors.New("timeout")},
			contain: "DLQ 조회 실패",
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			reply := &replyCapture{}
			// admin으로 모든 권한 게이트 통과
			ctrl := newTestController(
				newTestChat([]string{"room-1"}, []string{"admin1"}, nil),
				tt.sess, tt.mem, &stubAuditLogger{}, reply,
			)

			ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "admin1"}, &parse.AdminCommand{
				Action:      tt.action,
				Options:     tt.opts,
				Positionals: tt.pos,
			})

			require.Len(t, reply.messages, 1, "expected exactly one reply for %s", tt.name)
			assert.Contains(t, reply.messages[0], tt.contain)
		})
	}
}

// --- runOperatorIDAction 직접 검증 ---

func TestRunOperatorIDAction_NilMemory(t *testing.T) {
	t.Parallel()

	// chat.memory가 nil이면 unavailable 반환
	chat := newTestChat([]string{"room-1"}, []string{"op1"}, map[string]string{"op1": "operator"})

	reply := &replyCapture{}
	ctrl := NewController(Dependencies{
		Chat:                chat,
		SendReplyWithPolicy: reply.sendReply,
	})

	principal := admin.Principal{UserID: "op1", Role: admin.RoleOperator}
	msg, err := ctrl.runOperatorIDAction(
		t.Context(), principal,
		&parse.AdminCommand{Positionals: []string{"id-1"}, Options: map[string]string{}},
		func(_ string) error { return nil },
		"fail", "ok: id=%s",
	)

	require.NoError(t, err)
	assert.Contains(t, msg, "bot.admin.errors.unavailable")
}

// --- 메모리 리스트 포맷 검증 ---

func TestHandleAdminCommand_MemoryList_Format(t *testing.T) {
	t.Parallel()

	mem := &stubMemoryManager{
		listResult: MemoryListResult{
			ScopeKey: "room:target",
			Items: []MemoryItem{
				{ID: "m1", Title: "first", Summary: "s1", Importance: 0.95, BodyPreview: "body1"},
				{ID: "m2", Title: "second", Summary: "s2", Importance: 0.5, BodyPreview: "body2"},
			},
		},
	}
	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"u1"}, nil),
		&stubSessionStore{}, mem, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "u1"}, &parse.AdminCommand{
		Action:  parse.AdminActionMemory,
		Options: map[string]string{"roomId": "target"},
	})

	require.Len(t, reply.messages, 1)
	msg := reply.messages[0]

	lines := strings.Split(msg, "\n")
	require.Len(t, lines, 3)
	assert.Contains(t, lines[0], "scope=room:target")
	assert.Contains(t, lines[0], "count=2")
	assert.True(t, strings.HasPrefix(lines[1], "1."))
	assert.Contains(t, lines[1], "importance=0.95")
	assert.True(t, strings.HasPrefix(lines[2], "2."))
}

// --- DLQ 리스트 포맷 검증 ---

func TestHandleAdminCommand_DLQList_Format(t *testing.T) {
	t.Parallel()

	mem := &stubMemoryManager{
		dlqItems: []DLQItem{
			{ID: "d1", Attempts: 3, RoomID: "r1", UserID: "u1", LastError: "err1", PromptPreview: "hello"},
			{ID: "d2", Attempts: 1, RoomID: "r2", UserID: "u2", LastError: "err2", PromptPreview: "world"},
		},
	}
	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{"room-1"}, []string{"op1"}, map[string]string{"op1": "operator"}),
		&stubSessionStore{}, mem, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: "room-1", UserID: "op1"}, &parse.AdminCommand{
		Action:  parse.AdminActionDLQ,
		Options: map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	lines := strings.Split(reply.messages[0], "\n")
	require.Len(t, lines, 3)
	assert.Contains(t, lines[0], fmt.Sprintf("count=%d", 2))
	assert.True(t, strings.HasPrefix(lines[1], "1."))
	assert.Contains(t, lines[1], "attempts=3")
}
