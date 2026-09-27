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
		composeCertPreflightPrefix(t, dir)+"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(botPath))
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
				composeCertPreflightPrefix(t, dir)+"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(botPath))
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
		composeCertPreflightPrefix(t, dir)+"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(unsetBotPath)); err != nil {
		t.Fatalf("preflight must skip unset optional secret files: %v\n%s", err, output)
	}

	setBotPath := writeRuntimeEnvFile(t, dir, "bot-admin.env", "ADMIN_TOKEN_FILE="+filepath.Join(dir, "absent-admin-token")+"\n")

	output, err := runChatbotgoRuntimeEnvLibOutput(t,
		composeCertPreflightPrefix(t, dir)+"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(setBotPath))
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
		composeCertPreflightPrefix(t, dir)+"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(botPath))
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
		composeCertPreflightPrefix(t, dir)+"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(missingBotPath))
	if err == nil {
		t.Fatalf("expected preflight to fail for a configured DESIGNATED_USER_NAMES_FILE, output:\n%s", output)
	}

	if !strings.Contains(output, "DESIGNATED_USER_NAMES_FILE is missing") {
		t.Fatalf("expected DESIGNATED_USER_NAMES_FILE failure, got:\n%s", output)
	}

	insecurePath := writeSecretFileFixture(t, dir, "banned-users", "1000,2000", 0o644)
	insecureBotPath := writeRuntimeEnvFile(t, dir, "bot-banned.env", "BANNED_USER_IDS_FILE="+insecurePath+"\n")

	output, err = runChatbotgoRuntimeEnvLibOutput(t,
		composeCertPreflightPrefix(t, dir)+"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(insecureBotPath))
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
	botPath := writeRuntimeEnvFile(t, dir, "bot.env", "SERVER_PORT=31001\n")
	certDir := composeCertDirFixture(t, dir)
	prefix := "CHATBOTGO_HOST_CERTS_DIR=" + shellQuote(certDir) + " "

	if output, err := runChatbotgoRuntimeEnvLibOutput(t,
		prefix+"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(botPath)); err != nil {
		t.Fatalf("preflight must accept the three Compose-owned H3 files: %v\n%s", err, output)
	}

	if err := os.Remove(filepath.Join(certDir, "chatbotgo-h3.crt")); err != nil {
		t.Fatalf("Remove chatbotgo-h3.crt error = %v", err)
	}

	output, err := runChatbotgoRuntimeEnvLibOutput(t,
		prefix+"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(botPath))
	if err == nil {
		t.Fatalf("expected preflight to fail for the missing Compose-owned CHATBOTGO_H3_CERT_FILE, output:\n%s", output)
	}

	if !strings.Contains(output, "CHATBOTGO_H3_CERT_FILE is missing") {
		t.Fatalf("expected CHATBOTGO_H3_CERT_FILE failure, got:\n%s", output)
	}

	targetCert := writeSecretFileFixture(t, certDir, "target.crt", "cert-pem-fixture", 0o644)
	if symlinkErr := os.Symlink(targetCert, filepath.Join(certDir, "chatbotgo-h3.crt")); symlinkErr != nil {
		t.Fatalf("Symlink chatbotgo-h3.crt error = %v", symlinkErr)
	}

	output, err = runChatbotgoRuntimeEnvLibOutput(t,
		prefix+"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(botPath))
	if err == nil || !strings.Contains(output, "CHATBOTGO_H3_CERT_FILE must not be a symlink") {
		t.Fatalf("symlinked Compose H3 cert result error=%v output=%q", err, output)
	}

	if removeErr := os.Remove(filepath.Join(certDir, "chatbotgo-h3.crt")); removeErr != nil {
		t.Fatalf("Remove symlinked chatbotgo-h3.crt error = %v", removeErr)
	}

	writeSecretFileFixture(t, certDir, "chatbotgo-h3.crt", "cert-pem-fixture", 0o644)
	writeSecretFileFixture(t, certDir, "chatbotgo-h3.key", "", 0o600)

	output, err = runChatbotgoRuntimeEnvLibOutput(t,
		prefix+"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(botPath))
	if err == nil {
		t.Fatalf("expected preflight to fail for an empty CHATBOTGO_H3_KEY_FILE, output:\n%s", output)
	}

	if !strings.Contains(output, "CHATBOTGO_H3_KEY_FILE is empty") {
		t.Fatalf("expected CHATBOTGO_H3_KEY_FILE failure, got:\n%s", output)
	}
}

// TestChatbotgoRuntimeSecretFilePreflightRejectsBotVisibleMigrationCredential은 bot 자격 증명에 migration 권한을
// 두지 않는 영구 최소 권한 계약을 고정한다. 퇴역 가드가 아니므로 제거 조건이 없다.
func TestChatbotgoRuntimeSecretFilePreflightRejectsBotVisibleMigrationCredential(t *testing.T) {
	dir := t.TempDir()
	tokenPath := writeSecretFileFixture(t, dir, "metrics-auth-token", "metrics-token-fixture", 0o600)
	commonPath := writeRuntimeEnvFile(t, dir, "common.env", "CHATBOTGO_METRICS_AUTH_TOKEN_FILE="+tokenPath+"\n")
	botPath := writeRuntimeEnvFile(t, dir, "bot.env", "SERVER_PORT=31001\n")
	certDir := composeCertDirFixture(t, dir)
	writeSecretFileFixture(t, certDir, "database-migration-url", "fixture", 0o600)

	output, err := runChatbotgoRuntimeEnvLibOutput(t,
		"CHATBOTGO_HOST_CERTS_DIR="+shellQuote(certDir)+
			" CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(botPath))
	if err == nil || !strings.Contains(output, "must not be present in the bot-visible cert directory") {
		t.Fatalf("bot-visible migration credential result error=%v output=%q", err, output)
	}
}

func TestChatbotgoRuntimeSecretFilePreflightChecksHealthcheckCAFileWhenConfigured(t *testing.T) {
	dir := t.TempDir()
	tokenPath := writeSecretFileFixture(t, dir, "metrics-auth-token", "metrics-token-fixture", 0o600)
	commonPath := writeRuntimeEnvFile(t, dir, "common.env", "CHATBOTGO_METRICS_AUTH_TOKEN_FILE="+tokenPath+"\n")
	botPath := writeRuntimeEnvFile(t, dir, "bot.env", "SERVER_PORT=31001\n")

	output, err := runChatbotgoRuntimeEnvLibOutput(t,
		composeCertPreflightPrefix(t, dir)+"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= CHATBOTGO_H3_CA_CERT_FILE="+shellQuote(filepath.Join(dir, "absent-ca.pem"))+
			" require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(botPath))
	if err == nil {
		t.Fatalf("expected preflight to fail for a configured missing CHATBOTGO_H3_CA_CERT_FILE, output:\n%s", output)
	}

	if !strings.Contains(output, "HEALTHCHECK_CA_CERT_FILE must use the Compose-owned") {
		t.Fatalf("expected fixed HEALTHCHECK_CA_CERT_FILE failure, got:\n%s", output)
	}

	caCommonPath := writeRuntimeEnvFile(t, dir, "common-ca.env",
		"CHATBOTGO_METRICS_AUTH_TOKEN_FILE="+tokenPath+"\nCHATBOTGO_H3_CA_CERT_FILE="+filepath.Join(dir, "absent-common-ca.pem")+"\n")

	output, err = runChatbotgoRuntimeEnvLibOutput(t,
		composeCertPreflightPrefix(t, dir)+"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= require_runtime_secret_files "+shellQuote(caCommonPath)+" "+shellQuote(botPath))
	if err == nil {
		t.Fatalf("expected preflight to read CHATBOTGO_H3_CA_CERT_FILE from the common env file, output:\n%s", output)
	}

	if !strings.Contains(output, "HEALTHCHECK_CA_CERT_FILE must use the Compose-owned") {
		t.Fatalf("expected common env CHATBOTGO_H3_CA_CERT_FILE failure, got:\n%s", output)
	}

	hostOnlyCA := writeSecretFileFixture(t, dir, "host-only-ca.pem", "ca-pem-fixture", 0o644)

	output, err = runChatbotgoRuntimeEnvLibOutput(t,
		composeCertPreflightPrefix(t, dir)+"CHATBOTGO_METRICS_AUTH_TOKEN_FILE= CHATBOTGO_H3_CA_CERT_FILE="+shellQuote(hostOnlyCA)+
			" require_runtime_secret_files "+shellQuote(commonPath)+" "+shellQuote(botPath))

	if err == nil || !strings.Contains(output, "must use the Compose-owned") {
		t.Fatalf("host-only health CA result error=%v output=%q", err, output)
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

func composeCertDirFixture(t *testing.T, dir string) string {
	t.Helper()

	certDir := filepath.Join(dir, "compose-certs")
	if err := os.MkdirAll(certDir, 0o700); err != nil {
		t.Fatalf("MkdirAll compose-certs error = %v", err)
	}

	writeSecretFileFixture(t, certDir, "chatbotgo-h3.crt", "cert-pem-fixture", 0o644)
	writeSecretFileFixture(t, certDir, "chatbotgo-h3.key", "key-pem-fixture", 0o600)
	writeSecretFileFixture(t, certDir, "iris-ca.pem", "ca-pem-fixture", 0o644)

	return certDir
}

func composeCertPreflightPrefix(t *testing.T, dir string) string {
	t.Helper()

	return "CHATBOTGO_HOST_CERTS_DIR=" + shellQuote(composeCertDirFixture(t, dir)) + " "
}

func writeRuntimeEnvFile(t *testing.T, dir, name, content string) string {
	t.Helper()

	path := filepath.Join(dir, name)
	if err := os.WriteFile(path, []byte(content), 0o600); err != nil {
		t.Fatalf("WriteFile %s error = %v", name, err)
	}

	return path
}
