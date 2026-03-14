package bot

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	"errors"
	"fmt"
	"log/slog"
	"reflect"
	"strings"
	"time"
	"unicode/utf8"

	"github.com/alitto/pond/v2"
	"golang.org/x/sync/errgroup"
	"golang.org/x/time/rate"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/iris"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/security"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type sessionStore interface {
	Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error)
	AppendTurnPair(ctx context.Context, roomID, threadID, userID, prompt, answer string) error
	Reset(ctx context.Context, roomID, threadID, userID string) error
}

type memoryContextClient interface {
	LoadContext(ctx context.Context, roomID, threadID, userID, query string) (MemoryContext, error)
}

type capturePublisher interface {
	Publish(ctx context.Context, input MemoryCaptureRequest) error
}

type generator interface {
	Complete(ctx context.Context, req cliproxy.CompletionRequest) (string, error)
}

type replier interface {
	SendMessage(ctx context.Context, room, message string, opts ...iris.SendOption) error
}

type promptGuard interface {
	EnsureSafe(input string) error
}

type metricsRecorder interface {
	ObserveBotAskAccepted()
	ObserveBotIgnored()
	ObserveBotUsageReply()
	ObserveBotSafetyBlocked()
	ObserveBotTemplateFailure()
	ObserveBotGenerationFailure()
	ObserveBotReplyFailure()
	ObserveBotAnswerReply()
	ObserveBotMemoryCaptureEnqueueFailure()
}

type Service struct {
	sessions          sessionStore
	memory            memoryContextClient
	memoryCapture     *MemoryCaptureCoordinator
	generator         generator
	irisClient        replier
	admin             *adminChatController
	guard             promptGuard
	messages          *messageprovider.Provider
	prompts           *prompt.Store
	metrics           metricsRecorder
	generationTimeout time.Duration
	indexPool         pond.Pool
	indexLimiter      *rate.Limiter
	baseContext       context.Context
	logger            *slog.Logger
}

type Options struct {
	BaseContext       context.Context
	GenerationTimeout time.Duration
	CaptureTimeout    time.Duration
	CaptureWorkers    int
	CaptureQueueSize  int
	CaptureRateLimit  float64
	CaptureRateBurst  int
	Admin             *AdminOptions
}

type messageContext struct {
	roomID    string
	threadID  string
	userID    string
	replyOpts []iris.SendOption
}

func NewService(
	sessions sessionStore,
	memoryService memoryContextClient,
	publisher capturePublisher,
	generator generator,
	irisClient replier,
	guard promptGuard,
	messages *messageprovider.Provider,
	prompts *prompt.Store,
	metrics metricsRecorder,
	opts Options,
	logger *slog.Logger,
) (*Service, error) {
	if logger == nil {
		logger = slog.Default()
	}
	if isNilDependency(sessions) || isNilDependency(memoryService) || isNilDependency(publisher) || isNilDependency(generator) || isNilDependency(irisClient) || isNilDependency(guard) || isNilDependency(messages) || isNilDependency(prompts) {
		return nil, fmt.Errorf("bot service dependencies must not be nil")
	}
	opts = withDefaultOptions(opts)
	var limiter *rate.Limiter
	if opts.CaptureRateLimit > 0 {
		limiter = rate.NewLimiter(rate.Limit(opts.CaptureRateLimit), opts.CaptureRateBurst)
	}
	pool := pond.NewPool(
		opts.CaptureWorkers,
		pond.WithQueueSize(opts.CaptureQueueSize),
		pond.WithNonBlocking(true),
		pond.WithContext(opts.BaseContext),
	)

	return &Service{
		sessions:          sessions,
		memory:            memoryService,
		generator:         generator,
		irisClient:        irisClient,
		admin:             newAdminChatController(opts.Admin),
		guard:             guard,
		messages:          messages,
		prompts:           prompts,
		metrics:           metrics,
		generationTimeout: opts.GenerationTimeout,
		indexPool:         pool,
		indexLimiter:      limiter,
		baseContext:       opts.BaseContext,
		logger:            logger,
		memoryCapture: NewMemoryCaptureCoordinator(
			publisher,
			opts.CaptureTimeout,
			pool,
			limiter,
			opts.BaseContext,
			logger,
			metrics,
		),
	}, nil
}

