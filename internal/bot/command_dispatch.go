package bot

import (
	"context"
	"log/slog"
	"strings"
	"sync"
	"sync/atomic"
	"time"

	"github.com/park285/iris-client-go/v5/webhook"
	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/adminchat"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sessioncmd"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

type commandHandler func(*commandRouter, context.Context, *types.MessageContext, parse.ParsedCommand)

type commandRouter struct {
	service  *Service
	handlers map[parse.CommandKind]commandHandler
}

type commandControllers struct {
	admin     adminchat.Controller
	chatStats chatstats.Controller
	draw      draw.Controller
	image     image.Controller
	profile   profile.Controller
	session   sessioncmd.Controller
}

func buildCommandControllers(service *Service) commandControllers {
	return commandControllers{
		admin:     adminchat.NewController(adminchatDepsVal(service)),
		chatStats: chatstats.Controller{Deps: chatstatsDepsVal(service)},
		draw:      newDrawPackageController(service),
		image:     newImagePackageController(service),
		profile:   profile.Controller{Deps: profileDepsVal(service)},
		session:   sessioncmd.Controller{Deps: sessionCmdDeps(service)},
	}
}

func newCommandRouter(service *Service) *commandRouter {
	return &commandRouter{service: service, handlers: commandHandlers}
}

func (r *commandRouter) dispatch(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) bool {
	handler, ok := r.handlers[parsed.Kind]
	if !ok {
		return false
	}

	handler(r, ctx, meta, parsed)

	return true
}

var commandHandlers = map[parse.CommandKind]commandHandler{
	parse.CommandAskUsage: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.handleAskUsageCommand(ctx, meta, parsed)
	},
	parse.CommandAskUsageText: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.handleAskUsageCommand(ctx, meta, parsed)
	},
	parse.CommandAsk: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.handleAskCommand(ctx, meta, parsed)
	},
	parse.CommandRoomID: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, _ parse.ParsedCommand) {
		r.service.sendReplyWithPolicy(ctx, meta, contextIDCommandReply(meta, meta.RoomID), types.ReplyPolicy{FailureLog: "send_room_id_failed"})
	},
	parse.CommandUserID: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, _ parse.ParsedCommand) {
		r.service.sendReplyWithPolicy(ctx, meta, contextIDCommandReply(meta, meta.UserID), types.ReplyPolicy{FailureLog: "send_user_id_failed"})
	},
	parse.CommandThreadRepliesOn: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, _ parse.ParsedCommand) {
		handleThreadReplyToggle(ctx, r.service, meta, true)
	},
	parse.CommandThreadRepliesOff: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, _ parse.ParsedCommand) {
		handleThreadReplyToggle(ctx, r.service, meta, false)
	},
	parse.CommandPersonaStatus: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, _ parse.ParsedCommand) {
		handlePersonaStatus(ctx, r.service, meta)
	},
	parse.CommandPersonaSet: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		handlePersonaSet(ctx, r.service, meta, parsed)
	},
	parse.CommandAskImage: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.image.HandleAskImageCommand(ctx, meta, parsed)
	},
	parse.CommandAskImageTip: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.image.HandleAskImageTipCommand(ctx, meta, parsed)
	},
	parse.CommandDrawImage: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.draw.HandleDrawImageCommand(ctx, meta, parsed)
	},
	parse.CommandDrawImageTip: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.draw.HandleDrawImageTipCommand(ctx, meta, parsed)
	},
	parse.CommandProfile: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.profile.HandleProfileCommand(ctx, meta, parsed)
	},
	parse.CommandProfileTip: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.profile.HandleProfileTipCommand(ctx, meta, parsed)
	},
	parse.CommandWho: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.profile.HandleWhoCommand(ctx, meta, parsed)
	},
	parse.CommandWhoTip: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.profile.HandleWhoTipCommand(ctx, meta, parsed)
	},
	parse.CommandNickSearch: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.profile.HandleNickSearchCommand(ctx, meta, parsed)
	},
	parse.CommandNickSearchTip: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.profile.HandleNickSearchTipCommand(ctx, meta, parsed)
	},
	parse.CommandDesignatedList: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.profile.HandleDesignatedListCommand(ctx, meta, parsed)
	},
	parse.CommandDesignatedSearch: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.profile.HandleDesignatedSearchCommand(ctx, meta, parsed)
	},
	parse.CommandReset: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.session.HandleResetCommand(ctx, meta, parsed)
	},
	parse.CommandHangang: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.handleHangangCommand(ctx, meta, parsed)
	},
	parse.CommandStock: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.handleStockCommand(ctx, meta, parsed)
	},
	parse.CommandStockTip: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.handleStockCommand(ctx, meta, parsed)
	},
	parse.CommandChatSummary: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		release, ok := r.service.acquireUserLock(ctx, meta, types.LockScopeSummary, summaryLockTimeout(r.service))
		if !ok {
			return
		}

		r.service.controllers.chatStats.HandleChatSummaryCommand(ctx, meta, parsed, release)
	},
	parse.CommandChatVolume: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.chatStats.HandleChatVolumeCommand(ctx, meta, parsed)
	},
	parse.CommandChatStats: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.chatStats.HandleChatStatsCommand(ctx, meta, parsed)
	},
	parse.CommandConvert: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.handleConvertCommand(ctx, meta, parsed)
	},
	parse.CommandConvertTip: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.handleConvertTipCommand(ctx, meta, parsed)
	},
	parse.CommandAdmin: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.admin.HandleAdminCommand(ctx, meta, parsed.Admin)
	},
	parse.CommandSessionList: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.session.HandleSessionListCommand(ctx, meta, parsed)
	},
	parse.CommandSessionLoad: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.session.HandleSessionLoadCommand(ctx, meta, parsed)
	},
	parse.CommandSessionNew: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.session.HandleSessionNewCommand(ctx, meta, parsed)
	},
	parse.CommandSessionDelete: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.session.HandleSessionDeleteCommand(ctx, meta, parsed)
	},
	parse.CommandSessionPin: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.session.HandleSessionPinCommand(ctx, meta, parsed)
	},
	parse.CommandSessionUnpin: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.session.HandleSessionUnpinCommand(ctx, meta, parsed)
	},
}

