package bot

import (
	"context"
	"log/slog"
	"strings"
	"sync"
	"sync/atomic"
	"time"

	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/adminchat"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/law"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sessioncmd"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sim"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

type commandDispatcher interface {
	dispatch(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) bool
}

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
	law       law.Controller
	profile   profile.Controller
	session   sessioncmd.Controller
	sim       sim.Controller
}

func buildCommandControllers(service *Service) commandControllers {
	return commandControllers{
		admin:     adminchat.NewController(adminchatDepsVal(service)),
		chatStats: chatstats.Controller{Deps: chatstatsDepsVal(service)},
		draw:      newDrawPackageController(service),
		image:     newImagePackageController(service),
		law:       newLawPackageController(service),
		profile:   profile.Controller{Deps: profileDepsVal(service)},
		session:   sessioncmd.Controller{Deps: sessionCmdDeps(service)},
		sim:       sim.Controller{Deps: simDepsVal(service)},
	}
}

func newCommandRouter(service *Service) *commandRouter {
	return &commandRouter{service: service, handlers: commandHandlers}
}

func dispatchCommand(ctx context.Context, s *Service, meta *types.MessageContext, parsed parse.ParsedCommand) bool {
	return s != nil && s.commands != nil && s.commands.dispatch(ctx, meta, parsed)
}

func (r *commandRouter) dispatch(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) bool {
	handler, ok := r.handlers[parsed.Kind]
	if !ok {
		return false
	}

	if r.service.rejectIfBanned(meta) {
		return true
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
	parse.CommandSim: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.sim.HandleSimHelpCommand(ctx, meta, parsed)
	},
	parse.CommandSimStart: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.sim.HandleSimStartCommand(ctx, meta, parsed)
	},
	parse.CommandSimAction: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.sim.HandleSimActionCommand(ctx, meta, parsed)
	},
	parse.CommandSimSave: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.sim.HandleSimSaveCommand(ctx, meta, parsed)
	},
	parse.CommandSimResume: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.sim.HandleSimResumeCommand(ctx, meta, parsed)
	},
	parse.CommandSimReset: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.sim.HandleSimResetCommand(ctx, meta, parsed)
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
	parse.CommandLaw: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.law.HandleLawCommand(ctx, meta, parsed)
	},
	parse.CommandLawTip: func(r *commandRouter, ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
		r.service.controllers.law.HandleLawTipCommand(ctx, meta, parsed)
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
	if meta != nil && strings.EqualFold(strings.TrimSpace(meta.RoomType), "DirectChat") {
		return value
	}

	return contextIDDirectChatOnlyReply
}

type inlineCommandJobsContextKey struct{}

func withInlineCommandJobs(ctx context.Context) context.Context {
	return context.WithValue(ctx, inlineCommandJobsContextKey{}, true)
}

func enqueueCommandJob(ctx context.Context, s *Service, commandKind string, meta *types.MessageContext, release func(), run func(context.Context, *types.MessageContext)) bool {
	if s == nil || s.commandPool == nil || run == nil {
		return false
	}

	jobMeta := cloneMessageContext(meta)
	ceiling := commandJobTimeout(s, commandKind)
	releaseOnce := sync.OnceFunc(func() { releaseCommandLock(release) })

	if s.inlineCommandJobs || inlineCommandJobs(ctx) {
		jobCtx := context.WithoutCancel(ctx)
		cancel := func() {}

		if ceiling > 0 {
			jobCtx, cancel = context.WithTimeoutCause(jobCtx, ceiling, workerpool.ErrJobTimeout)
		}

		defer cancel()
		defer releaseOnce()

		runPaidCommandJob(jobCtx, s, jobMeta, run)

		return true
	}

	finishInbox := webhookinbox.BeginManagedChild(ctx)
	replyStageStarted := new(atomic.Bool)

	ctx = question.WithReplyStageObserver(ctx, replyStageStarted)

	var finalizeOnce sync.Once

	finalize := func(cleanupCtx context.Context, outcome workerpool.JobOutcome) {
		finalizeOnce.Do(func() {
			releaseOnce()

			if outcome == workerpool.JobOutcomeRejected {
				s.observeCommandQueueFull(commandKind, meta)
			}

			if outcome == workerpool.JobOutcomeTimeout && replyStageStarted.Load() {
				// COMMIT 결과 불명 뒤의 일시적인 SELECT 부재는 stage 실패를 확정하지 않는다.
				finishInbox(outcome)

				return
			}

			finishInbox(commandInboxOutcome(cleanupCtx, s, commandKind, jobMeta, outcome))
		})
	}
	result := s.commandPool.TrySubmitResult(workerpool.JobSpec{
		Context:     ctx,
		Kind:        commandKind,
		Timeout:     ceiling,
		MaxQueueAge: s.workerPolicy.commandMaxQueueAge,
		Run: func(jobCtx context.Context) {
			runPaidCommandJob(jobCtx, s, jobMeta, run)
		},
		Finalize: func(cleanupCtx context.Context, outcome workerpool.JobOutcome) { finalize(cleanupCtx, outcome) },
	})

	if !result.Accepted && !result.FinalizerClaimed {
		finalize(ctx, workerpool.JobOutcomeRejected)
	}

	return result.Accepted
}

func (s *Service) observeCommandQueueFull(commandKind string, meta *types.MessageContext) {
	s.metrics.ObserveCommandQueueFull()

	if s.logger == nil || meta == nil {
		return
	}

	s.logger.Warn("command_queue_full",
		slog.String("command_kind", commandKind),
		slog.String("room", meta.RoomID),
		slog.String("user_id", meta.UserID),
	)
}

func inlineCommandJobs(ctx context.Context) bool {
	inline, ok := ctx.Value(inlineCommandJobsContextKey{}).(bool)

	return ok && inline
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
	if s == nil {
		return 0
	}

	return s.workerPolicy.chatSummaryMaxQueueAge + s.workerPolicy.chatSummaryJobTimeout + s.workerPolicy.chatSummaryCleanupTimeout + userLockSlack
}

func commandJobTimeout(s *Service, commandKind string) time.Duration {
	if s == nil {
		return 0
	}

	switch commandKind {
	case string(parse.CommandAsk):
		if s.workerPolicy.commandAskJobTimeout > 0 {
			return s.workerPolicy.commandAskJobTimeout
		}

		if s.streamGen != nil {
			return s.streamGenerationTimeout
		}

		return s.generationTimeout
	case string(types.LockScopeImage):
		if s.workerPolicy.commandImageJobTimeout > 0 {
			return s.workerPolicy.commandImageJobTimeout
		}

		return s.imageVisionTimeout + s.generationTimeout
	case string(parse.CommandLaw):
		if s.workerPolicy.commandLawJobTimeout > 0 {
			return s.workerPolicy.commandLawJobTimeout
		}

		return s.lawKeywordExtractionTimeout + s.generationTimeout
	case string(parse.CommandStock):
		return s.workerPolicy.commandStockJobTimeout
	case "sim":
		if s.workerPolicy.commandSimJobTimeout > 0 {
			return s.workerPolicy.commandSimJobTimeout
		}

		return 2 * s.generationTimeout
	default:
		return s.generationTimeout
	}
}

func commandLockTimeout(s *Service, jobTimeout time.Duration) time.Duration {
	if s == nil {
		return 0
	}

	if jobTimeout <= 0 {
		jobTimeout = s.generationTimeout
	}

	return s.workerPolicy.commandMaxQueueAge + jobTimeout + s.workerPolicy.commandCleanupTimeout + userLockSlack
}
