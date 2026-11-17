package scripts

import (
	"os"
	"os/exec"
	"path/filepath"
	"slices"
	"strconv"
	"strings"
	"testing"
)

// 재배포 helper 전체를 가짜 podman·systemctl·journalctl·quadlet으로 실행해 부수 효과의 순서를 확인한다.
// 가짜 명령은 호출을 events 파일에 한 줄씩 남기고, systemd가 EnvironmentFile을 읽듯 quadlet.env의 이미지 값을 함께 기록한다.

const (
	chatbotgoFlowOldImage      = "1111111111111111111111111111111111111111111111111111111111111111"
	chatbotgoFlowNewImage      = "2222222222222222222222222222222222222222222222222222222222222222"
	chatbotgoFlowPostgresImage = "3333333333333333333333333333333333333333333333333333333333333333"
	chatbotgoFlowPoolerImage   = "4444444444444444444444444444444444444444444444444444444444444444"
	chatbotgoFlowBotService    = "chatbotgo-bot.service"
	chatbotgoFlowMigrateStart  = "systemctl start chatbotgo-db-migrate.service"
	chatbotgoFlowNoBuild       = "--no-build"
)

// 각 env 파일에 넣는 비밀 canary로, podman secret stdin이나 0600 env 파일로만 가야 한다.
// 값은 실행 중에 만든다. 고정 리터럴이면 저장소 비밀 탐지기가 시험 canary를 실제 비밀로 보고한다.
var chatbotgoFlowSecrets = chatbotgoFlowCanaries(
	"POSTGRES_PASSWORD",
	"CHATBOT_DB_PASSWORD",
	"CHATBOT_DB_MIGRATOR_PASSWORD",
	"POSTGRES_EXPORTER_PASSWORD",
	"OPENAI_API_KEY",
	"IRIS_BOT_TOKEN",
	"IRIS_WEBHOOK_TOKEN",
	"DATABASE_MIGRATION_URL",
)

var chatbotgoFlowMigrationURL = "postgres://chatbot_migrator:" + chatbotgoFlowSecrets["DATABASE_MIGRATION_URL"] +
	"@postgres:5432/chatbot?sslmode=verify-full"

func chatbotgoFlowCanaries(keys ...string) map[string]string {
	values := make(map[string]string, len(keys))
	for _, key := range keys {
		values[key] = strings.ToLower(strings.ReplaceAll(key, "_", "-")) + "-canary-" + strconv.Itoa(len(key))
	}

	return values
}

const chatbotgoFlowFakeSystemctl = `#!/usr/bin/env bash
set -euo pipefail
s="$FAKE_STATE"
state() { sed -n "s/^$1=//p" "$FAKE_STATE_FILE" 2>/dev/null | tail -n 1; }
record() { printf '%s\n' "$*" >>"$s/events"; }
unit="${*: -1}"
case "$1" in
  daemon-reload) record "systemctl daemon-reload" ;;
  show)
    # mask된 bot은 실제 systemd처럼 masked로 보이고, 나머지는 설치 디렉터리에 원본 unit이 있어야 생성기가 만든 것으로 본다.
    if [[ "$unit" == chatbotgo-bot.service && -e "$s/bot-masked" ]]; then echo masked
    elif [[ -f "$FAKE_QUADLET_DIR/${unit%.service}.container" ]]; then echo loaded
    else echo not-found; fi ;;
  is-active)
    case "$unit" in
      chatbotgo-postgres.service) [[ -e "$s/postgres-active" ]] ;;
      chatbotgo-pgbouncer.service) [[ -e "$s/pgbouncer-active" ]] ;;
      *) exit 1 ;;
    esac ;;
  stop)
    [[ "$unit" == chatbotgo-pgbouncer.service ]] || exit 99
    [[ ! -e "$s/bot-active" ]] || exit 94
    record "systemctl stop $unit"
    touch "$s/pgbouncer-stop-requested"
    rm -f "$s/runtime-proof"
    if [[ -z "${FAKE_KEEP_POOLER:-}" ]]; then rm -f "$s/pgbouncer-active"; fi ;;
  mask)
    record "systemctl $* deployed=$(state CHATBOTGO_IMAGE)"
    if [[ -n "${FAKE_FAIL_ACTIVE_BOT_STOP:-}" && -e "$s/bot-active" ]]; then exit 24; fi
    touch "$s/bot-masked"
    rm -f "$s/bot-active" "$s/runtime-proof" ;;
  unmask)
    record "systemctl $*"
    rm -f "$s/bot-masked"
    if [[ -n "${FAKE_FAIL_UNMASK:-}" ]]; then exit 23; fi ;;
  start|restart)
    case "$unit" in
      chatbotgo-postgres.service)
        if [[ "$1" == start && -e "$s/postgres-active" ]]; then
          record "systemctl start $unit (already active)"
          exit 0
        fi
        state CHATBOTGO_POSTGRES_CONFIG_DIGEST >"$s/postgres-label"
        state POSTGRES_IMAGE >"$s/postgres-image"
        touch "$s/postgres-active" "$s/postgres-volume"
        record "systemctl $1 $unit" ;;
      chatbotgo-pgbouncer.service)
        [[ -e "$s/roles-reconciled" && ! -e "$s/bot-active" ]] || exit 94
        [[ "$unit" != "${FAKE_FAIL_UNIT:-}" ]] || exit 1
        state CHATBOTGO_PGBOUNCER_CONFIG_DIGEST >"$s/pgbouncer-label"
        state PGBOUNCER_IMAGE >"$s/pgbouncer-image"
        cp "$(dirname "$FAKE_STATE_FILE")/pgbouncer/pgbouncer.ini" "$s/running-pgbouncer.ini"
        touch "$s/pgbouncer-active"
        rm -f "$s/pgbouncer-stop-requested"
        record "systemctl $1 $unit" ;;
      chatbotgo-bot.service)
        [[ -e "$s/runtime-proof" ]] || exit 94
        if [[ -e "$s/bot-masked" ]]; then
          echo "Failed to start $unit: Unit $unit is masked." >&2
          exit 1
        fi
        printf '%s\n' "${FAKE_RUNNING_BOT_IMAGE:-$(state CHATBOTGO_IMAGE)}" >"$s/bot-image"
        touch "$s/bot-active"
        record "systemctl $1 $unit image=$(state CHATBOTGO_IMAGE)"
        if [[ "$unit" == "${FAKE_FAIL_UNIT:-}" ]]; then exit 23; fi ;;
      *)
        record "systemctl $1 $unit candidate=$(state CHATBOTGO_CANDIDATE_IMAGE) deployed=$(state CHATBOTGO_IMAGE)"
        if [[ "$unit" == chatbotgo-db-migrate.service ]]; then
          [[ -e "$s/runtime-proof" && ! -e "$s/bot-active" ]] || exit 94
        fi
        if [[ "$unit" == chatbotgo-bot-preflight.service ]]; then
          # 사전 검사 중 실행 중 bot이 재시작하면 읽는 파일과, 사전 검사가 읽는 후보 파일을 그 시점 그대로 남긴다.
          env_dir="$(dirname "$FAKE_STATE_FILE")"
          cat "$env_dir/bot-interpolated.env" >"$s/live-env-at-preflight" 2>/dev/null || :
          cat "$env_dir/bot-interpolated.env.candidate" >"$s/candidate-env-at-preflight" 2>/dev/null || :
        fi
        if [[ "$unit" == "${FAKE_FAIL_UNIT:-}" ]]; then
          echo "Job for $unit failed because a timeout was exceeded." >&2
          exit 1
        fi ;;
    esac ;;
  *) record "systemctl unexpected $*"; exit 99 ;;
esac
`

