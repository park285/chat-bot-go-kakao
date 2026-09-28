package bot

import (
	"testing"

	"github.com/park285/iris-client-go/v3/webhook"
)

const graftContractChatLogID = "3796822474849894401"

type graftContractCase struct {
	name           string
	roomType       string
	roomLinkID     string
	threadID       *string
	wantGraft      bool
	wantThreadID   string
	wantSessionKey string
}

func TestRoomTypeGraftContractFromWebhook(t *testing.T) {
	t.Parallel()

	explicitThread := "explicit-thread-1"

	tests := []graftContractCase{
		{
			name:         "legacy_no_room_signal",
			wantGraft:    true,
			wantThreadID: graftContractChatLogID,
		},
		{
			name:         "open_direct_with_link",
			roomType:     "OD",
			roomLinkID:   "12345",
			wantGraft:    true,
			wantThreadID: graftContractChatLogID,
		},
		{
			name:         "open_multi_without_link",
			roomType:     "OM",
			wantGraft:    true,
			wantThreadID: graftContractChatLogID,
		},
		{
			name:         "direct_chat_without_link",
			roomType:     "DirectChat",
			wantGraft:    true,
			wantThreadID: graftContractChatLogID,
		},
		{
			name:         "multi_chat_without_link",
			roomType:     "MultiChat",
			wantGraft:    true,
			wantThreadID: graftContractChatLogID,
		},
		{
			name:           "explicit_thread_overrides_open_chat",
			roomType:       "OD",
			roomLinkID:     "12345",
			threadID:       &explicitThread,
			wantThreadID:   explicitThread,
			wantSessionKey: explicitThread,
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()
			assertGraftContractCase(t, tt)
		})
	}
}

func assertGraftContractCase(t *testing.T, tt graftContractCase) {
	t.Helper()

	incoming := incomingMessageFromIris(&webhook.Message{
		Msg:  testAskCommand,
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{
			UserID:     captureTestUserID,
			ChatLogID:  graftContractChatLogID,
			RoomType:   tt.roomType,
			RoomLinkID: tt.roomLinkID,
			ThreadID:   tt.threadID,
		},
	})

	if incoming.RoomType != tt.roomType {
		t.Fatalf("incoming.RoomType = %q, want %q", incoming.RoomType, tt.roomType)
	}

	if incoming.RoomLinkID != tt.roomLinkID {
		t.Fatalf("incoming.RoomLinkID = %q, want %q", incoming.RoomLinkID, tt.roomLinkID)
	}

	meta := messageContextFromIncoming(&incoming)

	if meta.ThreadFromChatLogGraft != tt.wantGraft {
		t.Fatalf("ThreadFromChatLogGraft = %v, want %v", meta.ThreadFromChatLogGraft, tt.wantGraft)
	}

	if meta.ThreadID != tt.wantThreadID {
		t.Fatalf("ThreadID = %q, want %q (reply targeting)", meta.ThreadID, tt.wantThreadID)
	}

	if got := meta.SessionThreadKey(); got != tt.wantSessionKey {
		t.Fatalf("SessionThreadKey() = %q, want %q", got, tt.wantSessionKey)
	}
}
