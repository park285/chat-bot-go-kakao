package scripts

import (
	"os"
	"os/exec"
	"path/filepath"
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

// 설치 함수가 실제 Quadlet 생성기로 원본을 검증하고, 생성된 podman 인수에서 자격 분리가 유지되는지 확인한다.
func TestChatbotgoQuadletInstallSeparatesCredentials(t *testing.T) {
	execStart := installChatbotgoQuadletFixture(t)

	assertGeneratedArgs(t, execStart, "chatbotgo-bot.service", []string{
		"--env-file /etc/stack-secrets/chatbotgo/bot.env",
		"--env-file /var/lib/chat-bot-go-kakao/bot-interpolated.env",
		"--user ${CHATBOTGO_UID}:${CHATBOTGO_GID}",
	}, []string{"/etc/stack-secrets/chatbotgo/migrator", "common.env", "chatbotgo-migration-url"})

	// 사전 검사는 bot과 같은 설정을 쓰되 포트를 게시하지 않고, writer 정지 전에 렌더한 후보 env를 읽는다.
	for _, unit := range []string{"chatbotgo-bot-preflight.service", "chatbotgo-db-transport-preflight.service"} {
		assertGeneratedArgs(t, execStart, unit, []string{
			"--env-file /etc/stack-secrets/chatbotgo/bot.env",
			"--env-file /var/lib/chat-bot-go-kakao/bot-interpolated.env.candidate",
		},
			[]string{"/etc/stack-secrets/chatbotgo/migrator", "common.env", "chatbotgo-migration-url", "--publish"})
	}

	assertGeneratedArgs(t, execStart, "chatbotgo-db-migrate.service", []string{
		"--env-file /etc/stack-secrets/chatbotgo/migrator.env",
		"--secret chatbotgo-migration-url,type=env,target=DATABASE_MIGRATION_URL",
	}, []string{"/etc/stack-secrets/chatbotgo/secrets", "bot.env", "common.env", "chatbotgo-db-password"})

	// postgres는 비밀번호를 podman secret으로만 받는다.
	assertGeneratedArgs(t, execStart, "chatbotgo-postgres.service",
		[]string{"--secret chatbotgo-postgres-password,type=env,target=POSTGRES_PASSWORD"}, []string{"--env-file"})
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
		"install_chatbotgo_quadlet_units\n"+
		"QUADLET_UNIT_DIRS="+shellQuote(etc)+" "+quadletGenerator+" -dryrun 2>/dev/null\n")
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
				"LOG_LEVEL=\n", "CHAT_PROVIDER=vertex\n", "CHAT_MODEL=gemini-4-argon\n",
				"HEALTHCHECK_SERVER_NAME=chatbotgo.kapu.ts.net\n",
			},
		},
		{
			name:   "shell value wins and dedicated provider keys",
			common: "IMAGE_QUOTA_DAILY=10\nCHAT_MODEL=leftover-model\nCHATBOTGO_CHAT_PROVIDER=openai\n",
			shell:  "IMAGE_QUOTA_DAILY=25 ",
			want:   []string{"IMAGE_QUOTA_DAILY=25\n", "CHAT_PROVIDER=openai\n", "CHAT_MODEL=gemini-4-argon\n"},
		},
		{
			// compose처럼 셸에서 빈 값으로 둔 변수도 common.env보다 우선한다(inline 키를 비우고 _FILE로 전환하는 경우).
			name:   "empty shell value wins",
			common: "IMAGE_QUOTA_DAILY=10\nOPENAI_API_KEY=secret-canary\n",
			shell:  "OPENAI_API_KEY= OPENAI_API_KEY_FILE=/run/chatbotgo/secrets/openai ",
			want:   []string{"OPENAI_API_KEY=\n", "OPENAI_API_KEY_FILE=/run/chatbotgo/secrets/openai\n"},
		},
		{name: "required quota", common: "LOG_LEVEL=debug\n", wantError: "IMAGE_QUOTA_DAILY must be set"},
		// compose는 큰따옴표 안의 escape를 해석하지만 이 경로는 따옴표만 벗긴다. 다른 값이 되므로 거부한다.
		{name: "escape in double quotes", common: "IMAGE_QUOTA_DAILY=10\nOPENAI_API_KEY=\"secret-canary\\\\x\"\n", wantError: "backslash escape"},
		{name: "interpolation", common: "IMAGE_QUOTA_DAILY=10\nOPENAI_API_KEY=${OTHER}secret-canary\n", wantError: "interpolation or an inline comment"},
		{name: "inline comment", common: "IMAGE_QUOTA_DAILY=10\nOPENAI_API_KEY=secret-canary # draw\n", wantError: "interpolation or an inline comment"},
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

