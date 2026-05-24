package bot

import (
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type IncomingMessage = bottypes.IncomingMessage

type IncomingMentionTarget = bottypes.IncomingMentionTarget

type MentionTarget = bottypes.MentionTarget

type ReplyCommand = bottypes.ReplyCommand

type ImageReplyCommand = draw.ImageReplyCommand

type MarkdownReplyCommand = bottypes.MarkdownReplyCommand
