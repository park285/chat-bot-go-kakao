package promptcomposer

import (
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const skillTestDeveloperPrompt = "Installed skills\n\n## Skill: hololive\nDescription: Hololive lookup\nInstructions:\nUse verified Hololive sources."

func TestWithSkillDeveloperAddsCachedPromptBeforeSessionData(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name        string
		newComposer func(*prompt.Store) *Composer
	}{
		{
			name: "plain",
			newComposer: func(prompts *prompt.Store) *Composer {
				return NewComposer(prompts, nil, allowTestGuard{}, nil)
			},
		},
		{
			name: "structured",
			newComposer: func(prompts *prompt.Store) *Composer {
				return NewStructuredComposer(prompts, nil, allowTestGuard{}, nil)
			},
		},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			messages, err := test.newComposer(newPromptComposerTestPrompts(t)).
				WithSkillDeveloper(skillTestDeveloperPrompt).
				Compose(session.Session{Summary: "session summary"}, "current question")
			require.NoError(t, err)

			require.Len(t, messages, 8)
			assert.Equal(t, messageRoleDeveloper, messages[4].Role)
			assert.Equal(t, skillTestDeveloperPrompt, messages[4].Content)
			assert.True(t, messages[4].CacheBreakpoint)
			assert.Contains(t, messages[5].Content, "session summary")
			assert.Equal(t, []int{2, 3, 4}, promptComposerTestBreakpointIndexes(messages))
		})
	}
}

func TestWithSkillDeveloperIgnoresBlankPrompt(t *testing.T) {
	t.Parallel()
	pinPromptComposerClock(t)

	prompts := newPromptComposerTestPrompts(t)
	baseline, err := NewComposer(prompts, nil, allowTestGuard{}, nil).Compose(session.Session{}, "question")
	require.NoError(t, err)

	withBlank, err := NewComposer(prompts, nil, allowTestGuard{}, nil).
		WithSkillDeveloper("   ").
		Compose(session.Session{}, "question")
	require.NoError(t, err)

	assert.Equal(t, baseline, withBlank)
}
