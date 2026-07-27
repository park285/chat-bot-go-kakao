package image

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

// TestMessageMeta_SessionKeyArgs_Characterization는 types.MessageContext(= types.MessageContext)의
// SessionKeyArgs 동작을 고정한다.
// "ThreadID가 iris_handler.go에서 이미 TrimSpace되어 들어온다"는 불변식이 미래에 깨질 때
// 이 테스트가 회귀를 잡는다.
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
			wantRoom:   roomID,
			wantThread: threadID,
			wantUser:   userID,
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
			// 실제 경로에서 ThreadID는 iris_handler.go 진입 시 TrimSpace되어 있다.
			// 만약 그 불변식이 깨져 공백 포함 값이 들어오더라도 SessionKeyArgs는
			// TrimSpace된 값을 반환해야 한다.
			name:       "thread_id_trimmed",
			meta:       &types.MessageContext{RoomID: roomID, ThreadID: "  " + threadID + "  ", UserID: userID},
			wantRoom:   roomID,
			wantThread: threadID,
			wantUser:   userID,
		},
		{
			name:       "empty_thread_id",
			meta:       &types.MessageContext{RoomID: roomID, UserID: userID},
			wantRoom:   roomID,
			wantThread: "",
			wantUser:   userID,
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
