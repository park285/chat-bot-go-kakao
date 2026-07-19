package app

import (
	"errors"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

type webSearchBuildResult struct {
	native bool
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
