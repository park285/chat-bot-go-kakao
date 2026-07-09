package sessioncmd

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestHandleSessionModelSetCommand_AcceptsGPT56ConvenienceAliases(t *testing.T) {
	cases := []struct {
		canonical string
		inputs    []string
	}{
		{"gpt-5.6-sol", []string{"gpt5.6-sol", "gpt56sol", "56sol", "sol", "gpt-5.6", "gpt5.6", "5.6", "56"}},
		{"gpt-5.6-terra", []string{"gpt5.6-terra", "gpt56terra", "56terra", "terra"}},
		{"gpt-5.6-luna", []string{"gpt5.6-luna", "gpt56luna", "56luna", "luna"}},
	}

	for _, tc := range cases {
		for _, input := range tc.inputs {
			t.Run(tc.canonical+"/"+input, func(t *testing.T) {
				assertSessionModelSetAliasMapsToCanonical(t, input, tc.canonical)
			})
		}
	}
}

func TestHandleSessionModelSetCommand_AcceptsGrokConvenienceAliases(t *testing.T) {
	for _, input := range []string{"grok-4.5", "GROK-4.5", "grok4.5", "grok45", "grok", "그록", "그록 4.5", "그록45"} {
		t.Run(input, func(t *testing.T) {
			assertSessionModelSetAliasMapsToCanonical(t, input, testGrokChatModel)
		})
	}
}

func TestHandleSessionModelSetCommand_SharedGPT56AliasRequiresSol(t *testing.T) {
	memoryClient := &stubMemoryContextClient{}
	replier := &collectingReplier{}

	svc := newPartialServiceForTest(partialServiceForTest{
		memory:               memoryClient,
		irisClient:           replier,
		messages:             phase6TestMessages(t),
		sessionAllowedModels: []string{"gpt-5.6-terra", "gpt-5.6-luna"},
	})

	meta := &messageContext{RoomID: testRoomID, UserID: testUserID}

	for _, input := range []string{"5.6", "56", "gpt-5.6", "sol"} {
		(Controller{Deps: svc.Deps()}).handleSessionModelSetCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandSessionModelSet, Prompt: input})
	}

	if memoryClient.chatSetCalls != 0 {
		t.Fatalf("SetChatSettings calls = %d, want 0 for sol-only aliases without sol in allowlist", memoryClient.chatSetCalls)
	}

	for _, got := range replier.messages {
		if !strings.Contains(got, "model_not_allowed") {
			t.Fatalf("reply %q should be model_not_allowed", got)
		}
	}
}

func TestHandleSessionModelCommand_UsesGrokAlias(t *testing.T) {
	reply := runSessionModelCommand(t, testGrokChatModel)
	if !strings.Contains(reply, shortModelGrok45) {
		t.Fatalf("reply %q should use Grok alias", reply)
	}
}

func TestPromptCacheKey_TemperaturesShareSameKey(t *testing.T) {
	t1 := 0.701
	t2 := 0.704

	meta1 := &messageContext{ActiveSessionID: "SID-CK", SessionTemperature: &t1}
	meta2 := &messageContext{ActiveSessionID: "SID-CK", SessionTemperature: &t2}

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
				ThreadID:    testOriginThread,
				Model:       "claude-opus-4.6",
				Temperature: &temp,
			}},
		},
	}

	svc := newPartialServiceForTest(partialServiceForTest{metadataRepo: repo})
	meta := &messageContext{ThreadID: testWebhookThread}

	(Controller{Deps: svc.Deps()}).loadSessionThreadFromMetadata(t.Context(), meta, "SID-INT")

	if meta.ActiveThreadID != testOriginThread {
		t.Fatalf("activeThreadID = %q, want %q", meta.ActiveThreadID, testOriginThread)
	}

	if meta.SessionModel != "" {
		t.Fatalf("sessionModel = %q, want empty", meta.SessionModel)
	}

	if meta.SessionTemperature != nil {
		t.Fatalf("sessionTemperature = %v, want nil", meta.SessionTemperature)
	}

	// promptCacheKey는 별도 user chat settings가 없으면 session_id만 반영한다.
	meta.ActiveSessionID = "SID-INT"

	key := promptCacheKey(meta)
	want := "kakao:" + truncatedHash("SID-INT")

	if key != want {
		t.Fatalf("promptCacheKey() = %q, want %q", key, want)
	}
}

// --- collectingReplier (테스트용) ---
