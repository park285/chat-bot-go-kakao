package memoryv2

import (
	"context"
	"errors"
	"fmt"

	json "github.com/park285/shared-go/pkg/json"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

type CliproxyCompletionClient struct {
	client *cliproxy.Client
}

func NewCliproxyCompletionClient(client *cliproxy.Client) *CliproxyCompletionClient {
	return &CliproxyCompletionClient{client: client}
}

func (client *CliproxyCompletionClient) Complete(ctx context.Context, req CompletionRequest) (CompletionResult, error) {
	if client == nil || client.client == nil {
		return CompletionResult{}, errors.New("cliproxy completion client unavailable")
	}

	messages := make([]cliproxy.Message, 0, len(req.Messages))
	for i := range req.Messages {
		messages = append(messages, cliproxy.Message{
			Role:    req.Messages[i].Role,
			Content: req.Messages[i].Content,
		})
	}

	outReq := &cliproxy.CompletionRequest{
		Messages:        messages,
		Model:           req.Model,
		ReasoningEffort: req.ReasoningEffort,
	}

	if req.StructuredOutput != nil {
		schema := map[string]any{}
		if err := json.Unmarshal(req.StructuredOutput.Schema, &schema); err != nil {
			return CompletionResult{}, fmt.Errorf("decode structured schema: %w", err)
		}

		outReq.ResponseFormat = &cliproxy.ResponseFormat{
			Name:   req.StructuredOutput.Name,
			Schema: schema,
			Strict: req.StructuredOutput.Strict,
		}
	}

	res, err := client.client.Complete(ctx, outReq)
	if err != nil {
		return CompletionResult{}, fmt.Errorf("complete cliproxy request: %w", err)
	}

	return CompletionResult{
		Text: res.Text,
		Usage: memtypes.RequestUsage{
			InputTokens:     res.Usage.InputTokens,
			OutputTokens:    res.Usage.OutputTokens,
			TotalTokens:     res.Usage.TotalTokens,
			CachedInput:     res.Usage.CachedInput,
			ReasoningOutput: res.Usage.ReasoningOutput,
		},
	}, nil
}
