package law

import (
	"testing"

	"github.com/stretchr/testify/assert"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestMessageMeta_SessionKeyArgs(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name       string
		meta       *types.MessageContext
		wantRoom   string
		wantThread string
		wantUser   string
	}{
		{
			name:     "nil_meta",
			meta:     nil,
			wantRoom: "", wantThread: "", wantUser: "",
		},
		{
			name: "active_session_id_takes_precedence",
			meta: &types.MessageContext{
				RoomID:          testRoomID,
				ThreadID:        testThreadID,
				UserID:          testUserID,
				ActiveSessionID: "session-override",
			},
			wantRoom: "session-override", wantThread: "", wantUser: "",
		},
		{
			name: "fallback_to_room_thread_user",
			meta: &types.MessageContext{
				RoomID:   testRoomID,
				ThreadID: testThreadID,
				UserID:   testUserID,
			},
			wantRoom: testRoomID, wantThread: testThreadID, wantUser: testUserID,
		},
		{
			name: "thread_trimmed",
			meta: &types.MessageContext{
				RoomID:   testRoomID,
				ThreadID: "  thread-1  ",
				UserID:   testUserID,
			},
			wantRoom: testRoomID, wantThread: testThreadID, wantUser: testUserID,
		},
		{
			name: "empty_thread",
			meta: &types.MessageContext{
				RoomID: testRoomID,
				UserID: testUserID,
			},
			wantRoom: testRoomID, wantThread: "", wantUser: testUserID,
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			keys := tt.meta.SessionKeyArgs()
			assert.Equal(t, tt.wantRoom, keys.RoomID, "RoomID")
			assert.Equal(t, tt.wantThread, keys.ThreadID, "ThreadID")
			assert.Equal(t, tt.wantUser, keys.UserID, "UserID")
		})
	}
}

func TestMessageMeta_SessionThreadKey(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name string
		meta *types.MessageContext
		want string
	}{
		{name: "nil_meta", meta: nil, want: ""},
		{name: "empty_thread", meta: &types.MessageContext{}, want: ""},
		{name: "trimmed", meta: &types.MessageContext{ThreadID: "  t-1  "}, want: "t-1"},
		{name: "normal", meta: &types.MessageContext{ThreadID: testThreadID}, want: testThreadID},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := tt.meta.SessionThreadKey()
			assert.Equal(t, tt.want, got)
		})
	}
}
