package bot

import (
	"context"
	"crypto/sha256"
	_ "embed"
	"encoding/hex"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
)

//go:embed assets/help/commands-basic.png
var questionHelpBasicPNG []byte

//go:embed assets/help/commands-session-user.png
var questionHelpSessionUserPNG []byte

//go:embed assets/help/commands-image-tools.png
var questionHelpImageToolsPNG []byte

type questionHelpCard struct {
	id     string
	asset  string
	sha256 string
	data   []byte
}

var questionHelpAssetData = map[string][]byte{
	"commands-basic.png":        questionHelpBasicPNG,
	"commands-session-user.png": questionHelpSessionUserPNG,
	"commands-image-tools.png":  questionHelpImageToolsPNG,
}

var questionHelpCards = mustBuildQuestionHelpCards(questionHelpCatalog.Cards, questionHelpAssetData)

func mustBuildQuestionHelpCards(catalogCards []questionHelpCatalogCard, assets map[string][]byte) []questionHelpCard {
	cards := make([]questionHelpCard, 0, len(catalogCards))

	for _, source := range catalogCards {
		data, ok := assets[source.Asset]
		if !ok {
			panic(fmt.Sprintf("question help card %q references unknown asset %q", source.ID, source.Asset))
		}

		sum := sha256.Sum256(data)
		actualSHA256 := hex.EncodeToString(sum[:])

		if actualSHA256 != source.SHA256 {
			panic(fmt.Sprintf("question help card %q SHA-256 = %q, want approved %q", source.ID, actualSHA256, source.SHA256))
		}

		cards = append(cards, questionHelpCard{
			id:     source.ID,
			asset:  source.Asset,
			sha256: source.SHA256,
			data:   data,
		})
	}

	if len(cards) != len(assets) {
		panic(fmt.Sprintf("question help catalog cards = %d, embedded assets = %d", len(cards), len(assets)))
	}

	return cards
}

func questionHelpClientRequestID(meta *messageContext, part string) string {
	return replyClientRequestID(meta, "question-help", part)
}

func sendQuestionHelpText(ctx context.Context, s *Service, meta *messageContext, message, part string) error {
	command := replyCommand(meta, message)

	command.ClientRequestID = questionHelpClientRequestID(meta, part)

	if err := s.irisClient.SendReply(replyContext(ctx), command); err != nil {
		return fmt.Errorf("send question help text: %w", err)
	}

	return nil
}

func sendQuestionHelpCards(ctx context.Context, s *Service, meta *messageContext) error {
	commands := make([]ImageReplyCommand, 0, len(questionHelpCards))

	for _, card := range questionHelpCards {
		command := imageReplyCommandWithMIME(meta, card.data, "image/png")

		command.ClientRequestID = questionHelpClientRequestID(meta, card.id)
		commands = append(commands, command)
	}

	if ordered, ok := s.imageReplier.(draw.OrderedImageReplySender); ok {
		if err := ordered.SendImageReplies(replyContext(ctx), commands); err != nil {
			return fmt.Errorf("send ordered question help cards: %w", err)
		}

		return nil
	}

	for i, command := range commands {
		if err := s.imageReplier.SendImageReply(replyContext(ctx), command); err != nil {
			return fmt.Errorf("send question help card %s: %w", questionHelpCards[i].id, err)
		}
	}

	return nil
}
