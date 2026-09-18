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

// Repository는 사용량 기록·조회·보존 정리의 필수 저장소 계약이다.
type Repository interface {
	Record(ctx context.Context, canonicalMessageID, userID string, tokens int64) error
	Get(ctx context.Context, userID string) (usage.DailyUsage, error)
	PruneBefore(ctx context.Context, before time.Time, limit int) (int64, error)
}

type usageLedger interface {
	Reserve(ctx context.Context, canonicalMessageID, userID string, tokens int64) (usage.Reservation, error)
	Finalize(ctx context.Context, canonicalMessageID string, tokens int64, preserve bool) error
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

// 프로덕션 usage repo가 outbox/guard 계약에서 이탈(메서드 rename 등)하면 런타임 type assertion이
// 무음으로 비-outbox 경로로 강등되므로, 컴파일 타임에 계약 일치를 고정한다.
var (
	_ replyOutbox       = (*usage.Repository)(nil)
	_ replySessionGuard = (*usage.Repository)(nil)
)
