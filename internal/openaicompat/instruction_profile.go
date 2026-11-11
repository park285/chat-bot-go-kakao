package openaicompat

import (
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
