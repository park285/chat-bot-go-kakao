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

	const want = "/etc/stack-secrets/chatbotgo/certs:/run/chatbotgo/certs:ro"

	for _, serviceName := range []string{"bot-chatbotgo", "db-migrate-chatbotgo"} {
		service, ok := compose.Services[serviceName]
		if !ok {
			t.Fatalf("%s service missing from %s", serviceName, composePath)
		}

		if !slices.Contains(service.Volumes, want) {
			t.Fatalf("%s volumes = %#v, want %q", serviceName, service.Volumes, want)
		}
	}

	const migratorSecretMount = "/etc/stack-secrets/chatbotgo/migrator:/run/chatbotgo/migrator:ro" //nolint:gosec // secret 값이 아니라 고정 mount 경로입니다.

	migrator := compose.Services["db-migrate-chatbotgo"]

	if !slices.Contains(migrator.Volumes, migratorSecretMount) {
		t.Fatalf("db-migrate-chatbotgo volumes = %#v, want migrator-only mount %q", migrator.Volumes, migratorSecretMount)
	}

	bot := compose.Services["bot-chatbotgo"]
	if slices.Contains(bot.Volumes, migratorSecretMount) {
		t.Fatalf("bot-chatbotgo must not receive migrator credential mount: %#v", bot.Volumes)
	}

	const runtimeSecretMount = "/etc/stack-secrets/chatbotgo/secrets:/run/chatbotgo/secrets:ro" //nolint:gosec // secret 값이 아니라 고정 mount 경로입니다.

	if !slices.Contains(bot.Volumes, runtimeSecretMount) {
		t.Fatalf("bot-chatbotgo volumes = %#v, want bot-only runtime secret mount %q", bot.Volumes, runtimeSecretMount)
	}

	if slices.Contains(migrator.Volumes, runtimeSecretMount) {
		t.Fatalf("db-migrate-chatbotgo must not receive bot runtime secret mount: %#v", migrator.Volumes)
	}
}

// TestChatbotgoComposeReadsRuntimeInputsOnlyFromStackSecrets는 재도입 방지 CI 게이트이며 퇴역 가드가 아닌 영구
// 계약이다. 배포 compose가 저장소 checkout 기준 상대 경로(../../.env, ../../.env.chatbotgo, ../../secrets)에서 runtime
// 입력이나 비밀을 읽으면 /etc/stack-secrets 정본을 우회하므로 어떤 시점에도 허용하지 않는다. 제거 조건이 없다
// (stack-audit 2026-09-26 T17 재분류).
func TestChatbotgoComposeReadsRuntimeInputsOnlyFromStackSecrets(t *testing.T) {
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

	for _, forbidden := range []string{"../../.env", "../../.env.chatbotgo", "../../secrets:/run/secrets:ro"} {
		if strings.Contains(content, forbidden) {
			t.Fatalf("%s references repository-relative runtime input %q; runtime inputs must come from /etc/stack-secrets", composePath, forbidden)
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
		"${CHATBOTGO_BOT_ENV_FILE:-/etc/stack-secrets/chatbotgo/bot.env}",
	}
	if !slices.Equal(bot.EnvFile, wantEnvFiles) {
		t.Fatalf("bot-chatbotgo env_file = %#v, want %#v", bot.EnvFile, wantEnvFiles)
	}
}

func TestChatbotgoSystemdBudgetsCoverCanonicalDeploy(t *testing.T) {
	root := repoRoot(t)

	mainData, err := os.ReadFile(filepath.Join(root, "scripts", "systemd", "chatbotgo-compose.service")) //nolint:gosec // fixed repository-relative contract path
	if err != nil {
		t.Fatalf("ReadFile chatbotgo-compose.service error = %v", err)
	}

	infraData, err := os.ReadFile(filepath.Join(root, "scripts", "systemd", "chatbot-infra-compose.service")) //nolint:gosec // fixed repository-relative contract path
	if err != nil {
		t.Fatalf("ReadFile chatbot-infra-compose.service error = %v", err)
	}

	main := string(mainData)

	for _, required := range []string{
		`ExecStartPre=/usr/bin/env bash scripts/chatbotgo-host-ready.sh`,
		`ExecStart=/usr/bin/env bash scripts/chatbotgo-redeploy.sh --no-build --timeout 120`,
		`ExecStop=/usr/bin/env bash scripts/chatbotgo-compose.sh down --timeout 7200`,
		`TimeoutStartSec=9min`,
		`TimeoutStopSec=2h5min`,
	} {
		if !strings.Contains(main, required) {
			t.Fatalf("chatbotgo-compose.service missing bounded canonical contract %q", required)
		}
	}

	infra := string(infraData)

	for _, required := range []string{
		`ExecStartPre=/usr/bin/env bash scripts/chatbotgo-host-ready.sh`,
		`ExecStart=/usr/bin/env bash scripts/chatbotgo-compose.sh --infra up -d postgres valkey`,
		`ExecStop=/usr/bin/env bash scripts/chatbotgo-compose.sh --infra down --timeout 60`,
		`TimeoutStartSec=180`,
		`TimeoutStopSec=2min`,
	} {
		if !strings.Contains(infra, required) {
			t.Fatalf("chatbot-infra-compose.service missing bounded canonical contract %q", required)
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
			want:   "VALKEY_URL must use redis and target valkey:6379 directly",
		},
		{
			name: "host docker internal postgres",
			content: "DATABASE_URL=postgres://chatbotgo@host.docker.internal:5432/chatbotgo\n" +
				"VALKEY_URL=redis://valkey:6379/0\n",
			script: "require_direct_infra_endpoints %s",
			want:   "DATABASE_URL must use postgres/postgresql and target postgres:5432 directly",
		},
		{
			name: "postgres query authority override",
			content: "DATABASE_URL=postgres://chatbotgo@postgres:5432/chatbotgo?host=evil.example&port=15432\n" +
				"VALKEY_URL=redis://valkey:6379/0\n",
			script: "require_direct_infra_endpoints %s",
			want:   "DATABASE_URL must use postgres/postgresql and target postgres:5432 directly",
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

func TestChatbotgoInternalProbeUsesComposeOwnedPort(t *testing.T) {
	output, err := runChatbotgoRuntimeEnvLibOutput(t, "chatbotgo_h3_probe_url /health")
	if err != nil {
		t.Fatalf("chatbotgo_h3_probe_url error = %v\n%s", err, output)
	}

	if got := strings.TrimSpace(output); got != "https://127.0.0.1:31001/health" {
		t.Fatalf("chatbotgo_h3_probe_url = %q, want compose-owned port", got)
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
	}
	for name, migrationURL := range invalidURLs {
		t.Run(name, func(t *testing.T) {
			invalid := filepath.Join(t.TempDir(), "migrator.env")
			if err := os.WriteFile(invalid, []byte("DATABASE_MIGRATION_URL="+migrationURL+"\n"), 0o600); err != nil {
				t.Fatalf("WriteFile invalid migrator.env error = %v", err)
			}

			output, err := runChatbotgoRuntimeEnvLibOutput(t, "require_migration_database_endpoint "+shellQuote(invalid))
			if err == nil || !strings.Contains(output, "target the postgres service directly") {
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
	if err == nil || !strings.Contains(output, "exactly one") {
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
	if err == nil || !strings.Contains(output, "migrator-only") {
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
