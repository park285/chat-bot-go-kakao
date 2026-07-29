package promptcomposer

import (
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const personaTestDeveloper = "persona anchor\n\npersona tail"

func TestWithPersonaDeveloperReplacesOnlyTheDeveloperMessage(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name         string
		newComposer  func(t *testing.T) *Composer
		wantBaseline string
	}{
		{
			name: "plaintext composer",
			newComposer: func(t *testing.T) *Composer {
				t.Helper()

				return NewComposer(newPromptComposerTestPrompts(t), nil, allowTestGuard{}, nil)
			},
			wantBaseline: "developer",
		},
		{
			name: "structured composer",
			newComposer: func(t *testing.T) *Composer {
				t.Helper()

				return NewStructuredComposer(newPromptComposerTestPrompts(t), nil, allowTestGuard{}, nil)
			},
			wantBaseline: "structured developer",
		},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()
			pinPromptComposerClock(t)

			sess := session.Session{Summary: "session summary"}

			baseline, err := tc.newComposer(t).Compose(sess, "question")
			require.NoError(t, err)
			require.GreaterOrEqual(t, len(baseline), 2)
			require.Equal(t, messageRoleDeveloper, baseline[1].Role)
			require.Equal(t, tc.wantBaseline, baseline[1].Content)

			grafted, err := tc.newComposer(t).WithPersonaDeveloper(personaTestDeveloper).Compose(sess, "question")
			require.NoError(t, err)

			require.Len(t, grafted, len(baseline))
			assert.Equal(t, personaTestDeveloper, grafted[1].Content)
			assert.Equal(t, messageRoleDeveloper, grafted[1].Role)

			for i := range baseline {
				if i == 1 {
					continue
				}

				assert.Equal(t, baseline[i], grafted[i], "message %d changed outside the developer slot", i)
			}
		})
	}
}

func TestWithPersonaDeveloperIgnoresBlankText(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name  string
		input string
	}{
		{name: "empty", input: ""},
		{name: "whitespace only", input: "  \n\t "},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()
			pinPromptComposerClock(t)

			sess := session.Session{Summary: "session summary"}

			baseline, err := NewComposer(newPromptComposerTestPrompts(t), nil, allowTestGuard{}, nil).Compose(sess, "question")
			require.NoError(t, err)

			got, err := NewComposer(newPromptComposerTestPrompts(t), nil, allowTestGuard{}, nil).
				WithPersonaDeveloper(tc.input).
				Compose(sess, "question")
			require.NoError(t, err)

			assert.Equal(t, baseline, got)
		})
	}
}

func TestWithPersonaDeveloperTrimsSurroundingWhitespace(t *testing.T) {
	t.Parallel()

	composer := NewComposer(newPromptComposerTestPrompts(t), nil, allowTestGuard{}, nil).
		WithPersonaDeveloper("\n\n" + personaTestDeveloper + "\n\n")

	messages, err := composer.Compose(session.Session{}, "question")
	require.NoError(t, err)
	require.GreaterOrEqual(t, len(messages), 2)

	assert.Equal(t, personaTestDeveloper, messages[1].Content)
}

// 두 Compose 결과 전체를 비교하는 테스트는 병렬 clock 교체 테스트나 분 경계 통과로
// time context 메시지가 달라지면 깨지므로, 전역 clock을 잠그고 고정한다.
func pinPromptComposerClock(t *testing.T) {
	t.Helper()

	lockPromptComposerClock(t)

	fixed := time.Date(2026, time.July, 19, 8, 9, 0, 0, bottypes.KSTZone)

	t.Cleanup(SetCurrentTimeInKST(func() time.Time { return fixed }))
}
