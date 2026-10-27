package analytics

import (
	"testing"
	"time"
)

// 집합 밖 provider는 저장 전에 거절돼 recordingErrors로 집계되고, console이 받는 groups에 섞이지 않는다.
func TestObservationValidityFollowsClosedProviderSet(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		provider  Provider
		operation string
		want      bool
	}{
		{provider: ProviderOpenAI, operation: testGenerationOperation, want: true},
		{provider: ProviderDeepSeek, operation: "grounding", want: true},
		{provider: ProviderVertex, operation: testGenerationOperation, want: true},
		{provider: ProviderGeminiAPI, operation: testGenerationOperation, want: true},
		{provider: ProviderAnthropic, operation: testGenerationOperation, want: true},
		{provider: ProviderAnthropicCompatible, operation: "grounding", want: true},
		{provider: ProviderChatbot, operation: "request", want: true},
		{provider: ProviderChatbot, operation: testGenerationOperation},
		{provider: ProviderOpenAI, operation: "request"},
		{provider: "openai_compatible", operation: testGenerationOperation},
		{provider: "moonshot", operation: testGenerationOperation},
		{provider: "newvendor", operation: testGenerationOperation},
	} {
		observation := Observation{
			ID: "00000000-0000-4000-8000-000000000000", Provider: tc.provider, Model: "model", Operation: tc.operation,
			StartedAt: time.Date(2026, time.October, 28, 0, 0, 0, 0, time.UTC), Outcome: testSucceededOutcome,
		}

		if got := valid(observation); got != tc.want {
			t.Errorf("valid(provider=%q, operation=%q) = %v, want %v", tc.provider, tc.operation, got, tc.want)
		}
	}
}
