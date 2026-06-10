package bot

import (
	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
)

// chatstats는 25개 하위 패키지 중 마지막으로 bottypes 별칭에 합류했다.
// 별칭이 깨지면(독립 struct로 회귀하면) 아래 대입이 컴파일 단계에서 실패하며,
// 직전 변환 계층이 손실시키던 ActiveSessionID/ActiveThreadID/SessionTemperature/
// MemoryEnabled 4필드 보존도 타입 동일성으로 함께 보장된다.
var (
	_ *chatstats.MessageMeta  = (*messageContext)(nil)
	_ chatstats.MentionTarget = IncomingMentionTarget{}
)
