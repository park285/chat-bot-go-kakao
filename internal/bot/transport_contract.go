package bot

import (
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
)

type IncomingMessage = bottypes.IncomingMessage

type IncomingMentionTarget = bottypes.IncomingMentionTarget

type MentionTarget = bottypes.MentionTarget

type ReplyCommand = bottypes.ReplyCommand

type ImageReplyCommand = draw.ImageReplyCommand

type MarkdownReplyCommand = bottypes.MarkdownReplyCommand
