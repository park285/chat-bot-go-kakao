package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"reflect"
	"strings"
	"time"

	"golang.org/x/time/rate"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/defaults"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

type sessionStore interface {
	Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error)
	AppendTurnPair(ctx context.Context, roomID, threadID, userID, prompt, answer string, usage cliproxy.TokenUsage, model string) error
	AppendTurnPairManaged(ctx context.Context, sessionID, roomID, userID, prompt, answer string, usage cliproxy.TokenUsage, model string) error
	Reset(ctx context.Context, roomID, threadID, userID string) error
}

//nolint:interfacebloat // Bot runtime boundary keeps memory context and user chat settings together.
type memoryContextClient interface {
	LoadContext(ctx context.Context, roomID, threadID, userID, query string) (MemoryContext, error)
	ResetMemory(ctx context.Context, roomID, userID string) error
	IsMemoryEnabled(ctx context.Context, userID string) (bool, error)
	SetMemoryEnabled(ctx context.Context, userID string, enabled bool) error
	GetChatSettings(ctx context.Context, userID string) (UserChatSettings, error)
	SetChatSettings(ctx context.Context, userID string, patch UserChatSettingsPatch) (UserChatSettings, error)
}

type UserChatSettings struct {
	Model       string
	Temperature *float64
}

type UserChatSettingsPatch struct {
	Model            *string
	Temperature      *float64
	ClearModel       bool
	ClearTemperature bool
}

type capturePublisher interface {
	Publish(ctx context.Context, input *MemoryCaptureRequest) error
}

type simStateStore interface {
	Load(ctx context.Context, roomID, threadID, userID string) (simstate.SimState, bool, error)
	Save(ctx context.Context, roomID, threadID, userID string, state simstate.SimState) error
	Reset(ctx context.Context, roomID, threadID, userID string) error
	LoadSnapshot(ctx context.Context, roomID, threadID, userID string) (simstate.SimState, bool, error)
	SaveSnapshot(ctx context.Context, roomID, threadID, userID string, state simstate.SimState) error
}

// simStateSerializer는 시뮬레이션 상태의 직렬화/역직렬화를 담당한다.
type simStateSerializer interface {
	Export(state simstate.SimState) (string, error)
	Import(raw string) (simstate.SimState, error)
}

type simCheckpointStore interface {
	LoadCheckpoint(ctx context.Context, roomID, threadID, userID string) (simstate.Checkpoint, bool, error)
	SaveCheckpoint(ctx context.Context, roomID, threadID, userID string, checkpoint simstate.Checkpoint) error
	ResetCheckpoint(ctx context.Context, roomID, threadID, userID string) error
}

type simHistoryStore interface {
	Append(ctx context.Context, roomID, threadID, userID string, record simstate.TurnRecord) error
	LoadAll(ctx context.Context, roomID, threadID, userID string) ([]simstate.TurnRecord, error)
	Reset(ctx context.Context, roomID, threadID, userID string) error
}

type generator interface {
	Complete(ctx context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error)
}

type streamGenerator interface {
	CompleteStream(ctx context.Context, req *cliproxy.CompletionRequest, onFirstToken cliproxy.FirstTokenFunc) (cliproxy.CompletionResult, error)
}

type ImageGenerator interface {
	CompleteWithImage(ctx context.Context, req cliproxy.ImageCompletionRequest) (string, error)
}

type DrawImageResult struct {
	Text      string
	ImageData []byte
	MIMEType  string
}

type DrawImageBlob struct {
	Data     []byte
	MIMEType string
}

type DrawImageEditRequest struct {
	Prompt            string
	SystemInstruction string
	BaseImage         DrawImageBlob
	PreviousPrompt    string
	FallbackPrompt    string
	EditCount         int
	Refresh           bool
}

type imageCreator interface {
	GenerateImage(ctx context.Context, prompt, systemInstruction string) (*DrawImageResult, error)
}

type imageEditor interface {
	GenerateImageEdit(ctx context.Context, req *DrawImageEditRequest) (*DrawImageResult, error)
}

type imageReplier interface {
	SendImageReply(ctx context.Context, command ImageReplyCommand) error
}

type markdownReplier interface {
	SendMarkdownReply(ctx context.Context, command MarkdownReplyCommand) error
}

type structuredOutputRenderer interface {
	Render(resp *botresponse.AssistantResponse, ctx botresponse.RenderContext) (string, error)
}

type replier interface {
	SendReply(ctx context.Context, command ReplyCommand) error
}

