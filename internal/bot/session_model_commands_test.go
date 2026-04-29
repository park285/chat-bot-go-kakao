package bot

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestHandleIncoming_ModelSetCommandRoutesThroughParser(t *testing.T) {
	memoryClient := &stubMemoryContextClient{}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		memory:               memoryClient,
		userLocker:           &fakeLocker{},
		irisClient:           replier,
		messages:             phase6TestMessages(t),
		defaultChatModel:     "gpt-5.4",
		sessionAllowedModels: []string{testGeminiChatModel},
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{Text: "!모델 " + testGeminiChatModel, RoomID: "room1", UserID: "user1"})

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

	svc.HandleIncoming(t.Context(), &IncomingMessage{Text: "!세션 " + testGeminiChatModel, RoomID: "room1", UserID: "user1"})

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
		defaultChatModel:     "gpt-5.4",
		sessionAllowedModels: []string{testGeminiChatModel, "gpt-5.4-mini", "gpt-5.4"},
	})

	meta := &messageContext{roomID: "room1", userID: "user1"}

	(sessionController{svc}).handleSessionModelCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionModel})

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
	memoryClient := &stubMemoryContextClient{chatSettings: UserChatSettings{Model: "gpt-5.4-mini"}}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		memory:           memoryClient,
		irisClient:       replier,
		messages:         phase6TestMessages(t),
		defaultChatModel: "gpt-5.4",
		sessionAllowedModels: []string{
			"gpt-5.4-mini",
			"gpt-5.4-mini",
			"gpt-5.4",
		},
	})

	meta := &messageContext{roomID: "room1", userID: "user1"}
	(sessionController{svc}).handleSessionModelCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionModel})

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
	if !strings.Contains(reply, "gpt-5.4") {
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
		sessionAllowedModels: []string{testGeminiChatModel, "gpt-5.4-mini"},
	})

	meta := &messageContext{roomID: "room1", userID: "user1"}

	(sessionController{svc}).handleSessionModelSetCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionModelSet, Prompt: testGeminiChatModel})

	if memoryClient.chatSetCalls == 0 {
		t.Fatal("SetChatSettings was not called")
	}

	if memoryClient.chatSettings.Model != testGeminiChatModel {
		t.Fatalf("updatedModel = %q, want %q", memoryClient.chatSettings.Model, testGeminiChatModel)
	}

	assertSingleReply(t, replier.messages, "model_set "+shortModelGeminiPro)
}

// P6-2: 대소문자 무관 입력이 allowlist canonical 값으로 정규화되는지 검증
func TestHandleSessionModelSetCommand_CaseInsensitive(t *testing.T) {
	assertSessionModelSetAliasMapsToCanonical(t, "GPT-5.4-MINI", "gpt-5.4-mini")
}

func TestHandleSessionModelSetCommand_AcceptsNormalizedGPTVariant(t *testing.T) {
	assertSessionModelSetAliasMapsToCanonical(t, "gpt 5.4 mini", "gpt-5.4-mini")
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

	meta := &messageContext{roomID: "room1", userID: "user1"}

	(sessionController{svc}).handleSessionModelSetCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionModelSet, Prompt: "unknown-model"})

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

	meta := &messageContext{roomID: "room1", userID: "user1"}

	(sessionController{svc}).handleSessionModelSetCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionModelSet, Prompt: testGeminiChatModel})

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

	meta := &messageContext{roomID: "room1", userID: "user1"}

	(sessionController{svc}).handleSessionModelSetCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionModelSet, Prompt: testGeminiChatModel})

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

	meta := &messageContext{roomID: "room1", userID: "user1"}

	(sessionController{svc}).handleSessionModelResetCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionModelReset})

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

	svc.HandleIncoming(t.Context(), &IncomingMessage{Text: "!온도 0.7", RoomID: "room1", UserID: "user1"})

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
		activeSessionID:    "SID-CK",
		sessionModel:       "gemini-3.1-pro-preview",
		sessionTemperature: &temp,
	}

	got := promptCacheKey(meta)
	want := "kakao:" + truncatedHash("SID-CK:gemini-3.1-pro-preview")

	if got != want {
		t.Fatalf("promptCacheKey() = %q, want %q", got, want)
	}
}

func TestPromptCacheKey_WithModelOnly(t *testing.T) {
	meta := &messageContext{
		activeSessionID: "SID-CK",
		sessionModel:    "gpt-5.4",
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
		defaultChatModel:     "gpt-5.4",
		sessionAllowedModels: []string{"gpt-5.4", "gpt-5.4-mini", testGeminiChatModel},
	})

	meta := &messageContext{roomID: "room1", userID: "user1"}
	(sessionController{svc}).handleSessionModelCommand(t.Context(), meta, ParsedCommand{Kind: CommandSessionModel})

	if len(replier.messages) != 1 {
		t.Fatalf("replies = %d, want 1", len(replier.messages))
	}

	got := replier.messages[0]
	if strings.Contains(got, "gemini-claude-opus-4-6-thinking") {
		t.Fatalf("reply %q should not expose disallowed stored model", got)
	}

	if !strings.Contains(got, "gpt-5.4") {
		t.Fatalf("reply %q should fall back to default allowed model", got)
	}
}

func TestPromptCacheKey_TemperaturesShareSameKey(t *testing.T) {
	t1 := 0.701
	t2 := 0.704

	meta1 := &messageContext{activeSessionID: "SID-CK", sessionTemperature: &t1}
	meta2 := &messageContext{activeSessionID: "SID-CK", sessionTemperature: &t2}

	key1 := promptCacheKey(meta1)
	key2 := promptCacheKey(meta2)

	if key1 != key2 {
		t.Fatalf("temperature should not affect cache keys: %q vs %q", key1, key2)
	}
}

// --- P6-6: metadata → messageContext → CompletionRequest 통합 경로 검증 ---

func TestLoadSessionThreadFromMetadata_IgnoresStoredModelAndTemperature(t *testing.T) {
	temp := 1.2
	repo := &stubMetadataRepoForModelTemp{
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			metas: []session.SessionMetadata{{
				SessionID:   "SID-INT",
				ThreadID:    "origin-thread",
				Model:       "claude-opus-4.6",
				Temperature: &temp,
			}},
		},
	}

	svc := newPartialServiceForTest(partialServiceForTest{metadataRepo: repo})
	meta := &messageContext{threadID: "webhook-thread"}

	(sessionController{svc}).loadSessionThreadFromMetadata(t.Context(), meta, "SID-INT")

	if meta.activeThreadID != "origin-thread" {
		t.Fatalf("activeThreadID = %q, want %q", meta.activeThreadID, "origin-thread")
	}

	if meta.sessionModel != "" {
		t.Fatalf("sessionModel = %q, want empty", meta.sessionModel)
	}

	if meta.sessionTemperature != nil {
		t.Fatalf("sessionTemperature = %v, want nil", meta.sessionTemperature)
	}

	// promptCacheKey는 별도 user chat settings가 없으면 session_id만 반영한다.
	meta.activeSessionID = "SID-INT"

	key := promptCacheKey(meta)
	want := "kakao:" + truncatedHash("SID-INT")

	if key != want {
		t.Fatalf("promptCacheKey() = %q, want %q", key, want)
	}
}

// --- collectingReplier (테스트용) ---
