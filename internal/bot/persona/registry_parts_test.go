package persona_test

import (
	"strings"
	"testing"
)

func TestRegistryDeveloperPartsPreserveInternalBlankParagraphs(t *testing.T) {
	t.Parallel()

	developer, structuredDeveloper := repoDefaultDevelopers(t)
	registry := repoRegistry(t)
	store := repoPersonaStore(t)

	_, developerTail, found := strings.Cut(developer, "\n\n")
	if !found {
		t.Fatal("bot.developer has no identity/shared separator")
	}

	_, structuredTail, found := strings.Cut(structuredDeveloper, "\n\n")
	if !found {
		t.Fatal("bot.structured.developer has no identity/shared separator")
	}

	for _, id := range []string{idSosuke, idMiku} {
		t.Run(id, func(t *testing.T) {
			t.Parallel()

			key := "persona." + id + ".anchor"

			anchor, err := store.Static(key)
			if err != nil {
				t.Fatalf("Static(%q) = %v, want nil", key, err)
			}

			wantIdentity := strings.TrimSpace(anchor)

			gotDeveloper, ok := registry.Developer(id)
			if !ok {
				t.Fatalf("Developer(%q) = (_, %v), want (_, true)", id, ok)
			}

			if gotDeveloper.Identity != wantIdentity {
				t.Fatalf("Developer(%q).Identity = %q, want %q", id, gotDeveloper.Identity, wantIdentity)
			}

			if gotDeveloper.Shared != developerTail {
				t.Fatalf("Developer(%q).Shared = %q, want %q", id, gotDeveloper.Shared, developerTail)
			}

			gotStructured, ok := registry.StructuredDeveloper(id)
			if !ok {
				t.Fatalf("StructuredDeveloper(%q) = (_, %v), want (_, true)", id, ok)
			}

			if gotStructured.Identity != wantIdentity {
				t.Fatalf("StructuredDeveloper(%q).Identity = %q, want %q", id, gotStructured.Identity, wantIdentity)
			}

			if gotStructured.Shared != structuredTail {
				t.Fatalf("StructuredDeveloper(%q).Shared = %q, want %q", id, gotStructured.Shared, structuredTail)
			}
		})
	}
}
