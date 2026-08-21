package app

import (
	"errors"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
)

type webSearchBuildResult struct {
	native   bool
	grounder websearch.Grounder
}

func buildNativeWebSearch(in *botBuildInput, client *cliproxy.Client) (webSearchBuildResult, error) {
	mode := strings.TrimSpace(in.Cfg.WebSearchMode)
	if mode == config.WebSearchModeDisabled {
		return webSearchBuildResult{}, nil
	}

	if mode == "" {
		mode = config.WebSearchModeNative
	}

	if mode != config.WebSearchModeNative {
		return webSearchBuildResult{}, errors.New("build native web search: unsupported mode")
	}

	if client == nil || !client.SupportsNativeWebSearch() {
		return webSearchBuildResult{}, errors.New("build native web search: provider lacks native web search")
	}

	return webSearchBuildResult{native: true}, nil
}
