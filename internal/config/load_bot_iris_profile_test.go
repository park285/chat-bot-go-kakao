package config

import (
	"testing"
	"time"
)

func TestApplyBotWebhookEnvConfigFailsWhenIrisProfileUnavailable(t *testing.T) {
	cfg := unavailableIrisProfileConfig()
	if err := applyBotWebhookEnvConfig(t.Context(), cfg); err == nil {
		t.Fatal("applyBotWebhookEnvConfig() error = nil, want profile fetch error")
	}
}

func TestApplyBotWebhookEnvConfigFailsWhenProfileDisabled(t *testing.T) {
	cfg := &Config{}
	if err := applyBotWebhookEnvConfig(t.Context(), cfg); err == nil {
		t.Fatal("applyBotWebhookEnvConfig() error = nil, want disabled profile error")
	}
}

func unavailableIrisProfileConfig() *Config {
	return &Config{
		IrisConfig: IrisConfig{
			IrisBaseURL:               "http://127.0.0.1:1",
			IrisBotToken:              "bot-token",
			IrisTransport:             protocolHTTP1,
			IrisClientTimeout:         20 * time.Millisecond,
			IrisDialTimeout:           time.Millisecond,
			IrisResponseHeaderTimeout: time.Millisecond,
			IrisIdleConnTimeout:       time.Millisecond,
			IrisMaxIdleConns:          1,
			IrisMaxIdleConnsPerHost:   1,
		},
	}
}
