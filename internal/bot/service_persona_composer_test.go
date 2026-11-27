package bot

import (
	"reflect"
	"strings"
	"testing"

	"github.com/park285/iris-client-go/v6/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/persona"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type stubPersonaCatalog struct {
	structuredDeveloper map[string]persona.DeveloperParts
}

func (s *stubPersonaCatalog) StructuredDeveloper(id string) (persona.DeveloperParts, bool) {
	parts, ok := s.structuredDeveloper[id]

	return parts, ok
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

func testPersonaDeveloperParts(t *testing.T, identity string) persona.DeveloperParts {
	t.Helper()

	store := testPrompts(t)

	developer, err := store.Static("bot.structured.developer")
	if err != nil {
		t.Fatalf("Static(%q) error = %v", "bot.structured.developer", err)
	}

	shared, err := persona.ValidateSharedDeveloper(developer)
	if err != nil {
		t.Fatalf("ValidateSharedDeveloper(%q) error = %v", "bot.structured.developer", err)
	}

	return persona.DeveloperParts{Identity: identity, Shared: shared}
}

func serviceSharedDeveloper(t *testing.T, svc *Service) string {
	t.Helper()

	developer, err := svc.prompts.Static("bot.structured.developer")
	if err != nil {
		t.Fatalf("Static(%q) error = %v", "bot.structured.developer", err)
	}

	shared, err := persona.ValidateSharedDeveloper(developer)
	if err != nil {
		t.Fatalf("ValidateSharedDeveloper(%q) error = %v", "bot.structured.developer", err)
	}

	return shared
}

func assertComposedDeveloperParts(t *testing.T, messages []ai.Message, want persona.DeveloperParts) {
	t.Helper()

	if len(messages) < 2 {
		t.Fatalf("messages = %d, want system and developer messages", len(messages))
	}

	if messages[1].Role != ai.MessageRoleDeveloper || messages[1].Content != want.Shared {
		t.Fatalf("shared developer message = %#v, want %q", messages[1], want.Shared)
	}

	identityIndex := -1

	for i := 2; i < len(messages); i++ {
		if messages[i].Role == ai.MessageRoleDeveloper && messages[i].Content == want.Identity {
			identityIndex = i
			break
		}
	}

	if identityIndex < 0 {
		t.Fatalf("developer identity %q was not emitted after shared instructions", want.Identity)
	}

	merged := strings.TrimSpace(want.Identity) + "\n\n" + strings.TrimSpace(want.Shared)

	for _, message := range messages[1:] {
		if message.Role == ai.MessageRoleDeveloper && message.Content == merged {
			t.Fatal("persona identity and shared instructions were reconstructed into one prompt")
		}
	}
}

func TestAnswerRuntimeComposersGraftPersonaDeveloperPrompt(t *testing.T) {
	t.Parallel()

	defaultParts := testPersonaDeveloperParts(t, "default kapubot identity")
	mikuParts := testPersonaDeveloperParts(t, "miku structured identity")

	catalog := &stubPersonaCatalog{
		structuredDeveloper: map[string]persona.DeveloperParts{
			persona.DefaultID: defaultParts,
			testPersonaMikuID: mikuParts,
		},
	}

	tests := []struct {
		name      string
		personaID string
		wantParts persona.DeveloperParts
	}{
		{
			name:      "structured persona",
			personaID: testPersonaMikuID,
			wantParts: mikuParts,
		},
		{
			name:      "default persona resolves default anchor",
			personaID: persona.DefaultID,
			wantParts: defaultParts,
		},
		{
			name:      "unknown persona falls back to default anchor",
			personaID: "unregistered",
			wantParts: defaultParts,
		},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			svc := newPersonaCatalogTestService(t, catalog)
			runtime := serviceRuntime{svc}
			meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID, PersonaID: tc.personaID, PersonaKnown: true}

			composer := runtime.NewStructuredPromptComposer(meta, svc.prompts, svc.guard, svc.logger)

			messages, err := composer.Compose(session.Session{}, "question")
			if err != nil {
				t.Fatalf("Compose() error = %v", err)
			}

			assertComposedDeveloperParts(t, messages, tc.wantParts)
		})
	}
}

func TestAnswerRuntimeComposerIgnoresPersonaWithoutCatalog(t *testing.T) {
	t.Parallel()

	svc := newPersonaCatalogTestService(t, nil)
	runtime := serviceRuntime{svc}
	meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID, PersonaID: testPersonaMikuID, PersonaKnown: true}

	messages, err := runtime.NewStructuredPromptComposer(meta, svc.prompts, svc.guard, svc.logger).
		Compose(session.Session{}, "question")
	if err != nil {
		t.Fatalf("Compose() error = %v", err)
	}

	wantShared := serviceSharedDeveloper(t, svc)
	if len(messages) < 2 || messages[1].Role != ai.MessageRoleDeveloper || messages[1].Content != wantShared {
		t.Fatalf("shared developer message = %#v, want %q", messages, wantShared)
	}
}

func TestPersonaDeveloperPartsRejectsMissingInputs(t *testing.T) {
	t.Parallel()

	defaultParts := testPersonaDeveloperParts(t, "default identity")
	mikuParts := testPersonaDeveloperParts(t, "miku identity")
	catalog := &stubPersonaCatalog{structuredDeveloper: map[string]persona.DeveloperParts{
		persona.DefaultID: defaultParts,
		testPersonaMikuID: mikuParts,
	}}
	svc := newPersonaCatalogTestService(t, catalog)

	tests := []struct {
		name string
		svc  *Service
		meta *types.MessageContext
		want persona.DeveloperParts
	}{
		{name: "nil meta uses default", svc: svc, meta: nil, want: defaultParts},
		{name: "default persona", svc: svc, meta: &types.MessageContext{PersonaID: ""}, want: defaultParts},
		{name: "resolved persona", svc: svc, meta: &types.MessageContext{PersonaID: testPersonaMikuID}, want: mikuParts},
		{name: "unknown persona falls back to default", svc: svc, meta: &types.MessageContext{PersonaID: "unknown"}, want: defaultParts},
		{name: "nil catalog", svc: newPersonaCatalogTestService(t, nil), meta: &types.MessageContext{PersonaID: testPersonaMikuID}},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			if got := personaDeveloperParts(tc.svc, tc.meta); got != tc.want {
				t.Fatalf("personaDeveloperParts() = %+v, want %+v", got, tc.want)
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

	const personaIdentity = "역할: 하츠네 미쿠로 행동하는 대화형 비서"

	structuredParts := testPersonaDeveloperParts(t, "structured "+personaIdentity)
	catalog := &stubPersonaCatalog{
		structuredDeveloper: map[string]persona.DeveloperParts{testPersonaMikuID: {
			Identity: structuredParts.Identity,
			Shared:   structuredParts.Shared,
		}},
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
	assertComposedDeveloperParts(t, messages, structuredParts)
}
