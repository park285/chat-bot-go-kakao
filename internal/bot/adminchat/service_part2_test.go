package adminchat

import (
	"errors"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

// --- 메모리 ---

func TestHandleAdminCommand_Memory_MissingScope(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{testRoomID}, []string{"u1"}, nil),
		&stubSessionStore{}, &stubMemoryManager{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: testRoomID, UserID: "u1"}, &parse.AdminCommand{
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
		newTestChat([]string{testRoomID}, []string{"u1"}, nil),
		&stubSessionStore{}, mem, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: testRoomID, UserID: "u1"}, &parse.AdminCommand{
		Action:  parse.AdminActionMemory,
		Options: map[string]string{optionKeyRoomID: "r1"},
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
		newTestChat([]string{testRoomID}, []string{"v1"}, map[string]string{"v1": testRoleViewer}),
		&stubSessionStore{}, &stubMemoryManager{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: testRoomID, UserID: "v1"}, &parse.AdminCommand{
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
		newTestChat([]string{testRoomID}, []string{testOperatorID}, map[string]string{testOperatorID: testRoleOperator}),
		&stubSessionStore{}, mem, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: testRoomID, UserID: testOperatorID}, &parse.AdminCommand{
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
		newTestChat([]string{testRoomID}, []string{testOperatorID}, map[string]string{testOperatorID: testRoleOperator}),
		&stubSessionStore{}, &stubMemoryManager{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: testRoomID, UserID: testOperatorID}, &parse.AdminCommand{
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
		newTestChat([]string{testRoomID}, []string{"v1"}, map[string]string{"v1": testRoleViewer}),
		&stubSessionStore{}, &stubMemoryManager{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: testRoomID, UserID: "v1"}, &parse.AdminCommand{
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
		newTestChat([]string{testRoomID}, []string{testOperatorID}, map[string]string{testOperatorID: testRoleOperator}),
		&stubSessionStore{}, &stubMemoryManager{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: testRoomID, UserID: testOperatorID}, &parse.AdminCommand{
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
		newTestChat([]string{testRoomID}, []string{testAdminID}, nil),
		&stubSessionStore{}, mem, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: testRoomID, UserID: testAdminID}, &parse.AdminCommand{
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
		newTestChat([]string{testRoomID}, []string{testAdminID}, nil),
		&stubSessionStore{}, &stubMemoryManager{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: testRoomID, UserID: testAdminID}, &parse.AdminCommand{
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
		newTestChat([]string{testRoomID}, []string{"v1"}, map[string]string{"v1": testRoleViewer}),
		&stubSessionStore{}, &stubMemoryManager{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: testRoomID, UserID: "v1"}, &parse.AdminCommand{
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
		newTestChat([]string{testRoomID}, []string{testOperatorID}, map[string]string{testOperatorID: testRoleOperator}),
		&stubSessionStore{}, mem, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: testRoomID, UserID: testOperatorID}, &parse.AdminCommand{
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
		newTestChat([]string{testRoomID}, []string{testOperatorID}, map[string]string{testOperatorID: testRoleOperator}),
		&stubSessionStore{}, mem, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: testRoomID, UserID: testOperatorID}, &parse.AdminCommand{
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
		newTestChat([]string{testRoomID}, []string{testOperatorID}, map[string]string{testOperatorID: testRoleOperator}),
		&stubSessionStore{}, &stubMemoryManager{}, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: testRoomID, UserID: testOperatorID}, &parse.AdminCommand{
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
		newTestChat([]string{testRoomID}, []string{testOperatorID}, map[string]string{testOperatorID: testRoleOperator}),
		&stubSessionStore{}, mem, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: testRoomID, UserID: testOperatorID}, &parse.AdminCommand{
		Action:      parse.AdminActionDLQRequeue,
		Positionals: []string{"dlq-1"},
		Options:     map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "DLQ 재시도 실패")
}

func TestHandleAdminCommand_SessionReset_MissingRoomID(t *testing.T) {
	t.Parallel()

	reply := &replyCapture{}
	ctrl := newTestController(
		newTestChat([]string{testRoomID}, []string{testOperatorID}, map[string]string{testOperatorID: testRoleOperator}),
		&stubSessionStore{}, nil, nil, reply,
	)

	ctrl.HandleAdminCommand(t.Context(), &MessageMeta{RoomID: testRoomID, UserID: testOperatorID}, &parse.AdminCommand{
		Action:  parse.AdminActionSessionReset,
		Options: map[string]string{},
	})

	require.Len(t, reply.messages, 1)
	assert.Contains(t, reply.messages[0], "roomId is required")
}
