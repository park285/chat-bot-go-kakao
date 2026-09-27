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
	if len(test) == 0 || !strings.HasPrefix(test[len(test)-1], "https://") || !strings.HasSuffix(test[len(test)-1], "/health") {
		t.Fatalf("bot-chatbotgo healthcheck test = %#v, want H3 cache-independent /health endpoint", test)
	}

	for _, key := range []string{
		"HEALTHCHECK_SERVER_NAME",
		"HEALTHCHECK_CA_CERT_FILE",
	} {
		if strings.TrimSpace(bot.Environment[key]) == "" {
			t.Fatalf("bot-chatbotgo environment missing %s (required for H3 healthcheck TLS verification)", key)
		}
	}

	if got, want := bot.Environment["HEALTHCHECK_CA_CERT_FILE"], "/run/chatbotgo/certs/iris-ca.pem"; got != want {
		t.Fatalf("bot-chatbotgo HEALTHCHECK_CA_CERT_FILE = %q, want Compose-owned path %q", got, want)
	}

	assertChatbotgoForwardedEnv(t, bot.Environment)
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

	if strings.Contains(content, "BOT_INTERNAL_READY_URL") || strings.Contains(content, "/ready (H3): ok") {
		t.Fatal("chatbotgo-redeploy.sh must not block deploys on public /ready; it is cache-only and fail-closed on cache miss")
	}
}

func TestChatbotgoRedeployDefaultsToRuntimeGroup(t *testing.T) {
	root := repoRoot(t)

	data, err := os.ReadFile(filepath.Join(root, "scripts", "chatbotgo-redeploy.sh")) //nolint:gosec // fixed repository-relative contract path
	if err != nil {
		t.Fatalf("ReadFile chatbotgo-redeploy.sh error = %v", err)
	}

	runtimeEnv, err := os.ReadFile(filepath.Join(root, "scripts", "lib", "chatbotgo-runtime-env.sh")) //nolint:gosec // fixed repository-relative contract path
	if err != nil {
		t.Fatalf("ReadFile chatbotgo-runtime-env.sh error = %v", err)
	}

	if !strings.Contains(string(data), "chatbotgo_runtime_group_id") || !strings.Contains(string(runtimeEnv), "chatbotgo-runtime") {
		t.Fatal("redeploy must derive CHATBOTGO_GID through the canonical chatbotgo-runtime group helper")
	}

	if !strings.Contains(string(data), "chatbotgo_runtime_user_id") || !strings.Contains(string(runtimeEnv), "SUDO_UID") {
		t.Fatal("redeploy must preserve the invoking user UID through the canonical runtime identity helper")
	}
}

