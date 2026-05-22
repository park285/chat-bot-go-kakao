package bot

import (
	"context"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

func (s simController) handleSimHelpCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	hasState, err := s.hasActiveSimState(ctx, meta)
	if err != nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim help failure message failed"})
		return
	}

	key := "bot.sim.help.idle"

	if hasState {
		key = "bot.sim.help.active"
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get(key), replyPolicy{failureLog: "send sim help message failed"})
}

func (s simController) handleSimStartCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	release, ok := s.acquireUserLock(ctx, meta, userLockScopeSim, commandLockTimeout(s.Service, s.generationTimeout))
	if !ok {
		return
	}

	s.metrics.ObserveBotAskAccepted()

	hasState, err := s.hasActiveSimState(ctx, meta)
	if err != nil {
		release()
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim start failure message failed"})
		return
	}

	if hasState {
		release()
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.start.exists"), replyPolicy{failureLog: "send sim start exists message failed"})
		return
	}

	if !enqueueCommandJob(s.Service, ctx, meta, release, func(jobCtx context.Context, jobMeta *messageContext) {
		s.runSimulationPipeline(jobCtx, jobMeta, "", parse.CommandSimStart)
	}) {
		release()
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim start queue full message failed"})
	}
}

func (s simController) handleSimActionCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	release, ok := s.acquireUserLock(ctx, meta, userLockScopeSim, commandLockTimeout(s.Service, s.generationTimeout))
	if !ok {
		return
	}

	s.metrics.ObserveBotAskAccepted()

	hasState, err := s.hasActiveSimState(ctx, meta)
	if err != nil {
		release()
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim action preflight failure message failed"})
		return
	}

	if !hasState {
		release()
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.start.guide_no_active"), replyPolicy{failureLog: "send sim start guide message failed"})
		return
	}

	if !enqueueCommandJob(s.Service, ctx, meta, release, func(jobCtx context.Context, jobMeta *messageContext) {
		s.runSimulationPipeline(jobCtx, jobMeta, parsed.Prompt, parse.CommandSimAction)
	}) {
		release()
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim action queue full message failed"})
	}
}

func (s simController) handleSimResumeCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	release, ok := s.acquireUserLock(ctx, meta, userLockScopeSim, commandLockTimeout(s.Service, s.generationTimeout))
	if !ok {
		return
	}

	defer release()

	if s.simCheckpoints == nil || s.simStates == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.resume.empty"), replyPolicy{failureLog: "send sim resume unavailable message failed"})

		return
	}

	checkpoint, ok := s.loadSimResumeCheckpoint(ctx, meta)
	if !ok {
		return
	}

	if !s.guardSimState(ctx, meta, &checkpoint.State) {
		return
	}

	if !s.applySimResumeCheckpoint(ctx, meta, checkpoint) {
		return
	}

	message := s.messages.Get("bot.sim.resume.done", messageprovider.P("summary", summarizeSimState(&checkpoint.State)))
	s.sendReplyWithPolicy(ctx, meta, message, replyPolicy{failureLog: "send sim resume done message failed"})
}

func (s simController) handleSimSaveCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	release, ok := s.acquireUserLock(ctx, meta, userLockScopeSim, commandLockTimeout(s.Service, s.generationTimeout))
	if !ok {
		return
	}

	if s.simStates == nil || s.simCheckpoints == nil {
		release()
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim save unavailable message failed"})

		return
	}

	state, ok, err := s.simStates.Load(ctx, meta.roomID, meta.sessionThreadKey(), meta.userID)
	if err != nil {
		release()
		if s.logger != nil {
			s.logger.Warn("sim_state_load_failed", slog.Any("error", err))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim save load failure message failed"})

		return
	}

	if !ok {
		release()
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.save.empty"), replyPolicy{failureLog: "send sim save empty message failed"})

		return
	}

	if !enqueueCommandJob(s.Service, ctx, meta, release, func(jobCtx context.Context, jobMeta *messageContext) {
		s.runSimSaveCompaction(jobCtx, jobMeta, state)
	}) {
		release()
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send sim save queue full message failed"})
	}
}

func (s simController) runSimSaveCompaction(ctx context.Context, meta *messageContext, state simstate.SimState) {
	compactCtx, cancel := s.newGenerationContext(ctx, s.generationTimeout)
	defer cancel()

	checkpoint, err := s.compactSimulation(compactCtx, meta, &state, "manual_save")
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_compaction_failed", slog.Any("error", err))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.errors.compacting"), replyPolicy{failureLog: "send sim save compaction failure message failed"})

		return
	}

	if err := s.applyCheckpointState(ctx, meta, &state, true, checkpoint, true); err != nil {
		if s.logger != nil {
			s.logger.Warn("sim_compaction_apply_failed", slog.Any("error", err))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.errors.compacting"), replyPolicy{failureLog: "send sim save apply failure message failed"})

		return
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.save.done"), replyPolicy{failureLog: "send sim save done message failed"})
}

func (s simController) handleSimResetCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	release, ok := s.acquireUserLock(ctx, meta, userLockScopeSim, s.generationTimeout+userLockSlack)
	if !ok {
		return
	}

	defer release()

	if s.simSessions != nil {
		if err := s.simSessions.Reset(ctx, meta.roomID, meta.sessionThreadKey(), meta.userID); err != nil {
			s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.session_reset_failed"), replyPolicy{failureLog: "send sim session reset failure message failed"})
			return
		}
	}

	if s.simStates != nil {
		if err := s.simStates.Reset(ctx, meta.roomID, meta.sessionThreadKey(), meta.userID); err != nil {
			s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.session_reset_failed"), replyPolicy{failureLog: "send sim state reset failure message failed"})
			return
		}
	}

	if s.simCheckpoints != nil {
		if err := s.simCheckpoints.ResetCheckpoint(ctx, meta.roomID, meta.sessionThreadKey(), meta.userID); err != nil {
			s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.session_reset_failed"), replyPolicy{failureLog: "send sim checkpoint reset failure message failed"})
			return
		}
	}

	if s.simHistory != nil {
		if err := s.simHistory.Reset(ctx, meta.roomID, meta.sessionThreadKey(), meta.userID); err != nil {
			s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.session_reset_failed"), replyPolicy{failureLog: "send sim history reset failure message failed"})
			return
		}
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.sim.reset.done"), replyPolicy{failureLog: "send sim reset done message failed"})
}
