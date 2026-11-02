package config

import (
	"log/slog"
	"os"
	"path/filepath"
	"strings"
	"syscall"
	"testing"
	"time"
)

const fifoRejectionBudget = 5 * time.Second

type sharedSecretEnvCase struct {
	envKey         string
	apply          func(*Config) error
	valueOf        func(*Config) string
	inlineAccepted bool
}

func sharedSecretEnvCases() map[string]sharedSecretEnvCase {
	return map[string]sharedSecretEnvCase{
		"ADMIN_TOKEN": {
			envKey:  "ADMIN_TOKEN",
			apply:   applySharedAdminEnvConfig,
			valueOf: func(cfg *Config) string { return cfg.AdminToken },
		},
		"CHATBOTGO_METRICS_AUTH_TOKEN": {
			envKey:  "CHATBOTGO_METRICS_AUTH_TOKEN",
			apply:   applySharedBaseEnvConfig,
			valueOf: func(cfg *Config) string { return cfg.MetricsAuthToken },
		},
		"VALKEY_URL": {
			envKey:         "VALKEY_URL",
			apply:          applySharedStorageEnvConfig,
			valueOf:        func(cfg *Config) string { return cfg.ValkeyURL },
			inlineAccepted: true,
		},
		"VALKEY_PASSWORD": {
			envKey:  "VALKEY_PASSWORD",
			apply:   applySharedStorageEnvConfig,
			valueOf: func(cfg *Config) string { return cfg.ValkeyPassword },
		},
		"VALKEY_SENTINEL_PASSWORD": {
			envKey:  "VALKEY_SENTINEL_PASSWORD",
			apply:   applySharedStorageEnvConfig,
			valueOf: func(cfg *Config) string { return cfg.ValkeySentinelPassword },
		},
	}
}

func writeSecretFile(t *testing.T, dir, name, content string, perm os.FileMode) string {
	t.Helper()

	path := filepath.Join(dir, name)
	if err := os.WriteFile(path, []byte(content), 0o600); err != nil {
		t.Fatalf("write secret file: %v", err)
	}

	if err := os.Chmod(path, perm); err != nil {
		t.Fatalf("chmod secret file: %v", err)
	}

	return path
}

func requireSecretFileRejected(t *testing.T, testCase sharedSecretEnvCase, path string) {
	t.Helper()

	t.Setenv(testCase.envKey, "")
	t.Setenv(testCase.envKey+"_FILE", path)

	cfg := &Config{}

	err := testCase.apply(cfg)
	if err == nil {
		t.Fatalf("%s_FILE=%q loaded without error, want fail-closed rejection", testCase.envKey, path)
	}

	if !strings.Contains(err.Error(), testCase.envKey) {
		t.Fatalf("%s_FILE rejection error = %v, want error naming the env key", testCase.envKey, err)
	}

	if got := testCase.valueOf(cfg); got != "" {
		t.Fatalf("%s value = %q after rejection, want empty", testCase.envKey, got)
	}
}

func TestSharedSecretFileRejectsSymlink(t *testing.T) {
	for name, testCase := range sharedSecretEnvCases() {
		t.Run(name, func(t *testing.T) {
			dir := t.TempDir()
			target := writeSecretFile(t, dir, "target", "shared-secret-value", 0o600)
			link := filepath.Join(dir, "link")

			if err := os.Symlink(target, link); err != nil {
				t.Fatalf("symlink: %v", err)
			}

			requireSecretFileRejected(t, testCase, link)
		})
	}
}

func TestSharedSecretFileRejectsWorldAccessibleMode(t *testing.T) {
	for name, testCase := range sharedSecretEnvCases() {
		t.Run(name, func(t *testing.T) {
			dir := t.TempDir()
			path := writeSecretFile(t, dir, "world-readable", "shared-secret-value", 0o644)

			requireSecretFileRejected(t, testCase, path)
		})
	}
}

