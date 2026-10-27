package bot

import (
	"errors"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func newPersonaTestMeta() *types.MessageContext {
	return &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}
}

func setPersonaFromPrompt(t *testing.T, svc *Service, meta *types.MessageContext, prompt string) {
	t.Helper()

	handlePersonaSet(t.Context(), svc, meta, parse.ParsedCommand{
		Accepted: true,
		Kind:     parse.CommandPersonaSet,
		Prompt:   prompt,
	})
}

func TestHandlePersonaStatusReportsStoredPersona(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name        string
		preferences *stubUserPreferences
		wantCurrent string
	}{
		{
			name:        "default persona",
			preferences: &stubUserPreferences{},
			wantCurrent: testPersonaDefaultName,
		},
		{
			name:        "stored persona",
			preferences: &stubUserPreferences{personaID: testPersonaMikuID},
			wantCurrent: testPersonaMikuName,
		},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			replier := &stubReplier{}
			svc := newTestService(t, &stubSessionStore{}, tc.preferences, &stubGenerator{}, replier, allowGuard{}, nil, Options{})

			handlePersonaStatus(t.Context(), svc, newPersonaTestMeta())

			if len(replier.messages) != 1 {
				t.Fatalf("replies = %v, want exactly one status reply", replier.messages)
			}

			reply := replier.messages[0]
			if !strings.HasPrefix(reply, "persona_status current="+tc.wantCurrent) {
				t.Fatalf("reply = %q, want current persona %q", reply, tc.wantCurrent)
			}

			if !strings.Contains(reply, testPersonaMikuName) || !strings.Contains(reply, testPersonaSosukeName) {
				t.Fatalf("reply = %q, want the full persona choice list", reply)
			}

			if tc.preferences.setPersonaCalls != 0 {
				t.Fatalf("setPersonaCalls = %d, want 0 for a status lookup", tc.preferences.setPersonaCalls)
			}
		})
	}
}

func TestHandlePersonaStatusCachesLookupOnMeta(t *testing.T) {
	t.Parallel()

	preferences := &stubUserPreferences{personaID: testPersonaSosukeID}
	svc := newTestService(t, &stubSessionStore{}, preferences, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{})
	meta := newPersonaTestMeta()

	handlePersonaStatus(t.Context(), svc, meta)

	if meta.PersonaID != testPersonaSosukeID || !meta.PersonaKnown {
		t.Fatalf("meta persona = %q/%t, want %q/true", meta.PersonaID, meta.PersonaKnown, testPersonaSosukeID)
	}
}

func TestHandlePersonaStatusLookupFailureSendsFailureWithoutDefault(t *testing.T) {
	t.Parallel()

	preferences := &stubUserPreferences{personaErr: errors.New("db unavailable")}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, preferences, &stubGenerator{}, replier, allowGuard{}, nil, Options{})
	meta := newPersonaTestMeta()

	handlePersonaStatus(t.Context(), svc, meta)

	if meta.PersonaID != "" || meta.PersonaKnown {
		t.Fatalf("meta persona = %q/%t, want empty/false after a lookup failure", meta.PersonaID, meta.PersonaKnown)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "persona_status_failed" {
		t.Fatalf("replies = %v, want only persona_status_failed (no default persona shown)", replier.messages)
	}
}

func TestHandlePersonaSetStoresResolvedPersonaID(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name      string
		prompt    string
		wantID    string
		wantReply string
	}{
		{name: "korean alias", prompt: "미쿠", wantID: testPersonaMikuID, wantReply: "persona_changed current=" + testPersonaMikuName},
		{name: "display name", prompt: testPersonaSosukeName, wantID: testPersonaSosukeID, wantReply: "persona_changed current=" + testPersonaSosukeName},
		{name: "default alias clears persona", prompt: "기본", wantID: "", wantReply: "persona_changed current=" + testPersonaDefaultName},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			preferences := &stubUserPreferences{}
			replier := &stubReplier{}
			svc := newTestService(t, &stubSessionStore{}, preferences, &stubGenerator{}, replier, allowGuard{}, nil, Options{})
			meta := newPersonaTestMeta()

			setPersonaFromPrompt(t, svc, meta, tc.prompt)

			if len(preferences.setPersonaArgs) != 1 || preferences.setPersonaArgs[0] != tc.wantID {
				t.Fatalf("stored persona ids = %v, want [%q]", preferences.setPersonaArgs, tc.wantID)
			}

			if len(replier.messages) != 1 || replier.messages[0] != tc.wantReply {
				t.Fatalf("replies = %v, want [%q]", replier.messages, tc.wantReply)
			}

			if meta.PersonaID != tc.wantID || !meta.PersonaKnown {
				t.Fatalf("meta persona = %q/%t, want %q/true", meta.PersonaID, meta.PersonaKnown, tc.wantID)
			}
		})
	}
}

func TestHandlePersonaSetNeverStoresUnresolvedInput(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name   string
		prompt string
	}{
		{name: "natural language", prompt: "미쿠 좋아?"},
		{name: "unknown name", prompt: "존재하지 않는 페르소나"},
		{name: "sql-looking payload", prompt: "'; DROP TABLE user_preferences; --"},
		{name: "whitespace", prompt: "   "},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			preferences := &stubUserPreferences{}
			replier := &stubReplier{}
			svc := newTestService(t, &stubSessionStore{}, preferences, &stubGenerator{}, replier, allowGuard{}, nil, Options{})
			meta := newPersonaTestMeta()

			setPersonaFromPrompt(t, svc, meta, tc.prompt)

			if preferences.setPersonaCalls != 0 {
				t.Fatalf("setPersonaCalls = %d with args %v, want no store call for unresolved input", preferences.setPersonaCalls, preferences.setPersonaArgs)
			}

			if len(replier.messages) != 1 || !strings.HasPrefix(replier.messages[0], "persona_unknown") {
				t.Fatalf("replies = %v, want a single persona_unknown degrade reply", replier.messages)
			}

			if meta.PersonaKnown {
				t.Fatal("meta.PersonaKnown = true, want unchanged after an unknown name")
			}
		})
	}
}

