package config

import (
	"crypto/sha256"
	"encoding/hex"
	"strings"
)

func refreshEffectiveWorkerProfileHash(cfg *Config) {
	if cfg == nil {
		return
	}

	irisHash := strings.TrimSpace(cfg.IrisPipelineProfileHash)
	jobHash := strings.TrimSpace(cfg.ChatbotJobProfileHash)

	if irisHash == "" && jobHash == "" {
		cfg.EffectiveWorkerProfileHash = ""

		return
	}

	sum := sha256.Sum256([]byte("chatbotgo-worker-profile-v1\n" + irisHash + "\n" + jobHash))

	cfg.EffectiveWorkerProfileHash = hex.EncodeToString(sum[:])
}
