package scripts

import (
	"os"
	"os/exec"
	"path/filepath"
	"slices"
	"strings"
	"testing"

	"github.com/stretchr/testify/require"
)

const chatbotgoFlowInfraOnly = "--infra-only"

func (f *chatbotgoFlowFixture) installedCommand(t *testing.T, script string, args ...string) {
	t.Helper()

	cmd := exec.CommandContext(t.Context(), "bash", append([]string{"-euc", script, "fixture"}, args...)...) //nolint:gosec // 격리된 fixture의 고정 명령이다.

	cmd.Dir = f.root

	if out, err := cmd.CombinedOutput(); err != nil {
		t.Fatalf("installed fixture: %v\n%s", err, out)
	}
}

func newChatbotgoInstalledFixture(t *testing.T) *chatbotgoFlowFixture {
	t.Helper()

	f := newChatbotgoFlowFixture(t)
	candidate := t.TempDir()
	f.installFixturePredecessor(t, candidate)
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)
	f.publishFixtureCandidate(t, candidate)
	f.installFixtureRuntime(t)
	f.installFixtureTools(t)

	f.script = filepath.Join(candidate, "scripts", "chatbotgo-redeploy.sh")
	f.env = append(f.env, "FAKE_INSTALLED_ROOT="+f.root, "FAKE_PROFILE="+filepath.Join(filepath.Dir(f.commonEnv), "worker-profile", "stack-worker-profile.json"),
		"FAKE_INCUMBENT_ID="+chatbotgoFlowOldImage, "FAKE_BOT_ID="+chatbotgoFlowNewImage)

	return f
}

func (f *chatbotgoFlowFixture) installFixturePredecessor(t *testing.T, candidate string) {
	t.Helper()

	repo := repoRoot(t)
	secrets := filepath.Dir(f.commonEnv)
	unitDir := f.copyDeploySources(t)

	if err := os.Remove(filepath.Join(f.root, "scripts", "init-db")); err != nil {
		t.Fatal(err)
	}

	f.installedCommand(t, `set -o pipefail
git -C "$1" -c tar.umask=0022 archive v12.1.0 deploy/quadlet deploy/postgres scripts/init-db | tar -x
git init -q
printf '*\n' >.git/info/exclude
printf '12.1.0\n' >VERSION
`, repo)

	units, err := filepath.Glob(filepath.Join(unitDir, "*.container"))
	if err != nil || len(units) == 0 {
		t.Fatalf("installed Quadlet inputs: %v", err)
	}

	hostPaths := strings.NewReplacer("/etc/stack-secrets/chatbotgo", secrets, "/var/lib/chat-bot-go-kakao", filepath.Dir(f.stateFile))

	for _, path := range units {
		writeChatbotgoFlowFile(t, path, hostPaths.Replace(readTempTextFile(t, path)), 0o644)
	}

	for _, conf := range []string{"chatbotgo-runtime.conf", "chatbotgo-migrator.conf"} {
		path := filepath.Join(unitDir, conf)
		writeChatbotgoFlowFile(t, path, strings.ReplaceAll(readTempTextFile(t, path), "/etc/stack-secrets/chatbotgo", secrets), 0o644)
	}

	f.installedCommand(t, `git add -f VERSION deploy/quadlet deploy/postgres scripts/init-db
git -c user.name=fixture -c user.email=fixture@example.invalid commit -qm incumbent
git switch -q --detach HEAD
git clone -q --no-local . "$1"
printf '*\n' >"$1/.git/info/exclude"
cd "$1"
printf '13.0.1\n' >VERSION
cp "$2/go.mod" go.mod
git add -f go.mod
sed "s|/etc/stack-secrets/chatbotgo|$3|g" "$2/deploy/quadlet/chat-bot-go-kakao/chatbotgo-migrator.conf" >deploy/quadlet/chat-bot-go-kakao/chatbotgo-migrator.conf
cp "$2/scripts/init-db/01-init-chatbot-roles.sh" scripts/init-db/
cp "$2/scripts/chatbotgo-redeploy.sh" scripts/chatbotgo-redeploy.sh`, candidate, repo, secrets)
}

