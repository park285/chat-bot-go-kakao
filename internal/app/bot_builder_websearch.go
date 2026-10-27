package app

import (
	"errors"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/openaicompat"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch/anthropicmessages"
)

type webSearchBuildResult struct {
	native   bool
	grounder websearch.Grounder
}

func buildWebSearch(in *botBuildInput, client *openaicompat.Client) (webSearchBuildResult, error) {
	mode := in.Cfg.WebSearchMode

	switch mode {
	case config.WebSearchModeDisabled:
		return webSearchBuildResult{}, nil
	case config.WebSearchModeNative:
		// Vertex·Gemini API·Claude는 생성 요청 안의 공급자 검색 tool로 native 검색을 처리한다.
		if in.Cfg.ChatProvider.HasBuiltinSearchTool() {
			return webSearchBuildResult{native: true}, nil
		}

		if in.Cfg.ChatProvider.RejectsNativeWebSearch() {
			return webSearchBuildResult{}, fmt.Errorf("%s requires disabled or anthropic_messages web search", in.Cfg.ChatProvider)
		}

		if client == nil || !client.SupportsNativeWebSearch() {
			return webSearchBuildResult{}, errors.New("provider lacks native web search")
		}

		return webSearchBuildResult{native: true}, nil
	case config.WebSearchModeAnthropicMessages:
		grounder, err := anthropicmessages.NewClient(
			in.Cfg.WebSearchAnthropicBaseURL,
			in.Cfg.WebSearchAnthropicAPIKey,
			in.Cfg.WebSearchAnthropicModel,
			&anthropicmessages.Options{
				Recorder: in.Analytics,
				Timeout:  in.Cfg.WebSearchGroundingTimeout,
				MaxUses:  in.Cfg.WebSearchAnthropicMaxUses,
				Logger:   in.Logger,
			},
		)
		if err != nil {
			return webSearchBuildResult{}, fmt.Errorf("create anthropic messages grounder: %w", err)
		}

		return webSearchBuildResult{grounder: grounder}, nil
	default:
		return webSearchBuildResult{}, fmt.Errorf("unsupported mode %q", mode)
	}
}
