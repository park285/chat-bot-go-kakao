package openaicompat

import (
	"fmt"

	sharedllm "github.com/park285/shared-go/v2/pkg/llm"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func resolveInstructionProfile(resolvedProvider provider, resolvedModel string) sharedllm.InstructionProfile {
	if resolvedProvider.usesChatCompletions() {
		return sharedllm.InstructionProfileSingleSystem
	}

	return sharedllm.InstructionProfileForModel(resolvedModel)
}

func (c *Client) resolvedInstructionProfile(req *ai.CompletionRequest) sharedllm.InstructionProfile {
	return resolveInstructionProfile(c.provider, c.resolvedModel(req))
}

func adaptInstructionMessages(messages []ai.Message, profile sharedllm.InstructionProfile) ([]ai.Message, error) {
	canonical := make([]sharedllm.Message, len(messages))
	for i, message := range messages {
		canonical[i] = sharedllm.Message{
			Role:            message.Role,
			Content:         message.Content,
			CacheBreakpoint: message.CacheBreakpoint,
		}
	}

	adapted, err := sharedllm.AdaptInstructionMessages(canonical, profile)
	if err != nil {
		return nil, fmt.Errorf("adapt shared instruction messages: %w", err)
	}

	out := make([]ai.Message, len(adapted))
	for i, message := range adapted {
		out[i] = ai.Message{
			Role:            message.Role,
			Content:         message.Content,
			CacheBreakpoint: message.CacheBreakpoint,
		}
	}

	return out, nil
}
