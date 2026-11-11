package bot

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

func (r serviceRuntime) EnqueueDrawJob(ctx context.Context, meta *types.MessageContext, job types.ManagedChildJob) bool {
	return submitManagedChildJob(ctx, r.drawPool, meta, job)
}

func (r serviceRuntime) ReportProcessingUnknown(ctx context.Context) {
	webhookinbox.ReportProcessingUnknown(ctx)
}

func (r serviceRuntime) IsImageQuotaExemptRoom(meta *types.MessageContext) bool {
	return isImageQuotaExemptRoom(r.imageQuotaExemptRooms, meta)
}

func (r serviceRuntime) IsImageQuotaExemptUser(meta *types.MessageContext) bool {
	return isImageQuotaExemptUser(r.imageQuotaExemptUsers, meta)
}

func drawDepsVal(s *Service) draw.Deps {
	quotaLimit := 0

	if s.quotaEnforcer != nil {
		quotaLimit = s.quotaEnforcer.Limit()
	}

	return draw.Deps{
		Runtime: serviceRuntime{s},

		Sessions:     s.sessions,
		ImageCreator: s.imageCreator,
		ImageReplier: s.imageReplier,
		Guard:        s.guard,
		Messages:     s.messages,
		Prompts:      s.prompts,
		Metrics:      s.metrics,
		Logger:       s.logger,
		DrawStates:   s.drawStates,
		Operations:   s.quotaEnforcer,
		AcquirePaidWork: func(ctx context.Context, meta *types.MessageContext) (func(), bool) {
			return acquirePaidWork(ctx, s, meta, types.ExecutionLaneDraw)
		},
		JobTimeout:     s.workerPolicy.drawJobTimeout,
		MaxQueueAge:    s.workerPolicy.drawMaxQueueAge,
		QuotaLease:     drawQuotaLease(s),
		QuotaLimit:     quotaLimit,
		AskLockTimeout: askLockTimeout(s),
	}
}

var _ draw.Runtime = serviceRuntime{}

func newDrawPackageController(s *Service) draw.Controller {
	return draw.Controller{Deps: drawDepsVal(s)}
}
