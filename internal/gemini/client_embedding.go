package gemini

import (
	"context"
	"errors"
	"fmt"
	"math"

	"google.golang.org/genai"
)

func (c *Client) embed(ctx context.Context, text string, cfg *genai.EmbedContentConfig) ([]float32, error) {
	embedCtx, cancel := context.WithTimeout(ctx, c.timeout)
	defer cancel()

	resp, err := c.embedAPI().EmbedContent(embedCtx, c.embeddingModel, genai.Text(text), cfg)
	if err != nil {
		return nil, fmt.Errorf("gemini embed content: %w", err)
	}

	if resp == nil || len(resp.Embeddings) == 0 || resp.Embeddings[0] == nil || len(resp.Embeddings[0].Values) == 0 {
		return nil, errors.New("gemini embedding was empty")
	}

	values := resp.Embeddings[0].Values
	if len(values) != int(c.embeddingDim) {
		return nil, fmt.Errorf("gemini embedding dimension mismatch: got %d want %d", len(values), c.embeddingDim)
	}

	return normalizeVector(values), nil
}

func normalizeVector(values []float32) []float32 {
	var sum float64

	for _, value := range values {
		sum += float64(value * value)
	}

	if sum == 0 {
		return append([]float32(nil), values...)
	}

	norm := float32(math.Sqrt(sum))

	out := make([]float32, len(values))
	for i, value := range values {
		out[i] = value / norm
	}

	return out
}
