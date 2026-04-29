package memoryapp

import (
	"context"
	"fmt"
	"log/slog"
	"strings"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
	"github.com/kapu/chat-bot-go-kakao/internal/memory"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryqueue"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/security"
)

type memoryAppServices struct {
	guard    *security.Guard
	personal *memory.Service
}

func buildMemoryAppServices(ctx context.Context, cfg *config.Config, logger *slog.Logger, metrics *observability.Metrics, store *memory.Store) (memoryAppServices, error) {
	if cfg != nil && !cfg.LongTermMemoryEnabled {
		return memoryAppServices{}, nil
	}

	promptStore, err := loadMemoryPromptStore(cfg)
	if err != nil {
		return memoryAppServices{}, fmt.Errorf("load memory prompt store: %w", err)
	}

	guard, err := newMemoryGuard(cfg, logger, metrics)
	if err != nil {
		return memoryAppServices{}, fmt.Errorf("create memory guard: %w", err)
	}

	var opts []gemini.ClientOption

	if cfg.GCPIndexLocation != "" && cfg.GCPIndexLocation != cfg.GCPLocation {
		indexAPI, indexAPIErr := gemini.NewIndexModelAPI(ctx, cfg.GCPProject, cfg.GCPIndexLocation, cfg.GeminiTimeout, logger)
		if indexAPIErr != nil {
			return memoryAppServices{}, fmt.Errorf("create gemini index model api: %w", indexAPIErr)
		}

		opts = append(opts, gemini.WithIndexModels(indexAPI))
	}

	if cfg.GeminiAPIKey != "" {
		apiKeyAPI, apiKeyErr := gemini.NewAPIKeyModelAPI(ctx, cfg.GeminiAPIKey, cfg.GeminiTimeout, logger)
		if apiKeyErr != nil {
			return memoryAppServices{}, fmt.Errorf("create gemini api-key model api: %w", apiKeyErr)
		}

		opts = append(opts, gemini.WithEmbedModels(apiKeyAPI), gemini.WithIndexModels(apiKeyAPI))
	}

	geminiClient, err := gemini.NewClient(ctx, cfg.GCPProject, cfg.GCPLocation, cfg.GeminiIndexModel, cfg.GeminiEmbeddingModel, cfg.GeminiEmbeddingDim, "", "", cfg.GeminiTimeout, promptStore, logger, opts...)
	if err != nil {
		return memoryAppServices{}, fmt.Errorf("create gemini client: %w", err)
	}

	services := newMemoryServices(cfg, logger, store, geminiClient, guard)

	return memoryAppServices{guard: guard, personal: services.personal}, nil
}

func loadMemoryPromptStore(cfg *config.Config) (*prompt.Store, error) {
	promptStore, err := prompt.NewStoreFromPath(cfg.PromptsPath)
	if err != nil {
		return nil, fmt.Errorf("load prompts: %w", err)
	}

	if requireErr := promptStore.RequireStatic("memory.extract.system"); requireErr != nil {
		return nil, fmt.Errorf("require memory extract system prompt: %w", requireErr)
	}

	if requireErr := promptStore.Require("memory.extract.user"); requireErr != nil {
		return nil, fmt.Errorf("require memory extract user prompt: %w", requireErr)
	}

	return promptStore, nil
}

func newMemoryGuard(cfg *config.Config, logger *slog.Logger, metrics *observability.Metrics) (*security.Guard, error) {
	guard, err := security.NewGuard(security.Config{
		Enabled:      cfg.GuardEnabled,
		Threshold:    cfg.GuardThreshold,
		RulepacksDir: cfg.GuardRulepacksDir,
		CacheMaxSize: cfg.GuardCacheSize,
		CacheTTL:     cfg.GuardCacheTTL,
		OnReview: func(security.Evaluation) {
			if metrics != nil {
				metrics.ObserveGuardReview()
			}
		},
	}, logger)
	if err != nil {
		return nil, fmt.Errorf("create guard: %w", err)
	}

	return guard, nil
}

func newMemoryServices(cfg *config.Config, logger *slog.Logger, store *memory.Store, geminiClient *gemini.Client, guard *security.Guard) memoryAppServices {
	personal := memory.NewService(store, geminiClient, &memory.Options{TopK: cfg.MemoryTopK, MinScore: cfg.MemoryMinScore, ContextLimit: cfg.MemoryContextLimit, SemanticWeight: cfg.MemoryScoreSemanticWeight, ImportanceWeight: cfg.MemoryScoreImportanceWeight, FreshnessWeight: cfg.MemoryScoreFreshnessWeight, FreshnessHalfLife: cfg.MemoryFreshnessHalfLife, CandidateMultiplier: cfg.MemorySearchCandidateMultiplier, HNSWEFSearch: cfg.MemoryHNSWEFSearch, HNSWIterativeScan: cfg.MemoryHNSWIterativeScan, CandidateValidator: guard}, logger)

	return memoryAppServices{personal: personal}
}

func newMemoryConsumers(cfg *config.Config, logger *slog.Logger, valkeyClient valkey.Client, personal *memory.Service, sink promptImprovementSink) []*memoryqueue.Consumer {
	if cfg == nil {
		cfg = &config.Config{}
	}

	if !cfg.LongTermMemoryEnabled || personal == nil {
		return nil
	}

	count := 1

	if cfg.MemoryCaptureConsumerCount > 0 {
		count = cfg.MemoryCaptureConsumerCount
	}

	consumers := make([]*memoryqueue.Consumer, 0, count)
	for i := range count {
		consumers = append(consumers, memoryqueue.NewConsumer(valkeyClient, &captureProcessor{service: personal, sink: sink}, memoryqueue.ConsumerOptions{
			StreamKey:  cfg.MemoryCaptureStreamKey,
			DLQKey:     cfg.MemoryCaptureDLQStreamKey,
			Group:      cfg.MemoryCaptureConsumerGroup,
			Consumer:   memoryConsumerName(cfg.MemoryCaptureConsumerGroup, i, count),
			Block:      time.Second,
			MaxRetries: cfg.MemoryCaptureMaxRetries,
			ClaimIdle:  cfg.MemoryCaptureClaimIdle,
			Logger:     logger,
		}))
	}

	return consumers
}

func memoryConsumerName(group string, index, total int) string {
	name := strings.TrimSpace(group)
	if name == "" {
		name = "memory-consumer"
	}

	if total <= 1 {
		return name
	}

	return fmt.Sprintf("%s-%d", name, index+1)
}
