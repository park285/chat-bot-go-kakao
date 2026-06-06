package scripts

import (
	"os"
	"path/filepath"
	"slices"
	"strings"
	"testing"

	"gopkg.in/yaml.v3"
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
	if len(test) == 0 || !strings.HasPrefix(test[len(test)-1], "https://") {
		t.Fatalf("bot-chatbotgo healthcheck test = %#v, want https:// URL (H3)", test)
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
		`validate_rendered_env_file "$CHATBOTGO_COMMON_ENV_FILE" "${CHATBOTGO_COMMON_REQUIRED_KEYS[@]}"`,
		`validate_rendered_env_file "$CHATBOTGO_BOT_ENV_FILE" "${CHATBOTGO_BOT_REQUIRED_KEYS[@]}"`,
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
