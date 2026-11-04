package scripts

import (
	"os"
	"os/exec"
	"path/filepath"
	"testing"
)

func readTempTextFile(t *testing.T, path string) string {
	t.Helper()

	data, err := os.ReadFile(path) //nolint:gosec // 테스트가 생성한 임시 파일 경로.
	if err != nil {
		t.Fatalf("ReadFile %s error = %v", path, err)
	}

	return string(data)
}

func TestOPS01DailyRollupDoesNotTruncateSymlinkTarget_c99e3cb7(t *testing.T) {
	t.Parallel()

	if _, err := exec.LookPath("bash"); err != nil {
		t.Skipf("bash unavailable: %v", err)
	}

	dir := t.TempDir()
	logRoot := filepath.Join(dir, "logs")
	archiveDir := filepath.Join(logRoot, "archive")

	if err := os.MkdirAll(archiveDir, 0o750); err != nil {
		t.Fatalf("mkdir log root error = %v", err)
	}

	regularLog := filepath.Join(logRoot, "real-service.log")
	if err := os.WriteFile(regularLog, []byte("real log line\n"), 0o600); err != nil {
		t.Fatalf("write regular log error = %v", err)
	}

	secretTarget := filepath.Join(dir, "outside-target.log")

	const secretContent = "sensitive-target-must-survive\n"

	if err := os.WriteFile(secretTarget, []byte(secretContent), 0o600); err != nil {
		t.Fatalf("write symlink target error = %v", err)
	}

	symlinkLog := filepath.Join(logRoot, "evil-service.log")
	if err := os.Symlink(secretTarget, symlinkLog); err != nil {
		t.Fatalf("create symlink error = %v", err)
	}

	scriptPath := filepath.Join(repoRoot(t), "scripts", "logs", "daily-rollup-logs.sh")

	cmd := exec.CommandContext(t.Context(), "bash", scriptPath, "once") //nolint:gosec // 고정 스크립트 경로 + 테스트 임시 LOG_ROOT.

	cmd.Env = append(os.Environ(),
		"LOG_ROOT="+logRoot,
		"LOG_ROLLUP_STATE_DIR="+filepath.Join(dir, "state"),
		"LOG_ROLLUP_DATE=2026-06-20",
		"LOG_ROLLUP_FILES=*.log",
	)

	if output, err := cmd.CombinedOutput(); err != nil {
		t.Fatalf("daily-rollup-logs.sh error = %v\n%s", err, output)
	}

	if got := readTempTextFile(t, secretTarget); got != secretContent {
		t.Fatalf("symlink target content = %q, want untouched %q (rollup followed and truncated a symlink)", got, secretContent)
	}

	if regular := readTempTextFile(t, regularLog); regular != "" {
		t.Fatalf("regular log = %q, want truncated to empty after archival", regular)
	}
}

func TestOPS01DailyRollupArchivesDashPrefixedLog_c99e3cb7(t *testing.T) {
	t.Parallel()

	if _, err := exec.LookPath("bash"); err != nil {
		t.Skipf("bash unavailable: %v", err)
	}

	dir := t.TempDir()
	logRoot := filepath.Join(dir, "logs")
	archiveDir := filepath.Join(logRoot, "archive")

	if err := os.MkdirAll(archiveDir, 0o750); err != nil {
		t.Fatalf("mkdir archive dir error = %v", err)
	}

	logFile := filepath.Join(logRoot, "--service.log")
	if err := os.WriteFile(logFile, []byte("dash log line\n"), 0o600); err != nil {
		t.Fatalf("write dash log error = %v", err)
	}

	scriptPath := filepath.Join(repoRoot(t), "scripts", "logs", "daily-rollup-logs.sh")
	cmd := exec.CommandContext(t.Context(), "bash", scriptPath, "once") //nolint:gosec // 고정 스크립트 경로 + 테스트 임시 LOG_ROOT.

	cmd.Env = append(os.Environ(),
		"LOG_ROOT="+logRoot,
		"LOG_ROLLUP_STATE_DIR="+filepath.Join(dir, "state"),
		"LOG_ROLLUP_DATE=2026-06-20",
		"LOG_ROLLUP_FILES=*.log",
	)

	if output, err := cmd.CombinedOutput(); err != nil {
		t.Fatalf("daily-rollup-logs.sh error = %v\n%s", err, output)
	}

	if got := readTempTextFile(t, logFile); got != "" {
		t.Fatalf("dash-prefixed log = %q, want truncated after archival", got)
	}

	if _, err := os.Stat(filepath.Join(archiveDir, "--service-2026-06-20.log.tar.gz")); err != nil {
		t.Fatalf("dash-prefixed archive missing: %v", err)
	}
}
