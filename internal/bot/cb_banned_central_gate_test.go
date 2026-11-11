package bot

import (
	"testing"

	"github.com/park285/iris-client-go/v5/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func TestBannedRoom_AllCommands_4ad2f768(t *testing.T) {
	t.Parallel()

	cases := []struct {
		text string
		kind parse.CommandKind
	}{
		{text: "!질문 hi", kind: parse.CommandAsk},
		{text: "!프로필 1234", kind: parse.CommandProfile},
		{text: "!리셋", kind: parse.CommandReset},
		{text: "!한강", kind: parse.CommandHangang},
		{text: "!세션", kind: parse.CommandSessionList},
		{text: "!세션 새로", kind: parse.CommandSessionNew},
		{text: "!관리자 상태", kind: parse.CommandAdmin},
	}

	for _, tc := range cases {
		t.Run(string(tc.kind), func(t *testing.T) {
			t.Parallel()

			if parsed := parse.ParseCommand(tc.text); !parsed.Accepted || parsed.Kind != tc.kind {
				t.Fatalf("ParseCommand(%q) = %#v, want accepted %s", tc.text, parsed, tc.kind)
			}

			replier := &stubReplier{}
			metrics := &stubMetrics{}
			preferences := &stubUserPreferences{}
			svc := newTestService(t, &stubSessionStore{}, preferences, &stubGenerator{reply: "ok"}, replier, allowGuard{}, metrics, withAdminOptions(Options{AsyncOptions: AsyncOptions{}, BannedRoomIDs: []string{testBannedRoom}}))

			handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: tc.text, Room: testBannedRoom, JSON: &webhook.MessageJSON{UserID: "user-allowed"}})

			if len(replier.messages) != 0 {
				t.Fatalf("banned room %s command produced replies %#v; handler ran despite ban", tc.kind, replier.messages)
			}

			if metrics.ignored != 1 || preferences.preferenceReads != 0 {
				t.Fatalf("banned room %s command = (ignored=%d, preference reads=%d), want one ignored before preference lookup", tc.kind, metrics.ignored, preferences.preferenceReads)
			}
		})
	}
}
