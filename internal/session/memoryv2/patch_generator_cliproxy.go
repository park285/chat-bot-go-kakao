//nolint:gocritic // patch generator는 입력 스냅샷을 값으로 받아 prompt proof를 고정한다.
package memoryv2

import (
	"context"
	"fmt"
	"time"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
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
	Schema jsonx.RawMessage
	Strict bool
}

type Message struct {
	Role    string
	Content string
}

type CompletionResult struct {
	Text  string
	Usage RequestUsage
}

type CLIProxyPatchGenerator struct {
	client  CompletionClient
	prompts PromptRenderer
	model   string
	timeout time.Duration
	schema  jsonx.RawMessage
}

func NewCLIProxyPatchGenerator(
	client CompletionClient,
	prompts PromptRenderer,
	model string,
	timeout time.Duration,
	schema jsonx.RawMessage,
) *CLIProxyPatchGenerator {
	return &CLIProxyPatchGenerator{
		client:  client,
		prompts: prompts,
		model:   model,
		timeout: timeout,
		schema:  append(jsonx.RawMessage(nil), schema...),
	}
}

func (g *CLIProxyPatchGenerator) GeneratePatch(ctx context.Context, input PatchGenInput) (Patch, error) {
	systemPrompt, err := g.prompts.Static("session.memory_v2.patch.system")
	if err != nil {
		return Patch{}, fmt.Errorf("load patch system prompt: %w", err)
	}

	userPromptData, err := renderPatchPromptData(input)
	if err != nil {
		return Patch{}, fmt.Errorf("build patch prompt data: %w", err)
	}

	userPrompt, err := g.prompts.Render("session.memory_v2.patch.user", userPromptData)
	if err != nil {
		return Patch{}, fmt.Errorf("render patch user prompt: %w", err)
	}

	req := CompletionRequest{
		Model: g.model,
		Messages: []Message{
			{Role: "system", Content: systemPrompt},
			{Role: "user", Content: userPrompt},
		},
		StructuredOutput: &StructuredOutput{
			Name:   "session_memory_patch",
			Schema: append(jsonx.RawMessage(nil), g.schema...),
			Strict: true,
		},
		ReasoningEffort: "none",
	}

	cctx, cancel := context.WithTimeout(ctx, g.timeout)
	defer cancel()

	res, err := g.client.Complete(cctx, req)
	if err != nil {
		return Patch{}, fmt.Errorf("complete patch generation: %w", err)
	}

	var patch Patch
	if err := jsonx.Unmarshal([]byte(res.Text), &patch); err != nil {
		return Patch{}, fmt.Errorf("decode patch response: %w", err)
	}

	return patch, nil
}

//nolint:gocritic // 상태 스냅샷은 값으로 받아 인덱스 생성을 순수 함수로 유지한다.
func BuildExistingIndex(state CanonicalState) ExistingIndex {
	var idx ExistingIndex

	for _, item := range state.Facts {
		idx.Facts = append(idx.Facts, IndexEntry{ID: item.ID, Key: normalizeKey(item.Text), Text: item.Text})
	}

	for _, item := range state.Constraints {
		idx.Constraints = append(idx.Constraints, IndexEntry{ID: item.ID, Key: normalizeKey(item.Text), Text: item.Text})
	}

	for i := range state.Decisions {
		idx.Decisions = append(idx.Decisions, IndexEntry{
			ID:    state.Decisions[i].ID,
			Key:   compositeKey(state.Decisions[i].Topic, state.Decisions[i].Decision),
			Topic: state.Decisions[i].Topic,
			Text:  state.Decisions[i].Decision,
		})
	}

	for i := range state.Artifacts {
		idx.Artifacts = append(idx.Artifacts, IndexEntry{
			ID:    state.Artifacts[i].ID,
			Key:   compositeKey(state.Artifacts[i].Kind, state.Artifacts[i].Name, state.Artifacts[i].Value),
			Name:  state.Artifacts[i].Name,
			Kind:  state.Artifacts[i].Kind,
			Value: state.Artifacts[i].Value,
		})
	}

	for _, item := range state.OpenItems {
		idx.OpenItems = append(idx.OpenItems, IndexEntry{ID: item.ID, Key: compositeKey(item.Owner, item.Text), Text: item.Text})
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
	raw, err := jsonx.Marshal(value)
	if err != nil {
		return "", fmt.Errorf("marshal prompt payload: %w", err)
	}

	return string(raw), nil
}