func withDefaultOptions(opts Options) Options {
	opts.CaptureTimeout = defaultPositiveDuration(opts.CaptureTimeout, 20*time.Second)
	opts.GenerationTimeout = defaultPositiveDuration(opts.GenerationTimeout, 45*time.Second)
	opts.CaptureWorkers = defaultPositiveInt(opts.CaptureWorkers, 4)
	opts.CaptureQueueSize = defaultPositiveInt(opts.CaptureQueueSize, 256)
	opts.CaptureRateBurst = defaultPositiveInt(opts.CaptureRateBurst, 1)
	if opts.BaseContext == nil {
		opts.BaseContext = context.Background()
	}
	return opts
}

func defaultPositiveDuration(value, fallback time.Duration) time.Duration {
	if value > 0 {
		return value
	}
	return fallback
}

func defaultPositiveInt(value, fallback int) int {
	if value > 0 {
		return value
	}
	return fallback
}

func isNilDependency(value any) bool {
	if value == nil {
		return true
	}
	rv := reflect.ValueOf(value)
	switch rv.Kind() {
	case reflect.Chan, reflect.Func, reflect.Interface, reflect.Map, reflect.Pointer, reflect.Slice:
		return rv.IsNil()
	default:
		return false
	}
}

func (s *Service) Close() error {
	if s == nil || s.indexPool == nil {
		return nil
	}
	s.indexPool.StopAndWait()
	return nil
}

func (s *Service) HandleMessage(ctx context.Context, msg *iris.Message) {
	if msg == nil {
		return
	}
	parsed := ParseCommand(msg.Msg)
	meta := messageContextFromMessage(msg)
	if s.logger != nil {
		attrs := []any{
			slog.String("room", meta.roomID),
			slog.String("thread_id", meta.threadID),
			slog.String("user_id", meta.userID),
			slog.Bool("command_accepted", parsed.Accepted),
			slog.String("command_kind", string(parsed.Kind)),
			slog.Bool("question_received", parsed.Kind == CommandAsk),
			slog.Int("incoming_length", utf8.RuneCountInString(strings.TrimSpace(msg.Msg))),
		}
		if parsed.Kind == CommandAsk {
			attrs = append(
				attrs,
				slog.Int("question_length", utf8.RuneCountInString(strings.TrimSpace(parsed.Prompt))),
				slog.String("question_hash", hashForLog(parsed.Prompt)),
			)
		}
		s.logger.Info("incoming bot message parsed", attrs...)
	}
	if !parsed.Accepted {
		if s.metrics != nil {
			s.metrics.ObserveBotIgnored()
		}
		return
	}

	switch parsed.Kind {
	case CommandAskUsage:
		if s.metrics != nil {
			s.metrics.ObserveBotAskAccepted()
			s.metrics.ObserveBotUsageReply()
		}
		s.sendReplyAndLog(ctx, meta, s.messages.Get("bot.usage"), "send usage message failed")
	case CommandAsk:
		if s.metrics != nil {
			s.metrics.ObserveBotAskAccepted()
		}
		s.handleAsk(ctx, meta, parsed.Prompt)
	case CommandReset:
		s.handleReset(ctx, meta)
	case CommandAdmin:
		s.handleAdmin(ctx, meta, parsed.Admin)
	default:
		if s.metrics != nil {
			s.metrics.ObserveBotIgnored()
		}
	}
}

func (s *Service) handleAsk(ctx context.Context, meta messageContext, promptText string) {
	if err := s.guard.EnsureSafe(promptText); err != nil {
		s.handleGuardFailure(ctx, meta, err)
		return
	}

	sessionState, contextBlock := s.loadPromptInputs(ctx, meta, promptText)

	composer := newPromptComposer(s.prompts, s.guard, s.logger)
	messages, err := composer.Compose(
		sessionState,
		contextBlock.PersonalHits,
		contextBlock.PersonalRecords,
		contextBlock.KnowledgeHits,
		contextBlock.Knowledge,
		promptText,
	)
	if err != nil {
		s.handleComposeError(ctx, meta, composer, err)
		return
	}
	generationCtx, cancel := s.newGenerationContext(ctx)
	defer cancel()
	answer, err := s.generator.Complete(generationCtx, cliproxy.CompletionRequest{
		Messages: messages,
		CacheKey: promptCacheKey(meta),
	})
	if err != nil {
		s.handleGenerationError(ctx, meta, promptText, err)
		return
	}
	if err := validateGeneratedAnswer(answer); err != nil {
		s.handleAnswerBlocked(ctx, meta, err)
		return
	}

	if !s.sendAnswer(ctx, meta, answer) {
		return
	}
	s.finalizeAnswer(ctx, meta, promptText, answer)
}

