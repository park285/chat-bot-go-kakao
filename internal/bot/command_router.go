package bot

import "context"

type commandHandler func(*Service, context.Context, *messageContext, ParsedCommand)

type commandRouter struct {
	handlers map[CommandKind]commandHandler
}

func newCommandRouter() commandRouter {
	return commandRouter{handlers: commandHandlers}
}

func (r commandRouter) dispatch(ctx context.Context, svc *Service, meta *messageContext, parsed ParsedCommand) bool {
	handler, ok := r.handlers[parsed.Kind]
	if !ok {
		return false
	}

	handler(svc, ctx, meta, parsed)

	return true
}

var commandHandlers = map[CommandKind]commandHandler{
	CommandAskUsage: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(askCommandController{s}).handleAskUsageCommand(ctx, meta, parsed)
	},
	CommandAsk: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(askCommandController{s}).handleAskCommand(ctx, meta, parsed)
	},
	CommandAskImage: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(imageController{s}).handleAskImageCommand(ctx, meta, parsed)
	},
	CommandAskImageTip: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(imageController{s}).handleAskImageTipCommand(ctx, meta, parsed)
	},
	CommandDrawImage: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(drawController{s}).handleDrawImageCommand(ctx, meta, parsed)
	},
	CommandDrawImageTip: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(drawController{s}).handleDrawImageTipCommand(ctx, meta, parsed)
	},
	CommandProfile: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(profileController{s}).handleProfileCommand(ctx, meta, parsed)
	},
	CommandProfileTip: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(profileController{s}).handleProfileTipCommand(ctx, meta, parsed)
	},
	CommandWho: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(whoController{s}).handleWhoCommand(ctx, meta, parsed)
	},
	CommandWhoTip: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(whoController{s}).handleWhoTipCommand(ctx, meta, parsed)
	},
	CommandSim: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(simController{s}).handleSimHelpCommand(ctx, meta, parsed)
	},
	CommandSimStart: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(simController{s}).handleSimStartCommand(ctx, meta, parsed)
	},
	CommandSimAction: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(simController{s}).handleSimActionCommand(ctx, meta, parsed)
	},
	CommandSimSave: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(simController{s}).handleSimSaveCommand(ctx, meta, parsed)
	},
	CommandSimResume: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(simController{s}).handleSimResumeCommand(ctx, meta, parsed)
	},
	CommandSimReset: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(simController{s}).handleSimResetCommand(ctx, meta, parsed)
	},
	CommandReset: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(sessionController{s}).handleResetCommand(ctx, meta, parsed)
	},
	CommandResetMemory: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(sessionController{s}).handleResetMemoryCommand(ctx, meta, parsed)
	},
	CommandMemoryOff: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(memoryCommandController{s}).handleMemoryOffCommand(ctx, meta, parsed)
	},
	CommandMemoryOn: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(memoryCommandController{s}).handleMemoryOnCommand(ctx, meta, parsed)
	},
	CommandHangang: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(hangangController{s}).handleHangangCommand(ctx, meta, parsed)
	},
	CommandChatSummary: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(summaryController{s}).handleChatSummaryCommand(ctx, meta, parsed)
	},
	CommandChatVolume: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(summaryController{s}).handleChatVolumeCommand(ctx, meta, parsed)
	},
	CommandChatStats: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(summaryController{s}).handleChatStatsCommand(ctx, meta, parsed)
	},
	CommandLaw: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(lawController{s}).handleLawCommand(ctx, meta, parsed)
	},
	CommandLawTip: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(lawController{s}).handleLawTipCommand(ctx, meta, parsed)
	},
	CommandConvert: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(convertController{s}).handleConvertCommand(ctx, meta, parsed)
	},
	CommandConvertTip: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(convertController{s}).handleConvertTipCommand(ctx, meta, parsed)
	},
	CommandAdmin: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(adminController{s}).handleAdminCommand(ctx, meta, parsed)
	},
	CommandSessionList: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(sessionController{s}).handleSessionListCommand(ctx, meta, parsed)
	},
	CommandSessionLoad: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(sessionController{s}).handleSessionLoadCommand(ctx, meta, parsed)
	},
	CommandSessionNew: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(sessionController{s}).handleSessionNewCommand(ctx, meta, parsed)
	},
	CommandSessionDelete: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(sessionController{s}).handleSessionDeleteCommand(ctx, meta, parsed)
	},
	CommandSessionPin: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(sessionController{s}).handleSessionPinCommand(ctx, meta, parsed)
	},
	CommandSessionUnpin: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(sessionController{s}).handleSessionUnpinCommand(ctx, meta, parsed)
	},
	CommandSessionModel: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(sessionController{s}).handleSessionModelCommand(ctx, meta, parsed)
	},
	CommandSessionModelSet: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(sessionController{s}).handleSessionModelSetCommand(ctx, meta, parsed)
	},
	CommandSessionModelReset: func(s *Service, ctx context.Context, meta *messageContext, parsed ParsedCommand) {
		(sessionController{s}).handleSessionModelResetCommand(ctx, meta, parsed)
	},
}
