package bot

import (
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/abuse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/adminchat"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/emoticon"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/longtext"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

type serviceCoreDeps struct {
	sessions        sessionStore
	userPreferences userPreferencesStore
	generator       generator
	irisClient      replier
	guard           promptGuard
	messages        *messageprovider.Provider
	prompts         *prompt.Store
	metrics         botMetrics
	logger          *slog.Logger
}

func newServiceCoreDeps(
	sessions sessionStore,
	preferences userPreferencesStore,
	generator generator,
	irisClient replier,
	guard promptGuard,
	messages *messageprovider.Provider,
	prompts *prompt.Store,
	metrics botMetrics,
	logger *slog.Logger,
) *serviceCoreDeps {
	return &serviceCoreDeps{
		sessions:        sessions,
		userPreferences: preferences,
		generator:       generator,
		irisClient:      irisClient,
		guard:           guard,
		messages:        messages,
		prompts:         prompts,
		metrics:         metrics,
		logger:          logger,
	}
}

type serviceAsyncDeps struct {
	commandPool     managedTaskQueue
	drawPool        managedTaskQueue
	chatSummaryPool managedTaskQueue
}

func newServiceAsyncDeps(
	commandPool managedTaskQueue,
	drawPool managedTaskQueue,
	chatSummaryPool managedTaskQueue,
) *serviceAsyncDeps {
	return &serviceAsyncDeps{
		commandPool:     commandPool,
		drawPool:        drawPool,
		chatSummaryPool: chatSummaryPool,
	}
}

type serviceCommandDeps struct {
	hangang             hangangReporter
	emoticons           *emoticon.Store
	emoticonRateLimiter *emoticon.UserRateLimiter
	stockCards          StockCardGenerator
	chatAnalytics       chatstats.Analytics
	chatSummaryCursors  chatstats.CursorStore
	longText            longtext.Resolver
	admin               *adminchat.Chat
}

type serviceSafetyDeps struct {
	userLocker userlock.Locker
	escalation abuse.Tracker
}

func newServiceCommandDeps(opts *Options) serviceCommandDeps {
	emoticonStore := opts.Emoticons
	if emoticonStore == nil {
		emoticonStore = emoticon.NewStore("")
	}

	emoticonLimiter := opts.EmoticonRateLimiter
	if emoticonLimiter == nil {
		emoticonLimiter = emoticon.NewUserRateLimiter(emoticon.DefaultUserRateLimit, emoticon.DefaultUserRateWindow)
	}

	return serviceCommandDeps{
		hangang:             opts.Hangang,
		emoticons:           emoticonStore,
		emoticonRateLimiter: emoticonLimiter,
		stockCards:          opts.StockCards,
		chatAnalytics:       opts.ChatAnalytics,
		chatSummaryCursors:  opts.ChatSummaryCursorStore,
		longText:            longtext.Resolver{Events: opts.ChatAnalytics, Client: media.ImageHTTPClient},
		admin:               adminchat.NewChat(opts.Admin),
	}
}

func newServiceSafetyDeps(opts *Options) serviceSafetyDeps {
	return serviceSafetyDeps{
		userLocker: opts.UserLocker,
		escalation: opts.EscalationTracker,
	}
}