const chatbotgoFlowFakePodman = `#!/usr/bin/env bash
set -euo pipefail
s="$FAKE_STATE"
printf 'podman %s\n' "$*" >>"$s/events"
if env | grep -Fqf "$s/canaries"; then printf 'podman environment exposed a secret\n' >>"$s/events"; fi
case "$1" in
  info) printf '%s\n' "$FAKE_PLATFORM" ;;
  image)
    case "$5" in
      localhost/chat-bot-go-kakao-chatbotgo-bot:local|"sha256:$FAKE_BOT_ID") id="$FAKE_BOT_ID" ;;
      localhost/iris-stack-postgres:*|"sha256:$FAKE_PG_ID") id="$FAKE_PG_ID" ;;
      localhost/iris-stack-pgbouncer:1.26.1-guc1|"sha256:$FAKE_POOLER_ID") id="$FAKE_POOLER_ID" ;;
      *) exit 125 ;;
    esac
    case "$4" in
      '{{.Id}}') printf '%s\n' "$id" ;;
      '{{.Os}}/{{.Architecture}}')
        if [[ "$id" == "$FAKE_POOLER_ID" ]]; then printf '%s\n' "${FAKE_POOLER_PLATFORM:-$FAKE_PLATFORM}"
        else printf '%s\n' "$FAKE_PLATFORM"; fi ;;
      *org.opencontainers.image.revision*) printf '%s\n' 4a64b7bc340e17e828288d2dcefb7f6dd0ffdc8b ;;
      *io.hololive.gosu.toolchain*) printf '%s\n' go1.27.3 ;;
      *org.opencontainers.image.source*) printf '%s\n' https://github.com/park285/hololive-bot ;;
      *org.opencontainers.image.title*) printf '%s\n' "${FAKE_POOLER_TITLE:-iris-stack-pgbouncer}" ;;
      *org.opencontainers.image.version*) printf '%s\n' 1.26.1-guc1 ;;
      *) exit 98 ;;
    esac ;;
  inspect)
    case "$3|$4" in
      *io.iris.config-digest*'|chatbotgo-pgbouncer') cat "$s/pgbouncer-label" 2>/dev/null || true ;;
      *io.iris.config-digest*) cat "$s/postgres-label" 2>/dev/null || true ;;
      '{{.Image}}|chatbotgo-postgres') sed 's/^sha256://' "$s/postgres-image" ;;
      '{{.Image}}|chatbotgo-bot') sed 's/^sha256://' "$s/bot-image" ;;
      '{{.Image}}|chatbotgo-pgbouncer') sed 's/^sha256://' "$s/pgbouncer-image" ;;
      '{{.State.Status}}|'*) printf 'running\n' ;;
      *.State.Health*'|chatbotgo-pgbouncer') [[ -e "$s/pgbouncer-active" ]] && printf 'healthy\n' || printf 'stopped\n' ;;
      *.State.Health*'|chatbotgo-bot') printf '%s\n' "${FAKE_BOT_HEALTH:-healthy}" ;;
      *.State.Health*) printf 'healthy\n' ;;
      *org.opencontainers.image.version*) printf '%s\n' "$VERSION" ;;
      *org.opencontainers.image.revision*) printf '%s\n' "$REVISION" ;;
      *org.opencontainers.image.created*) printf '%s\n' "$CREATED" ;;
      *) exit 97 ;;
    esac ;;
  container)
    if [[ "$3" == chatbotgo-pgbouncer && -e "$s/pgbouncer-stop-requested" && -n "${FAKE_POOLER_STOP_LOOKUP_ERROR:-}" ]]; then exit 125; fi
    case "$3" in
      chatbotgo-postgres) [[ -e "$s/postgres-active" ]] ;;
      chatbotgo-pgbouncer) [[ -e "$s/pgbouncer-active" ]] ;;
      chatbotgo-bot) [[ -e "$s/bot-active" ]] ;;
      *) exit 1 ;;
    esac ;;
  volume) [[ "$3" == chat-bot-go-kakao_pgdata18 && -e "$s/postgres-volume" ]] ;;
  secret) cat >"$s/secret-$4" ;;
  exec)
    if [[ "$*" == *01-init-chatbot-roles.sh* ]]; then
      [[ ! -e "$s/bot-active" && ! -e "$s/pgbouncer-active" && -e "$s/postgres-active" ]] || exit 94
      touch "$s/roles-reconciled"
    fi
    if [[ "$*" == *chatbotgo-postgres-runtime-check.sh* ]]; then
      [[ -e "$s/pgbouncer-active" && ! -e "$s/bot-active" ]] || exit 94
      touch "$s/runtime-proof"
    fi
    if [[ "$2" == -i ]]; then cat >/dev/null; fi
    [[ -z "${FAKE_FAIL_EXEC:-}" || "$*" != *"$FAKE_FAIL_EXEC"* ]] ;;
  cp) [[ "$3" == *:* ]] || printf 'fixture binary\n' >"$3" ;;
  *) exit 95 ;;
esac
`

