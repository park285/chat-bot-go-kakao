package persona_test

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/persona"
)

func TestRegistryDeveloperPartsPreserveInternalBlankParagraphs(t *testing.T) {
	t.Parallel()

	registry := repoRegistry(t)
	store := repoPersonaStore(t)

	structuredParts, err := persona.ParseDeveloperParts(repoStructuredDeveloper(t))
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
