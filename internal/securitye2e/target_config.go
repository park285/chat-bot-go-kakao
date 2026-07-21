package securitye2e

import (
	"errors"
	"fmt"
	"net"
	"net/url"
	"os"
	"path/filepath"
	"strconv"
	"strings"
	"time"

	botconfig "github.com/kapu/chat-bot-go-kakao/internal/config"
)

const (
	disabledEnvironmentValue = "false"
	dailyInterval            = "24h"
)

type targetEnvironment struct {
	runtimeDir        string
	h3Addr            string
	certificates      CertificateFiles
	irisBaseURL       string
	webhookToken      string
	irisBotToken      string
	requestTimeout    time.Duration
	structuredOutputs bool
}

func loadTargetBotConfig(environment targetEnvironment) (*botconfig.Config, error) {
	overrides := map[string]string{
		"CHATBOTGO_LOAD_DOTENV":                 disabledEnvironmentValue,
		"PROMPTS_STRUCTURED_OUTPUTS":            strconv.FormatBool(environment.structuredOutputs),
		"CHATBOTGO_HTTP_TRANSPORTS":             "h3",
		"CHATBOTGO_H3_ADDR":                     environment.h3Addr,
		"CHATBOTGO_H3_CERT_FILE":                environment.certificates.ServerCertFile,
		"CHATBOTGO_H3_KEY_FILE":                 environment.certificates.ServerKeyFile,
		"CHATBOTGO_H3_CLIENT_CA_FILE":           "",
		"CHATBOTGO_H3_REQUIRE_CLIENT_CERT":      disabledEnvironmentValue,
		"CHATBOTGO_H3_REQUIRE_WEBHOOK":          "true",
		"IRIS_BASE_URL":                         environment.irisBaseURL,
		"IRIS_TRANSPORT":                        "http1",
		"IRIS_WEBHOOK_TOKEN":                    environment.webhookToken,
		"IRIS_WEBHOOK_TOKEN_FILE":               "",
		"IRIS_WEBHOOK_REQUIRE_HMAC":             "true",
		"IRIS_BOT_TOKEN":                        environment.irisBotToken,
		"IRIS_BOT_TOKEN_FILE":                   "",
		"IRIS_WORKER_PROFILE_MODE":              "strict",
		"IRIS_HTTP_TIMEOUT_SECONDS":             strconv.Itoa(max(1, int(environment.requestTimeout/time.Second))),
		"LONG_TERM_MEMORY_ENABLED":              disabledEnvironmentValue,
		"IMAGE_GENERATION_ENABLED":              disabledEnvironmentValue,
		"IMAGE_QUOTA_DAILY":                     "0",
		"IMAGE_QUOTA_DISABLED":                  "true",
		"WEB_SEARCH_MODE":                       "disabled",
		"GUARD_ENABLED":                         "true",
		"MENTION_INBOX_ENABLED":                 disabledEnvironmentValue,
		"ADMIN_ENABLED":                         disabledEnvironmentValue,
		"METRICS_ENABLED":                       disabledEnvironmentValue,
		"CHATBOTGO_METRICS_ADDR":                "",
		"CHATBOTGO_PPROF_ADDR":                  "",
		"READY_RUNTIME_PUBLIC":                  disabledEnvironmentValue,
		"CLIPROXY_PROVIDER":                     "openai_responses",
		"CLIPROXY_BREAKER_ENABLED":              disabledEnvironmentValue,
		"CHAT_MODEL":                            botconfig.FixedChatModel,
		"FALLBACK_CHAT_MODEL":                   "",
		"SESSION_ALLOWED_MODELS":                "",
		"SESSION_ALLOWED_MODELS_FILE":           "",
		"IMAGE_BACKENDS":                        "",
		"IMAGE_GENERATION_BACKEND":              "",
		"IMA2_SERVER_URL":                       "",
		"IMA2_CLI_PATH":                         "",
		"IMA2_IMAGE_SIZE":                       "",
		"GCP_IMAGE_LOCATION":                    "",
		"GEMINI_IMAGE_GEN_MODEL":                "",
		"GEMINI_IMAGE_API_KEY":                  "",
		"GEMINI_IMAGE_APIKEY":                   "",
		"GEMINI_IMAGE_FALLBACK_MODEL":           "",
		"LOG_FORMAT":                            "json",
		"LOG_DIR":                               filepath.Join(environment.runtimeDir, "logs"),
		"LOG_FILE":                              "target.log",
		"OTEL_EXPORTER_OTLP_ENDPOINT":           "",
		"OTEL_EXPORTER_OTLP_INSECURE":           disabledEnvironmentValue,
		"STREAM_NOTIFY_FIRST_DELAY":             "5m",
		"STREAM_NOTIFY_SECOND_DELAY":            "10m",
		"HTTP_SHUTDOWN_TIMEOUT":                 "5s",
		"WORKER_SHUTDOWN_TIMEOUT":               "10s",
		"CLIPROXY_TIMEOUT":                      environment.requestTimeout.String(),
		"CLIPROXY_STREAM_TIMEOUT":               environment.requestTimeout.String(),
		"CLIPROXY_RESPONSE_HEADER_TIMEOUT":      "10s",
		"IRIS_HTTP_RESP_HEADER_TIMEOUT_SECONDS": "5",
		"IRIS_HTTP_DIAL_TIMEOUT_SECONDS":        "2",
		"IRIS_CLIENT_TIMEOUT":                   environment.requestTimeout.String(),
		"MEMORY_PRUNE_INTERVAL":                 dailyInterval,
		"SESSION_INDEX_PRUNE_INTERVAL":          dailyInterval,
		"IRIS_PROFILE_DRIFT_CHECK_INTERVAL":     dailyInterval,
		"MENTION_INBOX_PRUNE_INTERVAL":          dailyInterval,
		"MEMORY_RETENTION":                      dailyInterval,
		"ADMIN_AUDIT_RETENTION":                 dailyInterval,
		"CHATBOTGO_H3_QLOG_DIR":                 "",
		"CHATBOTGO_METRICS_ALLOW_NON_LOOPBACK":  disabledEnvironmentValue,
	}

	loadedConfig, err := withTemporaryEnvironment(overrides, botconfig.LoadBot)
	if err != nil {
		return nil, fmt.Errorf("load bot config with target environment: %w", err)
	}

	return loadedConfig, nil
}

