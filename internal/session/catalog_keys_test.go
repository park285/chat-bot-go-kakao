package session

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

func TestSessionKeyBuildersTrimBehavior(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name           string
		roomID, userID string
		index, active  string
	}{
		{
			name:   "plain",
			roomID: "room1", userID: "user1",
			index:  "chatbot:session-index:{room1}:user1",
			active: "chatbot:active-session:{room1}:user1",
		},
		{
			name:   "spaced_trimmed",
			roomID: "  room1  ", userID: "  user1  ",
			index:  "chatbot:session-index:{room1}:user1",
			active: "chatbot:active-session:{room1}:user1",
		},
		{
			name:   "empty",
			roomID: "", userID: "",
			index:  "chatbot:session-index:{}:",
			active: "chatbot:active-session:{}:",
		},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			if got := memoryv2.SessionIndexKey(tc.roomID, tc.userID); got != tc.index {
				t.Fatalf("SessionIndexKey(%q,%q) = %q, want %q", tc.roomID, tc.userID, got, tc.index)
			}

			if got := memoryv2.ActiveSessionKey(tc.roomID, tc.userID); got != tc.active {
				t.Fatalf("ActiveSessionKey(%q,%q) = %q, want %q", tc.roomID, tc.userID, got, tc.active)
			}
		})
	}
}

// PinnedKey는 sessionID를 trim하지 않는다. 운영 데이터의 기준이 이 동작이므로
// (memoryv2 repo_commit/append/delete가 동일하게 사용) trim 도입 시 기존 pinned 키가 orphan된다.
func TestPinnedKeyNoTrim(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name      string
		sessionID string
		want      string
	}{
		{"ulid", "01J0000000000000000000000A", "chatbot:session-pinned:{01J0000000000000000000000A}"},
		{"empty", "", "chatbot:session-pinned:{}"},
		{"spaced_preserved", "  sid  ", "chatbot:session-pinned:{  sid  }"},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			if got := memoryv2.PinnedKey(tc.sessionID); got != tc.want {
				t.Fatalf("PinnedKey(%q) = %q, want %q", tc.sessionID, got, tc.want)
			}
		})
	}
}
