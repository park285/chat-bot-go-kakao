package scripts

import (
	"os"
	"os/exec"
	"path/filepath"
	"slices"
	"strings"
	"testing"

	"go.yaml.in/yaml/v3"
)

func TestChatbotgoComposeMountsOpenBaoCerts(t *testing.T) {
	var compose struct {
		Services map[string]struct {
			Volumes []string `yaml:"volumes"`
		} `yaml:"services"`
	}

	composePath := filepath.Join("deploy", "compose", "chatbotgo.yml")

	data, err := os.ReadFile(filepath.Join(repoRoot(t), composePath)) //nolint:gosec // 테스트용 고정 경로이므로 injection 위험 없음.
	if err != nil {
		t.Fatalf("ReadFile %s error = %v", composePath, err)
	}

	if err := yaml.Unmarshal(data, &compose); err != nil {
		t.Fatalf("Unmarshal %s error = %v", composePath, err)
	}

	bot, ok := compose.Services["bot-chatbotgo"]
	if !ok {
		t.Fatalf("bot-chatbotgo service missing from %s", composePath)
	}

	const want = "/run/chatbotgo/certs:/run/chatbotgo/certs:ro"

	if slices.Contains(bot.Volumes, want) {
		return
	}

	t.Fatalf("bot-chatbotgo volumes = %#v, want %q", bot.Volumes, want)
}

func TestChatbotgoComposeUsesOpenBaoRenderedEnvFiles(t *testing.T) {
	var compose struct {
		Services map[string]struct {
			EnvFile []string `yaml:"env_file"`
			Volumes []string `yaml:"volumes"`
		} `yaml:"services"`
	}

	composePath := filepath.Join("deploy", "compose", "chatbotgo.yml")

	data, err := os.ReadFile(filepath.Join(repoRoot(t), composePath)) //nolint:gosec // 테스트용 고정 경로이므로 injection 위험 없음.
	if err != nil {
		t.Fatalf("ReadFile %s error = %v", composePath, err)
	}

	content := string(data)

	for _, legacy := range []string{"../../.env", "../../.env.chatbotgo", "../../secrets:/run/secrets:ro"} {
		if strings.Contains(content, legacy) {
			t.Fatalf("%s still references legacy runtime input %q", composePath, legacy)
		}
	}

	if err := yaml.Unmarshal(data, &compose); err != nil {
		t.Fatalf("Unmarshal %s error = %v", composePath, err)
	}

	bot, ok := compose.Services["bot-chatbotgo"]
	if !ok {
		t.Fatalf("bot-chatbotgo service missing from %s", composePath)
	}

	wantEnvFiles := []string{
		"${CHATBOTGO_COMMON_ENV_FILE:-/run/chatbotgo/common.env}",
		"${CHATBOTGO_BOT_ENV_FILE:-/run/chatbotgo/bot.env}",
	}
	if !slices.Equal(bot.EnvFile, wantEnvFiles) {
		t.Fatalf("bot-chatbotgo env_file = %#v, want %#v", bot.EnvFile, wantEnvFiles)
	}
}

