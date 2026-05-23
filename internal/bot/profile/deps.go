package profile

import (
	"context"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

type Controller struct {
	Deps Deps
}

type Deps struct {
	Runtime         Runtime
	ProfileLookup   LookupClient
	NicknameHistory NicknameHistoryStore
	Messages        *messageprovider.Provider
	Logger          *slog.Logger
}

type Runtime interface {
	SendReplyWithPolicy(ctx context.Context, meta *messageContext, message, failureLog string) bool
	RejectIfBanned(meta *messageContext) bool
	DownloadImage(ctx context.Context, imageURL string) (*ImageDownloadResult, error)
	SendImageReply(ctx context.Context, cmd ImageReplyCommand) error
	ReplyContext(ctx context.Context) context.Context
	MentionTargetsWithPromptNames(prompt string, targets []IncomingMentionTarget) []IncomingMentionTarget
	ImageReplyCommand(meta *messageContext, imageData []byte) ImageReplyCommand
}

type messageContext = bottypes.MessageContext

type IncomingMentionTarget = bottypes.IncomingMentionTarget

type ImageReplyCommand = draw.ImageReplyCommand

type ImageDownloadResult = image.ImageDownloadResult

type NicknameHistoryEntry = chatstats.NicknameHistoryEntry
