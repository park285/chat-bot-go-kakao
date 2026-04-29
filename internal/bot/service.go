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
	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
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
	sessions                sessionStore
	memory                  memoryContextClient
	memoryCapture           *MemoryCaptureCoordinator
	generator               generator
	imageGen                ImageGenerator
	irisClient              replier
	admin                   *adminChatController
	guard                   promptGuard
	messages                *messageprovider.Provider
	prompts                 *prompt.Store
	userTemplates           *prompt.UserTemplateStore
	hangang                 hangangReporter
	chatAnalytics           chatAnalyticsClient
	chatSummaryCursors      chatSummaryCursorStore
	metrics                 botMetrics
	generationTimeout       time.Duration
	imageGenerationTimeout  time.Duration
	streamGen               streamGenerator // nil이면 non-streaming fallback
	streamGenerationTimeout time.Duration   // CLIPROXY_STREAM_TIMEOUT (기본 3분)
	streamNotifyFirstDelay  time.Duration   // 1차 알림 (기본 10초)
	streamNotifySecondDelay time.Duration   // 2차 알림 (기본 40초)
	sessionAppendTimeout    time.Duration
	indexPool               captureTaskQueue
	indexLimiter            *rate.Limiter
	drawPool                captureTaskQueue
	simSessions             sessionStore
	simStates               simStateStore
	simSerializer           simStateSerializer
	simCheckpoints          simCheckpointStore
	simHistory              simHistoryStore
	logger                  *slog.Logger
	bannedUserIDs           map[string]struct{}
	imageQuotaExemptRooms   map[string]struct{}
	imageQuotaExemptUsers   map[string]struct{}
	imageThreadGraftReady   bool
	longTermMemoryEnabled   bool

	pendingImages               pendingImageRepository
	observedImages              observedImageRepository
	drawStates                  drawStateRepository
	userLocker                  userLocker
	imageCreator                imageCreator
	imageReplier                imageReplier
	profileLookup               profileLookupClient
	nicknameHistoryStore        NicknameHistoryStore
	quotaEnforcer               *QuotaEnforcer
	downloadImageFn             func(ctx context.Context, imageURL string) (*ImageDownloadResult, error)
	lawProvider                 *lawbot.Provider
	lawSystemPrompt             string
	lawStructuredSystemPrompt   string
	lawKeywordExtractionPrompt  string
	lawKeywordExtractionTimeout time.Duration
	lawNoResultsMsg             string
	answerRenderer              func(string) string
	structuredOutputsEnabled    bool
	structuredOutputSchema      map[string]any
	structuredOutputLawSchema   map[string]any
	structuredOutputSimSchema   map[string]any
	structuredOutputRenderer    structuredOutputRenderer
	markdownReplier             markdownReplier
	catalog                     sessionCatalog      // nil이면 세션 관리 비활성화
	metadataRepo                sessionMetadataRepo // nil이면 메타데이터 비활성화
	sessionMaxListSize          int                 // 세션 목록 최대 항목 수
	sessionMaxPinned            int                 // 핀 세션 최대 수 (기본 10)
	sessionAllowedModels        []string            // 허용 모델 목록 (빈 = 모델 선택 비활성화)
	defaultChatModel            string              // 시스템 기본 모델
	sessionTemperatureMin       float64             // 사용자 temperature 하한
	sessionTemperatureMax       float64             // 사용자 temperature 상한
}

