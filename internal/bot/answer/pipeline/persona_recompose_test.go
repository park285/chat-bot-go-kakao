package pipeline

import (
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func TestHandleAsk_PreGenerationCompactionKeepsTheSamePersonaMeta(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name          string
		personaID     string
		useStructured bool
	}{
		{name: "plaintext composer", personaID: "miku"},
		{name: "structured composer", personaID: "sosuke", useStructured: true},
		{name: "default persona", personaID: ""},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			runtime := &stubRuntime{useStructured: tc.useStructured}
			sessions := &stubCompactingSessionStore{results: []bool{true, false}}
			generator := &stubCountingGenerator{
				result: cliproxy.CompletionResult{
					Text:  testAnswerText,
					Model: testModel,
					Usage: cliproxy.TokenUsage{InputTokens: 5000, OutputTokens: 5},
				},
				count: 5000,
			}

			ctrl := Controller{Deps: contracts.Deps{
				Runtime:           runtime,
				Sessions:          sessions,
				Generator:         generator,
				Guard:             &stubGuard{},
				Metrics:           &stubMetrics{},
				Logger:            testLogger(),
				GenerationTimeout: 5 * time.Second,
			}}

			meta := testMeta()

			meta.PersonaID = tc.personaID
			meta.PersonaKnown = true

			ctrl.HandleAsk(t.Context(), meta, "test question")

			require.Equal(t, 2, sessions.compactCalls, "test needs one compaction pass followed by a stable pass")

			personaIDs := runtime.composerPersonaIDs()
			require.GreaterOrEqual(t, len(personaIDs), 2, "compose and recompose must each build a composer")

			for i, got := range personaIDs {
				assert.Equal(t, tc.personaID, got, "composer %d lost the request persona", i)
			}
		})
	}
}