func TestChatbotgoRedeployVerifiesContainerBinaryMetadata(t *testing.T) {
	data, err := os.ReadFile(filepath.Join(repoRoot(t), "scripts", "chatbotgo-redeploy.sh"))
	if err != nil {
		t.Fatalf("ReadFile chatbotgo-redeploy.sh error = %v", err)
	}

	content := string(data)

	for _, forbidden := range []string{
		"verify_container_binary_matches_host",
		`"$ROOT_DIR/bin/bot"`,
		"host_hash",
		"sha256sum",
		"binary hash",
	} {
		if strings.Contains(content, forbidden) {
			t.Fatalf("chatbotgo-redeploy.sh must not verify source-built images against host binaries; found %q", forbidden)
		}
	}

	for _, required := range []string{
		"verify_container_binary_build_metadata",
		`require_command go`,
		`. "$ROOT_DIR/scripts/lib/chatbotgo-build-metadata.sh"`,
		`go version -m "$tmp_copy"`,
		`verify_go_build_metadata_entries "$name" "$metadata" "$want_path"`,
		`verify_container_binary_build_metadata "bot" "$BOT_CONTAINER_ID" "/app/chat-bot" "github.com/kapu/chat-bot-go-kakao/cmd/bot"`,
	} {
		if !strings.Contains(content, required) {
			t.Fatalf("chatbotgo-redeploy.sh missing container binary metadata contract %q", required)
		}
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
		`CHATBOTGO_COMMON_ENV_FILE="${CHATBOTGO_COMMON_ENV_FILE:-/etc/stack-secrets/chatbotgo/common.env}"`,
		`CHATBOTGO_BOT_ENV_FILE="${CHATBOTGO_BOT_ENV_FILE:-/etc/stack-secrets/chatbotgo/bot.env}"`,
		`CHATBOTGO_MIGRATOR_ENV_FILE="${CHATBOTGO_MIGRATOR_ENV_FILE:-/etc/stack-secrets/chatbotgo/migrator.env}"`,
		`CHATBOTGO_EFFECTIVE_REQUIRED_KEYS=(DATABASE_URL IRIS_BASE_URL IRIS_BOT_TOKEN IRIS_WEBHOOK_TOKEN SERVER_PORT VALKEY_URL)`,
		`. "$ROOT_DIR/scripts/lib/chatbotgo-runtime-env.sh"`,
		`validate_effective_env_keys "$CHATBOTGO_COMMON_ENV_FILE" "$CHATBOTGO_BOT_ENV_FILE" -- "${CHATBOTGO_EFFECTIVE_REQUIRED_KEYS[@]}"`,
		`validate_rendered_env_file "$CHATBOTGO_MIGRATOR_ENV_FILE"`,
		`require_migration_database_endpoint "$CHATBOTGO_MIGRATOR_ENV_FILE"`,
		`require_cliproxy_ready "$CHATBOTGO_COMMON_ENV_FILE" "$CHATBOTGO_BOT_ENV_FILE"`,
		`"$ROOT_DIR/scripts/chatbotgo-compose.sh" "$@"`,
		`"$ROOT_DIR/scripts/chatbotgo-compose.sh" --infra "$@"`,
		`BOT_INTERNAL_HEALTH_URL="$(chatbotgo_h3_probe_url /health)"`,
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

func TestChatbotgoComposeWrapperOwnsCanonicalEnvironment(t *testing.T) {
	data, err := os.ReadFile(filepath.Join(repoRoot(t), "scripts", "chatbotgo-compose.sh"))
	if err != nil {
		t.Fatalf("ReadFile chatbotgo-compose.sh error = %v", err)
	}

	content := string(data)

	for _, required := range []string{
		`CHATBOTGO_COMMON_ENV_FILE="${CHATBOTGO_COMMON_ENV_FILE:-/etc/stack-secrets/chatbotgo/common.env}"`,
		`CHATBOTGO_BOT_ENV_FILE="${CHATBOTGO_BOT_ENV_FILE:-/etc/stack-secrets/chatbotgo/bot.env}"`,
		`CHATBOTGO_MIGRATOR_ENV_FILE="${CHATBOTGO_MIGRATOR_ENV_FILE:-/etc/stack-secrets/chatbotgo/migrator.env}"`,
		`exec docker compose --env-file "$CHATBOTGO_COMMON_ENV_FILE" -f "$compose_file" "$@"`,
	} {
		if !strings.Contains(content, required) {
			t.Fatalf("chatbotgo-compose.sh missing canonical environment contract %q", required)
		}
	}
}

func TestChatbotgoRedeployBindsCandidateBeforeSideEffects(t *testing.T) {
	root := repoRoot(t)

	redeployData, err := os.ReadFile(filepath.Join(root, "scripts", "chatbotgo-redeploy.sh")) //nolint:gosec // fixed repository-relative contract path
	if err != nil {
		t.Fatalf("ReadFile chatbotgo-redeploy.sh error = %v", err)
	}

	helpData, err := os.ReadFile(filepath.Join(root, "scripts", "lib", "chatbotgo-image-candidate.sh")) //nolint:gosec // fixed repository-relative contract path
	if err != nil {
		t.Fatalf("ReadFile chatbotgo-image-candidate.sh error = %v", err)
	}

	composeData, err := os.ReadFile(filepath.Join(root, "deploy", "compose", "chatbotgo.yml")) //nolint:gosec // fixed repository-relative contract path
	if err != nil {
		t.Fatalf("ReadFile chatbotgo.yml error = %v", err)
	}

	redeploy := string(redeployData)
	ordered := []string{
		`configure_chatbotgo_build_metadata "$ROOT_DIR"`,
		`resolve_and_bind_chatbotgo_candidate_image`,
		`bind_verified_postgres_candidate`,
		`guard_postgres_image_transition`,
		`compose stop bot-chatbotgo`,
	}
	previous := -1

	for _, fragment := range ordered {
		index := strings.Index(redeploy, fragment)
		if index < 0 {
			t.Fatalf("chatbotgo-redeploy.sh missing candidate ordering fragment %q", fragment)
		}

		if index <= previous {
			t.Fatalf("candidate identity must be bound before deploy side effects: %q", fragment)
		}

		previous = index
	}

	helper := string(helpData)

	for _, required := range []string{
		`compose config --images`,
		`docker image inspect --format '{{.Id}}' "$declared_ref"`,
		`CHATBOTGO_IMAGE_REF="$CHATBOTGO_CANDIDATE_IMAGE_ID"`,
		`docker inspect --format '{{.Image}}' "$container_id"`,
	} {
		if !strings.Contains(helper, required) {
			t.Fatalf("chatbotgo-image-candidate.sh missing immutable identity contract %q", required)
		}
	}

	if got := strings.Count(string(composeData), `${CHATBOTGO_IMAGE_REF:-chat-bot-go-kakao-chatbotgo-bot:local}`); got != 2 {
		t.Fatalf("chatbotgo.yml candidate image references = %d, want bot and migrator", got)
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
