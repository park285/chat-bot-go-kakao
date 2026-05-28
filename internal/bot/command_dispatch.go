package bot

import (
	"context"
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
		newImagePackageController(s).HandleAskImageCommand(ctx, imageMetaFromMessageContext(meta), parsed)
	},
	parse.CommandAskImageTip: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		newImagePackageController(s).HandleAskImageTipCommand(ctx, imageMetaFromMessageContext(meta), parsed)
	},
	parse.CommandDrawImage: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		newDrawPackageController(s).HandleDrawImageCommand(ctx, drawMetaFromMessageContext(meta), parsed)
	},
	parse.CommandDrawImageTip: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		newDrawPackageController(s).HandleDrawImageTipCommand(ctx, drawMetaFromMessageContext(meta), parsed)
	},
	parse.CommandProfile: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(profile.Controller{Deps: s.profileDepsVal()}).HandleProfileCommand(ctx, meta, parsed)
	},
	parse.CommandProfileTip: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(profile.Controller{Deps: s.profileDepsVal()}).HandleProfileTipCommand(ctx, meta, parsed)
	},
	parse.CommandWho: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(profile.Controller{Deps: s.profileDepsVal()}).HandleWhoCommand(ctx, meta, parsed)
	},
	parse.CommandWhoTip: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(profile.Controller{Deps: s.profileDepsVal()}).HandleWhoTipCommand(ctx, meta, parsed)
	},
	parse.CommandSim: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sim.Controller{Deps: s.simDepsVal()}).HandleSimHelpCommand(ctx, meta, parsed)
	},
	parse.CommandSimStart: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sim.Controller{Deps: s.simDepsVal()}).HandleSimStartCommand(ctx, meta, parsed)
	},
	parse.CommandSimAction: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sim.Controller{Deps: s.simDepsVal()}).HandleSimActionCommand(ctx, meta, parsed)
	},
	parse.CommandSimSave: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sim.Controller{Deps: s.simDepsVal()}).HandleSimSaveCommand(ctx, meta, parsed)
	},
	parse.CommandSimResume: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sim.Controller{Deps: s.simDepsVal()}).HandleSimResumeCommand(ctx, meta, parsed)
	},
	parse.CommandSimReset: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sim.Controller{Deps: s.simDepsVal()}).HandleSimResetCommand(ctx, meta, parsed)
	},
	parse.CommandReset: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessioncmd.Controller{Deps: s.sessionCmdDeps()}).HandleResetCommand(ctx, meta, parsed)
	},
	parse.CommandResetMemory: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessioncmd.Controller{Deps: s.sessionCmdDeps()}).HandleResetMemoryCommand(ctx, meta, parsed)
	},
	parse.CommandMemoryOff: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(memorycmd.Controller{Deps: s.memoryCmdDepsVal()}).HandleMemoryOffCommand(ctx, memoryCmdMetaFrom(meta), parsed)
	},
	parse.CommandMemoryOn: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(memorycmd.Controller{Deps: s.memoryCmdDepsVal()}).HandleMemoryOnCommand(ctx, memoryCmdMetaFrom(meta), parsed)
	},
	parse.CommandHangang: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(hangang.Controller{Deps: s.hangangDepsVal()}).HandleHangangCommand(ctx, hangangMetaFrom(meta), parsed)
	},
	parse.CommandChatSummary: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(chatstats.Controller{Deps: s.chatstatsDepsVal()}).HandleChatSummaryCommand(ctx, chatstatsMetaFromMessageContext(meta), parsed)
	},
	parse.CommandChatVolume: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(chatstats.Controller{Deps: s.chatstatsDepsVal()}).HandleChatVolumeCommand(ctx, chatstatsMetaFromMessageContext(meta), parsed)
	},
	parse.CommandChatStats: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(chatstats.Controller{Deps: s.chatstatsDepsVal()}).HandleChatStatsCommand(ctx, chatstatsMetaFromMessageContext(meta), parsed)
	},
	parse.CommandLaw: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		newLawPackageController(s).HandleLawCommand(ctx, lawMetaFromMessageContext(meta), parsed)
	},
	parse.CommandLawTip: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		newLawPackageController(s).HandleLawTipCommand(ctx, lawMetaFromMessageContext(meta), parsed)
	},
	parse.CommandConvert: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(convert.Controller{Deps: s.convertDepsVal()}).HandleConvertCommand(ctx, convertMetaFrom(meta), parsed)
	},
	parse.CommandConvertTip: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(convert.Controller{Deps: s.convertDepsVal()}).HandleConvertTipCommand(ctx, convertMetaFrom(meta), parsed)
	},
	parse.CommandAdmin: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		adminchat.NewController(s.adminchatDepsVal()).HandleAdminCommand(ctx, adminchatMetaFromMessageContext(meta), parsed.Admin)
	},
	parse.CommandSessionList: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessioncmd.Controller{Deps: s.sessionCmdDeps()}).HandleSessionListCommand(ctx, meta, parsed)
	},
	parse.CommandSessionLoad: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessioncmd.Controller{Deps: s.sessionCmdDeps()}).HandleSessionLoadCommand(ctx, meta, parsed)
	},
	parse.CommandSessionNew: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessioncmd.Controller{Deps: s.sessionCmdDeps()}).HandleSessionNewCommand(ctx, meta, parsed)
	},
	parse.CommandSessionDelete: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessioncmd.Controller{Deps: s.sessionCmdDeps()}).HandleSessionDeleteCommand(ctx, meta, parsed)
	},
	parse.CommandSessionPin: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessioncmd.Controller{Deps: s.sessionCmdDeps()}).HandleSessionPinCommand(ctx, meta, parsed)
	},
	parse.CommandSessionUnpin: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessioncmd.Controller{Deps: s.sessionCmdDeps()}).HandleSessionUnpinCommand(ctx, meta, parsed)
	},
	parse.CommandSessionModel: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessioncmd.Controller{Deps: s.sessionCmdDeps()}).HandleSessionModelCommand(ctx, meta, parsed)
	},
	parse.CommandSessionModelSet: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessioncmd.Controller{Deps: s.sessionCmdDeps()}).HandleSessionModelSetCommand(ctx, meta, parsed)
	},
	parse.CommandSessionModelReset: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessioncmd.Controller{Deps: s.sessionCmdDeps()}).HandleSessionModelResetCommand(ctx, meta, parsed)
	},
}

