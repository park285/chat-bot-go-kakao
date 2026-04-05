package app

import (
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/plaintext"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

func buildBotRuntime(in *botBuildInput) (builtBotRuntime, error) {
	clients, err := buildBoundaryClients(in)
	if err != nil {
		return builtBotRuntime{}, fmt.Errorf("build boundary clients: %w", err)
	}

	replies, err := buildReplyRuntime(in, clients.IrisClient)
	if err != nil {
		return builtBotRuntime{}, fmt.Errorf("build reply runtime: %w", err)
	}

	images, err := buildImageRuntime(in)
	if err != nil {
		return builtBotRuntime{}, fmt.Errorf("build image runtime: %w", err)
	}

	sim := buildSimStores(in)
	adminRuntime := buildAdminRuntime(in, clients.MemoryClient, clients.IrisClient)

	service, err := buildBotCore(in, &botCoreDeps{
		Boundary: clients,
		Reply:    replies,
		Image:    images,
		Admin:    adminRuntime,
		Sim:      sim,
	})
	if err != nil {
		return builtBotRuntime{}, fmt.Errorf("build bot core: %w", err)
	}

	return builtBotRuntime{
		Handler:      bot.NewIrisMessageHandler(service),
		Service:      service,
		IrisClient:   clients.IrisClient,
		MemoryClient: clients.MemoryClient,
	}, nil
}

func buildSimStores(in *botBuildInput) simStores {
	return simStores{
		StateStore:      simstate.NewStore(in.ValkeyClient, in.Cfg.Session.TTL, 0),
		SessionStore:    simstate.NewSessionStore(in.ValkeyClient, in.Cfg.Session.TTL, in.Cfg.Session.MaxTurns),
		CheckpointStore: simstate.NewStore(in.ValkeyClient, in.Cfg.Session.TTL, 0),
		HistoryStore:    simstate.NewHistoryStore(in.ValkeyClient, in.Cfg.Session.TTL),
	}
}

//nolint:funlen // 의존성 와이어링 함수라 길어질 수밖에 없다.
func buildBotCore(in *botBuildInput, deps *botCoreDeps) (*bot.Service, error) {
	hangangReporter := deps.Boundary.HangangReporter
	answerRenderer := buildAnswerRenderer(in.Cfg)

	service, err := bot.NewService(
		in.SessionStore,
		deps.Boundary.ContextClient,
		deps.Boundary.Publisher,
		deps.Boundary.CLIProxyClient,
		deps.Reply.ReplySender,
		deps.Boundary.Guard,
		in.MsgProvider,
		in.PromptStore,
		in.Metrics,
		&bot.Options{
			GenerationTimeout:           in.Cfg.CLIProxyTimeout,
			LawKeywordExtractionTimeout: in.Cfg.LawKeywordExtractionTimeout,
			ImageGenerationTimeout:      in.Cfg.GeminiTimeout,
			CaptureTimeout:              in.Cfg.IndexingTimeout,
			CaptureWorkers:              in.Cfg.MemoryIndexWorkers,
			CaptureQueueSize:            in.Cfg.MemoryIndexQueueSize,
			CaptureRateLimit:            in.Cfg.MemoryIndexRateLimit,
			CaptureRateBurst:            in.Cfg.MemoryIndexRateBurst,
			LongTermMemoryEnabled:       in.Cfg.LongTermMemoryEnabled,
			BannedUserIDs:               append([]string(nil), in.Cfg.BannedUserIDs...),
			ImageQuotaExemptRoomIDs:     append([]string(nil), in.Cfg.ImageQuotaExemptRoomIDs...),
			ImageThreadGraftReady:       in.Cfg.ImageThreadGraftReady,
			SimSessionStore:             deps.Sim.SessionStore,
			SimStateStore:               deps.Sim.StateStore,
			SimStateSerializer:          deps.Sim.StateStore,
			SimCheckpointStore:          deps.Sim.CheckpointStore,
			SimHistoryStore:             deps.Sim.HistoryStore,
			ImageGen:                    deps.Image.ImageGen,
			ImageCreator:                deps.Image.ImageCreator,
			ImageReplier:                deps.Reply.ImageReplier,
			PendingImageStore:           deps.Image.PendingStore,
			UserLocker:                  deps.Image.UserLocker,
			QuotaEnforcer:               deps.Image.QuotaEnforcer,
			LawProvider:                 in.LawProvider,
			LawSystemPrompt:             in.LawSystemPrompt,
			LawKeywordExtractionPrompt:  in.LawKeywordExtractionPrompt,
			LawNoResultsMsg:             in.LawNoResultsMsg,
			AnswerRenderer:              answerRenderer,
			MarkdownReplier:             deps.Reply.MarkdownReplier,
			Hangang:                     hangangReporter,
			Admin:                       deps.Admin,
			StreamGenerationTimeout:     in.Cfg.CLIProxyStreamTimeout,
			StreamNotifyFirstDelay:      in.Cfg.StreamNotifyFirstDelay,
			StreamNotifySecondDelay:     in.Cfg.StreamNotifySecondDelay,
			Compressor:                  buildCompressor(in, deps),
			SummaryWorkers:              2,
			SummaryQueueSize:            64,
			Catalog:                     in.Catalog,
			MetadataRepo:                in.MetadataRepo,
			SessionMaxListSize:          in.Cfg.Session.MaxListSize,
			SessionMaxPinned:            in.Cfg.Session.MaxPinned,
			SessionAllowedModels:        append([]string(nil), in.Cfg.Session.AllowedModels...),
			SessionTemperatureMin:       in.Cfg.Session.TemperatureMin,
			SessionTemperatureMax:       in.Cfg.Session.TemperatureMax,
		},
		in.Logger,
	)
	if err != nil {
		return nil, fmt.Errorf("create bot service: %w", err)
	}

	return service, nil
}

func buildCompressor(in *botBuildInput, deps *botCoreDeps) *session.Compressor {
	sc := in.Cfg.Session
	if sc.CompressThreshold <= 0 || sc.CompressRecentTurns <= 0 {
		return nil
	}

	return session.NewCompressor(in.ValkeyClient, deps.Boundary.CLIProxyClient, sc.CompressThreshold, sc.CompressRecentTurns, sc.CompressTimeout)
}

func buildAnswerRenderer(cfg *config.Config) func(string) string {
	if cfg != nil && cfg.PlaintextRenderEnabled {
		return plaintext.Render
	}

	return func(input string) string { return input }
}
