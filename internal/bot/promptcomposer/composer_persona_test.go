package promptcomposer

import (
	"path/filepath"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/persona"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const personaTestIdentity = "persona identity"

func TestWithPersonaDeveloperKeepsCommonPrefixAndGraftsIdentity(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name         string
		newComposer  func(t *testing.T, prompts *prompt.Store) *Composer
		developerKey string
	}{
		{
			name: "structured composer",
			newComposer: func(t *testing.T, prompts *prompt.Store) *Composer {
				t.Helper()

				return NewStructuredComposer(prompts, allowTestGuard{}, nil).WithClock(fixedTestClock)
			},
			developerKey: "bot.structured.developer",
		},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			prompts := newPromptComposerTestPrompts(t)
			defaultParts := promptComposerTestDeveloperParts(t, prompts, tc.developerKey)
			override := persona.DeveloperParts{Identity: personaTestIdentity, Shared: defaultParts.Shared}
			sess := session.Session{Summary: "session summary"}

			baseline, err := tc.newComposer(t, prompts).Compose(sess, "question")
			require.NoError(t, err)
			require.GreaterOrEqual(t, len(baseline), 2)
			require.Equal(t, messageRoleDeveloper, baseline[1].Role)
			require.Equal(t, defaultParts.Shared, baseline[1].Content)
			require.Equal(t, defaultParts.Identity, baseline[4].Content)
			require.Equal(t, []int{3, 4, 5}, promptComposerTestBreakpointIndexes(baseline))

			grafted, err := tc.newComposer(t, prompts).WithPersonaDeveloper(override).Compose(sess, "question")
			require.NoError(t, err)

			require.Len(t, grafted, len(baseline))
			assert.Equal(t, defaultParts.Shared, grafted[1].Content)
			assert.Equal(t, personaTestIdentity, grafted[4].Content)
			assert.Equal(t, messageRoleDeveloper, grafted[4].Role)
			assert.Equal(t, []int{3, 4, 5}, promptComposerTestBreakpointIndexes(grafted))

			for i := range baseline {
				if i == 4 {
					continue
				}

				assert.Equal(t, baseline[i], grafted[i], "message %d changed outside the developer slot", i)
			}
		})
	}
}

func TestWithPersonaDeveloperRejectsInvalidParts(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		name    string
		wantErr string
	}{
		{
			name:    "blank identity",
			wantErr: "identity is blank",
		},
		{
			name:    "blank shared",
			wantErr: "shared prompt is blank",
		},
		{
			name:    "mismatched shared",
			wantErr: "does not match the default",
		},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			prompts := newPromptComposerTestPrompts(t)
			defaultParts := promptComposerTestDeveloperParts(t, prompts, "bot.structured.developer")

			var override persona.DeveloperParts

			switch tc.name {
			case "blank identity":
				override = persona.DeveloperParts{Shared: defaultParts.Shared}
			case "blank shared":
				override = persona.DeveloperParts{Identity: personaTestIdentity}
			case "mismatched shared":
				override = persona.DeveloperParts{Identity: personaTestIdentity, Shared: defaultParts.Shared + " changed"}
			default:
				t.Fatalf("unknown invalid parts case %q", tc.name)
			}

			_, err := NewStructuredComposer(prompts, allowTestGuard{}, nil).WithClock(fixedTestClock).
				WithPersonaDeveloper(override).
				Compose(session.Session{}, "question")

			require.Error(t, err)
			assert.Contains(t, err.Error(), tc.wantErr)
		})
	}
}

func TestWithPersonaDeveloperTrimsIdentityMessageOnly(t *testing.T) {
	t.Parallel()

	prompts := newPromptComposerTestPrompts(t)
	defaultParts := promptComposerTestDeveloperParts(t, prompts, "bot.structured.developer")
	composer := NewStructuredComposer(prompts, allowTestGuard{}, nil).WithClock(fixedTestClock).
		WithPersonaDeveloper(persona.DeveloperParts{
			Identity: "\n\n" + personaTestIdentity + "\n\n",
			Shared:   defaultParts.Shared,
		})

	messages, err := composer.Compose(session.Session{}, "question")
	require.NoError(t, err)
	require.GreaterOrEqual(t, len(messages), 5)

	assert.Equal(t, personaTestIdentity, messages[4].Content)
}

func TestRepositoryPersonaVoiceIsScopedToIdentity(t *testing.T) {
	t.Parallel()

	prompts, err := prompt.NewStoreFromPath(filepath.Join("..", "..", "..", "configs", "prompts.ko.yml"))
	require.NoError(t, err)

	personas, err := prompt.NewStoreFromPath(filepath.Join("..", "..", "..", "configs", "personas.yml"))
	require.NoError(t, err)

	developer, err := prompts.Static("bot.structured.developer")
	require.NoError(t, err)

	registry, err := persona.NewRegistry(personas, developer)
	require.NoError(t, err)

	baseline, err := NewStructuredComposer(prompts, allowTestGuard{}, nil).WithClock(fixedTestClock).
		Compose(session.Session{}, "question")
	require.NoError(t, err)
	require.Len(t, baseline, 7)

	const identityIndex = 4

	voiceRules := []string{
		"기본 카푸봇의 대화 문체:",
		"기본은 편안한 존댓말로 하고",
		"`~가 아니라 ~다`, `~라기보다는 ~다` 구조를 습관적으로 쓰지 않는다.",
		"`맞습니다`나 `맞아요`를 상투적인 첫 문장으로 쓰지 않는다.",
		"`ㅋㅋ`나 `ㅋㅋㅋ`는 실제로 웃긴 맥락에서만 드물게 쓰며",
	}

	for i, message := range baseline {
		for _, rule := range voiceRules {
			if i == identityIndex {
				assert.Contains(t, message.Content, rule)
			} else {
				assert.NotContains(t, message.Content, rule)
			}
		}
	}

	for _, def := range persona.Definitions() {
		t.Run(def.ID, func(t *testing.T) {
			t.Parallel()

			parts, ok := registry.StructuredDeveloper(def.ID)
			require.True(t, ok)

			messages, err := NewStructuredComposer(prompts, allowTestGuard{}, nil).WithClock(fixedTestClock).
				WithPersonaDeveloper(parts).Compose(session.Session{}, "question")
			require.NoError(t, err)
			require.Len(t, messages, len(baseline))

			assert.Equal(t, parts.Identity, messages[identityIndex].Content)

			for i, message := range messages {
				for _, rule := range voiceRules {
					assert.NotContains(t, message.Content, rule)
				}

				if i != identityIndex {
					assert.Equal(t, baseline[i], message, "message %d changed outside the identity slot", i)
				}
			}

			assert.Equal(t, promptComposerTestBreakpointIndexes(baseline), promptComposerTestBreakpointIndexes(messages))
		})
	}
}
