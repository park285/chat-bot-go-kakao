package scripts

import (
	"os"
	"os/exec"
	"path/filepath"
	"strings"
	"testing"
	"time"
)

func TestChatbotgoBuildMetadataAcceptsGoVersionIndentedEntries(t *testing.T) {
	root := repoRoot(t)
	script := `
set -euo pipefail
. "` + filepath.Join(root, "scripts", "lib", "chatbotgo-build-metadata.sh") + `"
metadata="$(cat <<'EOF'
/tmp/chat-bot: go1.26.6
	path	github.com/kapu/chat-bot-go-kakao/cmd/bot
	mod	github.com/kapu/chat-bot-go-kakao	(devel)
	build	-tags=timetzdata
	build	-trimpath=true
	build	CGO_ENABLED=0
	build	GOOS=linux
EOF
)"
	verify_go_build_metadata_entries "bot" "$metadata" "github.com/kapu/chat-bot-go-kakao/cmd/bot"
`
	cmd := exec.CommandContext(t.Context(), "bash", "-c", script) //nolint:gosec // 테스트 fixture는 repoRoot 기반 고정 경로와 정적 heredoc만 실행한다.

	if out, err := cmd.CombinedOutput(); err != nil {
		t.Fatalf("verify_go_build_metadata_entries failed: %v\n%s", err, out)
	}
}

func TestChatbotgoBuildMetadataRejectsMissingRequiredEntry(t *testing.T) {
	root := repoRoot(t)
	script := `
set -euo pipefail
. "` + filepath.Join(root, "scripts", "lib", "chatbotgo-build-metadata.sh") + `"
metadata="$(cat <<'EOF'
/tmp/chat-bot: go1.26.6
	path	github.com/kapu/chat-bot-go-kakao/cmd/bot
	mod	github.com/kapu/chat-bot-go-kakao	(devel)
	build	-trimpath=true
	build	CGO_ENABLED=0
	build	GOOS=linux
EOF
)"
	verify_go_build_metadata_entries "bot" "$metadata" "github.com/kapu/chat-bot-go-kakao/cmd/bot"
`
	cmd := exec.CommandContext(t.Context(), "bash", "-c", script) //nolint:gosec // 테스트 fixture는 repoRoot 기반 고정 경로와 정적 heredoc만 실행한다.

	if out, err := cmd.CombinedOutput(); err == nil {
		t.Fatalf("verify_go_build_metadata_entries unexpectedly succeeded\n%s", out)
	}
}

func TestVerifyProductionModuleMetadataMatchesReviewedModules(t *testing.T) {
	root := repoRoot(t)
	script := `
set -euo pipefail
. "$LIB"
cd "$ROOT"
metadata="fixture"
for module in github.com/park285/shared-go/v2 github.com/park285/shared-go/core github.com/park285/shared-go/postgres github.com/park285/shared-go/transport github.com/park285/shared-go/openai github.com/park285/iris-client-go/v5 github.com/park285/iris-client-go/adapters/valkeydedup; do
  expected="$(GOWORK=off GOFLAGS=-mod=readonly go list -mod=readonly -m -f '{{.Version}} {{.Sum}}' "$module")"
  metadata+=$'\n\tdep\t'"${module}"$'\t'"${expected/ /$'\t'}"
done
verify_production_module_metadata "bot" "$metadata"
`
	cmd := exec.CommandContext(t.Context(), "bash", "-c", script)

	cmd.Env = append(os.Environ(),
		"LIB="+filepath.Join(root, "scripts", "lib", "chatbotgo-build-metadata.sh"),
		"ROOT="+root,
	)

	if out, err := cmd.CombinedOutput(); err != nil {
		t.Fatalf("verify_production_module_metadata failed: %v\n%s", err, out)
	}
}

