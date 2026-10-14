package vertexai

import (
	"strings"
	"testing"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

// testGeminiAPIKey는 네트워크 전 검증·생성만 확인하는 가짜 키다.
const testGeminiAPIKey = "gemini-test-key"

func TestCountInputTokensGeminiAPICountsSystemAsLeadingContent(t *testing.T) {
	t.Parallel()

	models := &stubModels{countResponse: &genai.CountTokensResponse{TotalTokens: 77}}
	client := newClient(models, testVertexModel, 1)

	client.countContentsOnly = true

	req := &cliproxy.CompletionRequest{
		Messages: []cliproxy.Message{
			{Role: cliproxy.MessageRoleSystem, Content: "system rules"},
			{Role: cliproxy.MessageRoleUser, Content: "user question"},
		},
		AllowWebSearch: true,
		DisableRetries: true,
		ResponseFormat: &cliproxy.ResponseFormat{Schema: map[string]any{"type": "object"}, Strict: true},
	}

	count, err := client.CountInputTokens(t.Context(), req)
	if err != nil || count != 77 {
		t.Fatalf("CountInputTokens() = (%d, %v)", count, err)
	}

	// SDK의 Gemini API 변환기는 이 세 필드가 있으면 요청 전에 오류를 낸다.
	if cfg := models.countCfg; cfg == nil || cfg.SystemInstruction != nil || cfg.Tools != nil || cfg.GenerationConfig != nil || cfg.HTTPOptions == nil {
		t.Fatalf("count config = %#v, want only HTTP options", models.countCfg)
	}

	if len(models.contents) != 2 || models.contents[0].Role != genai.RoleUser || !strings.HasSuffix(models.contents[0].Parts[0].Text, "system rules") || models.contents[1].Parts[0].Text != "user question" {
		t.Fatalf("count contents = %q / %q, want system text first then the user turn", models.contents[0].Parts[0].Text, models.contents[len(models.contents)-1].Parts[0].Text)
	}
}

func TestNewGeminiAPIClientValidatesBeforeNetwork(t *testing.T) {
	t.Parallel()

	for name, tc := range map[string]struct {
		cfg  GeminiAPIConfig
		want string
	}{
		"missing key":      {cfg: GeminiAPIConfig{Model: testVertexModel}, want: "gemini api key is required"},
		"missing model":    {cfg: GeminiAPIConfig{APIKey: testGeminiAPIKey}, want: "gemini api model is required"},
		"invalid thinking": {cfg: GeminiAPIConfig{APIKey: testGeminiAPIKey, Model: testVertexModel, ThinkingLevel: "max"}, want: "thinking level"},
	} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			client, err := NewGeminiAPIClient(t.Context(), tc.cfg)
			if client != nil || err == nil || !strings.Contains(err.Error(), tc.want) {
				t.Fatalf("NewGeminiAPIClient() = (%v, %v), want error containing %q", client, err, tc.want)
			}
		})
	}
}

func TestNewGeminiAPIClientUsesGeminiProviderAndContentsOnlyCount(t *testing.T) {
	t.Parallel()

	client, err := NewGeminiAPIClient(t.Context(), GeminiAPIConfig{APIKey: testGeminiAPIKey, Model: testVertexModel, ThinkingLevel: "high"})
	if err != nil {
		t.Fatalf("NewGeminiAPIClient() error = %v", err)
	}

	if client.provider != providerGemini || client.region != "" || !client.countContentsOnly || client.thinkingLevel != genai.ThinkingLevelHigh {
		t.Fatalf("client = provider:%q region:%q contentsOnly:%t thinking:%q", client.provider, client.region, client.countContentsOnly, client.thinkingLevel)
	}
}
