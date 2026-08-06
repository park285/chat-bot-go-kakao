package sim

import (
	"reflect"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type simTestMetrics struct {
	askAccepted          int
	templateFailures     int
	llmGenerations       int
	llmInputTokens       int
	llmCachedInputTokens int
}

func (m *simTestMetrics) ObserveBotAskAccepted() { m.askAccepted++ }

func (m *simTestMetrics) ObserveBotTemplateFailure() { m.templateFailures++ }

func (m *simTestMetrics) ObserveLLMGeneration(_ time.Duration, inputTokens, cachedInputTokens, _ int) {
	m.llmGenerations++

	m.llmInputTokens += inputTokens
	m.llmCachedInputTokens += cachedInputTokens
}

func TestSimCommandsQueueFullReplyQueueFull(t *testing.T) {
	t.Parallel()

	meta := &types.MessageContext{RoomID: "queue-room", ThreadID: testThread, UserID: messageRoleUser}

	tests := []struct {
		name string
		run  func(Controller)
	}{
		{
			name: "start",
			run: func(ctrl Controller) {
				ctrl.handleSimStartCommand(t.Context(), meta, parse.ParsedCommand{})
			},
		},
		{
			name: "action",
			run: func(ctrl Controller) {
				ctrl.handleSimActionCommand(t.Context(), meta, parse.ParsedCommand{Prompt: "go"})
			},
		},
		{
			name: "save",
			run: func(ctrl Controller) {
				ctrl.handleSimSaveCommand(t.Context(), meta, parse.ParsedCommand{})
			},
		},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			runtime := &simTestRuntime{queueFull: true}
			hasState := tc.name != "start"
			ctrl := Controller{Deps: Deps{
				Runtime:        runtime,
				Guard:          &simTestGuard{},
				Metrics:        &simTestMetrics{},
				SimStates:      &simTestStateStore{state: simTestState(), has: hasState},
				SimCheckpoints: &simTestCheckpointStore{},
			}}

			tc.run(ctrl)

			if !reflect.DeepEqual(runtime.replies, []string{"bot.errors.queue_full"}) {
				t.Fatalf("replies = %#v, want [bot.errors.queue_full]", runtime.replies)
			}

			if runtime.releases != 1 {
				t.Fatalf("releases = %d, want 1", runtime.releases)
			}
		})
	}
}
