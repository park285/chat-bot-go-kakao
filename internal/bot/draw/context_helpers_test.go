package draw

import (
	"testing"

	"github.com/stretchr/testify/assert"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestNormalizeSessionTurns(t *testing.T) {
	t.Parallel()

	got := session.NormalizeTurnMessages([]session.Turn{
		{Role: "uSeR", Content: "  hi  "},
		{Role: "  ASSISTANT  ", Content: "ok"},
		{Role: messageRoleAssistant, Content: "   "},
		{Role: "system", Content: "sys"},
		{Role: "", Content: "blank-role"},
		{Role: "developer", Content: ""},
	})

	assert.Equal(t, []cliproxy.Message{
		{Role: messageRoleUser, Content: "  hi  "},
		{Role: messageRoleAssistant, Content: "ok"},
		{Role: messageRoleUser, Content: "sys"},
		{Role: messageRoleUser, Content: "blank-role", CacheBreakpoint: true},
	}, got)
	assert.Empty(t, session.NormalizeTurnMessages(nil))
}