const contextIDDirectChatOnlyReply = "이 명령은 1:1 대화에서만 사용할 수 있습니다."

func contextIDCommandReply(meta *types.MessageContext, value string) string {
	if meta != nil && strings.EqualFold(strings.TrimSpace(meta.RoomType), webhook.RoomTypeDirectChat) {
		return value
	}

	return contextIDDirectChatOnlyReply
}

func enqueueCommandJob(ctx context.Context, s *Service, commandKind string, meta *types.MessageContext, release func(), run func(context.Context, *types.MessageContext)) bool {
	ceiling := commandJobTimeout(s, commandKind)
	if ceiling <= 0 {
		releaseCommandLock(release)

		return false
	}

	replyStageStarted := new(atomic.Bool)

	ctx = question.WithReplyStageObserver(ctx, replyStageStarted)

	sideEffectStarted := new(atomic.Bool)

	ctx = withCommandSideEffectObserver(ctx, sideEffectStarted)

	return submitManagedChildJob(ctx, s.commandPool, meta, types.ManagedChildJob{
		Kind:        commandKind,
		Timeout:     ceiling,
		MaxQueueAge: s.workerPolicy.commandMaxQueueAge,
		Release:     release,
		Run: func(jobCtx context.Context, jobMeta *types.MessageContext) {
			runPaidCommandJob(jobCtx, s, jobMeta, run)
		},
		Settle: func(cleanupCtx context.Context, jobMeta *types.MessageContext, outcome workerpool.JobOutcome) workerpool.JobOutcome {
			if outcome == workerpool.JobOutcomeRejected {
				s.observeCommandQueueFull(commandKind, meta)
			}

			if settled, ok := startedCommandTimeoutOutcome(outcome, replyStageStarted.Load(), sideEffectStarted.Load()); ok {
				return settled
			}

			return commandInboxOutcome(cleanupCtx, s, commandKind, jobMeta, outcome)
		},
	})
}

