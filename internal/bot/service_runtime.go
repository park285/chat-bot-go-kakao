package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"unicode/utf8"

	"github.com/park285/shared-go/v2/pkg/panicguard"

	answerpipeline "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/pipeline"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memberidentity"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sessioncmd"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

var errWorkerPoolClosePanic = errors.New("worker pool close panicked")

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

	var errs []error

	if s.questionPruner != nil {
		if err := s.questionPruner.Stop(ctx); err != nil {
			errs = append(errs, fmt.Errorf("stop question usage pruner: %w", err))
		}
	}

	type closeTarget struct {
		name string
		pool managedTaskQueue
	}

	targets := make([]closeTarget, 0, 3)

	for _, target := range []closeTarget{
		{name: "command", pool: s.commandPool},
		{name: "draw", pool: s.drawPool},
		{name: "chat summary", pool: s.chatSummaryPool},
	} {
		if target.pool != nil {
			targets = append(targets, target)
		}
	}

	result := make(chan error, len(targets))
	logger := slog.Default()

	if core := s.serviceCoreDeps; core != nil && core.logger != nil {
		logger = core.logger
	}

	for _, target := range targets {
		go panicguard.Run(logger, panicguard.Goroutine, "worker_pool_close", func() {
			closeErr := errWorkerPoolClosePanic

			defer func() { result <- closeErr }()

			if err := target.pool.CloseContext(ctx); err != nil {
				closeErr = fmt.Errorf("stop %s pool: %w", target.name, err)

				return
			}

			closeErr = nil
		})
	}

	for range targets {
		if err := <-result; err != nil {
			errs = append(errs, err)
		}
	}

	return errors.Join(errs...)
}

// HandleIncoming은 장문 원문을 검증·복원한 뒤 명령 처리와 응답 전송을 수행한다.
// 입력 객체는 변경하지 않으며 복원 실패 시 잘린 내용으로 명령을 실행하지 않는다.
func (s *Service) HandleIncoming(ctx context.Context, msg *types.IncomingMessage) {
	if msg == nil {
		return
	}

	if strings.TrimSpace(msg.Text) == "" && strings.TrimSpace(msg.RoomID) == "" {
		return
	}

	s.observeIncomingRoom(ctx, msg)

	meta := messageContextFromIncoming(msg)
	parsed := parse.ParseCommand(msg.Text)
	msg, restored := s.restoreLongText(ctx, msg, meta, parsed)

	if !restored {
		return
	}

	s.handleIncomingCommand(ctx, msg, meta)
}

func (s *Service) handleIncomingCommand(ctx context.Context, msg *types.IncomingMessage, meta *types.MessageContext) {
	parsed := parse.ParseCommand(msg.Text)

	meta.QuestionProgressEligible = parsed.Accepted && parsed.Kind == parse.CommandAsk

	referencedContext := parseReferencedReplyContext(msg)
	applyReferencedReplyContext(&parsed, referencedContext)

	if (memberidentity.Controller{Deps: memberIdentityDepsVal(s)}).HandleMemberIdentityEvent(ctx, msg.Type, msg.Text, memberIdentityMetaFrom(meta)) {
		return
	}

	if shouldLoadThreadReplyPreference(parsed) {
		loadThreadReplyPreference(ctx, s, meta)
	}

	if shouldLoadPersonaPreference(parsed) {
		loadPersonaPreference(ctx, s, meta)
	}

	if parsed.Accepted && parsed.Kind.IsQuestion() && strings.TrimSpace(parsed.Prompt) != "" &&
		resumeQuestionPreparationNotice(ctx, s, meta, parsed.Prompt, parsed.Kind) {
		logIncomingMessage(s.logger, msg, meta, parsed)

		return
	}

	if s.handleIncomingAttachedImage(ctx, msg, meta, parsed) {
		return
	}

	if s.handleIncomingReferencedImage(ctx, msg, meta, parsed, referencedContext) {
		return
	}

	logIncomingMessage(s.logger, msg, meta, parsed)

	if !parsed.Accepted {
		s.observeIgnoredCommand()

		return
	}

	if s.controllers.image.HandleIncomingObservedImageCommand(ctx, imageMetaFromMessageContext(meta), parsed) {
		return
	}

	if s.escalationCtl.rejectIfMuted(ctx, meta) {
		return
	}

	if !dispatchCommand(ctx, s, meta, parsed) {
		s.observeIgnoredCommand()

		return
	}
}

func shouldLoadThreadReplyPreference(parsed parse.ParsedCommand) bool {
	if !parsed.Accepted {
		return false
	}

	return !skipsThreadReplyPreference(parsed.Kind)
}

func skipsThreadReplyPreference(kind parse.CommandKind) bool {
	return kind == parse.CommandAskUsage ||
		kind == parse.CommandAskUsageText ||
		kind == parse.CommandThreadRepliesOn ||
		kind == parse.CommandThreadRepliesOff
}

func shouldLoadPersonaPreference(parsed parse.ParsedCommand) bool {
	if !parsed.Accepted {
		return false
	}

	return parsed.Kind.IsQuestion()
}