type Options struct {
	GenerationTimeout           time.Duration
	ImageGenerationTimeout      time.Duration
	SessionAppendTimeout        time.Duration
	CaptureTimeout              time.Duration
	CaptureWorkers              int
	CaptureQueueSize            int
	DrawWorkers                 int
	DrawQueueSize               int
	CaptureRateLimit            float64
	CaptureRateBurst            int
	LongTermMemoryEnabled       bool
	BannedUserIDs               []string
	ImageQuotaExemptRoomIDs     []string
	ImageQuotaExemptUserIDs     []string
	ImageThreadGraftReady       bool
	SimSessionStore             sessionStore
	SimStateStore               simStateStore
	SimStateSerializer          simStateSerializer
	SimCheckpointStore          simCheckpointStore
	SimHistoryStore             simHistoryStore
	Hangang                     hangangReporter
	ChatAnalytics               chatAnalyticsClient
	ChatSummaryCursorStore      chatSummaryCursorStore
	ImageGen                    ImageGenerator
	ImageCreator                imageCreator
	ImageReplier                imageReplier
	ProfileLookup               profileLookupClient
	NicknameHistoryStore        NicknameHistoryStore
	PendingImageStore           pendingImageRepository
	ObservedImageStore          observedImageRepository
	DrawStateStore              drawStateRepository
	UserLocker                  userLocker
	Admin                       *AdminOptions
	QuotaEnforcer               *QuotaEnforcer
	LawProvider                 *lawbot.Provider
	LawSystemPrompt             string
	LawStructuredSystemPrompt   string
	LawKeywordExtractionPrompt  string
	LawKeywordExtractionTimeout time.Duration
	LawNoResultsMsg             string
	AnswerRenderer              func(string) string
	UserTemplateStore           *prompt.UserTemplateStore
	StructuredOutputsEnabled    bool
	StructuredOutputSchema      map[string]any
	StructuredOutputLawSchema   map[string]any
	StructuredOutputSimSchema   map[string]any
	StructuredOutputRenderer    structuredOutputRenderer
	MarkdownReplier             markdownReplier
	StreamGenerationTimeout     time.Duration
	StreamNotifyFirstDelay      time.Duration
	StreamNotifySecondDelay     time.Duration
	Catalog                     sessionCatalog      // nil이면 세션 관리 비활성화
	MetadataRepo                sessionMetadataRepo // nil이면 메타데이터 비활성화
	SessionMaxListSize          int                 // 세션 목록 최대 항목 수 (기본 20)
	SessionMaxPinned            int                 // 핀 세션 최대 수 (기본 10)
	SessionAllowedModels        []string            // 허용 모델 목록 (빈 = 모델 선택 비활성화)
	DefaultChatModel            string              // 시스템 기본 모델
	SessionTemperatureMin       float64             // 사용자 temperature 하한
	SessionTemperatureMax       float64             // 사용자 temperature 상한
}

// sessionCatalog는 세션 인덱스와 활성 포인터를 관리한다.
//
//nolint:interfacebloat // 세션 카탈로그는 현재 기능 경계를 그대로 반영한다.
type sessionCatalog interface {
	CreateSession(ctx context.Context, roomID, userID, threadID string) (session.SessionRef, error)
	DeleteSession(ctx context.Context, roomID, userID, sessionID string) error
	ListSessions(ctx context.Context, roomID, userID string, limit int) ([]session.SessionRef, error)
	GetActiveSession(ctx context.Context, roomID, userID string) (string, error)
	SetActiveSession(ctx context.Context, roomID, userID, sessionID string) error
	MigrateLegacySession(ctx context.Context, roomID, threadID, userID string) (session.SessionRef, error)
	PinSession(ctx context.Context, sessionID string) error
	UnpinSession(ctx context.Context, sessionID string) error
}

// sessionMetadataRepo는 세션 메타데이터를 조회한다.
//
//nolint:interfacebloat // 세션 메타데이터 저장소는 현재 기능 경계를 그대로 반영한다.
type sessionMetadataRepo interface {
	GetBySessionIDs(ctx context.Context, sessionIDs []string) ([]session.SessionMetadata, error)
	GetBySeq(ctx context.Context, roomID, userID string, seq int) (*session.SessionMetadata, error)
	Upsert(ctx context.Context, meta *session.SessionMetadata) error
	Delete(ctx context.Context, sessionID string) error
	SetPinned(ctx context.Context, sessionID string, pinned bool) error
	CountPinned(ctx context.Context, roomID, userID string) (int, error)
	NextSeq(ctx context.Context, roomID, userID string) (int, error)
	ResetTurnCount(ctx context.Context, sessionID string) error
	IncrementTurnCount(ctx context.Context, sessionID, preview string) error
	UpdateSummary(ctx context.Context, sessionID, summary string) error
	UpdateModel(ctx context.Context, sessionID, model string) error
	UpdateTemperature(ctx context.Context, sessionID string, temperature *float64) error
}

type messageContext struct {
	roomID             string
	threadID           string   // Iris reply용 실제 webhook thread
	activeSessionID    string   // 세션 연산용 session_id (resolveActiveSession 결과)
	activeThreadID     string   // 세션의 origin thread (메모리 연속성)
	sessionModel       string   // 세션별 모델 오버라이드 (빈 = 기본값)
	sessionTemperature *float64 // 세션별 temperature 오버라이드 (nil = 기본값)
	threadScope        int
	observedThreadID   string
	chatLogID          string
	roomType           string
	roomLinkID         string
	userID             string
	memoryEnabled      bool
}

type sessionStoreKeys struct {
	roomID   string
	threadID string
	userID   string
}