const chatbotgoFlowFakeJournalctl = `#!/usr/bin/env bash
printf 'journalctl %s\n' "$*" >>"$FAKE_STATE/events"
printf 'fixture journal\n'
`

const chatbotgoFlowFakeQuadlet = `#!/usr/bin/env bash
set -euo pipefail
printf 'quadlet %s\n' "$*" >>"$FAKE_STATE/events"
staging="${QUADLET_UNIT_DIRS%%:*}"
[[ "$1" == -dryrun && -f "$staging/chatbotgo-bot.container" && ! -L "$staging/chatbotgo-bot.container.d/10-runtime.conf" ]] || exit 2
if [[ -n "${FAKE_QUADLET_FAIL:-}" ]]; then
  echo "quadlet: fixture rejected the staged units" >&2
  exit 1
fi
`

const chatbotgoFlowFakeID = `#!/bin/sh
if [ "$#" -eq 1 ] && [ "$1" = -u ]; then echo 0; exit 0; fi
exec /usr/bin/id "$@"
`

const chatbotgoFlowFakeGo = `#!/bin/sh
printf 'fixture go build metadata\n'
`

const chatbotgoFlowBuildMetadataStub = `#!/usr/bin/env bash
configure_chatbotgo_build_metadata() {
  VERSION=1.2.3
  REVISION=cccccccccccccccccccccccccccccccccccccccc
  CREATED=2026-11-04T00:00:00Z
  export VERSION REVISION CREATED
}
chatbotgo_source_git() { :; }
require_matching_revision() { [[ "$2" == "$3" ]]; }
verify_go_build_metadata_entries() { :; }
verify_production_module_metadata() { :; }
`

type chatbotgoFlowFixture struct {
	fakeState  string
	stateFile  string
	quadletDir string
	commonEnv  string
	script     string
	root       string
	env        []string
}