func (f *chatbotgoFlowFixture) publishFixtureCandidate(t *testing.T, candidate string) {
	t.Helper()

	secrets := filepath.Dir(f.commonEnv)
	repo := repoRoot(t)
	lib := filepath.Join(f.root, "scripts", "lib")

	for _, name := range []string{"chatbotgo-installed-app.sh", "chatbotgo-installed-writer.sh"} {
		writeChatbotgoFlowSymlink(t, filepath.Join(repo, "scripts/lib", name), filepath.Join(lib, name))
	}

	writeChatbotgoFlowFile(t, filepath.Join(lib, "chatbotgo-build-metadata.sh"), ". "+shellQuote(filepath.Join(repo, "scripts/lib/chatbotgo-build-metadata.sh"))+
		"\nverify_go_build_metadata_entries() { :; }\nverify_production_module_metadata() { :; }\n", 0o600)

	f.installedCommand(t, `printf '\nCHATBOTGO_HOST_CERTS_DIR=%q\nCHATBOTGO_METRICS_AUTH_TOKEN_FILE_DEFAULT=%q\n' "$1/certs" "$1/certs/metrics-auth-token" >>scripts/lib/chatbotgo-runtime-env.sh`, secrets)
	f.installedCommand(t, `cp -RL scripts/lib "$1/scripts/lib"
cd "$1"
git add -f scripts/lib scripts/chatbotgo-redeploy.sh
git -c core.hooksPath=/dev/null -c commit.gpgsign=false -c user.name=fixture -c user.email=fixture@example.invalid commit -qam candidate
git -c tag.gpgsign=false -c user.name=fixture -c user.email=fixture@example.invalid tag -am candidate r13.0.1
git switch -q --detach HEAD
chmod -R go-w .
`, candidate)
	f.installedCommand(t, `git config core.fsmonitor "$1"`, filepath.Join(f.root, "forbidden-old-fsmonitor"))
	writeChatbotgoFlowFile(t, filepath.Join(f.root, "forbidden-old-fsmonitor"), "#!/bin/sh\n: >"+shellQuote(filepath.Join(f.fakeState, "old-git-executed"))+"\nexit 1\n", 0o700)
}

func (f *chatbotgoFlowFixture) installFixtureRuntime(t *testing.T) {
	t.Helper()

	secrets := filepath.Dir(f.commonEnv)
	profile := filepath.Join(secrets, "worker-profile", "stack-worker-profile.json")
	writeChatbotgoFlowFile(t, profile, "{}\n", 0o600)

	for _, name := range []string{"certs/iris-ca.pem", "certs/metrics-auth-token", "vertex/adc.json", "secrets/test", "migrator/test"} {
		writeChatbotgoFlowFile(t, filepath.Join(secrets, name), "fixture\n", 0o600)
	}

	mounts := []string{
		"/docker-entrypoint-initdb.d|" + f.root + "/scripts/init-db",
		"/opt/chatbotgo-postgres|" + f.root + "/deploy/postgres",
		"/etc/postgresql/pg_hba.conf|" + f.root + "/deploy/postgres/pg_hba.conf",
		"/run/chatbotgo/certs/iris-ca.pem|" + secrets + "/certs/iris-ca.pem",
		"/run/chatbotgo/certs|" + secrets + "/certs",
		"/run/chatbotgo/secrets|" + secrets + "/secrets",
		"/run/chatbotgo/vertex/adc.json|" + secrets + "/vertex/adc.json",
		"/app/logs|" + f.root + "/logs", "/run/chatbotgo/worker-profile|" + filepath.Dir(profile),
	}
	writeChatbotgoFlowFile(t, filepath.Join(f.fakeState, "mounts"), strings.Join(mounts, "\n")+"\n", 0o600)
}

