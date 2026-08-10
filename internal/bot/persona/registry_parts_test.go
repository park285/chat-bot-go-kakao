package persona_test

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/persona"
)

func TestRegistryDeveloperPartsPreserveInternalBlankParagraphs(t *testing.T) {
	t.Parallel()

	developer, structuredDeveloper := repoDefaultDevelopers(t)
	registry := repoRegistry(t)
	store := repoPersonaStore(t)

	developerParts, err := persona.ParseDeveloperParts(developer)
	if err != nil {
		t.Fatalf("ParseDeveloperParts(bot.developer) = %v, want nil", err)
	}

	structuredParts, err := persona.ParseDeveloperParts(structuredDeveloper)
	if err != nil {
		t.Fatalf("ParseDeveloperParts(bot.structured.developer) = %v, want nil", err)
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

			if gotDeveloper.Shared != developerParts.Shared {
				t.Fatalf("Developer(%q).Shared = %q, want %q", id, gotDeveloper.Shared, developerParts.Shared)
			}

			gotStructured, ok := registry.StructuredDeveloper(id)
			if !ok {
				t.Fatalf("StructuredDeveloper(%q) = (_, %v), want (_, true)", id, ok)
			}

			if gotStructured.Identity != wantIdentity {
				t.Fatalf("StructuredDeveloper(%q).Identity = %q, want %q", id, gotStructured.Identity, wantIdentity)
			}

			if gotStructured.Shared != structuredParts.Shared {
				t.Fatalf("StructuredDeveloper(%q).Shared = %q, want %q", id, gotStructured.Shared, structuredParts.Shared)
			}
		})
	}
}
