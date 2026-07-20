package draw

import (
	"testing"

	"github.com/stretchr/testify/assert"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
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
		{Role: messageRoleUser, Content: "blank-role"},
	}, got)
	assert.Empty(t, session.NormalizeTurnMessages(nil))
}

func TestTruncatedHash(t *testing.T) {
	t.Parallel()

	assert.Equal(t, "ba7816bf8f01cfea414140de5dae2223", bottypes.TruncatedHash("abc"))
	assert.Equal(t, "e3b0c44298fc1c149afbf4c8996fb924", bottypes.TruncatedHash(""))
	assert.NotEqual(t, bottypes.TruncatedHash("abc"), bottypes.TruncatedHash(" abc "))
	assert.Len(t, bottypes.TruncatedHash("payload"), 32)
}
