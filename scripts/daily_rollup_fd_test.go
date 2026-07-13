package scripts

import (
	"os"
	"os/exec"
	"path/filepath"
	"strings"
	"testing"
)

func TestOPS01DailyRollupPreservesLongLivedLogFD_c99e3cb7(t *testing.T) {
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

	logFile := filepath.Join(logRoot, "bot-chatbotgo.log")
	if err := os.WriteFile(logFile, []byte("before-rollup\n"), 0o600); err != nil {
		t.Fatalf("write log error = %v", err)
	}

	held, err := os.OpenFile(logFile, os.O_APPEND|os.O_WRONLY, 0) //nolint:gosec // 테스트가 생성한 임시 파일 경로.
	if err != nil {
		t.Fatalf("open held log fd error = %v", err)
	}
	defer held.Close()

	if _, err := held.WriteString("held-before\n"); err != nil {
		t.Fatalf("write held-before error = %v", err)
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

	if _, err := held.WriteString("held-after\n"); err != nil {
		t.Fatalf("write held-after error = %v", err)
	}

	if got := readTempTextFile(t, logFile); !strings.Contains(got, "held-after\n") {
		t.Fatalf("active log after held fd write = %q, want held-after in visible log path", got)
	}

	if _, err := os.Stat(filepath.Join(archiveDir, "bot-chatbotgo-2026-06-20.log.tar.gz")); err != nil {
		t.Fatalf("archive missing: %v", err)
	}
}

func TestDailyRollupRefusesHardLinkedLog(t *testing.T) {
	t.Parallel()

	if _, err := exec.LookPath("bash"); err != nil {
		t.Skipf("bash unavailable: %v", err)
	}

	dir := t.TempDir()
	logRoot := filepath.Join(dir, "logs")

	if err := os.MkdirAll(logRoot, 0o750); err != nil {
		t.Fatalf("mkdir log root: %v", err)
	}

	logFile := filepath.Join(logRoot, "bot.log")
	alias := filepath.Join(dir, "bot-hardlink.log")

	if err := os.WriteFile(logFile, []byte("preserve-me\n"), 0o600); err != nil {
		t.Fatalf("write log: %v", err)
	}

	if err := os.Link(logFile, alias); err != nil {
		t.Fatalf("create hard link: %v", err)
	}

	scriptPath := filepath.Join(repoRoot(t), "scripts", "logs", "daily-rollup-logs.sh")
	cmd := exec.CommandContext(t.Context(), "bash", scriptPath, "once") //nolint:gosec // 고정 스크립트와 테스트 임시 경로.

	cmd.Env = append(os.Environ(),
		"LOG_ROOT="+logRoot,
		"LOG_ROLLUP_STATE_DIR="+filepath.Join(dir, "state"),
		"LOG_ROLLUP_DATE=2026-06-20",
		"LOG_ROLLUP_FILES=*.log",
	)

	if output, err := cmd.CombinedOutput(); err == nil {
		t.Fatalf("daily rollup accepted hard-linked log:\n%s", output)
	}

	for _, path := range []string{logFile, alias} {
		if got := readTempTextFile(t, path); got != "preserve-me\n" {
			t.Fatalf("%s content = %q, want preserved", path, got)
		}
	}
}
