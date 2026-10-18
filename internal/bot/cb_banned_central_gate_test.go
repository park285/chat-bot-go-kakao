package bot

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestBannedRoom_AllCommands_4ad2f768(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name   string
		parsed parse.ParsedCommand
	}{
		{name: string(parse.CommandAsk), parsed: parse.ParsedCommand{Accepted: true, Kind: parse.CommandAsk, Prompt: "hi"}},
		{name: "profile", parsed: parse.ParsedCommand{Accepted: true, Kind: parse.CommandProfile, Prompt: "1234"}},
		{name: "reset", parsed: parse.ParsedCommand{Accepted: true, Kind: parse.CommandReset}},
		{name: "hangang", parsed: parse.ParsedCommand{Accepted: true, Kind: parse.CommandHangang}},
		{name: "session_list", parsed: parse.ParsedCommand{Accepted: true, Kind: parse.CommandSessionList}},
		{name: "session_new", parsed: parse.ParsedCommand{Accepted: true, Kind: parse.CommandSessionNew}},
		{name: "admin", parsed: parse.ParsedCommand{Accepted: true, Kind: parse.CommandAdmin, Admin: &parse.AdminCommand{Action: parse.AdminActionStatus}}},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			replier := &stubReplier{}
			metrics := &stubMetrics{}
			svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{reply: "ok"}, replier, allowGuard{}, metrics, withAdminOptions(Options{AsyncOptions: AsyncOptions{}, BannedRoomIDs: []string{testBannedRoom}}))

			meta := &types.MessageContext{RoomID: testBannedRoom, UserID: "user-allowed"}

			handled := newCommandRouter(svc).dispatch(withInlineCommandJobs(t.Context()), meta, tc.parsed)
			if !handled {
				t.Fatalf("dispatch(%s) returned not-handled; banned gate must consume the command", tc.name)
			}

			if len(replier.messages) != 0 {
				t.Fatalf("banned room %s command produced replies %#v; handler ran despite ban", tc.name, replier.messages)
			}

			if metrics.ignored == 0 {
				t.Fatalf("banned room %s command was not counted as ignored", tc.name)
			}
		})
	}
}
