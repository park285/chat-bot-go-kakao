package scripts

import (
	"os/exec"
	"path/filepath"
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
