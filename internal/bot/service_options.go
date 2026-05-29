package bot

import (
	"errors"
	"fmt"
	"reflect"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sessioncmd"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
	"github.com/kapu/chat-bot-go-kakao/internal/defaults"
	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

type Options struct {
	AsyncOptions
	SimOptions
	ImageOptions
	LawOptions
	SessionManagementOptions
	StructuredOutputOptions
	StreamOptions

	GenerationTimeout       time.Duration
	ImageVisionTimeout      time.Duration
	ImageVisionMinBudget    time.Duration
	SessionAppendTimeout    time.Duration
	LongTermMemoryEnabled   bool
	BannedUserIDs           []string
	ImageQuotaExemptRoomIDs []string
	ImageQuotaExemptUserIDs []string
	Hangang                 hangangReporter
	ChatAnalytics           chatAnalyticsClient
	ChatSummaryCursorStore  chatSummaryCursorStore
	UserLocker              userLocker
	ProfileLookup           profile.LookupClient
	NicknameHistoryStore    profile.NicknameHistoryStore
	QuotaEnforcer           *quota.Enforcer
	Admin                   *AdminOptions
	AnswerRenderer          func(string) string
	UserTemplateStore       *prompt.UserTemplateStore
	MarkdownReplier         markdownReplier
}

type AsyncOptions struct {
	CaptureTimeout       time.Duration
	CaptureWorkers       int
	CaptureQueueSize     int
	CaptureRateLimit     float64
	CaptureRateBurst     int
	CommandWorkers       int
	CommandQueueSize     int
	ChatSummaryWorkers   int
	ChatSummaryQueueSize int
	DrawWorkers          int
	DrawQueueSize        int
}

type SimOptions struct {
	SimSessionStore    sessionStore
	SimStateStore      simStateStore
	SimStateSerializer simStateSerializer
	SimCheckpointStore simCheckpointStore
	SimHistoryStore    simHistoryStore
}

type ImageOptions struct {
	ImageGen              ImageGenerator
	ImageCreator          imageCreator
	ImageReplier          imageReplier
	PendingImageStore     image.PendingRepository
	ObservedImageStore    image.ObservedRepository
	DrawStateStore        drawStateRepository
	ImageThreadGraftReady bool
}

type LawOptions struct {
	LawProvider                 *lawbot.Provider
	LawSystemPrompt             string
	LawStructuredSystemPrompt   string
	LawKeywordExtractionPrompt  string
	LawKeywordExtractionTimeout time.Duration
	LawNoResultsMsg             string
}

type SessionManagementOptions struct {
	Catalog               sessionCatalog      // nil이면 세션 관리 비활성화
	MetadataRepo          sessionMetadataRepo // nil이면 메타데이터 비활성화
	SessionMaxListSize    int                 // 세션 목록 최대 항목 수 (기본 20)
	SessionMaxPinned      int                 // 핀 세션 최대 수 (기본 10)
	SessionAllowedModels  []string            // 허용 모델 목록 (빈 = 모델 선택 비활성화)
	DefaultChatModel      string              // 시스템 기본 모델
	SessionTemperatureMin float64             // 사용자 temperature 하한
	SessionTemperatureMax float64             // 사용자 temperature 상한
}

type StructuredOutputOptions struct {
	StructuredOutputsEnabled  bool
	StructuredOutputSchema    map[string]any
	StructuredOutputLawSchema map[string]any
	StructuredOutputSimSchema map[string]any
	StructuredOutputRenderer  structuredOutputRenderer
}

type StreamOptions struct {
	StreamGenerationTimeout time.Duration
	StreamNotifyFirstDelay  time.Duration
	StreamNotifySecondDelay time.Duration
}

func withDefaultOptions(opts *Options) *Options {
	if opts == nil {
		opts = &Options{}
	}

	opts.AsyncOptions.CaptureTimeout = defaults.PositiveDuration(opts.AsyncOptions.CaptureTimeout, 20*time.Second)
	opts.GenerationTimeout = defaults.PositiveDuration(opts.GenerationTimeout, 45*time.Second)
	opts.ImageVisionTimeout = defaults.PositiveDuration(opts.ImageVisionTimeout, 90*time.Second)
	opts.ImageVisionMinBudget = defaults.PositiveDuration(opts.ImageVisionMinBudget, 30*time.Second)
	opts.SessionAppendTimeout = defaults.PositiveDuration(opts.SessionAppendTimeout, 3*time.Second)
	opts.LawOptions.LawKeywordExtractionTimeout = defaults.PositiveDuration(opts.LawOptions.LawKeywordExtractionTimeout, opts.GenerationTimeout)
	opts.AsyncOptions.CaptureWorkers = defaults.PositiveInt(opts.AsyncOptions.CaptureWorkers, 4)
	opts.AsyncOptions.CaptureQueueSize = defaults.PositiveInt(opts.AsyncOptions.CaptureQueueSize, 256)
	opts.AsyncOptions.CommandWorkers = defaults.PositiveInt(opts.AsyncOptions.CommandWorkers, 4)
	opts.AsyncOptions.CommandQueueSize = defaults.PositiveInt(opts.AsyncOptions.CommandQueueSize, 128)
	opts.AsyncOptions.ChatSummaryWorkers = defaults.PositiveInt(opts.AsyncOptions.ChatSummaryWorkers, 4)
	opts.AsyncOptions.ChatSummaryQueueSize = defaults.PositiveInt(opts.AsyncOptions.ChatSummaryQueueSize, 64)
	opts.AsyncOptions.DrawWorkers = defaults.PositiveInt(opts.AsyncOptions.DrawWorkers, 2)
	opts.AsyncOptions.DrawQueueSize = defaults.PositiveInt(opts.AsyncOptions.DrawQueueSize, 32)
	opts.AsyncOptions.CaptureRateBurst = defaults.PositiveInt(opts.AsyncOptions.CaptureRateBurst, 1)

	if opts.ImageOptions.PendingImageStore == nil {
		opts.ImageOptions.PendingImageStore = newInMemoryPendingImageStore()
	}

	if opts.ImageOptions.ObservedImageStore == nil {
		opts.ImageOptions.ObservedImageStore = newInMemoryObservedImageStore()
	}

	if opts.ImageOptions.DrawStateStore == nil {
		opts.ImageOptions.DrawStateStore = newInMemoryDrawStateStore()
	}

	if opts.ChatSummaryCursorStore == nil {
		opts.ChatSummaryCursorStore = newInMemoryChatSummaryCursorStore()
	}

	if opts.UserLocker == nil {
		opts.UserLocker = userlock.NewInMemoryLocker()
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

	if err := sessioncmd.ValidateUserFacingModelAliases(normalizeAllowedModels(opts.SessionManagementOptions.SessionAllowedModels)); err != nil {
		return fmt.Errorf("validate session allowed models: %w", err)
	}

	if !opts.StructuredOutputOptions.StructuredOutputsEnabled {
		return nil
	}

	if len(opts.StructuredOutputOptions.StructuredOutputSchema) == 0 {
		return errors.New("structured output schema is required when structured outputs are enabled")
	}

	if len(opts.StructuredOutputOptions.StructuredOutputLawSchema) == 0 {
		return errors.New("structured output law schema is required when structured outputs are enabled")
	}

	if len(opts.StructuredOutputOptions.StructuredOutputSimSchema) == 0 {
		return errors.New("structured output sim schema is required when structured outputs are enabled")
	}

	if opts.StructuredOutputOptions.StructuredOutputRenderer == nil {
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
