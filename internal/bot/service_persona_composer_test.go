package bot

import (
	"reflect"
	"testing"

	"github.com/park285/iris-client-go/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type stubPersonaCatalog struct {
	developer           map[string]string
	structuredDeveloper map[string]string
}

func (s *stubPersonaCatalog) Developer(id string) (string, bool) {
	text, ok := s.developer[id]

	return text, ok
}

func (s *stubPersonaCatalog) StructuredDeveloper(id string) (string, bool) {
	text, ok := s.structuredDeveloper[id]

	return text, ok
}

func newPersonaCatalogTestService(t *testing.T, catalog personaPromptCatalog) *Service {
	t.Helper()

	return newTestService(
		t,
		&stubSessionStore{},
		&stubUserPreferences{},
		&stubGenerator{},
		&stubReplier{},
		allowGuard{},
		nil,
		Options{PersonaPrompts: catalog},
	)
}

func TestAnswerRuntimeComposersGraftPersonaDeveloperPrompt(t *testing.T) {
	t.Parallel()

	catalog := &stubPersonaCatalog{
		developer:           map[string]string{testPersonaMikuID: "miku developer"},
		structuredDeveloper: map[string]string{testPersonaMikuID: "miku structured developer"},
	}

	tests := []struct {
		name          string
		personaID     string
		structured    bool
		wantDeveloper string
	}{
		{name: "plaintext persona", personaID: testPersonaMikuID, wantDeveloper: "miku developer"},
		{name: "structured persona", personaID: testPersonaMikuID, structured: true, wantDeveloper: "miku structured developer"},
		{name: "default persona keeps base developer", personaID: "", wantDeveloper: testBaseDeveloperPrompt},
		{name: "unknown persona degrades to base developer", personaID: "unregistered", wantDeveloper: testBaseDeveloperPrompt},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			svc := newPersonaCatalogTestService(t, catalog)
			runtime := serviceAnswerRuntime{svc}
			meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID, PersonaID: tc.personaID, PersonaKnown: true}

			composer := runtime.NewPromptComposer(meta, svc.prompts, svc.userTemplates, svc.guard, svc.logger)

			if tc.structured {
				composer = runtime.NewStructuredPromptComposer(meta, svc.prompts, svc.userTemplates, svc.guard, svc.logger)
			}

			messages, err := composer.Compose(session.Session{}, "question")
			if err != nil {
				t.Fatalf("Compose() error = %v", err)
			}

			if len(messages) < 2 {
				t.Fatalf("messages = %d, want at least a system and developer message", len(messages))
			}

			if messages[1].Content != tc.wantDeveloper {
				t.Fatalf("developer message = %q, want %q", messages[1].Content, tc.wantDeveloper)
			}
		})
	}
}

func TestAnswerRuntimeComposerIgnoresPersonaWithoutCatalog(t *testing.T) {
	t.Parallel()

	svc := newPersonaCatalogTestService(t, nil)
	runtime := serviceAnswerRuntime{svc}
	meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID, PersonaID: testPersonaMikuID, PersonaKnown: true}

	messages, err := runtime.NewPromptComposer(meta, svc.prompts, svc.userTemplates, svc.guard, svc.logger).
		Compose(session.Session{}, "question")
	if err != nil {
		t.Fatalf("Compose() error = %v", err)
	}

	if messages[1].Content != testBaseDeveloperPrompt {
		t.Fatalf("developer message = %q, want the base developer prompt", messages[1].Content)
	}
}

func TestPersonaDeveloperPromptRejectsMissingInputs(t *testing.T) {
	t.Parallel()

	catalog := &stubPersonaCatalog{developer: map[string]string{testPersonaMikuID: "miku developer"}}
	svc := newPersonaCatalogTestService(t, catalog)

	tests := []struct {
		name string
		svc  *Service
		meta *types.MessageContext
		want string
	}{
		{name: "nil service", svc: nil, meta: &types.MessageContext{PersonaID: testPersonaMikuID}},
		{name: "nil meta", svc: svc, meta: nil},
		{name: "default persona", svc: svc, meta: &types.MessageContext{PersonaID: ""}},
		{name: "resolved persona", svc: svc, meta: &types.MessageContext{PersonaID: testPersonaMikuID}, want: "miku developer"},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			if got := personaDeveloperPrompt(tc.svc, tc.meta, false); got != tc.want {
				t.Fatalf("personaDeveloperPrompt() = %q, want %q", got, tc.want)
			}
		})
	}
}

