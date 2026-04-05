//nolint:wsl_v5 // 서비스 오케스트레이션은 단계별 흐름을 인접하게 둔다.
package bot

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	"errors"
	"fmt"
	"log/slog"
	"reflect"
	"strconv"
	"strings"
	"sync"
	"time"
	"unicode/utf8"

	"golang.org/x/time/rate"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/defaults"
	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/security"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

type sessionStore interface {
	Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error)
	AppendTurnPair(ctx context.Context, roomID, threadID, userID, prompt, answer string) error
	AppendTurnPairManaged(ctx context.Context, sessionID, roomID, userID, prompt, answer string) error
	Reset(ctx context.Context, roomID, threadID, userID string) error
}

type memoryContextClient interface {
	LoadContext(ctx context.Context, roomID, threadID, userID, query string) (MemoryContext, error)
	ResetMemory(ctx context.Context, roomID, userID string) error
	IsMemoryEnabled(ctx context.Context, userID string) (bool, error)
	SetMemoryEnabled(ctx context.Context, userID string, enabled bool) error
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
	Complete(ctx context.Context, req cliproxy.CompletionRequest) (string, error)
}

type streamGenerator interface {
	CompleteStream(ctx context.Context, req cliproxy.CompletionRequest, onFirstToken cliproxy.FirstTokenFunc) (string, error)
}

type ImageGenerator interface {
	CompleteWithImage(ctx context.Context, req cliproxy.ImageCompletionRequest) (string, error)
}

type DrawImageResult struct {
	Text      string
	ImageData []byte
	MIMEType  string
}

type imageCreator interface {
	GenerateImage(ctx context.Context, prompt, systemInstruction string) (*DrawImageResult, error)
}

type imageReplier interface {
	SendImageReply(ctx context.Context, command ImageReplyCommand) error
}

type markdownReplier interface {
	SendMarkdownReply(ctx context.Context, command MarkdownReplyCommand) error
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
	hangang                 hangangReporter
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
	simSessions             sessionStore
	simStates               simStateStore
	simSerializer           simStateSerializer
	simCheckpoints          simCheckpointStore
	simHistory              simHistoryStore
	logger                  *slog.Logger
	bannedUserIDs           map[string]struct{}
	imageQuotaExemptRooms   map[string]struct{}
	imageThreadGraftReady   bool
	longTermMemoryEnabled   bool

	pendingImages               pendingImageRepository
	userLocker                  userLocker
	imageCreator                imageCreator
	imageReplier                imageReplier
	quotaEnforcer               *QuotaEnforcer
	downloadImageFn             func(ctx context.Context, imageURL string) (*ImageDownloadResult, error)
	lawProvider                 *lawbot.Provider
	lawSystemPrompt             string
	lawKeywordExtractionPrompt  string
	lawKeywordExtractionTimeout time.Duration
	lawNoResultsMsg             string
	answerRenderer              func(string) string
	markdownReplier             markdownReplier
	compressor                  *session.Compressor // nil이면 압축 비활성화
	summaryPool                 summaryTaskQueue    // 비동기 압축 worker pool
	catalog                     sessionCatalog      // nil이면 세션 관리 비활성화
	metadataRepo                sessionMetadataRepo // nil이면 메타데이터 비활성화
	sessionMaxListSize          int                 // 세션 목록 최대 항목 수
	sessionMaxPinned            int                 // 핀 세션 최대 수 (기본 10)
	sessionAllowedModels        []string            // 허용 모델 목록 (빈 = 모델 선택 비활성화)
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
	CaptureRateLimit            float64
	CaptureRateBurst            int
	LongTermMemoryEnabled       bool
	BannedUserIDs               []string
	ImageQuotaExemptRoomIDs     []string
	ImageThreadGraftReady       bool
	SimSessionStore             sessionStore
	SimStateStore               simStateStore
	SimStateSerializer          simStateSerializer
	SimCheckpointStore          simCheckpointStore
	SimHistoryStore             simHistoryStore
	Hangang                     hangangReporter
	ImageGen                    ImageGenerator
	ImageCreator                imageCreator
	ImageReplier                imageReplier
	PendingImageStore           pendingImageRepository
	UserLocker                  userLocker
	Admin                       *AdminOptions
	QuotaEnforcer               *QuotaEnforcer
	LawProvider                 *lawbot.Provider
	LawSystemPrompt             string
	LawKeywordExtractionPrompt  string
	LawKeywordExtractionTimeout time.Duration
	LawNoResultsMsg             string
	AnswerRenderer              func(string) string
	MarkdownReplier             markdownReplier
	StreamGenerationTimeout     time.Duration
	StreamNotifyFirstDelay      time.Duration
	StreamNotifySecondDelay     time.Duration
	Compressor                  *session.Compressor // nil이면 압축 비활성화
	SummaryWorkers              int
	SummaryQueueSize            int
	Catalog                     sessionCatalog      // nil이면 세션 관리 비활성화
	MetadataRepo                sessionMetadataRepo // nil이면 메타데이터 비활성화
	SessionMaxListSize          int                 // 세션 목록 최대 항목 수 (기본 20)
	SessionMaxPinned            int                 // 핀 세션 최대 수 (기본 10)
	SessionAllowedModels        []string            // 허용 모델 목록 (빈 = 모델 선택 비활성화)
	SessionTemperatureMin       float64             // 사용자 temperature 하한
	SessionTemperatureMax       float64             // 사용자 temperature 상한
}