func TestSharedSecretFileRejectsGroupWritableMode(t *testing.T) {
	for name, testCase := range sharedSecretEnvCases() {
		t.Run(name, func(t *testing.T) {
			dir := t.TempDir()
			path := writeSecretFile(t, dir, "group-writable", "shared-secret-value", 0o660)

			requireSecretFileRejected(t, testCase, path)
		})
	}
}

func TestSharedSecretFileRejectsMissingPath(t *testing.T) {
	for name, testCase := range sharedSecretEnvCases() {
		t.Run(name, func(t *testing.T) {
			requireSecretFileRejected(t, testCase, filepath.Join(t.TempDir(), "absent"))
		})
	}
}

func TestSharedSecretFileRejectsDirectory(t *testing.T) {
	for name, testCase := range sharedSecretEnvCases() {
		t.Run(name, func(t *testing.T) {
			requireSecretFileRejected(t, testCase, t.TempDir())
		})
	}
}

// FIFO는 writer가 붙기 전까지 open을 블로킹하므로, 회귀 시 테스트가 영원히 멈추는 대신
// 유한 시간에 실패하도록 로딩만 별도 goroutine에서 기다린다.
func TestSharedSecretFileRejectsFIFO(t *testing.T) {
	for name, testCase := range sharedSecretEnvCases() {
		t.Run(name, func(t *testing.T) {
			path := filepath.Join(t.TempDir(), "fifo")
			if err := syscall.Mkfifo(path, 0o600); err != nil {
				t.Fatalf("mkfifo: %v", err)
			}

			t.Setenv(testCase.envKey, "")
			t.Setenv(testCase.envKey+"_FILE", path)

			cfg := &Config{}
			loaded := make(chan error, 1)

			go func() { loaded <- testCase.apply(cfg) }()

			select {
			case err := <-loaded:
				if err == nil {
					t.Fatalf("%s_FILE FIFO loaded without error, want fail-closed rejection", testCase.envKey)
				}

				if !strings.Contains(err.Error(), testCase.envKey) {
					t.Fatalf("%s_FILE FIFO rejection error = %v, want error naming the env key", testCase.envKey, err)
				}
			case <-time.After(fifoRejectionBudget):
				t.Fatalf("%s_FILE FIFO load blocked for %v, want immediate fail-closed rejection", testCase.envKey, fifoRejectionBudget)
			}
		})
	}
}

func TestSharedSecretFileRejectsEmptyFile(t *testing.T) {
	for name, testCase := range sharedSecretEnvCases() {
		t.Run(name, func(t *testing.T) {
			path := writeSecretFile(t, t.TempDir(), "empty", "   \n", 0o600)

			requireSecretFileRejected(t, testCase, path)
		})
	}
}

func TestSharedSecretFileLoadsRegularFile(t *testing.T) {
	for name, testCase := range sharedSecretEnvCases() {
		t.Run(name, func(t *testing.T) {
			path := writeSecretFile(t, t.TempDir(), "secret", " shared-secret-value \n", 0o600)

			t.Setenv(testCase.envKey, "")
			t.Setenv(testCase.envKey+"_FILE", path)

			cfg := &Config{}
			if err := testCase.apply(cfg); err != nil {
				t.Fatalf("%s_FILE load error = %v", testCase.envKey, err)
			}

			if got := testCase.valueOf(cfg); got != "shared-secret-value" {
				t.Fatalf("%s value = %q, want trimmed file content", testCase.envKey, got)
			}
		})
	}
}

func TestSharedSecretFileLoadsGroupReadableFile(t *testing.T) {
	for name, testCase := range sharedSecretEnvCases() {
		t.Run(name, func(t *testing.T) {
			path := writeSecretFile(t, t.TempDir(), "secret", "shared-secret-value", 0o640)

			t.Setenv(testCase.envKey, "")
			t.Setenv(testCase.envKey+"_FILE", path)

			cfg := &Config{}
			if err := testCase.apply(cfg); err != nil {
				t.Fatalf("%s_FILE load error = %v", testCase.envKey, err)
			}

			if got := testCase.valueOf(cfg); got != "shared-secret-value" {
				t.Fatalf("%s value = %q, want file content", testCase.envKey, got)
			}
		})
	}
}