type inlineCommandJobsContextKey struct{}

func withInlineCommandJobs(ctx context.Context) context.Context {
	return context.WithValue(ctx, inlineCommandJobsContextKey{}, true)
}

func enqueueCommandJob(ctx context.Context, s *Service, meta *messageContext, release func(), run func(context.Context, *messageContext)) bool {
	if s == nil || s.commandPool == nil || run == nil {
		return false
	}

	jobMeta := cloneMessageContext(meta)
	jobCtx := withoutCancelWithRequestDeadlineValue(ctx)

	if s.inlineCommandJobs || inlineCommandJobs(ctx) {
		defer releaseCommandLock(release)

		run(jobCtx, jobMeta)

		return true
	}

	s.commandJobs.Add(1)

	if ok := s.commandPool.TrySubmit(func() {
		defer s.commandJobs.Done()
		defer releaseCommandLock(release)

		run(jobCtx, jobMeta)
	}); !ok {
		s.commandJobs.Done()

		return false
	}

	return true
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

func maxCommandJobTimeout(s *Service) time.Duration {
	maxTimeout := max(s.generationTimeout, s.imageVisionTimeout+s.generationTimeout)
	if s.streamGen != nil {
		maxTimeout = max(maxTimeout, s.streamGenerationTimeout)
	}

	return maxTimeout
}