// sessionCatalog는 세션 인덱스와 활성 포인터를 관리한다.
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
type sessionMetadataRepo interface {
	GetBySessionIDs(ctx context.Context, sessionIDs []string) ([]session.SessionMetadata, error)
	GetBySeq(ctx context.Context, roomID, userID string, seq int) (*session.SessionMetadata, error)
	Upsert(ctx context.Context, meta session.SessionMetadata) error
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
	threadID           string   // 원래 webhook thread (reply용)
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

// sessionKeyArgs는 세션 저장소 호출에 사용할 key 인자 3-tuple을 반환한다.
// activeSessionID가 결정되었으면 session_id 단독 키, 아니면 레거시 room:thread:user 키.
func (m *messageContext) sessionKeyArgs() (roomID, threadID, userID string) {
	if m.activeSessionID != "" {
		return m.activeSessionID, "", ""
	}

	return m.roomID, m.threadID, m.userID
}

// captureThreadID는 메모리 캡처에 사용할 thread ID를 반환한다.
// 세션의 origin thread (activeThreadID)가 있으면 사용, 없으면 webhook threadID.
func (m *messageContext) captureThreadID() string {
	if m.activeThreadID != "" {
		return m.activeThreadID
	}

	return m.threadID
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
	CommandSessionTempSet:    (*Service).handleSessionTempSetCommand,
}

//nolint:funlen,maintidx // 생성자는 의존성 와이어링이 길고 복잡해질 수밖에 없다.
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

	if isNilDependency(sessions) || isNilDependency(memoryService) || isNilDependency(publisher) || isNilDependency(generator) || isNilDependency(irisClient) || isNilDependency(guard) || isNilDependency(messages) || isNilDependency(prompts) {
		return nil, errors.New("bot service dependencies must not be nil")
	}

	opts = withDefaultOptions(opts)

	var sg streamGenerator
	if impl, ok := generator.(streamGenerator); ok {
		sg = impl
	}

	metricSet := newBotMetrics(metrics)
	limiter := newCaptureLimiter(opts)
	pool := newCapturePool(opts)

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
		hangang:                     opts.Hangang,
		metrics:                     metricSet,
		generationTimeout:           opts.GenerationTimeout,
		imageGenerationTimeout:      opts.ImageGenerationTimeout,
		streamGen:                   sg,
		streamGenerationTimeout:     defaults.PositiveDuration(opts.StreamGenerationTimeout, 3*time.Minute),
		streamNotifyFirstDelay:      defaults.PositiveDuration(opts.StreamNotifyFirstDelay, 10*time.Second),
		streamNotifySecondDelay:     defaults.PositiveDuration(opts.StreamNotifySecondDelay, 40*time.Second),
		sessionAppendTimeout:        opts.SessionAppendTimeout,
		indexPool:                   pool,
		indexLimiter:                limiter,
		simSessions:                 opts.SimSessionStore,
		simStates:                   opts.SimStateStore,
		simSerializer:               opts.SimStateSerializer,
		simCheckpoints:              opts.SimCheckpointStore,
		simHistory:                  opts.SimHistoryStore,
		logger:                      logger,
		bannedUserIDs:               normalizeUserIDSet(opts.BannedUserIDs),
		imageQuotaExemptRooms:       normalizeRoomIDSet(opts.ImageQuotaExemptRoomIDs),
		imageThreadGraftReady:       opts.ImageThreadGraftReady,
		longTermMemoryEnabled:       opts.LongTermMemoryEnabled,
		pendingImages:               opts.PendingImageStore,
		userLocker:                  opts.UserLocker,
		imageCreator:                opts.ImageCreator,
		imageReplier:                opts.ImageReplier,
		quotaEnforcer:               opts.QuotaEnforcer,
		downloadImageFn:             downloadImage,
		lawProvider:                 opts.LawProvider,
		lawSystemPrompt:             opts.LawSystemPrompt,
		lawKeywordExtractionPrompt:  opts.LawKeywordExtractionPrompt,
		lawKeywordExtractionTimeout: opts.LawKeywordExtractionTimeout,
		lawNoResultsMsg:             opts.LawNoResultsMsg,
		answerRenderer:              opts.AnswerRenderer,
		markdownReplier:             opts.MarkdownReplier,
		memoryCapture:               newMemoryCaptureCoordinatorIfEnabled(opts.LongTermMemoryEnabled, publisher, opts.CaptureTimeout, pool, limiter, logger, metrics),
		compressor:                  opts.Compressor,
		summaryPool:                 newSummaryPoolOrNoop(opts),
		catalog:                     opts.Catalog,
		metadataRepo:                opts.MetadataRepo,
		sessionMaxListSize:          defaultSessionMaxListSize(opts.SessionMaxListSize),
		sessionMaxPinned:            defaultSessionMaxPinned(opts.SessionMaxPinned),
		sessionAllowedModels:        opts.SessionAllowedModels,
		sessionTemperatureMin:       opts.SessionTemperatureMin,
		sessionTemperatureMax:       opts.SessionTemperatureMax,
	}, nil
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

func newSummaryPoolOrNoop(opts *Options) summaryTaskQueue {
	if opts.Compressor == nil || opts.SummaryWorkers <= 0 {
		return noopSummaryQueue{}
	}

	return newSummaryPool(opts.SummaryWorkers, opts.SummaryQueueSize)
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
	opts.CaptureRateBurst = defaults.PositiveInt(opts.CaptureRateBurst, 1)
	if opts.PendingImageStore == nil {
		opts.PendingImageStore = newInMemoryPendingImageStore()
	}

	if opts.UserLocker == nil {
		opts.UserLocker = newInMemoryUserLocker()
	}

	if opts.AnswerRenderer == nil {
		opts.AnswerRenderer = func(input string) string { return input }
	}

	return opts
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
	if s == nil {
		return nil
	}

	if s.indexPool != nil {
		s.indexPool.StopAndWait()
	}

	if s.summaryPool != nil {
		s.summaryPool.StopAndWait()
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

	if imageURL := extractImageURL(msg); imageURL != "" {
		s.handleIncomingImage(ctx, msg, imageURL)

		return
	}

	parsed := ParseCommand(msg.Text)
	meta := messageContextFromIncoming(msg)

	if s.logger != nil {
		attrs := []any{
			slog.String("room", meta.roomID),
			slog.String("thread_id", meta.threadID),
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

		s.logger.Info("bot_message_received", attrs...)
	}

	if !parsed.Accepted {
		s.observeIgnoredCommand()
		return
	}

	handler, ok := commandHandlers[parsed.Kind]
	if !ok {
		s.observeIgnoredCommand()
		return
	}

	handler(s, ctx, meta, parsed)
}

func (s *Service) handleAskUsageCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	s.metrics.ObserveBotAskAccepted()

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.usage"), replyPolicy{
		failureLog: "send usage message failed",
		observeSuccess: func(metrics botMetrics) {
			metrics.ObserveBotUsageReply()
		},
	})
}

