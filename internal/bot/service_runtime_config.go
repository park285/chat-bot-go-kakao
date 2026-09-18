package bot

import (
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile/designated"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
)

type serviceRuntimeConfig struct {
	generationTimeout            time.Duration
	imageVisionTimeout           time.Duration
	imageVisionMinBudget         time.Duration
	imageVisionModel             string
	workerPolicy                 managedWorkerPolicy
	streamGen                    streamGenerator
	streamGenerationTimeout      time.Duration
	streamNotifyFirstDelay       time.Duration
	streamNotifySecondDelay      time.Duration
	sessionAppendTimeout         time.Duration
	lawKeywordExtractionTimeout  time.Duration
	bannedUserIDs                map[string]struct{}
	bannedRoomIDs                map[string]struct{}
	designatedUserNames          map[string]map[string]string
	designatedNameIndex          designated.Index
	nicknameHistoryDisplayLimits map[string]map[string]int
	imageQuotaExemptRooms        map[string]struct{}
	imageQuotaExemptUsers        map[string]struct{}
	imageThreadGraftReady        bool
	nativeWebSearchEnabled       bool
	webSearchGrounder            websearch.Grounder
	webSearchGroundingTimeout    time.Duration
}

type managedWorkerPolicy struct {
	commandMaxQueueAge        time.Duration
	commandCleanupTimeout     time.Duration
	commandAskJobTimeout      time.Duration
	commandImageJobTimeout    time.Duration
	commandLawJobTimeout      time.Duration
	commandSimJobTimeout      time.Duration
	commandStockJobTimeout    time.Duration
	drawJobTimeout            time.Duration
	drawMaxQueueAge           time.Duration
	drawCleanupTimeout        time.Duration
	chatSummaryJobTimeout     time.Duration
	chatSummaryMaxQueueAge    time.Duration
	chatSummaryCleanupTimeout time.Duration
}

func newServiceRuntimeConfig(opts *Options, generator generator) *serviceRuntimeConfig {
	designatedUserNames := normalizeRoomScopedUserNames(opts.DesignatedUserNames)
	designatedNameIndex, _ := designated.Build(designatedUserNames)

	return &serviceRuntimeConfig{
		generationTimeout:    opts.GenerationTimeout,
		imageVisionTimeout:   opts.ImageVisionTimeout,
		imageVisionMinBudget: opts.ImageVisionMinBudget,
		imageVisionModel:     strings.TrimSpace(opts.ImageVisionModel),
		workerPolicy: managedWorkerPolicy{
			commandMaxQueueAge:        opts.CommandMaxQueueAge,
			commandCleanupTimeout:     opts.CommandCleanupTimeout,
			commandAskJobTimeout:      opts.CommandAskJobTimeout,
			commandImageJobTimeout:    opts.CommandImageJobTimeout,
			commandLawJobTimeout:      opts.CommandLawJobTimeout,
			commandSimJobTimeout:      opts.CommandSimJobTimeout,
			commandStockJobTimeout:    opts.CommandStockJobTimeout,
			drawJobTimeout:            opts.DrawJobTimeout,
			drawMaxQueueAge:           opts.DrawMaxQueueAge,
			drawCleanupTimeout:        opts.DrawCleanupTimeout,
			chatSummaryJobTimeout:     opts.ChatSummaryJobTimeout,
			chatSummaryMaxQueueAge:    opts.ChatSummaryMaxQueueAge,
			chatSummaryCleanupTimeout: opts.ChatSummaryCleanupTimeout,
		},
		streamGen:                    resolveStreamGenerator(generator),
		streamGenerationTimeout:      positiveDuration(opts.StreamGenerationTimeout, 3*time.Minute),
		streamNotifyFirstDelay:       positiveDuration(opts.StreamNotifyFirstDelay, 10*time.Second),
		streamNotifySecondDelay:      positiveDuration(opts.StreamNotifySecondDelay, 40*time.Second),
		sessionAppendTimeout:         opts.SessionAppendTimeout,
		lawKeywordExtractionTimeout:  opts.LawKeywordExtractionTimeout,
		bannedUserIDs:                normalizeUserIDSet(opts.BannedUserIDs),
		bannedRoomIDs:                normalizeRoomIDSet(opts.BannedRoomIDs),
		designatedUserNames:          designatedUserNames,
		designatedNameIndex:          designatedNameIndex,
		nicknameHistoryDisplayLimits: normalizeRoomScopedUserIntMap(opts.NicknameHistoryDisplayLimits),
		imageQuotaExemptRooms:        normalizeRoomIDSet(opts.ImageQuotaExemptRoomIDs),
		imageQuotaExemptUsers:        normalizeUserIDSet(opts.ImageQuotaExemptUserIDs),
		imageThreadGraftReady:        opts.ImageThreadGraftReady,
		nativeWebSearchEnabled:       opts.NativeWebSearchEnabled,
		webSearchGrounder:            opts.WebSearchGrounder,
		webSearchGroundingTimeout:    opts.webSearchGroundingBudget(),
	}
}
