package image

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

// 미확정 scope는 복합 키로 저장소에 전달하지 않는다.
func TestMessageMeta_SessionKeyArgs_Characterization(t *testing.T) {
	t.Parallel()

	const (
		roomID   = "room-1"
		threadID = "thread-1"
		userID   = "user-1"
		sessID   = "session-override"
	)

	tests := []struct {
		name       string
		meta       *types.MessageContext
		wantRoom   string
		wantThread string
		wantUser   string
	}{
		{
			name:       "nil_safe",
			meta:       nil,
			wantRoom:   "",
			wantThread: "",
			wantUser:   "",
		},
		{
			name:       "normal_room_thread_user",
			meta:       &types.MessageContext{RoomID: roomID, ThreadID: threadID, UserID: userID},
			wantRoom:   "",
			wantThread: "",
			wantUser:   "",
		},
		{
			// ActiveSessionID가 있으면 RoomID로 대체되고 ThreadID·UserID는 무시된다.
			name:       "active_session_id_takes_precedence",
			meta:       &types.MessageContext{RoomID: roomID, ThreadID: threadID, UserID: userID, ActiveSessionID: sessID},
			wantRoom:   sessID,
			wantThread: "",
			wantUser:   "",
		},
		{
			name:       "unresolved_thread_whitespace",
			meta:       &types.MessageContext{RoomID: roomID, ThreadID: "  " + threadID + "  ", UserID: userID},
			wantRoom:   "",
			wantThread: "",
			wantUser:   "",
		},
		{
			name:       "empty_thread_id",
			meta:       &types.MessageContext{RoomID: roomID, UserID: userID},
			wantRoom:   "",
			wantThread: "",
			wantUser:   "",
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			keys := tt.meta.SessionKeyArgs()
			if keys.RoomID != tt.wantRoom {
				t.Errorf("RoomID = %q, want %q", keys.RoomID, tt.wantRoom)
			}

			if keys.ThreadID != tt.wantThread {
				t.Errorf("ThreadID = %q, want %q", keys.ThreadID, tt.wantThread)
			}

			if keys.UserID != tt.wantUser {
				t.Errorf("UserID = %q, want %q", keys.UserID, tt.wantUser)
			}
		})
	}
}

// TestMessageMeta_SessionThreadKey_Characterization는 SessionThreadKey의 반환값을 고정한다.
func TestMessageMeta_SessionThreadKey_Characterization(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name string
		meta *types.MessageContext
		want string
	}{
		{name: "nil_safe", meta: nil, want: ""},
		{name: "empty", meta: &types.MessageContext{}, want: ""},
		{name: "normal", meta: &types.MessageContext{ThreadID: "t-1"}, want: "t-1"},
		{name: "leading_trailing_spaces_trimmed", meta: &types.MessageContext{ThreadID: "  t-1  "}, want: "t-1"},
		{name: "spaces_only_becomes_empty", meta: &types.MessageContext{ThreadID: "   "}, want: ""},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := tt.meta.SessionThreadKey()
			if got != tt.want {
				t.Errorf("SessionThreadKey() = %q, want %q", got, tt.want)
			}
		})
	}
}
