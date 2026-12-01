package config

import (
	"os"
	"path/filepath"
	"slices"
	"strings"
	"testing"
	"time"
)

func TestIrisClientValidationPreservesBotErrorOrder(t *testing.T) {
	cfg := &Config{}
	want := []string{
		"IRIS_WEBHOOK_TOKEN is required",
		"IRIS_BOT_TOKEN is required",
		"IRIS_BASE_URL is required",
		"unsupported IRIS_TRANSPORT: ",
	}

	if got := cfg.validateBotIris(); !slices.Equal(got, want) {
		t.Fatalf("bot Iris validation errors = %v, want %v", got, want)
	}
}

func TestLoadBotPreservesImageErrorBeforeClientTimeout(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("IMAGE_QUOTA_DAILY", "invalid")
	t.Setenv("IRIS_HTTP_TIMEOUT_SECONDS", "invalid")

	_, err := LoadBot(t.Context())
	if err == nil || !strings.Contains(err.Error(), "IMAGE_QUOTA_DAILY") || strings.Contains(err.Error(), "IRIS_HTTP_TIMEOUT_SECONDS") {
		t.Fatalf("unexpected first invalid setting: %v", err)
	}
}

func TestLoadIrisClientUsesBotSettingsWithoutWebhookCredentials(t *testing.T) {
	t.Setenv("IRIS_BASE_URL", " https://iris.invalid ")
	t.Setenv("IRIS_BOT_TOKEN", " fixture-token ")
	t.Setenv("IRIS_BOT_TOKEN_FILE", "")
	t.Setenv("IRIS_TRANSPORT", " h3 ")
	t.Setenv("IRIS_H3_CA_FILE", " /nonexistent/fixture-ca.pem ")
	t.Setenv("IRIS_H3_SERVER_NAME", " iris.invalid ")
	t.Setenv("IRIS_HTTP_TIMEOUT_SECONDS", " 12 ")
	t.Setenv("IRIS_WEBHOOK_TOKEN", "")
	t.Setenv("IRIS_WEBHOOK_TOKEN_FILE", filepath.Join(t.TempDir(), "missing"))

	cfg, err := LoadIrisClient()
	if err != nil {
		t.Fatal(err)
	}

	if cfg.IrisBaseURL != "https://iris.invalid" || cfg.IrisBotToken != "fixture-token" ||
		cfg.IrisTransport != "h3" || cfg.IrisH3CACertFile != "/nonexistent/fixture-ca.pem" ||
		cfg.IrisH3ServerName != "iris.invalid" || cfg.IrisClientTimeout != 12*time.Second {
		t.Fatal("outbound Iris settings do not follow bot environment rules")
	}
}

func TestLoadIrisClientValidatesHTTPTimeout(t *testing.T) {
	t.Setenv("IRIS_BASE_URL", "https://iris.invalid")
	t.Setenv("IRIS_BOT_TOKEN", "fixture-token")
	t.Setenv("IRIS_BOT_TOKEN_FILE", "")
	t.Setenv("IRIS_TRANSPORT", "h3")

	for _, raw := range []string{"0", "-1", "oops", "9223372036854775807"} {
		t.Run(raw, func(t *testing.T) {
			t.Setenv("IRIS_HTTP_TIMEOUT_SECONDS", raw)

			if _, err := LoadIrisClient(); err == nil || !strings.Contains(err.Error(), "IRIS_HTTP_TIMEOUT_SECONDS") {
				t.Fatalf("invalid timeout accepted or misreported: %v", err)
			}
		})
	}

	t.Setenv("IRIS_HTTP_TIMEOUT_SECONDS", " ")

	cfg, err := LoadIrisClient()
	if err != nil {
		t.Fatal(err)
	}

	if cfg.IrisClientTimeout != 10*time.Second {
		t.Fatalf("default HTTP timeout = %v", cfg.IrisClientTimeout)
	}
}

func TestLoadIrisClientReadsTokenFile(t *testing.T) {
	path := filepath.Join(t.TempDir(), "token")
	if err := os.WriteFile(path, []byte("fixture-token\n"), 0o600); err != nil {
		t.Fatal(err)
	}

	t.Setenv("IRIS_BASE_URL", "http://127.0.0.1:1")
	t.Setenv("IRIS_BOT_TOKEN", "")
	t.Setenv("IRIS_BOT_TOKEN_FILE", path)
	t.Setenv("IRIS_TRANSPORT", "http1")
	t.Setenv("IRIS_HTTP_TIMEOUT_SECONDS", "")

	cfg, err := LoadIrisClient()
	if err != nil {
		t.Fatal(err)
	}

	if cfg.IrisBotToken != "fixture-token" || cfg.IrisTransport != "http1" {
		t.Fatal("file-backed token or HTTP1 transport was not loaded")
	}
}