type promptGuard interface {
	EnsureSafeFrom(input, source string) error
}

type hangangReporter interface {
	Report(ctx context.Context) (string, error)
}

type botAskAcceptedObserver interface {
	ObserveBotAskAccepted()
}

type botIgnoredObserver interface {
	ObserveBotIgnored()
}

type botUsageReplyObserver interface {
	ObserveBotUsageReply()
}

type botSafetyBlockedObserver interface {
	ObserveBotSafetyBlocked()
}

type botTemplateFailureObserver interface {
	ObserveBotTemplateFailure()
}

type botGenerationFailureObserver interface {
	ObserveBotGenerationFailure()
}

type botReplyFailureObserver interface {
	ObserveBotReplyFailure()
}

type botAnswerReplyObserver interface {
	ObserveBotAnswerReply()
}

type botMemoryCaptureEnqueueFailureObserver interface {
	ObserveBotMemoryCaptureEnqueueFailure()
}

type botAlreadyProcessingObserver interface {
	ObserveBotAlreadyProcessing()
}

//nolint:interfacebloat // Bot metrics are intentionally kept as one explicit contract with a no-op implementation.
type botMetrics interface {
	botAskAcceptedObserver
	botIgnoredObserver
	botUsageReplyObserver
	botSafetyBlockedObserver
	botTemplateFailureObserver
	botGenerationFailureObserver
	botReplyFailureObserver
	botAnswerReplyObserver
	botMemoryCaptureEnqueueFailureObserver
	botAlreadyProcessingObserver
}

type noopBotMetrics struct{}

func newBotMetrics(metrics botMetrics) botMetrics {
	if metrics == nil {
		return noopBotMetrics{}
	}

	return metrics
}

func newCaptureLimiter(opts *Options) *rate.Limiter {
	if opts.CaptureRateLimit <= 0 {
		return nil
	}

	return rate.NewLimiter(rate.Limit(opts.CaptureRateLimit), opts.CaptureRateBurst)
}

func newCapturePool(opts *Options) captureTaskQueue {
	return newCaptureWorkerPool(opts.CaptureWorkers, opts.CaptureQueueSize)
}

func newDrawPool(opts *Options) captureTaskQueue {
	return newCaptureWorkerPool(opts.DrawWorkers, opts.DrawQueueSize)
}

func (noopBotMetrics) ObserveBotAskAccepted()                 {}
func (noopBotMetrics) ObserveBotIgnored()                     {}
func (noopBotMetrics) ObserveBotUsageReply()                  {}
func (noopBotMetrics) ObserveBotSafetyBlocked()               {}
func (noopBotMetrics) ObserveBotTemplateFailure()             {}
func (noopBotMetrics) ObserveBotGenerationFailure()           {}
func (noopBotMetrics) ObserveBotReplyFailure()                {}
func (noopBotMetrics) ObserveBotAnswerReply()                 {}
func (noopBotMetrics) ObserveBotMemoryCaptureEnqueueFailure() {}
func (noopBotMetrics) ObserveBotAlreadyProcessing()           {}