func TestImageMetaFromMessageContextCopiesCompleteContext(t *testing.T) {
	t.Parallel()

	partition, ok := types.ResolveExecutionPartition(captureTestUserID, captureTestRoomID, captureTestThreadID, types.ExecutionLaneStandard)
	if !ok {
		t.Fatal("ResolveExecutionPartition() = false, want true")
	}

	want := &types.MessageContext{
		RoomID:                 captureTestRoomID,
		ThreadID:               captureTestThreadID,
		ActiveSessionID:        "active-session",
		SessionOriginThreadID:  "origin-thread",
		ThreadScope:            2,
		ObservedThreadID:       "observed-thread",
		ChatLogID:              "chat-log",
		RoomType:               "group",
		RoomLinkID:             "room-link",
		UserID:                 captureTestUserID,
		SenderName:             "sender",
		Mentions:               []types.IncomingMentionTarget{{UserID: "mentioned", Nickname: "nickname", At: []int{1}, Len: 2}},
		CanonicalMessageID:     "canonical-message",
		ThreadRepliesEnabled:   true,
		ThreadRepliesKnown:     true,
		PersonaID:              testPersonaSosukeID,
		PersonaKnown:           true,
		ExecutionPartition:     partition,
		ThreadFromChatLogGraft: true,
	}

	got := imageMetaFromMessageContext(want)

	if !reflect.DeepEqual(got, want) {
		t.Fatalf("imageMetaFromMessageContext() = %#v, want %#v", got, want)
	}

	if got == want {
		t.Fatal("imageMetaFromMessageContext() returned the input pointer")
	}

	got.Mentions[0].Nickname = "changed"
	got.Mentions[0].At[0] = 99

	if want.Mentions[0].Nickname != "nickname" || want.Mentions[0].At[0] != 1 {
		t.Fatal("imageMetaFromMessageContext() retained mutable mention aliases")
	}
}

func TestPersonaSwitchAppliesToTheNextAskThroughHandleIncoming(t *testing.T) {
	t.Parallel()

	const personaDeveloper = "역할: 하츠네 미쿠\n\npersona tail"

	catalog := &stubPersonaCatalog{
		developer:           map[string]string{testPersonaMikuID: personaDeveloper},
		structuredDeveloper: map[string]string{testPersonaMikuID: "structured " + personaDeveloper},
	}
	preferences := &stubUserPreferences{}
	generator := &stubGenerator{reply: testActionAnswer}
	svc := newTestService(
		t,
		&stubSessionStore{},
		preferences,
		generator,
		&stubReplier{},
		allowGuard{},
		nil,
		Options{PersonaPrompts: catalog},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!질문 페르소나 미쿠", Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID}})

	if preferences.setPersonaCalls != 1 || preferences.setPersonaArgs[0] != testPersonaMikuID {
		t.Fatalf("stored persona ids = %v, want [%q]", preferences.setPersonaArgs, testPersonaMikuID)
	}

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskHello, Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID}})

	if generator.calls != 1 {
		t.Fatalf("generator calls = %d, want 1 ask generation", generator.calls)
	}

	messages := generator.input.Messages
	if len(messages) < 2 {
		t.Fatalf("generated messages = %d, want a system and developer message", len(messages))
	}

	if messages[1].Content != personaDeveloper {
		t.Fatalf("developer message = %q, want the persona prompt", messages[1].Content)
	}

	for _, msg := range messages[2:] {
		if msg.Content == personaDeveloper {
			t.Fatal("persona prompt leaked outside the developer slot")
		}
	}
}
