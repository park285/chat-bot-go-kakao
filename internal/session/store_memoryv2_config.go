package session

import (
	"strings"
	"time"
)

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

func resolveMemoryV2PatchTimeout(opts MemoryV2Options) time.Duration {
	timeout := opts.PatchTimeout
	if timeout <= 0 {
		timeout = 12 * time.Second
	}

	return timeout
}

func resolveMemoryV2CompactTimeout(opts MemoryV2Options, patchTimeout time.Duration) time.Duration {
	compactTimeout := opts.CompactTimeout
	if compactTimeout <= 0 {
		compactTimeout = patchTimeout + 5*time.Second
	}

	if compactTimeout < 15*time.Second {
		compactTimeout = 15 * time.Second
	}

	return compactTimeout
}
