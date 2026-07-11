package scripts

import (
	"os"
	"os/exec"
	"path/filepath"
	"strings"
	"testing"
)

func TestChatbotgoBuildMetadataAcceptsGoVersionIndentedEntries(t *testing.T) {
	root := repoRoot(t)
	script := `
set -euo pipefail
. "` + filepath.Join(root, "scripts", "lib", "chatbotgo-build-metadata.sh") + `"
metadata="$(cat <<'EOF'
/tmp/chat-bot: go1.26.5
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
/tmp/chat-bot: go1.26.5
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

func TestConfigureChatbotgoBuildMetadataUsesCleanSourceRevisions(t *testing.T) {
	root := initBuildMetadataGitRepo(t, "chatbotgo")
	sharedGo := initBuildMetadataGitRepo(t, "shared-go")
	irisClientGo := initBuildMetadataGitRepo(t, "iris-client-go")
	script := `
set -euo pipefail
. "$LIB"
configure_chatbotgo_build_metadata "$ROOT"
printf '%s\n' "$VERSION" "$REVISION" "$SHARED_GO_REVISION" "$IRIS_CLIENT_GO_REVISION" "$CREATED"
`
	cmd := exec.CommandContext(t.Context(), "bash", "-c", script)

	cmd.Env = append(os.Environ(),
		"LIB="+filepath.Join(repoRoot(t), "scripts", "lib", "chatbotgo-build-metadata.sh"),
		"ROOT="+root,
		"SHARED_GO_WORKSPACE_PATH="+sharedGo,
		"IRIS_CLIENT_GO_WORKSPACE_PATH="+irisClientGo,
	)

	out, err := cmd.CombinedOutput()
	if err != nil {
		t.Fatalf("configure_chatbotgo_build_metadata failed: %v\n%s", err, out)
	}

	lines := strings.Split(strings.TrimSpace(string(out)), "\n")
	if len(lines) != 5 {
		t.Fatalf("metadata lines = %q, want 5 lines", lines)
	}

	for i, revision := range lines[1:4] {
		if len(revision) != 40 {
			t.Fatalf("revision[%d] = %q, want full SHA", i, revision)
		}
	}

	if lines[0] != "0.0.0+g"+lines[1][:12] {
		t.Fatalf("VERSION = %q, want revision-derived version", lines[0])
	}

	if lines[4] == "" || lines[4] == "unknown" {
		t.Fatalf("CREATED = %q, want timestamp", lines[4])
	}
}

func TestConfigureChatbotgoBuildMetadataRejectsDirtyDependency(t *testing.T) {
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

	out, err := cmd.CombinedOutput()
	if err == nil {
		t.Fatalf("configure_chatbotgo_build_metadata unexpectedly accepted dirty dependency\n%s", out)
	}

	if !strings.Contains(string(out), "refusing to build from dirty shared-go worktree") {
		t.Fatalf("dirty dependency error = %q", out)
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

	for _, args := range [][]string{
		{"init", "-q"},
		{"add", "tracked.txt"},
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
