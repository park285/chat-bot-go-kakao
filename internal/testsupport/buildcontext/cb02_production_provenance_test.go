package buildcontext

import (
	"strings"
	"testing"
)

func TestDockerfileSeparatesProductionAndWorkspaceDependencySources(t *testing.T) {
	t.Parallel()

	dockerfile := readRepoFile(t, "deploy/docker/Dockerfile")

	for _, want := range []string{
		"AS production-build",
		"AS workspace-build",
		"AS bot-workspace",
		"/out/build-modules.txt",
		"/app/build-modules.txt",
	} {
		if !strings.Contains(dockerfile, want) {
			t.Fatalf("Dockerfile missing provenance/workspace contract %q", want)
		}
	}

	productionStart := strings.Index(dockerfile, "AS production-build")
	workspaceStart := strings.Index(dockerfile, "AS workspace-build")

	if productionStart < 0 || workspaceStart <= productionStart {
		t.Fatal("Dockerfile production/workspace stage ordering is invalid")
	}

	productionStage := dockerfile[productionStart:workspaceStart]
	if strings.Contains(productionStage, "go mod edit -replace") || strings.Contains(productionStage, "_workspace") {
		t.Fatal("production-build must resolve reviewed go.mod/go.sum modules without workspace replacement")
	}

	if !strings.Contains(dockerfile[workspaceStart:], "go mod edit -replace") {
		t.Fatal("explicit workspace-build target is missing sibling module replacement")
	}
}