func (f *chatbotgoFlowFixture) installFixtureTools(t *testing.T) {
	t.Helper()

	git, err := exec.LookPath("git")
	if err != nil {
		t.Fatal(err)
	}

	bin := filepath.Join(f.root, "fake-bin")
	writeChatbotgoFlowFile(t, filepath.Join(bin, "git"), "#!/usr/bin/env bash\nroot="+shellQuote(f.root)+`
for arg do
  case "$arg" in "$root"|--git-dir="$root/.git"|--work-tree="$root") touch "$root/fake-state/old-git-executed"; exit 95 ;; esac
done
exec `+shellQuote(git)+` "$@"
`, 0o700)
	writeChatbotgoFlowFile(t, filepath.Join(bin, "stat"), `#!/usr/bin/env bash
set -eu
target="${*: -1}"
if [[ $target == /proc/123/root/* ]]; then
  source=$(awk -F'|' -v t="${target#/proc/123/root}" '$1==t {print $2}' "$FAKE_STATE/mounts")
  exec /usr/bin/stat -Lc '%d:%i' "$source"
fi
exec /usr/bin/stat "$@"
`, 0o700)
	f.installedCommand(t, `mkdir -p "$1/loaded" "$1/manager-config/systemd/system" "$1/manager-run"
parent=$(dirname "$2")
for unit in chatbotgo-{postgres,bot,bot-preflight,db-transport-preflight,db-runtime-check,db-migrate,db-migrate-preflight}; do
  dir="$parent/$unit.container.d"
  install -d -m 0755 "$dir"
  printf '[Container]\nSecurityLabelLevel=s0:c902,c903\n' >"$dir/50-mcs-level.conf"
  chmod 0644 "$dir/50-mcs-level.conf"
done
QUADLET_UNIT_DIRS="$parent" "$3" -no-kmsg-log "$1/loaded"`, f.fakeState, f.quadletDir, quadletGenerator)
	writeChatbotgoFlowFile(t, filepath.Join(bin, "quadlet"), "#!/bin/sh\nexec "+shellQuote(quadletGenerator)+" \"$@\"\n", 0o700)
	writeChatbotgoFlowFile(t, filepath.Join(bin, "getenforce"), "#!/bin/sh\necho Enforcing\n", 0o700)
	writeChatbotgoFlowFile(t, filepath.Join(bin, "systemd-path"), `#!/bin/sh
case "$1" in system-configuration) echo "$FAKE_STATE/manager-config" ;; system-runtime) echo "$FAKE_STATE/manager-run" ;; *) exit 1 ;; esac
`, 0o700)
	writeChatbotgoFlowFile(t, filepath.Join(bin, "nsenter"), `#!/bin/sh
test "$*" = '--net=/proc/123/ns/net -- ip -o link show type veth' || exit 1
echo '2: eth0@if36: <UP> mtu 1500'
`, 0o700)
	writeChatbotgoFlowFile(t, filepath.Join(bin, "ip"), `#!/bin/sh
case "$*" in
  '-o link show dev pm-cbgk type bridge') echo '18: pm-cbgk: <UP> mtu 1500' ;;
  '-o -4 addr show dev pm-cbgk') echo '18: pm-cbgk inet 172.24.0.1/16 scope global' ;;
  '-o link show master pm-cbgk type veth')
    if test -e "$FAKE_STATE/network-drift" && test "${FAKE_NETWORK_DRIFT:-}" = kernel; then exit 0; fi
    echo '36: probe@if2: <UP> master pm-cbgk' ;;
  *) exit 1 ;;
esac
`, 0o700)
	writeChatbotgoFlowFile(t, filepath.Join(bin, "curl"), `#!/usr/bin/env bash
set -eu
if [[ $* == *'%{http_code}'* ]]; then printf 401; exit; fi
read -r header
[[ $header == 'Authorization: Bearer fixture' ]]
hash=$(sha256sum <"$FAKE_PROFILE")
printf 'iris_stack_worker_profile_info{profile_hash="%s"} 1\niris_stack_worker_profile_file_match{service="bot"} 1\niris_stack_worker_running_workers{worker="fixture"} 1\n' "${hash%% *}"
`, 0o700)
}

type installedFlowCase struct {
	name, input string
	stopped     bool
	accepted    bool
	unknown     bool
}

func TestChatbotgoInstalledAppImportsLegacyState(t *testing.T) {
	t.Parallel()

	for _, outcome := range []string{"ok", "failed", "unknown", "missing-receipt"} {
		t.Run(outcome, func(t *testing.T) {
			t.Parallel()

			f := newChatbotgoInstalledFixture(t)
			if err := os.Remove(filepath.Join(f.fakeState, "cutover-receipt")); err != nil {
				t.Fatal(err)
			}

			args := []string{chatbotgoFlowNoBuild, chatbotgoFlowInstalledAppOnly, "--source-run-id=" + chatbotgoSourceRunID}
			out, err := f.deployWith(t, args, "FAKE_IMPORT_RESULT="+outcome)
			f.assertNoSecretExposure(t, out)

			events := f.events(t)
			assertChatbotgoFlowOrder(t, events, "head pre", "systemctl mask --now "+chatbotgoFlowBotService+" deployed=sha256:"+chatbotgoFlowOldImage,
				"head post", "apply held schema", "head post", "import --source-run-id="+chatbotgoSourceRunID)
			requireChatbotgoSourceRecordedBeforeImport(t, events, true)

			if outcome == "ok" {
				if err != nil || !f.exists("bot-active") || f.exists("bot-masked") {
					t.Fatalf("이관 후 기동 실패: %v\n%s", err, out)
				}

				return
			}

			if err == nil || !f.exists("bot-masked") || f.exists("bot-active") || countChatbotgoFlowEvents(events, "systemctl unmask") != 0 {
				t.Fatalf("미확정 이관 뒤 writer 차단 유실: %v\n%s", err, out)
			}

			if _, retryErr := f.deployWith(t, args); retryErr == nil || countChatbotgoFlowEvents(f.events(t), "podman run") != 0 {
				t.Fatal("미확정 이관을 자동 재시도함")
			}
		})
	}
}

