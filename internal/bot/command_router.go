package bot

import (
	"context"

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
		(askCommandController{s}).handleAskUsageCommand(ctx, meta, parsed)
	},
	parse.CommandAsk: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(askCommandController{s}).handleAskCommand(ctx, meta, parsed)
	},
	parse.CommandAskImage: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(imageController{s}).handleAskImageCommand(ctx, meta, parsed)
	},
	parse.CommandAskImageTip: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(imageController{s}).handleAskImageTipCommand(ctx, meta, parsed)
	},
	parse.CommandDrawImage: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(drawController{s}).handleDrawImageCommand(ctx, meta, parsed)
	},
	parse.CommandDrawImageTip: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(drawController{s}).handleDrawImageTipCommand(ctx, meta, parsed)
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
		(memoryCommandController{s}).handleMemoryOffCommand(ctx, meta, parsed)
	},
	parse.CommandMemoryOn: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(memoryCommandController{s}).handleMemoryOnCommand(ctx, meta, parsed)
	},
	parse.CommandHangang: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(hangangController{s}).handleHangangCommand(ctx, meta, parsed)
	},
	parse.CommandChatSummary: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(summaryController{s}).handleChatSummaryCommand(ctx, meta, parsed)
	},
	parse.CommandChatVolume: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(summaryController{s}).handleChatVolumeCommand(ctx, meta, parsed)
	},
	parse.CommandChatStats: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(summaryController{s}).handleChatStatsCommand(ctx, meta, parsed)
	},
	parse.CommandLaw: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(lawController{s}).handleLawCommand(ctx, meta, parsed)
	},
	parse.CommandLawTip: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(lawController{s}).handleLawTipCommand(ctx, meta, parsed)
	},
	parse.CommandConvert: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(convertController{s}).handleConvertCommand(ctx, meta, parsed)
	},
	parse.CommandConvertTip: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(convertController{s}).handleConvertTipCommand(ctx, meta, parsed)
	},
	parse.CommandAdmin: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(adminController{s}).handleAdminCommand(ctx, meta, parsed)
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
