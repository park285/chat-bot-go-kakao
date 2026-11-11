package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"unicode/utf8"

	"github.com/park285/iris-client-go/v5/webhook"
	"github.com/park285/shared-go/v2/pkg/panicguard"

	answerpipeline "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/pipeline"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memberidentity"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/goroutinelog"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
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
		go panicguard.Run(logger, goroutinelog.Contract, "worker_pool_close", func() {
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

// 입력 객체는 변경하지 않으며 복원 실패 시 잘린 내용으로 명령을 실행하지 않는다.
func (s *Service) HandleIncoming(ctx context.Context, msg *types.IncomingMessage) {
	if msg == nil {
		return
	}

	if strings.TrimSpace(msg.Text) == "" && strings.TrimSpace(msg.RoomID) == "" {
		return
	}

	meta := messageContextFromIncoming(msg)
	parsed := parse.ParseCommand(msg.Text)
	msg, restored := s.restoreLongText(ctx, msg, meta, parsed)

	if !restored {
		return
	}

	s.handleIncomingCommand(ctx, msg, meta)
}

// handleIdentityEventOrRejectedCommand는 닉네임 이벤트를 처리하거나, 명령이면 사용자 설정·저장된 준비 안내 조회와
// 모든 이미지 분기보다 먼저 mute와 ban을 확인한다. 수락된 명령의 ban 확인은 이곳 한 번뿐이다.
// 닉네임 이벤트와 비명령 이미지 관찰은 명령 제한에 포함하지 않는다. 금지 사용자의 명령도 직접 첨부한 이미지의
// 관찰 저장과 수신 로그는 mute와 달리 그대로 남긴다.
func (s *Service) handleIdentityEventOrRejectedCommand(
	ctx context.Context, msg *types.IncomingMessage, meta *types.MessageContext, parsed parse.ParsedCommand,
) bool {
	if (memberidentity.Controller{Deps: memberIdentityDepsVal(s)}).HandleMemberIdentityEvent(ctx, msg.Type, msg.Text, memberIdentityMetaFrom(meta)) {
		return true
	}

	if !parsed.Accepted {
		return false
	}

	if s.escalationCtl.rejectIfMuted(ctx, meta) {
		return true
	}

	if !s.rejectIfBanned(meta) {
		return false
	}

	observeIncomingAttachedImage(ctx, s, msg, meta)
	logIncomingMessage(s.logger, msg, meta, parsed)

	return true
}

func (s *Service) handleIncomingCommand(ctx context.Context, msg *types.IncomingMessage, meta *types.MessageContext) {
	parsed := parse.ParseCommand(msg.Text)

	meta.QuestionProgressEligible = parsed.Accepted && parsed.Kind == parse.CommandAsk

	referencedContext := parseReferencedReplyContext(msg)
	ownPrompt := parsed.Prompt

	// 사용자가 직접 고른 답장 원문은 질문의 일부로 보고 귀속한다. 스레드 원문은 봇이 자동으로 붙이므로 따로 표시한다.
	if applyReferencedReplyContext(&parsed, referencedContext) && referencedContext.ThreadReference {
		meta.ThreadQuotePrompt = true
		meta.OwnQuestionPrompt = ownPrompt
	}

	if s.handleIdentityEventOrRejectedCommand(ctx, msg, meta, parsed) {
		return
	}

	loadUserPreferences(ctx, s, meta, shouldLoadThreadReplyPreference(parsed), shouldLoadPersonaPreference(parsed))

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

	if referencedContext.allowsObservedImage(parsed.Kind, msg.Attachment) &&
		s.controllers.image.HandleIncomingObservedImageCommand(ctx, imageMetaFromMessageContext(meta), parsed) {
		return
	}

	if s.handleUnavailableThreadReference(ctx, meta, parsed, referencedContext) {
		return
	}

	if !s.commands.dispatch(ctx, meta, parsed) {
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

func isPlainImageMessage(msg *types.IncomingMessage, parsed parse.ParsedCommand) bool {
	if msg == nil || parsed.Accepted {
		return false
	}

	return strings.TrimSpace(msg.Type) == webhook.MessageTypePhoto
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
		slog.String("user_id", privacylog.Ref(meta.UserID)),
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

	releaseSession, ok := s.acquireUserLock(ctx, meta, types.LockScopeSession, 0)
	if !ok {
		return nil, false
	}

	defer releaseSession()

	if !reportSessionResolution(ctx, s, meta, s.controllers.session.ResolveQuestionSession(ctx, meta)) {
		return nil, false
	}

	releaseAsk, askOK := s.acquireUserLock(ctx, meta, types.LockScopeAsk, askLockTimeout(s))

	if !askOK {
		return nil, false
	}

	return releaseAsk, true
}

func (s *Service) resolveActiveSessionUnderLock(ctx context.Context, meta *types.MessageContext) bool {
	if s.catalog == nil {
		return true
	}

	releaseSession, ok := s.acquireUserLock(ctx, meta, types.LockScopeSession, 0)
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
				slog.String("user_id", privacylog.Ref(meta.UserID)),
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

func (s *Service) observeIgnoredCommand() {
	s.metrics.ObserveBotIgnored()
}
