package adminchat

import (
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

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
