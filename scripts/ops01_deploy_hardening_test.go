package scripts

import (
	"os"
	"os/exec"
	"path/filepath"
	"strings"
	"testing"

	"go.yaml.in/yaml/v3"
)

func readRepoTextFile(t *testing.T, rel string) string {
	t.Helper()

	data, err := os.ReadFile(filepath.Join(repoRoot(t), rel)) //nolint:gosec // 테스트용 고정 repo 경로.
	if err != nil {
		t.Fatalf("ReadFile %s error = %v", rel, err)
	}

	return string(data)
}

func readTempTextFile(t *testing.T, path string) string {
	t.Helper()

	data, err := os.ReadFile(path) //nolint:gosec // 테스트가 생성한 임시 파일 경로.
	if err != nil {
		t.Fatalf("ReadFile %s error = %v", path, err)
	}

	return string(data)
}

func unitServiceUser(unit string) (string, bool) {
	for line := range strings.SplitSeq(unit, "\n") {
		trimmed := strings.TrimSpace(line)
		if user, ok := strings.CutPrefix(trimmed, "User="); ok {
			return strings.TrimSpace(user), true
		}
	}

	return "", false
}

func TestOPS01RootSystemdUnitsDoNotExecuteMutableHome_4849a1b1(t *testing.T) {
	t.Parallel()

	for _, name := range []string{"chatbotgo-compose.service", "chatbot-infra-compose.service"} {
		unit := readRepoTextFile(t, filepath.Join("scripts", "systemd", name))

		user, ok := unitServiceUser(unit)
		if !ok {
			t.Fatalf("%s has no User= directive; root unit executes /home/* mutable deploy files", name)
		}

		if user == "" || user == "root" || user == "0" {
			t.Fatalf("%s runs as %q; must run as a non-root user to avoid root-executing kapu-writable home scripts", name, user)
		}
	}
}

func TestOPS01ComposeUserDoesNotFallBackToRoot_6eb81bbf(t *testing.T) {
	t.Parallel()

	for _, rel := range []string{
		filepath.Join("deploy", "compose", "chatbotgo.yml"),
		filepath.Join("deploy", "compose", "infra.yml"),
	} {
		content := readRepoTextFile(t, rel)

		for _, rootFallback := range []string{":-0}:${", ":-0}\"", ":-0:-0", "\"0:0\"", "'0:0'"} {
			if strings.Contains(content, rootFallback) {
				t.Fatalf("%s still allows a root (0) user fallback (%q); compose user: must not default to root", rel, rootFallback)
			}
		}
	}
}

func TestOPS01RedeployRefusesRootContainerIdentity_6eb81bbf(t *testing.T) {
	t.Parallel()

	script := readRepoTextFile(t, filepath.Join("scripts", "chatbotgo-redeploy.sh"))

	for _, required := range []string{
		`"$CHATBOTGO_UID" == "0"`,
		`"$CHATBOTGO_GID" == "0"`,
		"refusing to run containers as root",
	} {
		if !strings.Contains(script, required) {
			t.Fatalf("chatbotgo-redeploy.sh must fail closed for root runtime identity; missing %q", required)
		}
	}
}

func TestOPS01InfraServicesDeclareNonRootUser_6eb81bbf(t *testing.T) {
	t.Parallel()

	for _, target := range []struct {
		rel     string
		service string
	}{
		{rel: filepath.Join("deploy", "compose", "chatbotgo.yml"), service: "bot-chatbotgo"},
		{rel: filepath.Join("deploy", "compose", "chatbotgo.yml"), service: "db-migrate-chatbotgo"},
		{rel: filepath.Join("deploy", "compose", "infra.yml"), service: "valkey"},
	} {
		var compose struct {
			Services map[string]struct {
				User string `yaml:"user"`
			} `yaml:"services"`
		}

		if err := yaml.Unmarshal([]byte(readRepoTextFile(t, target.rel)), &compose); err != nil {
			t.Fatalf("Unmarshal %s error = %v", target.rel, err)
		}

		got, ok := compose.Services[target.service]
		if !ok {
			t.Fatalf("service %q missing from %s", target.service, target.rel)
		}

		user := strings.TrimSpace(got.User)
		if user == "" {
			t.Fatalf("service %q in %s has no user:; defaults to root", target.service, target.rel)
		}

		if strings.HasPrefix(user, "0:") || user == "0" || strings.Contains(user, ":-0") {
			t.Fatalf("service %q in %s user = %q resolves to root", target.service, target.rel, user)
		}
	}
}

