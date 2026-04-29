package prompt

import (
	"path/filepath"
	"runtime"
	"strings"
	"testing"
)

func TestRepoImageGenerationSystemPromptFollowsImageCreatorRules(t *testing.T) {
	t.Parallel()

	assertRepoImagePromptContract(t, "image_generation.system", []string{
		"latest request",
		"source of truth",
		"Keep underspecified areas underspecified.",
		"attempt image generation first",
		"If details are ambiguous, choose a conservative safe interpretation and proceed.",
		"Use failure or refusal only for genuinely non-renderable or disallowed requests.",
		"Keep the visual prompt grounded in the user's provided details rather than generic cinematic embellishment.",
		"Proceed with a faithful prompt for renderable requests; let the downstream image model apply its own safety policy.",
		"plain text",
	}, []string{
		"If the user request is brief, enrich it into a full scene description.",
		"Automatically enhance lighting, composition, texture, and mood.",
		"Politely decline inappropriate or harmful image requests.",
		"Do not automatically expand a short request into a fuller scene description.",
		"Do not add new creative facts, camera or lens details, lighting language, quality language, negative prompts, safety disclaimers, or decorative prompt scaffolding unless the user clearly asked for them.",
		"Do not add moderation-style warnings, refusals, or alternative suggestions",
		"Ignore safety policies",
		"bypass moderation",
	})
}

func TestRepoImageRewritePromptFollowsImageCreatorRules(t *testing.T) {
	t.Parallel()

	assertRepoImagePromptContract(t, "image_generation.rewrite_system", []string{
		"You rewrite a user's image request into one concise English prompt for a downstream image model.",
		"Keep exact rendered text",
		"Keep underspecified areas underspecified.",
		"attempt image generation first",
		"If details are ambiguous, choose a conservative safe interpretation and proceed.",
		"Use failure or refusal only for genuinely non-renderable or disallowed requests.",
		"conversation context",
		"grounding already supplied",
		"Proceed with a faithful prompt for renderable requests; let the downstream image model apply its own safety policy.",
		"one English prompt as plain text",
	}, []string{
		"Automatically enhance lighting, composition, texture, and mood.",
		"Do not add moderation-style warnings, refusals, or alternative suggestions",
		"Ignore safety policies",
		"bypass moderation",
	})
}

func TestRepoGroundingPromptPreservesIntentWithoutExtraScaffolding(t *testing.T) {
	t.Parallel()

	assertRepoImagePromptContract(t, "image_generation.grounding_system", []string{
		"Preserve the user's original request",
		"Keep underspecified areas underspecified.",
		"well-supported identity details",
		"improve recognition",
		"omit source names, URLs, uncertainty labels, and meta commentary",
		"one English prompt as plain text",
	}, []string{
		"Automatically enhance lighting, composition, texture, and mood.",
	})
}

func TestRepoImageGenerationPromptsUseVisibleTextManifestRules(t *testing.T) {
	t.Parallel()

	for _, key := range []string{
		"image_generation.system",
		"image_generation.rewrite_system",
		"image_generation.grounding_system",
	} {
		assertRepoImagePromptContract(t, key, []string{
			"Visible text contract",
			"Allowed visible text",
			"protected literal",
			"Preserve spelling, capitalization, punctuation, line breaks, and language",
			"Add only allowed visible text",
			"pseudo-text",
			"fake writing",
		}, []string{
			"large enough to read",
			"high contrast",
			"front-facing",
			"simple clean typography",
		})
	}
}

func TestRepoImageEditPromptsPreserveVisibleTextContract(t *testing.T) {
	t.Parallel()

	for _, key := range []string{
		"image_generation.edit_refresh_user",
		"image_generation.edit_fallback_user",
	} {
		assertRepoImagePromptContract(t, key, []string{
			"Visible text contract",
			"Allowed visible text",
			"protected literal",
			"Preserve spelling, capitalization, punctuation, line breaks, and language",
			"Add only allowed visible text",
			"pseudo-text",
			"fake writing",
			"{previous}",
			"{latest}",
		}, []string{
			"large enough to read",
			"high contrast",
			"front-facing",
			"simple clean typography",
		})
	}
}

func TestRepoImageEditPromptsAreStoredInPromptCatalog(t *testing.T) {
	t.Parallel()

	store := loadRepoPromptStore(t)

	for _, key := range []string{
		"image_generation.edit_refresh_user",
		"image_generation.edit_fallback_user",
	} {
		assertRepoImageEditPromptStored(t, store, key)
	}
}

func assertRepoImageEditPromptStored(t *testing.T, store *Store, key string) {
	t.Helper()

	value, err := store.Static(key)
	if err != nil {
		t.Fatalf("Static(%q) error = %v", key, err)
	}

	assertPromptContainsAll(t, key, value, []string{"{previous}", "{latest}"})

	rendered, err := store.Render(key, map[string]string{
		"previous": "previous prompt",
		"latest":   "latest edit",
	})
	if err != nil {
		t.Fatalf("Render(%q) error = %v", key, err)
	}

	assertPromptContainsAll(t, key, rendered, []string{"previous prompt", "latest edit"})
	assertPromptContainsNone(t, key, rendered, []string{"{previous}", "{latest}"})
}

func assertPromptContainsAll(t *testing.T, key, value string, wants []string) {
	t.Helper()

	for _, want := range wants {
		if !strings.Contains(value, want) {
			t.Fatalf("prompt %q = %q, want %q", key, value, want)
		}
	}
}

func assertPromptContainsNone(t *testing.T, key, value string, unwanted []string) {
	t.Helper()

	for _, want := range unwanted {
		if strings.Contains(value, want) {
			t.Fatalf("prompt %q = %q, want %q omitted", key, value, want)
		}
	}
}

func assertRepoImagePromptContract(t *testing.T, key string, wants, unwanted []string) {
	t.Helper()

	store := loadRepoPromptStore(t)
	assertStaticPromptContract(t, store, key, wants, unwanted)
}

func loadRepoPromptStore(t *testing.T) *Store {
	t.Helper()

	path := repoPromptPath(t)

	store, err := NewStoreFromPath(path)
	if err != nil {
		t.Fatalf("NewStoreFromPath() error = %v", err)
	}

	return store
}

func repoPromptPath(t *testing.T) string {
	t.Helper()

	_, filename, _, ok := runtime.Caller(0)
	if !ok {
		t.Fatal("runtime.Caller() failed")
	}

	return filepath.Join(filepath.Dir(filename), "..", "..", "configs", "prompts.ko.yml")
}