func (s *Service) handleAskCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	// 활성 세션 결정: session lock으로 보호하여 동시 resolve가 세션을 이중 생성하는 것을 방지한다.
	// session lock은 resolve 직후 해제하여 ask 실행 중 세션 변경 명령을 막지 않는다.
	if !s.resolveActiveSessionUnderLock(ctx, meta) {
		return
	}

	// 스트리밍 가능 시 streamGenerationTimeout(3분), 아니면 기존 generationTimeout
	lockTimeout := s.generationTimeout
	if s.streamGen != nil {
		lockTimeout = s.streamGenerationTimeout
	}

	// resolveActiveSession 이후 ask 락 획득 (activeSessionID 기반)
	release, ok := s.acquireUserLock(ctx, meta, userLockScopeAsk, lockTimeout+userLockSlack)
	if !ok {
		return
	}

	defer release()
	s.metrics.ObserveBotAskAccepted()

	s.handleAsk(ctx, meta, parsed.Prompt)
}

// resolveActiveSessionUnderLock은 session lock을 잡고 activeSession을 결정한 뒤 즉시 해제한다.
// 동시 resolve가 세션을 이중 생성하는 race를 방지한다.
func (s *Service) resolveActiveSessionUnderLock(ctx context.Context, meta *messageContext) bool {
	if s.catalog == nil {
		return true // 세션 관리 비활성화 — lock 불필요
	}

	releaseSession, ok := s.acquireUserLock(ctx, meta, userLockScopeSession, sessionResolveLockTimeout)
	if !ok {
		return false
	}

	err := s.resolveActiveSession(ctx, meta)
	releaseSession() // resolve 직후 즉시 해제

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

func (s *Service) handleResetCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	// 세션 관리 활성화 시 resolve + ask lock으로 진행 중인 질문 완료를 대기한다.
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

func (s *Service) handleResetMemoryCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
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

// acquireAskLockForMutation은 파괴적 세션 변경(reset/delete) 전에 대상 세션의 ask lock을 획득한다.
// 진행 중인 질문이 완료된 후 변경이 실행되도록 보장한다.
// activeSessionID가 비어 있으면 (레거시) lock 없이 noop release를 반환한다.
func (s *Service) acquireAskLockForMutation(ctx context.Context, meta *messageContext) func() {
	if meta.activeSessionID == "" {
		return func() {} // 레거시: session 기반 ask lock 불필요
	}

	release, ok := s.acquireUserLock(ctx, meta, userLockScopeAsk, sessionLockTimeout+userLockSlack)
	if !ok {
		return nil
	}

	return release
}

func (s *Service) handleMemoryOffCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	s.handleMemoryToggle(ctx, meta, false)
}

func (s *Service) handleMemoryOnCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	s.handleMemoryToggle(ctx, meta, true)
}

func (s *Service) handleMemoryToggle(ctx context.Context, meta *messageContext, enable bool) {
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

func (s *Service) handleAdminCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	s.handleAdmin(ctx, meta, parsed.Admin)
}

func (s *Service) observeIgnoredCommand() {
	s.metrics.ObserveBotIgnored()
}

const userLockSlack = 15 * time.Second

// sessionResolveLockTimeout은 resolveActiveSession의 session lock TTL이다.
// resolve 자체는 짧은 연산이므로 5초면 충분하다.
const sessionResolveLockTimeout = 5 * time.Second

//nolint:funlen,maintidx // 락 획득/경합/실패/해제 정책을 한 함수에 묶어 계약을 분명히 유지한다.
func (s *Service) acquireUserLock(ctx context.Context, meta *messageContext, scope userLockScope, ttl time.Duration) (func(), bool) {
	key, err := resolveUserLockKey(meta, scope)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("bot_user_lock_key_unavailable",
				slog.String("room", meta.roomID),
				slog.String("user_id", meta.userID),
				slog.String("thread_id", meta.threadID),
				slog.String("scope", string(scope)),
				slog.Any("error", err),
			)
		}

		s.sendReplyWithPolicy(ctx, meta,
			s.messages.Get("bot.errors.generation_failed"),
			replyPolicy{failureLog: "send user-lock failure message failed"},
		)

		return nil, false
	}

	handle, ok, err := s.userLocker.Acquire(ctx, key, defaults.PositiveDuration(ttl, time.Minute))
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("bot_user_lock_acquire_failed",
				slog.String("room", meta.roomID),
				slog.String("user_id", meta.userID),
				slog.String("thread_id", meta.threadID),
				slog.String("key", key),
				slog.String("scope", string(scope)),
				slog.Any("error", err),
			)
		}

		s.sendReplyWithPolicy(ctx, meta,
			s.messages.Get("bot.errors.generation_failed"),
			replyPolicy{failureLog: "send user-lock failure message failed"},
		)

		return nil, false
	}

	if !ok {
		s.metrics.ObserveBotAlreadyProcessing()

		if s.logger != nil {
			s.logger.Info("bot_ask_rejected_already_processing",
				slog.String("room", meta.roomID),
				slog.String("user_id", meta.userID),
				slog.String("thread_id", meta.threadID),
				slog.String("scope", string(scope)),
			)
		}

		s.sendReplyWithPolicy(ctx, meta,
			s.messages.Get("bot.errors.already_processing"),
			replyPolicy{failureLog: "send already-processing message failed"},
		)

		return nil, false
	}

	return func() {
		releaseCtx, cancel := withDetachedTimeout(ctx, time.Second)
		defer cancel()

		if releaseErr := handle.Release(releaseCtx); releaseErr != nil && s.logger != nil {
			s.logger.Warn("bot_user_lock_release_failed",
				slog.String("room", meta.roomID),
				slog.String("user_id", meta.userID),
				slog.String("thread_id", meta.threadID),
				slog.String("key", key),
				slog.String("scope", string(scope)),
				slog.Any("error", releaseErr),
			)
		}
	}, true
}

// generateFunc는 조립된 메시지로 답변을 생성한다.
type generateFunc func(ctx context.Context, messages []cliproxy.Message) (string, error)

