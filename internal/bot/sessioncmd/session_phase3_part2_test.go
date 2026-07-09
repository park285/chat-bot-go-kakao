package sessioncmd

import (
	"context"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

func phase5TestMessages(t *testing.T) *messageprovider.Provider {
	t.Helper()

	p, err := messageprovider.NewFromYAML(`
bot:
  session:
    pin_done: "pinned {Seq}"
    unpin_done: "unpinned {Seq}"
    errors:
      unavailable: "session_unavailable"
      not_found: "session_not_found"
      invalid_number: "invalid_number"
      pinned_limit: "pinned_limit {Max}"
  errors:
    generation_failed: "generation_failed"
    already_processing: "already_processing"
`)
	if err != nil {
		t.Fatalf("NewFromYAML() error = %v", err)
	}

	return p
}

type stubMetadataRepoForModelTemp struct {
	stubMetadataRepoForResolve

	updateModelCalled bool
	updatedModel      string
	updateTempCalled  bool
	updatedTemp       *float64
}

func (r *stubMetadataRepoForModelTemp) UpdateModel(_ context.Context, _, model string) error {
	r.updateModelCalled = true
	r.updatedModel = model

	return nil
}

func (r *stubMetadataRepoForModelTemp) UpdateTemperature(_ context.Context, _ string, temp *float64) error {
	r.updateTempCalled = true
	r.updatedTemp = temp

	return nil
}

func phase6TestMessages(t *testing.T) *messageprovider.Provider {
	t.Helper()

	p, err := messageprovider.NewFromYAML(`
bot:
  session:
    model_current: "current_model {Model} default {Default}"
    model_available: "available {Models}"
    model_set: "model_set {Model}"
    model_reset: "model_reset"
    model_disabled: "model_disabled"
    model_default_label: "기본값"
    model_system_default: "기본값"
    errors:
      unavailable: "session_unavailable"
      model_not_allowed: "model_not_allowed {Models}"
  errors:
    generation_failed: "generation_failed"
    already_processing: "already_processing"
`)
	if err != nil {
		t.Fatalf("NewFromYAML() error = %v", err)
	}

	return p
}

// --- Phase 6: !모델 테스트 ---

func runSessionModelCommand(t *testing.T, model string) string {
	t.Helper()

	memoryClient := &stubMemoryContextClient{chatSettings: UserChatSettings{Model: model}}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		memory:           memoryClient,
		irisClient:       replier,
		messages:         phase6TestMessages(t),
		defaultChatModel: testModelGPT54,
		sessionAllowedModels: []string{
			testModelGPT54,
			testModelGPT54Mini,
			testGeminiChatModel,
			testKimiChatModel,
			testGrokChatModel,
		},
	})

	meta := &messageContext{RoomID: testRoomID, UserID: testUserID}
	(Controller{Deps: svc.Deps()}).handleSessionModelCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionModel})

	if len(replier.messages) != 1 {
		t.Fatalf("replies = %d, want 1", len(replier.messages))
	}

	return replier.messages[0]
}

func assertSessionModelSetAliasMapsToCanonical(t *testing.T, input, want string) {
	t.Helper()

	memoryClient := &stubMemoryContextClient{}
	replier := &collectingReplier{}

	var allowedModels []string

	switch want {
	case testModelGPT54Mini:
		allowedModels = []string{testModelGPT54Mini}
	case testKimiChatModel:
		allowedModels = []string{testKimiChatModel}
	default:
		allowedModels = []string{want}
	}

	svc := newPartialServiceForTest(partialServiceForTest{
		memory:               memoryClient,
		userLocker:           &fakeLocker{},
		irisClient:           replier,
		messages:             phase6TestMessages(t),
		sessionAllowedModels: allowedModels,
	})

	meta := &messageContext{RoomID: testRoomID, UserID: testUserID}

	(Controller{Deps: svc.Deps()}).handleSessionModelSetCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionModelSet, Prompt: input})

	if memoryClient.chatSettings.Model != want {
		t.Fatalf("updatedModel = %q, want canonical %q", memoryClient.chatSettings.Model, want)
	}
}

type collectingReplier struct {
	messages []string
}

func (r *collectingReplier) SendReply(_ context.Context, cmd ReplyCommand) error {
	r.messages = append(r.messages, cmd.Message)

	return nil
}