func TestOPS01MetricsListenerBindsContainerWideBehindLoopbackPublish_272c6886(t *testing.T) {
	t.Parallel()

	var compose struct {
		Services map[string]struct {
			Environment map[string]string `yaml:"environment"`
			Ports       []string          `yaml:"ports"`
		} `yaml:"services"`
	}

	rel := filepath.Join("deploy", "compose", "chatbotgo.yml")
	if err := yaml.Unmarshal([]byte(readRepoTextFile(t, rel)), &compose); err != nil {
		t.Fatalf("Unmarshal %s error = %v", rel, err)
	}

	bot, ok := compose.Services["bot-chatbotgo"]
	if !ok {
		t.Fatalf("service %q missing from %s", "bot-chatbotgo", rel)
	}

	if got := strings.TrimSpace(bot.Environment["CHATBOTGO_METRICS_ADDR"]); got != "${CHATBOTGO_METRICS_ADDR:-0.0.0.0:31091}" {
		t.Fatalf("CHATBOTGO_METRICS_ADDR = %q, want container-wide default", got)
	}

	if got := strings.TrimSpace(bot.Environment["CHATBOTGO_METRICS_ALLOW_NON_LOOPBACK"]); got != "${CHATBOTGO_METRICS_ALLOW_NON_LOOPBACK:-true}" {
		t.Fatalf("CHATBOTGO_METRICS_ALLOW_NON_LOOPBACK = %q, want explicit true default", got)
	}

	if got := strings.TrimSpace(bot.Environment["CHATBOTGO_METRICS_AUTH_TOKEN_FILE"]); got != "${CHATBOTGO_METRICS_AUTH_TOKEN_FILE:-/run/chatbotgo/certs/metrics-auth-token}" {
		t.Fatalf("CHATBOTGO_METRICS_AUTH_TOKEN_FILE = %q, want mounted token-file default", got)
	}

	foundLoopbackPublish := false

	// The central Prometheus on kapu scrapes ChatBotGo over the tailnet, so the metrics
	// listener is also published on the host's Tailscale address. Only the fail-fast
	// variable form is accepted: a literal address would pin the compose file to one host,
	// and the defaulted "${TAILSCALE_BIND_IP:-...}" form is banned repo-wide. /metrics stays
	// Bearer-token authenticated, so this widens reachability, not authorization.
	const metricsTailnetPublish = "${TAILSCALE_BIND_IP:?TAILSCALE_BIND_IP must be set for Tailscale bind}:31091:31091"

	for _, port := range bot.Ports {
		port = strings.TrimSpace(port)
		if port == "127.0.0.1:31091:31091" {
			foundLoopbackPublish = true

			continue
		}

		if port == metricsTailnetPublish {
			continue
		}

		if strings.Contains(port, ":31091:31091") {
			t.Fatalf("metrics port publish = %q, want loopback or the fail-fast tailnet bind", port)
		}
	}

	if !foundLoopbackPublish {
		t.Fatalf("metrics loopback host publish missing from ports: %#v", bot.Ports)
	}
}

