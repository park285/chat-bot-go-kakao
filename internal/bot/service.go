package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"sync"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memberidentity"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

type Service struct {
	*serviceCoreDeps
	*serviceAsyncDeps
	*serviceFeatureDeps
	*serviceSessionDeps
	*serviceRuntimeConfig

	mentionInboxDelivery *mentionInboxDelivery
	escalationCtl        escalationController
	commands             commandDispatcher
	downloadImageFn      func(ctx context.Context, imageURL string) (*image.ImageDownloadResult, error)
	inlineCommandJobs    bool
	nicknameEvents       *memberidentity.NicknameEventDeduper
	paidWork             *paidWorkLimiter
	queueFullNotices     *queueFullNoticeGate
	observedRoomsMu      sync.Mutex
	observedRooms        map[string]struct{}
}

type replyPolicy struct {
	failureLog     string
	observeSuccess func(botMetrics)
	observeFailure func(botMetrics)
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
	metrics botMetrics,
	opts *Options,
	logger *slog.Logger,
) (*Service, error) {
	if logger == nil {
		logger = slog.Default()
	}

	if err := validateServiceDependencies(sessions, memoryService, publisher, generator, irisClient, guard, messages, prompts); err != nil {
		return nil, fmt.Errorf("validate service dependencies: %w", err)
	}

	opts = withDefaultOptions(opts)
	if err := validateServiceOptions(opts); err != nil {
		return nil, fmt.Errorf("validate service options: %w", err)
	}

	metricSet := newBotMetrics(metrics)
	limiter := newCaptureLimiter(opts)
	pool := newCapturePool(opts)
	commandPool := newCommandPool(opts)
	drawPool := newDrawPool(opts)
	chatSummaryPool := newChatSummaryPool(opts)
	coreDeps := newServiceCoreDeps(sessions, memoryService, generator, irisClient, guard, messages, prompts, metricSet, logger)
	asyncDeps := newServiceAsyncDeps(opts, publisher, pool, limiter, commandPool, drawPool, chatSummaryPool, logger, metricSet)
	featureDeps := newServiceFeatureDeps(opts)
	sessionDeps := newServiceSessionDeps(opts)
	runtimeConfig := newServiceRuntimeConfig(opts, generator)
	mentionDelivery := newMentionInboxDelivery(opts, logger)
	warnIfDesignatedNamesDropped(logger, opts.DesignatedUserNames, runtimeConfig.designatedUserNames)
	logDesignatedNameIndexBuilt(logger, runtimeConfig.designatedUserNames, runtimeConfig.designatedNameIndex)

	return buildService(
		coreDeps,
		asyncDeps,
		featureDeps,
		sessionDeps,
		runtimeConfig,
		mentionDelivery,
	), nil
}

func validateServiceDependencies(
	sessions sessionStore,
	memoryService memoryContextClient,
	publisher capturePublisher,
	generator generator,
	irisClient replier,
	guard promptGuard,
	messages *messageprovider.Provider,
	prompts *prompt.Store,
) error {
	if isNilDependency(sessions) ||
		isNilDependency(memoryService) ||
		isNilDependency(publisher) ||
		isNilDependency(generator) ||
		isNilDependency(irisClient) ||
		isNilDependency(guard) ||
		isNilDependency(messages) ||
		isNilDependency(prompts) {
		return errors.New("bot service dependencies must not be nil")
	}

	return nil
}

func buildService(
	core *serviceCoreDeps,
	async *serviceAsyncDeps,
	features *serviceFeatureDeps,
	sessionDeps *serviceSessionDeps,
	runtime *serviceRuntimeConfig,
	mentionDelivery *mentionInboxDelivery,
) *Service {
	service := &Service{
		serviceCoreDeps:      core,
		serviceAsyncDeps:     async,
		serviceFeatureDeps:   features,
		serviceSessionDeps:   sessionDeps,
		serviceRuntimeConfig: runtime,
		mentionInboxDelivery: mentionDelivery,
		escalationCtl:        newEscalationController(features.escalation, core.metrics, core.logger),
		downloadImageFn:      image.DownloadImage,
		nicknameEvents:       memberidentity.NewNicknameEventDeduper(),
		paidWork:             newPaidWorkLimiter(defaultPaidWorkMaxWaiters, defaultPaidWorkWait),
		queueFullNotices:     newQueueFullNoticeGate(),
		observedRooms:        make(map[string]struct{}),
	}

	service.commands = newCommandRouter(service)
	service.questionStatus.pruner = startQuestionUsagePruner(service, usagePruneInterval)

	return service
}
