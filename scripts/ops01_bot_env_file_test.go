package scripts

import (
	"path/filepath"
	"strings"
	"testing"
)

func TestOPS01BotContainerDoesNotLoadComposeInterpolationEnv(t *testing.T) {
	t.Parallel()

	rel := filepath.Join("deploy", "compose", "chatbotgo.yml")

	var lines []string

	for line := range strings.SplitSeq(readRepoTextFile(t, rel), "\n") {
		if !strings.HasPrefix(strings.TrimSpace(line), "#") {
			lines = append(lines, line)
		}
	}

	content := strings.Join(lines, "\n")

	for _, forbidden := range []string{
		"CHATBOTGO_COMMON_ENV_FILE",
		"common.env",
		"POSTGRES_PASSWORD",
		"CHATBOT_DB_PASSWORD",
		"POSTGRES_EXPORTER_PASSWORD",
	} {
		if strings.Contains(content, forbidden) {
			t.Fatalf("%s must not expose the compose interpolation env (%q) to the bot container", rel, forbidden)
		}
	}

	if !strings.Contains(content, "${CHATBOTGO_BOT_ENV_FILE:-/etc/stack-secrets/chatbotgo/bot.env}") {
		t.Fatalf("%s must load bot.env as the only bot env_file", rel)
	}
}
