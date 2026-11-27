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

	shared, err := persona.ValidateSharedDeveloper(repoStructuredDeveloper(t))
	if err != nil {
		t.Fatalf("ValidateSharedDeveloper(bot.structured.developer) = %v, want nil", err)
	}

	cases := []struct {
		name      string
		id        string
		configKey string
	}{
		{name: defaultConfigKey, id: persona.DefaultID, configKey: defaultConfigKey},
		{name: idSosuke, id: idSosuke, configKey: idSosuke},
		{name: idMiku, id: idMiku, configKey: idMiku},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			key := "persona." + tc.configKey + ".anchor"

			anchor, err := store.Static(key)
			if err != nil {
				t.Fatalf("Static(%q) = %v, want nil", key, err)
			}

			wantIdentity := strings.TrimSpace(anchor)

			gotStructured, ok := registry.StructuredDeveloper(tc.id)
			if !ok {
				t.Fatalf("StructuredDeveloper(%q) = (_, %v), want (_, true)", tc.id, ok)
			}

			if gotStructured.Identity != wantIdentity {
				t.Fatalf("StructuredDeveloper(%q).Identity = %q, want %q", tc.id, gotStructured.Identity, wantIdentity)
			}

			if gotStructured.Shared != shared {
				t.Fatalf("StructuredDeveloper(%q).Shared = %q, want %q", tc.id, gotStructured.Shared, shared)
			}
		})
	}
}