func newChatbotgoFlowFixture(t *testing.T) *chatbotgoFlowFixture {
	t.Helper()

	root, err := filepath.EvalSymlinks(t.TempDir())
	if err != nil {
		t.Fatal(err)
	}

	secrets := filepath.Join(root, "stack-secrets")
	fake := writeChatbotgoFlowProgram(t, root, secrets)
	stateDir := filepath.Join(root, "var", "lib", "chat-bot-go-kakao")
	f := &chatbotgoFlowFixture{
		root:       root,
		script:     filepath.Join(root, "scripts", "chatbotgo-redeploy.sh"),
		fakeState:  filepath.Join(root, "fake-state"),
		stateFile:  filepath.Join(stateDir, "quadlet.env"),
		quadletDir: filepath.Join(root, "etc", "containers", "systemd", "chat-bot-go-kakao"),
		commonEnv:  filepath.Join(secrets, "common.env"),
	}

	writeChatbotgoFlowInputs(t, root, secrets)
	f.writeCommonEnv(t, "192.0.2.10")

	canaries := make([]string, 0, len(chatbotgoFlowSecrets))
	for _, secret := range chatbotgoFlowSecrets {
		canaries = append(canaries, secret)
	}

	writeChatbotgoFlowFile(t, filepath.Join(f.fakeState, "canaries"), strings.Join(canaries, "\n")+"\n", 0o600)

	f.env = []string{
		"PATH=" + fake + ":" + os.Getenv("PATH"),
		"HOME=" + root,
		"TMPDIR=" + filepath.Join(root, "tmp"),
		"CHATBOTGO_UID=" + strconv.Itoa(os.Getuid()),
		"CHATBOTGO_GID=" + strconv.Itoa(os.Getgid()),
		"CHATBOTGO_COMMON_ENV_FILE=" + f.commonEnv,
		"CHATBOTGO_QUADLET_DIR=" + f.quadletDir,
		"CHATBOTGO_STATE_DIR=" + stateDir,
		"CHATBOTGO_QUADLET_GENERATOR=" + filepath.Join(fake, "quadlet"),
		"FAKE_STATE=" + f.fakeState,
		"FAKE_STATE_FILE=" + f.stateFile,
		"FAKE_QUADLET_DIR=" + f.quadletDir,
		"FAKE_PLATFORM=linux/arm64",
		"FAKE_PG_ID=" + chatbotgoFlowPostgresImage,
		"FAKE_POOLER_ID=" + chatbotgoFlowPoolerImage,
	}

	return f
}

func writeChatbotgoFlowProgram(t *testing.T, root, secrets string) string {
	t.Helper()

	repo := repoRoot(t)

	for _, rel := range []string{
		"deploy", "scripts/chatbotgo-redeploy.sh", "scripts/db", "scripts/init-db",
		"scripts/lib/chatbotgo-image-candidate.sh", "scripts/lib/chatbotgo-quadlet.sh",
	} {
		writeChatbotgoFlowSymlink(t, filepath.Join(repo, rel), filepath.Join(root, rel))
	}

	writeChatbotgoFlowFile(t, filepath.Join(root, "scripts", "lib", "chatbotgo-runtime-env.sh"), strings.Join([]string{
		". " + shellQuote(filepath.Join(repo, "scripts", "lib", "chatbotgo-runtime-env.sh")),
		"CHATBOTGO_BOT_ENV_FILE=" + shellQuote(filepath.Join(secrets, "bot.env")),
		"CHATBOTGO_MIGRATOR_ENV_FILE=" + shellQuote(filepath.Join(secrets, "migrator.env")),
		"require_runtime_secret_files() { :; }",
	}, "\n")+"\n", 0o600)
	writeChatbotgoFlowFile(t, filepath.Join(root, "scripts", "lib", "chatbotgo-build-metadata.sh"), chatbotgoFlowBuildMetadataStub, 0o600)
	writeChatbotgoFlowFile(t, filepath.Join(root, "scripts", "lib", "chatbotgo-pgbouncer.sh"),
		". "+shellQuote(filepath.Join(repo, "scripts", "lib", "chatbotgo-pgbouncer.sh"))+
			"\nrequire_chatbotgo_pgbouncer_tls() { :; }\n", 0o600)

	fake := filepath.Join(root, "fake-bin")

	for name, content := range map[string]string{
		"podman": chatbotgoFlowFakePodman, "systemctl": chatbotgoFlowFakeSystemctl, "journalctl": chatbotgoFlowFakeJournalctl,
		"quadlet": chatbotgoFlowFakeQuadlet, "id": chatbotgoFlowFakeID, "go": chatbotgoFlowFakeGo,
	} {
		writeChatbotgoFlowFile(t, filepath.Join(fake, name), content, 0o700)
	}

	return fake
}

func writeChatbotgoFlowInputs(t *testing.T, root, secrets string) {
	t.Helper()

	writeChatbotgoFlowFile(t, filepath.Join(secrets, "bot.env"), strings.Join([]string{
		"DATABASE_URL=postgres://chatbot_runtime@chatbotgo-pgbouncer:6432/chatbot?sslmode=verify-full",
		"IRIS_BASE_URL=https://iris.example.test",
		"IRIS_BOT_TOKEN=" + chatbotgoFlowSecrets["IRIS_BOT_TOKEN"],
		"IRIS_WEBHOOK_TOKEN=" + chatbotgoFlowSecrets["IRIS_WEBHOOK_TOKEN"],
		"SERVER_PORT=31001",
		"VALKEY_USERNAME=chatbotgo",
		"VALKEY_PASSWORD_FILE=/run/chatbotgo/secrets/valkey-app-password",
		"VALKEY_TLS_CA_FILE=/run/chatbotgo/certs/iris-ca.pem",
		"VALKEY_SENTINEL_MASTER_SET=chatbotgo",
		"VALKEY_SENTINEL_ADDRS=100.100.1.3:26379,100.100.1.8:26379,100.100.1.5:26379",
		"VALKEY_SENTINEL_USERNAME=chatbotgo-discovery",
		"VALKEY_SENTINEL_PASSWORD_FILE=/run/chatbotgo/secrets/valkey-discovery-password",
	}, "\n")+"\n", 0o600)
	writeChatbotgoFlowFile(t, filepath.Join(secrets, "migrator.env"), "DATABASE_MIGRATION_URL="+chatbotgoFlowMigrationURL+"\n", 0o600)
	writeChatbotgoFlowFile(t, filepath.Join(root, "logs", "bot-chatbotgo.log"), "", 0o600)

	if err := os.MkdirAll(filepath.Join(root, "tmp"), 0o700); err != nil {
		t.Fatal(err)
	}
}