func (s *Service) runAnswerPipeline(
	ctx context.Context,
	meta *messageContext,
	promptText string,
	commandKind CommandKind,
	generationTimeout time.Duration,
	generate generateFunc,
) {
	if err := s.guard.EnsureSafeFrom(promptText, "user_prompt"); err != nil {
		s.handleGuardFailure(ctx, meta, err)

		return
	}

	s.logAnswerPipelineStage(meta, commandKind, "start", nil)

	s.resolveMemoryPreference(ctx, meta, commandKind)

	composer := newPromptComposer(s.prompts, s.guard, s.logger)

	messages, err := s.composeAnswerMessages(ctx, meta, promptText, commandKind, composer)
	if err != nil {
		s.handleComposeError(ctx, meta, composer, err)

		return
	}

	answer, err := s.generateAnswer(ctx, meta, promptText, commandKind, generationTimeout, messages, generate)
	if err != nil {
		return
	}

	answer = s.renderAnswerOutput(answer)

	if err := validateGeneratedAnswer(answer); err != nil {
		s.handleAnswerBlocked(ctx, meta, err)

		return
	}

	if !s.sendAnswerAndLog(ctx, meta, commandKind, answer) {
		return
	}

	s.finalizeAnswer(ctx, meta, promptText, answer)
}

// resolveActiveSession은 활성 세션을 결정하여 meta에 세팅한다.
// catalog가 nil이면 기존 threadID 흐름을 유지한다 (레거시 호환).
func (s *Service) resolveActiveSession(ctx context.Context, meta *messageContext) error {
	if s.catalog == nil {
		return nil
	}

	sessionID, err := s.resolveOrMigrateSession(ctx, meta)
	if err != nil {
		return fmt.Errorf("resolve active session: %w", err)
	}

	meta.activeSessionID = sessionID
	s.loadSessionThreadFromMetadata(ctx, meta, sessionID)

	return nil
}

// resolveOrMigrateSession은 활성 포인터를 조회하고, 없으면 레거시 마이그레이션/새 세션을 생성한다.
func (s *Service) resolveOrMigrateSession(ctx context.Context, meta *messageContext) (string, error) {
	sessionID, err := s.catalog.GetActiveSession(ctx, meta.roomID, meta.userID)
	if err != nil && s.logger != nil {
		s.logger.Warn("get_active_session_failed", slog.Any("error", err))
	}

	if sessionID != "" {
		return sessionID, nil
	}

	ref, migrateErr := s.catalog.MigrateLegacySession(ctx, meta.roomID, meta.threadID, meta.userID)
	if migrateErr != nil {
		return "", fmt.Errorf("migrate legacy session: %w", migrateErr)
	}

	return ref.SessionID, nil
}

// loadSessionThreadFromMetadata는 메타데이터에서 origin threadID + model/temperature를 로드하여 meta에 세팅한다.
func (s *Service) loadSessionThreadFromMetadata(ctx context.Context, meta *messageContext, sessionID string) {
	if s.metadataRepo != nil {
		metas, metaErr := s.metadataRepo.GetBySessionIDs(ctx, []string{sessionID})
		if metaErr == nil && len(metas) > 0 {
			if metas[0].ThreadID != "" {
				meta.activeThreadID = metas[0].ThreadID
			}

			meta.sessionModel = metas[0].Model
			meta.sessionTemperature = metas[0].Temperature
		}
	}

	// activeThreadID가 비어 있으면 현재 webhook threadID 사용
	if meta.activeThreadID == "" {
		meta.activeThreadID = meta.threadID
	}
}

func (s *Service) handleAsk(ctx context.Context, meta *messageContext, promptText string) {
	timeout := s.generationTimeout
	if s.streamGen != nil {
		timeout = s.streamGenerationTimeout
	}

	s.runAnswerPipeline(ctx, meta, promptText, CommandAsk, timeout,
		func(ctx context.Context, messages []cliproxy.Message) (string, error) {
			req := cliproxy.CompletionRequest{
				Messages:       messages,
				CacheKey:       promptCacheKey(meta),
				AllowWebSearch: true,
				Model:          meta.sessionModel,
				Temperature:    meta.sessionTemperature,
			}

			// 스트리밍 미지원 → 기존 경로
			if s.streamGen == nil {
				return s.generator.Complete(ctx, req)
			}

			// 스트리밍 + 알림 goroutine
			doneCh := make(chan struct{})
			go s.runStreamNotifiers(ctx, meta, doneCh)

			answer, err := s.streamGen.CompleteStream(ctx, req, nil)
			close(doneCh)

			if err != nil {
				return "", fmt.Errorf("streaming generation: %w", err)
			}

			return answer, nil
		})
}

func (s *Service) runStreamNotifiers(ctx context.Context, meta *messageContext, doneCh <-chan struct{}) {
	// 1차 알림
	firstTimer := time.NewTimer(s.streamNotifyFirstDelay)
	defer firstTimer.Stop()

	select {
	case <-firstTimer.C:
		select {
		case <-doneCh:
			return // 타이머와 doneCh 동시 발생 시 doneCh 우선
		default:
		}

		s.maybeSendNotify(ctx, meta, "bot.notify.progress")
	case <-doneCh:
		return
	case <-ctx.Done():
		return
	}

	remaining := s.streamNotifySecondDelay - s.streamNotifyFirstDelay
	secondTimer := time.NewTimer(remaining)
	defer secondTimer.Stop()

	select {
	case <-secondTimer.C:
		select {
		case <-doneCh:
			return
		default:
		}

		s.maybeSendNotify(ctx, meta, "bot.notify.progress_extended")
	case <-doneCh:
		return
	case <-ctx.Done():
		return
	}
}

func (s *Service) maybeSendNotify(ctx context.Context, meta *messageContext, msgKey string) {
	if ctx.Err() != nil {
		s.logNotifyEvent(meta, msgKey, "skipped_ctx_done")
		return
	}

	if s.sendReplyWithPolicy(ctx, meta, s.messages.Get(msgKey),
		replyPolicy{failureLog: "send stream notify failed"}) {
		s.logNotifyEvent(meta, msgKey, "sent")
	} else {
		s.logNotifyEvent(meta, msgKey, "send_failed")
	}
}

func (s *Service) logNotifyEvent(meta *messageContext, msgKey, event string) {
	if s.logger == nil {
		return
	}
	s.logger.Debug("stream_notify",
		slog.String("room", meta.roomID),
		slog.String("user_id", meta.userID),
		slog.String("msg_key", msgKey),
		slog.String("event", event))
}

