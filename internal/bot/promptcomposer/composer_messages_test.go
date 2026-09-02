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

	for _, tt := range promptComposerTestComposers(&prompt.UserTemplateStore{}) {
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
			assert.Equal(t, []int{3, 4, 6}, promptComposerTestBreakpointIndexes(messages))
			assert.Contains(t, messages[5].Content, "session summary")
			assert.Equal(t, messageRoleUser, messages[8].Role)
			assert.Contains(t, messages[8].Content, "time context")
			assert.Equal(t, messageRoleUser, messages[len(messages)-1].Role)
			assert.Equal(t, "current question", messages[len(messages)-1].Content)
			assert.False(t, messages[len(messages)-1].CacheBreakpoint)
		})
	}
}

func TestComposeMarksLastNonAssistantSessionMessageAsCacheBreakpoint(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name        string
		sess        session.Session
		wantLen     int
		wantIndexes []int
	}{
		{
			name:        "empty session",
			sess:        session.Session{},
			wantLen:     7,
			wantIndexes: []int{3, 4},
		},
		{
			name: "session ending with user",
			sess: session.Session{Turns: []session.Turn{
				{Role: messageRoleUser, Content: "first question"},
				{Role: messageRoleAssistant, Content: "first answer"},
				{Role: messageRoleUser, Content: "second question"},
			}},
			wantLen:     10,
			wantIndexes: []int{3, 4, 7},
		},
		{
			name: "session ending with assistant",
			sess: session.Session{Turns: []session.Turn{
				{Role: messageRoleUser, Content: "first question"},
				{Role: messageRoleAssistant, Content: "first answer"},
			}},
			wantLen:     9,
			wantIndexes: []int{3, 4, 5},
		},
		{
			name: "assistant only session",
			sess: session.Session{Turns: []session.Turn{
				{Role: messageRoleAssistant, Content: "orphan answer"},
			}},
			wantLen:     8,
			wantIndexes: []int{3, 4},
		},
	}

	for _, cc := range promptComposerTestComposers(&prompt.UserTemplateStore{}) {
		for _, tc := range cases {
			t.Run(cc.name+"/"+tc.name, func(t *testing.T) {
				t.Parallel()

				messages, err := cc.composer(newPromptComposerTestPrompts(t)).Compose(tc.sess, "current question")
				require.NoError(t, err)

				assertPromptComposerSessionBreakpoints(t, messages, tc.wantLen, tc.wantIndexes)
			})
		}
	}
}

func assertPromptComposerSessionBreakpoints(t *testing.T, messages []cliproxy.Message, wantLen int, wantIndexes []int) {
	t.Helper()

	require.Len(t, messages, wantLen)
	assert.Equal(t, wantIndexes, promptComposerTestBreakpointIndexes(messages))

	for _, i := range wantIndexes[2:] {
		assert.Equal(t, messageRoleUser, messages[i].Role)
	}

	timeContext := messages[len(messages)-2]
	assert.Equal(t, messageRoleUser, timeContext.Role)
	assert.Contains(t, timeContext.Content, "time context")
	assert.False(t, timeContext.CacheBreakpoint)

	last := messages[len(messages)-1]
	assert.Equal(t, "current question", last.Content)
	assert.False(t, last.CacheBreakpoint)
}

func TestComposeLongestPathStaysWithinFourCacheBreakpoints(t *testing.T) {
	t.Parallel()

	for _, tt := range promptComposerTestComposers(&prompt.UserTemplateStore{}) {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			prompts := newPromptComposerTestPrompts(t)
			defaultParts := promptComposerTestDeveloperParts(t, prompts, tt.developerKey)
			messages, err := tt.composer(prompts).
				WithSkillDeveloper(skillTestDeveloperPrompt).
				WithPersonaDeveloper(persona.DeveloperParts{Identity: personaTestIdentity, Shared: defaultParts.Shared}).
				Compose(session.Session{
					Summary: "long path summary",
					Turns: []session.Turn{
						{Role: messageRoleUser, Content: "first question"},
						{Role: messageRoleAssistant, Content: "first answer"},
						{Role: messageRoleUser, Content: "second question"},
					},
				}, "current question")
			require.NoError(t, err)

			require.Len(t, messages, 12)

			indexes := promptComposerTestBreakpointIndexes(messages)
			require.Len(t, indexes, 4)
			assert.Equal(t, []int{3, 4, 5, 9}, indexes)
			assert.Contains(t, messages[3].Content, "Answering guidance:")
			assert.Equal(t, skillTestDeveloperPrompt, messages[4].Content)
			assert.Equal(t, personaTestIdentity, messages[5].Content)
			assert.Equal(t, messageRoleUser, messages[9].Role)
			assert.Equal(t, "second question", messages[9].Content)
		})
	}
}

func TestComposeUsesFinalRulesAsCommonBreakpointWithoutGuidance(t *testing.T) {
	t.Parallel()

	for _, tc := range promptComposerTestComposers(nil) {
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
			assert.Equal(t, []int{2, 3, 4}, promptComposerTestBreakpointIndexes(messages))
			assert.Contains(t, messages[4].Content, "session summary")
			assert.Equal(t, "current question", messages[len(messages)-1].Content)
		})
	}
}

type promptComposerTestComposer struct {
	name         string
	composer     func(*prompt.Store) *Composer
	developerKey string
}

func promptComposerTestComposers(userTemplates *prompt.UserTemplateStore) []promptComposerTestComposer {
	return []promptComposerTestComposer{
		{
			name: "plain",
			composer: func(prompts *prompt.Store) *Composer {
				return NewComposer(prompts, userTemplates, allowTestGuard{}, nil).WithClock(fixedTestClock)
			},
			developerKey: "bot.developer",
		},
		{
			name: "structured",
			composer: func(prompts *prompt.Store) *Composer {
				return NewStructuredComposer(prompts, userTemplates, allowTestGuard{}, nil).WithClock(fixedTestClock)
			},
			developerKey: "bot.structured.developer",
		},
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
