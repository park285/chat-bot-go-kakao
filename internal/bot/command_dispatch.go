package bot

import (
	"context"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/adminchat"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/convert"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/hangang"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memorycmd"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sessioncmd"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sim"
)

type commandHandler func(*Service, context.Context, *messageContext, parse.ParsedCommand)

type commandRouter struct {
	handlers map[parse.CommandKind]commandHandler
}

func newCommandRouter() commandRouter {
	return commandRouter{handlers: commandHandlers}
}

func (r commandRouter) dispatch(ctx context.Context, svc *Service, meta *messageContext, parsed parse.ParsedCommand) bool {
	handler, ok := r.handlers[parsed.Kind]
	if !ok {
		return false
	}

	handler(svc, ctx, meta, parsed)

	return true
}

var commandHandlers = map[parse.CommandKind]commandHandler{
	parse.CommandAskUsage: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		s.handleAskUsageCommand(ctx, meta, parsed)
	},
	parse.CommandAsk: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		s.handleAskCommand(ctx, meta, parsed)
	},
	parse.CommandAskImage: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		newImagePackageController(s).HandleAskImageCommand(ctx, meta, parsed)
	},
	parse.CommandAskImageTip: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		newImagePackageController(s).HandleAskImageTipCommand(ctx, meta, parsed)
	},
	parse.CommandDrawImage: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		newDrawPackageController(s).HandleDrawImageCommand(ctx, meta, parsed)
	},
	parse.CommandDrawImageTip: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		newDrawPackageController(s).HandleDrawImageTipCommand(ctx, meta, parsed)
	},
	parse.CommandProfile: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(profile.Controller{Deps: profileDepsVal(s)}).HandleProfileCommand(ctx, meta, parsed)
	},
	parse.CommandProfileTip: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(profile.Controller{Deps: profileDepsVal(s)}).HandleProfileTipCommand(ctx, meta, parsed)
	},
	parse.CommandWho: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(profile.Controller{Deps: profileDepsVal(s)}).HandleWhoCommand(ctx, meta, parsed)
	},
	parse.CommandWhoTip: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(profile.Controller{Deps: profileDepsVal(s)}).HandleWhoTipCommand(ctx, meta, parsed)
	},
	parse.CommandNickSearch: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(profile.Controller{Deps: profileDepsVal(s)}).HandleNickSearchCommand(ctx, meta, parsed)
	},
	parse.CommandNickSearchTip: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(profile.Controller{Deps: profileDepsVal(s)}).HandleNickSearchTipCommand(ctx, meta, parsed)
	},
	parse.CommandDesignatedList: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(profile.Controller{Deps: profileDepsVal(s)}).HandleDesignatedListCommand(ctx, meta, parsed)
	},
	parse.CommandDesignatedSearch: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(profile.Controller{Deps: profileDepsVal(s)}).HandleDesignatedSearchCommand(ctx, meta, parsed)
	},
	parse.CommandSim: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sim.Controller{Deps: simDepsVal(s)}).HandleSimHelpCommand(ctx, meta, parsed)
	},
	parse.CommandSimStart: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sim.Controller{Deps: simDepsVal(s)}).HandleSimStartCommand(ctx, meta, parsed)
	},
	parse.CommandSimAction: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sim.Controller{Deps: simDepsVal(s)}).HandleSimActionCommand(ctx, meta, parsed)
	},
	parse.CommandSimSave: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sim.Controller{Deps: simDepsVal(s)}).HandleSimSaveCommand(ctx, meta, parsed)
	},
	parse.CommandSimResume: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sim.Controller{Deps: simDepsVal(s)}).HandleSimResumeCommand(ctx, meta, parsed)
	},
	parse.CommandSimReset: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sim.Controller{Deps: simDepsVal(s)}).HandleSimResetCommand(ctx, meta, parsed)
	},
	parse.CommandReset: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessioncmd.Controller{Deps: sessionCmdDeps(s)}).HandleResetCommand(ctx, meta, parsed)
	},
	parse.CommandResetMemory: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessioncmd.Controller{Deps: sessionCmdDeps(s)}).HandleResetMemoryCommand(ctx, meta, parsed)
	},
	parse.CommandMemoryOff: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(memorycmd.Controller{Deps: memoryCmdDepsVal(s)}).HandleMemoryOffCommand(ctx, meta, parsed)
	},
	parse.CommandMemoryOn: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(memorycmd.Controller{Deps: memoryCmdDepsVal(s)}).HandleMemoryOnCommand(ctx, meta, parsed)
	},
	parse.CommandHangang: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(hangang.Controller{Deps: hangangDepsVal(s)}).HandleHangangCommand(ctx, meta, parsed)
	},
	parse.CommandChatSummary: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(chatstats.Controller{Deps: chatstatsDepsVal(s)}).HandleChatSummaryCommand(ctx, meta, parsed)
	},
	parse.CommandChatVolume: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(chatstats.Controller{Deps: chatstatsDepsVal(s)}).HandleChatVolumeCommand(ctx, meta, parsed)
	},
	parse.CommandChatStats: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(chatstats.Controller{Deps: chatstatsDepsVal(s)}).HandleChatStatsCommand(ctx, meta, parsed)
	},
	parse.CommandLaw: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		newLawPackageController(s).HandleLawCommand(ctx, meta, parsed)
	},
	parse.CommandLawTip: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		newLawPackageController(s).HandleLawTipCommand(ctx, meta, parsed)
	},
	parse.CommandConvert: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(convert.Controller{Deps: convertDepsVal(s)}).HandleConvertCommand(ctx, meta, parsed)
	},
	parse.CommandConvertTip: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(convert.Controller{Deps: convertDepsVal(s)}).HandleConvertTipCommand(ctx, meta, parsed)
	},
	parse.CommandAdmin: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		adminchat.NewController(adminchatDepsVal(s)).HandleAdminCommand(ctx, meta, parsed.Admin)
	},
	parse.CommandSessionList: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessioncmd.Controller{Deps: sessionCmdDeps(s)}).HandleSessionListCommand(ctx, meta, parsed)
	},
	parse.CommandSessionLoad: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessioncmd.Controller{Deps: sessionCmdDeps(s)}).HandleSessionLoadCommand(ctx, meta, parsed)
	},
	parse.CommandSessionNew: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessioncmd.Controller{Deps: sessionCmdDeps(s)}).HandleSessionNewCommand(ctx, meta, parsed)
	},
	parse.CommandSessionDelete: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessioncmd.Controller{Deps: sessionCmdDeps(s)}).HandleSessionDeleteCommand(ctx, meta, parsed)
	},
	parse.CommandSessionPin: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessioncmd.Controller{Deps: sessionCmdDeps(s)}).HandleSessionPinCommand(ctx, meta, parsed)
	},
	parse.CommandSessionUnpin: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessioncmd.Controller{Deps: sessionCmdDeps(s)}).HandleSessionUnpinCommand(ctx, meta, parsed)
	},
	parse.CommandSessionModel: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessioncmd.Controller{Deps: sessionCmdDeps(s)}).HandleSessionModelCommand(ctx, meta, parsed)
	},
	parse.CommandSessionModelSet: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessioncmd.Controller{Deps: sessionCmdDeps(s)}).HandleSessionModelSetCommand(ctx, meta, parsed)
	},
	parse.CommandSessionModelReset: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessioncmd.Controller{Deps: sessionCmdDeps(s)}).HandleSessionModelResetCommand(ctx, meta, parsed)
	},
}

