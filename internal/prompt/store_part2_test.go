package prompt

import (
	"os"
	"path/filepath"
	"strings"
	"testing"

	"gopkg.in/yaml.v3"
)

func TestRepositoryPromptRequiredKeysRemainAvailable(t *testing.T) {
	t.Parallel()

	store := loadRepoPromptStore(t)

	requiredKeys := []string{
		"image_generation.system", "image_generation.rewrite_system", "image_generation.grounding_classifier_system", "image_generation.grounding_system",
		"bot.system", "bot.final_output_rules", "bot.time_context",
		"bot.user.context", "bot.user.constraints", "bot.user.desired_output",
		"bot.memory.header", "bot.memory.item", "bot.memory.item_with_body",
		"bot.structured.system", "bot.structured.time_context", "bot.structured.user.context", "bot.structured.user.constraints", "bot.structured.user.desired_output",
		"sim.system", "sim.final_output_rules", "sim.time_context", "sim.structured.system", "sim.structured.time_context", "sim.state.header", "sim.state.item",
		"sim.save.system", "sim.save.user", "sim.state_update.system", "sim.state_update.user",
		"memory.extract.system", "memory.extract.user",
	}

	if err := store.Require(requiredKeys...); err != nil {
		t.Fatalf("Require() error = %v", err)
	}
}

func TestRepositoryBotUserConstraintsUsePositiveClaimContract(t *testing.T) {
	t.Parallel()

	store := loadRepoPromptStore(t)

	assertStaticPromptContract(t, store, "bot.user.constraints", []string{
		"Answer the user's actual request directly.",
		"For claim evaluation, answer the claim as stated.",
		"When the claim is mostly right, affirm it plainly and add the useful nuance.",
		"Use caveats only when they correct a real misunderstanding or materially change the answer.",
	}, []string{
		"Do not rebut a stronger claim the user did not make.",
		"start with the main judgment",
		"reflexive balance",
		"forcing counterbalance",
	})
}

func TestRepositoryBotStructuredPromptsUsePositiveContract(t *testing.T) {
	t.Parallel()

	store := loadRepoPromptStore(t)

	assertStaticPromptContract(t, store, "bot.structured.system", []string{
		"Start `answer_body` with the direct answer.",
		"For claim evaluation, answer the claim as stated.",
		"When the claim is mostly right, affirm it plainly and add the useful nuance.",
		"Use caveats only when they correct a real misunderstanding or materially change the answer.",
		"`answer_body` contains only the answer body itself.",
		"Keep timestamps, search tags, section headers, XML tags, Markdown fences, wrapper text, and source lists in their schema fields or omit them.",
	}, []string{
		"Don't hedge before answering",
		"Don't inflate the user's claim",
		"Do not include timestamps",
		"not with filler openings",
		"just to create balance",
	})

	assertStructuredTimeContextPrompt(t, store, "bot.structured.time_context")
	assertStructuredTimeContextPrompt(t, store, "sim.structured.time_context")

	assertStaticPromptContract(t, store, "bot.structured.user.constraints", []string{
		"Keep the response natural and concise while following the response schema exactly.",
		"For claim evaluation, answer the claim as stated.",
		"When the claim is mostly right, affirm it plainly and add the useful nuance.",
	}, []string{
		"answer the claim the user actually made",
		"forcing counterbalance",
	})
}

func TestRepositoryBotUserExamplesAreRemoved(t *testing.T) {
	t.Parallel()

	store := loadRepoPromptStore(t)

	if _, err := store.Static("bot.user.examples"); err == nil {
		t.Fatal("bot.user.examples exists, want few-shot prompt key removed")
	}
}

type promptSectionBudget struct {
	key      string
	maxChars int
	maxLines int
}

func assertStaticPromptContract(t *testing.T, store *Store, key string, wants, unwanted []string) string {
	t.Helper()

	text := mustStaticPrompt(t, store, key)
	assertContainsAll(t, text, wants)
	assertContainsNone(t, text, unwanted, key)

	return text
}

func mustStaticPrompt(t *testing.T, store *Store, key string) string {
	t.Helper()

	text, err := store.Static(key)
	if err != nil {
		t.Fatalf("Static(%q) error = %v", key, err)
	}

	return text
}

