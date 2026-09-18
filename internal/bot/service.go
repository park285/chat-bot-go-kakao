package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"sync"

	"github.com/park285/shared-go/v2/pkg/reflectutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memberidentity"
	mentiondelivery "github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox/delivery"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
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

	sim            serviceSimDeps
	law            serviceLawDeps
	questionStatus question.State
	questionPruner *question.Pruner
	userLock       userLockDeps

	mentionInboxDelivery *mentiondelivery.Controller
	escalationCtl        escalationController
	commands             commandDispatcher
	controllers          commandControllers
	downloadImageFn      func(ctx context.Context, imageURL string) (*types.ImageDownloadResult, error)
	inlineCommandJobs    bool
	nicknameEvents       *memberidentity.NicknameEventDeduper
	paidWork             *paidWorkLimiter
	queueFullNotices     *queueFullNoticeGate
	observedRoomsMu      sync.Mutex
	observedRooms        map[string]struct{}
}

// NewService는 조립된 저장소·전송 의존성을 사용한다. 메모리 backend를 암묵 생성하지 않으며,
// 시작한 worker와 maintenance는 CloseContext로 종료해야 한다.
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
	if logger == nil {
		logger = slog.Default()
	}

	if err := validateServiceDependencies(sessions, preferences, generator, irisClient, guard, messages, prompts); err != nil {
		return nil, fmt.Errorf("validate service dependencies: %w", err)
	}

	opts = withDefaultOptions(opts)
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
	runtimeConfig := newServiceRuntimeConfig(opts, generator)
	mentionDelivery := newMentionInboxDelivery(opts, runtimeConfig, logger)
	warnIfDesignatedNamesDropped(logger, opts.DesignatedUserNames, runtimeConfig.designatedUserNames)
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
) error {
	if reflectutil.IsNil(sessions) ||
		reflectutil.IsNil(preferences) ||
		reflectutil.IsNil(generator) ||
		reflectutil.IsNil(irisClient) ||
		reflectutil.IsNil(guard) ||
		reflectutil.IsNil(messages) ||
		reflectutil.IsNil(prompts) {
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
		sim:                  newServiceSimDeps(opts),
		law:                  newServiceLawDeps(opts),
		questionStatus:       newQuestionState(opts),
		mentionInboxDelivery: mentionDelivery,
		escalationCtl:        newEscalationController(safetyDeps.escalation, core.metrics, core.logger),
		downloadImageFn:      image.DownloadImage,
		nicknameEvents:       memberidentity.NewNicknameEventDeduper(),
		paidWork:             newPaidWorkLimiter(defaultPaidWorkMaxWaiters, defaultPaidWorkWait),
		queueFullNotices:     newQueueFullNoticeGate(),
		observedRooms:        make(map[string]struct{}),
	}

	service.controllers = buildCommandControllers(service)
	service.commands = newCommandRouter(service)
	service.questionPruner = service.questionStatus.StartPruner(questionUsageLogger(service), questionUsageObserver(service), question.PruneInterval)
	service.userLock = userLockDeps{
		locker:    safetyDeps.userLocker,
		logger:    core.logger,
		metrics:   core.metrics,
		messages:  core.messages,
		sendReply: service.sendReplyWithPolicy,
	}

	return service
}
