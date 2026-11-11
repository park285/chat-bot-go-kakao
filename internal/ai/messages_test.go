package ai

import (
	"slices"
	"strings"
	"testing"
)

func TestSingleSystemConversationNormalizesLayeredMessages(t *testing.T) {
	t.Parallel()

	system, turns, err := SingleSystemConversation([]Message{
		{Role: MessageRoleSystem, Content: "invariant", CacheBreakpoint: true},
		{Role: MessageRoleDeveloper, Content: "developer"},
		{Role: " User ", Content: "  first  ", CacheBreakpoint: true},
		{Role: "ASSISTANT", Content: "prior"},
		{Role: MessageRoleAssistant, Content: "   "},
		{Role: MessageRoleUser, Content: "question"},
	})
	if err != nil {
		t.Fatalf("SingleSystemConversation() error = %v", err)
	}

	if system.Role != MessageRoleSystem || !system.CacheBreakpoint ||
		!strings.Contains(system.Content, "invariant") || !strings.Contains(system.Content, "developer") {
		t.Fatalf("system = %+v, want one flattened instruction that keeps the cache breakpoint", system)
	}

	want := []Message{
		{Role: MessageRoleUser, Content: "first", CacheBreakpoint: true},
		{Role: MessageRoleAssistant, Content: "prior"},
		{Role: MessageRoleUser, Content: "question"},
	}
	if !slices.Equal(turns, want) {
		t.Fatalf("turns = %+v, want %+v", turns, want)
	}
}

func TestSingleSystemConversationWithoutInstructions(t *testing.T) {
	t.Parallel()

	system, turns, err := SingleSystemConversation([]Message{{Role: MessageRoleUser, Content: "question"}})
	if err != nil || system != (Message{}) || len(turns) != 1 {
		t.Fatalf("SingleSystemConversation() = (%+v, %+v, %v), want empty system and one turn", system, turns, err)
	}
}

func TestSingleSystemConversationRejectsInvalidConversations(t *testing.T) {
	t.Parallel()

	user := Message{Role: MessageRoleUser, Content: "question"}

	for name, tc := range map[string]struct {
		messages []Message
		want     string
	}{
		"no turns":                  {messages: []Message{{Role: MessageRoleSystem, Content: "rules"}}, want: "no user or assistant message"},
		"blank turns only":          {messages: []Message{{Role: MessageRoleUser, Content: "  "}}, want: "no user or assistant message"},
		"assistant last":            {messages: []Message{user, {Role: MessageRoleAssistant, Content: "prefill"}}, want: "must end with a user message"},
		"unsupported role":          {messages: []Message{{Role: "tool", Content: "result"}, user}, want: `unsupported message role "tool"`},
		"instruction after history": {messages: []Message{user, {Role: MessageRoleSystem, Content: "late"}, user}, want: "invalid instruction sequence"},
	} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			if _, _, err := SingleSystemConversation(tc.messages); err == nil || !strings.Contains(err.Error(), tc.want) {
				t.Fatalf("SingleSystemConversation() error = %v, want containing %q", err, tc.want)
			}
		})
	}
}

func TestInlineImageMIMEType(t *testing.T) {
	t.Parallel()

	got, err := InlineImageMIMEType(ImageGenerationInputImage{Data: []byte("bytes"), MIMEType: " Image/PNG "})
	if err != nil || got != "Image/PNG" {
		t.Fatalf("InlineImageMIMEType() = (%q, %v), want trimmed MIME type in its original case", got, err)
	}

	for name, image := range map[string]ImageGenerationInputImage{
		"url only":       {URL: "https://example.test/image.png", MIMEType: "image/png"},
		"non-image MIME": {Data: []byte("bytes"), MIMEType: "application/pdf"},
		"missing MIME":   {Data: []byte("bytes")},
	} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			if got, err := InlineImageMIMEType(image); err == nil {
				t.Fatalf("InlineImageMIMEType() = %q, want error", got)
			}
		})
	}
}
