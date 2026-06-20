package cliproxy

import "testing"

func TestCB04ResolveProviderMoonshotHostExact_a575096a(t *testing.T) {
	cases := []struct {
		name    string
		baseURL string
		want    provider
	}{
		{"canonical moonshot", "https://api.moonshot.ai/v1", providerMoonshotChatCompletions},
		{"moonshot subdomain", "https://eu.api.moonshot.ai/v1", providerMoonshotChatCompletions},
		{"lookalike suffix", "https://api.moonshot.ai.evil.com/v1", providerOpenAIResponses},
		{"lookalike path", "https://evil.com/api.moonshot.ai", providerOpenAIResponses},
		{"openai", "https://api.openai.com/v1", providerOpenAIResponses},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			if got := resolveProvider("", tc.baseURL); got != tc.want {
				t.Fatalf("resolveProvider(%q) = %v, want %v", tc.baseURL, got, tc.want)
			}
		})
	}
}
