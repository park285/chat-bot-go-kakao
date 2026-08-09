package bot

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestContextIDCommandsRespectDirectChatPrivacy(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name         string
		command      string
		roomType     string
		wantReply    string
		wantDirectID bool
	}{
		{name: "room id in direct chat", command: "!룸아이디", roomType: "  dIrEcTcHaT  ", wantReply: captureTestRoomID, wantDirectID: true},
		{name: "user id in direct chat", command: "!내아이디", roomType: "DirectChat", wantReply: captureTestUserID, wantDirectID: true},
		{name: "room id in multi chat", command: "!룸아이디", roomType: "MultiChat", wantReply: contextIDDirectChatOnlyReply},
		{name: "user id in multi chat", command: "!내아이디", roomType: "MultiChat", wantReply: contextIDDirectChatOnlyReply},
		{name: "room id in open multi chat", command: "!룸아이디", roomType: "OM", wantReply: contextIDDirectChatOnlyReply},
		{name: "user id in open multi chat", command: "!내아이디", roomType: "OM", wantReply: contextIDDirectChatOnlyReply},
		{name: "room id in open direct chat", command: "!룸아이디", roomType: "OD", wantReply: contextIDDirectChatOnlyReply},
		{name: "user id in open direct chat", command: "!내아이디", roomType: "OD", wantReply: contextIDDirectChatOnlyReply},
		{name: "room id in named open chat", command: "!룸아이디", roomType: "OpenChat", wantReply: contextIDDirectChatOnlyReply},
		{name: "user id in named open chat", command: "!내아이디", roomType: "OpenChat", wantReply: contextIDDirectChatOnlyReply},
		{name: "room id with missing room type", command: "!룸아이디", wantReply: contextIDDirectChatOnlyReply},
		{name: "user id with missing room type", command: "!내아이디", wantReply: contextIDDirectChatOnlyReply},
		{name: "room id with unknown room type", command: "!룸아이디", roomType: "UnknownRoom", wantReply: contextIDDirectChatOnlyReply},
		{name: "user id with unknown room type", command: "!내아이디", roomType: "UnknownRoom", wantReply: contextIDDirectChatOnlyReply},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			generator := &stubGenerator{reply: testGeneratorMustNotRun}
			replier := &stubReplier{}
			svc := newTestService(
				t,
				&stubSessionStore{},
				&stubUserPreferences{},
				generator,
				replier,
				allowGuard{},
				&stubMetrics{},
				Options{},
			)

			svc.HandleIncoming(t.Context(), &types.IncomingMessage{
				Text:        test.command,
				RoomID:      captureTestRoomID,
				UserID:      captureTestUserID,
				RoomType:    test.roomType,
				ThreadID:    captureTestThreadID,
				ThreadScope: 2,
			})

			if generator.calls != 0 {
				t.Fatalf("generator calls = %d, want 0", generator.calls)
			}

			if len(replier.commands) != 1 {
				t.Fatalf("reply commands = %d, want 1", len(replier.commands))
			}

			reply := replier.commands[0]
			if reply.Message != test.wantReply {
				t.Fatalf("reply message = %q, want %q", reply.Message, test.wantReply)
			}

			if !test.wantDirectID && (strings.Contains(reply.Message, captureTestRoomID) || strings.Contains(reply.Message, captureTestUserID)) {
				t.Fatalf("non-direct reply exposes an identifier: %q", reply.Message)
			}

			if reply.RoomID != captureTestRoomID {
				t.Fatalf("reply room = %q, want %q", reply.RoomID, captureTestRoomID)
			}

			if reply.ThreadID != captureTestThreadID || reply.ThreadScope != 2 {
				t.Fatalf("reply thread = (%q, %d), want (%q, 2)", reply.ThreadID, reply.ThreadScope, captureTestThreadID)
			}
		})
	}
}
