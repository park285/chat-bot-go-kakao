package sim

import (
	"strconv"
	"strings"
	"testing"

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
