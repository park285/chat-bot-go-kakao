package sessioncmd

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

// 저장된 사용자 설정을 읽거나 바꾸지 않고 고정 primary 모델만 알린다.
func (s Controller) handleSessionModelCommand(ctx context.Context, meta *types.MessageContext, _ parse.ParsedCommand) {
	message := s.Deps.Messages.Get("bot.session.model_fixed", messageprovider.P("Model", s.Deps.DefaultChatModel))
	s.Deps.Runtime.SendSessionReply(ctx, meta, message, "send_session_model_fixed_message_failed")
}
