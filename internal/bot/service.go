package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"time"

	"github.com/park285/shared-go/v2/pkg/panicguard"
	"github.com/park285/shared-go/v2/pkg/reflectutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/emoticon"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memberidentity"
	mentiondelivery "github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox/delivery"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/goroutinelog"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

type Service struct {
	*serviceCoreDeps
	*serviceAsyncDeps
	*serviceSessionDeps
	*serviceRuntimeConfig
	serviceImageDeps
	serviceProfileDeps
	serviceCommandDeps
	servicePromptDeps
	serviceSafetyDeps

	questionStatus     question.State
	questionPruner     *question.Pruner
	emoticonWarmCancel context.CancelFunc
	emoticonWarmDone   chan struct{}
	userLock           userLockDeps

	mentionInboxDelivery *mentiondelivery.Controller
	escalationCtl        escalationController
	commands             *commandRouter
	controllers          commandControllers
	downloadImageFn      func(ctx context.Context, imageURL string) (*types.ImageDownloadResult, error)
	nicknameEvents       *memberidentity.NicknameEventDeduper
	paidWork             *paidWorkLimiter
	queueFullNotices     *queueFullNoticeGate
}

func NewService(
	sessions sessionStore,
	preferences userPreferencesStore,
	generator generator,
	irisClient replier,
	guard promptGuard,
	messages *messageprovider.Provider,
	prompts *prompt.Store,
	metrics botMetrics,
	opts *Options,
	logger *slog.Logger,
) (*Service, error) {
	if err := validateServiceDependencies(sessions, preferences, generator, irisClient, guard, messages, prompts, logger); err != nil {
		return nil, fmt.Errorf("validate service dependencies: %w", err)
	}

	opts = cloneServiceOptions(opts)
	if err := validateServiceOptions(opts); err != nil {
		return nil, fmt.Errorf("validate service options: %w", err)
	}

	if err := validateServiceStateStores(opts); err != nil {
		return nil, fmt.Errorf("validate service state stores: %w", err)
	}

	imageDeps, err := newServiceImageDeps(opts)
	if err != nil {
		return nil, fmt.Errorf("create service image dependencies: %w", err)
	}

	metricSet := newBotMetrics(metrics)

	commandPool, err := newCommandPool(opts)
	if err != nil {
		return nil, fmt.Errorf("create command worker pool: %w", err)
	}

	drawPool, err := newDrawPool(opts)
	if err != nil {
		closeManagedTaskQueue(commandPool, "command", logger)

		return nil, fmt.Errorf("create draw worker pool: %w", err)
	}

	chatSummaryPool, err := newChatSummaryPool(opts)
	if err != nil {
		closeManagedTaskQueue(commandPool, "command", logger)
		closeManagedTaskQueue(drawPool, "draw", logger)

		return nil, fmt.Errorf("create summary worker pool: %w", err)
	}

	coreDeps := newServiceCoreDeps(sessions, preferences, generator, irisClient, guard, messages, prompts, metricSet, logger)
	asyncDeps := newServiceAsyncDeps(commandPool, drawPool, chatSummaryPool)
	sessionDeps := newServiceSessionDeps(opts)
	runtimeConfig := newServiceRuntimeConfig(opts)
	mentionDelivery := newMentionInboxDelivery(opts, runtimeConfig, logger)
	logDesignatedNameIndexBuilt(logger, runtimeConfig.designatedUserNames, runtimeConfig.designatedNameIndex)

	return buildService(
		coreDeps,
		asyncDeps,
		sessionDeps,
		runtimeConfig,
		mentionDelivery,
		imageDeps,
		opts,
	), nil
}

func validateServiceDependencies(
	sessions sessionStore,
	preferences userPreferencesStore,
	generator generator,
	irisClient replier,
	guard promptGuard,
	messages *messageprovider.Provider,
	prompts *prompt.Store,
	logger *slog.Logger,
) error {
	if reflectutil.IsNil(sessions) ||
		reflectutil.IsNil(preferences) ||
		reflectutil.IsNil(generator) ||
		reflectutil.IsNil(irisClient) ||
		reflectutil.IsNil(guard) ||
		reflectutil.IsNil(messages) ||
		reflectutil.IsNil(prompts) ||
		logger == nil {
		return errors.New("bot service dependencies must not be nil")
	}

	return nil
}

