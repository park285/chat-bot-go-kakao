package promptcomposer

import (
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/persona"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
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
			name: "plaintext composer",
			newComposer: func(t *testing.T, prompts *prompt.Store) *Composer {
				t.Helper()

				return NewComposer(prompts, nil, allowTestGuard{}, nil)
			},
			developerKey: "bot.developer",
		},
		{
			name: "structured composer",
			newComposer: func(t *testing.T, prompts *prompt.Store) *Composer {
				t.Helper()

				return NewStructuredComposer(prompts, nil, allowTestGuard{}, nil)
			},
			developerKey: "bot.structured.developer",
		},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()
			pinPromptComposerClock(t)

			prompts := newPromptComposerTestPrompts(t)
			defaultParts := promptComposerTestDeveloperParts(t, prompts, tc.developerKey)
			override := persona.DeveloperParts{Identity: personaTestIdentity, Shared: defaultParts.Shared}
			sess := session.Session{Summary: "session summary"}

			baseline, err := tc.newComposer(t, prompts).Compose(sess, "question")
			require.NoError(t, err)
			require.GreaterOrEqual(t, len(baseline), 2)
			require.Equal(t, messageRoleDeveloper, baseline[1].Role)
			require.Equal(t, defaultParts.Shared, baseline[1].Content)
			require.Equal(t, defaultParts.Identity, baseline[3].Content)
			require.Equal(t, []int{2, 3, 4}, promptComposerTestBreakpointIndexes(baseline))

			grafted, err := tc.newComposer(t, prompts).WithPersonaDeveloper(override).Compose(sess, "question")
			require.NoError(t, err)

			require.Len(t, grafted, len(baseline))
			assert.Equal(t, defaultParts.Shared, grafted[1].Content)
			assert.Equal(t, personaTestIdentity, grafted[3].Content)
			assert.Equal(t, messageRoleDeveloper, grafted[3].Role)
			assert.Equal(t, []int{2, 3, 4}, promptComposerTestBreakpointIndexes(grafted))

			for i := range baseline {
				if i == 3 {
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
			pinPromptComposerClock(t)

			prompts := newPromptComposerTestPrompts(t)
			defaultParts := promptComposerTestDeveloperParts(t, prompts, "bot.developer")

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

			_, err := NewComposer(prompts, nil, allowTestGuard{}, nil).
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
	defaultParts := promptComposerTestDeveloperParts(t, prompts, "bot.developer")
	composer := NewComposer(prompts, nil, allowTestGuard{}, nil).
		WithPersonaDeveloper(persona.DeveloperParts{
			Identity: "\n\n" + personaTestIdentity + "\n\n",
			Shared:   defaultParts.Shared,
		})

	messages, err := composer.Compose(session.Session{}, "question")
	require.NoError(t, err)
	require.GreaterOrEqual(t, len(messages), 4)

	assert.Equal(t, personaTestIdentity, messages[3].Content)
}

// 두 Compose 결과 전체를 비교하는 테스트는 병렬 clock 교체 테스트나 분 경계 통과로
// time context 메시지가 달라지면 깨지므로, 전역 clock을 잠그고 고정한다.
func pinPromptComposerClock(t *testing.T) {
	t.Helper()

	lockPromptComposerClock(t)

	fixed := time.Date(2026, time.July, 19, 8, 9, 0, 0, bottypes.KSTZone)

	t.Cleanup(SetCurrentTimeInKST(func() time.Time { return fixed }))
}
