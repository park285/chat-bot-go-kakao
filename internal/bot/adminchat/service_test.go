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
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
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

func (r *replyCapture) sendReply(_ context.Context, _ *types.MessageContext, message string, _ types.ReplyPolicy) bool {
	r.messages = append(r.messages, message)
	return true
}

func newTestChat(roomIDs, users []string, roleOverrides map[string]string) *Chat {
	return NewChat(&Options{
		RoomIDs:    roomIDs,
		Authorizer: testAuthorizer(users, roleOverrides),
	})
}

func newTestController(chat *Chat, sessions SessionStore, auditLog AuditLogger, reply *replyCapture) Controller {
	c := chat
	if c != nil {
		c.audit = auditLog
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
		newTestChat([]string{testRoomID}, []string{"u1"}, nil),
		&stubSessionStore{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &types.MessageContext{RoomID: testRoomID, UserID: "u1"}, nil)

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "bot.admin.errors.invalid")
}

func TestHandleAdminCommand_DisabledChat_NoReply(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	// authorizer가 nil이면 Enabled() == false
	chat := NewChat(&Options{RoomIDs: []string{testRoomID}})
	ctrl := NewController(Dependencies{
		Chat:                chat,
		SendReplyWithPolicy: reply.sendReply,
	})

	ctrl.HandleAdminCommand(t.Context(), &types.MessageContext{RoomID: testRoomID, UserID: "u1"}, &parse.AdminCommand{Action: parse.AdminActionStatus})
	assert.Empty(t, reply.messages)
}

func TestHandleAdminCommand_DisallowedRoom_NoReply(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{testRoomID}, []string{"u1"}, nil),
		&stubSessionStore{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &types.MessageContext{RoomID: "room-other", UserID: "u1"}, &parse.AdminCommand{Action: parse.AdminActionStatus})
	assert.Empty(t, reply.messages)
}

func TestHandleAdminCommand_UnauthorizedUser_NoReply(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{testRoomID}, []string{"u1"}, nil),
		&stubSessionStore{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &types.MessageContext{RoomID: testRoomID, UserID: "stranger"}, &parse.AdminCommand{Action: parse.AdminActionStatus})
	assert.Empty(t, reply.messages)
}

func TestHandleAdminCommand_UnknownAction_SendsUsage(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{testRoomID}, []string{"u1"}, nil),
		&stubSessionStore{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &types.MessageContext{RoomID: testRoomID, UserID: "u1"}, &parse.AdminCommand{Action: "bogus"})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "bot.admin.usage")
}

// --- 상태 ---

func TestHandleAdminCommand_Status_NoDependencyStatus(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{testRoomID}, []string{"u1"}, nil),
		&stubSessionStore{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &types.MessageContext{RoomID: testRoomID, UserID: "u1"}, &parse.AdminCommand{Action: parse.AdminActionStatus})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "bot.admin.errors.unavailable")
}

