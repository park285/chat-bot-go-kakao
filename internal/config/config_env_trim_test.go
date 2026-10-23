package config

import "testing"

func TestApplyBotHTTPTransportEnvConfigTrimsWhitespace(t *testing.T) {
	cfg := &Config{ServerPort: 30001}

	t.Setenv("CHATBOTGO_H3_CERT_FILE", "  /run/chatbotgo/certs/chatbotgo-h3.crt  ")
	t.Setenv("CHATBOTGO_H3_KEY_FILE", "  /run/chatbotgo/certs/chatbotgo-h3.key  ")
	t.Setenv("CHATBOTGO_H3_QLOG_DIR", "  /var/log/chatbotgo/qlog  ")

	if err := applyBotHTTPTransportEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotHTTPTransportEnvConfig() error = %v", err)
	}

	if cfg.H3CertFile != "/run/chatbotgo/certs/chatbotgo-h3.crt" {
		t.Fatalf("H3CertFile = %q", cfg.H3CertFile)
	}

	if cfg.H3KeyFile != "/run/chatbotgo/certs/chatbotgo-h3.key" {
		t.Fatalf("H3KeyFile = %q", cfg.H3KeyFile)
	}

	if cfg.H3QlogDir != "/var/log/chatbotgo/qlog" {
		t.Fatalf("H3QlogDir = %q", cfg.H3QlogDir)
	}
}

func TestApplyBotIrisEnvConfigTrimsWhitespace(t *testing.T) {
	cfg := &Config{}

	t.Setenv("IRIS_H3_CA_FILE", "  /run/iris/h3-ca.crt  ")
	t.Setenv("IRIS_H3_SERVER_NAME", "  iris.internal  ")

	if err := applyBotIrisEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotIrisEnvConfig() error = %v", err)
	}

	if cfg.IrisH3CACertFile != "/run/iris/h3-ca.crt" {
		t.Fatalf("IrisH3CACertFile = %q", cfg.IrisH3CACertFile)
	}

	if cfg.IrisH3ServerName != "iris.internal" {
		t.Fatalf("IrisH3ServerName = %q", cfg.IrisH3ServerName)
	}
}

func TestApplyBotOpenAIEnvConfigTrimsWhitespace(t *testing.T) {
	cfg := &Config{}

	t.Setenv("CHAT_REASONING_EFFORT", "  high  ")

	if err := applyBotAIEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotAIEnvConfig() error = %v", err)
	}

	if cfg.ChatReasoningEffort != "high" {
		t.Fatalf("ChatReasoningEffort = %q", cfg.ChatReasoningEffort)
	}
}

func TestApplySharedBaseEnvConfigTrimsOTelWhitespace(t *testing.T) {
	cfg := &Config{}

	t.Setenv("OTEL_SERVICE_VERSION", "  1.2.3  ")
	t.Setenv("OTEL_ENVIRONMENT", "  staging  ")
	t.Setenv("OTEL_EXPORTER_OTLP_ENDPOINT", "  localhost:4317  ")

	if err := applySharedBaseEnvConfig(cfg); err != nil {
		t.Fatalf("applySharedBaseEnvConfig() error = %v", err)
	}

	if cfg.OTelServiceVersion != "1.2.3" {
		t.Fatalf("OTelServiceVersion = %q", cfg.OTelServiceVersion)
	}

	if cfg.OTelEnvironment != "staging" {
		t.Fatalf("OTelEnvironment = %q", cfg.OTelEnvironment)
	}

	if cfg.OTelExporterEndpoint != "localhost:4317" {
		t.Fatalf("OTelExporterEndpoint = %q", cfg.OTelExporterEndpoint)
	}
}