func TestHandlePersonaSetReportsStoreFailure(t *testing.T) {
	t.Parallel()

	preferences := &stubUserPreferences{setPersonaErr: errors.New("write failed")}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, preferences, &stubGenerator{}, replier, allowGuard{}, nil, Options{})
	meta := newPersonaTestMeta()

	setPersonaFromPrompt(t, svc, meta, "미쿠")

	if preferences.setPersonaCalls != 1 {
		t.Fatalf("setPersonaCalls = %d, want 1", preferences.setPersonaCalls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "persona_change_failed" {
		t.Fatalf("replies = %v, want persona_change_failed", replier.messages)
	}

	if meta.PersonaID != "" || meta.PersonaKnown {
		t.Fatalf("meta persona = %q/%t, want unchanged after a store failure", meta.PersonaID, meta.PersonaKnown)
	}
}

func TestPersonaCommandsRouteThroughCommandRouter(t *testing.T) {
	t.Parallel()

	preferences := &stubUserPreferences{}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, preferences, &stubGenerator{}, replier, allowGuard{}, &stubMetrics{}, Options{})
	testutil.CloseOnCleanup(t, "svc.Close", svc.Close)

	meta := newPersonaTestMeta()

	if !dispatchCommand(t.Context(), svc, meta, parse.ParsedCommand{Accepted: true, Kind: parse.CommandPersonaStatus}) {
		t.Fatal("dispatchCommand(persona_status) = false, want handled")
	}

	if !dispatchCommand(t.Context(), svc, meta, parse.ParsedCommand{Accepted: true, Kind: parse.CommandPersonaSet, Prompt: "소스케"}) {
		t.Fatal("dispatchCommand(persona_set) = false, want handled")
	}

	if preferences.setPersonaCalls != 1 || preferences.setPersonaArgs[0] != testPersonaSosukeID {
		t.Fatalf("stored persona ids = %v, want [%q]", preferences.setPersonaArgs, testPersonaSosukeID)
	}
}

func TestShouldLoadPersonaPreferenceCoversComposerCommands(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name   string
		parsed parse.ParsedCommand
		want   bool
	}{
		{name: "ask command", parsed: parse.ParsedCommand{Accepted: true, Kind: parse.CommandAsk}, want: true},
		{name: "ask image", parsed: parse.ParsedCommand{Accepted: true, Kind: parse.CommandAskImage}, want: true},
		{name: "rejected command", parsed: parse.ParsedCommand{Kind: parse.CommandAsk}, want: false},
		{name: "persona status", parsed: parse.ParsedCommand{Accepted: true, Kind: parse.CommandPersonaStatus}, want: false},
		{name: "persona set", parsed: parse.ParsedCommand{Accepted: true, Kind: parse.CommandPersonaSet}, want: false},
		{name: "draw", parsed: parse.ParsedCommand{Accepted: true, Kind: parse.CommandDrawImage}, want: false},
		{name: "session list", parsed: parse.ParsedCommand{Accepted: true, Kind: parse.CommandSessionList}, want: false},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			if got := shouldLoadPersonaPreference(tc.parsed); got != tc.want {
				t.Fatalf("shouldLoadPersonaPreference(%s) = %t, want %t", tc.parsed.Kind, got, tc.want)
			}
		})
	}
}

func TestLoadPersonaPreferenceFailsOpenWithoutBlockingTheRequest(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name        string
		preferences *stubUserPreferences
		wantID      string
		wantKnown   bool
	}{
		{
			name:        "stored persona",
			preferences: &stubUserPreferences{personaID: testPersonaMikuID},
			wantID:      testPersonaMikuID,
			wantKnown:   true,
		},
		{
			name:        "lookup failure",
			preferences: &stubUserPreferences{personaErr: errors.New("db unavailable")},
			wantID:      "",
			wantKnown:   false,
		},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			svc := newTestService(t, &stubSessionStore{}, tc.preferences, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{})
			meta := newPersonaTestMeta()

			loadUserPreferences(t.Context(), svc, meta, false, true)

			if meta.PersonaID != tc.wantID || meta.PersonaKnown != tc.wantKnown {
				t.Fatalf("meta persona = %q/%t, want %q/%t", meta.PersonaID, meta.PersonaKnown, tc.wantID, tc.wantKnown)
			}

			if tc.preferences.preferenceReads != 1 {
				t.Fatalf("preferenceReads = %d, want 1", tc.preferences.preferenceReads)
			}
		})
	}
}

func TestQuestionReadsUserPreferencesOnce(t *testing.T) {
	preferences := &stubUserPreferences{personaID: testPersonaMikuID, threadRepliesSet: true, threadReplies: true}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, preferences, &stubGenerator{reply: structuredAnswerPayload(t, "ok")}, replier, allowGuard{}, nil, Options{})

	svc.HandleIncoming(withInlineCommandJobs(t.Context()), &types.IncomingMessage{
		Text: testAskHello, RoomID: captureTestRoomID, UserID: captureTestUserID, CanonicalMessageID: "message:preference-once",
	})

	if preferences.preferenceReads != 1 {
		t.Fatalf("preference reads = %d, want one SELECT for thread reply and persona", preferences.preferenceReads)
	}
}
