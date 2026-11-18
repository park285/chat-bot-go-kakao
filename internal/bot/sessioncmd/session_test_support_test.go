package sessioncmd

import (
	"context"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

func phase5TestMessages(t *testing.T) *messageprovider.Provider {
	t.Helper()

	p, err := messageprovider.NewFromYAML(`
bot:
  session:
    pin_done: "pinned {Seq}"
    unpin_done: "unpinned {Seq}"
    errors:
      unavailable: "session_unavailable"
      not_found: "session_not_found"
      invalid_number: "invalid_number"
      pinned_limit: "pinned_limit {Max}"
  errors:
    generation_failed: "generation_failed"
    already_processing: "already_processing"
`)
	if err != nil {
		t.Fatalf("NewFromYAML() error = %v", err)
	}

	return p
}

type collectingReplier struct {
	messages []string
}

func (r *collectingReplier) SendReply(_ context.Context, cmd types.ReplyCommand) error {
	r.messages = append(r.messages, cmd.Message)

	return nil
}