func TestChatbotgoInstalledApp(t *testing.T) {
	t.Parallel()

	for _, tc := range []installedFlowCase{
		{"legacy", "FAKE_LINEAGE=legacy", true, true, false},
		{"baseline", "FAKE_LINEAGE=baseline", true, true, false},
		{"invalid_head", "FAKE_REFUSE_HEAD=pre", false, false, false},
		{"bridge_replaced", "FAKE_NETWORK_DRIFT=id", false, false, false},
		{"wrong_bridge_interface", "FAKE_NETWORK_DRIFT=interface", false, false, false},
		{"peer_moved", "FAKE_NETWORK_DRIFT=attachment", false, false, false},
		{"veth_reparented", "FAKE_NETWORK_DRIFT=kernel", false, false, false},
		{"post_stop_head_changed", "FAKE_REFUSE_HEAD=post", true, false, false},
		{"post_stop_receipt_changed", "FAKE_CHANGED_RECEIPT=1", true, false, false},
		{"readiness_failure", "FAKE_REJECT_READY=1", true, false, true},
		{"start_receipt_missing", "FAKE_START_RECEIPT=missing", true, false, true},
		{"foreign_start", "FAKE_START_RECEIPT=foreign", true, false, true},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			f := newChatbotgoInstalledFixture(t)
			args := []string{chatbotgoFlowNoBuild, chatbotgoFlowInstalledAppOnly}
			stage := filepath.Join(filepath.Dir(f.stateFile), "bot-interpolated.env.candidate")
			writeChatbotgoFlowFile(t, stage, "unrelated staged inputs\n", 0o600)

			stagedImage := "sha256:" + strings.Repeat("7", 64)
			oldState := readTempTextFile(t, f.stateFile)
			writeChatbotgoFlowFile(t, f.stateFile, strings.Replace(oldState, "CHATBOTGO_CANDIDATE_IMAGE=sha256:"+chatbotgoFlowOldImage,
				"CHATBOTGO_CANDIDATE_IMAGE="+stagedImage, 1), 0o600)

			incumbent := readTempTextFile(t, f.stateFile)
			output, err := f.deployWith(t, args, tc.input)
			f.assertNoSecretExposure(t, output)

			events := f.events(t)

			tc.assertHead(t, f, events, output, err)
			tc.assertEffects(t, f, events)
			tc.assertRecovery(t, f, events, incumbent)

			if f.stateValue(t, "CHATBOTGO_CANDIDATE_IMAGE") != stagedImage || readTempTextFile(t, stage) != "unrelated staged inputs\n" {
				t.Fatal("installed flow changed an unrelated stage")
			}

			if output, err = f.deployWith(t, args, tc.input); err == nil || countChatbotgoFlowEvents(f.events(t), "podman run") != 0 ||
				countChatbotgoFlowEvents(f.events(t), "systemctl mask") != 0 {
				t.Fatalf("repeated attempt performed a side effect: %v\n%s", err, output)
			}
		})
	}
}

func (tc installedFlowCase) assertHead(t *testing.T, f *chatbotgoFlowFixture, events []string, output string, err error) {
	t.Helper()

	if (err == nil) != tc.accepted || countChatbotgoFlowEvents(events, "head pre") != 1 ||
		(countChatbotgoFlowEvents(events, "head post") == 1) != tc.stopped {
		receipts, globErr := filepath.Glob(filepath.Join(filepath.Dir(f.stateFile), "installed-app-*", "stages"))
		if globErr == nil && len(receipts) == 1 {
			t.Logf("installed attempt stages:\n%s", readTempTextFile(t, receipts[0]))
		}

		t.Fatalf("installed flow failed its head/stop contract: %v\n%s\n%s", err, output, strings.Join(events, "\n"))
	}

	if tc.input == "FAKE_REFUSE_HEAD=pre" && !strings.Contains(output, "pre-stop-head-database-idle-transaction-default-exit-1") {
		t.Fatal("database contract refusal lost its redacted reason")
	}
}

func (tc installedFlowCase) assertEffects(t *testing.T, f *chatbotgoFlowFixture, events []string) {
	t.Helper()

	if f.exists("old-git-executed") {
		t.Fatal("installed verification invoked Git in the untrusted protected checkout")
	}

	for _, prefix := range []string{
		"podman secret create", "systemctl stop chatbotgo-pgbouncer", "systemctl start chatbotgo-postgres",
		"systemctl restart", chatbotgoFlowMigrateStart,
	} {
		if countChatbotgoFlowEvents(events, prefix) != 0 {
			t.Fatalf("installed flow reached prohibited effect %s", prefix)
		}
	}

	reloads := 0

	if tc.stopped {
		reloads++

		assertChatbotgoFlowOrder(t, events, "head pre", "systemctl mask --now "+chatbotgoFlowBotService+" deployed=sha256:"+chatbotgoFlowOldImage, "head post")
	}

	if tc.accepted {
		reloads++
	}

	if got := countChatbotgoFlowEvents(events, "systemctl daemon-reload"); got != reloads {
		t.Fatalf("writer policy reloads = %d, want %d", got, reloads)
	}

	held := tc.stopped && !tc.accepted && !tc.unknown
	if f.exists("bot-active") == held || f.exists("bot-masked") != held || f.stateValue(t, "CHATBOTGO_ROOT") != f.root {
		t.Fatal("installed flow lost the writer hold or protected root")
	}
}