//nolint:gocognit,gocyclo // 세션 로드 + 압축 + 메모리 로드를 병렬로 처리하여 복잡도가 높다.
func (s *Service) loadPromptInputs(ctx context.Context, meta *messageContext, promptText string) (session.Session, MemoryContext) {
	loadCtx, cancel := s.newDependencyContext(ctx)
	defer cancel()

	var (
		wg           sync.WaitGroup
		sessionState session.Session
		contextBlock MemoryContext
		loadErr      error
		memoryErr    error
	)

	wg.Go(func() {
		// activeSessionID가 결정되었으면 session_id 기반 키, 아니면 레거시
		sRoom, sThread, sUser := meta.sessionKeyArgs()
		sessionState, loadErr = s.sessions.Load(loadCtx, sRoom, sThread, sUser)
		if loadErr != nil || s.compressor == nil {
			return
		}

		// 압축이 필요할 수 있으면 사용자에게 사전 알림 (캐시 히트 시 빠르게 끝남)
		if s.compressor.NeedsCompression(len(sessionState.Turns)) {
			s.sendReplyWithPolicy(loadCtx, meta, s.messages.Get("bot.session.compressing"),
				replyPolicy{failureLog: "send compressing notify failed"})
		}

		compressed, didCompress, compressErr := s.compressor.MaybeCompress(loadCtx, sRoom, sThread, sUser, sessionState.Turns)
		if compressErr != nil {
			if s.logger != nil {
				s.logger.Warn("session_compress_failed", slog.Any("error", compressErr))
			}

			return
		}

		sessionState = compressed

		// 압축 성공 시 메타데이터 summary 영속 (best-effort)
		if didCompress && meta.activeSessionID != "" && s.metadataRepo != nil && compressed.Summary != "" {
			if summaryErr := s.metadataRepo.UpdateSummary(loadCtx, meta.activeSessionID, compressed.Summary); summaryErr != nil && s.logger != nil {
				s.logger.Warn("session_metadata_summary_update_failed", slog.Any("error", summaryErr), slog.String("session_id", meta.activeSessionID))
			}
		}
	})

	if meta.memoryEnabled {
		wg.Go(func() {
			// 메모리는 origin thread 기준 (대화 연속성 유지)
			captureThread := meta.captureThreadID()
			contextBlock, memoryErr = s.memory.LoadContext(loadCtx, meta.roomID, captureThread, meta.userID, promptText)
		})
	}

	wg.Wait()

	if loadErr != nil && s.logger != nil {
		s.logger.Warn("session_load_failed", slog.Any("error", loadErr))
	}

	if memoryErr != nil && s.logger != nil {
		s.logger.Warn("memory_context_load_failed", slog.Any("error", memoryErr))
	}

	return sessionState, contextBlock
}

func (s *Service) resolveMemoryPreference(ctx context.Context, meta *messageContext, commandKind CommandKind) {
	meta.memoryEnabled = false

	if !s.longTermMemoryEnabled {
		s.logAnswerPipelineStage(meta, commandKind, "memory_globally_disabled", nil)
		return
	}

	prefCtx, prefCancel := s.newDependencyContext(ctx)
	defer prefCancel()

	prefStartedAt := time.Now()

	enabled, prefErr := s.memory.IsMemoryEnabled(prefCtx, meta.userID)
	if prefErr != nil {
		s.logAnswerPipelineStage(meta, commandKind, "memory_preference_failed", []any{
			slog.Duration("elapsed", time.Since(prefStartedAt)),
			slog.Any("error", prefErr),
		})

		if s.logger != nil {
			s.logger.Warn("memory_preference_check_failed", slog.Any("error", prefErr), slog.String("user_id", meta.userID))
		}

		return
	}

	meta.memoryEnabled = enabled
	s.logAnswerPipelineStage(meta, commandKind, "memory_preference_loaded", []any{
		slog.Duration("elapsed", time.Since(prefStartedAt)),
		slog.Bool("memory_enabled", enabled),
	})
}

func (s *Service) composeAnswerMessages(
	ctx context.Context,
	meta *messageContext,
	promptText string,
	commandKind CommandKind,
	composer *promptComposer,
) ([]cliproxy.Message, error) {
	loadStartedAt := time.Now()
	sessionState, contextBlock := s.loadPromptInputs(ctx, meta, promptText)
	s.logAnswerPipelineStage(meta, commandKind, "prompt_inputs_loaded", []any{
		slog.Duration("elapsed", time.Since(loadStartedAt)),
		slog.Int("session_turns", len(sessionState.Turns)),
		slog.Int("memory_hits", len(contextBlock.PersonalHits)),
		slog.Int("memory_records", len(contextBlock.PersonalRecords)),
	})

	composeStartedAt := time.Now()

	messages, err := composer.Compose(
		sessionState,
		contextBlock.PersonalHits,
		contextBlock.PersonalRecords,
		promptText,
	)
	if err != nil {
		return nil, fmt.Errorf("compose answer messages: %w", err)
	}

	s.logAnswerPipelineStage(meta, commandKind, "prompt_composed", []any{
		slog.Duration("elapsed", time.Since(composeStartedAt)),
		slog.Int("message_count", len(messages)),
	})

	return messages, nil
}

func (s *Service) executeGenerate(
	ctx context.Context,
	messages []cliproxy.Message,
	generate generateFunc,
) (string, error) {
	type generationResult struct {
		answer string
		err    error
	}

	resultCh := make(chan generationResult, 1)

	go func() {
		answer, err := generate(ctx, messages)
		resultCh <- generationResult{answer: answer, err: err}
	}()

	select {
	case <-ctx.Done():
		return "", fmt.Errorf("generation context done: %w", ctx.Err())
	case result := <-resultCh:
		return result.answer, result.err
	}
}