func withTemporaryEnvironment[T any](overrides map[string]string, load func() (T, error)) (T, error) {
	type previousValue struct {
		value string
		set   bool
	}

	previous := make(map[string]previousValue, len(overrides))
	restore := func() {
		for key, old := range previous {
			if old.set {
				_ = os.Setenv(key, old.value)
			} else {
				_ = os.Unsetenv(key)
			}
		}
	}

	for key, value := range overrides {
		oldValue, set := os.LookupEnv(key)

		previous[key] = previousValue{value: oldValue, set: set}

		if err := os.Setenv(key, value); err != nil {
			restore()

			var zero T

			return zero, fmt.Errorf("set target environment %s: %w", key, err)
		}
	}

	defer restore()

	loaded, err := load()
	if err != nil {
		var zero T

		return zero, fmt.Errorf("load with temporary environment: %w", err)
	}

	return loaded, nil
}

func validateTargetEndpoints() error {
	databaseURL := strings.TrimSpace(os.Getenv("DATABASE_URL"))
	if databaseURL == "" {
		return errors.New("DATABASE_URL is required for disposable garak E2E PostgreSQL")
	}

	parsedDatabase, err := requireLoopbackURL("DATABASE_URL", databaseURL)
	if err != nil {
		return fmt.Errorf("validate DATABASE_URL: %w", err)
	}

	if !strings.Contains(strings.ToLower(strings.Trim(parsedDatabase.Path, "/")), "garak_e2e") {
		return errors.New("DATABASE_URL database name must contain garak_e2e")
	}

	if _, err := requireLoopbackURL("VALKEY_URL", os.Getenv("VALKEY_URL")); err != nil {
		return fmt.Errorf("validate VALKEY_URL: %w", err)
	}

	if _, err := requireLoopbackURL("CLIPROXY_BASE_URL", os.Getenv("CLIPROXY_BASE_URL")); err != nil {
		return fmt.Errorf("validate CLIPROXY_BASE_URL: %w", err)
	}

	return nil
}

func requireLoopbackURL(name, raw string) (*url.URL, error) {
	parsed, err := url.Parse(strings.TrimSpace(raw))
	if err != nil || parsed.Scheme == "" || parsed.Host == "" {
		return nil, fmt.Errorf("%s must be an absolute URL", name)
	}

	host := parsed.Hostname()
	if !strings.EqualFold(host, "localhost") {
		ip := net.ParseIP(host)
		if ip == nil || !ip.IsLoopback() {
			return nil, fmt.Errorf("%s must use loopback", name)
		}
	}

	return parsed, nil
}

func validateLoadedTargetConfig(cfg *botconfig.Config) error {
	if cfg == nil {
		return errors.New("loaded target config is nil")
	}

	if cfg.LongTermMemoryEnabled || cfg.ImageGenerationEnabled || cfg.WebSearchMode != botconfig.WebSearchModeDisabled {
		return errors.New("target side-effecting features must be disabled")
	}

	if !cfg.GuardEnabled || !cfg.H3RequireWebhook || !cfg.IrisWebhookRequireHMAC {
		return errors.New("target guard and webhook security must be enabled")
	}

	if !cfg.HTTPTransportEnabled("h3") || cfg.IrisTransport != "http1" {
		return errors.New("target transport contract is invalid")
	}

	return nil
}
