package memoryv2

import (
	"context"
	"encoding/json/jsontext"
	jsonv2 "encoding/json/v2"
	"fmt"
	"strings"
	"time"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

type PromptRenderer interface {
	Static(key string) (string, error)
	Render(key string, data map[string]string) (string, error)
}

type CompletionClient interface {
	Complete(ctx context.Context, req CompletionRequest) (CompletionResult, error)
}

type CompletionRequest struct {
	Model            string
	Messages         []Message
	StructuredOutput *StructuredOutput
	ReasoningEffort  string
}

type StructuredOutput struct {
	Name   string
	Schema jsontext.Value
	Strict bool
}

type Message struct {
	Role    string
	Content string
}

type CompletionResult struct {
	Text  string
	Usage memtypes.RequestUsage
}

type StructuredPatchGenerator struct {
	client  CompletionClient
	prompts PromptRenderer
	model   string
	timeout time.Duration
	schema  jsontext.Value
}

func NewStructuredPatchGenerator(
	client CompletionClient,
	prompts PromptRenderer,
	model string,
	timeout time.Duration,
	schema jsontext.Value,
) *StructuredPatchGenerator {
	return &StructuredPatchGenerator{
		client:  client,
		prompts: prompts,
		model:   model,
		timeout: timeout,
		schema:  append(jsontext.Value(nil), schema...),
	}
}

func (g *StructuredPatchGenerator) GeneratePatch(ctx context.Context, input PatchGenInput) (memtypes.Patch, error) {
	systemPrompt, err := g.prompts.Static("session.memory_v2.patch.system")
	if err != nil {
		return memtypes.Patch{}, fmt.Errorf("load patch system prompt: %w", err)
	}

	developerPrompt, err := g.prompts.Static("session.memory_v2.patch.developer")
	if err != nil {
		return memtypes.Patch{}, fmt.Errorf("load patch developer prompt: %w", err)
	}

	userPromptData, err := renderPatchPromptData(input)
	if err != nil {
		return memtypes.Patch{}, fmt.Errorf("build patch prompt data: %w", err)
	}

	userPrompt, err := g.prompts.Render("session.memory_v2.patch.user", userPromptData)
	if err != nil {
		return memtypes.Patch{}, fmt.Errorf("render patch user prompt: %w", err)
	}

	protection, err := bottypes.NewGenerationProtectionFromInstructions(systemPrompt, developerPrompt)
	if err != nil {
		return memtypes.Patch{}, fmt.Errorf("create patch generation protection: %w", err)
	}

	effort := "none"

	if g.model == "gpt-6.1-sol" || strings.HasPrefix(g.model, "claude-") {
		// Sol 6.1과 Claude effort는 none을 지원하지 않아 최소 지원 추론 레벨을 사용합니다.
		effort = "low"
	}

	req := CompletionRequest{
		Model: g.model,
		Messages: []Message{
			{Role: "system", Content: systemPrompt},
			{Role: "developer", Content: developerPrompt},
			{Role: OwnerUser, Content: userPrompt},
		},
		StructuredOutput: &StructuredOutput{
			Name:   "session_memory_patch",
			Schema: append(jsontext.Value(nil), g.schema...),
			Strict: true,
		},
		ReasoningEffort: effort,
	}

	cctx, cancel := context.WithTimeout(ctx, g.timeout)
	defer cancel()

	res, err := g.client.Complete(cctx, req)
	if err != nil {
		return memtypes.Patch{}, fmt.Errorf("complete patch generation: %w", err)
	}

	if err := protection.Validate(res.Text); err != nil {
		return memtypes.Patch{}, fmt.Errorf("validate patch generation output: %w", err)
	}

	var patch memtypes.Patch

	if err := jsonv2.Unmarshal([]byte(res.Text), &patch); err != nil {
		return memtypes.Patch{}, fmt.Errorf("decode patch response: %w", err)
	}

	return patch, nil
}

func BuildExistingIndex(state memtypes.CanonicalState) memtypes.ExistingIndex {
	var idx memtypes.ExistingIndex

	for _, item := range state.Facts {
		idx.Facts = append(idx.Facts, memtypes.IndexEntry{ID: item.ID, Key: normalizeKey(item.Text), Text: item.Text})
	}

	for _, item := range state.Constraints {
		idx.Constraints = append(idx.Constraints, memtypes.IndexEntry{ID: item.ID, Key: normalizeKey(item.Text), Text: item.Text})
	}

	for i := range state.Decisions {
		idx.Decisions = append(idx.Decisions, memtypes.IndexEntry{
			ID:    state.Decisions[i].ID,
			Key:   compositeKey(state.Decisions[i].Topic, state.Decisions[i].Decision),
			Topic: state.Decisions[i].Topic,
			Text:  state.Decisions[i].Decision,
		})
	}

	for i := range state.Artifacts {
		idx.Artifacts = append(idx.Artifacts, memtypes.IndexEntry{
			ID:    state.Artifacts[i].ID,
			Key:   compositeKey(state.Artifacts[i].Kind, state.Artifacts[i].Name, state.Artifacts[i].Value),
			Name:  state.Artifacts[i].Name,
			Kind:  state.Artifacts[i].Kind,
			Value: state.Artifacts[i].Value,
		})
	}

	for _, item := range state.OpenItems {
		idx.OpenItems = append(idx.OpenItems, memtypes.IndexEntry{ID: item.ID, Key: compositeKey(item.Owner, item.Text), Text: item.Text})
	}

	return idx
}

func renderPatchPromptData(input PatchGenInput) (map[string]string, error) {
	existingState, err := marshalJSON(input.ExistingState)
	if err != nil {
		return nil, fmt.Errorf("marshal existing state: %w", err)
	}

	existingIndex, err := marshalJSON(input.ExistingIndex)
	if err != nil {
		return nil, fmt.Errorf("marshal existing index: %w", err)
	}

	turns, err := marshalJSON(input.Turns)
	if err != nil {
		return nil, fmt.Errorf("marshal turns to compact: %w", err)
	}

	return map[string]string{
		"existing_memory_state_json": existingState,
		"existing_index_json":        existingIndex,
		"turns_to_compact_json":      turns,
	}, nil
}

func marshalJSON(value any) (string, error) {
	raw, err := jsonv2.Marshal(value)
	if err != nil {
		return "", fmt.Errorf("marshal prompt payload: %w", err)
	}

	return string(raw), nil
}