func TestChatbotgoComposeUsesDedicatedObservabilityNetwork(t *testing.T) {
	var compose struct {
		Services map[string]struct {
			Networks []string `yaml:"networks"`
			Ports    []string `yaml:"ports"`
		} `yaml:"services"`
		Networks map[string]struct {
			External bool   `yaml:"external"`
			Name     string `yaml:"name"`
		} `yaml:"networks"`
	}

	composePath := filepath.Join("deploy", "compose", "chatbotgo.yml")

	data, err := os.ReadFile(filepath.Join(repoRoot(t), composePath)) //nolint:gosec // 테스트용 고정 경로이므로 injection 위험 없음.
	if err != nil {
		t.Fatalf("ReadFile %s error = %v", composePath, err)
	}

	if err := yaml.Unmarshal(data, &compose); err != nil {
		t.Fatalf("Unmarshal %s error = %v", composePath, err)
	}

	bot, ok := compose.Services["bot-chatbotgo"]
	if !ok {
		t.Fatalf("bot-chatbotgo service missing from %s", composePath)
	}

	wantNetworks := []string{"default", "infra", "observability-traces"}
	if !slices.Equal(bot.Networks, wantNetworks) {
		t.Fatalf("bot-chatbotgo networks = %#v, want %#v", bot.Networks, wantNetworks)
	}

	traces, ok := compose.Networks["observability-traces"]
	if !ok {
		t.Fatalf("%s missing observability-traces network declaration", composePath)
	}

	if !traces.External || traces.Name != "observability-traces" {
		t.Fatalf("observability-traces = %#v, want external network named observability-traces", traces)
	}

	for serviceName, service := range compose.Services {
		if serviceName != "bot-chatbotgo" && slices.Contains(service.Networks, "observability-traces") {
			t.Fatalf("service %s must not join observability-traces", serviceName)
		}
	}

	for _, published := range bot.Ports {
		for _, collectorPort := range []string{"4317", "4318", "16685", "16686", "8888", "13133"} {
			if strings.Contains(published, ":"+collectorPort) {
				t.Fatalf("bot-chatbotgo must not publish Jaeger port %s: %q", collectorPort, published)
			}
		}
	}
}

func TestChatbotgoComposeHealthcheckUsesH3(t *testing.T) {
	var compose struct {
		Services map[string]struct {
			Environment map[string]string `yaml:"environment"`
			Healthcheck struct {
				Test []string `yaml:"test"`
			} `yaml:"healthcheck"`
		} `yaml:"services"`
	}

	composePath := filepath.Join("deploy", "compose", "chatbotgo.yml")

	data, err := os.ReadFile(filepath.Join(repoRoot(t), composePath)) //nolint:gosec // 테스트용 고정 경로이므로 injection 위험 없음.
	if err != nil {
		t.Fatalf("ReadFile %s error = %v", composePath, err)
	}

	if err := yaml.Unmarshal(data, &compose); err != nil {
		t.Fatalf("Unmarshal %s error = %v", composePath, err)
	}

	bot, ok := compose.Services["bot-chatbotgo"]
	if !ok {
		t.Fatalf("bot-chatbotgo service missing from %s", composePath)
	}

	test := bot.Healthcheck.Test
	if len(test) == 0 || !strings.HasPrefix(test[len(test)-1], "https://") || !strings.HasSuffix(test[len(test)-1], "/health") {
		t.Fatalf("bot-chatbotgo healthcheck test = %#v, want H3 cache-independent /health endpoint", test)
	}

	for _, key := range []string{"HEALTHCHECK_SERVER_NAME", "HEALTHCHECK_CA_CERT_FILE"} {
		if strings.TrimSpace(bot.Environment[key]) == "" {
			t.Fatalf("bot-chatbotgo environment missing %s (required for H3 healthcheck TLS verification)", key)
		}
	}
}

func TestChatbotgoRedeployVerifiesBotViaContainerHealth(t *testing.T) {
	data, err := os.ReadFile(filepath.Join(repoRoot(t), "scripts", "chatbotgo-redeploy.sh"))
	if err != nil {
		t.Fatalf("ReadFile chatbotgo-redeploy.sh error = %v", err)
	}

	content := string(data)
	if strings.Contains(content, "wait_for_http_ok \"bot") {
		t.Fatal("chatbotgo-redeploy.sh must not probe the bot over host TCP; h3-only 컨테이너는 TCP 리스너가 없다")
	}

	if !strings.Contains(content, "wait_for_bot_container_healthy") {
		t.Fatal("chatbotgo-redeploy.sh must wait on the container healthcheck (H3-aware) for the bot")
	}

	if strings.Contains(content, "BOT_INTERNAL_READY_URL") || strings.Contains(content, "/ready (H3): ok") {
		t.Fatal("chatbotgo-redeploy.sh must not block deploys on public /ready; it is cache-only and fail-closed on cache miss")
	}
}