func TestVerifyProductionModuleMetadataWithoutGoCache(t *testing.T) {
	root := repoRoot(t)
	script := `
set -euo pipefail
. "$LIB"
cd "$ROOT"
metadata="fixture"
for module in github.com/park285/shared-go/v2 github.com/park285/shared-go/core github.com/park285/shared-go/postgres github.com/park285/shared-go/transport github.com/park285/shared-go/openai github.com/park285/iris-client-go/v5 github.com/park285/iris-client-go/adapters/valkeydedup; do
  version="$(awk -v module="$module" '$1 == module { print $2; exit }' go.mod)"
  sum="$(awk -v module="$module" -v version="$version" '$1 == module && $2 == version { print $3; exit }' go.sum)"
  metadata+=$'\n\tdep\t'"${module}"$'\t'"${version}"$'\t'"${sum}"
done
verify_production_module_metadata "bot" "$metadata"
`
	cmd := exec.CommandContext(t.Context(), "bash", "-c", script)

	cmd.Env = []string{
		"GOMODCACHE=",
		"GOPATH=",
		"GOTOOLCHAIN=local",
		"HOME=",
		"LIB=" + filepath.Join(root, "scripts", "lib", "chatbotgo-build-metadata.sh"),
		"PATH=" + os.Getenv("PATH"),
		"ROOT=" + root,
	}

	if out, err := cmd.CombinedOutput(); err != nil {
		t.Fatalf("verify_production_module_metadata without Go cache failed: %v\n%s", err, out)
	}
}

func TestVerifyProductionModuleMetadataRejectsWorkspaceReplacement(t *testing.T) {
	root := repoRoot(t)
	script := `
set -euo pipefail
. "$LIB"
cd "$ROOT"
metadata=$'fixture\n\tdep\tgithub.com/park285/shared-go/v2\t(devel)\n\tdep\tgithub.com/park285/iris-client-go/v5\t(devel)'
verify_production_module_metadata "bot" "$metadata"
`
	cmd := exec.CommandContext(t.Context(), "bash", "-c", script)

	cmd.Env = append(os.Environ(),
		"LIB="+filepath.Join(root, "scripts", "lib", "chatbotgo-build-metadata.sh"),
		"ROOT="+root,
	)

	if out, err := cmd.CombinedOutput(); err == nil {
		t.Fatalf("workspace-replaced metadata unexpectedly accepted:\n%s", out)
	}
}

func TestConfigureChatbotgoBuildMetadataUsesCleanApplicationRevision(t *testing.T) {
	root := initBuildMetadataGitRepo(t, "chatbotgo")
	script := `
set -euo pipefail
. "$LIB"
configure_chatbotgo_build_metadata "$ROOT"
printf '%s\n' "$VERSION" "$REVISION" "$CREATED"
`
	cmd := exec.CommandContext(t.Context(), "bash", "-c", script)

	cmd.Env = append(os.Environ(),
		"LIB="+filepath.Join(repoRoot(t), "scripts", "lib", "chatbotgo-build-metadata.sh"),
		"ROOT="+root,
	)

	out, err := cmd.CombinedOutput()
	if err != nil {
		t.Fatalf("configure_chatbotgo_build_metadata failed: %v\n%s", err, out)
	}

	lines := strings.Split(strings.TrimSpace(string(out)), "\n")
	if len(lines) != 3 {
		t.Fatalf("metadata lines = %q, want 3 lines", lines)
	}

	if len(lines[1]) != 40 {
		t.Fatalf("revision = %q, want full SHA", lines[1])
	}

	if lines[0] != "0.1.0" {
		t.Fatalf("VERSION = %q, want VERSION file value", lines[0])
	}

	if lines[2] == "" || lines[2] == "unknown" {
		t.Fatalf("CREATED = %q, want timestamp", lines[2])
	}
}

