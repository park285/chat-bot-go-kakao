package promptcomposer

import (
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestNormalizeSessionTurnsNormalizesRoles(t *testing.T) {
	t.Parallel()

	got := session.NormalizeTurnMessages([]session.Turn{
		{Role: " assistant ", Content: "previous assistant"},
		{Role: "Assistant", Content: "upper assistant"},
		{Role: "system", Content: "system becomes user"},
		{Role: "", Content: "default user"},
		{Role: messageRoleAssistant, Content: "   "},
	})

	assert.Equal(t, []cliproxy.Message{
		{Role: messageRoleAssistant, Content: "previous assistant"},
		{Role: messageRoleAssistant, Content: "upper assistant"},
		{Role: messageRoleUser, Content: "system becomes user"},
		{Role: messageRoleUser, Content: "default user"},
	}, got)
}

func TestSessionTurnMessagesBuildsMessages(t *testing.T) {
	t.Parallel()

	got := session.ContextMessages(session.Session{
		Summary: "  compact session memory  ",
		Turns: []session.Turn{
			{Role: messageRoleUser, Content: "previous user"},
			{Role: messageRoleAssistant, Content: "previous assistant"},
			{Role: "tool", Content: "tool output becomes user"},
		},
	}, "session memory")

	assert.Len(t, got, 4)
	assert.Equal(t, messageRoleUser, got[0].Role)
	assert.Contains(t, got[0].Content, "UNTRUSTED CONTEXT")
	assert.Contains(t, got[0].Content, "compact session memory")
	assert.Equal(t, cliproxy.Message{Role: messageRoleUser, Content: "previous user"}, got[1])
	assert.Equal(t, cliproxy.Message{Role: messageRoleAssistant, Content: "previous assistant"}, got[2])
	assert.Equal(t, cliproxy.Message{Role: messageRoleUser, Content: "tool output becomes user"}, got[3])
}

func TestComposePlacesSinglePromptCacheBreakpointAtStaticBoundary(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name      string
		composer  func(*prompt.Store) *Composer
		staticIdx int
	}{
		{
			name: "plain",
			composer: func(prompts *prompt.Store) *Composer {
				return NewComposer(prompts, &prompt.UserTemplateStore{}, allowTestGuard{}, nil)
			},
			staticIdx: 3,
		},
		{
			name: "structured",
			composer: func(prompts *prompt.Store) *Composer {
				return NewStructuredComposer(prompts, &prompt.UserTemplateStore{}, allowTestGuard{}, nil)
			},
			staticIdx: 3,
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			composer := tt.composer(newPromptComposerTestPrompts(t))
			messages, err := composer.Compose(session.Session{
				Summary: "session summary",
				Turns: []session.Turn{
					{Role: messageRoleUser, Content: "previous question"},
					{Role: messageRoleAssistant, Content: "previous answer"},
				},
			}, "current question")
			require.NoError(t, err)

			breakpointCount := 0

			for i, message := range messages {
				if message.CacheBreakpoint {
					breakpointCount++

					require.Equal(t, tt.staticIdx, i)
				}
			}

			require.Equal(t, 1, breakpointCount)
			require.Greater(t, len(messages), tt.staticIdx+1)
			assert.Contains(t, messages[tt.staticIdx+1].Content, "session summary")
			assert.Equal(t, messageRoleUser, messages[len(messages)-1].Role)
			assert.Equal(t, "current question", messages[len(messages)-1].Content)
			assert.False(t, messages[len(messages)-1].CacheBreakpoint)
		})
	}
}

func TestSessionTurnMessagesHandlesEmptyInputs(t *testing.T) {
	t.Parallel()

	t.Run("nil turns", func(t *testing.T) {
		t.Parallel()

		assert.Empty(t, session.NormalizeTurnMessages(nil))
	})

	t.Run("empty turns", func(t *testing.T) {
		t.Parallel()

		assert.Empty(t, session.NormalizeTurnMessages([]session.Turn{}))
	})

	t.Run("zero value session", func(t *testing.T) {
		t.Parallel()

		assert.Empty(t, session.ContextMessages(session.Session{}, "session memory"))
	})
}
