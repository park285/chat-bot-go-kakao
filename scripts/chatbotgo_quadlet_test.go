package scripts

import (
	"maps"
	"os"
	"os/exec"
	"path/filepath"
	"slices"
	"strings"
	"testing"
)

const quadletGenerator = "/usr/libexec/podman/quadlet"

func runChatbotgoDeployLibsOutput(t *testing.T, script string) (string, error) {
	t.Helper()

	root := repoRoot(t)
	prefix := "set -euo pipefail\nROOT_DIR=" + shellQuote(root) + "\n"

	for _, lib := range []string{"chatbotgo-runtime-env.sh", "chatbotgo-image-candidate.sh", "chatbotgo-quadlet.sh"} {
		prefix += "source " + shellQuote(filepath.Join(root, "scripts", "lib", lib)) + "\n"
	}

	cmd := exec.CommandContext(t.Context(), "bash", "-c", prefix+script) //nolint:gosec // 테스트 fixture 경로와 고정 script만 사용합니다.
	output, err := cmd.CombinedOutput()

	return string(output), err
}

func TestChatbotgoQuadletInstallSeparatesCredentials(t *testing.T) {
	execStart := installChatbotgoQuadletFixture(t)

	if got := slices.Sorted(maps.Keys(execStart)); !slices.Equal(got, []string{"chatbotgo-bot-preflight.service", "chatbotgo-bot.service", "chatbotgo-network.service"}) {
		t.Fatalf("generated services = %v, want only the bot, its preflight and the network", got)
	}

	for _, unit := range []string{"bot", "bot-preflight"} {
		assertGeneratedArgs(t, execStart, "chatbotgo-"+unit+".service", []string{"--security-opt label=level:s0:c902,c903 "}, nil)
	}

	assertGeneratedArgs(t, execStart, "chatbotgo-bot.service", []string{
		"--env-file /etc/stack-secrets/chatbotgo/bot.env",
		"--env-file /var/lib/chat-bot-go-kakao/bot-interpolated.env",
		"--user ${CHATBOTGO_UID}:${CHATBOTGO_GID}",
	}, []string{"/etc/stack-secrets/chatbotgo/migrator", "common.env", "PGAPPNAME"})

	assertGeneratedArgs(t, execStart, "chatbotgo-bot-preflight.service", []string{
		"--env-file /etc/stack-secrets/chatbotgo/bot.env",
		"--env-file /var/lib/chat-bot-go-kakao/bot-interpolated.env.candidate",
	}, []string{"/etc/stack-secrets/chatbotgo/migrator", "common.env", "--publish"})
}

func installChatbotgoQuadletFixture(t *testing.T) map[string]string {
	t.Helper()

	if _, err := os.Stat(quadletGenerator); err != nil {
		t.Fatalf("Podman Quadlet generator required: %v", err)
	}

	etc := filepath.Join(t.TempDir(), "etc", "containers", "systemd")
	target := filepath.Join(etc, "chat-bot-go-kakao")

	if err := os.MkdirAll(target, 0o700); err != nil {
		t.Fatal(err)
	}

	stale := filepath.Join(target, "chatbotgo-valkey.container")
	if err := os.WriteFile(stale, []byte("[Container]\nImage=localhost/removed:1\n"), 0o600); err != nil {
		t.Fatal(err)
	}

	output, err := runChatbotgoDeployLibsOutput(t, "CHATBOTGO_QUADLET_DIR="+shellQuote(target)+"\n"+
		"attempt="+shellQuote(t.TempDir())+"\n"+`
install_chatbotgo_quadlet_units
for unit in chatbotgo-{bot,bot-preflight}; do
  dir="${CHATBOTGO_QUADLET_DIR%/*}/$unit.container.d"
  install -d -m 0755 "$dir"
  printf '[Container]\nSecurityLabelLevel=s0:c902,c903\n' | install -m 0644 /dev/stdin "$dir/50-mcs-level.conf"
done
mkdir "$attempt/live"
QUADLET_UNIT_DIRS="${CHATBOTGO_QUADLET_DIR%/*}" "$CHATBOTGO_QUADLET_GENERATOR" -no-kmsg-log "$attempt/live"
for unit in "$attempt/live/"*.service; do
  printf -- '---%s---\n' "${unit##*/}"
  grep '^ExecStart=' "$unit"
done
`)
	if err != nil {
		t.Fatalf("install/dry-run failed: %v\n%s", err, output)
	}

	if _, statErr := os.Stat(stale); !os.IsNotExist(statErr) {
		t.Fatalf("stale unit survived reinstall: %v", statErr)
	}

	return generatedExecStarts(output)
}

