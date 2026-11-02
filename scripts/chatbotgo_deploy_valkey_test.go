package scripts

import (
	"cmp"
	jsonv2 "encoding/json/v2"
	"os"
	"os/exec"
	"path/filepath"
	"slices"
	"strings"
	"testing"
)

const (
	valkeyRedeployDefaultImage  = "iris-stack-valkey:9.1.3-zlib1.3.2-r2"
	valkeyRedeployOverrideImage = "fixture-valkey:env-override"
	valkeyRedeployShellImage    = "fixture-valkey:shell-override"
	valkeyRedeployImageID       = "sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"
)

type valkeyRedeployCase struct {
	name        string
	envImage    string
	shellImage  string
	missing     bool
	platform    string
	pgSwap      bool
	allowPGSwap bool
	tlsFailure  string
	aiFailure   bool
	commonAIEnv string
	shellAIEnv  []string
	wantAIEnv   map[string]string
	wantError   string
}

// Compose는 데몬 없이 실제 렌더링한다. 이미지·컨테이너 작업은 기록용 대역이므로
// 복사한 재배포 스크립트는 Docker 데몬에 접근하지 못한다.
func TestChatbotgoRedeployValkeyAvailability(t *testing.T) {
	realDocker, err := exec.LookPath("docker")
	if err != nil {
		t.Skipf("Docker Compose CLI unavailable: %v", err)
	}

	if output, err := exec.CommandContext(t.Context(), "docker", "compose", "version").CombinedOutput(); err != nil {
		t.Fatalf("Docker Compose CLI required for rendering: %v\n%s", err, output)
	}

	for _, tc := range []valkeyRedeployCase{
		{name: "missing default", missing: true, wantError: "Valkey candidate image is unavailable locally"},
		{name: "missing env override", envImage: valkeyRedeployOverrideImage, missing: true, wantError: "Valkey candidate image is unavailable locally"},
		{name: "wrong platform default", platform: "linux/arm64", wantError: "Valkey candidate image must use linux/amd64"},
		{name: "wrong platform env override", envImage: valkeyRedeployOverrideImage, platform: "linux/arm64", wantError: "Valkey candidate image must use linux/amd64"},
		{name: "valid default"},
		{name: "valid env override", envImage: valkeyRedeployOverrideImage},
		{name: "shell overrides env file", envImage: valkeyRedeployOverrideImage, shellImage: valkeyRedeployShellImage},
		{name: "postgres transition still requires authority", pgSwap: true, wantError: "postgres image transition pending"},
		{name: "approved postgres transition", pgSwap: true, allowPGSwap: true},
		{name: "postgres authority cannot bypass missing valkey", pgSwap: true, allowPGSwap: true, missing: true, wantError: "Valkey candidate image is unavailable locally"},
		{name: "runtime TLS rejected before stop", tlsFailure: "runtime", wantError: "runtime TLS rejected"},
		{name: "migration TLS rejected before stop", tlsFailure: "migration", wantError: "migration TLS rejected"},
	} {
		t.Run(tc.name, func(t *testing.T) {
			runValkeyRedeployCase(t, tc, realDocker)
		})
	}
}

