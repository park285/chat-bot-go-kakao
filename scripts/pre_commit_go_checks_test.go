package scripts

import (
	"os/exec"
	"path/filepath"
	"runtime"
	"strings"
	"testing"
)

func repoRoot(t *testing.T) string {
	t.Helper()

	_, file, _, ok := runtime.Caller(0)
	if !ok {
		t.Fatal("runtime.Caller failed")
	}

	return filepath.Dir(filepath.Dir(file))
}

func shellQuote(value string) string {
	return "'" + strings.ReplaceAll(value, "'", "'\\''") + "'"
}

func TestPreCommitGoChecksRejectsZshSource(t *testing.T) {
	if _, err := exec.LookPath("zsh"); err != nil {
		t.Skip("zsh is not installed")
	}

	script := filepath.Join(repoRoot(t), "scripts", "pre-commit-go-checks.sh")
	cmd := exec.CommandContext(t.Context(), "zsh", "-c", "source "+shellQuote(script)) //nolint:gosec // 테스트용 고정 경로이므로 injection 위험 없음.

	cmd.Dir = "/"

	output, err := cmd.CombinedOutput()
	if err == nil {
		t.Fatalf("expected zsh source to fail, output:\n%s", output)
	}

	if !strings.Contains(string(output), "must be run with bash") {
		t.Fatalf("expected bash-only error, output:\n%s", output)
	}
}

func TestCheckGoFixDriftRejectsRootDir(t *testing.T) {
	script := filepath.Join(repoRoot(t), "scripts", "pre-commit-go-checks.sh")
	cmd := exec.CommandContext(t.Context(), //nolint:gosec // 테스트용 고정 경로이므로 injection 위험 없음.
		"bash",
		"-c",
		"source "+shellQuote(script)+"; ROOT_DIR=/; check_go_fix_drift",
	)

	output, err := cmd.CombinedOutput()
	if err == nil {
		t.Fatalf("expected ROOT_DIR=/ to fail, output:\n%s", output)
	}

	if !strings.Contains(string(output), "invalid ROOT_DIR") {
		t.Fatalf("expected invalid ROOT_DIR error, output:\n%s", output)
	}
}

func TestGoFixDriftTempDirDefaultsOutsideTmp(t *testing.T) {
	script := filepath.Join(repoRoot(t), "scripts", "pre-commit-go-checks.sh")
	cmd := exec.CommandContext(t.Context(), //nolint:gosec // 테스트용 고정 경로이므로 injection 위험 없음.
		"bash",
		"-c",
		"source "+shellQuote(script)+"; dir=$(make_go_fix_tmp_dir); case \"$dir\" in /tmp/*) exit 10;; esac; rmdir \"$dir\"",
	)

	output, err := cmd.CombinedOutput()
	if err != nil {
		t.Fatalf("expected temp dir outside /tmp, err=%v output:\n%s", err, output)
	}
}