func (s *Service) loadPromptInputs(ctx context.Context, meta messageContext, promptText string) (session.Session, MemoryContext) {
	var (
		sessionState session.Session
		contextBlock MemoryContext
		loadErr      error
		memoryErr    error
	)
	var group errgroup.Group
	group.Go(func() error {
		sessionState, loadErr = s.sessions.Load(ctx, meta.roomID, meta.threadID, meta.userID)
		return nil
	})
	group.Go(func() error {
		contextBlock, memoryErr = s.memory.LoadContext(ctx, meta.roomID, meta.threadID, meta.userID, promptText)
		return nil
	})
	_ = group.Wait()

	if loadErr != nil && s.logger != nil {
		s.logger.Warn("load session failed; continuing without session", slog.Any("error", loadErr))
	}
	if memoryErr != nil && s.logger != nil {
		s.logger.Warn("retrieve memory context failed; continuing without memory", slog.Any("error", memoryErr))
	}
	return sessionState, contextBlock
}

func (s *Service) handleComposeError(ctx context.Context, meta messageContext, composer *promptComposer, err error) {
	if cause := composer.validationCause(err); cause != nil {
		s.handleGuardFailure(ctx, meta, cause)
		return
	}
	if s.metrics != nil {
		s.metrics.ObserveBotTemplateFailure()
	}
	if s.logger != nil {
		s.logger.Error("build prompt messages failed", slog.Any("error", err))
	}
	s.sendReplyAndLog(ctx, meta, s.messages.Get("bot.errors.template_failed"), "send template failure message failed")
}

func (s *Service) sendAnswer(ctx context.Context, meta messageContext, answer string) bool {
	if err := s.sendReply(ctx, meta, answer); err != nil {
		if s.metrics != nil {
			s.metrics.ObserveBotReplyFailure()
		}
		if s.logger != nil {
			s.logger.Error("send answer failed", slog.Any("error", err), slog.String("room", meta.roomID))
		}
		return false
	}
	if s.metrics != nil {
		s.metrics.ObserveBotAnswerReply()
	}
	return true
}

func (s *Service) finalizeAnswer(ctx context.Context, meta messageContext, promptText, answer string) {
	if err := s.sessions.AppendTurnPair(ctx, meta.roomID, meta.threadID, meta.userID, promptText, answer); err != nil && s.logger != nil {
		s.logger.Warn("append session failed", slog.Any("error", err))
	}
	if s.memoryCapture != nil {
		s.memoryCapture.Enqueue(ctx, meta.roomID, meta.userID, meta.threadID, promptText, answer)
	}
}

func (s *Service) newGenerationContext(ctx context.Context) (context.Context, context.CancelFunc) {
	generationCtx := context.Background()
	if ctx != nil {
		generationCtx = context.WithoutCancel(ctx)
	}
	if s.generationTimeout <= 0 {
		return generationCtx, func() {}
	}
	return context.WithTimeout(generationCtx, s.generationTimeout)
}

func (s *Service) handleGenerationError(ctx context.Context, meta messageContext, promptText string, err error) {
	if s.metrics != nil {
		s.metrics.ObserveBotGenerationFailure()
	}
	if s.logger != nil {
		attrs := []any{
			slog.Any("error", err),
			slog.String("room", meta.roomID),
			slog.String("thread_id", meta.threadID),
			slog.String("user_id", meta.userID),
			slog.String("failure_class", classifyGenerationError(err)),
			slog.Duration("generation_timeout", s.generationTimeout),
			slog.Int("question_length", utf8.RuneCountInString(strings.TrimSpace(promptText))),
			slog.String("question_hash", hashForLog(promptText)),
		}
		attrs = appendRequestTimeoutRemaining(attrs, ctx)
		s.logger.Error("cliproxy completion failed", attrs...)
	}
	s.sendReplyAndLog(ctx, meta, s.messages.Get("bot.errors.generation_failed"), "send failure message failed")
}

