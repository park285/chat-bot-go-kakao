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

	data, err := os.ReadFile(filepath.Join(repoRoot(t), "docker-compose.chatbotgo.yml"))
	if err != nil {
		t.Fatalf("ReadFile docker-compose.chatbotgo.yml error = %v", err)
	}

	if err := yaml.Unmarshal(data, &compose); err != nil {
		t.Fatalf("Unmarshal docker-compose.chatbotgo.yml error = %v", err)
	}

	bot, ok := compose.Services["bot-chatbotgo"]
	if !ok {
		t.Fatal("bot-chatbotgo service missing from docker-compose.chatbotgo.yml")
	}

	const want = "/run/chatbotgo/certs:/run/chatbotgo/certs:ro"

	if slices.Contains(bot.Volumes, want) {
		return
	}

	t.Fatalf("bot-chatbotgo volumes = %#v, want %q", bot.Volumes, want)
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
