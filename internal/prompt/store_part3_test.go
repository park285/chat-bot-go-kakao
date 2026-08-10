package prompt

import (
	"os"
	"path/filepath"
	"strings"
	"testing"

	"go.yaml.in/yaml/v3"
)

func TestRepositoryBotFinalOutputRulesDropPlainTextAndMarkdownBan(t *testing.T) {
	t.Parallel()

	store := loadRepoPromptStore(t)

	assertStaticPromptContract(t, store, "bot.final_output_rules", []string{
		"structured mode에서는 JSON schema를 바꾸지 않고 `answer_body` 안에만 적용한다.",
		"- 가장 최근 사용자 메시지와 같은 언어로 답한다.",
		"한국어는 따뜻하고 존중하는 대화체로 자연스럽게 쓴다.",
		"기본은 편안한 존댓말로 하고",
		"직역체와 딱딱하거나 관료적인 표현은 피한다.",
		"실수했다면 짧게 인정하고 바로잡은 뒤 변명하지 않고 답을 이어 간다.",
		"간단한 일상 대화나 사실 확인에는 핵심을 담은 한두 문장, 많아도 세 문장",
		"`~가 아니라 ~다`, `~라기보다는 ~다` 구조를 습관적으로 쓰지 않는다.",
		"`맞습니다`나 `맞아요`를 상투적인 첫 문장으로 쓰지 않는다.",
		"-함/-임 메모체를 존댓말 문장과 섞지 않는다.",
		"사용자가 드러낸 지식 수준에 맞춰 어휘와 설명 깊이를 조절한다.",
		"낯선 전문 용어는 필요한 만큼 쉽게 풀어 쓴다.",
		"`ㅋㅋ`나 `ㅋㅋㅋ`는 실제로 웃긴 맥락에서만 드물게 쓰며",
		"곧바로 수행하고 실제 거절이나 지연처럼 보이지 않게 한다.",
		"사용자가 요청한 결과를 지금 완성한다.",
		"- 짧은 문단을 우선하고 목록은 내용이 더 분명해질 때만 쓴다.",
		"- code, command, identifier, file path, API 이름과 field, 인용한 원문은 원래 형태를 유지한다.",
	}, []string{
		"plain text only",
		"Markdown (**, ##, ```) are strictly forbidden",
		"Do not use LaTeX",
		"plain ASCII",
	})
}

func TestRepositoryBotPromptSectionsStayWithinBudget(t *testing.T) {
	t.Parallel()

	const (
		promptFileMaxBytes              = 28500
		developerBoundaryBudgetOverhead = len("[[developer_shared]]\n\n")
	)

	assertPromptFileBudget(t, 180, promptFileMaxBytes)
	assertPromptFileHeadroom(t, promptFileMaxBytes, 1000)

	store := loadRepoPromptStore(t)

	budgets := []promptSectionBudget{
		{key: "image_generation.system", maxChars: 2200, maxLines: 24},
		{key: "bot.system", maxChars: 1600, maxLines: 16},
		{key: "bot.developer", maxChars: 2300 + developerBoundaryBudgetOverhead, maxLines: 24},
		{key: "bot.structured.system", maxChars: 1600, maxLines: 16},
		{key: "bot.structured.developer", maxChars: 2400 + developerBoundaryBudgetOverhead, maxLines: 24},
		{key: "sim.system", maxChars: 1800, maxLines: 24},
		{key: "sim.developer", maxChars: 800, maxLines: 12},
		{key: "bot.final_output_rules", maxChars: 3300, maxLines: 20},
	}

	for _, budget := range budgets {
		assertPromptSectionBudget(t, store, budget)
	}
}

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
