package memoryv2

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

type ProviderCompletionClient interface {
	Complete(context.Context, *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error)
}

type CompletionAdapter struct {
	client ProviderCompletionClient
}

func NewCompletionAdapter(client ProviderCompletionClient) *CompletionAdapter {
	return &CompletionAdapter{client: client}
}

func (client *CompletionAdapter) Complete(ctx context.Context, req CompletionRequest) (CompletionResult, error) {
	if client == nil || client.client == nil {
		return CompletionResult{}, errors.New("provider completion client unavailable")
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
		if err := jsonv2.Unmarshal(req.StructuredOutput.Schema, &schema); err != nil {
			return CompletionResult{}, fmt.Errorf("decode structured schema: %w", err)
		}

		outReq.ResponseFormat = &cliproxy.ResponseFormat{
			Name:   req.StructuredOutput.Name,
			Schema: schema,
			Strict: req.StructuredOutput.Strict,
		}
	}

	res, err := client.client.Complete(analytics.WithOperation(ctx, "context_memory"), outReq)
	if err != nil {
		return CompletionResult{}, fmt.Errorf("complete provider request: %w", err)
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
