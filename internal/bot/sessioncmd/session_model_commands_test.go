package sessioncmd

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func TestHandleIncoming_ModelSetCommandRoutesThroughParser(t *testing.T) {
	memoryClient := &stubMemoryContextClient{}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		memory:               memoryClient,
		userLocker:           &fakeLocker{},
		irisClient:           replier,
		messages:             phase6TestMessages(t),
		defaultChatModel:     testModelGPT54,
		sessionAllowedModels: []string{testGeminiChatModel},
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{Text: "!모델 " + testGeminiChatModel, RoomID: testRoomID, UserID: testUserID})

	if memoryClient.chatSettings.Model != testGeminiChatModel {
		t.Fatalf("updatedModel = %q, want %q", memoryClient.chatSettings.Model, testGeminiChatModel)
	}

	assertSingleReply(t, replier.messages, "model_set "+shortModelGeminiPro)
}

func TestHandleIncoming_IgnoresNonNumericSessionSuffix(t *testing.T) {
	replier := &collectingReplier{}
	metrics := &stubMetrics{}

	svc := newPartialServiceForTest(partialServiceForTest{
		irisClient: replier,
		messages:   phase6TestMessages(t),
		metrics:    metrics,
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{Text: "!세션 " + testGeminiChatModel, RoomID: testRoomID, UserID: testUserID})

	assertNoReplies(t, replier.messages)

	if metrics.ignored != 1 {
		t.Fatalf("ignored = %d, want 1", metrics.ignored)
	}
}

func TestHandleSessionModelCommand_ShowCurrent(t *testing.T) {
	temp := 0.7
	memoryClient := &stubMemoryContextClient{chatSettings: UserChatSettings{Model: testGeminiChatModel, Temperature: &temp}}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		memory:               memoryClient,
		irisClient:           replier,
		messages:             phase6TestMessages(t),
		defaultChatModel:     testModelGPT54,
		sessionAllowedModels: []string{testGeminiChatModel, testModelGPT54Mini, testModelGPT54},
	})

	meta := &messageContext{RoomID: testRoomID, UserID: testUserID}

	(Controller{Deps: svc.Deps()}).handleSessionModelCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionModel})

	if len(replier.messages) != 1 {
		t.Fatalf("replies = %d, want 1", len(replier.messages))
	}

	got := replier.messages[0]
	if !strings.Contains(got, shortModelGeminiPro) {
		t.Fatalf("reply %q should contain user-facing model name", got)
	}

	if !strings.Contains(got, shortModelGeminiPro+", gpt-5.4-mini, gpt-5.4") {
		t.Fatalf("reply %q should contain user-facing available models", got)
	}
}

func TestHandleSessionModelCommand_DedupesUserFacingAvailableModels(t *testing.T) {
	memoryClient := &stubMemoryContextClient{chatSettings: UserChatSettings{Model: testModelGPT54Mini}}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		memory:           memoryClient,
		irisClient:       replier,
		messages:         phase6TestMessages(t),
		defaultChatModel: testModelGPT54,
		sessionAllowedModels: []string{
			testModelGPT54Mini,
			testModelGPT54Mini,
			testModelGPT54,
		},
	})

	meta := &messageContext{RoomID: testRoomID, UserID: testUserID}
	(Controller{Deps: svc.Deps()}).handleSessionModelCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionModel})

	if len(replier.messages) != 1 {
		t.Fatalf("replies = %d, want 1", len(replier.messages))
	}

	got := replier.messages[0]
	if strings.Contains(got, "gpt-5.4-mini, gpt-5.4-mini") {
		t.Fatalf("reply %q should not contain duplicated user-facing available models", got)
	}

	if !strings.Contains(got, "available gpt-5.4-mini, gpt-5.4") {
		t.Fatalf("reply %q should contain deduped available-model list", got)
	}
}

func TestHandleSessionModelCommand_DefaultModel(t *testing.T) {
	reply := runSessionModelCommand(t, "")
	if !strings.Contains(reply, testModelGPT54) {
		t.Fatalf("reply %q should contain default model name", reply)
	}

	if strings.Contains(reply, "기본값") {
		t.Fatalf("reply %q should not expose placeholder default label", reply)
	}
}

func TestHandleSessionModelCommand_UsesGeminiAlias(t *testing.T) {
	reply := runSessionModelCommand(t, "gemini-3.1-pro-preview")
	if !strings.Contains(reply, shortModelGeminiPro) {
		t.Fatalf("reply %q should use Gemini alias", reply)
	}
}

