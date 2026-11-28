package scripts

import (
	"maps"
	"os"
	"os/exec"
	"path/filepath"
	"strings"
	"testing"
)

const (
	valkeyURLEnvKey     = "VALKEY_URL"
	wrongValkeyFilePath = "/run/chatbotgo/secrets/valkey-other-password"
	valkeyDataFilePath  = "/run/chatbotgo/secrets/valkey-cache-password"
)

const (
	valkeyCacheAccount = "chatbotgo-cache"
	wrongValkeyAccount = "chatbotgo-other"
)

func TestChatbotgoRuntimeEnvLibAcceptsValidFixtures(t *testing.T) {
	valid := writeChatbotgoEnvFixture(t, map[string]string{
		"IRIS_BASE_URL":        "https://iris.example.test",
		"IRIS_BOT_TOKEN":       "botfixture",
		"IRIS_WEBHOOK_TOKEN":   "webhookfixture",
		"SERVER_PORT":          "31001",
		"VALKEY_USERNAME":      valkeyCacheAccount,
		"VALKEY_PASSWORD_FILE": valkeyDataFilePath,
		"VALKEY_TLS_CA_FILE":   "/run/chatbotgo/certs/iris-ca.pem",
		valkeyURLEnvKey:        "rediss://100.100.1.8:16380/0",
	})

	runChatbotgoRuntimeEnvLib(t, "validate_rendered_env_file "+shellQuote(valid)+" IRIS_BASE_URL IRIS_BOT_TOKEN IRIS_WEBHOOK_TOKEN SERVER_PORT VALKEY_URL")
	runChatbotgoRuntimeEnvLib(t, "require_runtime_infra_endpoints "+shellQuote(valid))
}

func TestChatbotgoRuntimeEnvLibRejectsInvalidFixtures(t *testing.T) {
	cases := []struct {
		name    string
		content string
		script  string
	}{
		{
			name: "missing required key",
			content: strings.Join([]string{
				"IRIS_BASE_URL=https://iris.example.test",
				"IRIS_BOT_TOKEN=botfixture",
				"VALKEY_URL=redis://valkey:6379/0",
			}, "\n") + "\n",
			script: "validate_rendered_env_file %s IRIS_BASE_URL IRIS_BOT_TOKEN IRIS_WEBHOOK_TOKEN VALKEY_URL",
		},
		{
			name: "invalid env format",
			content: strings.Join([]string{
				"IRIS_BASE_URL=https://iris.example.test",
				"bad key=value",
				"VALKEY_URL=redis://valkey:6379/0",
			}, "\n") + "\n",
			script: "validate_rendered_env_file %s IRIS_BASE_URL VALKEY_URL",
		},
		{
			name:    "host docker internal valkey",
			content: "VALKEY_URL=rediss://host.docker.internal:16380/0\nVALKEY_USERNAME=" + valkeyCacheAccount + "\nVALKEY_PASSWORD_FILE=" + valkeyDataFilePath + "\nVALKEY_TLS_CA_FILE=/run/chatbotgo/certs/iris-ca.pem\n",
			script:  "require_runtime_infra_endpoints %s",
		},
	}

	for _, tt := range cases {
		t.Run(tt.name, func(t *testing.T) {
			path := filepath.Join(t.TempDir(), "runtime.env")
			if err := os.WriteFile(path, []byte(tt.content), 0o600); err != nil {
				t.Fatalf("WriteFile runtime.env error = %v", err)
			}

			output, err := runChatbotgoRuntimeEnvLibOutput(t, strings.Replace(tt.script, "%s", shellQuote(path), 1))
			if err == nil {
				t.Fatalf("expected validation to fail, output:\n%s", output)
			}

			for _, secretValue := range []string{"botfixture", "webhookfixture"} {
				if strings.Contains(output, secretValue) {
					t.Fatalf("validation output leaked secret value %q:\n%s", secretValue, output)
				}
			}
		})
	}
}

func writeChatbotgoEnvFixture(t *testing.T, values map[string]string) string {
	t.Helper()

	lines := make([]string, 0, len(values))

	for key, value := range values {
		lines = append(lines, key+"="+value)
	}

	path := filepath.Join(t.TempDir(), "runtime.env")
	if err := os.WriteFile(path, []byte(strings.Join(lines, "\n")+"\n"), 0o600); err != nil {
		t.Fatalf("WriteFile runtime.env error = %v", err)
	}

	return path
}