func assertPromptFileBudget(t *testing.T, maxLines, maxChars int) {
	t.Helper()

	path := repoPromptPath(t)

	//nolint:gosec // 테스트는 리포지토리 내부의 고정 prompt fixture 경로만 읽는다.
	raw, err := os.ReadFile(path)
	if err != nil {
		t.Fatalf("ReadFile(%q) error = %v", path, err)
	}

	if got := promptLineCount(string(raw)); got > maxLines {
		t.Fatalf("configs/prompts.ko.yml has %d lines, want <= %d", got, maxLines)
	}

	if got := len(raw); got > maxChars {
		t.Fatalf("configs/prompts.ko.yml has %d chars, want <= %d", got, maxChars)
	}
}

func assertPromptSectionBudget(t *testing.T, store *Store, budget promptSectionBudget) {
	t.Helper()

	text := mustStaticPrompt(t, store, budget.key)

	if got := len(text); got > budget.maxChars {
		t.Errorf("%s has %d chars, want <= %d", budget.key, got, budget.maxChars)
	}

	if got := promptLineCount(text); got > budget.maxLines {
		t.Errorf("%s has %d lines, want <= %d", budget.key, got, budget.maxLines)
	}
}

func assertStructuredTimeContextPrompt(t *testing.T, store *Store, key string) {
	t.Helper()

	assertStaticPromptContract(t, store, key, []string{
		"Private",
	}, []string{
		"Keep the timestamp out",
		"Do not include the timestamp itself in answer_body.",
	})
}

func assertContainsAll(t *testing.T, haystack string, wants []string) {
	t.Helper()

	for _, want := range wants {
		if !strings.Contains(haystack, want) {
			t.Fatalf("missing %q", want)
		}
	}
}

func assertContainsNone(t *testing.T, haystack string, unwanted []string, label string) {
	t.Helper()

	for _, banned := range unwanted {
		if strings.Contains(haystack, banned) {
			t.Fatalf("%s should not contain %q", label, banned)
		}
	}
}

func promptLineCount(text string) int {
	if text == "" {
		return 0
	}

	return strings.Count(text, "\n") + 1
}

func TestRepositorySimSystemPromptDropsKakaoHeadingSyntax(t *testing.T) {
	t.Parallel()

	path := filepath.Join("..", "..", "configs", "prompts.ko.yml")

	store, err := NewStoreFromPath(path)
	if err != nil {
		t.Fatalf("NewStoreFromPath() error = %v", err)
	}

	systemPrompt, err := store.Static("sim.system")
	if err != nil {
		t.Fatalf("Static() error = %v", err)
	}

	for _, want := range []string{
		"You are running a world simulation.",
		"Stay within the simulated world.",
	} {
		if !strings.Contains(systemPrompt, want) {
			t.Fatalf("sim.system missing %q", want)
		}
	}

	for _, banned := range []string{
		"For section labels in KakaoTalk, use short label lines or bold text.",
		"If you use bold, keep the bold span short and self-contained.",
		"If a Korean particle or suffix would immediately follow bold text, insert a space or rewrite the sentence so the bold span ends cleanly.",
		"Avoid Markdown heading syntax",
		"prefer ## headings",
		"### headings",
		"##현재 상태",
	} {
		if strings.Contains(systemPrompt, banned) {
			t.Fatalf("sim.system should not contain %q", banned)
		}
	}
}

func TestRepositoryBotTimeContextPromptExists(t *testing.T) {
	t.Parallel()

	path := filepath.Join("..", "..", "configs", "prompts.ko.yml")

	store, err := NewStoreFromPath(path)
	if err != nil {
		t.Fatalf("NewStoreFromPath() error = %v", err)
	}

	rendered, err := store.Render("bot.time_context", map[string]string{"currentTime": "18:11:18"})
	if err != nil {
		t.Fatalf("Render() error = %v", err)
	}

	for _, want := range []string{
		"Private KST time context: 18:11:18.",
		"The final answer starts with user-facing answer text.",
	} {
		if !strings.Contains(rendered, want) {
			t.Fatalf("bot.time_context missing %q", want)
		}
	}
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
