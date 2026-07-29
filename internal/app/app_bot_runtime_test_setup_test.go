package app

import (
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type buildBotRuntimeTestSetup struct {
	cfg           *config.Config
	msgProvider   *messageprovider.Provider
	promptStore   *prompt.Store
	userTemplates *prompt.UserTemplateStore
	sessionStore  *session.Store
	valkeyClient  valkey.Client
}