func (s *Service) generateAnswer(
	ctx context.Context,
	meta *messageContext,
	promptText string,
	commandKind CommandKind,
	generationTimeout time.Duration,
	messages []cliproxy.Message,
	generate generateFunc,
) (string, error) {
	generationCtx, cancel := s.newGenerationContext(ctx, generationTimeout)
	defer cancel()

	generateStartedAt := time.Now()

	s.logAnswerPipelineStage(meta, commandKind, "generation_started", []any{
		slog.Duration("generation_timeout", generationTimeout),
	})

	answer, err := s.executeGenerate(generationCtx, messages, generate)
	if err != nil {
		s.logAnswerPipelineStage(meta, commandKind, "generation_failed", []any{
			slog.Duration("elapsed", time.Since(generateStartedAt)),
			slog.Any("error", err),
		})

		s.handleGenerationError(ctx, meta, promptText, generationTimeout, err)

		return "", fmt.Errorf("generate answer: %w", err)
	}

	s.logAnswerPipelineStage(meta, commandKind, "generation_succeeded", []any{
		slog.Duration("elapsed", time.Since(generateStartedAt)),
		slog.Int("answer_length", utf8.RuneCountInString(strings.TrimSpace(answer))),
	})

	return answer, nil
}

func (s *Service) sendAnswerAndLog(ctx context.Context, meta *messageContext, commandKind CommandKind, answer string) bool {
	sendStartedAt := time.Now()

	if !s.sendAnswer(ctx, meta, answer) {
		s.logAnswerPipelineStage(meta, commandKind, "reply_failed", []any{
			slog.Duration("elapsed", time.Since(sendStartedAt)),
		})

		return false
	}

	s.logAnswerPipelineStage(meta, commandKind, "reply_sent", []any{
		slog.Duration("elapsed", time.Since(sendStartedAt)),
	})

	return true
}

func (s *Service) newDependencyContext(ctx context.Context) (context.Context, context.CancelFunc) {
	timeout := 10 * time.Second

	if s.generationTimeout > 0 && s.generationTimeout < timeout {
		timeout = s.generationTimeout
	}

	return withDetachedTimeout(ctx, timeout)
}

func (s *Service) handleComposeError(ctx context.Context, meta *messageContext, composer *promptComposer, err error) {
	if cause := composer.validationCause(err); cause != nil {
		s.handleGuardFailure(ctx, meta, cause)
		return
	}

	s.metrics.ObserveBotTemplateFailure()

	if s.logger != nil {
		s.logger.Error("prompt_build_failed", slog.Any("error", err))
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.template_failed"), replyPolicy{failureLog: "send template failure message failed"})
}

func (s *Service) sendAnswer(ctx context.Context, meta *messageContext, answer string) bool {
	return s.sendMarkdownReplyWithPolicy(ctx, meta, answer, replyPolicy{
		failureLog: "send answer failed",
		observeSuccess: func(metrics botMetrics) {
			metrics.ObserveBotAnswerReply()
		},
		observeFailure: func(metrics botMetrics) {
			metrics.ObserveBotReplyFailure()
		},
	})
}

func (s *Service) renderAnswerOutput(answer string) string {
	if s == nil || s.answerRenderer == nil {
		return answer
	}

	return s.answerRenderer(answer)
}

//nolint:gocyclo // 관리형/레거시 분기 + 메타데이터 갱신 + 캡처 enqueue가 한 곳에 모인다.
func (s *Service) finalizeAnswer(ctx context.Context, meta *messageContext, promptText, answer string) {
	appendCtx, cancel := s.newSessionAppendContext(ctx)
	defer cancel()

	// 관리형 세션이면 Lua 기반 원자적 append (인덱스 갱신 + pinned EXPIRE skip)
	// 레거시이면 기존 DoMulti 기반 append
	var appendErr error
	if meta.activeSessionID != "" {
		appendErr = s.sessions.AppendTurnPairManaged(appendCtx, meta.activeSessionID, meta.roomID, meta.userID, promptText, answer)
	} else {
		sRoom, sThread, sUser := meta.sessionKeyArgs()
		appendErr = s.sessions.AppendTurnPair(appendCtx, sRoom, sThread, sUser, promptText, answer)
	}

	if appendErr != nil && s.logger != nil {
		s.logger.Warn("session_append_failed", slog.Any("error", appendErr))
	}

	// 관리형 세션이면 메타데이터 turn_count + preview 갱신 (best-effort)
	if meta.activeSessionID != "" && s.metadataRepo != nil && appendErr == nil {
		if incrErr := s.metadataRepo.IncrementTurnCount(appendCtx, meta.activeSessionID, promptText); incrErr != nil && s.logger != nil {
			s.logger.Warn("session_metadata_incr_failed", slog.Any("error", incrErr), slog.String("session_id", meta.activeSessionID))
		}
	}

	// Background 압축 pre-computation: 다음 요청에서 캐시 히트되도록 미리 압축한다.
	if appendErr == nil && s.compressor != nil {
		s.submitBackgroundCompression(meta) //nolint:contextcheck // 백그라운드 작업은 별도 context를 사용한다.
	}

	// 메모리 캡처는 origin thread 기준 (대화 연속성)
	if s.memoryCapture != nil && meta.memoryEnabled {
		s.memoryCapture.Enqueue(ctx, meta.roomID, meta.userID, meta.captureThreadID(), promptText, answer)
	}
}

// submitBackgroundCompression은 summaryPool에 background 압축 작업을 제출한다.
// 다음 요청 시 캐시 히트로 동기 압축을 생략할 수 있도록 미리 압축한다.
//
//nolint:gocognit,gocyclo // 백그라운드 작업이므로 context.Background()를 의도적으로 사용한다.
func (s *Service) submitBackgroundCompression(meta *messageContext) {
	sRoom, sThread, sUser := meta.sessionKeyArgs()
	sessionID := meta.activeSessionID
	logger := s.logger

	submitted := s.summaryPool.TrySubmit(func() {
		bgCtx, bgCancel := context.WithTimeout(context.Background(), 30*time.Second)
		defer bgCancel()

		sess, loadErr := s.sessions.Load(bgCtx, sRoom, sThread, sUser)
		if loadErr != nil {
			if logger != nil {
				logger.Debug("bg_compress_load_failed", slog.Any("error", loadErr))
			}

			return
		}

		compressed, didCompress, compressErr := s.compressor.MaybeCompress(bgCtx, sRoom, sThread, sUser, sess.Turns)
		if compressErr != nil {
			if logger != nil {
				logger.Debug("bg_compress_failed", slog.Any("error", compressErr))
			}

			return
		}

		// 압축 성공 시 메타데이터 summary 영속 (best-effort)
		if didCompress && sessionID != "" && s.metadataRepo != nil && compressed.Summary != "" {
			if summaryErr := s.metadataRepo.UpdateSummary(bgCtx, sessionID, compressed.Summary); summaryErr != nil && logger != nil {
				logger.Debug("bg_compress_metadata_update_failed", slog.Any("error", summaryErr))
			}
		}
	})

	if !submitted && logger != nil {
		logger.Debug("bg_compress_submit_dropped")
	}
}

func (s *Service) newGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	return withDetachedTimeout(ctx, timeout)
}

