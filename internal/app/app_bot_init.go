package app

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"log/slog"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/persona"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/skill"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/law/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

var openQuotaDBForBotInit = openQuotaDB

type botInitBundle struct {
	msgProvider     *messageprovider.Provider
	promptStore     *prompt.Store
	userTemplates   *prompt.UserTemplateStore
	personaRegistry *persona.Registry
	skillRegistry   *skill.Registry

	lawProvider    *lawbot.Provider
	lawPrompts     lawPromptBundle
	sessionStore   *session.Store
	sessionCatalog *session.ValkeySessionCatalog
	metadataPool   *pgxpool.Pool
	metadataRepo   *session.PGMetadataRepo
	quotaDB        *sql.DB
}

func (b *botInitBundle) closeOnInitFailure(logger *slog.Logger) {
	if b.metadataPool != nil {
		b.metadataPool.Close()
	}

	closeQuotaDBQuietly(b.quotaDB, logger)
}

func closeQuotaDBQuietly(quotaDB *sql.DB, logger *slog.Logger) {
	if quotaDB == nil {
		return
	}

	if closeErr := quotaDB.Close(); closeErr != nil && logger != nil {
		logger.Warn("quota_db_close_failed", slog.Any("error", closeErr))
	}
}

func prepareBotInit(ctx context.Context, cfg *config.Config, logger *slog.Logger, valkeyClient valkey.Client) (botInitBundle, error) {
	msgProvider, promptStore, userTemplates, err := loadBotStores(cfg)
	if err != nil {
		return botInitBundle{}, fmt.Errorf("load bot stores: %w", err)
	}

	personaRegistry, err := loadPersonaRegistry(cfg, promptStore)
	if err != nil {
		return botInitBundle{}, fmt.Errorf("load persona registry: %w", err)
	}

	skillRegistry, err := loadSkillRegistry(cfg)
	if err != nil {
		return botInitBundle{}, fmt.Errorf("load skill registry: %w", err)
	}

	lawPrompts, err := loadLawPromptsForConfig(cfg)
	if err != nil {
		return botInitBundle{}, fmt.Errorf("load law prompts: %w", err)
	}

	var lawProvider *lawbot.Provider

	if lawBotEnabled(cfg) {
		lawProvider, err = buildLawProvider(cfg, logger)
		if err != nil {
			return botInitBundle{}, fmt.Errorf("build law provider: %w", err)
		}
	}

	quotaDB, err := openQuotaDBForBotInit(ctx, cfg.DatabaseURL, cfg, logger)
	if err != nil {
		return botInitBundle{}, fmt.Errorf("prepare usage storage: %w", err)
	}

	if validationErr := validateRequiredQuotaDB(quotaDB); validationErr != nil {
		return botInitBundle{}, fmt.Errorf("validate usage storage: %w", validationErr)
	}

	metadataPool, metadataRepo, err := openVerifiedMetadataRepo(ctx, cfg.DatabaseURL, cfg, logger)
	if err != nil {
		closeQuotaDBQuietly(quotaDB, logger)

		return botInitBundle{}, fmt.Errorf("prepare bot storage: %w", err)
	}

	return botInitBundle{
		msgProvider:     msgProvider,
		promptStore:     promptStore,
		userTemplates:   userTemplates,
		personaRegistry: personaRegistry,
		skillRegistry:   skillRegistry,

		lawProvider:    lawProvider,
		lawPrompts:     lawPrompts,
		sessionStore:   session.NewStore(valkeyClient, cfg.Session.TTL),
		sessionCatalog: session.NewValkeySessionCatalog(valkeyClient, cfg.Session.TTL),
		metadataPool:   metadataPool,
		metadataRepo:   metadataRepo,
		quotaDB:        quotaDB,
	}, nil
}

func validateRequiredQuotaDB(quotaDB *sql.DB) error {
	if quotaDB == nil {
		return errors.New("prepare usage storage: required usage database is nil")
	}

	return nil
}

func (b *botInitBundle) toBotBuildInput(cfg *config.Config, logger *slog.Logger, metrics *observability.Metrics, valkeyClient valkey.Client) *botBuildInput {
	return &botBuildInput{
		Cfg:                        cfg,
		Logger:                     logger,
		Metrics:                    metrics,
		ValkeyClient:               valkeyClient,
		SessionStore:               b.sessionStore,
		Catalog:                    b.sessionCatalog,
		MetadataRepo:               b.metadataRepo,
		MetadataPool:               b.metadataPool,
		MsgProvider:                b.msgProvider,
		PromptStore:                b.promptStore,
		UserTemplateStore:          b.userTemplates,
		PersonaRegistry:            b.personaRegistry,
		SkillRegistry:              b.skillRegistry,
		QuotaDB:                    b.quotaDB,
		LawProvider:                b.lawProvider,
		LawSystemPrompt:            b.lawPrompts.system,
		LawDeveloperPrompt:         b.lawPrompts.developer,
		LawStructuredSystemPrompt:  b.lawPrompts.structuredSystem,
		LawKeywordSystemPrompt:     b.lawPrompts.keywordSystem,
		LawKeywordExtractionPrompt: b.lawPrompts.keywordExtraction,
		LawFollowUpDeveloperPrompt: b.lawPrompts.followUpDeveloper,
		LawNoResultsMsg:            b.lawPrompts.noResults,
	}
}
