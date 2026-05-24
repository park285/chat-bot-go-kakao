package promptcomposer

import (
	"testing"

	"github.com/stretchr/testify/assert"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestNormalizeSessionTurnsNormalizesRoles(t *testing.T) {
	t.Parallel()

	got := NormalizeSessionTurns([]session.Turn{
		{Role: " assistant ", Content: "previous assistant"},
		{Role: "Assistant", Content: "upper assistant"},
		{Role: "system", Content: "system becomes user"},
		{Role: "", Content: "default user"},
		{Role: "assistant", Content: "   "},
	})

	assert.Equal(t, []cliproxy.Message{
		{Role: "assistant", Content: "previous assistant"},
		{Role: "assistant", Content: "upper assistant"},
		{Role: "user", Content: "system becomes user"},
		{Role: "user", Content: "default user"},
	}, got)
}

func TestSessionTurnMessagesBuildsMessages(t *testing.T) {
	t.Parallel()

	got := SessionTurnMessages(session.Session{
		Summary: "  compact session memory  ",
		Turns: []session.Turn{
			{Role: "user", Content: "previous user"},
			{Role: "assistant", Content: "previous assistant"},
			{Role: "tool", Content: "tool output becomes user"},
		},
	})

	assert.Equal(t, []cliproxy.Message{
		{Role: messageRoleSystem, Content: "[세션 기억]\ncompact session memory"},
		{Role: "user", Content: "previous user"},
		{Role: "assistant", Content: "previous assistant"},
		{Role: "user", Content: "tool output becomes user"},
	}, got)
}

func TestSessionTurnMessagesHandlesEmptyInputs(t *testing.T) {
	t.Parallel()

	t.Run("nil turns", func(t *testing.T) {
		t.Parallel()

		assert.Empty(t, NormalizeSessionTurns(nil))
	})

	t.Run("empty turns", func(t *testing.T) {
		t.Parallel()

		assert.Empty(t, NormalizeSessionTurns([]session.Turn{}))
	})

	t.Run("zero value session", func(t *testing.T) {
		t.Parallel()

		assert.Empty(t, SessionTurnMessages(session.Session{}))
	})
}
