package sessioncmd

import (
	"testing"

	stringutil "github.com/park285/shared-go/pkg/stringutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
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

			replier := &collectingReplier{}
			svc := newPartialServiceForTest(partialServiceForTest{
				irisClient: replier, messages: fixedModelTestMessages(t),
				defaultChatModel: configuredChatModel,
			})

			svc.HandleIncoming(t.Context(), &IncomingMessage{Text: input, RoomID: testRoomID, UserID: testUserID})
			assertSingleReply(t, replier.messages, "현재 모델: gpt-5.6-terra")
		})
	}
}

func TestModelHandlerReportsFixedStatusWithoutWrites(t *testing.T) {
	t.Parallel()

	replier := &collectingReplier{}
	svc := newPartialServiceForTest(partialServiceForTest{
		irisClient: replier, messages: fixedModelTestMessages(t), defaultChatModel: configuredChatModel,
	})
	controller := Controller{Deps: svc.Deps()}
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}

	controller.handleSessionModelCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionModel})

	assertSingleReply(t, replier.messages, "현재 모델: gpt-5.6-terra")
}

func TestLoadUserChatSettingsUsesFixedModelAndClearsTemperature(t *testing.T) {
	t.Parallel()

	temperature := 0.3
	svc := newPartialServiceForTest(partialServiceForTest{defaultChatModel: configuredChatModel})
	meta := &types.MessageContext{SessionModel: persistedLegacyModel, SessionTemperature: &temperature}

	(Controller{Deps: svc.Deps()}).loadUserChatSettings(t.Context(), meta)

	if meta.SessionModel != configuredChatModel || meta.SessionTemperature != nil {
		t.Fatalf("session overrides = model %q temperature %v", meta.SessionModel, meta.SessionTemperature)
	}
}

func TestHandleIncomingTemperatureCommandIgnored(t *testing.T) {
	t.Parallel()

	replier := &collectingReplier{}
	metrics := &stubMetrics{}
	svc := newPartialServiceForTest(partialServiceForTest{
		irisClient: replier, messages: fixedModelTestMessages(t), metrics: metrics,
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{Text: "!온도 0.7", RoomID: testRoomID, UserID: testUserID})

	if len(replier.messages) != 0 || metrics.ignored != 1 {
		t.Fatalf("replies/ignored = %v/%d", replier.messages, metrics.ignored)
	}
}

func TestPromptCacheKeyUsesFixedRuntimeModelAndIgnoresTemperature(t *testing.T) {
	t.Parallel()

	temperature := 0.7
	meta := &types.MessageContext{ActiveSessionID: "SID-CK", SessionModel: configuredChatModel, SessionTemperature: &temperature}
	got := promptCacheKey(meta)
	want := "kakao:" + stringutil.TruncatedLogHash("SID-CK:"+configuredChatModel)

	if got != want {
		t.Fatalf("promptCacheKey() = %q, want %q", got, want)
	}
}
