package sessioncmd

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

const fixedChatModel = "gpt-5.6-luna"

// 저장된 사용자 설정을 읽거나 바꾸지 않고 고정 primary 모델만 알린다.
func (s Controller) handleSessionModelCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	s.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.session.model_fixed"), "send_session_model_fixed_message_failed")
}
