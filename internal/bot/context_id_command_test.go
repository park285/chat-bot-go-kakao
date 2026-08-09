package bot

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	contextIDRoomCommand             = "!룸아이디"
	contextIDUserCommand             = "!내아이디"
	contextIDDirectChatRoomType      = "DirectChat"
	contextIDMixedDirectChatRoomType = "  dIrEcTcHaT  "
	contextIDMultiChatRoomType       = "MultiChat"
	contextIDOpenMultiChatRoomType   = "OM"
	contextIDOpenDirectChatRoomType  = "OD"
	contextIDOpenChatRoomType        = "OpenChat"
	contextIDUnknownRoomType         = "UnknownRoom"
)

type contextIDCommandCase struct {
	name         string
	command      string
	roomType     string
	wantReply    string
	wantDirectID bool
}

func TestContextIDCommandsRespectDirectChatPrivacy(t *testing.T) {
	t.Parallel()

	tests := []contextIDCommandCase{
		{name: "room id in direct chat", command: contextIDRoomCommand, roomType: contextIDMixedDirectChatRoomType, wantReply: captureTestRoomID, wantDirectID: true},
		{name: "user id in direct chat", command: contextIDUserCommand, roomType: contextIDDirectChatRoomType, wantReply: captureTestUserID, wantDirectID: true},
		{name: "room id in multi chat", command: contextIDRoomCommand, roomType: contextIDMultiChatRoomType, wantReply: contextIDDirectChatOnlyReply},
		{name: "user id in multi chat", command: contextIDUserCommand, roomType: contextIDMultiChatRoomType, wantReply: contextIDDirectChatOnlyReply},
		{name: "room id in open multi chat", command: contextIDRoomCommand, roomType: contextIDOpenMultiChatRoomType, wantReply: contextIDDirectChatOnlyReply},
		{name: "user id in open multi chat", command: contextIDUserCommand, roomType: contextIDOpenMultiChatRoomType, wantReply: contextIDDirectChatOnlyReply},
		{name: "room id in open direct chat", command: contextIDRoomCommand, roomType: contextIDOpenDirectChatRoomType, wantReply: contextIDDirectChatOnlyReply},
		{name: "user id in open direct chat", command: contextIDUserCommand, roomType: contextIDOpenDirectChatRoomType, wantReply: contextIDDirectChatOnlyReply},
		{name: "room id in named open chat", command: contextIDRoomCommand, roomType: contextIDOpenChatRoomType, wantReply: contextIDDirectChatOnlyReply},
		{name: "user id in named open chat", command: contextIDUserCommand, roomType: contextIDOpenChatRoomType, wantReply: contextIDDirectChatOnlyReply},
		{name: "room id with missing room type", command: contextIDRoomCommand, wantReply: contextIDDirectChatOnlyReply},
		{name: "user id with missing room type", command: contextIDUserCommand, wantReply: contextIDDirectChatOnlyReply},
		{name: "room id with unknown room type", command: contextIDRoomCommand, roomType: contextIDUnknownRoomType, wantReply: contextIDDirectChatOnlyReply},
		{name: "user id with unknown room type", command: contextIDUserCommand, roomType: contextIDUnknownRoomType, wantReply: contextIDDirectChatOnlyReply},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()
			runContextIDCommandCase(t, test)
		})
	}
}

func runContextIDCommandCase(t *testing.T, test contextIDCommandCase) {
	t.Helper()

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
}
