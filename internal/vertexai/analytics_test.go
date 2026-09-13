package vertexai

import (
	"context"
	"testing"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

type analyticsRecorder struct{ values []analytics.Observation }

func (r *analyticsRecorder) Record(_ context.Context, o analytics.Observation) {
	r.values = append(r.values, o)
}

func TestAnalyticsPreservesPartialCanceledUsageAndActualModel(t *testing.T) {
	response := &genai.GenerateContentResponse{UsageMetadata: &genai.GenerateContentResponseUsageMetadata{PromptTokenCount: 11, CandidatesTokenCount: 7, ThoughtsTokenCount: 13, CachedContentTokenCount: 3}}
	models := &stubModels{streamResponses: []streamItem{{response: response}, {err: context.Canceled}}}
	client := newClient(models, testVertexModel, 1)
	recorder := &analyticsRecorder{}

	client.recorder = recorder
	client.region = "global"

	_, err := client.CompleteStream(analytics.WithOperation(t.Context(), "context_memory"), &cliproxy.CompletionRequest{Model: "gemini-other", Messages: []cliproxy.Message{{Role: "user", Content: "private prompt"}}}, nil)

	if err == nil || len(recorder.values) != 1 {
		t.Fatalf("observations=%d err=%v", len(recorder.values), err)
	}

	o := recorder.values[0]
	if o.Model != "gemini-other" || o.Provider != "vertex" || o.Operation != "context_memory" || o.Outcome != "canceled" || !o.Usage.Reported || o.Usage.Input != 11 || o.Usage.Output != 20 || o.Usage.ReasoningOutput != 13 || o.Usage.CachedInput != 3 {
		t.Fatalf("observation=%+v", o)
	}
}