type Service struct {
	*serviceCoreDeps
	*serviceAsyncDeps
	*serviceFeatureDeps
	*serviceSessionDeps
	*serviceRuntimeConfig

	downloadImageFn func(ctx context.Context, imageURL string) (*ImageDownloadResult, error)
	nicknameEvents  *nicknameEventDeduper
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

	normalizedAllowedModels := normalizeAllowedModels(opts.SessionAllowedModels)

	opts.SessionAllowedModels = normalizedAllowedModels

	metricSet := newBotMetrics(metrics)
	limiter := newCaptureLimiter(opts)
	pool := newCapturePool(opts)
	drawPool := newDrawPool(opts)
	coreDeps := newServiceCoreDeps(sessions, memoryService, generator, irisClient, guard, messages, prompts, metricSet, logger)
	asyncDeps := newServiceAsyncDeps(opts, publisher, pool, limiter, drawPool, logger, metricSet)
	featureDeps := newServiceFeatureDeps(opts)
	sessionDeps := newServiceSessionDeps(opts)
	runtimeConfig := newServiceRuntimeConfig(opts, generator)

	return buildService(
		coreDeps,
		asyncDeps,
		featureDeps,
		sessionDeps,
		runtimeConfig,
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
) *Service {
	return &Service{
		serviceCoreDeps:      core,
		serviceAsyncDeps:     async,
		serviceFeatureDeps:   features,
		serviceSessionDeps:   sessionDeps,
		serviceRuntimeConfig: runtime,
		downloadImageFn:      downloadImage,
		nicknameEvents:       newNicknameEventDeduper(),
	}
}

func resolveStreamGenerator(generator generator) streamGenerator {
	if impl, ok := generator.(streamGenerator); ok {
		return impl
	}

	return nil
}

func defaultSessionMaxListSize(n int) int {
	if n <= 0 {
		return 20
	}

	return n
}

func defaultSessionMaxPinned(n int) int {
	if n <= 0 {
		return 10
	}

	return n
}

func newMemoryCaptureCoordinatorIfEnabled(enabled bool, publisher capturePublisher, captureTimeout time.Duration, pool captureTaskQueue, limiter *rate.Limiter, logger *slog.Logger, metrics botMetrics) *MemoryCaptureCoordinator {
	if !enabled {
		return nil
	}

	return NewMemoryCaptureCoordinator(publisher, captureTimeout, pool, limiter, logger, metrics)
}

func withDefaultOptions(opts *Options) *Options {
	if opts == nil {
		opts = &Options{}
	}

	opts.CaptureTimeout = defaults.PositiveDuration(opts.CaptureTimeout, 20*time.Second)
	opts.GenerationTimeout = defaults.PositiveDuration(opts.GenerationTimeout, 45*time.Second)
	opts.ImageVisionTimeout = defaults.PositiveDuration(opts.ImageVisionTimeout, 90*time.Second)
	opts.ImageVisionMinBudget = defaults.PositiveDuration(opts.ImageVisionMinBudget, 30*time.Second)
	opts.SessionAppendTimeout = defaults.PositiveDuration(opts.SessionAppendTimeout, 3*time.Second)
	opts.LawKeywordExtractionTimeout = defaults.PositiveDuration(opts.LawKeywordExtractionTimeout, opts.GenerationTimeout)
	opts.CaptureWorkers = defaults.PositiveInt(opts.CaptureWorkers, 4)
	opts.CaptureQueueSize = defaults.PositiveInt(opts.CaptureQueueSize, 256)
	opts.DrawWorkers = defaults.PositiveInt(opts.DrawWorkers, 2)
	opts.DrawQueueSize = defaults.PositiveInt(opts.DrawQueueSize, 32)
	opts.CaptureRateBurst = defaults.PositiveInt(opts.CaptureRateBurst, 1)

	if opts.PendingImageStore == nil {
		opts.PendingImageStore = newInMemoryPendingImageStore()
	}

	if opts.ObservedImageStore == nil {
		opts.ObservedImageStore = newInMemoryObservedImageStore()
	}

	if opts.DrawStateStore == nil {
		opts.DrawStateStore = newInMemoryDrawStateStore()
	}

	if opts.ChatSummaryCursorStore == nil {
		opts.ChatSummaryCursorStore = newInMemoryChatSummaryCursorStore()
	}

	if opts.UserLocker == nil {
		opts.UserLocker = newInMemoryUserLocker()
	}

	if opts.AnswerRenderer == nil {
		opts.AnswerRenderer = func(input string) string { return input }
	}

	return opts
}

func validateServiceOptions(opts *Options) error {
	if opts == nil {
		return nil
	}

	if err := validateUserFacingModelAliases(normalizeAllowedModels(opts.SessionAllowedModels)); err != nil {
		return fmt.Errorf("validate session allowed models: %w", err)
	}

	if !opts.StructuredOutputsEnabled {
		return nil
	}

	if len(opts.StructuredOutputSchema) == 0 {
		return errors.New("structured output schema is required when structured outputs are enabled")
	}

	if len(opts.StructuredOutputLawSchema) == 0 {
		return errors.New("structured output law schema is required when structured outputs are enabled")
	}

	if len(opts.StructuredOutputSimSchema) == 0 {
		return errors.New("structured output sim schema is required when structured outputs are enabled")
	}

	if opts.StructuredOutputRenderer == nil {
		return errors.New("structured output renderer is required when structured outputs are enabled")
	}

	return nil
}

func normalizeAllowedModels(models []string) []string {
	seen := make(map[string]struct{}, len(models))
	out := make([]string, 0, len(models))

	for _, model := range models {
		trimmed := strings.TrimSpace(model)
		if trimmed == "" {
			continue
		}

		key := strings.ToLower(trimmed)
		if _, ok := seen[key]; ok {
			continue
		}

		seen[key] = struct{}{}

		out = append(out, trimmed)
	}

	return out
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
