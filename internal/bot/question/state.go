package question

import (
	"context"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/questionhelp"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
)

type State struct {
	HelpCards       *questionhelp.Limiter
	Usage           Repository
	Retention       *PruneRotation
	RetentionDays   int
	LookupTimeout   time.Duration
	WriteTimeout    time.Duration
	PruneTimeout    time.Duration
	ReportFailure   func(context.Context)
	ReportPermanent func(context.Context)
}

type Repository interface {
	usageLookup
	replyOutbox
}

type usageLookup interface {
	Get(ctx context.Context, userID string) (usage.DailyUsage, error)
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

var (
	_ Repository        = (*usage.Repository)(nil)
	_ replySessionGuard = (*usage.Repository)(nil)
)
