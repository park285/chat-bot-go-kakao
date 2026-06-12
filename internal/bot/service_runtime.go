package bot

import (
	"context"
	"fmt"
	"log/slog"
	"strings"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memberidentity"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sessioncmd"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

func (s *Service) Close() error {
	if err := s.CloseContext(context.Background()); err != nil {
		return fmt.Errorf("close service: %w", err)
	}

	return nil
}

func (s *Service) CloseContext(ctx context.Context) error {
	if s == nil {
		return nil
	}

	pools := []struct {
		name string
		pool captureTaskQueue
	}{
		{"command pool", s.commandPool},
		{"draw pool", s.drawPool},
		{"chat summary pool", s.chatSummaryPool},
		{"index pool", s.indexPool},
	}

	var firstErr error

	for _, p := range pools {
		if p.pool == nil {
			continue
		}

		if err := p.pool.StopAndWaitContext(ctx); err != nil && firstErr == nil {
			firstErr = fmt.Errorf("stop %s: %w", p.name, err)
		}
	}

	if s.serviceFeatureDeps != nil {
		if closer, ok := s.pendingImages.(interface{ Close() error }); ok {
			if err := closer.Close(); err != nil && firstErr == nil {
				firstErr = fmt.Errorf("close pending images: %w", err)
			}
		}
	}

	return firstErr
}

func (s *Service) HandleIncoming(ctx context.Context, msg *IncomingMessage) {
	if msg == nil {
		return
	}

	if strings.TrimSpace(msg.Text) == "" && strings.TrimSpace(msg.RoomID) == "" {
		return
	}

	s.observeIncomingRoom(ctx, msg)

	meta := messageContextFromIncoming(msg)
	parsed := parse.ParseCommand(msg.Text)

	if (memberidentity.Controller{Deps: memberIdentityDepsVal(s)}).HandleMemberIdentityEvent(ctx, msg.Type, msg.Text, memberIdentityMetaFrom(meta)) {
		return
	}

	if s.handleIncomingAttachedImage(ctx, msg, meta, parsed) {
		return
	}

	if s.handleIncomingReferencedImage(ctx, msg, meta, parsed) {
		return
	}

	logIncomingMessage(s.logger, msg, meta, parsed)

	if !parsed.Accepted {
		s.observeIgnoredCommand()

		return
	}

	if newImagePackageController(s).HandleIncomingObservedImageCommand(ctx, imageMetaFromMessageContext(meta), parsed) {
		return
	}

	if s.escalationCtl.rejectIfMuted(ctx, meta) {
		return
	}

	if !newCommandRouter().dispatch(ctx, s, meta, parsed) {
		s.observeIgnoredCommand()

		return
	}
}

func (s *Service) observeIncomingRoom(ctx context.Context, msg *IncomingMessage) {
	if s == nil || msg == nil {
		return
	}

	roomID := strings.TrimSpace(msg.RoomID)
	if roomID == "" {
		return
	}

	s = ensureServiceNilGuards(s)

	store := s.nicknameHistoryStore
	if store == nil {
		return
	}

	s.observedRoomsMu.Lock()

	if s.observedRooms == nil {
		s.observedRooms = make(map[string]struct{})
	}

	if _, seen := s.observedRooms[roomID]; seen {
		s.observedRoomsMu.Unlock()

		return
	}

	s.observedRooms[roomID] = struct{}{}
	s.observedRoomsMu.Unlock()

	if err := store.ObserveRoom(ctx, roomID); err != nil {
		s.observedRoomsMu.Lock()
		delete(s.observedRooms, roomID)
		s.observedRoomsMu.Unlock()

		if s.logger != nil {
			s.logger.Warn("chatbotgo_room_observe_failed", slog.String("room", roomID), slog.Any("error", err))
		}

		return
	}
}

func isPlainImageMessage(msg *IncomingMessage, parsed parse.ParsedCommand) bool {
	if msg == nil || parsed.Accepted {
		return false
	}

	return strings.TrimSpace(msg.Type) == image.ImageMessageType
}

func logIncomingMessage(logger *slog.Logger, msg *IncomingMessage, meta *messageContext, parsed parse.ParsedCommand) {
	if logger == nil {
		return
	}

	attrs := []any{
		slog.String("room", meta.RoomID),
		slog.String("thread_id", meta.ThreadID),
		slog.String("session_thread_id", meta.SessionThreadKey()),
		slog.Int("thread_scope", meta.ThreadScope),
		slog.String("room_type", meta.RoomType),
		slog.String("user_id", meta.UserID),
		slog.Bool("command_accepted", parsed.Accepted),
		slog.String("command_kind", string(parsed.Kind)),
		slog.Bool("question_received", parsed.Kind == parse.CommandAsk),
		slog.Int("incoming_length", utf8.RuneCountInString(strings.TrimSpace(msg.Text))),
	}
	if parsed.Kind == parse.CommandAsk {
		attrs = append(
			attrs,
			slog.Int("question_length", utf8.RuneCountInString(strings.TrimSpace(parsed.Prompt))),
			slog.Any("question_hash", lazyHash(parsed.Prompt)),
		)
	}

	if isPlainImageMessage(msg, parsed) {
		logger.Debug("bot_message_received", attrs...)

		return
	}

	logger.Info("bot_message_received", attrs...)
}

func (s *Service) handleIncomingAttachedImage(ctx context.Context, msg *IncomingMessage, meta *messageContext, parsed parse.ParsedCommand) bool {
	if msg == nil {
		return false
	}

	imageURL := image.ExtractImageURL(msg.Type, msg.Attachment)
	if imageURL == "" {
		return false
	}

	imageMeta := imageMetaFromMessageContext(meta)
	newImagePackageController(s).RememberObservedImage(ctx, imageMeta, imageURL)

	if newImagePackageController(s).HandleIncomingImageCommand(ctx, imageMeta, imageURL, parsed) {
		logHandledImageCommand(s.logger, msg, meta, parsed)

		return true
	}

	logIncomingMessage(s.logger, msg, meta, parsed)

	return true
}

func (s *Service) handleIncomingReferencedImage(ctx context.Context, msg *IncomingMessage, meta *messageContext, parsed parse.ParsedCommand) bool {
	if msg == nil {
		return false
	}

	imageURL := image.ExtractReferencedImageURL(msg.Type, msg.Attachment, msg.ThreadID, msg.ThreadScope)
	if imageURL == "" {
		return false
	}

	if newImagePackageController(s).HandleIncomingReferencedImageCommand(ctx, imageMetaFromMessageContext(meta), imageURL, parsed) {
		logHandledImageCommand(s.logger, msg, meta, parsed)

		return true
	}

	return false
}

func logHandledImageCommand(logger *slog.Logger, msg *IncomingMessage, meta *messageContext, parsed parse.ParsedCommand) {
	if !parsed.Accepted {
		return
	}

	logIncomingMessage(logger, msg, meta, parsed)
}

func (s *Service) handleAskUsageCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	s.metrics.ObserveBotAskAccepted()

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.usage",
		messageprovider.P("Models", usageModelsText(s.sessionAllowedModels)),
		messageprovider.P("ModelExample", usageModelExample(s.sessionAllowedModels)),
	), replyPolicy{
		failureLog: "send_usage_message_failed",
		observeSuccess: func(metrics botMetrics) {
			metrics.ObserveBotUsageReply()
		},
	})
}