func (tc installedFlowCase) assertRecovery(t *testing.T, f *chatbotgoFlowFixture, events []string, incumbent string) {
	t.Helper()

	attempts, err := filepath.Glob(filepath.Join(filepath.Dir(f.stateFile), "installed-app-*"))
	if err != nil || len(attempts) != 1 || readTempTextFile(t, filepath.Join(attempts[0], "incumbent.env")) != incumbent {
		t.Fatalf("missing incumbent recovery point: %v", attempts)
	}

	if tc.unknown {
		stages := readTempTextFile(t, filepath.Join(attempts[0], "stages"))
		if countChatbotgoFlowEvents(events, "systemctl mask --now") != 1 ||
			!strings.Contains(stages, "outcome_unknown") || !strings.Contains(stages, "failed-at-") {
			t.Fatalf("unsettled start lost its failure or stopped a writer: %s", stages)
		}
	}
}

func TestChatbotgoInstalledAppRejectsExternalCandidateGitConfig(t *testing.T) {
	t.Parallel()

	f := newChatbotgoInstalledFixture(t)
	config := filepath.Join(filepath.Dir(filepath.Dir(f.script)), ".git", "config")
	writeChatbotgoFlowFile(t, config, readTempTextFile(t, config)+"\n[include]\n\tpath = "+filepath.Join(f.root, ".git", "config")+"\n", 0o600)

	output, err := f.deployWith(t, []string{chatbotgoFlowNoBuild, chatbotgoFlowInstalledAppOnly})
	if err == nil || !strings.Contains(output, "without external Git configuration") || !f.exists("bot-active") ||
		countChatbotgoFlowEvents(f.events(t), "podman") != 0 || f.exists("old-git-executed") {
		t.Fatalf("external candidate Git configuration was not rejected before activation: %v", err)
	}
}