func runValkeyRedeployCase(t *testing.T, tc valkeyRedeployCase, realDocker string) {
	t.Helper()

	root := prepareValkeyRedeployFixture(t, tc)
	candidate := cmp.Or(tc.shellImage, tc.envImage, valkeyRedeployDefaultImage)
	cmd := valkeyRedeployCommand(t, root, tc, realDocker, candidate)
	output, err := cmd.CombinedOutput()
	events := readTempTextFile(t, filepath.Join(root, "events"))

	if strings.Contains(events, "host-go-compile") {
		t.Fatalf("--no-build attempted host Go compilation:\n%s", events)
	}

	if tc.wantAIEnv != nil {
		assertRedeployAIEnvironment(t, root, tc.wantAIEnv)
	}

	for _, secret := range []string{redeployOpenAIValue, "deepseek-compose-canary", "shell-key-canary"} {
		if strings.Contains(string(output), secret) || strings.Contains(events, secret) {
			t.Fatal("redeploy output or command events disclosed an AI credential")
		}
	}

	if tc.wantError != "" {
		assertValkeyRedeployRejected(t, tc, candidate, events, output, err)

		return
	}

	if err != nil {
		t.Fatalf("redeploy error = %v\n%s\nevents:\n%s", err, output, events)
	}

	// 후보 검사가 정지보다 먼저 끝나고, 실제 인프라 시작에는 검사한 불변 ID를 씁니다.
	records := strings.Split(strings.TrimSpace(events), "\n")
	stop := slices.Index(records, "stop")

	if stop < 0 {
		t.Fatalf("successful deploy did not stop the previous writer:\n%s", events)
	}

	beforeStop, afterStop := records[:stop], records[stop+1:]

	for _, preflight := range []string{
		"valkey-id " + candidate,
		"valkey-platform " + valkeyRedeployImageID,
		"tls-runtime", "tls-migration", "ai-providers",
	} {
		if !slices.Contains(beforeStop, preflight) {
			t.Fatalf("preflight %q did not finish before stopping the bot:\n%s", preflight, events)
		}
	}

	for _, mutation := range []string{"infra-up " + valkeyRedeployImageID, "roles", "pg-contract", "migration", "bot-up"} {
		if slices.Contains(beforeStop, mutation) || !slices.Contains(afterStop, mutation) {
			t.Fatalf("mutation %q must occur only after preflight and writer stop:\n%s", mutation, events)
		}
	}
}

func prepareValkeyRedeployFixture(t *testing.T, tc valkeyRedeployCase) string {
	t.Helper()

	root := t.TempDir()

	for _, rel := range []string{
		"scripts/chatbotgo-redeploy.sh",
		"scripts/chatbotgo-compose.sh",
		"scripts/lib/chatbotgo-image-candidate.sh",
		"scripts/db/maintenance/pg18-runtime-contract.sql",
		"deploy/compose/chatbotgo.yml",
		"deploy/compose/infra.yml",
	} {
		writeValkeyRedeployFixture(t, root, rel, readRepoTextFile(t, rel), 0o700)
	}

	// secret·빌드 메타데이터만 격리하고 env와 DB 전환 검사는 실제 코드를 씁니다.
	writeValkeyRedeployFixture(t, root, "scripts/lib/chatbotgo-runtime-env.sh",
		readRepoTextFile(t, "scripts/lib/chatbotgo-runtime-env.sh")+`
require_runtime_secret_files() { :; }
`, 0o600)
	writeValkeyRedeployFixture(t, root, "scripts/lib/chatbotgo-build-metadata.sh", `
configure_chatbotgo_build_metadata() { VERSION=1.2.3; REVISION=cccccccccccccccccccccccccccccccccccccccc; CREATED=2026-10-16T00:00:00Z; }
require_matching_revision() { [[ "$2" == "$3" ]]; }
verify_go_build_metadata_entries() { :; }
verify_production_module_metadata() { :; }
`, 0o600)

	common := "TAILSCALE_BIND_IP=192.0.2.10\nIRIS_PEER_IPV4=192.0.2.20\n" +
		"IMAGE_QUOTA_DAILY=10\nGOOGLE_CLOUD_PROJECT=fixture\n" +
		"POSTGRES_PASSWORD=fixture\nCHATBOT_DB_PASSWORD=fixture\nCHATBOT_DB_MIGRATOR_PASSWORD=fixture\nPOSTGRES_EXPORTER_PASSWORD=fixture\n"

	if tc.envImage != "" {
		common += "VALKEY_IMAGE=" + tc.envImage + "\n"
	}

	writeValkeyRedeployFixture(t, root, "common.env", common+tc.commonAIEnv, 0o600)
	writeValkeyRedeployFixture(t, root, "bot.env", "DATABASE_URL=postgres://fixture@postgres:5432/chatbotgo\nIRIS_BASE_URL=https://example.invalid\nIRIS_BOT_TOKEN=fixture\nIRIS_WEBHOOK_TOKEN=fixture\nSERVER_PORT=31001\nVALKEY_URL=rediss://100.86.97.95:16380/0\nVALKEY_USERNAME=chatbotgo\nVALKEY_PASSWORD_FILE=/run/chatbotgo/secrets/valkey-app-password\nVALKEY_TLS_CA_FILE=/run/chatbotgo/certs/iris-ca.pem\n", 0o600)
	writeValkeyRedeployFixture(t, root, "migrator.env", "DATABASE_MIGRATION_URL=postgres://fixture@postgres:5432/chatbotgo\n", 0o600)
	writeValkeyRedeployFixture(t, root, "bin/docker", valkeyRedeployDockerFixture, 0o700)
	writeValkeyRedeployFixture(t, root, "bin/go", `#!/usr/bin/env bash
set -euo pipefail
case "$*" in
  'version -m '*) exit 0 ;;
  *) printf '%s\n' host-go-compile >> "$EVENTS"; exit 97 ;;
esac
`, 0o700)
	writeValkeyRedeployFixture(t, root, "events", "", 0o600)

	return root
}

