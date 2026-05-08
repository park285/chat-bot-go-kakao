package bot

import (
	"context"
	"log/slog"
	"strings"
	"time"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/defaults"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

func (s *Service) Close() error {
	if s == nil {
		return nil
	}

	if s.indexPool != nil {
		s.indexPool.StopAndWait()
	}

	if s.drawPool != nil {
		s.drawPool.StopAndWait()
	}

	return nil
}

func (s *Service) HandleIncoming(ctx context.Context, msg *IncomingMessage) {
	if msg == nil {
		return
	}

	if strings.TrimSpace(msg.Text) == "" && strings.TrimSpace(msg.RoomID) == "" {
		return
	}

	if (memberIdentityController{s}).handleMemberIdentityEvent(ctx, msg) {
		return
	}

	if (imageController{s}).handleIncomingAttachedImage(ctx, msg) {
		return
	}

	if (imageController{s}).handleIncomingReferencedImage(ctx, msg) {
		return
	}

	parsed := ParseCommand(msg.Text)
	meta := messageContextFromIncoming(msg)

	logIncomingMessage(s.logger, msg, meta, parsed)

	if !parsed.Accepted {
		s.observeIgnoredCommand()
		return
	}

	if (observedImageController{s}).handleIncomingObservedImageCommand(ctx, meta, parsed) {
		return
	}

	if !newCommandRouter().dispatch(ctx, s, meta, parsed) {
		s.observeIgnoredCommand()
		return
	}
}

func isPlainImageMessage(msg *IncomingMessage, parsed ParsedCommand) bool {
	if msg == nil || parsed.Accepted {
		return false
	}

	return strings.TrimSpace(msg.Type) == imageMessageType
}

func logIncomingMessage(logger *slog.Logger, msg *IncomingMessage, meta *messageContext, parsed ParsedCommand) {
	if logger == nil {
		return
	}

	attrs := []any{
		slog.String("room", meta.roomID),
		slog.String("thread_id", meta.threadID),
		slog.String("session_thread_id", meta.sessionThreadKey()),
		slog.Int("thread_scope", meta.threadScope),
		slog.String("room_type", meta.roomType),
		slog.String("user_id", meta.userID),
		slog.Bool("command_accepted", parsed.Accepted),
		slog.String("command_kind", string(parsed.Kind)),
		slog.Bool("question_received", parsed.Kind == CommandAsk),
		slog.Int("incoming_length", utf8.RuneCountInString(strings.TrimSpace(msg.Text))),
	}
	if parsed.Kind == CommandAsk {
		attrs = append(
			attrs,
			slog.Int("question_length", utf8.RuneCountInString(strings.TrimSpace(parsed.Prompt))),
			slog.String("question_hash", hashForLog(parsed.Prompt)),
		)
	}

	if isPlainImageMessage(msg, parsed) {
		logger.Debug("bot_message_received", attrs...)

		return
	}

	logger.Info("bot_message_received", attrs...)
}

func (s imageController) handleIncomingAttachedImage(ctx context.Context, msg *IncomingMessage) bool {
	imageURL := extractImageURL(msg)
	if imageURL == "" {
		return false
	}

	(observedImageController(s)).rememberObservedImage(ctx, messageContextFromIncoming(msg), imageURL)

	parsed := ParseCommand(msg.Text)
	if s.handleIncomingImageCommand(ctx, msg, imageURL, parsed) {
		return true
	}

	return true
}

func (s imageController) handleIncomingReferencedImage(ctx context.Context, msg *IncomingMessage) bool {
	imageURL := extractReferencedImageURL(msg)
	if imageURL == "" {
		return false
	}

	return s.handleIncomingReferencedImageCommand(ctx, msg, imageURL, ParseCommand(msg.Text))
}

func (s askCommandController) handleAskUsageCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	s.metrics.ObserveBotAskAccepted()

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.usage",
		messageprovider.P("Models", usageModelsText(s.sessionAllowedModels)),
		messageprovider.P("ModelExample", usageModelExample(s.sessionAllowedModels)),
	), replyPolicy{
		failureLog: "send usage message failed",
		observeSuccess: func(metrics botMetrics) {
			metrics.ObserveBotUsageReply()
		},
	})
}