func (s *Service) newSessionAppendContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return withDetachedTimeout(ctx, s.sessionAppendTimeout)
}

func (s *Service) handleGenerationError(ctx context.Context, meta *messageContext, promptText string, generationTimeout time.Duration, err error) {
	s.metrics.ObserveBotGenerationFailure()

	if s.logger != nil {
		attrs := []any{
			slog.Any("error", err),
			slog.String("room", meta.roomID),
			slog.String("thread_id", meta.threadID),
			slog.String("user_id", meta.userID),
			slog.String("failure_class", classifyGenerationError(err)),
			slog.Duration("generation_timeout", generationTimeout),
			slog.Int("question_length", utf8.RuneCountInString(strings.TrimSpace(promptText))),
			slog.String("question_hash", hashForLog(promptText)),
		}

		attrs = appendRequestTimeoutRemaining(ctx, attrs)
		s.logger.Error("generation_failed", attrs...)
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{failureLog: "send failure message failed"})
}

func (s *Service) logAnswerPipelineStage(meta *messageContext, commandKind CommandKind, stage string, extra []any) {
	if s == nil || s.logger == nil {
		return
	}

	attrs := []any{
		slog.String("room", meta.roomID),
		slog.String("thread_id", meta.threadID),
		slog.String("user_id", meta.userID),
		slog.String("command_kind", string(commandKind)),
		slog.String("stage", stage),
	}

	if len(extra) > 0 {
		attrs = append(attrs, extra...)
	}

	s.logger.Debug("answer_pipeline_stage", attrs...)
}

