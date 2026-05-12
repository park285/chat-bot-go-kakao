package gemini

import (
	"testing"

	"google.golang.org/genai"
)

func TestRetryingEmbedContentPassthrough(t *testing.T) {
	t.Parallel()

	wantResp := &genai.EmbedContentResponse{
		Embeddings: []*genai.ContentEmbedding{{Values: []float32{1, 0}}},
	}
	inner := &fakeModelAPI{embedResp: wantResp}
	r := newTestRetrying(inner)

	got, err := r.EmbedContent(t.Context(), "model", nil, nil)
	if err != nil {
		t.Fatalf("EmbedContent() error = %v", err)
	}

	if got != wantResp {
		t.Fatal("EmbedContent() response mismatch")
	}
}

func TestRetryingEmbedContentRetryAfter429ThenSuccess(t *testing.T) {
	t.Parallel()

	wantResp := &genai.EmbedContentResponse{
		Embeddings: []*genai.ContentEmbedding{{Values: []float32{1, 0}}},
	}
	inner := &sequentialEmbedModelAPI{attempts: []fakeEmbedAttempt{
		{err: genai.APIError{Code: 429, Message: "rate limit"}},
		{resp: wantResp},
	}}
	r := newTestRetrying(inner)

	resp, err := r.EmbedContent(t.Context(), "model", nil, nil)
	if err != nil {
		t.Fatalf("unexpected error = %v", err)
	}

	if resp != wantResp || inner.callCount != 2 {
		t.Fatalf("resp=%v, calls=%d", resp, inner.callCount)
	}
}