func writeValkeyRedeployFixture(t *testing.T, root, rel, content string, mode os.FileMode) {
	t.Helper()

	path := filepath.Join(root, rel)
	if err := os.MkdirAll(filepath.Dir(path), 0o700); err != nil {
		t.Fatal(err)
	}

	if err := os.WriteFile(path, []byte(content), mode); err != nil {
		t.Fatal(err)
	}
}

func valkeyRedeployCommand(t *testing.T, root string, tc valkeyRedeployCase, realDocker, candidate string) *exec.Cmd {
	t.Helper()

	cmd := exec.CommandContext(t.Context(), "bash", "scripts/chatbotgo-redeploy.sh", "--no-build", "--skip-health", "--timeout", "1")

	cmd.Dir = root
	// 운영자 이미지 override·credential·Compose 플래그를 상속하지 않습니다.
	cmd.Env = []string{
		"PATH=" + filepath.Join(root, "bin") + ":" + os.Getenv("PATH"),
		"HOME=" + root,
		"REAL_DOCKER=" + realDocker,
		"EVENTS=" + filepath.Join(root, "events"),
		"CHATBOTGO_COMMON_ENV_FILE=" + filepath.Join(root, "common.env"),
		"CHATBOTGO_BOT_ENV_FILE=" + filepath.Join(root, "bot.env"),
		"CHATBOTGO_MIGRATOR_ENV_FILE=" + filepath.Join(root, "migrator.env"),
		"CHATBOTGO_UID=1234", "CHATBOTGO_GID=2345",
		"FIXTURE_VALKEY_REF=" + candidate,
		"FIXTURE_VALKEY_ID=" + valkeyRedeployImageID,
		"FIXTURE_PLATFORM=" + cmp.Or(tc.platform, "linux/amd64"),
		"FIXTURE_TLS_FAILURE=" + tc.tlsFailure,
		"FIXTURE_AI_RENDER=" + filepath.Join(root, "ai-compose.json"),
	}
	cmd.Env = append(cmd.Env, tc.shellAIEnv...)

	if tc.aiFailure {
		cmd.Env = append(cmd.Env, "FIXTURE_AI_FAILURE=1")
	}

	if tc.shellImage != "" {
		cmd.Env = append(cmd.Env, "VALKEY_IMAGE="+tc.shellImage)
	}

	if tc.missing {
		cmd.Env = append(cmd.Env, "FIXTURE_MISSING=1")
	}

	if tc.pgSwap {
		cmd.Env = append(cmd.Env, "FIXTURE_PG_SWAP=1")
	}

	if tc.allowPGSwap {
		cmd.Env = append(cmd.Env, "ALLOW_PG_IMAGE_SWAP=1")
	}

	return cmd
}

