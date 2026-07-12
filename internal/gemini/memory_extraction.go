package gemini

import (
	"bytes"
	"context"
	"errors"
	"fmt"
	"io"
	"slices"
	"strings"
	"time"

	sharedjson "github.com/park285/shared-go/pkg/json"
	"google.golang.org/genai"

	generationprotect "github.com/kapu/chat-bot-go-kakao/internal/bot/generationprotect"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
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

type memoryExtractionMetadata struct {
	RoomID    string `json:"room_id"`
	UserID    string `json:"user_id"`
	ThreadID  string `json:"thread_id"`
	Timestamp string `json:"timestamp"`
}

type memoryExtractionPayload struct {
	SchemaVersion     int                      `json:"schema_version"`
	Metadata          memoryExtractionMetadata `json:"metadata"`
	UserMessage       string                   `json:"user_message"`
	AssistantResponse string                   `json:"assistant_response"`
}

const maxMemoryCandidates = memcapture.MaxCandidates

func (c *Client) ExtractMemories(ctx context.Context, input ...MemoryExtractionInput) ([]MemoryCandidate, error) {
	extractCtx, cancel := context.WithTimeout(ctx, c.timeout)
	defer cancel()

	resolvedInput := resolveMemoryExtractionInput(input)

	prompts, err := c.buildMemoryExtractionPrompts(&resolvedInput)
	if err != nil {
		return nil, fmt.Errorf("build memory extraction prompts: %w", err)
	}

	protection, err := generationprotect.NewFromInstructionTexts(prompts.system)
	if err != nil {
		return nil, fmt.Errorf("create memory extraction generation protection: %w", err)
	}

	resp, err := c.indexAPI().GenerateContent(extractCtx, c.indexModel, genai.Text(prompts.user), buildMemoryExtractionConfig(prompts.system))
	if err != nil {
		return nil, fmt.Errorf("gemini extract memory: %w", err)
	}

	raw := extractGenerateContentText(resp)
	if raw == "" {
		return nil, errors.New("gemini extract memory returned empty content")
	}

	if protectionErr := protection.Validate(raw); protectionErr != nil {
		return nil, fmt.Errorf("validate memory extraction output: %w", protectionErr)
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

	payload, err := sharedjson.MarshalEscapeHTML(memoryExtractionPayload{
		SchemaVersion: 1,
		Metadata: memoryExtractionMetadata{
			RoomID:    resolvedInput.RoomID,
			UserID:    resolvedInput.UserID,
			ThreadID:  resolvedInput.ThreadID,
			Timestamp: resolvedInput.When.UTC().Format(time.RFC3339),
		},
		UserMessage:       resolvedInput.Prompt,
		AssistantResponse: resolvedInput.Answer,
	})
	if err != nil {
		return memoryExtractionPrompts{}, fmt.Errorf("marshal memory extraction payload: %w", err)
	}

	userPrompt, err := c.prompts.Render("memory.extract.user", map[string]string{
		"payload_json": string(payload),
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
			"title":   map[string]any{fieldType: "string", "maxLength": memcapture.MaxTitleRunes},
			"summary": map[string]any{fieldType: "string", "maxLength": memcapture.MaxSummaryRunes},
			fieldBody: map[string]any{fieldType: "string", "maxLength": memcapture.MaxBodyRunes},
			"tags": map[string]any{
				fieldType:  "array",
				"items":    map[string]any{fieldType: "string", "maxLength": memcapture.MaxTagRunes},
				"maxItems": memcapture.MaxTags,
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

	decoder := sharedjson.NewDecoder(bytes.NewBufferString(raw))
	decoder.DisallowUnknownFields()

	if err := decoder.Decode(&result); err != nil {
		return nil, fmt.Errorf("decode gemini memory candidate: %w", err)
	}

	if err := decoder.Decode(&struct{}{}); !errors.Is(err, io.EOF) {
		return nil, errors.New("decode gemini memory candidate: trailing JSON content")
	}

	if len(result.Memories) > maxMemoryCandidates {
		return nil, fmt.Errorf("decode gemini memory candidate: memories exceeds %d items", maxMemoryCandidates)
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

	if strings.TrimSpace(normalizedCandidate.Title) == "" ||
		strings.TrimSpace(normalizedCandidate.Summary) == "" ||
		strings.TrimSpace(normalizedCandidate.Body) == "" {
		return MemoryCandidate{}, false
	}

	if err := memcapture.ValidateGuardDocument(memcapture.GuardDocument{
		Title: normalizedCandidate.Title, Summary: normalizedCandidate.Summary, Body: normalizedCandidate.Body, Tags: normalizedCandidate.Tags,
	}); err != nil {
		return MemoryCandidate{}, false
	}

	if err := memcapture.ValidateImportance(normalizedCandidate.Importance); err != nil {
		return MemoryCandidate{}, false
	}

	normalizedCandidate.Title = strings.TrimSpace(normalizedCandidate.Title)
	normalizedCandidate.Summary = strings.TrimSpace(normalizedCandidate.Summary)
	normalizedCandidate.Body = strings.TrimSpace(normalizedCandidate.Body)
	normalizedCandidate.Tags = normalizeTags(normalizedCandidate.Tags)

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
