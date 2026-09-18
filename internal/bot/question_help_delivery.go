package bot

import (
	"context"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/questionhelp"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func questionHelpClientRequestID(meta *types.MessageContext, part string) string {
	return irisreply.ClientRequestID(meta, "question-help-"+part, 0)
}

func sendQuestionHelpText(ctx context.Context, s *Service, meta *types.MessageContext, message, part string) error {
	command := replyCommand(meta, message)

	command.ClientRequestID = questionHelpClientRequestID(meta, part)

	outcome, err := s.irisClient.SendReplyConfirmed(replyContext(ctx), command)
	if err != nil {
		return fmt.Errorf("send question help text: %w", err)
	}

	if err := outcome.RequireConfirmation(); err != nil {
		return fmt.Errorf("confirm question help delivery: %w", err)
	}

	return nil
}

func sendQuestionHelpCards(ctx context.Context, s *Service, meta *types.MessageContext) error {
	cards := questionhelp.Cards()
	commands := make([]types.ImageReplyCommand, 0, len(cards))

	for _, card := range cards {
		command := imageReplyCommandWithMIME(meta, card.Data, "image/png")

		command.ClientRequestID = questionHelpClientRequestID(meta, card.ID)
		commands = append(commands, command)
	}

	if ordered, ok := s.imageReplier.(types.OrderedImageReplySender); ok {
		if err := ordered.SendImageReplies(replyContext(ctx), commands); err != nil {
			return fmt.Errorf("send ordered question help cards: %w", err)
		}

		return nil
	}

	for i, command := range commands {
		if err := s.imageReplier.SendImageReply(replyContext(ctx), command); err != nil {
			return fmt.Errorf("send question help card %s: %w", cards[i].ID, err)
		}
	}

	return nil
}
