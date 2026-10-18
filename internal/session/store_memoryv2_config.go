package session

import "strings"

func resolveMemoryV2DefaultModel(opts MemoryV2Options) string {
	defaultModel := strings.TrimSpace(opts.DefaultModel)
	if defaultModel == "" {
		defaultModel = strings.TrimSpace(opts.PatchModel)
	}

	if defaultModel == "" {
		defaultModel = "gpt-5.4-nano"
	}

	return defaultModel
}