func TestChatbotgoRedeployDefaultsToRuntimeGroup(t *testing.T) {
	data, err := os.ReadFile(filepath.Join(repoRoot(t), "scripts", "chatbotgo-redeploy.sh"))
	if err != nil {
		t.Fatalf("ReadFile chatbotgo-redeploy.sh error = %v", err)
	}

	if !strings.Contains(string(data), "chatbotgo-runtime") {
		t.Fatal("chatbotgo-redeploy.sh must default CHATBOTGO_GID from chatbotgo-runtime group")
	}

	if !strings.Contains(string(data), "SUDO_UID") {
		t.Fatal("chatbotgo-redeploy.sh must preserve the invoking user UID when run through sudo")
	}
}

func TestChatbotgoRedeployVerifiesContainerBinaryMetadata(t *testing.T) {
	data, err := os.ReadFile(filepath.Join(repoRoot(t), "scripts", "chatbotgo-redeploy.sh"))
	if err != nil {
		t.Fatalf("ReadFile chatbotgo-redeploy.sh error = %v", err)
	}

	content := string(data)

	for _, forbidden := range []string{
		"verify_container_binary_matches_host",
		`"$ROOT_DIR/bin/bot"`,
		"host_hash",
		"sha256sum",
		"binary hash",
	} {
		if strings.Contains(content, forbidden) {
			t.Fatalf("chatbotgo-redeploy.sh must not verify source-built images against host binaries; found %q", forbidden)
		}
	}

	for _, required := range []string{
		"verify_container_binary_build_metadata",
		`require_command go`,
		`. "$ROOT_DIR/scripts/lib/chatbotgo-build-metadata.sh"`,
		`go version -m "$tmp_copy"`,
		`verify_go_build_metadata_entries "$name" "$metadata" "$want_path"`,
		`verify_container_binary_build_metadata "bot" "$BOT_CONTAINER_ID" "/app/chat-bot" "github.com/kapu/chat-bot-go-kakao/cmd/bot"`,
	} {
		if !strings.Contains(content, required) {
			t.Fatalf("chatbotgo-redeploy.sh missing container binary metadata contract %q", required)
		}
	}
}

func TestChatbotgoRedeployValidatesRenderedEnvFiles(t *testing.T) {
	data, err := os.ReadFile(filepath.Join(repoRoot(t), "scripts", "chatbotgo-redeploy.sh"))
	if err != nil {
		t.Fatalf("ReadFile chatbotgo-redeploy.sh error = %v", err)
	}

	content := string(data)
	if strings.Contains(content, "$ROOT_DIR/.env.chatbotgo") {
		t.Fatal("chatbotgo-redeploy.sh must not require repo-local .env.chatbotgo")
	}

	for _, required := range []string{
		`CHATBOTGO_COMMON_ENV_FILE="${CHATBOTGO_COMMON_ENV_FILE:-/run/chatbotgo/common.env}"`,
		`CHATBOTGO_BOT_ENV_FILE="${CHATBOTGO_BOT_ENV_FILE:-/run/chatbotgo/bot.env}"`,
		`CHATBOTGO_EFFECTIVE_REQUIRED_KEYS=(DATABASE_URL IRIS_BASE_URL IRIS_BOT_TOKEN IRIS_WEBHOOK_TOKEN SERVER_PORT VALKEY_URL)`,
		`. "$ROOT_DIR/scripts/lib/chatbotgo-runtime-env.sh"`,
		`validate_effective_env_keys "$CHATBOTGO_COMMON_ENV_FILE" "$CHATBOTGO_BOT_ENV_FILE" -- "${CHATBOTGO_EFFECTIVE_REQUIRED_KEYS[@]}"`,
		`docker compose --env-file "$CHATBOTGO_COMMON_ENV_FILE" -f "$COMPOSE_FILE" "$@"`,
		`docker compose --env-file "$CHATBOTGO_COMMON_ENV_FILE" -f "$INFRA_COMPOSE_FILE" "$@"`,
		`BOT_INTERNAL_HEALTH_URL="$(chatbotgo_h3_probe_url /health "$CHATBOTGO_COMMON_ENV_FILE" "$CHATBOTGO_BOT_ENV_FILE")"`,
	} {
		if !strings.Contains(content, required) {
			t.Fatalf("chatbotgo-redeploy.sh missing rendered env contract %q", required)
		}
	}

	for line := range strings.SplitSeq(content, "\n") {
		if strings.Contains(line, "echo ") && (strings.Contains(line, "$valkey_url") || strings.Contains(line, "$database_url") || strings.Contains(line, "${valkey_url}") || strings.Contains(line, "${database_url}")) {
			t.Fatalf("chatbotgo-redeploy.sh must not echo endpoint values: %s", line)
		}
	}
}

