package pipeline

import (
	"testing"

	"github.com/stretchr/testify/assert"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/delivery"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func TestShouldMentionGeneratedAnswer(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name  string
		kind  parse.CommandKind
		reply contracts.StagedReplyKind
		want  bool
	}{
		{name: "ask_command", kind: parse.CommandAsk, want: true},
		{name: "ask_image_command", kind: parse.CommandAskImage, want: true},
		{name: "ask_notice", kind: parse.CommandAsk, reply: contracts.StagedReplyNotice, want: false},
		{name: "ask_image_notice", kind: parse.CommandAskImage, reply: contracts.StagedReplyNotice, want: false},
		{name: "draw_command", kind: parse.CommandDrawImage, want: false},
		{name: "unknown_command", kind: parse.CommandUnknown, want: false},
		{name: "reset_command", kind: parse.CommandReset, want: false},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := delivery.ShouldMention(tt.kind, tt.reply)
			assert.Equal(t, tt.want, got)
		})
	}
}