func TestOPS01PostgresRunsNonRootViaOfficialImageEntrypoint_6eb81bbf(t *testing.T) {
	t.Parallel()

	var compose struct {
		Services map[string]struct {
			Image string `yaml:"image"`
			User  string `yaml:"user"`
		} `yaml:"services"`
	}

	rel := filepath.Join("deploy", "compose", "infra.yml")
	if err := yaml.Unmarshal([]byte(readRepoTextFile(t, rel)), &compose); err != nil {
		t.Fatalf("Unmarshal %s error = %v", rel, err)
	}

	postgres, ok := compose.Services["postgres"]
	if !ok {
		t.Fatalf("service %q missing from %s", "postgres", rel)
	}

	image := strings.TrimSpace(postgres.Image)
	official := strings.HasPrefix(image, "postgres:") || strings.Contains(image, ":-postgres:")
	owned := image == "${POSTGRES_IMAGE:-iris-stack-postgres:18.6-gosu-6e8ac4133fbffec72abc8ad547af0dec677bc560}"

	if !official && !owned {
		t.Fatalf("postgres image = %q; require the official base or the reviewed gosu rebuild", image)
	}

	forced := strings.TrimSpace(postgres.User)
	if owned && forced != "999:999" {
		t.Fatalf("source-built postgres user = %q, want explicit 999:999 for the existing TLS and volume layout", forced)
	}

	if forced != "" {
		if forced == "0" || strings.HasPrefix(forced, "0:") || strings.Contains(forced, ":-0") {
			t.Fatalf("postgres user = %q resolves to root; require a non-root uid", forced)
		}
	}
}

func TestOPS01InfraDoesNotDefaultExternalBindsOrCredentials_46c00f2b(t *testing.T) {
	t.Parallel()

	rel := filepath.Join("deploy", "compose", "infra.yml")
	content := readRepoTextFile(t, rel)

	for _, forbidden := range []string{
		"${TAILSCALE_BIND_IP:-",
		"POSTGRES_PASSWORD: postgres",
		"POSTGRES_PASSWORD: ${POSTGRES_PASSWORD:-",
	} {
		if strings.Contains(content, forbidden) {
			t.Fatalf("%s contains unsafe default %q", rel, forbidden)
		}
	}

	for _, required := range []string{
		"${TAILSCALE_BIND_IP:?",
		"${POSTGRES_PASSWORD:?",
	} {
		if !strings.Contains(content, required) {
			t.Fatalf("%s must require explicit %s", rel, required)
		}
	}
}

func TestOPS01ValkeyInfraPublishesLoopbackOnly_46c00f2b(t *testing.T) {
	t.Parallel()

	var compose struct {
		Services map[string]struct {
			Ports []string `yaml:"ports"`
		} `yaml:"services"`
	}

	rel := filepath.Join("deploy", "compose", "infra.yml")
	if err := yaml.Unmarshal([]byte(readRepoTextFile(t, rel)), &compose); err != nil {
		t.Fatalf("Unmarshal %s error = %v", rel, err)
	}

	valkey, ok := compose.Services["valkey"]
	if !ok {
		t.Fatalf("service %q missing from %s", "valkey", rel)
	}

	want := "127.0.0.1:${VALKEY_HOST_PORT:-6380}:6379"
	if len(valkey.Ports) != 1 || strings.TrimSpace(valkey.Ports[0]) != want {
		t.Fatalf("valkey ports = %#v, want loopback-only %q; unauthenticated Valkey must not be published on Tailscale", valkey.Ports, want)
	}
}

func TestOPS01DailyRollupSkipsSymlink_c99e3cb7(t *testing.T) {
	t.Parallel()

	script := readRepoTextFile(t, filepath.Join("scripts", "logs", "daily-rollup-logs.sh"))

	if !strings.Contains(script, `! -L "${log_file}"`) {
		t.Fatal("daily-rollup-logs.sh must skip symlinks (! -L guard) before archiving/truncating")
	}

	if strings.Contains(script, "tar -h") || strings.Contains(script, "--dereference") {
		t.Fatal("daily-rollup-logs.sh tar must not dereference symlinks")
	}
}