func assertGeneratedArgs(t *testing.T, execStart map[string]string, unit string, want, forbidden []string) {
	t.Helper()

	args, ok := execStart[unit]
	if !ok {
		t.Fatalf("generator output is missing %s", unit)
	}

	for _, fragment := range want {
		if !strings.Contains(args, fragment) {
			t.Errorf("%s is missing %q", unit, fragment)
		}
	}

	for _, fragment := range forbidden {
		if strings.Contains(args, fragment) {
			t.Errorf("%s must not reference %q", unit, fragment)
		}
	}
}

func generatedExecStarts(output string) map[string]string {
	result := map[string]string{}
	unit := ""

	for line := range strings.SplitSeq(output, "\n") {
		if name, ok := strings.CutPrefix(line, "---"); ok {
			unit = strings.TrimSuffix(name, "---")

			continue
		}

		if args, ok := strings.CutPrefix(line, "ExecStart="); ok && unit != "" {
			result[unit] = args
		}
	}

	return result
}

func TestChatbotgoQuadletInstallKeepsPreviousUnitsWhenDryRunFails(t *testing.T) {
	etc := filepath.Join(t.TempDir(), "systemd")
	target := filepath.Join(etc, "chat-bot-go-kakao")

	if err := os.MkdirAll(target, 0o700); err != nil {
		t.Fatal(err)
	}

	previous := filepath.Join(target, "chatbotgo-bot.container")
	if err := os.WriteFile(previous, []byte("previous"), 0o600); err != nil {
		t.Fatal(err)
	}

	output, err := runChatbotgoDeployLibsOutput(t, "CHATBOTGO_QUADLET_DIR="+shellQuote(target)+
		"\nCHATBOTGO_QUADLET_GENERATOR=false\ninstall_chatbotgo_quadlet_units\n")
	if err == nil || !strings.Contains(output, "nothing was installed") {
		t.Fatalf("rejected dry-run must fail without installing: err=%v output=%s", err, output)
	}

	if got := readTempTextFile(t, previous); got != "previous" {
		t.Fatalf("previous unit was replaced after a rejected dry-run: %q", got)
	}
}

func TestChatbotgoBotInterpolatedEnvMatchesComposeSemantics(t *testing.T) {
	for _, tc := range []struct {
		name      string
		common    string
		shell     string
		want      []string
		wantError string
	}{
		{
			name:   "defaults, quote removal and empty override",
			common: "IMAGE_QUOTA_DAILY=\"10\"\nOPENAI_API_KEY='secret-canary'\nPOSTGRES_PASSWORD=superuser-canary\n",
			want: []string{
				"IMAGE_QUOTA_DAILY=10\n", "OPENAI_API_KEY=secret-canary\n", "LOG_MAX_SIZE_MB=5\n",
				"LOG_LEVEL=\n", "CHAT_PROVIDER=vertex\n", "CHAT_MODEL=gemini-4-neon\n",
				"HEALTHCHECK_SERVER_NAME=chatbotgo.kapu.ts.net\n",
			},
		},
		{
			name:   "shell value wins and dedicated provider keys",
			common: "IMAGE_QUOTA_DAILY=10\nCHAT_MODEL=leftover-model\nCHATBOTGO_CHAT_PROVIDER=openai\n",
			shell:  "IMAGE_QUOTA_DAILY=25 ",
			want:   []string{"IMAGE_QUOTA_DAILY=25\n", "CHAT_PROVIDER=openai\n", "CHAT_MODEL=gemini-4-neon\n"},
		},
		{
			name:   "empty shell value wins",
			common: "IMAGE_QUOTA_DAILY=10\nOPENAI_API_KEY=secret-canary\n",
			shell:  "OPENAI_API_KEY= OPENAI_API_KEY_FILE=/run/chatbotgo/secrets/openai ",
			want:   []string{"OPENAI_API_KEY=\n", "OPENAI_API_KEY_FILE=/run/chatbotgo/secrets/openai\n"},
		},
		{name: "required quota", common: "LOG_LEVEL=debug\n", wantError: "IMAGE_QUOTA_DAILY must be set"},
	} {
		t.Run(tc.name, func(t *testing.T) {
			dir := t.TempDir()
			common := filepath.Join(dir, "common.env")

			if err := os.WriteFile(common, []byte(tc.common), 0o600); err != nil {
				t.Fatal(err)
			}

			out := filepath.Join(dir, "state", "bot-interpolated.env")
			output, err := runChatbotgoDeployLibsOutput(t, "CHATBOTGO_COMMON_ENV_FILE="+shellQuote(common)+"\n"+
				tc.shell+"render_chatbotgo_bot_interpolated_env\nwrite_chatbotgo_bot_interpolated_env "+shellQuote(out)+"\n")

			if strings.Contains(output, "secret-canary") || strings.Contains(output, "superuser-canary") {
				t.Fatalf("render output exposed an env value: %s", output)
			}

			if tc.wantError != "" {
				if err == nil || !strings.Contains(output, tc.wantError) {
					t.Fatalf("error = %v, want %q, output = %s", err, tc.wantError, output)
				}

				return
			}

			if err != nil {
				t.Fatalf("render failed: %v\n%s", err, output)
			}

			assertRenderedBotEnv(t, out, tc.want)
		})
	}
}