func TestChatbotgoRedeployFlowInfraOnlyOnFreshHostKeepsBotMasked(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	events := f.mustDeployWith(t, []string{chatbotgoFlowNoBuild, chatbotgoFlowInfraOnly}, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	assertChatbotgoFlowOrder(t, events,
		"systemctl mask "+chatbotgoFlowBotService+" deployed=",
		"systemctl daemon-reload",
		"systemctl start chatbotgo-postgres.service",
	)

	if !f.exists("bot-masked") || countChatbotgoFlowEvents(events, "systemctl unmask") != 0 ||
		countChatbotgoFlowEvents(events, "systemctl start "+chatbotgoFlowBotService) != 0 {
		t.Fatalf("--infra-only on a fresh host must leave the bot masked and not started:\n%s", strings.Join(events, "\n"))
	}

	f.mustDeployWith(t, []string{chatbotgoFlowNoBuild, chatbotgoFlowInfraOnly}, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	image := "sha256:" + chatbotgoFlowOldImage

	events = f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	assertChatbotgoFlowOrder(t, events,
		chatbotgoFlowMigrateStart+" candidate="+image+" deployed="+image,
		"systemctl unmask "+chatbotgoFlowBotService,
		"systemctl start "+chatbotgoFlowBotService+" image="+image,
	)

	if f.exists("bot-masked") {
		t.Fatal("first full redeploy after --infra-only must unmask the bot")
	}
}

func TestChatbotgoRedeployFlowAppOnlyRefusesPostgresUnitChange(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	appOnly := []string{chatbotgoFlowNoBuild, "--app-only"}

	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	events := f.mustDeployWith(t, appOnly, "FAKE_BOT_ID="+chatbotgoFlowNewImage)
	if countChatbotgoFlowEvents(events, chatbotgoFlowMigrateStart) != 0 || countChatbotgoFlowEvents(events, "systemctl restart") != 0 ||
		!slices.Contains(events, "systemctl start "+chatbotgoFlowBotService+" image=sha256:"+chatbotgoFlowNewImage) {
		t.Fatalf("app-only with unchanged PostgreSQL configuration must replace only the bot:\n%s", strings.Join(events, "\n"))
	}

	if got := f.stateValue(t, "CHATBOTGO_POSTGRES_CONFIG_DIGEST"); got != strings.TrimSpace(readTempTextFile(t, filepath.Join(f.fakeState, "postgres-label"))) {
		t.Fatalf("app-only wrote PostgreSQL config digest %q that differs from the running postgres label", got)
	}

	unitDir := f.copyDeploySources(t)
	postgresUnit := filepath.Join(unitDir, "chatbotgo-postgres.container")
	writeChatbotgoFlowFile(t, postgresUnit, readTempTextFile(t, postgresUnit)+"# fixture: changed postgres unit\n", 0o600)

	output, err := f.deployWith(t, appOnly, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	events = f.events(t)

	if err == nil || !strings.Contains(output, "app-only cannot change the PostgreSQL configuration") {
		t.Fatalf("error = %v, want app-only refusal of a PostgreSQL unit change\n%s", err, output)
	}

	if countChatbotgoFlowEvents(events, "systemctl") != 0 || countChatbotgoFlowEvents(events, "quadlet") != 0 {
		t.Fatalf("refused app-only must not install units or touch systemd:\n%s", strings.Join(events, "\n"))
	}
}

func TestChatbotgoRedeployFlowInfraOnlyRefusesHostWithDeployedBot(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	output, err := f.deployWith(t, []string{chatbotgoFlowNoBuild, chatbotgoFlowInfraOnly}, "FAKE_BOT_ID="+chatbotgoFlowNewImage)
	events := f.events(t)

	if err == nil || !strings.Contains(output, "--infra-only is only for a host without a deployed bot") {
		t.Fatalf("error = %v, want --infra-only refusal\n%s", err, output)
	}

	if countChatbotgoFlowEvents(events, "quadlet -dryrun") != 0 || countChatbotgoFlowEvents(events, "systemctl") != 0 {
		t.Fatalf("refused --infra-only must not touch units or systemd:\n%s", strings.Join(events, "\n"))
	}
}

func TestChatbotgoRedeployFlowRefusesStateWithoutDeployedBotImage(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		name      string
		imageLine string
	}{
		{name: "missing key"},
		{name: "empty value", imageLine: "CHATBOTGO_IMAGE="},
		{name: "blank value", imageLine: "CHATBOTGO_IMAGE= "},
		{name: "quoted value", imageLine: `CHATBOTGO_IMAGE="` + chatbotgoFlowOldImage + `"`},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			f := newChatbotgoFlowFixture(t)
			f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

			var kept []string

			for line := range strings.SplitSeq(strings.TrimRight(readTempTextFile(t, f.stateFile), "\n"), "\n") {
				if !strings.HasPrefix(line, "CHATBOTGO_IMAGE=") {
					kept = append(kept, line)
				}
			}

			if tc.imageLine != "" {
				kept = append(kept, tc.imageLine)
			}

			writeChatbotgoFlowFile(t, f.stateFile, strings.Join(kept, "\n")+"\n", 0o600)

			output, err := f.deployWith(t, []string{chatbotgoFlowNoBuild, chatbotgoFlowInfraOnly}, "FAKE_BOT_ID="+chatbotgoFlowNewImage)
			events := f.events(t)

			if err == nil || !strings.Contains(output, "CHATBOTGO_IMAGE is unreadable") {
				t.Fatalf("error = %v, want refusal for a state without the deployed bot image\n%s", err, output)
			}

			if countChatbotgoFlowEvents(events, "quadlet -dryrun") != 0 || countChatbotgoFlowEvents(events, "systemctl") != 0 {
				t.Fatalf("refused redeploy must not touch units or systemd:\n%s", strings.Join(events, "\n"))
			}
		})
	}
}

func TestChatbotgoRedeployFlowRefusesRoleResetWhileRuntimeSessionsRemain(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage, "FAKE_RUNTIME_SESSIONS=1")
	events := f.events(t)

	if err == nil || !strings.Contains(output, "chatbot_runtime sessions remain after the writer stop") ||
		slices.ContainsFunc(events, func(event string) bool { return strings.Contains(event, "01-init-chatbot-roles.sh") }) ||
		countChatbotgoFlowEvents(events, chatbotgoFlowMigrateStart) != 0 || f.exists("bot-active") || !f.exists("bot-masked") {
		t.Fatalf("role reset continued with runtime sessions: err=%v\n%s\n%s", err, output, strings.Join(events, "\n"))
	}
}

func TestChatbotgoRedeployFlowRequiresHostMCSPolicyBeforeInstall(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	if err := os.RemoveAll(f.mcsPolicyDir("chatbotgo-db-runtime-check")); err != nil {
		t.Fatal(err)
	}

	stateBefore := readTempTextFile(t, f.stateFile)
	output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage)

	if err == nil || !strings.Contains(output, "chatbotgo-db-runtime-check has no host MCS policy") {
		t.Fatalf("redeploy without the host MCS policy = %v\n%s", err, output)
	}

	if events := f.events(t); slices.ContainsFunc(events, func(event string) bool {
		return strings.HasPrefix(event, "quadlet ") || strings.HasPrefix(event, "systemctl mask")
	}) || readTempTextFile(t, f.stateFile) != stateBefore || !f.exists("bot-active") {
		t.Fatalf("missing MCS policy must refuse before installing units or stopping the writer:\n%s", strings.Join(events, "\n"))
	}
}