func (s *Service) observeIncomingRoom(ctx context.Context, msg *types.IncomingMessage) {
	if s == nil || msg == nil {
		return
	}

	roomID := strings.TrimSpace(msg.RoomID)
	if roomID == "" {
		return
	}

	store := s.observedRoomStore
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

func isPlainImageMessage(msg *types.IncomingMessage, parsed parse.ParsedCommand) bool {
	if msg == nil || parsed.Accepted {
		return false
	}

	return strings.TrimSpace(msg.Type) == image.ImageMessageType
}

func logIncomingMessage(logger *slog.Logger, msg *types.IncomingMessage, meta *types.MessageContext, parsed parse.ParsedCommand) {
	if logger == nil {
		return
	}

	attrs := []any{
		slog.String("room", meta.RoomID),
		slog.String("thread_id", meta.ThreadID),
		slog.String("session_thread_id", meta.SessionThreadKey()),
		slog.Int("thread_scope", meta.ThreadScope),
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
		)
	}

	if isPlainImageMessage(msg, parsed) {
		logger.Debug("bot_message_received", attrs...)

		return
	}

	logger.Info("bot_message_received", attrs...)
}

func (s *Service) handleIncomingAttachedImage(ctx context.Context, msg *types.IncomingMessage, meta *types.MessageContext, parsed parse.ParsedCommand) bool {
	// 일반 bot route의 관찰 저장은 기존 best-effort 계약이다. 저장소 장애가 command/LLM/reply 처리를 막지 않게 한다.
	observation := observeIncomingAttachedImage(ctx, s, msg, meta)
	if len(observation.ImageSources) == 0 {
		if !observation.CapabilityDeclared {
			return false
		}

		if s.controllers.image.HandleIncomingImageSourcesCommand(ctx, imageMetaFromMessageContext(meta), nil, parsed) {
			logHandledImageCommand(s.logger, msg, meta, parsed)
		}

		return true
	}

	if observation.ImageMeta == nil {
		return false
	}

	if s.controllers.image.HandleIncomingImageSourcesCommand(ctx, observation.ImageMeta, observation.ImageSources, parsed) {
		logHandledImageCommand(s.logger, msg, meta, parsed)

		return true
	}

	logIncomingMessage(s.logger, msg, meta, parsed)

	return true
}

func logHandledImageCommand(logger *slog.Logger, msg *types.IncomingMessage, meta *types.MessageContext, parsed parse.ParsedCommand) {
	if !parsed.Accepted {
		return
	}

	logIncomingMessage(logger, msg, meta, parsed)
}

func (s *Service) handleAskCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	release, ok := resolveSessionAndAcquireAsk(ctx, s, meta)
	if !ok {
		return
	}

	if !enqueueCommandJob(ctx, s, string(parse.CommandAsk), meta, release, func(jobCtx context.Context, jobMeta *types.MessageContext) {
		(answerpipeline.Controller{Deps: answerDepsVal(s)}).HandleAsk(jobCtx, jobMeta, parsed.Prompt)
	}) {
		notifyQueueFull(ctx, s, meta, "bot.errors.queue_full", "send_ask_queue_full_message_failed")

		return
	}

	s.metrics.ObserveBotAskAccepted()
}

// resolveSessionAndAcquireAsk는 session→ask 순서로 두 lock을 겹쳐 잡아
// active session resolve와 ask admission 사이의 삭제 선점을 막는다.
func resolveSessionAndAcquireAsk(ctx context.Context, s *Service, meta *types.MessageContext) (func(), bool) {
	if s.catalog == nil {
		return s.acquireUserLock(ctx, meta, types.LockScopeAsk, askLockTimeout(s))
	}

	releaseSession, ok := s.acquireUserLock(ctx, meta, types.LockScopeSession, sessioncmd.SessionLockTimeout)
	if !ok {
		return nil, false
	}

	if !reportSessionResolution(ctx, s, meta, s.controllers.session.ResolveQuestionSession(ctx, meta)) {
		releaseSession()

		return nil, false
	}

	releaseAsk, askOK := s.acquireUserLock(ctx, meta, types.LockScopeAsk, askLockTimeout(s))

	releaseSession()

	if !askOK {
		return nil, false
	}

	return releaseAsk, true
}

func (s *Service) resolveActiveSessionUnderLock(ctx context.Context, meta *types.MessageContext) bool {
	if s.catalog == nil {
		return true
	}

	releaseSession, ok := s.acquireUserLock(ctx, meta, types.LockScopeSession, sessionResolveLockTimeout)
	if !ok {
		return false
	}

	defer releaseSession()

	return resolveActiveSession(ctx, s, meta)
}

func resolveActiveSession(ctx context.Context, s *Service, meta *types.MessageContext) bool {
	err := s.controllers.session.ResolveActiveSession(ctx, meta)
	return reportSessionResolution(ctx, s, meta, err)
}

func reportSessionResolution(ctx context.Context, s *Service, meta *types.MessageContext, err error) bool {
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
			types.ReplyPolicy{FailureLog: "send_resolve_session_failure_message_failed"},
		)

		return false
	}

	return true
}

func (s *Service) acquireAskLockForMutation(ctx context.Context, meta *types.MessageContext) func() {
	if meta.ActiveSessionID == "" {
		return func() {}
	}

	release, ok := s.acquireUserLock(ctx, meta, types.LockScopeAsk, sessioncmd.SessionLockTimeout+userLockSlack)
	if !ok {
		return nil
	}

	return release
}

func (s *Service) observeIgnoredCommand() {
	s.metrics.ObserveBotIgnored()
}
