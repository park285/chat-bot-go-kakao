package bot

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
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
		(profileController{s}).handleProfileCommand(ctx, meta, parsed)
	},
	parse.CommandProfileTip: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(profileController{s}).handleProfileTipCommand(ctx, meta, parsed)
	},
	parse.CommandWho: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(whoController{s}).handleWhoCommand(ctx, meta, parsed)
	},
	parse.CommandWhoTip: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(whoController{s}).handleWhoTipCommand(ctx, meta, parsed)
	},
	parse.CommandSim: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(simController{s}).handleSimHelpCommand(ctx, meta, parsed)
	},
	parse.CommandSimStart: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(simController{s}).handleSimStartCommand(ctx, meta, parsed)
	},
	parse.CommandSimAction: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(simController{s}).handleSimActionCommand(ctx, meta, parsed)
	},
	parse.CommandSimSave: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(simController{s}).handleSimSaveCommand(ctx, meta, parsed)
	},
	parse.CommandSimResume: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(simController{s}).handleSimResumeCommand(ctx, meta, parsed)
	},
	parse.CommandSimReset: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(simController{s}).handleSimResetCommand(ctx, meta, parsed)
	},
	parse.CommandReset: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessionController{s}).handleResetCommand(ctx, meta, parsed)
	},
	parse.CommandResetMemory: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessionController{s}).handleResetMemoryCommand(ctx, meta, parsed)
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
		(sessionController{s}).handleSessionListCommand(ctx, meta, parsed)
	},
	parse.CommandSessionLoad: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessionController{s}).handleSessionLoadCommand(ctx, meta, parsed)
	},
	parse.CommandSessionNew: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessionController{s}).handleSessionNewCommand(ctx, meta, parsed)
	},
	parse.CommandSessionDelete: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessionController{s}).handleSessionDeleteCommand(ctx, meta, parsed)
	},
	parse.CommandSessionPin: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessionController{s}).handleSessionPinCommand(ctx, meta, parsed)
	},
	parse.CommandSessionUnpin: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessionController{s}).handleSessionUnpinCommand(ctx, meta, parsed)
	},
	parse.CommandSessionModel: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessionController{s}).handleSessionModelCommand(ctx, meta, parsed)
	},
	parse.CommandSessionModelSet: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessionController{s}).handleSessionModelSetCommand(ctx, meta, parsed)
	},
	parse.CommandSessionModelReset: func(s *Service, ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
		(sessionController{s}).handleSessionModelResetCommand(ctx, meta, parsed)
	},
}
