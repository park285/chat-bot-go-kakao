package buildcontext

import (
	"strings"
	"testing"

	"go.yaml.in/yaml/v3"
)

func TestProductionComposeUsesChecksumVerifiedDockerTarget(t *testing.T) {
	t.Parallel()

	for _, rel := range []string{"deploy/compose/chatbotgo.yml", "deploy/compose/infra.yml"} {
		var compose struct {
			Services map[string]struct {
				Build struct {
					Target             string         `yaml:"target"`
					AdditionalContexts map[string]any `yaml:"additional_contexts"`
				} `yaml:"build"`
			} `yaml:"services"`
		}

		if err := yaml.Unmarshal([]byte(readRepoFile(t, rel)), &compose); err != nil {
			t.Fatalf("Unmarshal %s: %v", rel, err)
		}

		for serviceName, service := range compose.Services {
			if service.Build.Target == "" {
				continue
			}

			if service.Build.Target != "bot" {
				t.Fatalf("%s service %s target = %q, want production target bot", rel, serviceName, service.Build.Target)
			}

			if len(service.Build.AdditionalContexts) != 0 {
				t.Fatalf("%s service %s production build has sibling additional_contexts", rel, serviceName)
			}
		}
	}
}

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