func assertValkeyRedeployRejected(t *testing.T, tc valkeyRedeployCase, candidate, events string, output []byte, err error) {
	t.Helper()

	if err == nil || !strings.Contains(string(output), tc.wantError) {
		t.Fatalf("error = %v, want %q\n%s\nevents:\n%s", err, tc.wantError, output, events)
	}

	for event := range strings.SplitSeq(strings.TrimSpace(events), "\n") {
		if slices.Contains([]string{"stop", "roles", "pg-contract", "migration", "bot-up"}, event) || strings.HasPrefix(event, "infra-up ") {
			t.Fatalf("rejected candidate caused mutation %q:\n%s", event, events)
		}
	}

	if strings.HasPrefix(tc.wantError, "Valkey") && !strings.Contains(events, "valkey-id "+candidate+"\n") {
		t.Fatalf("rejection did not inspect the rendered candidate %q:\n%s", candidate, events)
	}

	if tc.aiFailure && !strings.Contains(events, "ai-providers\n") {
		t.Fatalf("candidate AI CLI was not executed:\n%s", events)
	}
}

const valkeyRedeployDockerFixture = `#!/usr/bin/env bash
set -euo pipefail
pg_id=sha256:bbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbb
bot_id=sha256:cccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccc
pg_ref=iris-stack-postgres:18.6-gosu-58fc86436df42957524cc21e5aa7cab9336e86a1
event() { printf '%s\n' "$*" >> "$EVENTS"; }
if [[ "$1" == compose ]]; then
  args=("$@")
  shift
  [[ "$1" == --env-file && "$3" == -f ]] || exit 91
  compose_file="$4"
  shift 4
  if [[ "$1" == config ]]; then exec "$REAL_DOCKER" "${args[@]}"; fi
  case "$*" in
    'ps --all -q postgres') printf '%s\n' postgres-container ;;
    'ps -q valkey'|'ps -q postgres') printf '%s-container\n' "$3" ;;
    'ps -q bot-chatbotgo') printf '%s\n' bot-container ;;
    'ps') : ;;
    'run --rm --no-deps --entrypoint /app/chat-bot bot-chatbotgo --check-ai-providers')
      "$REAL_DOCKER" compose --env-file "$CHATBOTGO_COMMON_ENV_FILE" -f "$compose_file" config --format json > "$FIXTURE_AI_RENDER"
      event ai-providers
      if [[ "${FIXTURE_AI_FAILURE:-0}" == 1 ]]; then echo 'candidate AI readiness rejected' >&2; exit 1; fi ;;
	'run --rm --no-deps --entrypoint /app/db-migrate bot-chatbotgo --check-database-transport runtime')
	  event tls-runtime
	  if [[ "${FIXTURE_TLS_FAILURE:-}" == runtime ]]; then echo 'runtime TLS rejected' >&2; exit 1; fi ;;
	'--profile tools run --rm --no-deps -e DATABASE_MIGRATION_URL -e DATABASE_MIGRATION_URL_FILE db-migrate-chatbotgo --check-database-transport migration')
	  event tls-migration
	  if [[ "${FIXTURE_TLS_FAILURE:-}" == migration ]]; then echo 'migration TLS rejected' >&2; exit 1; fi ;;
    'stop bot-chatbotgo') event stop ;;
    'up -d valkey postgres')
      rendered="$("$REAL_DOCKER" compose --env-file "$CHATBOTGO_COMMON_ENV_FILE" -f "$compose_file" config --images valkey)"
      event "infra-up $rendered"
      if [[ "${FIXTURE_MISSING:-0}" == 1 ]]; then
        echo "fixture local-only image is unavailable" >&2
        exit 1
      fi ;;
    'exec -T postgres /docker-entrypoint-initdb.d/01-init-chatbot-roles.sh') event roles ;;
    'exec -T postgres sh -c '*) cat >/dev/null; event pg-contract ;;
    '--profile tools run --rm --no-deps -e DATABASE_MIGRATION_URL -e DATABASE_MIGRATION_URL_FILE db-migrate-chatbotgo') event migration ;;
    'up '*)
      [[ "${!#}" == bot-chatbotgo ]] || { echo 'unexpected deployment service' >&2; exit 92; }
      event bot-up ;;
    *) echo "unexpected compose command: $*" >&2; exit 92 ;;
  esac
elif [[ "$1" == image && "$2" == inspect ]]; then
  format="$4"; ref="$5"
  if [[ "$ref" == "$FIXTURE_VALKEY_REF" && "$format" == '{{.Id}}' ]]; then
    event "valkey-id $ref"
    [[ "${FIXTURE_MISSING:-0}" != 1 ]] || exit 1
    printf '%s\n' "$FIXTURE_VALKEY_ID"
  elif [[ "$ref" == "$FIXTURE_VALKEY_ID" && "$format" == '{{.Os}}/{{.Architecture}}' ]]; then
    event "valkey-platform $ref"
    printf '%s\n' "$FIXTURE_PLATFORM"
  elif [[ "$ref" == chat-bot-go-kakao-chatbotgo-bot:local && "$format" == '{{.Id}}' ]]; then
    printf '%s\n' "$bot_id"
  elif [[ "$ref" == "$pg_ref" || "$ref" == "$pg_id" ]]; then
    case "$format" in
      '{{.Id}}') printf '%s\n' "$pg_id" ;;
      '{{.Os}}/{{.Architecture}}') printf '%s\n' linux/amd64 ;;
      *org.opencontainers.image.revision*) printf '%s\n' 58fc86436df42957524cc21e5aa7cab9336e86a1 ;;
      *io.hololive.gosu.toolchain*) printf '%s\n' go1.27.3 ;;
      *org.opencontainers.image.source*) printf '%s\n' https://github.com/park285/hololive-bot ;;
      *) exit 93 ;;
    esac
  else echo "unexpected image inspection: $*" >&2; exit 94; fi
elif [[ "$1" == inspect ]]; then
  case "$3" in
    '{{.Config.Image}}') printf '%s\n' "$pg_ref" ;;
    '{{.Image}}')
      if [[ "$4" == bot-container ]]; then printf '%s\n' "$bot_id"
      elif [[ "${FIXTURE_PG_SWAP:-0}" == 1 ]]; then printf '%s\n' old-pg-id
      else printf '%s\n' "$pg_id"; fi ;;
    *State.Health*) event "healthy ${4%-container}"; printf '%s\n' healthy ;;
    *org.opencontainers.image.version*) printf '%s\n' 1.2.3 ;;
    *org.opencontainers.image.revision*) printf '%s\n' cccccccccccccccccccccccccccccccccccccccc ;;
    *org.opencontainers.image.created*) printf '%s\n' 2026-10-16T00:00:00Z ;;
    *) exit 95 ;;
  esac
elif [[ "$1" == cp ]]; then
  :
else echo "unexpected docker command: $*" >&2; exit 96
fi
`

func assertRedeployAIEnvironment(t *testing.T, root string, want map[string]string) {
	t.Helper()

	var rendered struct {
		Services map[string]struct {
			Image       string            `json:"image"`
			Environment map[string]string `json:"environment"`
		} `json:"services"`
	}

	if err := jsonv2.Unmarshal([]byte(readTempTextFile(t, filepath.Join(root, "ai-compose.json"))), &rendered); err != nil {
		t.Fatalf("decode candidate Compose environment: %v", err)
	}

	bot := rendered.Services["bot-chatbotgo"]
	if bot.Image != "sha256:cccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccc" {
		t.Fatalf("AI readiness did not use immutable bot candidate: %q", bot.Image)
	}

	for name, value := range want {
		if bot.Environment[name] != value {
			t.Errorf("candidate Compose environment %s does not match the effective value", name)
		}
	}
}
