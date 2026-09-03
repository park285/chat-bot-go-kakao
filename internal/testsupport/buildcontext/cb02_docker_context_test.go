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

	return filepath.Clean(filepath.Join(filepath.Dir(thisFile), "..", "..", ".."))
}

func readRepoFile(t *testing.T, rel string) string {
	t.Helper()

	data, err := os.ReadFile(filepath.Join(repoRoot(t), rel)) //nolint:gosec // 테스트용 고정 repo 경로.
	if err != nil {
		t.Fatalf("read %s: %v", rel, err)
	}

	return string(data)
}

func TestCB02DockerContextExcludesPrebuiltHostBinaries_1caa4570(t *testing.T) {
	t.Parallel()

	dockerignore := readRepoFile(t, ".dockerignore")

	lines := make(map[string]bool)

	for line := range strings.SplitSeq(dockerignore, "\n") {
		lines[strings.TrimSpace(line)] = true
	}

	if !lines["bin/*"] {
		t.Fatal(".dockerignore must deny bin/* to block unverified host binaries")
	}

	for line := range lines {
		if strings.HasPrefix(line, "!bin/") {
			t.Fatalf(".dockerignore must not re-allow host binary %q", line)
		}
	}
}

func TestDockerContextIncludesRuntimeSkillAssets(t *testing.T) {
	t.Parallel()

	dockerignore := readRepoFile(t, ".dockerignore")
	if !strings.Contains(dockerignore, "!configs/skills/**/SKILL.md") {
		t.Fatal(".dockerignore must re-allow runtime SKILL.md assets under configs/skills")
	}

	dockerfile := readRepoFile(t, "deploy/docker/Dockerfile")
	if !strings.Contains(dockerfile, "COPY --chown=1000:1000 --link configs/ /app/configs/") {
		t.Fatal("runtime image must copy the configs tree containing skill assets")
	}
}

func TestCB02DockerfileBuildsBinariesFromSource_1caa4570(t *testing.T) {
	t.Parallel()

	dockerfile := readRepoFile(t, "deploy/docker/Dockerfile")

	for line := range strings.SplitSeq(dockerfile, "\n") {
		trimmed := strings.TrimSpace(line)
		if !strings.HasPrefix(trimmed, "COPY ") {
			continue
		}

		for field := range strings.FieldsSeq(trimmed) {
			if !strings.HasPrefix(field, "bin/") {
				continue
			}

			t.Fatalf("Dockerfile must not COPY host binary %q; image binaries must be built from source", field)
		}
	}

	for _, want := range []string{
		"FROM --platform=$BUILDPLATFORM golang:1.27.1-trixie@sha256:9baa6b4187bbb98d240372a8a235ac0bb6b5ddd52bba1431dc2f7c0705862728",
		"FROM gcr.io/distroless/static-debian13@sha256:9197324ba51d9cd071af8505989365c006adf9d6d2067eada25aef00abbb5278 AS runtime-base",
		"AS production-build",
		"go mod download",
		"go build -tags timetzdata -trimpath",
		"-o /out/bot ./cmd/bot",
		"-o /out/db-migrate ./cmd/db-migrate",
		"-o /out/healthcheck ./cmd/healthcheck",
		"go version -m /out/bot > /out/build-modules.txt",
		"COPY --from=production-build",
	} {
		if !strings.Contains(dockerfile, want) {
			t.Fatalf("Dockerfile missing source-build contract %q", want)
		}
	}
}

func TestCB02DockerfileDeclaresOCIProvenanceLabels_1caa4570(t *testing.T) {
	t.Parallel()

	dockerfile := readRepoFile(t, "deploy/docker/Dockerfile")

	for _, want := range []string{
		"ARG VERSION=dev",
		"ARG REVISION=unknown",
		"ARG CREATED=unknown",
		`org.opencontainers.image.source="https://github.com/park285/chat-bot-go-kakao"`,
		`org.opencontainers.image.version="${VERSION}"`,
		`org.opencontainers.image.revision="${REVISION}"`,
		`org.opencontainers.image.created="${CREATED}"`,
	} {
		if !strings.Contains(dockerfile, want) {
			t.Fatalf("Dockerfile missing provenance contract %q", want)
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