func TestChatbotgoPodmanEnvFileCompatibility(t *testing.T) {
	for _, tc := range []struct {
		content   string
		wantError bool
	}{
		{content: "# comment\nDATABASE_URL=postgres://chatbotgo@postgres:5432/chatbot?sslmode=verify-full\nEMPTY=\n"},
		{content: "OPENAI_API_KEY=\"secret-canary\"\n", wantError: true},
		{content: "OPENAI_API_KEY=secret-canary # chat credential\n", wantError: true},
		{content: "OPENAI_API_KEY=${FIXTURE}secret-canary\n", wantError: true},
		{content: "export OPENAI_API_KEY=secret-canary\n", wantError: true},
		{content: "OPENAI_API_KEY=secret-canary\r\n", wantError: true},
		{content: "DATABASE_URL=postgres://chatbotgo@host.docker.internal:5432/chatbot\n", wantError: true},
	} {
		path := filepath.Join(t.TempDir(), "bot.env")
		if err := os.WriteFile(path, []byte(tc.content), 0o600); err != nil {
			t.Fatal(err)
		}

		output, err := runChatbotgoDeployLibsOutput(t, "require_podman_env_file_compatible "+shellQuote(path)+"\n")
		if (err != nil) != tc.wantError || strings.Contains(output, "secret-canary") {
			t.Fatalf("content %q: err = %v, wantError = %v, output = %s", tc.content, err, tc.wantError, output)
		}
	}
}

const chatbotgoFakePodman = `
fixture_pg='aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa'
fixture_bot='cccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccccc'
fixture_running="$fixture_pg"
podman() {
  case "$1 ${2:-}" in
    "container exists") [[ -n "${FIXTURE_CONTAINER:-}" ]] ;;
    "volume exists") [[ -n "${FIXTURE_VOLUME:-}" ]] ;;
    "inspect --format") printf '%s\n' "$fixture_running" ;;
    "image inspect")
      case "$4|$5" in
        '{{.Id}}|localhost/chat-bot-go-kakao-chatbotgo-bot:local') printf '%s\n' "$fixture_bot" ;;
        '{{.Id}}|localhost/iris-stack-postgres:'*) printf '%s\n' "$fixture_pg" ;;
        '{{.Id}}|'*) return 125 ;;
        '{{.Os}}/{{.Architecture}}|'*) printf '%s\n' "${FIXTURE_PLATFORM:-linux/arm64}" ;;
        *org.opencontainers.image.revision*) printf '%s\n' "${FIXTURE_REVISION:-58fc86436df42957524cc21e5aa7cab9336e86a1}" ;;
        *io.hololive.gosu.toolchain*) printf '%s\n' go1.27.3 ;;
        *org.opencontainers.image.source*) printf '%s\n' https://github.com/park285/hololive-bot ;;
        *) return 98 ;;
      esac ;;
    *) return 99 ;;
  esac
}
verify_container_image_provenance() { :; }
CHATBOTGO_TARGET_PLATFORM=linux/arm64
CHATBOTGO_IMAGE_REF=localhost/chat-bot-go-kakao-chatbotgo-bot:local
`

func TestChatbotgoImageBindingAndPostgresTransitionGuard(t *testing.T) {
	for _, tc := range []struct {
		name      string
		script    string
		wantError string
	}{
		{name: "candidate bound with prefix", script: "resolve_and_bind_chatbotgo_candidate_image\n[[ $CHATBOTGO_CANDIDATE_IMAGE_ID == sha256:$fixture_bot ]]\n"},
		{name: "candidate wrong platform", script: "FIXTURE_PLATFORM=linux/amd64\nresolve_and_bind_chatbotgo_candidate_image\n", wantError: "does not match target linux/arm64"},
		{name: "reviewed postgres bound", script: "bind_verified_postgres_candidate\n[[ $POSTGRES_IMAGE_ID == sha256:$fixture_pg ]]\n"},
		{name: "postgres mutable override", script: "POSTGRES_IMAGE=postgres:18.6-alpine\nbind_verified_postgres_candidate\n", wantError: "reviewed local build or one name@sha256 digest"},
		{name: "postgres provenance", script: "FIXTURE_REVISION=other\nbind_verified_postgres_candidate\n", wantError: "provenance mismatch"},
		{name: "postgres wrong platform", script: "FIXTURE_PLATFORM=linux/amd64\nbind_verified_postgres_candidate\n", wantError: "does not match target linux/arm64"},
		{name: "fresh host", script: "POSTGRES_IMAGE_ID=sha256:$fixture_bot\nguard_postgres_image_transition\n"},
		{name: "same running image", script: "FIXTURE_CONTAINER=1\nPOSTGRES_IMAGE_ID=sha256:$fixture_pg\nguard_postgres_image_transition\n"},
		{name: "different running image", script: "FIXTURE_CONTAINER=1\nPOSTGRES_IMAGE_ID=sha256:$fixture_bot\nguard_postgres_image_transition\n", wantError: "image transition pending"},
		{name: "approved swap", script: "FIXTURE_CONTAINER=1\nALLOW_PG_IMAGE_SWAP=1\nPOSTGRES_IMAGE_ID=sha256:$fixture_bot\nguard_postgres_image_transition\n"},
		{name: "volume without container", script: "FIXTURE_VOLUME=1\nPOSTGRES_IMAGE_ID=sha256:$fixture_pg\nguard_postgres_image_transition\n", wantError: "absent-container-with-chat-bot-go-kakao_pgdata18"},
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

	for _, value := range []string{"CHATBOTGO_ROOT=/opt/with space", "CHATBOTGO_ROOT=$HOME", "POSTGRES_IMAGE="} {
		if output, err := runChatbotgoDeployLibsOutput(t, prefix+"write_chatbotgo_state_file "+shellQuote(value)+"\n"); err == nil {
			t.Fatalf("unsafe state %q was accepted: %s", value, output)
		}
	}
}