func TestChatbotgoRedeployFlowFreshPreflightFailureDoesNotStartInfrastructure(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage, "FAKE_FAIL_UNIT=chatbotgo-db-transport-preflight.service")

	if err == nil || f.exists("postgres-active") || f.exists("roles-reconciled") || f.exists("bot-active") {
		t.Fatalf("failed first-install transport preflight changed infrastructure: err=%v\n%s", err, output)
	}
}

func TestChatbotgoRedeployFlowRuntimeCheckFailureKeepsWriterStoppedAndRecoveryInputs(t *testing.T) {
	t.Parallel()

	for name, failure := range map[string]string{
		"postgres role check":   "FAKE_FAIL_EXEC=chatbotgo-postgres-runtime-check.sh",
		"bot environment check": "FAKE_FAIL_UNIT=chatbotgo-db-runtime-check.service",
	} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			f := newChatbotgoFlowFixture(t)
			f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

			stateBefore := readTempTextFile(t, f.stateFile)
			output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage, failure)

			if err == nil || !f.exists("bot-masked") || f.exists("bot-active") ||
				countChatbotgoFlowEvents(f.events(t), chatbotgoFlowMigrateStart) != 0 {
				t.Fatalf("failed runtime check continued deployment: err=%v\n%s", err, output)
			}

			if readTempTextFile(t, f.stateFile+".rollback") != stateBefore {
				t.Fatal("writer-stopped failure lost the previous image recovery point")
			}
		})
	}
}

func TestChatbotgoRedeployFlowRejectsRuntimePoolBudgetBeforeSideEffects(t *testing.T) {
	t.Parallel()

	for _, mode := range []string{"--app-only", chatbotgoFlowInstalledAppOnly} {
		t.Run(mode, func(t *testing.T) {
			t.Parallel()

			var f *chatbotgoFlowFixture

			if mode == chatbotgoFlowInstalledAppOnly {
				f = newChatbotgoInstalledFixture(t)
			} else {
				f = newChatbotgoFlowFixture(t)
				f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)
			}

			stateBefore := readTempTextFile(t, f.stateFile)
			botEnv := filepath.Join(f.root, "stack-secrets", "bot.env")
			writeChatbotgoFlowFile(t, botEnv, readTempTextFile(t, botEnv)+"DATABASE_MAX_OPEN_CONNS=26\n", 0o600)

			output, err := f.deployWith(t, []string{chatbotgoFlowNoBuild, mode}, "FAKE_BOT_ID="+chatbotgoFlowNewImage)
			events := f.events(t)

			if err == nil || !strings.Contains(output, "exhaust the ordinary PostgreSQL connection budget") ||
				countChatbotgoFlowEvents(events, "systemctl") != 0 || countChatbotgoFlowEvents(events, "podman secret") != 0 ||
				!f.exists("bot-active") || readTempTextFile(t, f.stateFile) != stateBefore {
				t.Fatalf("over-budget runtime pools reached the installation: err=%v\n%s\n%s", err, output, strings.Join(events, "\n"))
			}
		})
	}
}

func TestChatbotgoRedeployFlowRetiresRunningPoolerBeforeCredentialReset(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)
	writeChatbotgoFlowFile(t, filepath.Join(f.fakeState, "pgbouncer-active"), "", 0o600)

	stateBefore := readTempTextFile(t, f.stateFile)
	output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage)

	if err == nil || !strings.Contains(output, "systemctl mask --now chatbotgo-bot.service before switching bot.env") ||
		countChatbotgoFlowEvents(f.events(t), "systemctl mask") != 0 || !f.exists("bot-active") ||
		!f.exists("pgbouncer-active") || readTempTextFile(t, f.stateFile) != stateBefore {
		t.Fatalf("pooler-era bot kept running into the direct cutover: err=%v\n%s", err, output)
	}

	require.NoError(t, os.Remove(filepath.Join(f.fakeState, "bot-active")))

	output, err = f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage)
	if err == nil || !strings.Contains(output, "systemctl mask --now chatbotgo-bot.service before switching bot.env") ||
		countChatbotgoFlowEvents(f.events(t), "systemctl mask") != 0 || readTempTextFile(t, f.stateFile) != stateBefore {
		t.Fatalf("a stopped but unmasked pooler-era bot could restart on reboot into the direct cutover: err=%v\n%s", err, output)
	}

	writeChatbotgoFlowFile(t, filepath.Join(f.fakeState, "bot-masked"), "", 0o600)

	output, err = f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage, "FAKE_BOT_EXISTS_STATUS=125")
	if err == nil || !strings.Contains(output, "cannot confirm chatbotgo-bot absence") ||
		countChatbotgoFlowEvents(f.events(t), "systemctl mask") != 0 || readTempTextFile(t, f.stateFile) != stateBefore {
		t.Fatalf("an unconfirmed pooler-era bot container passed into the direct cutover: err=%v\n%s", err, output)
	}

	oldImage, newImage := "sha256:"+chatbotgoFlowOldImage, "sha256:"+chatbotgoFlowNewImage
	events := f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage)

	assertChatbotgoFlowOrder(t, events,
		"systemctl mask --now "+chatbotgoFlowBotService+" deployed="+oldImage,
		"systemctl stop chatbotgo-pgbouncer.service",
		"podman exec chatbotgo-postgres /docker-entrypoint-initdb.d/01-init-chatbot-roles.sh",
		"podman exec chatbotgo-postgres /bin/sh /opt/chatbotgo-postgres/chatbotgo-postgres-runtime-check.sh",
		"systemctl start "+chatbotgoFlowBotService+" image="+newImage,
	)

	if f.exists("pgbouncer-active") {
		t.Fatal("redeploy left the retired pooler running")
	}
}