func (f *chatbotgoFlowFixture) writeCommonEnv(t *testing.T, bindIP string) {
	t.Helper()

	keys := []string{"POSTGRES_PASSWORD", "CHATBOT_DB_PASSWORD", "CHATBOT_DB_MIGRATOR_PASSWORD", "POSTGRES_EXPORTER_PASSWORD", "OPENAI_API_KEY"}
	lines := make([]string, 0, len(keys)+3)

	lines = append(lines, "TAILSCALE_BIND_IP="+bindIP, "IRIS_PEER_IPV4=192.0.2.20", "IMAGE_QUOTA_DAILY=10")

	for _, key := range keys {
		lines = append(lines, key+"="+chatbotgoFlowSecrets[key])
	}

	writeChatbotgoFlowFile(t, f.commonEnv, strings.Join(lines, "\n")+"\n", 0o600)
}

func writeChatbotgoFlowSymlink(t *testing.T, target, link string) {
	t.Helper()

	if err := os.MkdirAll(filepath.Dir(link), 0o700); err != nil {
		t.Fatal(err)
	}

	if err := os.Symlink(target, link); err != nil {
		t.Fatal(err)
	}
}

func writeChatbotgoFlowFile(t *testing.T, path, content string, mode os.FileMode) {
	t.Helper()

	if err := os.MkdirAll(filepath.Dir(path), 0o700); err != nil {
		t.Fatal(err)
	}

	if err := os.WriteFile(path, []byte(content), mode); err != nil {
		t.Fatal(err)
	}
}

func (f *chatbotgoFlowFixture) deploy(t *testing.T, env ...string) (string, error) {
	t.Helper()

	return f.deployWith(t, []string{chatbotgoFlowNoBuild}, env...)
}

func (f *chatbotgoFlowFixture) deployWith(t *testing.T, args []string, env ...string) (string, error) {
	t.Helper()

	if err := os.WriteFile(filepath.Join(f.fakeState, "events"), nil, 0o600); err != nil {
		t.Fatal(err)
	}

	cmd := exec.CommandContext(t.Context(), "bash", append([]string{f.script}, args...)...) //nolint:gosec // 테스트가 만든 fixture 경로만 실행한다.

	cmd.Dir = f.root
	cmd.Env = append(slices.Clone(f.env), env...)

	output, err := cmd.CombinedOutput()

	return string(output), err
}

func (f *chatbotgoFlowFixture) mustDeploy(t *testing.T, env ...string) []string {
	t.Helper()

	return f.mustDeployWith(t, []string{chatbotgoFlowNoBuild}, env...)
}

func (f *chatbotgoFlowFixture) mustDeployWith(t *testing.T, args []string, env ...string) []string {
	t.Helper()

	output, err := f.deployWith(t, args, env...)
	if err != nil {
		t.Fatalf("redeploy failed: %v\n%s\nevents:\n%s", err, output, strings.Join(f.events(t), "\n"))
	}

	f.assertNoSecretExposure(t, output)

	return f.events(t)
}

func (f *chatbotgoFlowFixture) events(t *testing.T) []string {
	t.Helper()

	return strings.Split(strings.TrimSpace(readTempTextFile(t, filepath.Join(f.fakeState, "events"))), "\n")
}

func (f *chatbotgoFlowFixture) stateValue(t *testing.T, key string) string {
	t.Helper()

	for line := range strings.SplitSeq(readTempTextFile(t, f.stateFile), "\n") {
		if value, ok := strings.CutPrefix(line, key+"="); ok {
			return value
		}
	}

	return ""
}

func (f *chatbotgoFlowFixture) exists(name string) bool {
	_, err := os.Stat(filepath.Join(f.fakeState, name))

	return err == nil
}

func (f *chatbotgoFlowFixture) copyDeploySources(t *testing.T) string {
	t.Helper()

	target := filepath.Join(f.root, "deploy")
	if err := os.Remove(target); err != nil {
		t.Fatal(err)
	}

	if output, err := exec.CommandContext(t.Context(), "cp", "-a", filepath.Join(repoRoot(t), "deploy"), target).CombinedOutput(); err != nil { //nolint:gosec // 저장소 deploy를 테스트 임시 디렉터리로만 복사한다.
		t.Fatalf("copy deploy sources: %v\n%s", err, output)
	}

	return filepath.Join(target, "quadlet", "chat-bot-go-kakao")
}

