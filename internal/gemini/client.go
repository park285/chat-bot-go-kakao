package gemini

import (
	"context"
	"fmt"
	"log/slog"
	"math"
	"slices"
	"strings"
	"time"

	"google.golang.org/genai"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

type modelAPI interface {
	GenerateContent(ctx context.Context, model string, contents []*genai.Content, config *genai.GenerateContentConfig) (*genai.GenerateContentResponse, error)
	EmbedContent(ctx context.Context, model string, contents []*genai.Content, config *genai.EmbedContentConfig) (*genai.EmbedContentResponse, error)
}

type genaiModelAdapter struct {
	client *genai.Client
}

func (a genaiModelAdapter) GenerateContent(ctx context.Context, model string, contents []*genai.Content, config *genai.GenerateContentConfig) (*genai.GenerateContentResponse, error) {
	resp, err := a.client.Models.GenerateContent(ctx, model, contents, config)
	if err != nil {
		return nil, fmt.Errorf("generate gemini content: %w", err)
	}
	return resp, nil
}

func (a genaiModelAdapter) EmbedContent(ctx context.Context, model string, contents []*genai.Content, config *genai.EmbedContentConfig) (*genai.EmbedContentResponse, error) {
	resp, err := a.client.Models.EmbedContent(ctx, model, contents, config)
	if err != nil {
		return nil, fmt.Errorf("embed gemini content: %w", err)
	}
	return resp, nil
}

var newModelAPI = func(ctx context.Context, apiKey string, timeout time.Duration) (modelAPI, error) {
	client, err := genai.NewClient(ctx, &genai.ClientConfig{
		APIKey:  apiKey,
		Backend: genai.BackendGeminiAPI,
		HTTPOptions: genai.HTTPOptions{
			Timeout: &timeout,
		},
	})
	if err != nil {
		return nil, fmt.Errorf("create gemini client: %w", err)
	}
	return genaiModelAdapter{client: client}, nil
}

type Client struct {
	models         modelAPI
	indexModel     string
	embeddingModel string
	embeddingDim   int32
	timeout        time.Duration
	prompts        *prompt.Store
	logger         *slog.Logger
}

type MemoryExtractionInput struct {
	RoomID   string
	UserID   string
	ThreadID string
	Prompt   string
	Answer   string
	When     time.Time
}

type MemoryCandidate struct {
	Title      string   `json:"title"`
	Summary    string   `json:"summary"`
	Body       string   `json:"body"`
	Tags       []string `json:"tags"`
	Importance float64  `json:"importance"`
}

type MemoryExtractionResult struct {
	Memories []MemoryCandidate `json:"memories"`
}

const maxMemoryCandidates = 3

func NewClient(ctx context.Context, apiKey, indexModel, embeddingModel string, embeddingDim int, timeout time.Duration, prompts *prompt.Store, logger *slog.Logger) (*Client, error) {
	if logger == nil {
		logger = slog.Default()
	}
	if timeout <= 0 {
		timeout = 20 * time.Second
	}
	models, err := newModelAPI(ctx, apiKey, timeout)
	if err != nil {
		return nil, err
	}
	return &Client{
		models:         models,
		indexModel:     strings.TrimSpace(indexModel),
		embeddingModel: strings.TrimSpace(embeddingModel),
		embeddingDim:   int32(embeddingDim),
		timeout:        timeout,
		prompts:        prompts,
		logger:         logger,
	}, nil
}

func (c *Client) IndexModel() string {
	return c.indexModel
}

func (c *Client) EmbeddingModel() string {
	return c.embeddingModel
}

func (c *Client) ExtractMemories(ctx context.Context, input MemoryExtractionInput) ([]MemoryCandidate, error) {
	extractCtx, cancel := context.WithTimeout(ctx, c.timeout)
	defer cancel()

	systemPrompt, err := c.prompts.Static("memory.extract.system")
	if err != nil {
		return nil, fmt.Errorf("load memory extract system prompt: %w", err)
	}
	userPrompt, err := c.prompts.Render("memory.extract.user", map[string]string{
		"roomId":    input.RoomID,
		"userId":    input.UserID,
		"threadId":  input.ThreadID,
		"timestamp": input.When.UTC().Format(time.RFC3339),
		"prompt":    input.Prompt,
		"answer":    input.Answer,
	})
	if err != nil {
		return nil, fmt.Errorf("render memory extract prompt: %w", err)
	}

	temperature := float32(0.1)
	resp, err := c.models.GenerateContent(extractCtx, c.indexModel, genai.Text(userPrompt), &genai.GenerateContentConfig{
		Temperature:        &temperature,
		ResponseMIMEType:   "application/json",
		ResponseJsonSchema: memoryExtractionSchema(),
		SystemInstruction:  genai.NewContentFromText(systemPrompt, genai.RoleUser),
	})
	if err != nil {
		return nil, fmt.Errorf("gemini extract memory: %w", err)
	}

	raw := extractText(resp)
	if raw == "" {
		return nil, fmt.Errorf("gemini extract memory returned empty content")
	}

	var result MemoryExtractionResult
	if err := jsonx.Unmarshal([]byte(raw), &result); err != nil {
		return nil, fmt.Errorf("decode gemini memory candidate: %w", err)
	}
	return normalizeMemoryCandidates(result.Memories), nil
}

func (c *Client) EmbedDocument(ctx context.Context, title, text string) ([]float32, error) {
	return c.embed(ctx, text, &genai.EmbedContentConfig{
		TaskType:             "RETRIEVAL_DOCUMENT",
		Title:                strings.TrimSpace(title),
		OutputDimensionality: &c.embeddingDim,
	})
}

func (c *Client) EmbedQuery(ctx context.Context, query string) ([]float32, error) {
	return c.embed(ctx, query, &genai.EmbedContentConfig{
		TaskType:             "RETRIEVAL_QUERY",
		OutputDimensionality: &c.embeddingDim,
	})
}

func (c *Client) embed(ctx context.Context, text string, cfg *genai.EmbedContentConfig) ([]float32, error) {
	embedCtx, cancel := context.WithTimeout(ctx, c.timeout)
	defer cancel()

	resp, err := c.models.EmbedContent(embedCtx, c.embeddingModel, genai.Text(text), cfg)
	if err != nil {
		return nil, fmt.Errorf("gemini embed content: %w", err)
	}
	if resp == nil || len(resp.Embeddings) == 0 || resp.Embeddings[0] == nil || len(resp.Embeddings[0].Values) == 0 {
		return nil, fmt.Errorf("gemini embedding was empty")
	}
	values := resp.Embeddings[0].Values
	if len(values) != int(c.embeddingDim) {
		return nil, fmt.Errorf("gemini embedding dimension mismatch: got %d want %d", len(values), c.embeddingDim)
	}
	return normalizeVector(values), nil
}

func memoryCandidateSchema() map[string]any {
	return map[string]any{
		"type":                 "object",
		"additionalProperties": false,
		"required":             []string{"title", "summary", "body", "tags", "importance"},
		"properties": map[string]any{
			"title":   map[string]any{"type": "string"},
			"summary": map[string]any{"type": "string"},
			"body":    map[string]any{"type": "string"},
			"tags": map[string]any{
				"type":     "array",
				"items":    map[string]any{"type": "string"},
				"maxItems": 12,
			},
			"importance": map[string]any{"type": "number", "minimum": 0, "maximum": 1},
		},
	}
}

func memoryExtractionSchema() map[string]any {
	return map[string]any{
		"type":                 "object",
		"additionalProperties": false,
		"required":             []string{"memories"},
		"properties": map[string]any{
			"memories": map[string]any{
				"type":     "array",
				"items":    memoryCandidateSchema(),
				"maxItems": maxMemoryCandidates,
			},
		},
	}
}

func extractText(resp *genai.GenerateContentResponse) string {
	if resp == nil || len(resp.Candidates) == 0 || resp.Candidates[0] == nil || resp.Candidates[0].Content == nil {
		return ""
	}
	var parts []string
	for _, part := range resp.Candidates[0].Content.Parts {
		if part == nil {
			continue
		}
		if trimmed := strings.TrimSpace(part.Text); trimmed != "" {
			parts = append(parts, trimmed)
		}
	}
	return strings.Join(parts, "\n")
}

func normalizeTags(tags []string) []string {
	if len(tags) == 0 {
		return nil
	}
	dedup := make(map[string]struct{}, len(tags))
	normalized := make([]string, 0, len(tags))
	for _, tag := range tags {
		tag = strings.ToLower(strings.TrimSpace(tag))
		if tag == "" {
			continue
		}
		if _, ok := dedup[tag]; ok {
			continue
		}
		dedup[tag] = struct{}{}
		normalized = append(normalized, tag)
	}
	slices.Sort(normalized)
	return normalized
}

func normalizeMemoryCandidates(candidates []MemoryCandidate) []MemoryCandidate {
	if len(candidates) == 0 {
		return nil
	}

	dedup := make(map[string]struct{}, len(candidates))
	normalized := make([]MemoryCandidate, 0, min(len(candidates), maxMemoryCandidates))
	for _, candidate := range candidates {
		candidate.Title = strings.TrimSpace(candidate.Title)
		candidate.Summary = strings.TrimSpace(candidate.Summary)
		candidate.Body = strings.TrimSpace(candidate.Body)
		candidate.Tags = normalizeTags(candidate.Tags)
		candidate.Importance = clamp01(candidate.Importance)

		if candidate.Title == "" || candidate.Summary == "" || candidate.Body == "" {
			continue
		}

		key := normalizeCandidateIdentity(candidate.Title) + "\n" + normalizeCandidateIdentity(candidate.Body)
		if _, ok := dedup[key]; ok {
			continue
		}
		dedup[key] = struct{}{}
		normalized = append(normalized, candidate)
		if len(normalized) >= maxMemoryCandidates {
			break
		}
	}

	return normalized
}

func normalizeCandidateIdentity(value string) string {
	return strings.ToLower(strings.TrimSpace(value))
}

func clamp01(v float64) float64 {
	if v < 0 {
		return 0
	}
	if v > 1 {
		return 1
	}
	return v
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
