package app

import (
	"errors"
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch/anthropicmessages"
)

type webSearchBuildResult struct {
	native   bool
	grounder websearch.Grounder
}

func buildWebSearch(in *botBuildInput, client *cliproxy.Client, generator chatGenerator) (webSearchBuildResult, error) {
	mode := strings.TrimSpace(in.Cfg.WebSearchMode)
	if mode == "" {
		mode = config.WebSearchModeNative
	}

	switch mode {
	case config.WebSearchModeDisabled:
		return webSearchBuildResult{}, nil
	case config.WebSearchModeNative:
		if strings.EqualFold(strings.TrimSpace(in.Cfg.ChatProvider), config.ChatProviderVertex) {
			grounder, ok := generator.(websearch.Grounder)
			if !ok || grounder == nil {
				return webSearchBuildResult{}, errors.New("vertex provider lacks native Google Search grounding")
			}

			return webSearchBuildResult{grounder: grounder}, nil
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
