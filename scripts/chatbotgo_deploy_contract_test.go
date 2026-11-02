package scripts

import (
	"maps"
	"os"
	"os/exec"
	"path/filepath"
	"strings"
	"testing"

	"go.yaml.in/yaml/v3"
)

const (
	valkeyDataFilePath      = "/run/chatbotgo/secrets/valkey-app-password"
	valkeyDiscoveryFilePath = "/run/chatbotgo/secrets/valkey-discovery-password"
)

type chatbotgoRenderedService struct {
	Environment map[string]string `yaml:"environment"`
	User        string            `yaml:"user"`
	Ports       []struct {
		HostIP    string `yaml:"host_ip"`
		Target    int    `yaml:"target"`
		Published string `yaml:"published"`
	} `yaml:"ports"`
	Volumes []struct {
		Type     string `yaml:"type"`
		Source   string `yaml:"source"`
		Target   string `yaml:"target"`
		ReadOnly bool   `yaml:"read_only"`
		Bind     struct {
			CreateHostPath bool `yaml:"create_host_path"`
		} `yaml:"bind"`
	} `yaml:"volumes"`
}

func renderChatbotgoServices(t *testing.T, infra bool) map[string]chatbotgoRenderedService {
	t.Helper()

	if _, err := exec.LookPath("docker"); err != nil {
		t.Fatalf("Docker Compose CLI required for security rendering: %v", err)
	}

	dir := t.TempDir()
	common := writeRuntimeEnvFile(t, dir, "common.env",
		"TAILSCALE_BIND_IP=192.0.2.10\nIRIS_PEER_IPV4=192.0.2.20\n"+
			"IMAGE_QUOTA_DAILY=10\nGOOGLE_CLOUD_PROJECT=fixture\n"+
			"POSTGRES_PASSWORD=admin-credential-canary\nCHATBOT_DB_PASSWORD=runtime-credential-canary\n"+
			"CHATBOT_DB_MIGRATOR_PASSWORD=migrator-credential-canary\nPOSTGRES_EXPORTER_PASSWORD=exporter-credential-canary\n"+
			"POSTGRES_HOST_PORT=15432\nVALKEY_HOST_PORT=16379\n")
	bot := writeRuntimeEnvFile(t, dir, "bot.env", "DATABASE_URL=runtime-credential-canary\nIRIS_BOT_TOKEN=bot-credential-canary\n")
	migrator := writeRuntimeEnvFile(t, dir, "migrator.env", "DATABASE_MIGRATION_URL=migrator-credential-canary\n")
	cmd := exec.CommandContext(t.Context(), "bash", "scripts/chatbotgo-compose.sh", "--profile", "tools", "config")

	if infra {
		cmd = exec.CommandContext(t.Context(), "bash", "scripts/chatbotgo-compose.sh", "--infra", "config")
	}

	cmd.Dir = repoRoot(t)
	cmd.Env = []string{
		"PATH=" + os.Getenv("PATH"), "HOME=" + dir,
		"CHATBOTGO_COMMON_ENV_FILE=" + common,
		"CHATBOTGO_BOT_ENV_FILE=" + bot,
		"CHATBOTGO_MIGRATOR_ENV_FILE=" + migrator,
		"CHATBOTGO_UID=1234", "CHATBOTGO_GID=2345",
	}

	output, err := cmd.Output()
	if err != nil {
		t.Fatalf("render isolated Compose configuration: %v", err)
	}

	var compose struct {
		Services map[string]chatbotgoRenderedService `yaml:"services"`
	}

	if err := yaml.Unmarshal(output, &compose); err != nil {
		t.Fatalf("decode normalized Compose configuration: %v", err)
	}

	return compose.Services
}