func usageModelsText(models []string) string {
	display := userFacingModelNames(models)
	if len(display) == 0 {
		return "모델 선택 비활성화"
	}

	return strings.Join(display, ", ")
}

func usageModelExample(models []string) string {
	display := userFacingModelNames(models)
	if len(display) == 0 {
		return "gpt-5.5"
	}

	return display[0]
}

func (s askCommandController) handleAskCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	if !s.resolveActiveSessionUnderLock(ctx, meta) {
		return
	}

	release, ok := s.acquireUserLock(ctx, meta, userLockScopeAsk, s.askLockTimeout())
	if !ok {
		return
	}

	defer release()

	s.metrics.ObserveBotAskAccepted()
	(answerController(s)).handleAsk(ctx, meta, parsed.Prompt)
}

func (s *Service) askLockTimeout() time.Duration {
	lockTimeout := s.generationTimeout
	if s.streamGen != nil {
		lockTimeout = s.streamGenerationTimeout
	}

	return lockTimeout + userLockSlack
}

func (s *Service) imageLockTimeout() time.Duration {
	return s.imageVisionTimeout + userLockSlack
}

func (s *Service) resolveActiveSessionUnderLock(ctx context.Context, meta *messageContext) bool {
	if s.catalog == nil {
		return true
	}

	releaseSession, ok := s.acquireUserLock(ctx, meta, userLockScopeSession, sessionResolveLockTimeout)
	if !ok {
		return false
	}

	err := (sessionController{s}).resolveActiveSession(ctx, meta)

	releaseSession()

	if err != nil {
		if s.logger != nil {
			s.logger.Warn("resolve_active_session_failed",
				slog.Any("error", err),
				slog.String("room", meta.roomID),
				slog.String("user_id", meta.userID),
			)
		}

		s.sendReplyWithPolicy(ctx, meta,
			s.messages.Get("bot.errors.generation_failed"),
			replyPolicy{failureLog: "send resolve session failure message failed"},
		)

		return false
	}

	return true
}

func (s sessionController) handleResetCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	if !s.resolveActiveSessionUnderLock(ctx, meta) {
		return
	}

	releaseAsk := s.acquireAskLockForMutation(ctx, meta)
	if releaseAsk == nil {
		return
	}

	defer releaseAsk()

	s.handleReset(ctx, meta)
}

func (s sessionController) handleResetMemoryCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	if !s.resolveActiveSessionUnderLock(ctx, meta) {
		return
	}

	releaseAsk := s.acquireAskLockForMutation(ctx, meta)
	if releaseAsk == nil {
		return
	}

	defer releaseAsk()

	s.handleResetMemory(ctx, meta)
}

func (s *Service) acquireAskLockForMutation(ctx context.Context, meta *messageContext) func() {
	if meta.activeSessionID == "" {
		return func() {}
	}

	release, ok := s.acquireUserLock(ctx, meta, userLockScopeAsk, sessionLockTimeout+userLockSlack)
	if !ok {
		return nil
	}

	return release
}

func (s memoryCommandController) handleMemoryOffCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	s.handleMemoryToggle(ctx, meta, false)
}

func (s memoryCommandController) handleMemoryOnCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	s.handleMemoryToggle(ctx, meta, true)
}

func (s memoryCommandController) handleMemoryToggle(ctx context.Context, meta *messageContext, enable bool) {
	if !s.longTermMemoryEnabled {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.memory.feature_disabled"), replyPolicy{failureLog: "send memory feature disabled message failed"})
		return
	}

	current, err := s.memory.IsMemoryEnabled(ctx, meta.userID)
	if err != nil && s.logger != nil {
		s.logger.Warn("memory_preference_check_failed", slog.Any("error", err), slog.String("user_id", meta.userID))
	}

	if err == nil && current == enable {
		var msg string

		if enable {
			msg = s.messages.Get("bot.memory.already_enabled")
		} else {
			msg = s.messages.Get("bot.memory.already_disabled")
		}

		s.sendReplyWithPolicy(ctx, meta, msg, replyPolicy{failureLog: "send memory already toggled message failed"})

		return
	}

	if setErr := s.memory.SetMemoryEnabled(ctx, meta.userID, enable); setErr != nil {
		if s.logger != nil {
			s.logger.Warn("memory_preference_set_failed", slog.Any("error", setErr), slog.String("user_id", meta.userID))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.memory.toggle_failed"), replyPolicy{failureLog: "send memory toggle failure message failed"})

		return
	}

	var msg string

	if enable {
		msg = s.messages.Get("bot.memory.enabled")
	} else {
		msg = s.messages.Get("bot.memory.disabled")
	}

	s.sendReplyWithPolicy(ctx, meta, msg, replyPolicy{failureLog: "send memory toggle message failed"})
}

func (s adminController) handleAdminCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	s.handleAdmin(ctx, meta, parsed.Admin)
}

