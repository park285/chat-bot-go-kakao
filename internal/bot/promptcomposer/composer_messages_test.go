package promptcomposer

import (
	"testing"

	"github.com/stretchr/testify/assert"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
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
		{Role: messageRoleUser, Content: "default user", CacheBreakpoint: true},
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
	assert.Equal(t, cliproxy.Message{Role: messageRoleUser, Content: "tool output becomes user", CacheBreakpoint: true}, got[3])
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
