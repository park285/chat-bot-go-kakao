package scripts

import (
	"os"
	"path/filepath"
	"strings"
	"testing"
)

func TestChatbotgoRuntimeSecretFilePreflightAcceptsRenderedFiles(t *testing.T) {
	const fixtureCanary = "canary-0123456789abcdef"

	dir := t.TempDir()
	tokenPath := writeSecretFileFixture(t, dir, "metrics-auth-token", fixtureCanary, 0o640)
	adminPath := writeSecretFileFixture(t, dir, "admin-token", "admin-token-fixture", 0o600)
	commonPath := writeRuntimeEnvFile(t, dir, "common.env", "CHATBOTGO_METRICS_AUTH_TOKEN_FILE="+tokenPath+"\n")
	botPath := writeRuntimeEnvFile(t, dir, "bot.env", "ADMIN_TOKEN_FILE="+adminPath+"\n")

	output, err := runChatbotgoRuntimeEnvLibOutput(t,
		"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(botPath))
	if err != nil {
		t.Fatalf("secret file preflight failed: %v\n%s", err, output)
	}

	if !strings.Contains(output, "runtime secret files preflight ok") {
		t.Fatalf("preflight success output missing summary:\n%s", output)
	}

	if strings.Contains(output, fixtureCanary) {
		t.Fatalf("preflight output leaked secret value:\n%s", output)
	}
}

type unreadySecretFileCase struct {
	name    string
	prepare func(t *testing.T, dir string) string
	want    string
}

func unreadySecretFileCases() []unreadySecretFileCase {
	return append(unreadySecretContentCases(), unreadySecretShapeCases()...)
}

func unreadySecretContentCases() []unreadySecretFileCase {
	return []unreadySecretFileCase{
		{
			name:    "missing",
			prepare: func(_ *testing.T, dir string) string { return filepath.Join(dir, "absent-token") },
			want:    "CHATBOTGO_METRICS_AUTH_TOKEN_FILE is missing",
		},
		{
			name: "empty",
			prepare: func(t *testing.T, dir string) string {
				t.Helper()

				return writeSecretFileFixture(t, dir, "empty-token", "", 0o600)
			},
			want: "CHATBOTGO_METRICS_AUTH_TOKEN_FILE is empty",
		},
		{
			name: "whitespace only",
			prepare: func(t *testing.T, dir string) string {
				t.Helper()

				return writeSecretFileFixture(t, dir, "whitespace-token", "\n", 0o600)
			},
			want: "CHATBOTGO_METRICS_AUTH_TOKEN_FILE is whitespace-only",
		},
	}
}

func unreadySecretShapeCases() []unreadySecretFileCase {
	return []unreadySecretFileCase{
		{
			name: "world readable",
			prepare: func(t *testing.T, dir string) string {
				t.Helper()

				return writeSecretFileFixture(t, dir, "world-token", "token-fixture", 0o644)
			},
			want: "CHATBOTGO_METRICS_AUTH_TOKEN_FILE has insecure permissions 644",
		},
		{
			name: "group writable",
			prepare: func(t *testing.T, dir string) string {
				t.Helper()

				return writeSecretFileFixture(t, dir, "group-token", "token-fixture", 0o660)
			},
			want: "CHATBOTGO_METRICS_AUTH_TOKEN_FILE has insecure permissions 660",
		},
		{
			name: "executable",
			prepare: func(t *testing.T, dir string) string {
				t.Helper()

				return writeSecretFileFixture(t, dir, "exec-token", "token-fixture", 0o700)
			},
			want: "CHATBOTGO_METRICS_AUTH_TOKEN_FILE has insecure permissions 700",
		},
		{
			name: "directory",
			prepare: func(t *testing.T, dir string) string {
				t.Helper()

				path := filepath.Join(dir, "token-dir")
				if err := os.Mkdir(path, 0o700); err != nil {
					t.Fatalf("Mkdir token-dir error = %v", err)
				}

				return path
			},
			want: "CHATBOTGO_METRICS_AUTH_TOKEN_FILE must be a regular file",
		},
		{
			name: "symlink",
			prepare: func(t *testing.T, dir string) string {
				t.Helper()

				target := writeSecretFileFixture(t, dir, "symlink-target", "token-fixture", 0o600)
				link := filepath.Join(dir, "symlink-token")

				if err := os.Symlink(target, link); err != nil {
					t.Fatalf("Symlink error = %v", err)
				}

				return link
			},
			want: "CHATBOTGO_METRICS_AUTH_TOKEN_FILE must not be a symlink",
		},
	}
}

func TestChatbotgoRuntimeSecretFilePreflightRejectsUnreadyFiles(t *testing.T) {
	for _, tt := range unreadySecretFileCases() {
		t.Run(tt.name, func(t *testing.T) {
			dir := t.TempDir()
			commonPath := writeRuntimeEnvFile(t, dir, "common.env",
				"CHATBOTGO_METRICS_AUTH_TOKEN_FILE="+tt.prepare(t, dir)+"\n")
			botPath := writeRuntimeEnvFile(t, dir, "bot.env", "SERVER_PORT=31001\n")

			output, err := runChatbotgoRuntimeEnvLibOutput(t,
				"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(botPath))
			if err == nil {
				t.Fatalf("expected secret file preflight to fail, output:\n%s", output)
			}

			if !strings.Contains(output, tt.want) {
				t.Fatalf("expected output to contain %q, got:\n%s", tt.want, output)
			}

			if !strings.Contains(output, "refusing to mutate the running stack") {
				t.Fatalf("preflight failure must refuse before stack mutation:\n%s", output)
			}
		})
	}
}

func TestChatbotgoRuntimeSecretFilePreflightChecksOptionalKeysOnlyWhenSet(t *testing.T) {
	dir := t.TempDir()
	tokenPath := writeSecretFileFixture(t, dir, "metrics-auth-token", "metrics-token-fixture", 0o600)
	commonPath := writeRuntimeEnvFile(t, dir, "common.env", "CHATBOTGO_METRICS_AUTH_TOKEN_FILE="+tokenPath+"\n")
	unsetBotPath := writeRuntimeEnvFile(t, dir, "bot.env", "SERVER_PORT=31001\n")

	if output, err := runChatbotgoRuntimeEnvLibOutput(t,
		"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(unsetBotPath)); err != nil {
		t.Fatalf("preflight must skip unset optional secret files: %v\n%s", err, output)
	}

	setBotPath := writeRuntimeEnvFile(t, dir, "bot-admin.env", "ADMIN_TOKEN_FILE="+filepath.Join(dir, "absent-admin-token")+"\n")

	output, err := runChatbotgoRuntimeEnvLibOutput(t,
		"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(setBotPath))
	if err == nil {
		t.Fatalf("expected preflight to fail for a configured ADMIN_TOKEN_FILE, output:\n%s", output)
	}

	if !strings.Contains(output, "ADMIN_TOKEN_FILE is missing") {
		t.Fatalf("expected ADMIN_TOKEN_FILE failure, got:\n%s", output)
	}
}

func TestChatbotgoRuntimeSecretFilePreflightRejectsWhitespaceOnlyFileWithoutLeakingContent(t *testing.T) {
	const fixtureCanary = "canary-whitespace-0123456789"

	dir := t.TempDir()
	whitespacePath := writeSecretFileFixture(t, dir, "metrics-auth-token", "\n", 0o600)
	adminPath := writeSecretFileFixture(t, dir, "admin-token", fixtureCanary, 0o600)
	commonPath := writeRuntimeEnvFile(t, dir, "common.env", "CHATBOTGO_METRICS_AUTH_TOKEN_FILE="+whitespacePath+"\n")
	botPath := writeRuntimeEnvFile(t, dir, "bot.env", "ADMIN_TOKEN_FILE="+adminPath+"\n")

	output, err := runChatbotgoRuntimeEnvLibOutput(t,
		"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(botPath))
	if err == nil {
		t.Fatalf("expected preflight to reject a whitespace-only secret file, output:\n%s", output)
	}

	if !strings.Contains(output, "CHATBOTGO_METRICS_AUTH_TOKEN_FILE is whitespace-only") {
		t.Fatalf("expected whitespace-only rejection, got:\n%s", output)
	}

	if strings.Contains(output, fixtureCanary) {
		t.Fatalf("preflight output leaked secret file content:\n%s", output)
	}
}

func TestChatbotgoRuntimeSecretFilePreflightCoversCollectionSecretFileKeys(t *testing.T) {
	output, err := runChatbotgoRuntimeEnvLibOutput(t,
		`printf '%s\n' "${CHATBOTGO_OPTIONAL_SECRET_FILE_KEYS[@]}"`)
	if err != nil {
		t.Fatalf("CHATBOTGO_OPTIONAL_SECRET_FILE_KEYS error = %v\n%s", err, output)
	}

	want := []string{
		"ADMIN_TOKEN",
		"ADMIN_ROOM_IDS",
		"ADMIN_USER_IDS",
		"ADMIN_USER_ROLES",
		"BANNED_ROOM_IDS",
		"BANNED_USER_IDS",
		"CHATBOTGO_HTTP_TRANSPORTS",
		"DESIGNATED_USER_NAMES",
		"IMAGE_QUOTA_EXEMPT_ROOM_IDS",
		"IMAGE_QUOTA_EXEMPT_USER_IDS",
		"NICKNAME_HISTORY_DISPLAY_LIMITS",
	}

	got := strings.Fields(output)
	if len(got) != len(want) {
		t.Fatalf("CHATBOTGO_OPTIONAL_SECRET_FILE_KEYS = %v, want the internal/config listOrSecretFile/mapOrSecretFile key set %v", got, want)
	}

	for i, key := range want {
		if got[i] != key {
			t.Fatalf("CHATBOTGO_OPTIONAL_SECRET_FILE_KEYS[%d] = %q, want %q (full list %v)", i, got[i], key, got)
		}
	}
}

func TestChatbotgoRuntimeSecretFilePreflightAppliesSecretFileRulesToCollectionKeys(t *testing.T) {
	dir := t.TempDir()
	tokenPath := writeSecretFileFixture(t, dir, "metrics-auth-token", "metrics-token-fixture", 0o600)
	commonPath := writeRuntimeEnvFile(t, dir, "common.env", "CHATBOTGO_METRICS_AUTH_TOKEN_FILE="+tokenPath+"\n")

	missingBotPath := writeRuntimeEnvFile(t, dir, "bot-designated.env",
		"DESIGNATED_USER_NAMES_FILE="+filepath.Join(dir, "absent-names")+"\n")

	output, err := runChatbotgoRuntimeEnvLibOutput(t,
		"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(missingBotPath))
	if err == nil {
		t.Fatalf("expected preflight to fail for a configured DESIGNATED_USER_NAMES_FILE, output:\n%s", output)
	}

	if !strings.Contains(output, "DESIGNATED_USER_NAMES_FILE is missing") {
		t.Fatalf("expected DESIGNATED_USER_NAMES_FILE failure, got:\n%s", output)
	}

	insecurePath := writeSecretFileFixture(t, dir, "banned-users", "1000,2000", 0o644)
	insecureBotPath := writeRuntimeEnvFile(t, dir, "bot-banned.env", "BANNED_USER_IDS_FILE="+insecurePath+"\n")

	output, err = runChatbotgoRuntimeEnvLibOutput(t,
		"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(insecureBotPath))
	if err == nil {
		t.Fatalf("expected preflight to fail for an insecure BANNED_USER_IDS_FILE, output:\n%s", output)
	}

	if !strings.Contains(output, "BANNED_USER_IDS_FILE has insecure permissions 644") {
		t.Fatalf("expected BANNED_USER_IDS_FILE permission failure, got:\n%s", output)
	}
}

func TestChatbotgoRuntimeSecretFilePreflightChecksH3FilesWithBootEquivalentRules(t *testing.T) {
	dir := t.TempDir()
	tokenPath := writeSecretFileFixture(t, dir, "metrics-auth-token", "metrics-token-fixture", 0o600)
	commonPath := writeRuntimeEnvFile(t, dir, "common.env", "CHATBOTGO_METRICS_AUTH_TOKEN_FILE="+tokenPath+"\n")

	certPath := writeSecretFileFixture(t, dir, "h3.crt", "cert-pem-fixture", 0o644)
	keyPath := writeSecretFileFixture(t, dir, "h3.key", "key-pem-fixture", 0o600)
	caPath := writeSecretFileFixture(t, dir, "client-ca.crt", "ca-pem-fixture", 0o644)
	readyBotPath := writeRuntimeEnvFile(t, dir, "bot.env",
		"CHATBOTGO_H3_CERT_FILE="+certPath+"\nCHATBOTGO_H3_KEY_FILE="+keyPath+"\nCHATBOTGO_H3_CLIENT_CA_FILE="+caPath+"\n")

	if output, err := runChatbotgoRuntimeEnvLibOutput(t,
		"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(readyBotPath)); err != nil {
		t.Fatalf("preflight must accept world-readable non-empty H3 cert files (boot applies no permission mask): %v\n%s", err, output)
	}

	missingBotPath := writeRuntimeEnvFile(t, dir, "bot-missing-cert.env",
		"CHATBOTGO_H3_CERT_FILE="+filepath.Join(dir, "absent-h3.crt")+"\n")

	output, err := runChatbotgoRuntimeEnvLibOutput(t,
		"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(missingBotPath))
	if err == nil {
		t.Fatalf("expected preflight to fail for a configured missing CHATBOTGO_H3_CERT_FILE, output:\n%s", output)
	}

	if !strings.Contains(output, "CHATBOTGO_H3_CERT_FILE is missing") {
		t.Fatalf("expected CHATBOTGO_H3_CERT_FILE failure, got:\n%s", output)
	}

	emptyKeyPath := writeSecretFileFixture(t, dir, "empty-h3.key", "", 0o600)
	emptyKeyBotPath := writeRuntimeEnvFile(t, dir, "bot-empty-key.env",
		"CHATBOTGO_H3_CERT_FILE="+certPath+"\nCHATBOTGO_H3_KEY_FILE="+emptyKeyPath+"\n")

	output, err = runChatbotgoRuntimeEnvLibOutput(t,
		"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(emptyKeyBotPath))
	if err == nil {
		t.Fatalf("expected preflight to fail for an empty CHATBOTGO_H3_KEY_FILE, output:\n%s", output)
	}

	if !strings.Contains(output, "CHATBOTGO_H3_KEY_FILE is empty") {
		t.Fatalf("expected CHATBOTGO_H3_KEY_FILE failure, got:\n%s", output)
	}
}

func TestChatbotgoRuntimeSecretFilePreflightChecksHealthcheckCAFileWhenConfigured(t *testing.T) {
	dir := t.TempDir()
	tokenPath := writeSecretFileFixture(t, dir, "metrics-auth-token", "metrics-token-fixture", 0o600)
	commonPath := writeRuntimeEnvFile(t, dir, "common.env", "CHATBOTGO_METRICS_AUTH_TOKEN_FILE="+tokenPath+"\n")
	botPath := writeRuntimeEnvFile(t, dir, "bot.env", "SERVER_PORT=31001\n")

	output, err := runChatbotgoRuntimeEnvLibOutput(t,
		"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= CHATBOTGO_H3_CA_CERT_FILE="+shellQuote(filepath.Join(dir, "absent-ca.pem"))+
			" require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(botPath))
	if err == nil {
		t.Fatalf("expected preflight to fail for a configured missing CHATBOTGO_H3_CA_CERT_FILE, output:\n%s", output)
	}

	if !strings.Contains(output, "CHATBOTGO_H3_CA_CERT_FILE is missing") {
		t.Fatalf("expected CHATBOTGO_H3_CA_CERT_FILE failure, got:\n%s", output)
	}

	caCommonPath := writeRuntimeEnvFile(t, dir, "common-ca.env",
		"CHATBOTGO_METRICS_AUTH_TOKEN_FILE="+tokenPath+"\nCHATBOTGO_H3_CA_CERT_FILE="+filepath.Join(dir, "absent-common-ca.pem")+"\n")

	output, err = runChatbotgoRuntimeEnvLibOutput(t,
		"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(caCommonPath)+" "+shellQuote(botPath))
	if err == nil {
		t.Fatalf("expected preflight to read CHATBOTGO_H3_CA_CERT_FILE from the common env file, output:\n%s", output)
	}

	if !strings.Contains(output, "CHATBOTGO_H3_CA_CERT_FILE is missing") {
		t.Fatalf("expected common env CHATBOTGO_H3_CA_CERT_FILE failure, got:\n%s", output)
	}
}

func TestChatbotgoRuntimeSecretFilePreflightResolvesComposeDefaultPath(t *testing.T) {
	dir := t.TempDir()
	commonPath := writeRuntimeEnvFile(t, dir, "common.env", "SERVER_PORT=31001\n")

	output, err := runChatbotgoRuntimeEnvLibOutput(t,
		"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= resolve_metrics_auth_token_file "+shellQuote(commonPath))
	if err != nil {
		t.Fatalf("resolve_metrics_auth_token_file error = %v\n%s", err, output)
	}

	if got := strings.TrimSpace(output); got != "/etc/stack-secrets/chatbotgo/certs/metrics-auth-token" {
		t.Fatalf("default metrics token path = %q, want the host-side preflight default", got)
	}

	shellOverride := filepath.Join(dir, "override-token")

	output, err = runChatbotgoRuntimeEnvLibOutput(t,
		"CHATBOTGO_METRICS_AUTH_TOKEN_FILE="+shellQuote(shellOverride)+" resolve_metrics_auth_token_file "+shellQuote(commonPath))
	if err != nil {
		t.Fatalf("resolve_metrics_auth_token_file override error = %v\n%s", err, output)
	}

	if got := strings.TrimSpace(output); got != shellOverride {
		t.Fatalf("metrics token path = %q, want shell override %q", got, shellOverride)
	}
}

func writeSecretFileFixture(t *testing.T, dir, name, content string, mode os.FileMode) string {
	t.Helper()

	path := filepath.Join(dir, name)
	if err := os.WriteFile(path, []byte(content), mode); err != nil {
		t.Fatalf("WriteFile %s error = %v", name, err)
	}

	if err := os.Chmod(path, mode); err != nil {
		t.Fatalf("Chmod %s error = %v", name, err)
	}

	return path
}

func writeRuntimeEnvFile(t *testing.T, dir, name, content string) string {
	t.Helper()

	path := filepath.Join(dir, name)
	if err := os.WriteFile(path, []byte(content), 0o600); err != nil {
		t.Fatalf("WriteFile %s error = %v", name, err)
	}

	return path
}
