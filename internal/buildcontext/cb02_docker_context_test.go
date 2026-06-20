package buildcontext

import (
	"os"
	"path/filepath"
	"runtime"
	"strings"
	"testing"
)

func repoRoot(t *testing.T) string {
	t.Helper()

	_, thisFile, _, ok := runtime.Caller(0)
	if !ok {
		t.Fatal("runtime.Caller failed")
	}

	return filepath.Clean(filepath.Join(filepath.Dir(thisFile), "..", ".."))
}

func readRepoFile(t *testing.T, rel string) string {
	t.Helper()

	data, err := os.ReadFile(filepath.Join(repoRoot(t), rel))
	if err != nil {
		t.Fatalf("read %s: %v", rel, err)
	}

	return string(data)
}

func TestCB02DockerContextExcludesPrebuiltHostBinaries_1caa4570(t *testing.T) {
	t.Parallel()

	dockerignore := readRepoFile(t, ".dockerignore")

	lines := make(map[string]bool)
	for _, line := range strings.Split(dockerignore, "\n") {
		lines[strings.TrimSpace(line)] = true
	}

	if !lines["bin/*"] {
		t.Fatal(".dockerignore must deny bin/* to block unverified host binaries")
	}

	for _, allow := range []string{"!bin/bot", "!bin/db-migrate", "!bin/healthcheck"} {
		if !lines[allow] {
			t.Fatalf(".dockerignore must re-allow %q (allowlist of build-script outputs)", allow)
		}
	}
}

func TestCB02DockerfileOnlyCopiesAllowlistedBinaries_1caa4570(t *testing.T) {
	t.Parallel()

	dockerfile := readRepoFile(t, "deploy/docker/Dockerfile")

	allowed := map[string]bool{"bin/bot": true, "bin/db-migrate": true, "bin/healthcheck": true}

	for _, line := range strings.Split(dockerfile, "\n") {
		trimmed := strings.TrimSpace(line)
		if !strings.HasPrefix(trimmed, "COPY") {
			continue
		}

		for _, field := range strings.Fields(trimmed) {
			if !strings.HasPrefix(field, "bin/") {
				continue
			}

			if !allowed[field] {
				t.Fatalf("Dockerfile COPYs non-allowlisted binary %q", field)
			}
		}
	}
}

func TestCB02BuildScriptClearsBinBeforeBuild_1caa4570(t *testing.T) {
	t.Parallel()

	script := readRepoFile(t, "scripts/build-go-binaries.sh")

	if !strings.Contains(script, `rm -rf "$OUTPUT_DIR"`) {
		t.Fatal("build-go-binaries.sh must clear OUTPUT_DIR before building to block stale/foreign binaries")
	}
}