func TestHandleSessionModelCommand_UsesKimiAlias(t *testing.T) {
	reply := runSessionModelCommand(t, testKimiChatModel)
	if !strings.Contains(reply, shortModelKimi26) {
		t.Fatalf("reply %q should use Kimi alias", reply)
	}
}

func TestHandleSessionModelSetCommand_Success(t *testing.T) {
	memoryClient := &stubMemoryContextClient{}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		memory:               memoryClient,
		userLocker:           &fakeLocker{},
		irisClient:           replier,
		messages:             phase6TestMessages(t),
		sessionAllowedModels: []string{testGeminiChatModel, testModelGPT54Mini},
	})

	meta := &messageContext{RoomID: testRoomID, UserID: testUserID}

	(Controller{Deps: svc.Deps()}).handleSessionModelSetCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionModelSet, Prompt: testGeminiChatModel})

	if memoryClient.chatSetCalls == 0 {
		t.Fatal("SetChatSettings was not called")
	}

	if memoryClient.chatSettings.Model != testGeminiChatModel {
		t.Fatalf("updatedModel = %q, want %q", memoryClient.chatSettings.Model, testGeminiChatModel)
	}

	assertSingleReply(t, replier.messages, "model_set "+shortModelGeminiPro)
}

// P6-2: 대소문자 무관 입력이 allowlist canonical 값으로 정규화되는지 검증.
func TestHandleSessionModelSetCommand_CaseInsensitive(t *testing.T) {
	assertSessionModelSetAliasMapsToCanonical(t, "GPT-5.4-MINI", testModelGPT54Mini)
}

func TestHandleSessionModelSetCommand_AcceptsNormalizedGPTVariant(t *testing.T) {
	assertSessionModelSetAliasMapsToCanonical(t, "gpt 5.4 mini", testModelGPT54Mini)
}

func TestHandleSessionModelSetCommand_AcceptsGPT55ConvenienceAliases(t *testing.T) {
	for _, input := range []string{"gpt5.5", "gpt55", "5.5", "55"} {
		t.Run(input, func(t *testing.T) {
			assertSessionModelSetAliasMapsToCanonical(t, input, "gpt-5.5")
		})
	}
}

func TestHandleSessionModelSetCommand_AcceptsKimiAlias(t *testing.T) {
	assertSessionModelSetAliasMapsToCanonical(t, "kimi-2.6", testKimiChatModel)
}

func TestHandleSessionModelSetCommand_AcceptsKimiConvenienceAliases(t *testing.T) {
	for _, input := range []string{"kimi2.6", "kimi26", "k2.6", "k26", "kimi"} {
		t.Run(input, func(t *testing.T) {
			assertSessionModelSetAliasMapsToCanonical(t, input, testKimiChatModel)
		})
	}
}

func TestHandleSessionModelSetCommand_NotAllowed(t *testing.T) {
	memoryClient := &stubMemoryContextClient{}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		memory:               memoryClient,
		irisClient:           replier,
		messages:             phase6TestMessages(t),
		sessionAllowedModels: []string{testGeminiChatModel},
	})

	meta := &messageContext{RoomID: testRoomID, UserID: testUserID}

	(Controller{Deps: svc.Deps()}).handleSessionModelSetCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionModelSet, Prompt: "unknown-model"})

	if memoryClient.chatSetCalls != 0 {
		t.Fatal("SetChatSettings should not be called for disallowed model")
	}

	assertSingleReply(t, replier.messages, "model_not_allowed "+shortModelGeminiPro)
}

func TestHandleSessionModelSetCommand_AcceptsRawGeminiModelName(t *testing.T) {
	memoryClient := &stubMemoryContextClient{}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		memory:               memoryClient,
		userLocker:           &fakeLocker{},
		irisClient:           replier,
		messages:             phase6TestMessages(t),
		sessionAllowedModels: []string{testGeminiChatModel},
	})

	meta := &messageContext{RoomID: testRoomID, UserID: testUserID}

	(Controller{Deps: svc.Deps()}).handleSessionModelSetCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionModelSet, Prompt: testGeminiChatModel})

	if memoryClient.chatSettings.Model != testGeminiChatModel {
		t.Fatalf("updatedModel = %q, want %q", memoryClient.chatSettings.Model, testGeminiChatModel)
	}

	assertSingleReply(t, replier.messages, "model_set "+shortModelGeminiPro)
}