func usageModelsText(models []string) string {
	display := sessioncmd.UserFacingModelNames(models)
	if len(display) == 0 {
		return "모델 선택 비활성화"
	}

	return strings.Join(display, ", ")
}

func usageModelExample(models []string) string {
	display := sessioncmd.UserFacingModelNames(models)
	if len(display) == 0 {
		return "gpt-5.5"
	}

	return display[0]
}

func (s *Service) handleAskCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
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

	if !enqueueCommandJob(ctx, s, string(parse.CommandAsk), meta, release, func(jobCtx context.Context, jobMeta *messageContext) {
		(answer.Controller{Deps: answerDepsVal(s)}).HandleAsk(jobCtx, jobMeta, parsed.Prompt)
	}) {
		release()
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.queue_full"), replyPolicy{
			failureLog: "send_ask_queue_full_message_failed",
		})

		return
	}

	s.metrics.ObserveBotAskAccepted()
}

func (s *Service) resolveActiveSessionUnderLock(ctx context.Context, meta *messageContext) bool {
	if s.catalog == nil {
		return true
	}

	releaseSession, ok := s.acquireUserLock(ctx, meta, userLockScopeSession, sessionResolveLockTimeout)
	if !ok {
		return false
	}

	err := (sessioncmd.Controller{Deps: sessionCmdDeps(s)}).ResolveActiveSession(ctx, meta)

	releaseSession()

	if err != nil {
		if s.logger != nil {
			s.logger.Warn("resolve_active_session_failed",
				slog.Any("error", err),
				slog.String("room", meta.RoomID),
				slog.String("user_id", meta.UserID),
			)
		}

		s.sendReplyWithPolicy(ctx, meta,
			s.messages.Get("bot.errors.generation_failed"),
			replyPolicy{failureLog: "send_resolve_session_failure_message_failed"},
		)

		return false
	}

	return true
}

func (s *Service) acquireAskLockForMutation(ctx context.Context, meta *messageContext) func() {
	if meta.ActiveSessionID == "" {
		return func() {}
	}

	release, ok := s.acquireUserLock(ctx, meta, userLockScopeAsk, sessioncmd.SessionLockTimeout+userLockSlack)
	if !ok {
		return nil
	}

	return release
}

func (s *Service) observeIgnoredCommand() {
	s.metrics.ObserveBotIgnored()
}
