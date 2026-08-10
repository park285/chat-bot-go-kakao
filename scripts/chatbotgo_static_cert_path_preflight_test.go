package scripts

import (
	"os"
	"os/exec"
	"path/filepath"
	"strings"
	"testing"

	"go.yaml.in/yaml/v3"
)

func TestChatbotgoRuntimeSecretFilePreflightMapsContainerCertPathsToHostMount(t *testing.T) {
	dir := t.TempDir()
	hostCertDir := filepath.Join(dir, "host-certs")

	if err := os.Mkdir(hostCertDir, 0o700); err != nil {
		t.Fatalf("Mkdir host-certs error = %v", err)
	}

	tokenPath := writeSecretFileFixture(t, hostCertDir, "metrics-auth-token", "metrics-token-fixture", 0o600)
	writeSecretFileFixture(t, hostCertDir, "chatbotgo-h3.crt", "cert-pem-fixture", 0o644)
	writeSecretFileFixture(t, hostCertDir, "chatbotgo-h3.key", "key-pem-fixture", 0o600)
	writeSecretFileFixture(t, hostCertDir, "iris-ca.pem", "ca-pem-fixture", 0o644)

	commonPath := writeRuntimeEnvFile(t, dir, "common.env", "CHATBOTGO_METRICS_AUTH_TOKEN_FILE="+tokenPath+"\n")
	botPath := writeRuntimeEnvFile(t, dir, "bot.env",
		"CHATBOTGO_H3_CERT_FILE=/run/chatbotgo/certs/chatbotgo-h3.crt\n"+
			"CHATBOTGO_H3_KEY_FILE=/run/chatbotgo/certs/chatbotgo-h3.key\n"+
			"CHATBOTGO_H3_CLIENT_CA_FILE=/run/chatbotgo/certs/iris-ca.pem\n")

	output, err := runChatbotgoRuntimeEnvLibOutput(t,
		"CHATBOTGO_HOST_CERTS_DIR="+shellQuote(hostCertDir)+
			" CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(botPath))
	if err != nil {
		t.Fatalf("preflight must inspect the host side of the cert bind mount: %v\n%s", err, output)
	}
}

func TestChatbotgoRuntimeSecretFilePreflightUsesComposeCertMountSource(t *testing.T) {
	const containerCertDir = "/run/chatbotgo/certs"

	var compose struct {
		Services map[string]struct {
			Volumes []string `yaml:"volumes"`
		} `yaml:"services"`
	}

	composePath := filepath.Join(repoRoot(t), "deploy", "compose", "chatbotgo.yml")

	data, err := os.ReadFile(composePath) //nolint:gosec // 테스트용 고정 repo 경로.
	if err != nil {
		t.Fatalf("ReadFile %s error = %v", composePath, err)
	}

	err = yaml.Unmarshal(data, &compose)
	if err != nil {
		t.Fatalf("Unmarshal %s error = %v", composePath, err)
	}

	bot, ok := compose.Services["bot-chatbotgo"]
	if !ok {
		t.Fatalf("bot-chatbotgo service missing from %s", composePath)
	}

	var composeHostCertDir string

	for _, volume := range bot.Volumes {
		parts := strings.Split(volume, ":")
		if len(parts) == 3 && parts[1] == containerCertDir && parts[2] == "ro" {
			composeHostCertDir = parts[0]
			break
		}
	}

	if composeHostCertDir == "" {
		t.Fatalf("bot-chatbotgo cert bind mount missing from volumes: %#v", bot.Volumes)
	}

	lib := filepath.Join(repoRoot(t), "scripts", "lib", "chatbotgo-runtime-env.sh")
	cmd := exec.CommandContext(t.Context(), "bash", "-c", "set -euo pipefail; source "+shellQuote(lib)+"; printf '%s\\n' \"$CHATBOTGO_HOST_CERTS_DIR\"") //nolint:gosec // 테스트용 고정 repo 경로.

	cmd.Env = append(os.Environ(), "CHATBOTGO_HOST_CERTS_DIR=/tmp/inherited-cert-source")

	output, err := cmd.CombinedOutput()
	if err != nil {
		t.Fatalf("source runtime env lib error = %v\n%s", err, output)
	}

	if got := strings.TrimSpace(string(output)); got != composeHostCertDir {
		t.Fatalf("CHATBOTGO_HOST_CERTS_DIR = %q with inherited override, want Compose cert mount source %q", got, composeHostCertDir)
	}
}