func assertRenderedBotEnv(t *testing.T, out string, want []string) {
	t.Helper()

	rendered := readTempTextFile(t, out)

	for _, line := range want {
		if !strings.Contains(rendered, line) {
			t.Errorf("rendered env is missing %q", line)
		}
	}

	if strings.Contains(rendered, "POSTGRES_PASSWORD") {
		t.Error("superuser password leaked into the bot env")
	}

	if info, err := os.Stat(out); err != nil || info.Mode().Perm() != 0o600 {
		t.Fatalf("rendered env mode = %v, err = %v; want 0600", info, err)
	}
}

const chatbotgoFakePodman = `
fixture_bot='cccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccc'
fixture_running='085329dbeb20e68f3eb57a46c47b3b38f9bf912163897e64d1a6dd6fab9c31d0'
podman() {
  case "$1 ${2:-}" in
    "inspect --format") printf '%s\n' "$fixture_running" ;;
    "image inspect")
      case "$4|$5" in
        '{{.Id}}|localhost/chat-bot-go-kakao-chatbotgo-bot:local') printf '%s\n' "$fixture_bot" ;;
        '{{.Id}}|'*) return 125 ;;
        '{{.Os}}/{{.Architecture}}|'*) printf '%s\n' "${FIXTURE_PLATFORM:-linux/arm64}" ;;
        *) return 98 ;;
      esac ;;
    *) return 99 ;;
  esac
}
verify_container_image_provenance() { :; }
CHATBOTGO_TARGET_PLATFORM=linux/arm64
CHATBOTGO_IMAGE_REF=localhost/chat-bot-go-kakao-chatbotgo-bot:local
`

func TestChatbotgoImageBinding(t *testing.T) {
	for _, tc := range []struct {
		name      string
		script    string
		wantError string
	}{
		{name: "candidate bound with prefix", script: "resolve_and_bind_chatbotgo_candidate_image\n[[ $CHATBOTGO_CANDIDATE_IMAGE_ID == sha256:$fixture_bot ]]\n"},
		{name: "candidate wrong platform", script: "FIXTURE_PLATFORM=linux/amd64\nresolve_and_bind_chatbotgo_candidate_image\n", wantError: "does not match target linux/arm64"},
		{name: "running bot image check", script: "fixture_running=$fixture_bot\nCHATBOTGO_CANDIDATE_IMAGE_ID=sha256:$fixture_bot\nverify_running_chatbotgo_candidate_image chatbotgo-bot\n"},
		{name: "running bot other image", script: "CHATBOTGO_CANDIDATE_IMAGE_ID=sha256:$fixture_bot\nverify_running_chatbotgo_candidate_image chatbotgo-bot\n", wantError: "differs from the bound candidate"},
	} {
		t.Run(tc.name, func(t *testing.T) {
			output, err := runChatbotgoDeployLibsOutput(t, chatbotgoFakePodman+tc.script)
			if tc.wantError == "" {
				if err != nil {
					t.Fatalf("unexpected failure: %v\n%s", err, output)
				}

				return
			}

			if err == nil || !strings.Contains(output, tc.wantError) {
				t.Fatalf("error = %v, want %q, output = %s", err, tc.wantError, output)
			}
		})
	}
}

