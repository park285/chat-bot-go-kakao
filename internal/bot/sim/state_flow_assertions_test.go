package sim

import (
	"errors"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

func assertSimPromptMessages(t *testing.T, messages []cliproxy.Message) {
	t.Helper()

	if len(messages) != 9 {
		t.Fatalf("Compose() messages len = %d, want 9: %#v", len(messages), messages)
	}

	assertSimInstructionPrefix(t, messages)
	assertSimDynamicContext(t, messages)
	assertSimPromptTail(t, messages)
}

func assertSimInstructionPrefix(t *testing.T, messages []cliproxy.Message) {
	t.Helper()

	if messages[0].Role != messageRoleSystem || messages[0].Content != "sim system" || messages[1].Role != messageRoleDeveloper || messages[1].Content != "sim developer" || messages[2].Role != messageRoleDeveloper || messages[2].Content != "final rules" {
		t.Fatalf("Compose() instruction messages = %#v, want invariant then developer prefix", messages[:3])
	}
}

func assertSimDynamicContext(t *testing.T, messages []cliproxy.Message) {
	t.Helper()

	if messages[3].Role != messageRoleUser || !strings.Contains(messages[3].Content, "14:30:00") || messages[4].Role != messageRoleUser || !strings.Contains(messages[4].Content, "location: Seoul") {
		t.Fatalf("Compose() dynamic context = %#v, want time and state as user data", messages[3:5])
	}
}

func assertSimPromptTail(t *testing.T, messages []cliproxy.Message) {
	t.Helper()

	if messages[5].Role != messageRoleUser || messages[6].Role != messageRoleAssistant || messages[7].Role != messageRoleUser || messages[8].Content != "go north" {
		t.Fatalf("Compose() tail messages = %#v, want session and user prompt", messages[5:])
	}
}

func assertStructuredSimPromptMessages(t *testing.T, messages []cliproxy.Message) {
	t.Helper()

	if len(messages) != 6 || messages[0].Content != "sim system\nstructured system" || messages[1].Role != messageRoleDeveloper || messages[2].Role != messageRoleDeveloper || messages[3].Role != messageRoleUser || messages[4].Role != messageRoleUser || messages[5].Role != messageRoleUser {
		t.Fatalf("structured Compose() messages = %#v, want canonical instruction prefix and user data", messages)
	}
}

func assertSimPromptValidationError(t *testing.T, err error) {
	t.Helper()

	var validationErr *promptValidationError

	if !errors.As(err, &validationErr) {
		t.Fatalf("Compose() error = %v, want promptValidationError", err)
	}
}

func assertSimDynamicSentinels(t *testing.T, messages []cliproxy.Message, sentinels []string) {
	t.Helper()

	for _, message := range messages {
		if message.Role == messageRoleSystem || message.Role == messageRoleDeveloper {
			for _, sentinel := range sentinels {
				if strings.Contains(message.Content, sentinel) {
					t.Fatalf("instruction message contains dynamic sentinel %q: %#v", sentinel, message)
				}
			}
		}
	}

	for _, sentinel := range sentinels {
		found := false

		for _, message := range messages {
			if strings.Contains(message.Content, sentinel) {
				found = true

				if message.Role != messageRoleUser {
					t.Fatalf("sentinel %q role = %q, want user", sentinel, message.Role)
				}
			}
		}

		if !found {
			t.Fatalf("sentinel %q missing from prompt bundle", sentinel)
		}
	}
}

func assertGeneratedSimulationState(t *testing.T, got, prev simstate.SimState) {
	t.Helper()

	if got.Session.Turn != prev.Session.Turn+1 || got.Protagonist.Name != "Bora" || got.Protagonist.Class != prev.Protagonist.Class {
		t.Fatalf("generateSimulationStateUpdate() = %#v, want hydrated next state", got)
	}
}

func requireStateUpdateMessages(t *testing.T, requests []*cliproxy.CompletionRequest) []cliproxy.Message {
	t.Helper()

	if len(requests) != 1 || requests[0].CacheKey != "cache-key:sim:state-update" || requests[0].AllowWebSearch {
		t.Fatalf("generator request = %#v, want state update cache key without web search", requests)
	}

	messages := requests[0].Messages

	if len(messages) != 3 || messages[0].Role != messageRoleSystem || messages[1].Role != messageRoleDeveloper || messages[2].Role != messageRoleUser {
		t.Fatalf("state update messages = %#v, want system/developer/user", messages)
	}

	return messages
}

func assertStateUpdateDataRoles(t *testing.T, messages []cliproxy.Message, action, narrative string) {
	t.Helper()

	for _, message := range messages[:2] {
		if strings.Contains(message.Content, action) || strings.Contains(message.Content, narrative) {
			t.Fatalf("state update instruction message contains dynamic data: %#v", message)
		}
	}

	if !strings.Contains(messages[2].Content, action) || !strings.Contains(messages[2].Content, narrative) {
		t.Fatalf("state update user message = %#v, want action and narrative", messages[2])
	}
}
