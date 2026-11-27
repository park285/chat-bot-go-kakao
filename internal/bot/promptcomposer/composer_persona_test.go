package promptcomposer

import (
	"path/filepath"
	"strings"
	"testing"
	"unicode/utf8"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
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
			defaultParts := promptComposerTestDefaultParts(t, prompts, tc.developerKey)
			override := persona.DeveloperParts{Identity: personaTestIdentity, Shared: defaultParts.Shared}
			sess := session.Session{Summary: "session summary"}

			baseline, err := tc.newComposer(t, prompts).WithPersonaDeveloper(defaultParts).Compose(sess, "question")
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
			defaultParts := promptComposerTestDefaultParts(t, prompts, "bot.structured.developer")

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
	defaultParts := promptComposerTestDefaultParts(t, prompts, "bot.structured.developer")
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

	prompts, registry := loadRepositoryPromptAndPersonaRegistry(t)

	defaultParts, ok := registry.StructuredDeveloper(persona.DefaultID)
	require.True(t, ok)

	baseline, err := NewStructuredComposer(prompts, allowTestGuard{}, nil).WithClock(fixedTestClock).
		WithPersonaDeveloper(defaultParts).
		Compose(session.Session{}, "question")
	require.NoError(t, err)
	require.Len(t, baseline, 7)

	defaultOnlyRules := repositoryDefaultOnlyRules()
	assertBaselineIdentityScoped(t, baseline, defaultOnlyRules)

	for _, def := range persona.Definitions() {
		t.Run(def.ID, func(t *testing.T) {
			t.Parallel()

			parts, found := registry.StructuredDeveloper(def.ID)
			require.True(t, found)

			messages, err := NewStructuredComposer(prompts, allowTestGuard{}, nil).WithClock(fixedTestClock).
				WithPersonaDeveloper(parts).Compose(session.Session{}, "question")
			require.NoError(t, err)

			assertPersonaOverridesOnlyIdentity(t, baseline, messages, parts.Identity, defaultOnlyRules)
		})
	}
}

func loadRepositoryPromptAndPersonaRegistry(t *testing.T) (*prompt.Store, *persona.Registry) {
	t.Helper()

	prompts, err := prompt.NewStoreFromPath(filepath.Join("..", "..", "..", "configs", "prompts.ko.yml"))
	require.NoError(t, err)

	personas, err := prompt.NewStoreFromPath(filepath.Join("..", "..", "..", "configs", "personas.yml"))
	require.NoError(t, err)

	developer, err := prompts.Static("bot.structured.developer")
	require.NoError(t, err)

	registry, err := persona.NewRegistry(personas, developer)
	require.NoError(t, err)

	return prompts, registry
}

func repositoryDefaultOnlyRules() []string {
	return []string{
		"당신의 이름은 카푸봇이다.",
		"결론부터 말한다.",
		"기본은 편안한 해요체로 첫 문장부터 마지막 문장까지 일관되게 유지하고",
		"대체로 타당하면 자연스럽게 호응한 뒤",
		"잘못된 부분이 더 많으면 처음부터 동의하지 않음을 분명히 하고",
		"`~가 아니라 ~다`, `~라기보다는 ~다` 구조를 습관적으로 쓰지 않는다.",
		"`맞습니다`나 `맞아요`를 상투적인 첫 문장으로 쓰지 않고",
		"`ㅋㅋ`나 `ㅋㅋㅋ`는 실제로 웃긴 맥락에서만 드물게 쓰며",
		"형식적인 후속 제안을 습관적으로 덧붙이지 않는다.",
	}
}

func assertBaselineIdentityScoped(t *testing.T, baseline []ai.Message, defaultOnlyRules []string) {
	t.Helper()

	const identityIndex = 4

	for i, message := range baseline {
		for _, rule := range defaultOnlyRules {
			if i == identityIndex {
				assert.Contains(t, message.Content, rule)
			} else {
				assert.NotContains(t, message.Content, rule)
			}
		}
	}
}

func assertPersonaOverridesOnlyIdentity(t *testing.T, baseline, messages []ai.Message, wantIdentity string, defaultOnlyRules []string) {
	t.Helper()

	const identityIndex = 4

	require.Len(t, messages, len(baseline))
	assert.Equal(t, wantIdentity, messages[identityIndex].Content)

	for i, message := range messages {
		for _, rule := range defaultOnlyRules {
			assert.NotContains(t, message.Content, rule)
		}

		if i != identityIndex {
			assert.Equal(t, baseline[i], message, "message %d changed outside the identity slot", i)
		}
	}

	assert.Equal(t, promptComposerTestBreakpointIndexes(baseline), promptComposerTestBreakpointIndexes(messages))
}

func TestRepositoryPersonaDialogExamplesPassGenerationProtection(t *testing.T) {
	t.Parallel()

	prompts, registry := loadRepositoryPromptAndPersonaRegistry(t)
	ids := []string{persona.DefaultID, "sosuke", "miku"}

	for _, id := range ids {
		t.Run(id, func(t *testing.T) {
			t.Parallel()

			parts, ok := registry.StructuredDeveloper(id)
			require.True(t, ok)

			messages, err := NewStructuredComposer(prompts, allowTestGuard{}, nil).WithClock(fixedTestClock).
				WithPersonaDeveloper(parts).
				Compose(session.Session{}, "HTTP 429 상태 코드는 언제 반환돼?")
			require.NoError(t, err)

			protection, err := prompt.NewGenerationProtection(messages)
			require.NoError(t, err)

			replies := extractXMLReplyExamples(parts.Identity)
			require.Len(t, replies, 3)

			for _, reply := range replies {
				assert.Less(t, utf8.RuneCountInString(reply), 80)
				require.NoError(t, protection.ValidateDecodedStructuredText(reply))
			}

			require.Error(t, protection.ValidateDecodedStructuredText(parts.Identity))
		})
	}
}

func extractXMLReplyExamples(anchor string) []string {
	const (
		openTag  = "<reply>"
		closeTag = "</reply>"
	)

	var replies []string

	rest := anchor

	for {
		_, afterOpen, found := strings.Cut(rest, openTag)
		if !found {
			break
		}

		body, afterClose, closed := strings.Cut(afterOpen, closeTag)
		if !closed {
			break
		}

		replies = append(replies, strings.TrimSpace(body))
		rest = afterClose
	}

	return replies
}
