package prompt

import (
	"os"
	"path/filepath"
	"strings"
	"testing"

	"gopkg.in/yaml.v3"
)

func containsYAMLString(values []any, want string) bool {
	for _, value := range values {
		if value == want {
			return true
		}
	}

	return false
}

func TestRepositoryStructuredOutputBaseAssetsLoad(t *testing.T) {
	t.Parallel()

	assertRepositoryStructuredOutputSchemasLoad(t)
	assertRepositoryUserTemplatesLoad(t)
	assertRepositoryStructuredOutputConfigFilesExist(t)
}

func assertRepositoryStructuredOutputSchemasLoad(t *testing.T) {
	t.Helper()

	schemaStore, err := NewSchemaStoreFromDir(filepath.Join("..", "..", "configs", "schemas"))
	if err != nil {
		t.Fatalf("NewSchemaStoreFromDir() error = %v", err)
	}

	for _, name := range []string{"bot", "law", "sim"} {
		schema, loadErr := schemaStore.Load(name)
		if loadErr != nil {
			t.Fatalf("Load(%q) error = %v", name, loadErr)
		}

		if got := schema["type"]; got != "object" {
			t.Fatalf("%s schema type = %#v, want %#v", name, got, "object")
		}
	}
}

func assertRepositoryUserTemplatesLoad(t *testing.T) {
	t.Helper()

	templateStore, err := NewUserTemplateStore(filepath.Join("..", "..", "configs", "user_templates"))
	if err != nil {
		t.Fatalf("NewUserTemplateStore() error = %v", err)
	}

	standard, err := templateStore.Load("standard")
	if err != nil {
		t.Fatalf("Load(standard) error = %v", err)
	}

	assertTemplateOmitsMarkers(t, "standard", standard, []string{"<task>", "<context>", "<constraints>", "<desired_output>"})

	if strings.TrimSpace(standard) != "{task}" {
		t.Fatalf("standard template = %q, want raw task placeholder only", standard)
	}

	longContext, err := templateStore.Load("long_context")
	if err != nil {
		t.Fatalf("Load(long_context) error = %v", err)
	}

	assertTemplateOmitsMarkers(t, "long_context", longContext, []string{"<documents>", "<task>", "<constraints>", "<desired_output>"})

	if !strings.Contains(longContext, "{documents}") || !strings.Contains(longContext, "{task}") {
		t.Fatalf("long_context template = %q, want documents and task placeholders", longContext)
	}
}

func assertTemplateOmitsMarkers(t *testing.T, name, template string, markers []string) {
	t.Helper()

	for _, marker := range markers {
		if strings.Contains(template, marker) {
			t.Fatalf("%s template contains marker %q: %q", name, marker, template)
		}
	}
}

func assertRepositoryStructuredOutputConfigFilesExist(t *testing.T) {
	t.Helper()

	paths := []string{
		filepath.Join("..", "..", "configs", "ui_labels.yml"),
		filepath.Join("..", "..", "configs", "response_renderer.yml"),
	}

	for _, path := range paths {
		if _, err := os.Stat(path); err != nil {
			t.Fatalf("Stat(%q) error = %v", path, err)
		}
	}

	rendererConfig := loadYAMLMap(t, paths[1])

	searchStatus, ok := rendererConfig["search_status"].(map[string]any)
	if !ok {
		t.Fatalf("search_status = %#v, want object", rendererConfig["search_status"])
	}

	omitWhen, ok := searchStatus["omit_when"].([]any)
	if !ok {
		t.Fatalf("search_status.omit_when = %#v, want list", searchStatus["omit_when"])
	}

	if !containsYAMLString(omitWhen, "not_applicable") {
		t.Fatalf("search_status.omit_when = %#v, want not_applicable", omitWhen)
	}
}

func loadYAMLMap(t *testing.T, path string) map[string]any {
	t.Helper()

	//nolint:gosec // 테스트는 리포지토리 내부의 고정 fixture 경로만 읽는다.
	raw, err := os.ReadFile(path)
	if err != nil {
		t.Fatalf("ReadFile(%q) error = %v", path, err)
	}

	var value map[string]any

	if err := yaml.Unmarshal(raw, &value); err != nil {
		t.Fatalf("yaml.Unmarshal(%q) error = %v", path, err)
	}

	return value
}
