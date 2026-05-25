package sim

import (
	"context"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

func (s Controller) handleSimHelpCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	if s.Deps.Runtime.RejectIfBanned(meta) {
		return
	}

	hasState, err := s.hasActiveSimState(ctx, meta)
	if err != nil {
		s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.errors.generation_failed"), "send sim help failure message failed")

		return
	}

	key := "bot.sim.help.idle"

	if hasState {
		key = "bot.sim.help.active"
	}

	s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get(key), "send sim help message failed")
}

func (s Controller) handleSimStartCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	if s.Deps.Runtime.RejectIfBanned(meta) {
		return
	}

	release, ok := s.Deps.Runtime.AcquireUserLock(ctx, meta, UserLockScopeSim, s.Deps.Runtime.CommandLockTimeout(s.Deps.GenerationTimeout))
	if !ok {
		return
	}

	s.Deps.Metrics.ObserveBotAskAccepted()

	hasState, err := s.hasActiveSimState(ctx, meta)
	if err != nil {
		release()
		s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.errors.generation_failed"), "send sim start failure message failed")

		return
	}

	if hasState {
		release()
		s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.sim.start.exists"), "send sim start exists message failed")

		return
	}

	if !s.Deps.Runtime.EnqueueCommandJob(ctx, meta, release, func(jobCtx context.Context, jobMeta *messageContext) {
		s.runSimulationPipeline(jobCtx, jobMeta, "", parse.CommandSimStart)
	}) {
		release()
		s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.errors.generation_failed"), "send sim start queue full message failed")
	}
}

func (s Controller) handleSimActionCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	if s.Deps.Runtime.RejectIfBanned(meta) {
		return
	}

	release, ok := s.Deps.Runtime.AcquireUserLock(ctx, meta, UserLockScopeSim, s.Deps.Runtime.CommandLockTimeout(s.Deps.GenerationTimeout))
	if !ok {
		return
	}

	s.Deps.Metrics.ObserveBotAskAccepted()

	hasState, err := s.hasActiveSimState(ctx, meta)
	if err != nil {
		release()
		s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.errors.generation_failed"), "send sim action preflight failure message failed")

		return
	}

	if !hasState {
		release()
		s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.sim.start.guide_no_active"), "send sim start guide message failed")

		return
	}

	if !s.Deps.Runtime.EnqueueCommandJob(ctx, meta, release, func(jobCtx context.Context, jobMeta *messageContext) {
		s.runSimulationPipeline(jobCtx, jobMeta, parsed.Prompt, parse.CommandSimAction)
	}) {
		release()
		s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.errors.generation_failed"), "send sim action queue full message failed")
	}
}

func (s Controller) handleSimResumeCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	if s.Deps.Runtime.RejectIfBanned(meta) {
		return
	}

	release, ok := s.Deps.Runtime.AcquireUserLock(ctx, meta, UserLockScopeSim, s.Deps.Runtime.CommandLockTimeout(s.Deps.GenerationTimeout))
	if !ok {
		return
	}

	defer release()

	if s.Deps.SimCheckpoints == nil || s.Deps.SimStates == nil {
		s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.sim.resume.empty"), "send sim resume unavailable message failed")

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

	message := s.Deps.Messages.Get("bot.sim.resume.done", messageprovider.P("summary", summarizeSimState(&checkpoint.State)))
	s.Deps.Runtime.SendSimReply(ctx, meta, message, "send sim resume done message failed")
}

func (s Controller) handleSimSaveCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	if s.Deps.Runtime.RejectIfBanned(meta) {
		return
	}

	release, ok := s.Deps.Runtime.AcquireUserLock(ctx, meta, UserLockScopeSim, s.Deps.Runtime.CommandLockTimeout(s.Deps.GenerationTimeout))
	if !ok {
		return
	}

	if s.Deps.SimStates == nil || s.Deps.SimCheckpoints == nil {
		release()
		s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.errors.generation_failed"), "send sim save unavailable message failed")

		return
	}

	state, ok, err := s.Deps.SimStates.Load(ctx, meta.RoomID, meta.SessionThreadKey(), meta.UserID)
	if err != nil {
		release()

		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("sim_state_load_failed", slog.Any("error", err))
		}

		s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.errors.generation_failed"), "send sim save load failure message failed")

		return
	}

	if !ok {
		release()
		s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.sim.save.empty"), "send sim save empty message failed")

		return
	}

	if !s.Deps.Runtime.EnqueueCommandJob(ctx, meta, release, func(jobCtx context.Context, jobMeta *messageContext) {
		s.runSimSaveCompaction(jobCtx, jobMeta, state)
	}) {
		release()
		s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.errors.generation_failed"), "send sim save queue full message failed")
	}
}

func (s Controller) runSimSaveCompaction(ctx context.Context, meta *messageContext, state simstate.SimState) {
	compactCtx, cancel := s.Deps.Runtime.NewGenerationContext(ctx, s.Deps.GenerationTimeout)
	defer cancel()

	checkpoint, err := s.compactSimulation(compactCtx, meta, &state, "manual_save")
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("sim_compaction_failed", slog.Any("error", err))
		}

		s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.sim.errors.compacting"), "send sim save compaction failure message failed")

		return
	}

	if err := s.applyCheckpointState(ctx, meta, &state, true, checkpoint, true); err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("sim_compaction_apply_failed", slog.Any("error", err))
		}

		s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.sim.errors.compacting"), "send sim save apply failure message failed")

		return
	}

	s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.sim.save.done"), "send sim save done message failed")
}

func (s Controller) handleSimResetCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	release, ok := s.Deps.Runtime.AcquireUserLock(ctx, meta, UserLockScopeSim, s.Deps.GenerationTimeout+userLockSlack)
	if !ok {
		return
	}

	defer release()

	if s.Deps.SimSessions != nil {
		if err := s.Deps.SimSessions.Reset(ctx, meta.RoomID, meta.SessionThreadKey(), meta.UserID); err != nil {
			s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.errors.session_reset_failed"), "send sim session reset failure message failed")

			return
		}
	}

	if s.Deps.SimStates != nil {
		if err := s.Deps.SimStates.Reset(ctx, meta.RoomID, meta.SessionThreadKey(), meta.UserID); err != nil {
			s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.errors.session_reset_failed"), "send sim state reset failure message failed")

			return
		}
	}

	if s.Deps.SimCheckpoints != nil {
		if err := s.Deps.SimCheckpoints.ResetCheckpoint(ctx, meta.RoomID, meta.SessionThreadKey(), meta.UserID); err != nil {
			s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.errors.session_reset_failed"), "send sim checkpoint reset failure message failed")

			return
		}
	}

	if s.Deps.SimHistory != nil {
		if err := s.Deps.SimHistory.Reset(ctx, meta.RoomID, meta.SessionThreadKey(), meta.UserID); err != nil {
			s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.errors.session_reset_failed"), "send sim history reset failure message failed")

			return
		}
	}

	s.Deps.Runtime.SendSimReply(ctx, meta, s.Deps.Messages.Get("bot.sim.reset.done"), "send sim reset done message failed")
}