func (f *chatbotgoFlowFixture) assertNoSecretExposure(t *testing.T, output string) {
	t.Helper()

	events := strings.Join(f.events(t), "\n")

	for key, secret := range chatbotgoFlowSecrets {
		if strings.Contains(output, secret) || strings.Contains(events, secret) {
			t.Fatalf("%s reached helper output or command argv:\n%s\nevents:\n%s", key, output, events)
		}
	}

	if strings.Contains(events, "podman environment exposed a secret") {
		t.Fatalf("secret value was exported to podman's environment:\n%s", events)
	}
}

func assertChatbotgoFlowOrder(t *testing.T, events []string, want ...string) {
	t.Helper()

	next := 0

	for _, event := range events {
		if next < len(want) && event == want[next] {
			next++
		}
	}

	if next < len(want) {
		t.Fatalf("event %q missing or out of order:\n%s", want[next], strings.Join(events, "\n"))
	}
}

func countChatbotgoFlowEvents(events []string, prefix string) int {
	count := 0

	for _, event := range events {
		if strings.HasPrefix(event, prefix) {
			count++
		}
	}

	return count
}

func TestChatbotgoRedeployFlowPreflightsBeforeInfrastructureOnFreshHost(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	image := "sha256:" + chatbotgoFlowOldImage
	events := f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	assertChatbotgoFlowOrder(t, events,
		"quadlet -dryrun",
		"systemctl mask "+chatbotgoFlowBotService+" deployed=",
		"systemctl daemon-reload",
		"systemctl start chatbotgo-db-transport-preflight.service candidate="+image+" deployed="+image,
		"systemctl mask --now "+chatbotgoFlowBotService+" deployed="+image,
		"systemctl stop chatbotgo-pgbouncer.service",
		"podman secret create --replace chatbotgo-postgres-password -",
		"systemctl start chatbotgo-postgres.service",
		"podman exec chatbotgo-postgres /docker-entrypoint-initdb.d/01-init-chatbot-roles.sh",
		"systemctl start chatbotgo-pgbouncer.service",
		"podman exec chatbotgo-postgres /bin/sh /opt/chatbotgo-postgres/chatbotgo-postgres-runtime-check.sh",
		chatbotgoFlowMigrateStart+" candidate="+image+" deployed="+image,
		"systemctl unmask "+chatbotgoFlowBotService,
		"systemctl start "+chatbotgoFlowBotService+" image="+image,
	)

	if got := countChatbotgoFlowEvents(events, "systemctl start "+chatbotgoFlowBotService); got != 1 || f.exists("bot-masked") {
		t.Fatalf("bot started %d times (masked=%v), want once after migration and unmasked:\n%s", got, f.exists("bot-masked"), strings.Join(events, "\n"))
	}

	for _, spec := range []string{
		"chatbotgo-postgres-password:POSTGRES_PASSWORD", "chatbotgo-db-password:CHATBOT_DB_PASSWORD",
		"chatbotgo-db-migrator-password:CHATBOT_DB_MIGRATOR_PASSWORD", "chatbotgo-postgres-exporter-password:POSTGRES_EXPORTER_PASSWORD",
	} {
		name, key, _ := strings.Cut(spec, ":")
		if got := readTempTextFile(t, filepath.Join(f.fakeState, "secret-"+name)); got != chatbotgoFlowSecrets[key] {
			t.Fatalf("podman secret %s stdin = %q, want common.env %s", name, got, key)
		}
	}

	if got := readTempTextFile(t, filepath.Join(f.fakeState, "secret-chatbotgo-migration-url")); got != chatbotgoFlowMigrationURL {
		t.Fatalf("migration URL secret stdin = %q, want the validated migrator.env value", got)
	}
}

func TestChatbotgoRedeployFlowStopsWriterBeforeMigrationAndSwitchesImageLast(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	oldImage, newImage := "sha256:"+chatbotgoFlowOldImage, "sha256:"+chatbotgoFlowNewImage
	events := f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage)

	// 사전 검사와 migration은 후보 이미지로 돌고, bot 배포 이미지는 migration이 끝난 뒤에만 후보로 바뀐다.
	assertChatbotgoFlowOrder(t, events,
		"quadlet -dryrun",
		"podman secret create --replace chatbotgo-migration-url -",
		"systemctl daemon-reload",
		"systemctl start chatbotgo-db-transport-preflight.service candidate="+newImage+" deployed="+oldImage,
		"systemctl start chatbotgo-db-migrate-preflight.service candidate="+newImage+" deployed="+oldImage,
		"systemctl start chatbotgo-bot-preflight.service candidate="+newImage+" deployed="+oldImage,
		"systemctl mask --now "+chatbotgoFlowBotService+" deployed="+oldImage,
		"systemctl stop chatbotgo-pgbouncer.service",
		"systemctl start chatbotgo-postgres.service (already active)",
		"podman exec chatbotgo-postgres /docker-entrypoint-initdb.d/01-init-chatbot-roles.sh",
		"systemctl start chatbotgo-pgbouncer.service",
		"podman exec chatbotgo-postgres /bin/sh /opt/chatbotgo-postgres/chatbotgo-postgres-runtime-check.sh",
		chatbotgoFlowMigrateStart+" candidate="+newImage+" deployed="+oldImage,
		"systemctl unmask "+chatbotgoFlowBotService,
		"systemctl start "+chatbotgoFlowBotService+" image="+newImage,
	)

	if got := countChatbotgoFlowEvents(events, chatbotgoFlowMigrateStart); got != 1 {
		t.Fatalf("migration ran %d times, want exactly once:\n%s", got, strings.Join(events, "\n"))
	}

	if got := countChatbotgoFlowEvents(events, "systemctl start "+chatbotgoFlowBotService) +
		countChatbotgoFlowEvents(events, "systemctl restart "+chatbotgoFlowBotService); got != 1 {
		t.Fatalf("bot started %d times, want once after migration:\n%s", got, strings.Join(events, "\n"))
	}

	if f.stateValue(t, "CHATBOTGO_IMAGE") != newImage || f.exists("bot-masked") {
		t.Fatal("successful redeploy must leave the candidate deployed and the bot unmasked")
	}
}