func TestSharedSecretInlineEnvRejectedForFileOnlyKeys(t *testing.T) {
	for name, testCase := range sharedSecretEnvCases() {
		if testCase.inlineAccepted {
			continue
		}

		t.Run(name, func(t *testing.T) {
			t.Setenv(testCase.envKey, "inline-value")
			t.Setenv(testCase.envKey+"_FILE", "")

			cfg := &Config{}

			err := testCase.apply(cfg)
			if err == nil {
				t.Fatalf("inline %s accepted, want %s_FILE-only rejection", testCase.envKey, testCase.envKey)
			}

			if !strings.Contains(err.Error(), testCase.envKey+"_FILE") {
				t.Fatalf("inline %s rejection error = %v, want error pointing at %s_FILE", testCase.envKey, err, testCase.envKey)
			}

			if got := testCase.valueOf(cfg); got != "" {
				t.Fatalf("%s value = %q after inline rejection, want empty", testCase.envKey, got)
			}
		})
	}
}

func TestSharedSecretInlineEnvRejectedEvenWithValidSecretFile(t *testing.T) {
	for name, testCase := range sharedSecretEnvCases() {
		if testCase.inlineAccepted {
			continue
		}

		t.Run(name, func(t *testing.T) {
			path := writeSecretFile(t, t.TempDir(), "secret", "file-value", 0o600)

			t.Setenv(testCase.envKey, "inline-value")
			t.Setenv(testCase.envKey+"_FILE", path)

			cfg := &Config{}
			if err := testCase.apply(cfg); err == nil {
				t.Fatalf("inline %s accepted alongside a valid %s_FILE, want rejection", testCase.envKey, testCase.envKey)
			}
		})
	}
}

func TestSharedSecretRejectsInlineEnvWithFile(t *testing.T) {
	for name, testCase := range sharedSecretEnvCases() {
		if !testCase.inlineAccepted {
			continue
		}

		t.Run(name, func(t *testing.T) {
			target := writeSecretFile(t, t.TempDir(), "target", "file-value", 0o600)

			t.Setenv(testCase.envKey, "inline-value")
			t.Setenv(testCase.envKey+"_FILE", target)

			err := testCase.apply(&Config{})
			if err == nil || !strings.Contains(err.Error(), "are both set") {
				t.Fatalf("%s inline+file load error = %v, want both-set rejection", testCase.envKey, err)
			}
		})
	}
}

func TestSharedStorageRequiresExplicitValkeyEndpoint(t *testing.T) {
	t.Setenv("VALKEY_URL", "")
	t.Setenv("VALKEY_URL_FILE", "")

	cfg := &Config{}
	if err := applySharedStorageEnvConfig(cfg); err != nil {
		t.Fatalf("applySharedStorageEnvConfig() error = %v", err)
	}

	if cfg.ValkeyURL != "" {
		t.Fatalf("ValkeyURL = %q, want no implicit endpoint", cfg.ValkeyURL)
	}
}

func TestLoadConfigFromEnvFailsClosedOnInsecureSecretFile(t *testing.T) {
	dir := t.TempDir()
	path := writeSecretFile(t, dir, "admin-token", "admin-secret-value", 0o644)

	t.Setenv("ADMIN_TOKEN", "")
	t.Setenv("ADMIN_TOKEN_FILE", path)

	cfg, err := loadConfigFromEnvWithOptions(t.Context(), "database", slog.LevelInfo, loadRuntimeOptions{})
	if err == nil {
		t.Fatal("loadConfigFromEnvWithOptions() succeeded with insecure ADMIN_TOKEN_FILE, want fail-closed startup error")
	}

	if cfg != nil {
		t.Fatalf("loadConfigFromEnvWithOptions() config = %#v, want nil on rejection", cfg)
	}

	if !strings.Contains(err.Error(), "ADMIN_TOKEN") {
		t.Fatalf("loadConfigFromEnvWithOptions() error = %v, want error naming ADMIN_TOKEN", err)
	}
}
