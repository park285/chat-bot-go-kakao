package cliproxy

import (
	"fmt"

	sharedllm "github.com/park285/shared-go/v2/pkg/llm"
)

func resolveInstructionProfile(resolvedProvider provider, resolvedModel string) sharedllm.InstructionProfile {
	switch resolvedProvider {
	case providerGoogleChatCompletions, providerMoonshotChatCompletions, providerDeepSeekChatCompletions:
		return sharedllm.InstructionProfileSingleSystem
	default:
		return sharedllm.InstructionProfileForModel(resolvedModel)
	}
}

func (c *Client) resolvedInstructionProfile(req *CompletionRequest) sharedllm.InstructionProfile {
	return resolveInstructionProfile(c.provider, c.resolvedModel(req))
}

func adaptInstructionMessages(messages []Message, profile sharedllm.InstructionProfile) ([]Message, error) {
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

	out := make([]Message, len(adapted))
	for i, message := range adapted {
		out[i] = Message{
			Role:            message.Role,
			Content:         message.Content,
			CacheBreakpoint: message.CacheBreakpoint,
		}
	}

	return out, nil
}
