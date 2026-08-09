package scripts

import (
	"os"
	"path/filepath"
	"testing"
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
