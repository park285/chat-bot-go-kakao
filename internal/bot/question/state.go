package question

import (
	"context"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/questionhelp"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
)

// State는 질문 usage/outbox와 상태 조회의 설정을 소유한다. Service 시작 전에 조립한다.
type State struct {
	HelpCards       *questionhelp.Limiter
	Usage           Repository
	RetentionDays   int
	LookupTimeout   time.Duration
	WriteTimeout    time.Duration
	PruneTimeout    time.Duration
	ReportFailure   func(context.Context)
	ReportPermanent func(context.Context)
}

// Repository는 exact-reply outbox, 사용량 조회, 보존 정리의 필수 저장소 계약이다.
// 사용량 회계는 StageReply의 예약과 MarkReplyDelivered의 확정으로만 이뤄진다.
// Outbox를 구현하지 않는 저장소로 강등해 ledger에 직접 기록하는 경로는 두지 않는다.
type Repository interface {
	usageRetention
	replyOutbox
}

type usageRetention interface {
	Get(ctx context.Context, userID string) (usage.DailyUsage, error)
	PruneBefore(ctx context.Context, before time.Time, limit int) (int64, error)
}

type replyOutbox interface {
	LoadReply(ctx context.Context, canonicalMessageID string) (usage.StagedReply, bool, error)
	StageReply(ctx context.Context, staged usage.StagedReply) (usage.StagedReply, error)
	MarkReplyDelivered(ctx context.Context, canonicalMessageID string) error
	ClearReply(ctx context.Context, canonicalMessageID string) error
	BlockReply(ctx context.Context, canonicalMessageID string) error
}

type replySessionGuard interface {
	CheckSessionReplyAllowed(ctx context.Context, sessionID string) error
}

// 프로덕션 usage repo가 guard 계약에서 이탈(메서드 rename 등)하면 런타임 type assertion이
// 무음으로 guard를 건너뛰므로, 컴파일 타임에 계약 일치를 고정한다.
var (
	_ Repository        = (*usage.Repository)(nil)
	_ replySessionGuard = (*usage.Repository)(nil)
)
