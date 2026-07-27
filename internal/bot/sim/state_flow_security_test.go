package sim

import (
	"bytes"
	"log/slog"
	"strings"
	"testing"

	sharedjson "github.com/park285/shared-go/pkg/json"
	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

func TestCompactSimulationSanitizesRejectedSessionAndHistoryContent(t *testing.T) {
	t.Parallel()

	const sentinel = "SIM_COMPACTION_CHAT_SENTINEL"

	state := simTestState()

	rawState, err := sharedjson.Marshal(state)
	if err != nil {
		t.Fatalf("json.Marshal(state) error = %v", err)
	}

	guard := &simTestGuard{blockedSubstring: sentinel, decision: promptguard.DecisionReview}
	generator := &simTestGenerator{result: cliproxy.CompletionResult{Text: string(rawState)}}

	var logs bytes.Buffer

	ctrl := Controller{Deps: Deps{
		Runtime:   &simTestRuntime{},
		Generator: generator,
		Guard:     guard,
		Logger:    slog.New(slog.NewTextHandler(&logs, nil)),
		Prompts:   simTestPrompts(t),
		SimSessions: &simTestSessionStore{sess: session.Session{
			Summary: sentinel,
			Turns:   []session.Turn{{Role: messageRoleUser, Content: sentinel}},
		}},
		SimHistory: &simTestHistoryStore{records: []simstate.TurnRecord{{Reason: sentinel, State: state}}},
	}}

	checkpoint, err := ctrl.compactSimulation(t.Context(), &types.MessageContext{RoomID: testRoom, ThreadID: testThread, UserID: messageRoleUser}, &state, "safe reason")
	if err != nil || checkpoint == nil {
		t.Fatalf("compactSimulation() = (%#v, %v), want checkpoint/nil", checkpoint, err)
	}

	if len(generator.reqs) != 1 {
		t.Fatalf("generator requests = %d, want 1", len(generator.reqs))
	}

	userPrompt := generator.reqs[0].Messages[2].Content
	if strings.Contains(userPrompt, sentinel) || !strings.Contains(userPrompt, omittedSimChatContent) {
		t.Fatalf("sanitized compaction prompt = %q", userPrompt)
	}

	if strings.Contains(logs.String(), sentinel) {
		t.Fatalf("rejected compaction content leaked to logs: %s", logs.String())
	}

	foundChatLogCheck := false

	for _, request := range guard.requests {
		if request.Source == promptguard.SourceChatLog {
			foundChatLogCheck = true

			if request.Enforcement != promptguard.EnforcementPersistent {
				t.Fatalf("chat-log request = %#v", request)
			}
		}
	}

	if !foundChatLogCheck {
		t.Fatal("compaction did not check chat-log fields")
	}
}

func TestSimulationPromptFiltersPersistentSessionContext(t *testing.T) {
	t.Parallel()

	const rejected = "SIM_SESSION_REVIEW_SENTINEL"

	guard := &simTestGuard{blockedSubstring: rejected, decision: promptguard.DecisionReview}
	composer := newSimPromptComposer(simTestPrompts(t), guard, nil)
	state := simTestState()

	messages, err := composer.Compose(&state, session.Session{
		Summary: rejected,
		Turns: []session.Turn{
			{Role: messageRoleUser, Content: "safe prior turn"},
			{Role: messageRoleAssistant, Content: rejected},
		},
	}, "current turn")
	if err != nil {
		t.Fatalf("Compose() error = %v", err)
	}

	for _, message := range messages {
		if strings.Contains(message.Content, rejected) {
			t.Fatalf("Compose() retained rejected session context: %#v", message)
		}
	}

	persistentChecks := 0

	for _, request := range guard.requests {
		if request.Source != promptguard.SourceSessionContext {
			continue
		}

		persistentChecks++

		if request.Enforcement != promptguard.EnforcementPersistent {
			t.Fatalf("session request = %#v, want persistent enforcement", request)
		}
	}

	if persistentChecks != 3 {
		t.Fatalf("session checks = %d, want 3", persistentChecks)
	}
}

func TestSimulationPromptBundleIncludesAssistantDataInGuardInput(t *testing.T) {
	t.Parallel()

	const assistantData = "SIM_ASSISTANT_GUARD_SENTINEL"

	guard := &simTestGuard{}
	composer := &simPromptComposer{guard: guard}

	err := composer.validatePromptBundle([]cliproxy.Message{
		{Role: messageRoleSystem, Content: "invariant"},
		{Role: messageRoleDeveloper, Content: "developer"},
		{Role: messageRoleAssistant, Content: assistantData},
	})
	if err != nil {
		t.Fatalf("validatePromptBundle() error = %v", err)
	}

	for _, request := range guard.requests {
		if request.Source == promptguard.SourcePromptBundle && strings.Contains(request.Text, assistantData) {
			return
		}
	}

	t.Fatal("assistant session data was omitted from prompt-bundle guard input")
}

func TestSimulationGenerationProtectionBlocksCanonicalInstructionOutput(t *testing.T) {
	protected := strings.Repeat("canonical simulation policy token ", 12)
	prompts := simTestPromptsWithSystem(t, protected)
	meta := &types.MessageContext{RoomID: testRoom, ThreadID: testThread, UserID: messageRoleUser}
	state := simTestState()

	t.Run("narrative", func(t *testing.T) {
		runtime := &simTestRuntime{}
		ctrl := Controller{Deps: Deps{
			Runtime: runtime, Generator: &simTestGenerator{result: cliproxy.CompletionResult{Text: protected}}, Guard: &simTestGuard{},
			Prompts: prompts, Metrics: &simTestMetrics{},
		}}

		_, ok := ctrl.generateSimulationNarrative(t.Context(), meta, &simulationTurnState{state: state, hasState: true}, session.Session{}, "go", parse.CommandSimAction)
		if ok || len(runtime.answerBlocked) != 1 {
			t.Fatalf("generateSimulationNarrative() ok=%v blocked=%#v", ok, runtime.answerBlocked)
		}
	})

	t.Run("rendered narrative", func(t *testing.T) {
		runtime := &simTestRuntime{renderAnswerFunc: func(string) string { return protected }}
		ctrl := Controller{Deps: Deps{
			Runtime: runtime, Generator: &simTestGenerator{result: cliproxy.CompletionResult{Text: "safe raw narrative"}}, Guard: &simTestGuard{},
			Prompts: prompts, Metrics: &simTestMetrics{},
		}}

		_, ok := ctrl.generateSimulationNarrative(t.Context(), meta, &simulationTurnState{state: state, hasState: true}, session.Session{}, "go", parse.CommandSimAction)
		if ok || len(runtime.answerBlocked) != 1 {
			t.Fatalf("generateSimulationNarrative() ok=%v blocked=%#v", ok, runtime.answerBlocked)
		}
	})

	t.Run("state update", func(t *testing.T) {
		var logs bytes.Buffer

		ctrl := Controller{Deps: Deps{
			Runtime: &simTestRuntime{}, Generator: &simTestGenerator{result: cliproxy.CompletionResult{Text: protected}}, Guard: &simTestGuard{},
			Prompts: prompts, Logger: slog.New(slog.NewTextHandler(&logs, nil)),
		}}

		_, ok := ctrl.generateSimulationStateUpdate(t.Context(), meta, &state, "go", "narrative")
		if ok {
			t.Fatal("generateSimulationStateUpdate() ok = true, want protected-output rejection")
		}

		if strings.Contains(logs.String(), protected) {
			t.Fatalf("protected instruction leaked to logs: %s", logs.String())
		}
	})

	t.Run("checkpoint", func(t *testing.T) {
		ctrl := Controller{Deps: Deps{
			Runtime: &simTestRuntime{}, Generator: &simTestGenerator{result: cliproxy.CompletionResult{Text: protected}}, Guard: &simTestGuard{},
			Prompts: prompts,
		}}

		checkpoint, err := ctrl.compactSimulation(t.Context(), meta, &state, "manual_save")
		if err == nil || checkpoint != nil {
			t.Fatalf("compactSimulation() = (%#v, %v), want nil/error", checkpoint, err)
		}
	})
}