func TestConfigureChatbotgoBuildMetadataDoesNotRewriteIndex(t *testing.T) {
	root := initBuildMetadataGitRepo(t, "chatbotgo")

	stale := time.Now().Add(-time.Hour)
	if err := os.Chtimes(filepath.Join(root, "tracked.txt"), stale, stale); err != nil {
		t.Fatalf("Chtimes tracked.txt: %v", err)
	}

	indexPath := filepath.Join(root, ".git", "index")

	before, err := os.Stat(indexPath)
	if err != nil {
		t.Fatalf("Stat index before: %v", err)
	}

	script := `
set -euo pipefail
. "$LIB"
configure_chatbotgo_build_metadata "$ROOT"
`
	cmd := exec.CommandContext(t.Context(), "bash", "-c", script)

	cmd.Env = append(os.Environ(),
		"LIB="+filepath.Join(repoRoot(t), "scripts", "lib", "chatbotgo-build-metadata.sh"),
		"ROOT="+root,
	)

	out, err := cmd.CombinedOutput()
	if err != nil {
		t.Fatalf("configure_chatbotgo_build_metadata failed: %v\n%s", err, out)
	}

	after, err := os.Stat(indexPath)
	if err != nil {
		t.Fatalf("Stat index after: %v", err)
	}

	if !os.SameFile(before, after) {
		t.Fatal("build metadata rewrote .git/index; a root redeploy would take ownership of the runtime checkout index")
	}
}

func TestConfigureChatbotgoBuildMetadataRejectsVersionOverride(t *testing.T) {
	root := initBuildMetadataGitRepo(t, "chatbotgo")
	script := `
set -euo pipefail
. "$LIB"
configure_chatbotgo_build_metadata "$ROOT"
`
	cmd := exec.CommandContext(t.Context(), "bash", "-c", script)

	cmd.Env = append(os.Environ(),
		"LIB="+filepath.Join(repoRoot(t), "scripts", "lib", "chatbotgo-build-metadata.sh"),
		"ROOT="+root,
		"VERSION=9.9.9",
	)

	if out, err := cmd.CombinedOutput(); err == nil {
		t.Fatalf("mismatched VERSION unexpectedly accepted:\n%s", out)
	}
}

func TestConfigureChatbotgoBuildMetadataRejectsCreatedOverride(t *testing.T) {
	root := initBuildMetadataGitRepo(t, "chatbotgo")
	script := `
set -euo pipefail
. "$LIB"
configure_chatbotgo_build_metadata "$ROOT"
`
	cmd := exec.CommandContext(t.Context(), "bash", "-c", script)

	cmd.Env = append(os.Environ(),
		"CREATED=2000-01-01T00:00:00Z",
		"LIB="+filepath.Join(repoRoot(t), "scripts", "lib", "chatbotgo-build-metadata.sh"),
		"ROOT="+root,
	)

	if out, err := cmd.CombinedOutput(); err == nil {
		t.Fatalf("mismatched CREATED unexpectedly accepted:\n%s", out)
	}
}

func TestConfigureChatbotgoBuildMetadataDoesNotUseSiblingWorkspaces(t *testing.T) {
	root := initBuildMetadataGitRepo(t, "chatbotgo")
	sharedGo := initBuildMetadataGitRepo(t, "shared-go")
	irisClientGo := initBuildMetadataGitRepo(t, "iris-client-go")

	if err := os.WriteFile(filepath.Join(sharedGo, "dirty.txt"), []byte("dirty\n"), 0o600); err != nil {
		t.Fatalf("WriteFile dirty dependency: %v", err)
	}

	script := `
set -euo pipefail
. "$LIB"
configure_chatbotgo_build_metadata "$ROOT"
`
	cmd := exec.CommandContext(t.Context(), "bash", "-c", script)

	cmd.Env = append(os.Environ(),
		"LIB="+filepath.Join(repoRoot(t), "scripts", "lib", "chatbotgo-build-metadata.sh"),
		"ROOT="+root,
		"SHARED_GO_WORKSPACE_PATH="+sharedGo,
		"IRIS_CLIENT_GO_WORKSPACE_PATH="+irisClientGo,
	)

	if out, err := cmd.CombinedOutput(); err != nil {
		t.Fatalf("configure_chatbotgo_build_metadata used sibling workspace: %v\n%s", err, out)
	}
}