func buildService(
	core *serviceCoreDeps,
	async *serviceAsyncDeps,
	sessionDeps *serviceSessionDeps,
	runtime *serviceRuntimeConfig,
	mentionDelivery *mentiondelivery.Controller,
	imageDeps serviceImageDeps,
	opts *Options,
) *Service {
	profileDeps := newServiceProfileDeps(opts)
	commandDeps := newServiceCommandDeps(opts)
	promptDeps := newServicePromptDeps(opts)
	safetyDeps := newServiceSafetyDeps(opts)

	service := &Service{
		serviceCoreDeps:      core,
		serviceAsyncDeps:     async,
		serviceSessionDeps:   sessionDeps,
		serviceRuntimeConfig: runtime,
		serviceImageDeps:     imageDeps,
		serviceProfileDeps:   profileDeps,
		serviceCommandDeps:   commandDeps,
		servicePromptDeps:    promptDeps,
		serviceSafetyDeps:    safetyDeps,
		questionStatus:       newQuestionState(opts),
		mentionInboxDelivery: mentionDelivery,
		escalationCtl:        newEscalationController(safetyDeps.escalation, core.metrics, core.logger),
		downloadImageFn:      media.DownloadImage,
		nicknameEvents:       memberidentity.NewNicknameEventDeduper(),
		paidWork:             newPaidWorkLimiter(defaultPaidWorkMaxWaiters, defaultPaidWorkWait),
		queueFullNotices:     newQueueFullNoticeGate(opts.TTLWindows, core.logger),
	}

	service.controllers = buildCommandControllers(service)
	service.commands = newCommandRouter(service)
	service.questionPruner = service.questionStatus.StartPruner(core.logger, core.metrics, question.PruneInterval)

	if opts != nil && opts.Emoticons != nil {
		service.startEmoticonWarmup()
	}

	service.userLock = userLockDeps{
		locker:    safetyDeps.userLocker,
		logger:    core.logger,
		metrics:   core.metrics,
		messages:  core.messages,
		sendReply: service.sendReplyWithPolicy,
	}

	return service
}

const emoticonWarmupTimeout = 30 * time.Second

func (s *Service) startEmoticonWarmup() {
	warmCtx, cancel := context.WithTimeout(context.Background(), emoticonWarmupTimeout)
	done := make(chan struct{})

	s.emoticonWarmCancel = cancel
	s.emoticonWarmDone = done

	go panicguard.Run(s.logger, goroutinelog.Contract, "emoticon_warmup", func() {
		defer close(done)
		defer cancel()

		warmed, err := s.emoticons.WarmPack(warmCtx, emoticon.PackPackcon)
		if err != nil {
			if !errors.Is(warmCtx.Err(), context.Canceled) && s.logger != nil {
				s.logger.Warn("emoticon_warmup_failed",
					slog.String("pack", emoticon.PackPackcon),
					slog.Int("warmed", warmed),
					slog.Any("error", err),
				)
			}

			return
		}

		if s.logger == nil {
			return
		}

		if warmed == 0 {
			s.logger.Info("emoticon_warmup_empty",
				slog.String("pack", emoticon.PackPackcon),
			)

			return
		}

		entries, totalBytes := s.emoticons.CacheStats()
		s.logger.Info("emoticon_warmup_completed",
			slog.String("pack", emoticon.PackPackcon),
			slog.Int("warmed", warmed),
			slog.Int("cache_entries", entries),
			slog.Int64("cache_bytes", totalBytes),
		)
	})
}

func (s *Service) stopEmoticonWarmup(ctx context.Context) error {
	if s.emoticonWarmCancel != nil {
		s.emoticonWarmCancel()
	}

	if s.emoticonWarmDone == nil {
		return nil
	}

	select {
	case <-s.emoticonWarmDone:
		return nil
	case <-ctx.Done():
		return fmt.Errorf("stop emoticon warmup: %w", ctx.Err())
	}
}