func TestOPS01DailyRollupDoesNotTruncateSymlinkTarget_c99e3cb7(t *testing.T) {
	t.Parallel()

	if _, err := exec.LookPath("bash"); err != nil {
		t.Skipf("bash unavailable: %v", err)
	}

	dir := t.TempDir()
	logRoot := filepath.Join(dir, "logs")
	archiveDir := filepath.Join(logRoot, "archive")

	if err := os.MkdirAll(archiveDir, 0o750); err != nil {
		t.Fatalf("mkdir log root error = %v", err)
	}

	regularLog := filepath.Join(logRoot, "real-service.log")
	if err := os.WriteFile(regularLog, []byte("real log line\n"), 0o600); err != nil {
		t.Fatalf("write regular log error = %v", err)
	}

	secretTarget := filepath.Join(dir, "outside-target.log")

	const secretContent = "sensitive-target-must-survive\n"

	if err := os.WriteFile(secretTarget, []byte(secretContent), 0o600); err != nil {
		t.Fatalf("write symlink target error = %v", err)
	}

	symlinkLog := filepath.Join(logRoot, "evil-service.log")
	if err := os.Symlink(secretTarget, symlinkLog); err != nil {
		t.Fatalf("create symlink error = %v", err)
	}

	scriptPath := filepath.Join(repoRoot(t), "scripts", "logs", "daily-rollup-logs.sh")

	cmd := exec.CommandContext(t.Context(), "bash", scriptPath, "once") //nolint:gosec // 고정 스크립트 경로 + 테스트 임시 LOG_ROOT.

	cmd.Env = append(os.Environ(),
		"LOG_ROOT="+logRoot,
		"LOG_ROLLUP_STATE_DIR="+filepath.Join(dir, "state"),
		"LOG_ROLLUP_DATE=2026-06-20",
		"LOG_ROLLUP_FILES=*.log",
	)

	if output, err := cmd.CombinedOutput(); err != nil {
		t.Fatalf("daily-rollup-logs.sh error = %v\n%s", err, output)
	}

	if got := readTempTextFile(t, secretTarget); got != secretContent {
		t.Fatalf("symlink target content = %q, want untouched %q (rollup followed and truncated a symlink)", got, secretContent)
	}

	if regular := readTempTextFile(t, regularLog); regular != "" {
		t.Fatalf("regular log = %q, want truncated to empty after archival", regular)
	}
}

func TestOPS01DailyRollupArchivesDashPrefixedLog_c99e3cb7(t *testing.T) {
	t.Parallel()

	if _, err := exec.LookPath("bash"); err != nil {
		t.Skipf("bash unavailable: %v", err)
	}

	dir := t.TempDir()
	logRoot := filepath.Join(dir, "logs")
	archiveDir := filepath.Join(logRoot, "archive")

	if err := os.MkdirAll(archiveDir, 0o750); err != nil {
		t.Fatalf("mkdir archive dir error = %v", err)
	}

	logFile := filepath.Join(logRoot, "--service.log")
	if err := os.WriteFile(logFile, []byte("dash log line\n"), 0o600); err != nil {
		t.Fatalf("write dash log error = %v", err)
	}

	scriptPath := filepath.Join(repoRoot(t), "scripts", "logs", "daily-rollup-logs.sh")
	cmd := exec.CommandContext(t.Context(), "bash", scriptPath, "once") //nolint:gosec // 고정 스크립트 경로 + 테스트 임시 LOG_ROOT.

	cmd.Env = append(os.Environ(),
		"LOG_ROOT="+logRoot,
		"LOG_ROLLUP_STATE_DIR="+filepath.Join(dir, "state"),
		"LOG_ROLLUP_DATE=2026-06-20",
		"LOG_ROLLUP_FILES=*.log",
	)

	if output, err := cmd.CombinedOutput(); err != nil {
		t.Fatalf("daily-rollup-logs.sh error = %v\n%s", err, output)
	}

	if got := readTempTextFile(t, logFile); got != "" {
		t.Fatalf("dash-prefixed log = %q, want truncated after archival", got)
	}

	if _, err := os.Stat(filepath.Join(archiveDir, "--service-2026-06-20.log.tar.gz")); err != nil {
		t.Fatalf("dash-prefixed archive missing: %v", err)
	}
}
