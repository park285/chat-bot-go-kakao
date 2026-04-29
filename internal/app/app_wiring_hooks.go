package app

import (
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
)

var (
	newMetrics              = observability.NewMetrics
	createValkeyClient      = newValkeyClient
	buildBotRuntimeForApp   = buildBotRuntime
	openSessionMetadataRepo = openMetadataRepo
)
