package gemini

import (
	"context"
	"errors"
	"fmt"
	"slices"
	"strings"
	"time"

	json "github.com/park285/shared-go/pkg/json"
	"google.golang.org/genai"
)

const (
	fieldType = "type"
	fieldBody = "body"
)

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

type memoryExtractionPrompts struct {
	system string
	user   string
}

const maxMemoryCandidates = 3

func (c *Client) ExtractMemories(ctx context.Context, input ...MemoryExtractionInput) ([]MemoryCandidate, error) {
	extractCtx, cancel := context.WithTimeout(ctx, c.timeout)
	defer cancel()

	resolvedInput := resolveMemoryExtractionInput(input)

	prompts, err := c.buildMemoryExtractionPrompts(&resolvedInput)
	if err != nil {
		return nil, fmt.Errorf("build memory extraction prompts: %w", err)
	}

	resp, err := c.indexAPI().GenerateContent(extractCtx, c.indexModel, genai.Text(prompts.user), buildMemoryExtractionConfig(prompts.system))
	if err != nil {
		return nil, fmt.Errorf("gemini extract memory: %w", err)
	}

	raw := extractGenerateContentText(resp)
	if raw == "" {
		return nil, errors.New("gemini extract memory returned empty content")
	}

	memories, err := parseMemoryExtraction(raw)
	if err != nil {
		return nil, fmt.Errorf("parse memory extraction response: %w", err)
	}

	return memories, nil
}

func resolveMemoryExtractionInput(input []MemoryExtractionInput) MemoryExtractionInput {
	if len(input) == 0 {
		return MemoryExtractionInput{}
	}

	return input[0]
}

func (c *Client) buildMemoryExtractionPrompts(input *MemoryExtractionInput) (memoryExtractionPrompts, error) {
	resolvedInput := MemoryExtractionInput{}

	if input != nil {
		resolvedInput = *input
	}

	systemPrompt, err := c.prompts.Static("memory.extract.system")
	if err != nil {
		return memoryExtractionPrompts{}, fmt.Errorf("load memory extract system prompt: %w", err)
	}

	userPrompt, err := c.prompts.Render("memory.extract.user", map[string]string{
		"roomId":    resolvedInput.RoomID,
		"userId":    resolvedInput.UserID,
		"threadId":  resolvedInput.ThreadID,
		"timestamp": resolvedInput.When.UTC().Format(time.RFC3339),
		"prompt":    resolvedInput.Prompt,
		"answer":    resolvedInput.Answer,
	})
	if err != nil {
		return memoryExtractionPrompts{}, fmt.Errorf("render memory extract prompt: %w", err)
	}

	return memoryExtractionPrompts{system: systemPrompt, user: userPrompt}, nil
}

func buildMemoryExtractionConfig(systemPrompt string) *genai.GenerateContentConfig {
	temperature := float32(0.1)

	return &genai.GenerateContentConfig{
		Temperature:        &temperature,
		ResponseMIMEType:   "application/json",
		ResponseJsonSchema: memoryExtractionSchema(),
		SystemInstruction: &genai.Content{
			Parts: []*genai.Part{{Text: systemPrompt}},
		},
	}
}

func memoryCandidateSchema() map[string]any {
	return map[string]any{
		fieldType:              "object",
		"additionalProperties": false,
		"required":             []string{"title", "summary", fieldBody, "tags", "importance"},
		"properties": map[string]any{
			"title":   map[string]any{fieldType: "string"},
			"summary": map[string]any{fieldType: "string"},
			fieldBody: map[string]any{fieldType: "string"},
			"tags": map[string]any{
				fieldType:  "array",
				"items":    map[string]any{fieldType: "string"},
				"maxItems": 12,
			},
			"importance": map[string]any{fieldType: "number", "minimum": 0, "maximum": 1},
		},
	}
}

func memoryExtractionSchema() map[string]any {
	return map[string]any{
		fieldType:              "object",
		"additionalProperties": false,
		"required":             []string{"memories"},
		"properties": map[string]any{
			"memories": map[string]any{
				fieldType:  "array",
				"items":    memoryCandidateSchema(),
				"maxItems": maxMemoryCandidates,
			},
		},
	}
}

func extractText(resp *genai.GenerateContentResponse) string {
	return extractGenerateContentText(resp)
}

func extractGenerateContentText(resp *genai.GenerateContentResponse) string {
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

func parseMemoryExtraction(raw string) ([]MemoryCandidate, error) {
	var result MemoryExtractionResult

	if err := json.Unmarshal([]byte(raw), &result); err != nil {
		return nil, fmt.Errorf("decode gemini memory candidate: %w", err)
	}

	return normalizeMemoryCandidates(result.Memories), nil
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
		normalizedCandidate, ok := normalizeMemoryCandidate(&candidate)
		if !ok {
			continue
		}

		key := memoryCandidateIdentity(&normalizedCandidate)
		if _, ok := dedup[key]; ok {
			continue
		}

		dedup[key] = struct{}{}

		normalized = append(normalized, normalizedCandidate)
		if len(normalized) >= maxMemoryCandidates {
			break
		}
	}

	return normalized
}

func normalizeMemoryCandidate(candidate *MemoryCandidate) (MemoryCandidate, bool) {
	normalizedCandidate := MemoryCandidate{}

	if candidate != nil {
		normalizedCandidate = *candidate
	}

	normalizedCandidate.Title = strings.TrimSpace(normalizedCandidate.Title)
	normalizedCandidate.Summary = strings.TrimSpace(normalizedCandidate.Summary)
	normalizedCandidate.Body = strings.TrimSpace(normalizedCandidate.Body)
	normalizedCandidate.Tags = normalizeTags(normalizedCandidate.Tags)

	normalizedCandidate.Importance = clamp01(normalizedCandidate.Importance)
	if normalizedCandidate.Title == "" || normalizedCandidate.Summary == "" || normalizedCandidate.Body == "" {
		return MemoryCandidate{}, false
	}

	return normalizedCandidate, true
}

func memoryCandidateIdentity(candidate *MemoryCandidate) string {
	if candidate == nil {
		return "\n"
	}

	return normalizeCandidateIdentity(candidate.Title) + "\n" + normalizeCandidateIdentity(candidate.Body)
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