func TestChatbotgoComposeIsolatesCredentials(t *testing.T) {
	services := renderChatbotgoServices(t, false)

	for _, serviceName := range []string{"bot-chatbotgo", "db-migrate-chatbotgo"} {
		t.Run(serviceName, func(t *testing.T) {
			service, ok := services[serviceName]
			if !ok {
				t.Fatalf("rendered service %s missing", serviceName)
			}

			if service.User != "1234:2345" {
				t.Fatalf("runtime identity = %q, want the non-root fixture identity", service.User)
			}

			ownedDir, forbiddenDir := "secrets", "migrator"
			ownedKey, ownedValue, forbiddenKey := "DATABASE_URL", "runtime-credential-canary", "DATABASE_MIGRATION_URL"

			if serviceName == "db-migrate-chatbotgo" {
				ownedDir, forbiddenDir = forbiddenDir, ownedDir
				ownedKey, ownedValue, forbiddenKey = "DATABASE_MIGRATION_URL", "migrator-credential-canary", "DATABASE_URL"

				if _, exists := service.Environment["IRIS_BOT_TOKEN"]; exists {
					t.Fatal("migrator received bot token")
				}
			} else if service.Environment["IRIS_BOT_TOKEN"] != "bot-credential-canary" {
				t.Fatal("runtime did not receive its bot token")
			}

			if service.Environment[ownedKey] != ownedValue {
				t.Fatalf("service did not receive its owned %s credential", ownedKey)
			}

			for key := range service.Environment {
				switch strings.TrimSuffix(key, "_FILE") {
				case forbiddenKey, "POSTGRES_PASSWORD", "CHATBOT_DB_PASSWORD",
					"CHATBOT_DB_MIGRATOR_PASSWORD", "POSTGRES_EXPORTER_PASSWORD":
					t.Fatalf("service received unowned credential %s", key)
				}
			}

			assertChatbotgoCredentialMounts(t, service, ownedDir, forbiddenDir, serviceName == "bot-chatbotgo")
		})
	}

	assertChatbotgoMetricsBindings(t, services["bot-chatbotgo"])
}

func assertChatbotgoMetricsBindings(t *testing.T, bot chatbotgoRenderedService) {
	t.Helper()

	// 컨테이너 내부 listener와 호스트 게시 주소를 구분해 인증 없는 외부 노출을 막는다.
	if bot.Environment["CHATBOTGO_METRICS_ADDR"] != "0.0.0.0:31091" ||
		bot.Environment["CHATBOTGO_METRICS_ALLOW_NON_LOOPBACK"] != "true" ||
		bot.Environment["CHATBOTGO_METRICS_AUTH_TOKEN_FILE"] != "/run/chatbotgo/certs/metrics-auth-token" {
		t.Fatal("metrics listener or token-file configuration is invalid")
	}

	metricsHosts := map[string]bool{}

	for _, port := range bot.Ports {
		if port.Target != 31091 {
			continue
		}

		if port.Published != "31091" || (port.HostIP != "127.0.0.1" && port.HostIP != "192.0.2.10") {
			t.Fatalf("metrics published outside the loopback/inventory boundary: %+v", port)
		}

		metricsHosts[port.HostIP] = true
	}

	if !metricsHosts["127.0.0.1"] || !metricsHosts["192.0.2.10"] {
		t.Fatalf("metrics loopback/inventory binding missing: %v", metricsHosts)
	}
}

func assertChatbotgoCredentialMounts(t *testing.T, service chatbotgoRenderedService, ownedDir, forbiddenDir string, requireProfile bool) {
	t.Helper()

	found := map[string]bool{}
	forbiddenSource := "/etc/stack-secrets/chatbotgo/" + forbiddenDir

	for _, volume := range service.Volumes {
		if volume.Source == forbiddenSource || strings.HasPrefix(volume.Source, forbiddenSource+"/") ||
			strings.HasPrefix(forbiddenSource, volume.Source+"/") {
			t.Fatalf("service mounts unowned credential directory: %+v", volume)
		}

		dir := strings.TrimPrefix(volume.Target, "/run/chatbotgo/")
		if volume.Target == dir {
			continue
		}

		switch dir {
		case "certs", ownedDir, "worker-profile":
		default:
			continue
		}

		if volume.Type != "bind" || !volume.ReadOnly || volume.Source != "/etc/stack-secrets/chatbotgo/"+dir {
			t.Fatalf("credential/profile mount is not the read-only owned bind: %+v", volume)
		}

		if dir == "worker-profile" && volume.Bind.CreateHostPath {
			t.Fatal("missing worker profile directory would be created instead of rejecting startup")
		}

		found[dir] = true
	}

	if !found["certs"] || !found[ownedDir] || (requireProfile && !found["worker-profile"]) {
		t.Fatalf("owned read-only mounts missing: %v", found)
	}
}