func (s *Service) handleAnswerBlocked(ctx context.Context, meta messageContext, err error) {
	if s.metrics != nil {
		s.metrics.ObserveBotSafetyBlocked()
	}
	if s.logger != nil {
		s.logger.Warn("generated answer blocked by output validator", slog.Any("error", err), slog.String("room", meta.roomID))
	}
	s.sendReplyAndLog(ctx, meta, s.messages.Get("bot.errors.answer_blocked"), "send answer blocked message failed")
}

func (s *Service) handleReset(ctx context.Context, meta messageContext) {
	if err := s.sessions.Reset(ctx, meta.roomID, meta.threadID, meta.userID); err != nil {
		if s.logger != nil {
			s.logger.Warn("reset session failed", slog.Any("error", err), slog.String("room", meta.roomID))
		}
		s.sendReplyAndLog(ctx, meta, s.messages.Get("bot.errors.session_reset_failed"), "send session reset failure message failed")
		return
	}

	s.sendReplyAndLog(ctx, meta, s.messages.Get("bot.reset.done"), "send session reset message failed")
}

func (s *Service) handleGuardFailure(ctx context.Context, meta messageContext, err error) {
	var blocked *security.BlockedError
	if errors.As(err, &blocked) {
		if s.metrics != nil {
			s.metrics.ObserveBotSafetyBlocked()
		}
		s.sendReplyAndLog(ctx, meta, s.messages.Get("bot.errors.safety_blocked"), "send safety block message failed")
		return
	}
	if s.metrics != nil {
		s.metrics.ObserveBotTemplateFailure()
	}
	s.sendReplyAndLog(ctx, meta, s.messages.Get("bot.errors.template_failed"), "send guard failure message failed")
}

func (s *Service) sendReplyAndLog(ctx context.Context, meta messageContext, message, failureLog string) {
	if err := s.sendReply(ctx, meta, message); err != nil {
		if s.logger != nil {
			s.logger.Error(failureLog, slog.Any("error", err), slog.String("room", meta.roomID))
		}
	}
}

func appendRequestTimeoutRemaining(attrs []any, ctx context.Context) []any {
	if ctx == nil {
		return attrs
	}
	deadline, ok := ctx.Deadline()
	if !ok {
		return attrs
	}
	return append(attrs, slog.Duration("request_timeout_remaining", time.Until(deadline)))
}

func (s *Service) sendReply(ctx context.Context, meta messageContext, message string) error {
	replyCtx := replyContext(ctx)
	if err := s.irisClient.SendMessage(replyCtx, meta.roomID, message, meta.replyOpts...); err != nil {
		return fmt.Errorf("send iris reply: %w", err)
	}
	return nil
}

func replyContext(ctx context.Context) context.Context {
	if ctx == nil {
		return context.Background()
	}
	return context.WithoutCancel(ctx)
}

func messageContextFromMessage(msg *iris.Message) messageContext {
	meta := messageContext{roomID: msg.Room}
	if msg.JSON == nil {
		return meta
	}

	meta.userID = strings.TrimSpace(msg.JSON.UserID)
	if msg.JSON.ThreadID != nil {
		meta.threadID = strings.TrimSpace(*msg.JSON.ThreadID)
	}
	if meta.threadID != "" {
		meta.replyOpts = append(meta.replyOpts, iris.WithThreadID(meta.threadID))
	}
	return meta
}

func normalizeForLog(value string) string {
	value = strings.Join(strings.Fields(strings.TrimSpace(value)), " ")
	return value
}

func hashForLog(value string) string {
	normalized := normalizeForLog(value)
	if normalized == "" {
		return ""
	}
	sum := sha256.Sum256([]byte(normalized))
	return hex.EncodeToString(sum[:])
}

func classifyGenerationError(err error) string {
	switch {
	case errors.Is(err, context.DeadlineExceeded):
		return "deadline_exceeded"
	case errors.Is(err, context.Canceled):
		return "canceled"
	default:
		return "generator_error"
	}
}

func promptCacheKey(meta messageContext) string {
	parts := []string{
		strings.TrimSpace(meta.roomID),
		strings.TrimSpace(meta.threadID),
		strings.TrimSpace(meta.userID),
	}
	filtered := make([]string, 0, len(parts))
	for _, part := range parts {
		if part == "" {
			continue
		}
		filtered = append(filtered, part)
	}
	if len(filtered) == 0 {
		return ""
	}
	return "kakao:" + hashForLog(strings.Join(filtered, ":"))
}