func TestHandleSessionModelSetCommand_Disabled(t *testing.T) {
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		memory:               &stubMemoryContextClient{},
		irisClient:           replier,
		messages:             phase6TestMessages(t),
		sessionAllowedModels: nil, // 비활성화
	})

	meta := &messageContext{RoomID: testRoomID, UserID: testUserID}

	(Controller{Deps: svc.Deps()}).handleSessionModelSetCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionModelSet, Prompt: testGeminiChatModel})

	assertSingleReply(t, replier.messages, "model_disabled")
}

func TestHandleSessionModelResetCommand_Success(t *testing.T) {
	model := testGeminiChatModel
	memoryClient := &stubMemoryContextClient{chatSettings: UserChatSettings{Model: model}}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		memory:     memoryClient,
		userLocker: &fakeLocker{},
		irisClient: replier,
		messages:   phase6TestMessages(t),
		metrics:    &stubMetrics{},
	})

	meta := &messageContext{RoomID: testRoomID, UserID: testUserID}

	(Controller{Deps: svc.Deps()}).handleSessionModelResetCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionModelReset})

	if memoryClient.chatSetCalls == 0 || memoryClient.chatSettings.Model != "" {
		t.Fatalf("SetChatSettings should clear model, got calls=%d model=%q", memoryClient.chatSetCalls, memoryClient.chatSettings.Model)
	}

	assertSingleReply(t, replier.messages, "model_reset")
}

// --- Phase 6: !온도 제거 테스트 ---

func TestHandleIncoming_TemperatureCommandIgnored(t *testing.T) {
	memoryClient := &stubMemoryContextClient{}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		memory:     memoryClient,
		userLocker: &fakeLocker{},
		irisClient: replier,
		messages:   phase6TestMessages(t),
		metrics:    &stubMetrics{},
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{Text: "!온도 0.7", RoomID: testRoomID, UserID: testUserID})

	if memoryClient.chatSetCalls != 0 {
		t.Fatalf("SetChatSettings calls = %d, want 0", memoryClient.chatSetCalls)
	}

	if len(replier.messages) != 0 {
		t.Fatalf("replies = %v, want none", replier.messages)
	}
}

// --- Phase 6: promptCacheKey + model 테스트 ---

func TestPromptCacheKey_IgnoresTemperature(t *testing.T) {
	temp := 0.7
	meta := &messageContext{
		ActiveSessionID:    "SID-CK",
		SessionModel:       "gemini-3.1-pro-preview",
		SessionTemperature: &temp,
	}

	got := promptCacheKey(meta)
	want := "kakao:" + truncatedHash("SID-CK:gemini-3.1-pro-preview")

	if got != want {
		t.Fatalf("promptCacheKey() = %q, want %q", got, want)
	}
}

func TestPromptCacheKey_WithModelOnly(t *testing.T) {
	meta := &messageContext{
		ActiveSessionID: "SID-CK",
		SessionModel:    testModelGPT54,
	}

	got := promptCacheKey(meta)
	want := "kakao:" + truncatedHash("SID-CK:gpt-5.4")

	if got != want {
		t.Fatalf("promptCacheKey() = %q, want %q", got, want)
	}
}

func TestHandleSessionModelCommand_IgnoresDisallowedStoredModel(t *testing.T) {
	replier := &collectingReplier{}
	memoryClient := &stubMemoryContextClient{chatSettings: UserChatSettings{Model: "gemini-claude-opus-4-6-thinking"}}

	svc := newPartialServiceForTest(partialServiceForTest{
		memory:               memoryClient,
		irisClient:           replier,
		messages:             phase6TestMessages(t),
		defaultChatModel:     testModelGPT54,
		sessionAllowedModels: []string{testModelGPT54, testModelGPT54Mini, testGeminiChatModel},
	})

	meta := &messageContext{RoomID: testRoomID, UserID: testUserID}
	(Controller{Deps: svc.Deps()}).handleSessionModelCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionModel})

	if len(replier.messages) != 1 {
		t.Fatalf("replies = %d, want 1", len(replier.messages))
	}

	got := replier.messages[0]
	if strings.Contains(got, "gemini-claude-opus-4-6-thinking") {
		t.Fatalf("reply %q should not expose disallowed stored model", got)
	}

	if !strings.Contains(got, testModelGPT54) {
		t.Fatalf("reply %q should fall back to default allowed model", got)
	}
}
