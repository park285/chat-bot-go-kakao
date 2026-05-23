package bot

import (
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
)

type (
	MemoryHit                = memcapture.Hit
	MemoryRecord             = memcapture.Record
	MemoryContext            = memcapture.Context
	MemoryCaptureRequest     = memcapture.CaptureRequest
	MemoryCaptureCoordinator = memcapture.Coordinator
)

var NewMemoryCaptureCoordinator = memcapture.NewCoordinator