func TestChatbotgoRuntimeEnvLibAcceptsValidFixtures(t *testing.T) {
	valid := writeChatbotgoEnvFixture(t, map[string]string{
		"DATABASE_URL":         "postgres://chatbotgo@postgres:5432/chatbotgo",
		"IRIS_BASE_URL":        "https://iris.example.test",
		"IRIS_BOT_TOKEN":       "botfixture",
		"IRIS_WEBHOOK_TOKEN":   "webhookfixture",
		"SERVER_PORT":          "31001",
		"VALKEY_URL":           "rediss://100.86.97.95:16380/0",
		"VALKEY_USERNAME":      "chatbotgo",
		"VALKEY_PASSWORD_FILE": valkeyDataFilePath,
		"VALKEY_TLS_CA_FILE":   "/run/chatbotgo/certs/iris-ca.pem",
	})

	runChatbotgoRuntimeEnvLib(t, "validate_rendered_env_file "+shellQuote(valid)+" DATABASE_URL IRIS_BASE_URL IRIS_BOT_TOKEN IRIS_WEBHOOK_TOKEN SERVER_PORT VALKEY_URL")
	runChatbotgoRuntimeEnvLib(t, "require_direct_infra_endpoints "+shellQuote(valid))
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
			script: "require_direct_infra_endpoints %s",
		},
		{
			name: "host docker internal postgres",
			content: "DATABASE_URL=postgres://chatbotgo@host.docker.internal:5432/chatbotgo\n" +
				"VALKEY_URL=redis://valkey:6379/0\n",
			script: "require_direct_infra_endpoints %s",
		},
		{
			name: "postgres query authority override",
			content: "DATABASE_URL=postgres://chatbotgo@postgres:5432/chatbotgo?host=evil.example&port=15432\n" +
				"VALKEY_URL=redis://valkey:6379/0\n",
			script: "require_direct_infra_endpoints %s",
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
		{name: "missing master", override: map[string]string{"VALKEY_SENTINEL_MASTER_SET": ""}, wantError: true},
		{name: "direct fallback", override: map[string]string{"VALKEY_URL": "rediss://100.86.97.95:16380/0"}, wantError: true},
		{name: "duplicate node", override: map[string]string{"VALKEY_SENTINEL_ADDRS": "100.100.1.3:26379,100.100.1.3:26379,100.86.97.95:26379"}, wantError: true},
		{name: "foreign node", override: map[string]string{"VALKEY_SENTINEL_ADDRS": "100.100.1.3:26379,foreign.example:26379,100.86.97.95:26379"}, wantError: true},
		{name: "missing discovery password", override: map[string]string{"VALKEY_SENTINEL_PASSWORD_FILE": ""}, wantError: true},
		{name: "missing CA", override: map[string]string{"VALKEY_TLS_CA_FILE": ""}, wantError: true},
	} {
		t.Run(tc.name, func(t *testing.T) {
			values := map[string]string{
				"DATABASE_URL":                  "postgres://chatbotgo@postgres:5432/chatbotgo",
				"VALKEY_USERNAME":               "chatbotgo",
				"VALKEY_PASSWORD_FILE":          valkeyDataFilePath,
				"VALKEY_TLS_CA_FILE":            "/run/chatbotgo/certs/iris-ca.pem",
				"VALKEY_SENTINEL_MASTER_SET":    "chatbotgo",
				"VALKEY_SENTINEL_ADDRS":         "100.100.1.3:26379, 100.100.1.8:26379,100.86.97.95:26379",
				"VALKEY_SENTINEL_USERNAME":      "chatbotgo-discovery",
				"VALKEY_SENTINEL_PASSWORD_FILE": valkeyDiscoveryFilePath,
			}
			maps.Copy(values, tc.override)

			output, err := runChatbotgoRuntimeEnvLibOutput(t, "require_direct_infra_endpoints "+shellQuote(writeChatbotgoEnvFixture(t, values)))
			if (err != nil) != tc.wantError {
				t.Fatalf("Sentinel deployment selection: err=%v output=%s", err, output)
			}
		})
	}
}
