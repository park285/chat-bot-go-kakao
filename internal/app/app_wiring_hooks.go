package app

import (
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
)

var (
	newMetrics              = observability.NewMetrics
	createValkeyClient      = newValkeyClient
	buildBotRuntimeForApp   = buildBotRuntime
	openSessionMetadataRepo = openMetadataRepo
	verifyRequiredSchema    = dbmigrate.VerifyRequiredSchemaPGX
)
