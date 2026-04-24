package prompt

import (
	"path/filepath"
	"runtime"
	"testing"
)

func TestRepoImageGenerationSystemPromptFollowsImageCreatorRules(t *testing.T) {
	t.Parallel()

	assertRepoImagePromptContract(t, "image_generation.system", []string{
		"latest request",
		"source of truth",
		"Keep underspecified areas underspecified.",
		"Do not fill gaps with generic cinematic detail.",
		"plain text",
	}, []string{
		"If the user request is brief, enrich it into a full scene description.",
		"Automatically enhance lighting, composition, texture, and mood.",
		"Politely decline inappropriate or harmful image requests.",
		"Do not automatically expand a short request into a fuller scene description.",
		"Do not add new creative facts, camera or lens details, lighting language, quality language, negative prompts, safety disclaimers, or decorative prompt scaffolding unless the user clearly asked for them.",
		"Do not add moderation-style warnings, refusals, or alternative suggestions inside the prompt.",
	})
}

func TestRepoImageRewritePromptFollowsImageCreatorRules(t *testing.T) {
	t.Parallel()

	assertRepoImagePromptContract(t, "image_generation.rewrite_system", []string{
		"You rewrite a user's image request into one concise English prompt for a downstream image model.",
		"Keep exact rendered text",
		"Keep underspecified areas underspecified.",
		"conversation context",
		"grounding already supplied",
		"one English prompt as plain text",
	}, []string{
		"Automatically enhance lighting, composition, texture, and mood.",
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
