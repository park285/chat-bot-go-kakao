package prompt

import (
	"path/filepath"
	"runtime"
	"strings"
	"testing"
)

func TestRepoImageGenerationSystemPromptFollowsImageCreatorRules(t *testing.T) {
	t.Parallel()

	store := loadRepoPromptStore(t)

	text, err := store.Static("image_generation.system")
	if err != nil {
		t.Fatalf("Static() error = %v", err)
	}

	requirePromptContains(t, text, "Treat the user's latest request as the source of truth.")
	requirePromptContains(t, text, "Keep underspecified areas underspecified.")
	requirePromptContains(t, text, "Do not automatically expand a short request into a fuller scene description.")
	requirePromptContains(t, text, "Do not add moderation-style warnings, refusals, or alternative suggestions inside the prompt.")

	requirePromptNotContains(t, text, "If the user request is brief, enrich it into a full scene description.")
	requirePromptNotContains(t, text, "Automatically enhance lighting, composition, texture, and mood.")
	requirePromptNotContains(t, text, "Politely decline inappropriate or harmful image requests.")
}

func TestRepoImageRewritePromptFollowsImageCreatorRules(t *testing.T) {
	t.Parallel()

	store := loadRepoPromptStore(t)

	text, err := store.Static("image_generation.rewrite_system")
	if err != nil {
		t.Fatalf("Static() error = %v", err)
	}

	requirePromptContains(t, text, "You rewrite a user's image request into one concise English prompt for a downstream image model.")
	requirePromptContains(t, text, "Keep exact rendered text, spelling, capitalization, punctuation, and line breaks when the user asks for text in the image.")
	requirePromptContains(t, text, "Keep underspecified areas underspecified.")
	requirePromptContains(t, text, "Return only one final image prompt in English. No markdown, no bullets, no JSON.")
}

func TestRepoGroundingPromptPreservesIntentWithoutExtraScaffolding(t *testing.T) {
	t.Parallel()

	store := loadRepoPromptStore(t)

	text, err := store.Static("image_generation.grounding_system")
	if err != nil {
		t.Fatalf("Static() error = %v", err)
	}

	requirePromptContains(t, text, "Preserve the user's original request as the main prompt intent.")
	requirePromptContains(t, text, "Keep underspecified areas underspecified.")
	requirePromptContains(t, text, "Do not add camera or lens details, lighting language, quality language, negative prompts, safety disclaimers, or extra scene embellishment not needed for recognition.")
	requirePromptContains(t, text, "Return only one final image prompt in English. No markdown, no bullets, no JSON.")
}

func loadRepoPromptStore(t *testing.T) *Store {
	t.Helper()

	_, filename, _, ok := runtime.Caller(0)
	if !ok {
		t.Fatal("runtime.Caller() failed")
	}

	path := filepath.Join(filepath.Dir(filename), "..", "..", "configs", "prompts.ko.yml")

	store, err := NewStoreFromPath(path)
	if err != nil {
		t.Fatalf("NewStoreFromPath() error = %v", err)
	}

	return store
}

func requirePromptContains(t *testing.T, text, want string) {
	t.Helper()

	if !strings.Contains(text, want) {
		t.Fatalf("prompt = %q, want substring %q", text, want)
	}
}

func requirePromptNotContains(t *testing.T, text, unwanted string) {
	t.Helper()

	if strings.Contains(text, unwanted) {
		t.Fatalf("prompt = %q, want substring %q to be absent", text, unwanted)
	}
}