func TestChatbotgoRuntimeEnvLibKeepsValueFromEarlierFileWhenLaterFileLacksKey(t *testing.T) {
	dir := t.TempDir()
	commonPath := filepath.Join(dir, "common.env")
	botPath := filepath.Join(dir, "bot.env")

	if err := os.WriteFile(commonPath, []byte("CHATBOTGO_H3_ADDR=:9999\n"), 0o600); err != nil {
		t.Fatalf("WriteFile common.env error = %v", err)
	}

	if err := os.WriteFile(botPath, []byte("SERVER_PORT=31001\n"), 0o600); err != nil {
		t.Fatalf("WriteFile bot.env error = %v", err)
	}

	output, err := runChatbotgoRuntimeEnvLibOutput(t,
		"read_env_assignment_from_files CHATBOTGO_H3_ADDR "+shellQuote(commonPath)+" "+shellQuote(botPath))
	if err != nil {
		t.Fatalf("read_env_assignment_from_files error = %v\n%s", err, output)
	}

	if got := strings.TrimSpace(output); got != ":9999" {
		t.Fatalf("effective CHATBOTGO_H3_ADDR = %q, want :9999 (later file without the key must not erase the earlier value)", got)
	}
}

func TestChatbotgoRuntimeEnvLibLaterFileOverridesEarlierValue(t *testing.T) {
	dir := t.TempDir()
	commonPath := filepath.Join(dir, "common.env")
	botPath := filepath.Join(dir, "bot.env")

	if err := os.WriteFile(commonPath, []byte("CHATBOTGO_H3_ADDR=:9999\n"), 0o600); err != nil {
		t.Fatalf("WriteFile common.env error = %v", err)
	}

	if err := os.WriteFile(botPath, []byte("CHATBOTGO_H3_ADDR=:31001\n"), 0o600); err != nil {
		t.Fatalf("WriteFile bot.env error = %v", err)
	}

	output, err := runChatbotgoRuntimeEnvLibOutput(t,
		"read_env_assignment_from_files CHATBOTGO_H3_ADDR "+shellQuote(commonPath)+" "+shellQuote(botPath))
	if err != nil {
		t.Fatalf("read_env_assignment_from_files error = %v\n%s", err, output)
	}

	if got := strings.TrimSpace(output); got != ":31001" {
		t.Fatalf("effective CHATBOTGO_H3_ADDR = %q, want :31001 (later file with the key must win)", got)
	}
}

func runChatbotgoRuntimeEnvLib(t *testing.T, script string) {
	t.Helper()

	output, err := runChatbotgoRuntimeEnvLibOutput(t, script)
	if err != nil {
		t.Fatalf("runtime env lib command failed: %v\n%s", err, output)
	}
}

func runChatbotgoRuntimeEnvLibOutput(t *testing.T, script string) (string, error) {
	t.Helper()

	lib := filepath.Join(repoRoot(t), "scripts", "lib", "chatbotgo-runtime-env.sh")
	cmd := exec.CommandContext(t.Context(), "bash", "-c", "set -euo pipefail; source "+shellQuote(lib)+"; "+script) //nolint:gosec // 테스트 fixture 경로와 고정 script만 사용합니다.
	output, err := cmd.CombinedOutput()

	return string(output), err
}

func TestChatbotgoRuntimeEnvLibRequiresCentralEndpoints(t *testing.T) {
	for _, tc := range []struct {
		name      string
		override  map[string]string
		wantError bool
	}{
		{name: "authenticated direct TLS endpoint"},
		{name: "retired PostgreSQL endpoint ignored", override: map[string]string{"DATABASE_URL": "postgres://chatbot_runtime@evil.example:6432/chatbot"}},
		{name: "plaintext", override: map[string]string{valkeyURLEnvKey: "redis://100.100.1.8:16380/0"}, wantError: true},
		{name: "foreign node", override: map[string]string{valkeyURLEnvKey: "rediss://100.100.1.5:16380/0"}, wantError: true},
		{name: "wrong database", override: map[string]string{valkeyURLEnvKey: "rediss://100.100.1.8:16380/1"}, wantError: true},
		{name: "mixed discovery", override: map[string]string{"VALKEY_SENTINEL_ADDRS": "100.100.1.3:26379"}, wantError: true},
		{name: "missing CA", override: map[string]string{"VALKEY_TLS_CA_FILE": ""}, wantError: true},
		{name: "wrong account", override: map[string]string{"VALKEY_USERNAME": wrongValkeyAccount}, wantError: true},
		{name: "wrong credential file", override: map[string]string{"VALKEY_PASSWORD_FILE": wrongValkeyFilePath}, wantError: true},
		{name: "ambiguous endpoint", override: map[string]string{"VALKEY_URL_FILE": "/run/chatbotgo/secrets/old-url"}, wantError: true},
	} {
		t.Run(tc.name, func(t *testing.T) {
			values := map[string]string{
				"VALKEY_USERNAME":      valkeyCacheAccount,
				"VALKEY_PASSWORD_FILE": valkeyDataFilePath,
				"VALKEY_TLS_CA_FILE":   "/run/chatbotgo/certs/iris-ca.pem",
				valkeyURLEnvKey:        "rediss://100.100.1.8:16380",
			}
			maps.Copy(values, tc.override)

			output, err := runChatbotgoRuntimeEnvLibOutput(t, "require_runtime_infra_endpoints "+shellQuote(writeChatbotgoEnvFixture(t, values)))
			if (err != nil) != tc.wantError {
				t.Fatalf("deployment endpoints: err=%v output=%s", err, output)
			}
		})
	}
}