func (s *Service) observeIgnoredCommand() {
	s.metrics.ObserveBotIgnored()
}

const userLockSlack = 15 * time.Second

const sessionResolveLockTimeout = 5 * time.Second

func (s *Service) acquireUserLock(ctx context.Context, meta *messageContext, scope userLockScope, ttl time.Duration) (func(), bool) {
	key, err := resolveUserLockKey(meta, scope)
	if err != nil {
		return s.rejectUserLockFailure(ctx, meta, scope, "", "bot_user_lock_key_unavailable", err)
	}

	handle, ok, err := s.userLocker.Acquire(ctx, key, defaults.PositiveDuration(ttl, time.Minute))
	if err != nil {
		return s.rejectUserLockFailure(ctx, meta, scope, key, "bot_user_lock_acquire_failed", err)
	}

	if !ok {
		return s.rejectAlreadyProcessing(ctx, meta, scope)
	}

	return s.newUserLockReleaseFunc(ctx, meta, scope, key, handle), true
}

func (s *Service) rejectUserLockFailure(
	ctx context.Context,
	meta *messageContext,
	scope userLockScope,
	key, event string,
	err error,
) (func(), bool) {
	s.logUserLockFailure(meta, scope, key, event, err)
	s.sendReplyWithPolicy(ctx, meta,
		s.messages.Get("bot.errors.generation_failed"),
		replyPolicy{failureLog: "send user-lock failure message failed"},
	)

	return nil, false
}

func (s *Service) logUserLockFailure(meta *messageContext, scope userLockScope, key, event string, err error) {
	if s.logger == nil {
		return
	}

	attrs := []any{
		slog.String("room", meta.roomID),
		slog.String("user_id", meta.userID),
		slog.String("thread_id", meta.threadID),
		slog.String("session_thread_id", meta.sessionThreadKey()),
		slog.String("scope", string(scope)),
		slog.Any("error", err),
	}

	if key != "" {
		attrs = append(attrs, slog.String("key", key))
	}

	s.logger.Warn(event, attrs...)
}

func (s *Service) rejectAlreadyProcessing(ctx context.Context, meta *messageContext, scope userLockScope) (func(), bool) {
	s.metrics.ObserveBotAlreadyProcessing()

	if s.logger != nil {
		s.logger.Info("bot_ask_rejected_already_processing",
			slog.String("room", meta.roomID),
			slog.String("user_id", meta.userID),
			slog.String("thread_id", meta.threadID),
			slog.String("session_thread_id", meta.sessionThreadKey()),
			slog.String("scope", string(scope)),
		)
	}

	s.sendReplyWithPolicy(ctx, meta,
		s.messages.Get("bot.errors.already_processing"),
		replyPolicy{failureLog: "send already-processing message failed"},
	)

	return nil, false
}

func (s *Service) newUserLockReleaseFunc(
	ctx context.Context,
	meta *messageContext,
	scope userLockScope,
	key string,
	handle userLockHandle,
) func() {
	return func() {
		releaseCtx, cancel := withDetachedTimeout(ctx, time.Second)
		defer cancel()

		if releaseErr := handle.Release(releaseCtx); releaseErr != nil && s.logger != nil {
			s.logger.Warn("bot_user_lock_release_failed",
				slog.String("room", meta.roomID),
				slog.String("user_id", meta.userID),
				slog.String("thread_id", meta.threadID),
				slog.String("session_thread_id", meta.sessionThreadKey()),
				slog.String("key", key),
				slog.String("scope", string(scope)),
				slog.Any("error", releaseErr),
			)
		}
	}
}