func (m *messageContext) sessionKeyArgs() sessionStoreKeys {
	if m.activeSessionID != "" {
		return sessionStoreKeys{roomID: m.activeSessionID}
	}

	return sessionStoreKeys{
		roomID:   m.roomID,
		threadID: m.sessionThreadKey(),
		userID:   m.userID,
	}
}

// captureThreadID는 메모리 캡처에 사용할 thread ID를 반환한다.
// 세션의 origin thread (activeThreadID)가 있으면 사용, 없으면 webhook thread를 사용한다.
func (m *messageContext) captureThreadID() string {
	if m.activeThreadID != "" {
		return m.activeThreadID
	}

	return m.sessionThreadKey()
}

func (m *messageContext) sessionThreadKey() string {
	if m == nil {
		return ""
	}

	return strings.TrimSpace(m.threadID)
}

type commandHandler func(*Service, context.Context, *messageContext, ParsedCommand)

type replyPolicy struct {
	failureLog     string
	observeSuccess func(botMetrics)
	observeFailure func(botMetrics)
}

var commandHandlers = map[CommandKind]commandHandler{
	CommandAskUsage:          (*Service).handleAskUsageCommand,
	CommandAsk:               (*Service).handleAskCommand,
	CommandAskImage:          (*Service).handleAskImageCommand,
	CommandAskImageTip:       (*Service).handleAskImageTipCommand,
	CommandDrawImage:         (*Service).handleDrawImageCommand,
	CommandDrawImageTip:      (*Service).handleDrawImageTipCommand,
	CommandProfile:           (*Service).handleProfileCommand,
	CommandProfileTip:        (*Service).handleProfileTipCommand,
	CommandWho:               (*Service).handleWhoCommand,
	CommandWhoTip:            (*Service).handleWhoTipCommand,
	CommandSim:               (*Service).handleSimHelpCommand,
	CommandSimStart:          (*Service).handleSimStartCommand,
	CommandSimAction:         (*Service).handleSimActionCommand,
	CommandSimSave:           (*Service).handleSimSaveCommand,
	CommandSimResume:         (*Service).handleSimResumeCommand,
	CommandSimReset:          (*Service).handleSimResetCommand,
	CommandReset:             (*Service).handleResetCommand,
	CommandResetMemory:       (*Service).handleResetMemoryCommand,
	CommandMemoryOff:         (*Service).handleMemoryOffCommand,
	CommandMemoryOn:          (*Service).handleMemoryOnCommand,
	CommandHangang:           (*Service).handleHangangCommand,
	CommandChatSummary:       (*Service).handleChatSummaryCommand,
	CommandChatVolume:        (*Service).handleChatVolumeCommand,
	CommandLaw:               (*Service).handleLawCommand,
	CommandLawTip:            (*Service).handleLawTipCommand,
	CommandConvert:           (*Service).handleConvertCommand,
	CommandConvertTip:        (*Service).handleConvertTipCommand,
	CommandAdmin:             (*Service).handleAdminCommand,
	CommandSessionList:       (*Service).handleSessionListCommand,
	CommandSessionLoad:       (*Service).handleSessionLoadCommand,
	CommandSessionNew:        (*Service).handleSessionNewCommand,
	CommandSessionDelete:     (*Service).handleSessionDeleteCommand,
	CommandSessionPin:        (*Service).handleSessionPinCommand,
	CommandSessionUnpin:      (*Service).handleSessionUnpinCommand,
	CommandSessionModel:      (*Service).handleSessionModelCommand,
	CommandSessionModelSet:   (*Service).handleSessionModelSetCommand,
	CommandSessionModelReset: (*Service).handleSessionModelResetCommand,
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

	return buildService(
		sessions,
		memoryService,
		publisher,
		generator,
		irisClient,
		guard,
		messages,
		prompts,
		opts,
		logger,
		metricSet,
		limiter,
		pool,
		drawPool,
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

//nolint:funlen,maintidx // 서비스 와이어링 literal은 의존성 그룹을 한곳에서 드러내는 편이 읽기 쉽다.
func buildService(
	sessions sessionStore,
	memoryService memoryContextClient,
	publisher capturePublisher,
	generator generator,
	irisClient replier,
	guard promptGuard,
	messages *messageprovider.Provider,
	prompts *prompt.Store,
	opts *Options,
	logger *slog.Logger,
	metrics botMetrics,
	limiter *rate.Limiter,
	pool captureTaskQueue,
	drawPool captureTaskQueue,
) *Service {
	return &Service{
		sessions:                    sessions,
		memory:                      memoryService,
		generator:                   generator,
		imageGen:                    opts.ImageGen,
		irisClient:                  irisClient,
		admin:                       newAdminChatController(opts.Admin),
		guard:                       guard,
		messages:                    messages,
		prompts:                     prompts,
		userTemplates:               opts.UserTemplateStore,
		hangang:                     opts.Hangang,
		chatAnalytics:               opts.ChatAnalytics,
		chatSummaryCursors:          opts.ChatSummaryCursorStore,
		metrics:                     metrics,
		generationTimeout:           opts.GenerationTimeout,
		imageGenerationTimeout:      opts.ImageGenerationTimeout,
		streamGen:                   resolveStreamGenerator(generator),
		streamGenerationTimeout:     defaults.PositiveDuration(opts.StreamGenerationTimeout, 3*time.Minute),
		streamNotifyFirstDelay:      defaults.PositiveDuration(opts.StreamNotifyFirstDelay, 10*time.Second),
		streamNotifySecondDelay:     defaults.PositiveDuration(opts.StreamNotifySecondDelay, 40*time.Second),
		sessionAppendTimeout:        opts.SessionAppendTimeout,
		indexPool:                   pool,
		indexLimiter:                limiter,
		drawPool:                    drawPool,
		simSessions:                 opts.SimSessionStore,
		simStates:                   opts.SimStateStore,
		simSerializer:               opts.SimStateSerializer,
		simCheckpoints:              opts.SimCheckpointStore,
		simHistory:                  opts.SimHistoryStore,
		logger:                      logger,
		bannedUserIDs:               normalizeUserIDSet(opts.BannedUserIDs),
		imageQuotaExemptRooms:       normalizeRoomIDSet(opts.ImageQuotaExemptRoomIDs),
		imageQuotaExemptUsers:       normalizeUserIDSet(opts.ImageQuotaExemptUserIDs),
		imageThreadGraftReady:       opts.ImageThreadGraftReady,
		longTermMemoryEnabled:       opts.LongTermMemoryEnabled,
		pendingImages:               opts.PendingImageStore,
		observedImages:              opts.ObservedImageStore,
		drawStates:                  opts.DrawStateStore,
		userLocker:                  opts.UserLocker,
		imageCreator:                opts.ImageCreator,
		imageReplier:                opts.ImageReplier,
		profileLookup:               opts.ProfileLookup,
		nicknameHistoryStore:        opts.NicknameHistoryStore,
		quotaEnforcer:               opts.QuotaEnforcer,
		downloadImageFn:             downloadImage,
		lawProvider:                 opts.LawProvider,
		lawSystemPrompt:             opts.LawSystemPrompt,
		lawStructuredSystemPrompt:   opts.LawStructuredSystemPrompt,
		lawKeywordExtractionPrompt:  opts.LawKeywordExtractionPrompt,
		lawKeywordExtractionTimeout: opts.LawKeywordExtractionTimeout,
		lawNoResultsMsg:             opts.LawNoResultsMsg,
		answerRenderer:              opts.AnswerRenderer,
		structuredOutputsEnabled:    opts.StructuredOutputsEnabled,
		structuredOutputSchema:      opts.StructuredOutputSchema,
		structuredOutputLawSchema:   opts.StructuredOutputLawSchema,
		structuredOutputSimSchema:   opts.StructuredOutputSimSchema,
		structuredOutputRenderer:    opts.StructuredOutputRenderer,
		markdownReplier:             opts.MarkdownReplier,
		memoryCapture:               newMemoryCaptureCoordinatorIfEnabled(opts.LongTermMemoryEnabled, publisher, opts.CaptureTimeout, pool, limiter, logger, metrics),
		catalog:                     opts.Catalog,
		metadataRepo:                opts.MetadataRepo,
		sessionMaxListSize:          defaultSessionMaxListSize(opts.SessionMaxListSize),
		sessionMaxPinned:            defaultSessionMaxPinned(opts.SessionMaxPinned),
		sessionAllowedModels:        opts.SessionAllowedModels,
		defaultChatModel:            strings.TrimSpace(opts.DefaultChatModel),
		sessionTemperatureMin:       opts.SessionTemperatureMin,
		sessionTemperatureMax:       opts.SessionTemperatureMax,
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
	opts.ImageGenerationTimeout = defaults.PositiveDuration(opts.ImageGenerationTimeout, opts.GenerationTimeout)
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