func TestHandleAdminCommand_Status_WithDeps(t *testing.T) {
	t.Parallel()

	chat := newTestChat([]string{testRoomID}, []string{"u1"}, nil)

	chat.dependencyStatus = func(_ context.Context) (admin.DependencyStatus, []string) {
		return admin.DependencyStatus{Valkey: true, Iris: true}, nil
	}

	reply := &replyCapture{}
	ctrl := NewController(Dependencies{
		Chat:                chat,
		SendReplyWithPolicy: reply.sendReply,
	})

	ctrl.HandleAdminCommand(t.Context(), &types.MessageContext{RoomID: testRoomID, UserID: "u1"}, &parse.AdminCommand{Action: parse.AdminActionStatus})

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
		newTestChat([]string{testRoomID}, []string{"u1"}, nil),
		&stubSessionStore{}, auditLog, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &types.MessageContext{RoomID: testRoomID, UserID: "u1"}, &parse.AdminCommand{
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
		newTestChat([]string{testRoomID}, []string{"u1"}, nil),
		&stubSessionStore{}, &stubAuditLogger{}, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &types.MessageContext{RoomID: testRoomID, UserID: "u1"}, &parse.AdminCommand{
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
		newTestChat([]string{testRoomID}, []string{"u1"}, nil),
		&stubSessionStore{}, auditLog, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &types.MessageContext{RoomID: testRoomID, UserID: "u1"}, &parse.AdminCommand{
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
		newTestChat([]string{testRoomID}, []string{"u1"}, nil),
		&stubSessionStore{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &types.MessageContext{RoomID: testRoomID, UserID: "u1"}, &parse.AdminCommand{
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
		newTestChat([]string{testRoomID}, []string{"u1"}, nil),
		&stubSessionStore{loadSession: session.Session{Turns: nil}},
		nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &types.MessageContext{RoomID: testRoomID, UserID: "u1"}, &parse.AdminCommand{
		Action:      parse.AdminActionSession,
		Positionals: []string{"target-room"},
		Options:     map[string]string{optionKeyUserID: "u1"},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "세션 조회")
}

// --- 세션리셋 ---

func TestHandleAdminCommand_SessionReset_ViewerDenied(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{testRoomID}, []string{"v1"}, map[string]string{"v1": testRoleViewer}),
		&stubSessionStore{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &types.MessageContext{RoomID: testRoomID, UserID: "v1"}, &parse.AdminCommand{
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
		newTestChat([]string{testRoomID}, []string{testOperatorID}, map[string]string{testOperatorID: testRoleOperator}),
		sessions, auditLog, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &types.MessageContext{RoomID: testRoomID, UserID: testOperatorID}, &parse.AdminCommand{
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
		newTestChat([]string{testRoomID}, []string{testOperatorID}, map[string]string{testOperatorID: testRoleOperator}),
		&stubSessionStore{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &types.MessageContext{RoomID: testRoomID, UserID: testOperatorID}, &parse.AdminCommand{
		Action:  parse.AdminActionSessionReset,
		Options: map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "roomId is required")
}

// --- usage 액션 ---

func TestHandleAdminCommand_UsageAction(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{testRoomID}, []string{"u1"}, nil),
		&stubSessionStore{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &types.MessageContext{RoomID: testRoomID, UserID: "u1"}, &parse.AdminCommand{
		Action:  parse.AdminActionUsage,
		Options: map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "bot.admin.usage")
}

// --- adminMessage 폴백 ---

func TestAdminMessage_NilMessagesProvider(t *testing.T) {
	t.Parallel()

	ctrl := NewController(Dependencies{})
	assert.Equal(t, "bot.admin.usage", ctrl.adminUsageMessage())
	assert.Contains(t, ctrl.adminErrorMessage("forbidden"), "bot.admin.errors.forbidden")
	assert.Contains(t, ctrl.adminInvalidMessage(), "bot.admin.errors.invalid")
}

// --- executeAdminCommand 전체 action 커버리지 (dispatch 확인) ---

type adminDispatchCase struct {
	action  parse.AdminAction
	command *parse.AdminCommand
	contain string
}

var adminDispatchCases = []adminDispatchCase{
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
		command: &parse.AdminCommand{Action: parse.AdminActionSession, Options: map[string]string{optionKeyRoomID: "r1", optionKeyUserID: "u1"}},
		contain: "세션 조회",
	},
	{
		action:  parse.AdminActionSessionReset,
		command: &parse.AdminCommand{Action: parse.AdminActionSessionReset, Positionals: []string{"r1"}, Options: map[string]string{optionKeyUserID: "u1"}},
		contain: "세션 리셋 완료",
	},
}

func newAllActionsDispatchController(t *testing.T) Controller {
	t.Helper()

	auditLog := &stubAuditLogger{
		listPage: audit.AuditListPage{},
	}
	sessions := &stubSessionStore{loadSession: session.Session{}}

	chat := newTestChat([]string{testRoomID}, []string{testAdminID}, nil)

	chat.dependencyStatus = func(_ context.Context) (admin.DependencyStatus, []string) {
		return admin.DependencyStatus{}, nil
	}
	chat.audit = auditLog

	return NewController(Dependencies{
		Chat:     chat,
		Sessions: sessions,
	})
}

func TestExecuteAdminCommand_AllActions_Dispatch(t *testing.T) {
	t.Parallel()

	ctrl := newAllActionsDispatchController(t)
	adminPrincipal := admin.Principal{UserID: testAdminID, Role: admin.RoleAdmin}

	for _, tt := range adminDispatchCases {
		t.Run(string(tt.action), func(t *testing.T) {
			t.Parallel()

			msg, err := ctrl.executeAdminCommand(t.Context(), adminPrincipal, tt.command)
			require.NoError(t, err, "action %s", tt.action)
			assert.Contains(t, msg, tt.contain, "action %s message mismatch", tt.action)
		})
	}
}

// --- 에러 전파 확인 ---

type adminErrorPropagationCase struct {
	name    string
	action  parse.AdminAction
	opts    map[string]string
	pos     []string
	sess    *stubSessionStore
	contain string
}

var adminErrorPropagationCases = []adminErrorPropagationCase{
	{
		name:    "session load error",
		action:  parse.AdminActionSession,
		opts:    map[string]string{optionKeyRoomID: "r1", optionKeyUserID: "u1"},
		sess:    &stubSessionStore{loadErr: errors.New("valkey timeout")},
		contain: "세션 조회 실패",
	},
	{
		name:    "session reset error",
		action:  parse.AdminActionSessionReset,
		pos:     []string{"r1"},
		opts:    map[string]string{optionKeyUserID: "u1"},
		sess:    &stubSessionStore{resetErr: errors.New("write failed")},
		contain: "세션 리셋 실패",
	},
}

func TestHandleAdminCommand_ErrorPropagation(t *testing.T) {
	t.Parallel()

	for _, tt := range adminErrorPropagationCases {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			reply := &replyCapture{}
			// admin으로 모든 권한 게이트 통과
			ctrl := newTestController(
				newTestChat([]string{testRoomID}, []string{testAdminID}, nil),
				tt.sess, &stubAuditLogger{}, reply,
			)

			ctrl.HandleAdminCommand(t.Context(), &types.MessageContext{RoomID: testRoomID, UserID: testAdminID}, &parse.AdminCommand{
				Action:      tt.action,
				Options:     tt.opts,
				Positionals: tt.pos,
			})

			require.Len(t, reply.messages, 1, "expected exactly one reply for %s", tt.name)
			assert.Contains(t, reply.messages[0], tt.contain)
		})
	}
}
