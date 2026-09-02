package promptcomposer

import (
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/persona"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const skillTestDeveloperPrompt = "Installed skills\n\n## Skill: hololive\nDescription: Hololive lookup\nInstructions:\nUse verified Hololive sources."

func TestWithSkillDeveloperAddsCachedSkillBeforePersonaAndSessionData(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name         string
		developerKey string
		newComposer  func(*prompt.Store) *Composer
	}{
		{
			name:         "plain",
			developerKey: "bot.developer",
			newComposer: func(prompts *prompt.Store) *Composer {
				return NewComposer(prompts, nil, allowTestGuard{}, nil).WithClock(fixedTestClock)
			},
		},
		{
			name:         "structured",
			developerKey: "bot.structured.developer",
			newComposer: func(prompts *prompt.Store) *Composer {
				return NewStructuredComposer(prompts, nil, allowTestGuard{}, nil).WithClock(fixedTestClock)
			},
		},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			prompts := newPromptComposerTestPrompts(t)
			defaultParts := promptComposerTestDeveloperParts(t, prompts, test.developerKey)
			messages, err := test.newComposer(prompts).
				WithSkillDeveloper(skillTestDeveloperPrompt).
				Compose(session.Session{Summary: "session summary"}, "current question")
			require.NoError(t, err)

			require.Len(t, messages, 8)
			assert.Equal(t, messageRoleDeveloper, messages[3].Role)
			assert.Equal(t, skillTestDeveloperPrompt, messages[3].Content)
			assert.True(t, messages[3].CacheBreakpoint)
			assert.Equal(t, messageRoleDeveloper, messages[4].Role)
			assert.Equal(t, defaultParts.Identity, messages[4].Content)
			assert.True(t, messages[4].CacheBreakpoint)
			assert.Contains(t, messages[5].Content, "session summary")
			assert.Equal(t, []int{2, 3, 4, 5}, promptComposerTestBreakpointIndexes(messages))
		})
	}
}

func TestWithSkillDeveloperKeepsSkillPrefixReusableAcrossPersonas(t *testing.T) {
	t.Parallel()

	prompts := newPromptComposerTestPrompts(t)
	defaultParts := promptComposerTestDeveloperParts(t, prompts, "bot.developer")
	sess := session.Session{Summary: "persona session context"}

	baseline, err := NewComposer(prompts, nil, allowTestGuard{}, nil).WithClock(fixedTestClock).
		WithSkillDeveloper(skillTestDeveloperPrompt).
		Compose(sess, "question")
	require.NoError(t, err)

	grafted, err := NewComposer(prompts, nil, allowTestGuard{}, nil).WithClock(fixedTestClock).
		WithSkillDeveloper(skillTestDeveloperPrompt).
		WithPersonaDeveloper(persona.DeveloperParts{
			Identity: personaTestIdentity,
			Shared:   defaultParts.Shared,
		}).
		Compose(sess, "question")
	require.NoError(t, err)

	require.Len(t, baseline, len(grafted))
	require.Equal(t, []int{2, 3, 4, 5}, promptComposerTestBreakpointIndexes(baseline))
	require.Equal(t, []int{2, 3, 4, 5}, promptComposerTestBreakpointIndexes(grafted))
	assert.Equal(t, baseline[:4], grafted[:4])
	assert.Equal(t, defaultParts.Identity, baseline[4].Content)
	assert.Equal(t, personaTestIdentity, grafted[4].Content)
}

func TestWithSkillDeveloperIgnoresBlankPrompt(t *testing.T) {
	t.Parallel()

	prompts := newPromptComposerTestPrompts(t)
	baseline, err := NewComposer(prompts, nil, allowTestGuard{}, nil).WithClock(fixedTestClock).Compose(session.Session{}, "question")
	require.NoError(t, err)

	withBlank, err := NewComposer(prompts, nil, allowTestGuard{}, nil).WithClock(fixedTestClock).
		WithSkillDeveloper("   ").
		Compose(session.Session{}, "question")
	require.NoError(t, err)

	assert.Equal(t, baseline, withBlank)
}
