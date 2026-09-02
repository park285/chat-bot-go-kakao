package bot

import (
	"context"
	"fmt"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const chatSummaryUnusedReply = "unused"

type stubHangangReporter struct {
	result string
	err    error
}

func (s *stubHangangReporter) Report(_ context.Context) (string, error) {
	return s.result, s.err
}

type stubMarkdownReplier struct {
	calls    int
	messages []string
	commands []types.MarkdownReplyCommand
	err      error
}

func (s *stubMarkdownReplier) SendMarkdownReply(_ context.Context, command types.MarkdownReplyCommand) error {
	s.calls++

	s.messages = append(s.messages, command.Markdown)
	s.commands = append(s.commands, command)

	return s.err
}

func withFixedPromptClock(t *testing.T, svc *Service, when time.Time) {
	t.Helper()

	svc.clock = func() time.Time { return when }
}

func (s *stubMarkdownReplier) SendMarkdownReplyConfirmed(ctx context.Context, command types.MarkdownReplyCommand) (irisreply.DeliveryOutcome, error) {
	if err := s.SendMarkdownReply(ctx, command); err != nil {
		return irisreply.DeliveryUnknown, fmt.Errorf("stub confirmed send: %w", err)
	}

	return irisreply.DeliveryFresh, nil
}