func TestChatbotgoRuntimeEnvLibAcceptsValidFixtures(t *testing.T) {
	valid := writeChatbotgoEnvFixture(t, map[string]string{
		"DATABASE_URL":       "postgres://chatbotgo@postgres:5432/chatbotgo",
		"IRIS_BASE_URL":      "https://iris.example.test",
		"IRIS_BOT_TOKEN":     "botfixture",
		"IRIS_WEBHOOK_TOKEN": "webhookfixture",
		"SERVER_PORT":        "31001",
		"VALKEY_URL":         "redis://valkey:6379/0",
	})

	runChatbotgoRuntimeEnvLib(t, "validate_rendered_env_file "+shellQuote(valid)+" DATABASE_URL IRIS_BASE_URL IRIS_BOT_TOKEN IRIS_WEBHOOK_TOKEN SERVER_PORT VALKEY_URL")
	runChatbotgoRuntimeEnvLib(t, "require_direct_infra_endpoints "+shellQuote(valid))
}

func TestChatbotgoRuntimeEnvLibRejectsInvalidFixtures(t *testing.T) {
	cases := []struct {
		name    string
		content string
		script  string
		want    string
	}{
		{
			name: "missing required key",
			content: strings.Join([]string{
				"DATABASE_URL=postgres://chatbotgo@postgres:5432/chatbotgo",
				"IRIS_BASE_URL=https://iris.example.test",
				"IRIS_BOT_TOKEN=botfixture",
				"VALKEY_URL=redis://valkey:6379/0",
			}, "\n") + "\n",
			script: "validate_rendered_env_file %s DATABASE_URL IRIS_BASE_URL IRIS_BOT_TOKEN IRIS_WEBHOOK_TOKEN VALKEY_URL",
			want:   "missing required env key: IRIS_WEBHOOK_TOKEN",
		},
		{
			name: "invalid env format",
			content: strings.Join([]string{
				"DATABASE_URL=postgres://chatbotgo@postgres:5432/chatbotgo",
				"bad key=value",
				"VALKEY_URL=redis://valkey:6379/0",
			}, "\n") + "\n",
			script: "validate_rendered_env_file %s DATABASE_URL VALKEY_URL",
			want:   "invalid KEY=VALUE format",
		},
		{
			name: "host docker internal valkey",
			content: "DATABASE_URL=postgres://chatbotgo@postgres:5432/chatbotgo\n" +
				"VALKEY_URL=redis://host.docker.internal:6379/0\n",
			script: "require_direct_infra_endpoints %s",
			want:   "uses host.docker.internal for VALKEY_URL",
		},
		{
			name: "host docker internal postgres",
			content: "DATABASE_URL=postgres://chatbotgo@host.docker.internal:5432/chatbotgo\n" +
				"VALKEY_URL=redis://valkey:6379/0\n",
			script: "require_direct_infra_endpoints %s",
			want:   "uses host.docker.internal for DATABASE_URL",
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

			if !strings.Contains(output, tt.want) {
				t.Fatalf("expected output to contain %q, got:\n%s", tt.want, output)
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

	for _, key := range []string{"DATABASE_URL", "IRIS_BASE_URL", "IRIS_BOT_TOKEN", "IRIS_WEBHOOK_TOKEN", "SERVER_PORT", "VALKEY_URL"} {
		if value, ok := values[key]; ok {
			lines = append(lines, key+"="+value)
		}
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
