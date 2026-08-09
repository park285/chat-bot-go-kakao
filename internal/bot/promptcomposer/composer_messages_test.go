package promptcomposer

import (
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/persona"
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

func TestComposePlacesCommonAndIdentityPromptCacheBreakpoints(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name         string
		composer     func(*prompt.Store) *Composer
		developerKey string
	}{
		{
			name: "plain",
			composer: func(prompts *prompt.Store) *Composer {
				return NewComposer(prompts, &prompt.UserTemplateStore{}, allowTestGuard{}, nil)
			},
			developerKey: "bot.developer",
		},
		{
			name: "structured",
			composer: func(prompts *prompt.Store) *Composer {
				return NewStructuredComposer(prompts, &prompt.UserTemplateStore{}, allowTestGuard{}, nil)
			},
			developerKey: "bot.structured.developer",
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			composer := tt.composer(newPromptComposerTestPrompts(t))
			defaultParts := promptComposerTestDeveloperParts(t, composer.prompts, tt.developerKey)
			messages, err := composer.Compose(session.Session{
				Summary: "session summary",
				Turns: []session.Turn{
					{Role: messageRoleUser, Content: "previous question"},
					{Role: messageRoleAssistant, Content: "previous answer"},
				},
			}, "current question")
			require.NoError(t, err)

			require.Len(t, messages, 10)
			assert.Equal(t, defaultParts.Shared, messages[1].Content)
			assert.Equal(t, "final output rules", messages[2].Content)
			assert.Contains(t, messages[3].Content, "Answering guidance:")
			assert.Equal(t, defaultParts.Identity, messages[4].Content)
			assert.Equal(t, []int{3, 4}, promptComposerTestBreakpointIndexes(messages))
			assert.Contains(t, messages[5].Content, "session summary")
			assert.Equal(t, messageRoleUser, messages[8].Role)
			assert.Contains(t, messages[8].Content, "time context")
			assert.Equal(t, messageRoleUser, messages[len(messages)-1].Role)
			assert.Equal(t, "current question", messages[len(messages)-1].Content)
			assert.False(t, messages[len(messages)-1].CacheBreakpoint)
		})
	}
}

func TestComposeUsesFinalRulesAsCommonBreakpointWithoutGuidance(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		name         string
		composer     func(*prompt.Store) *Composer
		developerKey string
	}{
		{
			name: "plain",
			composer: func(prompts *prompt.Store) *Composer {
				return NewComposer(prompts, nil, allowTestGuard{}, nil)
			},
			developerKey: "bot.developer",
		},
		{
			name: "structured",
			composer: func(prompts *prompt.Store) *Composer {
				return NewStructuredComposer(prompts, nil, allowTestGuard{}, nil)
			},
			developerKey: "bot.structured.developer",
		},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			composer := tc.composer(newPromptComposerTestPrompts(t))
			defaultParts := promptComposerTestDeveloperParts(t, composer.prompts, tc.developerKey)
			messages, err := composer.Compose(session.Session{Summary: "session summary"}, "current question")
			require.NoError(t, err)

			require.Len(t, messages, 7)
			assert.Equal(t, defaultParts.Shared, messages[1].Content)
			assert.Equal(t, "final output rules", messages[2].Content)
			assert.Equal(t, defaultParts.Identity, messages[3].Content)
			assert.Equal(t, []int{2, 3}, promptComposerTestBreakpointIndexes(messages))
			assert.Contains(t, messages[4].Content, "session summary")
			assert.Equal(t, "current question", messages[len(messages)-1].Content)
		})
	}
}

func promptComposerTestDeveloperParts(t *testing.T, prompts *prompt.Store, key string) persona.DeveloperParts {
	t.Helper()

	developer, err := prompts.Static(key)
	require.NoError(t, err)

	parts, err := persona.ParseDeveloperParts(developer)
	require.NoError(t, err)

	return parts
}

func promptComposerTestBreakpointIndexes(messages []cliproxy.Message) []int {
	indexes := make([]int, 0, 2)

	for i, message := range messages {
		if message.CacheBreakpoint {
			indexes = append(indexes, i)
		}
	}

	return indexes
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
