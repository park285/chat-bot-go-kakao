package scripts

import (
	"os"
	"path/filepath"
	"slices"
	"strings"
	"testing"

	"go.yaml.in/yaml/v3"
)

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