type inlineCommandJobsContextKey struct{}

func withInlineCommandJobs(ctx context.Context) context.Context {
	return context.WithValue(ctx, inlineCommandJobsContextKey{}, true)
}

func enqueueCommandJob(ctx context.Context, s *Service, commandKind string, meta *messageContext, release func(), run func(context.Context, *messageContext)) bool {
	if s == nil || s.commandPool == nil || run == nil {
		return false
	}

	jobMeta := cloneMessageContext(meta)
	ceiling := maxCommandJobTimeout(s)

	if s.inlineCommandJobs || inlineCommandJobs(ctx) {
		jobCtx, cancel := detachedJobContextWithCeiling(ctx, ceiling)

		defer cancel()
		defer releaseCommandLock(release)

		run(jobCtx, jobMeta)

		return true
	}

	s.commandJobs.Add(1)

	if ok := s.commandPool.TrySubmit(func() {
		jobCtx, cancel := detachedJobContextWithCeiling(ctx, ceiling)

		defer cancel()
		defer s.commandJobs.Done()
		defer releaseCommandLock(release)

		run(jobCtx, jobMeta)
	}); !ok {
		s.commandJobs.Done()
		s.observeCommandQueueFull(commandKind, meta)

		return false
	}

	return true
}

func (s *Service) observeCommandQueueFull(commandKind string, meta *messageContext) {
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
	inline, _ := ctx.Value(inlineCommandJobsContextKey{}).(bool)

	return inline
}

func releaseCommandLock(release func()) {
	if release != nil {
		release()
	}
}

func (s *Service) askLockTimeout() time.Duration {
	lockTimeout := s.generationTimeout
	if s.streamGen != nil {
		lockTimeout = s.streamGenerationTimeout
	}

	return commandLockTimeout(s, lockTimeout)
}

func (s *Service) imageLockTimeout() time.Duration {
	return commandLockTimeout(s, s.imageVisionTimeout+s.generationTimeout)
}

func commandLockTimeout(s *Service, jobTimeout time.Duration) time.Duration {
	if jobTimeout <= 0 {
		jobTimeout = s.generationTimeout
	}

	maxJobTimeout := maxCommandJobTimeout(s)
	workers := max(s.commandWorkers, 1)
	queueSize := max(s.commandQueueSize, 0)

	queuedBatches := (queueSize + workers - 1) / workers

	return time.Duration(queuedBatches+2)*max(jobTimeout, maxJobTimeout) + userLockSlack
}

// maxCommandJobTimeout은 jobCtx의 상한 ceiling이며 두 불변을 전제한다.
// 이 ceiling은 jobCtx에서 직접 도는 소비자(sim store I/O, stage 간 glue)만 묶는다 — answer pipeline의 generation/reply/append는 context.WithoutCancel로 재분리해 각자 budget을 쓴다.
// 또한 ceiling은 commandLockTimeout이 산출하는 user-lock TTL 이하여야 한다(job은 자기 lock보다 먼저 죽어야 한다).
func maxCommandJobTimeout(s *Service) time.Duration {
	maxTimeout := max(s.generationTimeout, s.imageVisionTimeout+s.generationTimeout)
	if s.streamGen != nil {
		maxTimeout = max(maxTimeout, s.streamGenerationTimeout)
	}

	return maxTimeout
}