func (s *Service) handleAnswerBlocked(ctx context.Context, meta *messageContext, err error) {
	s.metrics.ObserveBotSafetyBlocked()

	if s.logger != nil {
		s.logger.Warn("answer_output_blocked", slog.Any("error", err), slog.String("room", meta.roomID))
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.answer_blocked"), replyPolicy{failureLog: "send answer blocked message failed"})
}

func (s *Service) handleReset(ctx context.Context, meta *messageContext) {
	if err := s.resetSession(ctx, meta); err != nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.session_reset_failed"), replyPolicy{failureLog: "send session reset failure message failed"})
		return
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.reset.done"), replyPolicy{failureLog: "send session reset message failed"})
}

func (s *Service) handleResetMemory(ctx context.Context, meta *messageContext) {
	if err := s.resetSession(ctx, meta); err != nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.session_reset_failed"), replyPolicy{failureLog: "send session reset failure message failed"})
		return
	}

	if !s.longTermMemoryEnabled {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.reset.done"), replyPolicy{failureLog: "send session reset message failed"})
		return
	}

	if err := s.memory.ResetMemory(ctx, meta.roomID, meta.userID); err != nil {
		if s.logger != nil {
			s.logger.Warn("memory_reset_failed",
				slog.Any("error", err),
				slog.String("room", meta.roomID),
				slog.String("user_id", meta.userID),
			)
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.memory_reset_failed"), replyPolicy{failureLog: "send memory reset failure message failed"})

		return
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.reset.memory_done"), replyPolicy{failureLog: "send memory reset message failed"})
}

func (s *Service) resetSession(ctx context.Context, meta *messageContext) error {
	sRoom, sThread, sUser := meta.sessionKeyArgs()
	if err := s.sessions.Reset(ctx, sRoom, sThread, sUser); err != nil {
		if s.logger != nil {
			s.logger.Warn("session_reset_failed", slog.Any("error", err), slog.String("room", meta.roomID))
		}

		return fmt.Errorf("reset session store: %w", err)
	}

	// 세션 관리 활성화 시 메타데이터 turn_count + summary 리셋 (best-effort)
	if meta.activeSessionID != "" && s.metadataRepo != nil {
		if resetErr := s.metadataRepo.ResetTurnCount(ctx, meta.activeSessionID); resetErr != nil && s.logger != nil {
			s.logger.Warn("session_metadata_reset_failed", slog.Any("error", resetErr), slog.String("session_id", meta.activeSessionID))
		}
	}

	return nil
}

func (s *Service) handleGuardFailure(ctx context.Context, meta *messageContext, err error) {
	var blocked *security.BlockedError
	if errors.As(err, &blocked) {
		s.metrics.ObserveBotSafetyBlocked()

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.safety_blocked"), replyPolicy{failureLog: "send safety block message failed"})

		return
	}

	s.metrics.ObserveBotTemplateFailure()

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.template_failed"), replyPolicy{failureLog: "send guard failure message failed"})
}

func (s *Service) sendReplyWithPolicy(ctx context.Context, meta *messageContext, message string, policy replyPolicy) bool {
	return s.applyReplyPolicy(s.sendReply(ctx, meta, message), meta, policy)
}

func (s *Service) sendMarkdownReplyWithPolicy(ctx context.Context, meta *messageContext, markdown string, policy replyPolicy) bool {
	return s.applyReplyPolicy(s.sendMarkdownReply(ctx, meta, markdown), meta, policy)
}

func (s *Service) applyReplyPolicy(err error, meta *messageContext, policy replyPolicy) bool {
	if err == nil {
		if policy.observeSuccess != nil {
			policy.observeSuccess(s.metrics)
		}

		return true
	}

	if policy.observeFailure != nil {
		policy.observeFailure(s.metrics)
	}

	if s.logger == nil {
		return false
	}

	failureLog := policy.failureLog
	if failureLog == "" {
		failureLog = "send reply failed"
	}

	s.logger.Error(failureLog, slog.Any("error", err), slog.String("room", meta.roomID))

	return false
}

func appendRequestTimeoutRemaining(ctx context.Context, attrs []any) []any {
	if ctx == nil {
		return attrs
	}

	deadline, ok := ctx.Deadline()
	if !ok {
		return attrs
	}

	return append(attrs, slog.Duration("request_timeout_remaining", time.Until(deadline)))
}

func (s *Service) sendReply(ctx context.Context, meta *messageContext, message string) error {
	replyCtx := replyContext(ctx)
	if err := s.irisClient.SendReply(replyCtx, replyCommand(meta, message)); err != nil {
		return fmt.Errorf("send iris reply: %w", err)
	}

	return nil
}

func (s *Service) sendMarkdownReply(ctx context.Context, meta *messageContext, markdown string) error {
	if s.markdownReplier == nil {
		if err := s.sendReply(ctx, meta, markdown); err != nil {
			return fmt.Errorf("send markdown reply fallback: %w", err)
		}

		return nil
	}

	replyCtx := replyContext(ctx)

	cmd := MarkdownReplyCommand{Markdown: markdown}
	if meta != nil {
		cmd.RoomID = meta.roomID
		cmd.ThreadID = meta.threadID
		cmd.ThreadScope = meta.threadScope
	}

	if err := s.markdownReplier.SendMarkdownReply(replyCtx, cmd); err != nil {
		return fmt.Errorf("send iris markdown reply: %w", err)
	}

	return nil
}

func replyContext(ctx context.Context) context.Context {
	return context.WithoutCancel(ctx)
}

func messageContextFromIncoming(msg *IncomingMessage) *messageContext {
	if msg == nil {
		return &messageContext{}
	}

	meta := &messageContext{
		roomID:           strings.TrimSpace(msg.RoomID),
		userID:           strings.TrimSpace(msg.UserID),
		chatLogID:        strings.TrimSpace(msg.ChatLogID),
		roomType:         strings.TrimSpace(msg.RoomType),
		roomLinkID:       strings.TrimSpace(msg.RoomLinkID),
		threadID:         strings.TrimSpace(msg.ThreadID),
		observedThreadID: strings.TrimSpace(msg.ThreadID),
	}

	if msg.ThreadScope > 0 {
		meta.threadScope = msg.ThreadScope
	}

	if meta.chatLogID == "" && meta.threadID == "" && meta.userID == "" && meta.roomID == "" {
		return meta
	}

	if meta.threadID == "" && meta.chatLogID != "" && isOpenChat(meta) {
		meta.threadID = meta.chatLogID
		if meta.threadScope == 0 {
			meta.threadScope = 2
		}
	}

	return meta
}

func replyCommand(meta *messageContext, message string) ReplyCommand {
	if meta == nil {
		return ReplyCommand{Message: message}
	}

	return ReplyCommand{
		RoomID:      meta.roomID,
		Message:     message,
		ThreadID:    meta.threadID,
		ThreadScope: meta.threadScope,
	}
}

func isOpenChat(meta *messageContext) bool {
	if strings.EqualFold(strings.TrimSpace(meta.roomType), "OD") {
		return true
	}

	return strings.TrimSpace(meta.roomLinkID) != ""
}

func normalizeUserIDSet(userIDs []string) map[string]struct{} {
	return normalizeStringSet(userIDs)
}

func normalizeStringSet(values []string) map[string]struct{} {
	if len(values) == 0 {
		return nil
	}

	out := make(map[string]struct{}, len(values))
	for _, value := range values {
		normalized := strings.TrimSpace(value)
		if normalized == "" {
			continue
		}

		out[normalized] = struct{}{}
	}

	if len(out) == 0 {
		return nil
	}

	return out
}

func normalizeRoomIDSet(roomIDs []string) map[string]struct{} {
	return normalizeStringSet(roomIDs)
}

func (s *Service) isBannedUser(meta *messageContext) bool {
	if s == nil || len(s.bannedUserIDs) == 0 {
		return false
	}

	_, ok := s.bannedUserIDs[strings.TrimSpace(meta.userID)]

	return ok
}

func (s *Service) isImageQuotaExemptRoom(meta *messageContext) bool {
	if s == nil || len(s.imageQuotaExemptRooms) == 0 || meta == nil {
		return false
	}

	_, ok := s.imageQuotaExemptRooms[strings.TrimSpace(meta.roomID)]

	return ok
}

// rejectIfBanned는 차단된 사용자이면 무시 메트릭을 기록하고 true를 반환한다.
func (s *Service) rejectIfBanned(meta *messageContext) bool {
	if !s.isBannedUser(meta) {
		return false
	}

	s.observeIgnoredCommand()
	s.logBannedUser(meta)

	return true
}

func (s *Service) skipThreadedImageIfGraftNotReady(meta *messageContext) bool {
	if s.imageThreadGraftReady {
		return false
	}

	if meta.threadID == "" {
		return false
	}

	if s.logger != nil {
		s.logger.Info(
			"draw_skipped_graft_not_ready",
			slog.String("room", meta.roomID),
			slog.String("thread_id", meta.threadID),
		)
	}

	return true
}

func (s *Service) logBannedUser(meta *messageContext) {
	if s == nil || s.logger == nil {
		return
	}

	s.logger.Info(
		"bot_ask_rejected_banned_user",
		slog.String("room", meta.roomID),
		slog.String("user_id", meta.userID),
		slog.String("room_type", meta.roomType),
		slog.String("room_link_id", meta.roomLinkID),
	)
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

func promptCacheKey(meta *messageContext) string {
	// activeSessionID가 있으면 세션 기반 캐시 키 (세션 + 모델 + temperature 단위)
	if meta.activeSessionID != "" {
		parts := []string{meta.activeSessionID}
		if meta.sessionModel != "" {
			parts = append(parts, meta.sessionModel)
		}

		if meta.sessionTemperature != nil {
			parts = append(parts, strconv.FormatFloat(*meta.sessionTemperature, 'g', -1, 64))
		}

		return "kakao:" + truncatedHash(strings.Join(parts, ":"))
	}

	// 레거시: room + thread + user 기반 캐시 키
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

	return "kakao:" + truncatedHash(strings.Join(filtered, ":"))
}

func truncatedHash(input string) string {
	const maxHexChars = 32

	sum := hashForLog(input)
	if len(sum) <= maxHexChars {
		return sum
	}

	return sum[:maxHexChars]
}
