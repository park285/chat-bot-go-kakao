package sim

import (
	"strconv"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

func simTestPrompts(t *testing.T) *prompt.Store {
	t.Helper()

	return simTestPromptsWithSystem(t, "sim system")
}

func simTestPromptsWithSystem(t *testing.T, systemPrompt string) *prompt.Store {
	t.Helper()

	yaml := `
sim:
  system: "sim system"
  developer: "sim developer"
  final_output_rules: "final rules"
  time_context: "time {currentTime}"
  structured:
    system: "structured system"
    time_context: "structured time {currentTime}"
  state:
    header: "state header"
    item: "{label}: {value}"
  state_update:
    system: "state update system"
    developer: "state update developer"
    user: "state={state}; prompt={prompt}; narrative={narrative}; answer={answer}"
  save:
    system: "save system"
    developer: "save developer"
    user: "state={state}\nsession={session}\nhistory={history}\nreason={reason}"
`

	yaml = strings.Replace(yaml, `"sim system"`, strconv.Quote(systemPrompt), 1)

	store, err := prompt.NewStoreFromYAML(yaml)
	if err != nil {
		t.Fatalf("create prompt store: %v", err)
	}

	return store
}

func TestSimulationPromptsRemainExplicitNonCacheableBelowMinimumPrefix(t *testing.T) {
	t.Run("compaction", func(t *testing.T) {
		const variablePayload = "compaction variable payload"

		messages := buildSimulationCompactionMessages("base invariant", "save invariant", "save developer", variablePayload)

		assertNoSimulationCacheBreakpoint(t, messages, variablePayload)
	})

	t.Run("state update", func(t *testing.T) {
		const variablePayload = "state update variable payload"

		messages, failureLog, err := buildSimulationStateUpdateMessages(func(name string) (string, error) {
			switch name {
			case "sim.system":
				return "base invariant", nil
			case "sim.state_update.system":
				return "state update invariant", nil
			case "sim.state_update.developer":
				return "state update developer", nil
			default:
				return "", nil
			}
		}, variablePayload)
		if err != nil || failureLog != "" {
			t.Fatalf("buildSimulationStateUpdateMessages() = messages=%#v, failureLog=%q, error=%v", messages, failureLog, err)
		}

		assertNoSimulationCacheBreakpoint(t, messages, variablePayload)
	})
}

func assertNoSimulationCacheBreakpoint(t *testing.T, messages []cliproxy.Message, variablePayload string) {
	t.Helper()

	variableIndex := -1

	for i, message := range messages {
		if message.CacheBreakpoint {
			t.Fatalf("messages[%d].CacheBreakpoint = true, want explicit non-cacheable request", i)
		}

		if strings.Contains(message.Content, variablePayload) {
			variableIndex = i
		}
	}

	if variableIndex <= 1 {
		role := "<missing>"

		if variableIndex >= 0 {
			role = messages[variableIndex].Role
		}

		t.Fatalf("variable payload = index %d, role %q; want user after static instructions: %#v", variableIndex, role, messages)
	}

	if messages[variableIndex].Role != messageRoleUser {
		t.Fatalf("variable payload role = %q, want user: %#v", messages[variableIndex].Role, messages)
	}
}
