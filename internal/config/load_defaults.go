package config

import (
	"os"
	"strings"
)

func applyRoleDefaults(cfg *Config, role string) {
	if strings.TrimSpace(os.Getenv("OTEL_SERVICE_NAME")) == "" && role == "memory" {
		cfg.OTelServiceName = "chat-bot-go-kakao-memory"
	}

	if strings.TrimSpace(os.Getenv("LOG_FILE")) == "" && role == "memory" {
		cfg.LogFile = "memory-service.log"
	}
}