func TestChatbotgoRedeployFlowRestartsPostgresOnlyWhenConfigDigestChanges(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	image := "FAKE_BOT_ID=" + chatbotgoFlowOldImage

	f.mustDeploy(t, image)

	if events := f.mustDeploy(t, image); !slices.Contains(events, "systemctl start chatbotgo-postgres.service (already active)") ||
		countChatbotgoFlowEvents(events, "systemctl restart") != 0 {
		t.Fatalf("unchanged configuration must keep postgres running:\n%s", strings.Join(events, "\n"))
	}

	// 바뀐 설정은 writer를 멈춘 뒤에만 postgres 재시작으로 반영한다.
	f.writeCommonEnv(t, "192.0.2.11")
	assertChatbotgoFlowOrder(t, f.mustDeploy(t, image),
		"systemctl mask --now "+chatbotgoFlowBotService+" deployed=sha256:"+chatbotgoFlowOldImage,
		"systemctl restart chatbotgo-postgres.service",
		chatbotgoFlowMigrateStart+" candidate=sha256:"+chatbotgoFlowOldImage+" deployed=sha256:"+chatbotgoFlowOldImage,
	)
}

func TestChatbotgoRedeployFlowKeepsBotStoppedAfterUnknownMigrationOutcome(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage, "FAKE_FAIL_UNIT=chatbotgo-db-migrate.service")
	events := f.events(t)

	if err == nil || !strings.Contains(output, "do not rerun blindly") {
		t.Fatalf("error = %v, want unknown migration outcome\n%s", err, output)
	}

	f.assertNoSecretExposure(t, output)

	if countChatbotgoFlowEvents(events, chatbotgoFlowMigrateStart) != 1 ||
		countChatbotgoFlowEvents(events, "systemctl unmask") != 0 ||
		countChatbotgoFlowEvents(events, "systemctl start "+chatbotgoFlowBotService) != 0 {
		t.Fatalf("unknown migration outcome must run migration once and leave the bot masked:\n%s", strings.Join(events, "\n"))
	}

	if !f.exists("bot-masked") || f.stateValue(t, "CHATBOTGO_IMAGE") != "sha256:"+chatbotgoFlowOldImage {
		t.Fatal("bot must stay masked with the previous deployed image after an unknown migration outcome")
	}

	// 운영자가 확인한 뒤의 다음 재배포는 mask된 bot unit을 생성 실패로 오인하지 않고 끝까지 진행해야 한다.
	events = f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage)

	assertChatbotgoFlowOrder(t, events,
		"systemctl daemon-reload",
		chatbotgoFlowMigrateStart+" candidate=sha256:"+chatbotgoFlowNewImage+" deployed=sha256:"+chatbotgoFlowOldImage,
		"systemctl unmask "+chatbotgoFlowBotService,
		"systemctl start "+chatbotgoFlowBotService+" image=sha256:"+chatbotgoFlowNewImage,
	)

	if f.exists("bot-masked") || f.stateValue(t, "CHATBOTGO_IMAGE") != "sha256:"+chatbotgoFlowNewImage {
		t.Fatal("recovery redeploy must unmask the bot and deploy the candidate")
	}
}