func TestChatbotgoRedeployFlowUnconfirmedPoolerStopDoesNotResetCredentials(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		name string
		env  string
	}{
		{name: "still_running", env: "FAKE_KEEP_POOLER=1"},
		{name: "presence_unknown", env: "FAKE_POOLER_STOP_LOOKUP_ERROR=1"},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			f := newChatbotgoFlowFixture(t)
			f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)
			writeChatbotgoFlowFile(t, filepath.Join(f.fakeState, "pgbouncer-active"), "", 0o600)
			require.NoError(t, os.Remove(filepath.Join(f.fakeState, "bot-active")))
			writeChatbotgoFlowFile(t, filepath.Join(f.fakeState, "bot-masked"), "", 0o600)

			output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage, tc.env)
			f.assertNoSecretExposure(t, output)

			if err == nil || !f.exists("bot-masked") || f.exists("bot-active") ||
				countChatbotgoFlowEvents(f.events(t), "podman exec chatbotgo-postgres") != 0 {
				t.Fatalf("unconfirmed pooler stop reset credentials or restarted writer: err=%v\n%s", err, output)
			}
		})
	}
}

func TestChatbotgoRedeployFlowRefusesPoolerEraWriterThatIsNotHeld(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		name   string
		pooler string
		masked bool
		env    []string
	}{
		{name: "runtime mask", pooler: "running", masked: true, env: []string{"FAKE_UNIT_FILE_STATE=masked-runtime"}},
		{name: "remaining bot container", pooler: "running", masked: true, env: []string{"FAKE_BOT_EXISTS_STATUS=0"}},
		{name: "installed but stopped pooler", pooler: "installed"},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			f := newChatbotgoFlowFixture(t)
			f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

			if tc.pooler == "running" {
				writeChatbotgoFlowFile(t, filepath.Join(f.fakeState, "pgbouncer-active"), "", 0o600)
			} else {
				writeChatbotgoFlowFile(t, filepath.Join(f.quadletDir, "chatbotgo-pgbouncer.container"), "[Container]\nImage=localhost/pooler:1\n", 0o600)
			}

			if tc.masked {
				require.NoError(t, os.Remove(filepath.Join(f.fakeState, "bot-active")))
				writeChatbotgoFlowFile(t, filepath.Join(f.fakeState, "bot-masked"), "", 0o600)
			}

			stateBefore := readTempTextFile(t, f.stateFile)
			output, err := f.deploy(t, append([]string{"FAKE_BOT_ID=" + chatbotgoFlowNewImage}, tc.env...)...)

			if err == nil || !strings.Contains(output, "systemctl mask --now chatbotgo-bot.service before switching bot.env") ||
				countChatbotgoFlowEvents(f.events(t), "systemctl mask") != 0 || readTempTextFile(t, f.stateFile) != stateBefore {
				t.Fatalf("a pooler-era writer that can return passed into the direct cutover: err=%v\n%s", err, output)
			}
		})
	}
}

func TestChatbotgoRedeployFlowOperatorMaskKeepsCurrentInstallAsRollback(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	f.mustDeploy(t, "FAKE_BOT_ID="+strings.Repeat("a", 64))
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	current := readTempTextFile(t, f.stateFile)

	require.NoError(t, os.Remove(filepath.Join(f.fakeState, "bot-active")))
	writeChatbotgoFlowFile(t, filepath.Join(f.fakeState, "bot-masked"), "", 0o600)

	for attempt := range 2 {
		output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage, "FAKE_FAIL_UNIT="+chatbotgoFlowBotService)
		if err == nil || !f.exists("bot-masked") || f.exists("bot-active") {
			t.Fatalf("attempt %d: failed activation did not hold the writer: err=%v\n%s", attempt, err, output)
		}

		if got := readTempTextFile(t, f.stateFile+".rollback"); got != current {
			t.Fatalf("attempt %d: rollback state belongs to another generation:\n%s\nwant the install that ran before the operator mask:\n%s", attempt, got, current)
		}
	}
}
