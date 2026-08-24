package securitye2e

import (
	"errors"
	"fmt"
	"net"
	"net/url"
	"os"
	"path/filepath"
	"runtime"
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
	profilePath, err := writeTargetWorkerProfile(environment.runtimeDir)
	if err != nil {
		return nil, fmt.Errorf("prepare target worker profile: %w", err)
	}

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
		"IRIS_HTTP_TIMEOUT_SECONDS":             strconv.Itoa(max(1, int(environment.requestTimeout/time.Second))),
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
		"CHAT_MODEL":                            botconfig.DefaultChatModel,
		"FALLBACK_CHAT_MODEL":                   "",
		"LOG_FORMAT":                            "json",
		"LOG_DIR":                               filepath.Join(environment.runtimeDir, "logs"),
		"LOG_FILE":                              "target.log",
		"OTEL_EXPORTER_OTLP_ENDPOINT":           "",
		"OTEL_EXPORTER_OTLP_INSECURE":           disabledEnvironmentValue,
		"STREAM_NOTIFY_FIRST_DELAY":             "5m",
		"STREAM_NOTIFY_SECOND_DELAY":            "10m",
		"HTTP_SHUTDOWN_TIMEOUT":                 "5s",
		"STACK_WORKER_PROFILE_FILE":             profilePath,
		"CLIPROXY_TIMEOUT":                      environment.requestTimeout.String(),
		"CLIPROXY_STREAM_TIMEOUT":               environment.requestTimeout.String(),
		"CLIPROXY_RESPONSE_HEADER_TIMEOUT":      "10s",
		"IRIS_HTTP_RESP_HEADER_TIMEOUT_SECONDS": "5",
		"IRIS_HTTP_DIAL_TIMEOUT_SECONDS":        "2",
		"SESSION_INDEX_PRUNE_INTERVAL":          dailyInterval,
		"MENTION_INBOX_PRUNE_INTERVAL":          dailyInterval,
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

func writeTargetWorkerProfile(runtimeDir string) (string, error) {
	_, sourceFile, _, ok := runtime.Caller(0)
	if !ok {
		return "", errors.New("resolve security e2e source path")
	}

	sourcePath := filepath.Join(filepath.Dir(sourceFile), "..", "config", "testdata", "stack-worker-profile.json")

	// #nosec G304 -- sourcePath is derived from this compiled test helper's source directory.
	contents, err := os.ReadFile(sourcePath)
	if err != nil {
		return "", fmt.Errorf("read security e2e worker profile: %w", err)
	}

	targetPath := filepath.Join(runtimeDir, "stack-worker-profile.json")
	// #nosec G703 -- runtimeDir is the caller-owned isolated security test directory.
	if err := os.WriteFile(targetPath, contents, 0o600); err != nil {
		return "", fmt.Errorf("write security e2e worker profile: %w", err)
	}

	return targetPath, nil
}

func withTemporaryEnvironment[T any](overrides map[string]string, load func() (T, error)) (loaded T, err error) {
	type previousValue struct {
		value string
		set   bool
	}

	previous := make(map[string]previousValue, len(overrides))
	restore := func() error {
		var restoreErr error

		for key, old := range previous {
			var envErr error

			if old.set {
				envErr = os.Setenv(key, old.value)
			} else {
				envErr = os.Unsetenv(key)
			}

			if envErr != nil {
				restoreErr = errors.Join(restoreErr, fmt.Errorf("restore target environment %s: %w", key, envErr))
			}
		}

		return restoreErr
	}

	for key, value := range overrides {
		oldValue, set := os.LookupEnv(key)

		previous[key] = previousValue{value: oldValue, set: set}

		if setErr := os.Setenv(key, value); setErr != nil {
			var zero T

			return zero, errors.Join(fmt.Errorf("set target environment %s: %w", key, setErr), restore())
		}
	}

	defer func() {
		err = errors.Join(err, restore())
	}()

	loaded, err = load()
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

	if cfg.ImageGenerationEnabled || cfg.WebSearchMode != botconfig.WebSearchModeDisabled {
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
