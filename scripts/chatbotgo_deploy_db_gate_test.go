package scripts

import (
	"os"
	"path/filepath"
	"strings"
	"testing"
)

func TestChatbotgoRedeployGuardsStoppedOrRemovedPostgres(t *testing.T) {
	binDir := t.TempDir()
	dockerPath := filepath.Join(binDir, "docker")
	dockerStub := `#!/usr/bin/env bash
set -euo pipefail
if [[ " $* " == *" volume ls "* && " $* " == *"com.docker.compose.volume=pgdata18"* ]]; then
  printf '%s\n' chat-bot-go-kakao_pgdata18
fi
`

	if err := os.WriteFile(dockerPath, []byte(dockerStub), 0o700); err != nil { //nolint:gosec // 실행해야 하는 임시 docker fixture입니다.
		t.Fatalf("WriteFile docker stub error = %v", err)
	}

	script := "PATH=" + shellQuote(binDir) + ":\"$PATH\"; " +
		`infra_compose() { if [[ "$1" == config ]]; then printf '%s\n' 'postgres:18.6-alpine'; fi; }; ` +
		"guard_postgres_image_transition"

	output, err := runChatbotgoRuntimeEnvLibOutput(t, script)
	if err == nil {
		t.Fatalf("guard_postgres_image_transition succeeded with active pgdata18 and no container, output:\n%s", output)
	}

	if !strings.Contains(output, "absent-container-with-pgdata18") || !strings.Contains(output, "image transition pending") {
		t.Fatalf("guard did not classify active pgdata18, output:\n%s", output)
	}
}

func TestChatbotgoRedeployComparesPostgresImageIdentity(t *testing.T) {
	fixture := `fixture_desired_id='sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa'
	fixture_current_id='sha256:bbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbb'
	infra_compose() {
		if [[ "$1" == config ]]; then printf '%s\n' "$fixture_desired_id"; else printf '%s\n' postgres-container; fi
	}
	docker() {
		if [[ "$1" == inspect ]]; then
			if [[ "$3" == '{{.Config.Image}}' ]]; then printf '%s\n' 'iris-stack-postgres:18.6';
			else printf '%s\n' "$fixture_current_id"; fi
		elif [[ "$1" == image && "$2" == inspect ]]; then
			printf '%s\n' "$fixture_desired_id"
		else return 99; fi
	}
	`

	runChatbotgoRuntimeEnvLib(t, fixture+`fixture_current_id="$fixture_desired_id"; guard_postgres_image_transition`)

	output, err := runChatbotgoRuntimeEnvLibOutput(t, fixture+`guard_postgres_image_transition`)
	if err == nil || !strings.Contains(output, "image transition pending") {
		t.Fatalf("different postgres image ID was accepted: error=%v, output=%s", err, output)
	}
}

func TestChatbotgoBindsReviewedPostgresImageBeforeMutation(t *testing.T) {
	script := `owned='iris-stack-postgres:18.6-gosu-6e8ac4133fbffec72abc8ad547af0dec677bc560'
	candidate='sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa'
	infra_compose() { printf '%s\n' "${POSTGRES_IMAGE:-$owned}"; }
	docker() {
		[[ "${1:-}" == image && "${2:-}" == inspect ]] || return 99
		case "${4:-}" in
			'{{.Id}}') printf '%s\n' "$candidate" ;;
			'{{.Os}}/{{.Architecture}}') printf '%s\n' 'linux/amd64' ;;
			'{{index .Config.Labels "org.opencontainers.image.revision"}}')
				printf '%s\n' "${PG_TEST_REVISION:-6e8ac4133fbffec72abc8ad547af0dec677bc560}" ;;
			'{{index .Config.Labels "io.hololive.gosu.toolchain"}}') printf '%s\n' 'go1.27.1' ;;
			'{{index .Config.Labels "org.opencontainers.image.source"}}')
				printf '%s\n' 'https://github.com/park285/hololive-bot' ;;
			*) return 99 ;;
		esac
	}
	bind_verified_postgres_candidate
	[[ "$POSTGRES_IMAGE" == "$candidate" ]]
	POSTGRES_IMAGE=postgres:18.6-alpine
	if bind_verified_postgres_candidate >/dev/null 2>&1; then exit 91; fi
	POSTGRES_IMAGE="$owned"; PG_TEST_REVISION=incorrect
	if bind_verified_postgres_candidate >/dev/null 2>&1; then exit 92; fi`
	runChatbotgoRuntimeEnvLib(t, script)
}