func TestChatbotgoAppOnlyRequiresUnchangedSchema(t *testing.T) {
	for _, tc := range []struct {
		name, changedFile, currentRevision string
		reject                             bool
	}{
		{name: "application", changedFile: "tracked.txt"},
		{name: "migration", changedFile: "scripts/migrations/new.sql", reject: true},
		{name: "migrator", changedFile: "cmd/db-migrate/main.go", reject: true},
		{name: "schema loader", changedFile: "internal/storage/dbmigrate/schema.go", reject: true},
		{name: "unknown source", changedFile: "tracked.txt", currentRevision: strings.Repeat("0", 40), reject: true},
	} {
		t.Run(tc.name, func(t *testing.T) {
			root := initBuildMetadataGitRepo(t, "chatbotgo")
			script := `
set -euo pipefail
. "$METADATA_LIB"
. "$LIB"
current="$(git rev-parse HEAD)"
mkdir -p "$(dirname "$CHANGED_FILE")"
printf 'candidate\n' >>"$CHANGED_FILE"
git add "$CHANGED_FILE"
git -c core.hooksPath=/dev/null -c user.name='Test User' -c user.email=test@example.com commit -q -m candidate
REVISION="$(git rev-parse HEAD)"
GIT_TEST_ASSUME_DIFFERENT_OWNER=1 verify_chatbotgo_app_only_revision "${CURRENT_REVISION:-$current}"
`
			cmd := exec.CommandContext(t.Context(), "bash", "-c", script)

			cmd.Dir = root

			cmd.Env = append(os.Environ(),
				"LIB="+filepath.Join(repoRoot(t), "scripts", "lib", "chatbotgo-image-candidate.sh"),
				"METADATA_LIB="+filepath.Join(repoRoot(t), "scripts", "lib", "chatbotgo-build-metadata.sh"),
				"CHANGED_FILE="+tc.changedFile,
				"CURRENT_REVISION="+tc.currentRevision,
			)

			out, err := cmd.CombinedOutput()
			if (err != nil) != tc.reject {
				t.Fatalf("schema transition rejection = %v, want %v: %s", err, tc.reject, out)
			}

			if tc.reject && !strings.Contains(string(out), "unchanged migration inputs") {
				t.Fatalf("transition failed outside the schema guard: %s", out)
			}
		})
	}
}

func initBuildMetadataGitRepo(t *testing.T, name string) string {
	t.Helper()

	repo := filepath.Join(t.TempDir(), name)

	if err := os.MkdirAll(repo, 0o700); err != nil {
		t.Fatalf("MkdirAll %s: %v", name, err)
	}

	if err := os.WriteFile(filepath.Join(repo, "tracked.txt"), []byte(name+"\n"), 0o600); err != nil {
		t.Fatalf("WriteFile %s: %v", name, err)
	}

	if err := os.WriteFile(filepath.Join(repo, "VERSION"), []byte("0.1.0\n"), 0o600); err != nil {
		t.Fatalf("WriteFile VERSION: %v", err)
	}

	for _, args := range [][]string{
		{"init", "-q"},
		{"add", "tracked.txt", "VERSION"},
		{"-c", "core.hooksPath=/dev/null", "-c", "user.name=Test User", "-c", "user.email=test@example.com", "commit", "-q", "-m", "initial"},
	} {
		cmd := exec.CommandContext(t.Context(), "git", args...) //nolint:gosec // 테스트 내부의 고정 Git 인자만 실행한다.

		cmd.Dir = repo

		if out, err := cmd.CombinedOutput(); err != nil {
			t.Fatalf("git %s failed: %v\n%s", strings.Join(args, " "), err, out)
		}
	}

	return repo
}