// submitManagedChildJob은 현재 inbox 처리에 자식 작업 하나를 등록하고 pool에 제출한다.
// 제출이 finalizer 예약 없이 거절되면(pool 없음 포함) 요청 context의 취소만 떼어 여기서 바로 정산한다.
// 정산은 작업당 한 번이며 Settle → Release → inbox 완료 순서를 지킨다.
func submitManagedChildJob(ctx context.Context, pool managedTaskQueue, meta *types.MessageContext, job types.ManagedChildJob) bool {
	jobMeta := cloneMessageContext(meta)
	finishInbox := webhookinbox.BeginManagedChild(ctx)

	var finalizeOnce sync.Once

	finalize := func(cleanupCtx context.Context, outcome workerpool.JobOutcome) {
		finalizeOnce.Do(func() {
			finishInbox(settleThenRelease(cleanupCtx, job, jobMeta, outcome))
		})
	}

	var result workerpool.ManagedSubmitResult

	if pool != nil {
		result = pool.TrySubmitResult(workerpool.JobSpec{
			Context:     ctx,
			Kind:        job.Kind,
			Timeout:     job.Timeout,
			MaxQueueAge: job.MaxQueueAge,
			Run: func(jobCtx context.Context) {
				job.Run(jobCtx, jobMeta)
			},
			Finalize: finalize,
		})
	}

	if !result.Accepted && !result.FinalizerClaimed {
		finalize(context.WithoutCancel(ctx), workerpool.JobOutcomeRejected)
	}

	return result.Accepted
}

// settleThenRelease는 Settle이 panic해도 잠금을 푼다. TTL 없는 draw 잠금이 사용자에게 영구히 남지 않게 한다.
func settleThenRelease(ctx context.Context, job types.ManagedChildJob, meta *types.MessageContext, outcome workerpool.JobOutcome) workerpool.JobOutcome {
	if job.Release != nil {
		defer job.Release()
	}

	return job.Settle(ctx, meta, outcome)
}

func cloneMessageContext(meta *types.MessageContext) *types.MessageContext {
	if meta == nil {
		return &types.MessageContext{}
	}

	cloned := *meta

	return &cloned
}

func startedCommandTimeoutOutcome(outcome workerpool.JobOutcome, replyStageStarted, sideEffectStarted bool) (workerpool.JobOutcome, bool) {
	if outcome != workerpool.JobOutcomeTimeout {
		return outcome, false
	}

	if replyStageStarted {
		// COMMIT 결과 불명 뒤의 일시적인 SELECT 부재는 stage 실패를 확정하지 않는다.
		return outcome, true
	}

	if sideEffectStarted {
		// outbox 없는 명령이 전송을 시작한 뒤 timeout되면 사용자가 결과를 받았는지 알 수 없다.
		// 실패 안내를 보내거나 permanent로 닫지 않고 manual_review로 넘긴다.
		return webhookinbox.JobOutcomeUnknown, true
	}

	return outcome, false
}

func (s *Service) observeCommandQueueFull(commandKind string, meta *types.MessageContext) {
	s.metrics.ObserveCommandQueueFull()

	if meta == nil {
		return
	}

	s.logger.Warn("command_queue_full",
		slog.String("command_kind", commandKind),
		slog.String("room", meta.RoomID),
		slog.String("user_id", privacylog.Ref(meta.UserID)),
	)
}

func releaseCommandLock(release func()) {
	if release != nil {
		release()
	}
}

func askLockTimeout(s *Service) time.Duration {
	return commandLockTimeout(s, commandJobTimeout(s, string(parse.CommandAsk)))
}

func imageLockTimeout(s *Service) time.Duration {
	return commandLockTimeout(s, commandJobTimeout(s, string(types.LockScopeImage)))
}

func summaryLockTimeout(s *Service) time.Duration {
	return s.workerPolicy.chatSummaryMaxQueueAge + s.workerPolicy.chatSummaryJobTimeout + s.workerPolicy.chatSummaryCleanupTimeout + userLockSlack
}

// drawQuotaLease는 그림 quota claim이 대기·실행·정리 예산과 잠금 여유를 모두 덮게 잡는 lease다.
func drawQuotaLease(s *Service) time.Duration {
	return s.workerPolicy.drawMaxQueueAge + s.workerPolicy.drawJobTimeout + max(s.workerPolicy.drawCleanupTimeout, 0) + userLockSlack
}

func commandJobTimeout(s *Service, commandKind string) time.Duration {
	switch commandKind {
	case string(parse.CommandAsk):
		return s.workerPolicy.commandAskJobTimeout
	case string(types.LockScopeImage):
		return s.workerPolicy.commandImageJobTimeout
	case string(parse.CommandStock):
		return s.workerPolicy.commandStockJobTimeout
	default:
		return 0
	}
}

func commandLockTimeout(s *Service, jobTimeout time.Duration) time.Duration {
	return s.workerPolicy.commandMaxQueueAge + jobTimeout + s.workerPolicy.commandCleanupTimeout + userLockSlack
}