func TestChatbotgoQuadletStateFileRejectsUnsafeValues(t *testing.T) {
	stateDir := filepath.Join(t.TempDir(), "state")
	prefix := "CHATBOTGO_STATE_DIR=" + shellQuote(stateDir) + "\nCHATBOTGO_STATE_FILE=\"$CHATBOTGO_STATE_DIR/quadlet.env\"\n"

	if output, err := runChatbotgoDeployLibsOutput(t, prefix+"write_chatbotgo_state_file CHATBOTGO_UID=1000 TAILSCALE_BIND_IP=192.0.2.10\n"); err != nil {
		t.Fatalf("valid state was rejected: %v\n%s", err, output)
	}

	if info, err := os.Stat(filepath.Join(stateDir, "quadlet.env")); err != nil || info.Mode().Perm() != 0o600 {
		t.Fatalf("state file mode = %v, err = %v; want 0600", info, err)
	}

	for _, value := range []string{"CHATBOTGO_ROOT=/opt/with space", "CHATBOTGO_ROOT=$HOME", "CHATBOTGO_IMAGE="} {
		if output, err := runChatbotgoDeployLibsOutput(t, prefix+"write_chatbotgo_state_file "+shellQuote(value)+"\n"); err == nil {
			t.Fatalf("unsafe state %q was accepted: %s", value, output)
		}
	}
}

func TestChatbotgoWriterStopDistinguishesContainerPresence(t *testing.T) {
	for _, tc := range []struct {
		name      string
		script    string
		wantError bool
	}{
		{name: "absent", script: "podman() { return 1; }"},
		{name: "lookup failure", script: "podman() { return 125; }", wantError: true},
		{name: "stopped", script: "podman() { if [[ $1 == container ]]; then return 0; fi; printf exited; }"},
		{name: "running", script: "podman() { if [[ $1 == container ]]; then return 0; fi; printf running; }", wantError: true},
	} {
		t.Run(tc.name, func(t *testing.T) {
			output, err := runChatbotgoDeployLibsOutput(t, "systemctl() { :; }\n"+tc.script+"\nstop_chatbotgo_writer\n")
			if (err != nil) != tc.wantError {
				t.Fatalf("writer stop error = %v, want error = %v: %s", err, tc.wantError, output)
			}
		})
	}
}

func TestChatbotgoQuadletKeepsRecoveryGeneration(t *testing.T) {
	t.Parallel()

	state := t.TempDir()

	for path, contents := range map[string]string{
		"quadlet.env": "GENERATION=second\n",
		"bot.env":     "IMAGE_QUOTA_DAILY=12\n",
	} {
		target := filepath.Join(state, path)
		if err := os.MkdirAll(filepath.Dir(target), 0o700); err != nil {
			t.Fatal(err)
		}

		if err := os.WriteFile(target, []byte(contents), 0o600); err != nil {
			t.Fatal(err)
		}
	}

	script := "CHATBOTGO_STATE_DIR=" + shellQuote(state) + `
CHATBOTGO_STATE_FILE="$CHATBOTGO_STATE_DIR/quadlet.env"
CHATBOTGO_BOT_INTERPOLATED_ENV_FILE="$CHATBOTGO_STATE_DIR/bot.env"
CHATBOTGO_QUADLET_DIR="$CHATBOTGO_STATE_DIR/systemd/chat-bot-go-kakao"
keep_previous_chatbotgo_host_files
printf 'GENERATION=third\n' >"$CHATBOTGO_STATE_FILE"
preserve_previous_chatbotgo_install
`
	if output, err := runChatbotgoDeployLibsOutput(t, script); err != nil {
		t.Fatalf("retain recovery inputs: %v\n%s", err, output)
	}

	for path, want := range map[string]string{
		"quadlet.env.rollback": "GENERATION=second\n",
		"bot.env.rollback":     "IMAGE_QUOTA_DAILY=12\n",
	} {
		if got := readTempTextFile(t, filepath.Join(state, path)); got != want {
			t.Fatalf("recovery input %s belongs to another generation: got %q want %q", path, got, want)
		}
	}
}
