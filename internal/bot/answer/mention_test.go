package answer

import (
	"testing"

	"github.com/stretchr/testify/assert"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
)

func TestShouldMentionGeneratedAnswer(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name  string
		kind  parse.CommandKind
		reply usage.StagedReplyKind
		want  bool
	}{
		{name: "ask_command", kind: parse.CommandAsk, want: true},
		{name: "ask_image_command", kind: parse.CommandAskImage, want: true},
		{name: "ask_notice", kind: parse.CommandAsk, reply: usage.StagedReplyNotice, want: false},
		{name: "ask_image_notice", kind: parse.CommandAskImage, reply: usage.StagedReplyNotice, want: false},
		{name: "draw_command", kind: parse.CommandDrawImage, want: false},
		{name: "unknown_command", kind: parse.CommandUnknown, want: false},
		{name: "reset_command", kind: parse.CommandReset, want: false},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := shouldMention(tt.kind, tt.reply)
			assert.Equal(t, tt.want, got)
		})
	}
}
