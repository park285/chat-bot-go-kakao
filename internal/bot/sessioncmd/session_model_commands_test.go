package sessioncmd

import (
	"testing"

	stringutil "github.com/park285/shared-go/pkg/stringutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

const persistedLegacyModel = "grok-4.5"

func fixedModelTestMessages(t *testing.T) *messageprovider.Provider {
	t.Helper()

	provider, err := messageprovider.NewFromYAML(`
bot:
  session:
    model_fixed: "현재 모델: {Model}"
    errors:
      unavailable: "session_unavailable"
  errors:
    generation_failed: "generation_failed"
    already_processing: "already_processing"
`)
	if err != nil {
		t.Fatalf("NewFromYAML() error = %v", err)
	}

	return provider
}

func TestHandleIncomingModelFormsAreReadOnly(t *testing.T) {
	t.Parallel()

	for _, input := range []string{"!모델", "!모델 gpt-5.6-luna", "!모델 " + persistedLegacyModel, "!모델 리셋"} {
		t.Run(input, func(t *testing.T) {
			t.Parallel()

			memoryClient := &stubMemoryContextClient{chatSettings: UserChatSettings{Model: persistedLegacyModel}}
			replier := &collectingReplier{}
			svc := newPartialServiceForTest(partialServiceForTest{
				memory: memoryClient, irisClient: replier, messages: fixedModelTestMessages(t),
				defaultChatModel: fixedChatModel,
			})

			svc.HandleIncoming(t.Context(), &IncomingMessage{Text: input, RoomID: testRoomID, UserID: testUserID})
			assertSingleReply(t, replier.messages, "현재 모델: gpt-5.6-terra")

			if memoryClient.chatSetCalls != 0 {
				t.Fatalf("SetChatSettings calls = %d, want 0", memoryClient.chatSetCalls)
			}
		})
	}
}

func TestModelHandlerReportsFixedStatusWithoutWrites(t *testing.T) {
	t.Parallel()

	memoryClient := &stubMemoryContextClient{chatSettings: UserChatSettings{Model: persistedLegacyModel}}
	replier := &collectingReplier{}
	svc := newPartialServiceForTest(partialServiceForTest{
		memory: memoryClient, irisClient: replier, messages: fixedModelTestMessages(t), defaultChatModel: fixedChatModel,
	})
	controller := Controller{Deps: svc.Deps()}
	meta := &messageContext{RoomID: testRoomID, UserID: testUserID}

	controller.handleSessionModelCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionModel})

	assertSingleReply(t, replier.messages, "현재 모델: gpt-5.6-terra")

	if memoryClient.chatSetCalls != 0 {
		t.Fatalf("SetChatSettings calls = %d, want 0", memoryClient.chatSetCalls)
	}
}

func TestLoadUserChatSettingsIgnoresPersistedModelAndTemperature(t *testing.T) {
	t.Parallel()

	temperature := 0.3
	memoryClient := &stubMemoryContextClient{chatSettings: UserChatSettings{Model: persistedLegacyModel, Temperature: &temperature}}
	svc := newPartialServiceForTest(partialServiceForTest{memory: memoryClient, defaultChatModel: fixedChatModel})
	meta := &messageContext{SessionModel: persistedLegacyModel, SessionTemperature: &temperature}

	(Controller{Deps: svc.Deps()}).loadUserChatSettings(t.Context(), meta)

	if meta.SessionModel != fixedChatModel || meta.SessionTemperature != nil {
		t.Fatalf("session overrides = model %q temperature %v", meta.SessionModel, meta.SessionTemperature)
	}

	if memoryClient.chatSetCalls != 0 {
		t.Fatalf("SetChatSettings calls = %d, want 0", memoryClient.chatSetCalls)
	}
}

func TestHandleIncomingTemperatureCommandIgnored(t *testing.T) {
	t.Parallel()

	memoryClient := &stubMemoryContextClient{}
	replier := &collectingReplier{}
	metrics := &stubMetrics{}
	svc := newPartialServiceForTest(partialServiceForTest{
		memory: memoryClient, irisClient: replier, messages: fixedModelTestMessages(t), metrics: metrics,
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{Text: "!온도 0.7", RoomID: testRoomID, UserID: testUserID})

	if memoryClient.chatSetCalls != 0 || len(replier.messages) != 0 || metrics.ignored != 1 {
		t.Fatalf("writes/replies/ignored = %d/%v/%d", memoryClient.chatSetCalls, replier.messages, metrics.ignored)
	}
}

func TestPromptCacheKeyUsesFixedRuntimeModelAndIgnoresTemperature(t *testing.T) {
	t.Parallel()

	temperature := 0.7
	meta := &messageContext{ActiveSessionID: "SID-CK", SessionModel: fixedChatModel, SessionTemperature: &temperature}
	got := promptCacheKey(meta)
	want := "kakao:" + stringutil.TruncatedLogHash("SID-CK:"+fixedChatModel)

	if got != want {
		t.Fatalf("promptCacheKey() = %q, want %q", got, want)
	}
}
