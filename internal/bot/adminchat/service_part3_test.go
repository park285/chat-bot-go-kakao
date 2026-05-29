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

// --- usage action ---

func TestHandleAdminCommand_UsageAction(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{testRoomID}, []string{"u1"}, nil),
		&stubSessionStore{}, nil, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: testRoomID, UserID: "u1"}, &parse.AdminCommand{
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
		command: &parse.AdminCommand{Action: parse.AdminActionSession, Options: map[string]string{optionKeyRoomID: "r1"}},
		contain: "세션 조회",
	},
	{
		action:  parse.AdminActionSessionReset,
		command: &parse.AdminCommand{Action: parse.AdminActionSessionReset, Positionals: []string{"r1"}, Options: map[string]string{}},
		contain: "세션 리셋 완료",
	},
	{
		action:  parse.AdminActionMemory,
		command: &parse.AdminCommand{Action: parse.AdminActionMemory, Options: map[string]string{optionKeyRoomID: "r1"}},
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

func newAllActionsDispatchController(t *testing.T) Controller {
	t.Helper()

	mem := &stubMemoryManager{
		listResult: MemoryListResult{ScopeKey: "room:r1"},
		dlqItems:   []DLQItem{},
	}
	auditLog := &stubAuditLogger{
		listPage: audit.AuditListPage{},
	}
	sessions := &stubSessionStore{loadSession: session.Session{}}

	chat := newTestChat([]string{testRoomID}, []string{testAdminID}, nil)

	chat.dependencyStatus = func(_ context.Context) (admin.DependencyStatus, []string) {
		return admin.DependencyStatus{}, nil
	}
	chat.audit = auditLog
	chat.memory = mem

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
	mem     *stubMemoryManager
	sess    *stubSessionStore
	contain string
}

var adminErrorPropagationCases = []adminErrorPropagationCase{
	{
		name:    "session load error",
		action:  parse.AdminActionSession,
		opts:    map[string]string{optionKeyRoomID: "r1"},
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
		opts:    map[string]string{optionKeyRoomID: "r1"},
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

func TestHandleAdminCommand_ErrorPropagation(t *testing.T) {
	t.Parallel()

	for _, tt := range adminErrorPropagationCases {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			reply := &replyCapture{}
			// admin으로 모든 권한 게이트 통과
			ctrl := newTestController(
				newTestChat([]string{testRoomID}, []string{testAdminID}, nil),
				tt.sess, tt.mem, &stubAuditLogger{}, reply,
			)

			ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: testRoomID, UserID: testAdminID}, &parse.AdminCommand{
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
	chat := newTestChat([]string{testRoomID}, []string{testOperatorID}, map[string]string{testOperatorID: testRoleOperator})

	reply := &replyCapture{}
	ctrl := NewController(Dependencies{
		Chat:                chat,
		SendReplyWithPolicy: reply.sendReply,
	})

	principal := admin.Principal{UserID: testOperatorID, Role: admin.RoleOperator}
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
		newTestChat([]string{testRoomID}, []string{"u1"}, nil),
		&stubSessionStore{}, mem, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: testRoomID, UserID: "u1"}, &parse.AdminCommand{
		Action:  parse.AdminActionMemory,
		Options: map[string]string{optionKeyRoomID: "target"},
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
		newTestChat([]string{testRoomID}, []string{testOperatorID}, map[string]string{testOperatorID: testRoleOperator}),
		&stubSessionStore{}, mem, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: testRoomID, UserID: testOperatorID}, &parse.AdminCommand{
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