func TestChatbotgoRedeployFlowRestoresPreviousInstallWhenPreflightFails(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	marker := filepath.Join(f.quadletDir, "previous-install")
	writeChatbotgoFlowFile(t, marker, "", 0o600)

	stateBefore := readTempTextFile(t, f.stateFile)
	botEnv := filepath.Join(filepath.Dir(f.stateFile), "bot-interpolated.env")
	botEnvBefore := readTempTextFile(t, botEnv)

	_, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage, "FAKE_FAIL_UNIT=chatbotgo-bot-preflight.service", "IMAGE_QUOTA_DAILY=25")
	events := f.events(t)

	if err == nil || countChatbotgoFlowEvents(events, "systemctl mask") != 0 || countChatbotgoFlowEvents(events, chatbotgoFlowMigrateStart) != 0 ||
		!f.exists("bot-active") {
		t.Fatalf("preflight failure must fail without stopping the writer (err=%v):\n%s", err, strings.Join(events, "\n"))
	}

	if _, statErr := os.Stat(marker); statErr != nil {
		t.Fatalf("previous unit directory was not restored: %v", statErr)
	}

	if readTempTextFile(t, f.stateFile) != stateBefore || readTempTextFile(t, botEnv) != botEnvBefore {
		t.Fatal("Quadlet host state or bot env kept the rejected values after a failed preflight")
	}

	// Podman은 재시작마다 env 파일을 다시 읽는다. 사전 검사 중 실행 중 bot이 재시작해도 검증 전 값으로 뜨지 않게
	// bot이 읽는 파일은 그대로 두고, 사전 검사는 후보 파일로 바뀐 값을 검사해야 한다.
	if got := readTempTextFile(t, filepath.Join(f.fakeState, "live-env-at-preflight")); got != botEnvBefore {
		t.Fatalf("running bot's env file changed before the writer stopped:\n%s", got)
	}

	if !strings.Contains(readTempTextFile(t, filepath.Join(f.fakeState, "candidate-env-at-preflight")), "IMAGE_QUOTA_DAILY=25\n") {
		t.Fatal("preflight did not see the candidate bot env")
	}

	assertChatbotgoFlowOrder(t, events, "systemctl start chatbotgo-bot-preflight.service candidate=sha256:"+chatbotgoFlowNewImage+" deployed=sha256:"+chatbotgoFlowOldImage, "systemctl daemon-reload")

	// 복원한 이전본은 다음 성공 배포가 정리한다. 남으면 이후 실패가 오래된 설치본으로 되돌린다.
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage)

	leftovers, err := filepath.Glob(filepath.Join(filepath.Dir(f.stateFile), "*.previous"))
	if err != nil || len(leftovers) != 0 {
		t.Fatalf("successful redeploy left previous host files: %v (err=%v)", leftovers, err)
	}
}

func TestChatbotgoRedeployFlowStopsBeforeMigrationWhenRuntimeRoleCheckFails(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage, "FAKE_FAIL_EXEC=chatbotgo-postgres-runtime-check.sh")
	events := f.events(t)

	if err == nil || !strings.Contains(output, "runtime role check failed") {
		t.Fatalf("error = %v, want runtime role check failure\n%s", err, output)
	}

	assertChatbotgoFlowOrder(t, events,
		"podman exec chatbotgo-postgres /docker-entrypoint-initdb.d/01-init-chatbot-roles.sh",
		"systemctl start chatbotgo-pgbouncer.service",
		"podman exec chatbotgo-postgres /bin/sh /opt/chatbotgo-postgres/chatbotgo-postgres-runtime-check.sh",
	)

	if countChatbotgoFlowEvents(events, chatbotgoFlowMigrateStart) != 0 || countChatbotgoFlowEvents(events, "systemctl unmask") != 0 ||
		f.stateValue(t, "CHATBOTGO_IMAGE") != "sha256:"+chatbotgoFlowOldImage {
		t.Fatalf("runtime role check failure must stop before migration with the previous image deployed:\n%s", strings.Join(events, "\n"))
	}
}

func TestChatbotgoRedeployFlowInstallsNothingWhenDryRunFails(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	marker := filepath.Join(f.quadletDir, "previous-install")
	writeChatbotgoFlowFile(t, marker, "", 0o600)

	stateBefore := readTempTextFile(t, f.stateFile)
	botEnv := filepath.Join(filepath.Dir(f.stateFile), "bot-interpolated.env")
	botEnvBefore := readTempTextFile(t, botEnv)
	// 실행 중 bot이 다음 재시작 때 읽는 bot env 값을 바꾸는 입력이다.
	changedQuota := "IMAGE_QUOTA_DAILY=25"

	output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage, "FAKE_QUADLET_FAIL=1", changedQuota)
	events := f.events(t)

	if err == nil || !strings.Contains(output, "nothing was installed") {
		t.Fatalf("error = %v, want dry-run rejection\n%s", err, output)
	}

	if _, statErr := os.Stat(marker); statErr != nil {
		t.Fatalf("installed unit directory was replaced after a rejected dry-run: %v", statErr)
	}

	if readTempTextFile(t, f.stateFile) != stateBefore {
		t.Fatal("Quadlet host state changed after a rejected dry-run")
	}

	if readTempTextFile(t, botEnv) != botEnvBefore {
		t.Fatal("running bot's env file changed after a rejected dry-run")
	}

	if countChatbotgoFlowEvents(events, "systemctl") != 0 || countChatbotgoFlowEvents(events, "podman secret") != 0 {
		t.Fatalf("rejected dry-run must not touch systemd or podman secrets:\n%s", strings.Join(events, "\n"))
	}

	// 같은 입력이 통과하면 bot env가 실제로 바뀌어야 위 무변경 검사가 의미를 가진다.
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage, changedQuota)

	if !strings.Contains(readTempTextFile(t, botEnv), changedQuota+"\n") {
		t.Fatal("accepted redeploy did not render the changed bot env value")
	}
}
