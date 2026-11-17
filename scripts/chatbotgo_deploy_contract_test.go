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
	chatbotgoDatabaseURLEnvKey = "DATABASE_URL"
	valkeyDataFilePath         = "/run/chatbotgo/secrets/valkey-app-password"
	valkeyDiscoveryFilePath    = "/run/chatbotgo/secrets/valkey-discovery-password"
)

func TestChatbotgoRuntimeEnvLibAcceptsValidFixtures(t *testing.T) {
	valid := writeChatbotgoEnvFixture(t, map[string]string{
		chatbotgoDatabaseURLEnvKey:      "postgres://chatbot_runtime@chatbotgo-pgbouncer:6432/chatbot",
		"IRIS_BASE_URL":                 "https://iris.example.test",
		"IRIS_BOT_TOKEN":                "botfixture",
		"IRIS_WEBHOOK_TOKEN":            "webhookfixture",
		"SERVER_PORT":                   "31001",
		"VALKEY_USERNAME":               "chatbotgo",
		"VALKEY_PASSWORD_FILE":          valkeyDataFilePath,
		"VALKEY_TLS_CA_FILE":            "/run/chatbotgo/certs/iris-ca.pem",
		"VALKEY_SENTINEL_MASTER_SET":    "chatbotgo",
		"VALKEY_SENTINEL_ADDRS":         "100.100.1.3:26379,100.100.1.8:26379,100.100.1.5:26379",
		"VALKEY_SENTINEL_USERNAME":      "chatbotgo-discovery",
		"VALKEY_SENTINEL_PASSWORD_FILE": valkeyDiscoveryFilePath,
	})

	runChatbotgoRuntimeEnvLib(t, "validate_rendered_env_file "+shellQuote(valid)+" DATABASE_URL IRIS_BASE_URL IRIS_BOT_TOKEN IRIS_WEBHOOK_TOKEN SERVER_PORT VALKEY_SENTINEL_ADDRS")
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
				"DATABASE_URL=postgres://chatbotgo@postgres:5432/chatbotgo",
				"IRIS_BASE_URL=https://iris.example.test",
				"IRIS_BOT_TOKEN=botfixture",
				"VALKEY_URL=redis://valkey:6379/0",
			}, "\n") + "\n",
			script: "validate_rendered_env_file %s DATABASE_URL IRIS_BASE_URL IRIS_BOT_TOKEN IRIS_WEBHOOK_TOKEN VALKEY_URL",
		},
		{
			name: "invalid env format",
			content: strings.Join([]string{
				"DATABASE_URL=postgres://chatbotgo@postgres:5432/chatbotgo",
				"bad key=value",
				"VALKEY_URL=redis://valkey:6379/0",
			}, "\n") + "\n",
			script: "validate_rendered_env_file %s DATABASE_URL VALKEY_URL",
		},
		{
			name: "host docker internal valkey",
			content: "DATABASE_URL=postgres://chatbotgo@postgres:5432/chatbotgo\n" +
				"VALKEY_URL=rediss://host.docker.internal:16380/0\nVALKEY_USERNAME=chatbotgo\nVALKEY_PASSWORD_FILE=/run/chatbotgo/secrets/valkey-app-password\nVALKEY_TLS_CA_FILE=/run/chatbotgo/certs/iris-ca.pem\n",
			script: "require_runtime_infra_endpoints %s",
		},
		{
			name: "host docker internal postgres",
			content: "DATABASE_URL=postgres://chatbotgo@host.docker.internal:5432/chatbotgo\n" +
				"VALKEY_URL=redis://valkey:6379/0\n",
			script: "require_runtime_infra_endpoints %s",
		},
		{
			name: "postgres query authority override",
			content: "DATABASE_URL=postgres://chatbotgo@postgres:5432/chatbotgo?host=evil.example&port=15432\n" +
				"VALKEY_URL=redis://valkey:6379/0\n",
			script: "require_runtime_infra_endpoints %s",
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

func TestChatbotgoMigrationEndpointRequiresDirectPostgresService(t *testing.T) {
	dir := t.TempDir()

	const containerMigratorDir = "/run/chatbotgo-test/migrator"

	assertMigrationEndpointAcceptsInlineURL(t, dir)
	assertMigrationEndpointAcceptsFileURL(t, dir, containerMigratorDir)
	assertMigrationEndpointRejectsInvalidURLs(t)
	assertMigrationEndpointRejectsAmbiguousSources(t, dir, containerMigratorDir)
	assertMigrationEndpointRejectsUnmountedFile(t, dir)
}

func assertMigrationEndpointAcceptsInlineURL(t *testing.T, dir string) {
	t.Helper()

	valid := filepath.Join(dir, "migrator.env")
	if err := os.WriteFile(valid, []byte("DATABASE_MIGRATION_URL=postgres://migrator@postgres:5432/chatbotgo\n"), 0o600); err != nil {
		t.Fatalf("WriteFile migrator.env error = %v", err)
	}

	runChatbotgoRuntimeEnvLib(t, "require_migration_database_endpoint "+shellQuote(valid))
}

func assertMigrationEndpointAcceptsFileURL(t *testing.T, dir, containerMigratorDir string) {
	t.Helper()

	hostCertsDir := filepath.Join(dir, "host-certs")
	if err := os.Mkdir(hostCertsDir, 0o700); err != nil {
		t.Fatalf("Mkdir host certs error = %v", err)
	}

	secretPath := filepath.Join(hostCertsDir, "database-migration-url")
	if err := os.WriteFile(secretPath, []byte("postgresql://migrator@postgres:5432/chatbotgo\n"), 0o600); err != nil {
		t.Fatalf("WriteFile migration URL secret error = %v", err)
	}

	fileBacked := filepath.Join(dir, "migrator-file.env")
	if err := os.WriteFile(fileBacked, []byte("DATABASE_MIGRATION_URL_FILE="+containerMigratorDir+"/database-migration-url\n"), 0o600); err != nil {
		t.Fatalf("WriteFile file-backed migrator.env error = %v", err)
	}

	runChatbotgoRuntimeEnvLib(t,
		"CHATBOTGO_CONTAINER_MIGRATOR_SECRETS_DIR="+shellQuote(containerMigratorDir)+
			" CHATBOTGO_HOST_MIGRATOR_SECRETS_DIR="+shellQuote(hostCertsDir)+
			" require_migration_database_endpoint "+shellQuote(fileBacked))
}

func assertMigrationEndpointRejectsInvalidURLs(t *testing.T) {
	t.Helper()

	invalidURLs := map[string]string{
		"host docker internal":   "postgres://migrator@host.docker.internal:5432/chatbotgo",
		"query substring":        "postgres://migrator@evil.example:5432/chatbotgo?note=@postgres:5432",
		"userinfo substring":     "postgres://migrator@evil.example:5432@postgres:5432/chatbotgo",
		"query host override":    "postgres://migrator@postgres:5432/chatbotgo?host=evil.example&port=15432",
		"encoded query override": "postgres://migrator@postgres:5432/chatbotgo?%68ost=evil.example",
		"query service override": "postgres://migrator@postgres:5432/chatbotgo?service=external",
		"fragment":               "postgres://migrator@postgres:5432/chatbotgo#ignored",
		"wrong port":             "postgres://migrator@postgres:15432/chatbotgo",
		"wrong scheme":           "https://migrator@postgres:5432/chatbotgo",
		"pooled migrator":        "postgres://migrator@chatbotgo-pgbouncer:6432/chatbot",
	}
	for name, migrationURL := range invalidURLs {
		t.Run(name, func(t *testing.T) {
			invalid := filepath.Join(t.TempDir(), "migrator.env")
			if err := os.WriteFile(invalid, []byte("DATABASE_MIGRATION_URL="+migrationURL+"\n"), 0o600); err != nil {
				t.Fatalf("WriteFile invalid migrator.env error = %v", err)
			}

			output, err := runChatbotgoRuntimeEnvLibOutput(t, "require_migration_database_endpoint "+shellQuote(invalid))
			if err == nil {
				t.Fatalf("invalid migration endpoint result error=%v output=%q", err, output)
			}
		})
	}
}

func assertMigrationEndpointRejectsAmbiguousSources(t *testing.T, dir, containerMigratorDir string) {
	t.Helper()

	both := filepath.Join(dir, "migrator-both.env")
	if err := os.WriteFile(both, []byte(
		"DATABASE_MIGRATION_URL=postgres://migrator@postgres:5432/chatbotgo\n"+
			"DATABASE_MIGRATION_URL_FILE="+containerMigratorDir+"/database-migration-url\n",
	), 0o600); err != nil {
		t.Fatalf("WriteFile ambiguous migrator.env error = %v", err)
	}

	output, err := runChatbotgoRuntimeEnvLibOutput(t, "require_migration_database_endpoint "+shellQuote(both))
	if err == nil {
		t.Fatalf("ambiguous migration endpoint result error=%v output=%q", err, output)
	}
}

func assertMigrationEndpointRejectsUnmountedFile(t *testing.T, dir string) {
	t.Helper()

	unmounted := filepath.Join(dir, "migrator-unmounted.env")
	if err := os.WriteFile(unmounted, []byte("DATABASE_MIGRATION_URL_FILE=/run/secrets/database-migration-url\n"), 0o600); err != nil {
		t.Fatalf("WriteFile unmounted migrator.env error = %v", err)
	}

	output, err := runChatbotgoRuntimeEnvLibOutput(t, "require_migration_database_endpoint "+shellQuote(unmounted))
	if err == nil {
		t.Fatalf("unmounted migration secret result error=%v output=%q", err, output)
	}
}

func TestChatbotgoMigrationEndpointCapturesValidatedFileValue(t *testing.T) {
	dir := t.TempDir()
	secretPath := filepath.Join(dir, "database-migration-url")

	if err := os.WriteFile(secretPath, []byte("postgres://migrator@postgres:5432/chatbotgo\n"), 0o600); err != nil {
		t.Fatalf("WriteFile migration URL secret error = %v", err)
	}

	envPath := filepath.Join(dir, "migrator.env")
	if err := os.WriteFile(envPath, []byte("DATABASE_MIGRATION_URL_FILE=/run/chatbotgo-test/migrator/database-migration-url\n"), 0o600); err != nil {
		t.Fatalf("WriteFile migrator.env error = %v", err)
	}

	script := "CHATBOTGO_CONTAINER_MIGRATOR_SECRETS_DIR=/run/chatbotgo-test/migrator" +
		" CHATBOTGO_HOST_MIGRATOR_SECRETS_DIR=" + shellQuote(dir) +
		" require_migration_database_endpoint " + shellQuote(envPath) +
		"; service_url_targets \"$CHATBOTGO_VALIDATED_MIGRATION_URL\" postgres 5432 true postgres postgresql"
	runChatbotgoRuntimeEnvLib(t, script)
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

func TestChatbotgoRuntimeEnvLibRequiresCompleteSentinelSelection(t *testing.T) {
	for _, tc := range []struct {
		name      string
		override  map[string]string
		wantError bool
	}{
		{name: "three authenticated TLS endpoints"},
		{name: "direct runtime rejected", override: map[string]string{chatbotgoDatabaseURLEnvKey: "postgres://chatbot_runtime@postgres:5432/chatbot"}, wantError: true},
		{name: "runtime port override", override: map[string]string{chatbotgoDatabaseURLEnvKey: "postgres://chatbot_runtime@chatbotgo-pgbouncer:5432/chatbot"}, wantError: true},
		{name: "runtime host query override", override: map[string]string{chatbotgoDatabaseURLEnvKey: "postgres://chatbot_runtime@chatbotgo-pgbouncer:6432/chatbot?host=postgres"}, wantError: true},
		{name: "runtime encoded query override", override: map[string]string{chatbotgoDatabaseURLEnvKey: "postgres://chatbot_runtime@chatbotgo-pgbouncer:6432/chatbot?%68ost=postgres"}, wantError: true},
		{name: "runtime multi host rejected", override: map[string]string{chatbotgoDatabaseURLEnvKey: "postgres://chatbot_runtime@chatbotgo-pgbouncer:6432,postgres:5432/chatbot"}, wantError: true},
		{name: "missing master", override: map[string]string{"VALKEY_SENTINEL_MASTER_SET": ""}, wantError: true},
		{name: "direct fallback", override: map[string]string{"VALKEY_URL": "rediss://100.100.1.5:16380/0"}, wantError: true},
		{name: "duplicate node", override: map[string]string{"VALKEY_SENTINEL_ADDRS": "100.100.1.3:26379,100.100.1.3:26379,100.100.1.5:26379"}, wantError: true},
		{name: "foreign node", override: map[string]string{"VALKEY_SENTINEL_ADDRS": "100.100.1.3:26379,foreign.example:26379,100.100.1.5:26379"}, wantError: true},
		{name: "missing discovery password", override: map[string]string{"VALKEY_SENTINEL_PASSWORD_FILE": ""}, wantError: true},
		{name: "missing CA", override: map[string]string{"VALKEY_TLS_CA_FILE": ""}, wantError: true},
	} {
		t.Run(tc.name, func(t *testing.T) {
			values := map[string]string{
				chatbotgoDatabaseURLEnvKey:      "postgres://chatbot_runtime@chatbotgo-pgbouncer:6432/chatbot",
				"VALKEY_USERNAME":               "chatbotgo",
				"VALKEY_PASSWORD_FILE":          valkeyDataFilePath,
				"VALKEY_TLS_CA_FILE":            "/run/chatbotgo/certs/iris-ca.pem",
				"VALKEY_SENTINEL_MASTER_SET":    "chatbotgo",
				"VALKEY_SENTINEL_ADDRS":         "100.100.1.3:26379, 100.100.1.8:26379,100.100.1.5:26379",
				"VALKEY_SENTINEL_USERNAME":      "chatbotgo-discovery",
				"VALKEY_SENTINEL_PASSWORD_FILE": valkeyDiscoveryFilePath,
			}
			maps.Copy(values, tc.override)

			output, err := runChatbotgoRuntimeEnvLibOutput(t, "require_runtime_infra_endpoints "+shellQuote(writeChatbotgoEnvFixture(t, values)))
			if (err != nil) != tc.wantError {
				t.Fatalf("Sentinel deployment selection: err=%v output=%s", err, output)
			}
		})
	}
}
