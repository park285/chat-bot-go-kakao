package app

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"log/slog"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type botInitBundle struct {
	msgProvider    *messageprovider.Provider
	promptStore    *prompt.Store
	userTemplates  *prompt.UserTemplateStore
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

	if b.quotaDB == nil {
		return
	}

	if closeErr := b.quotaDB.Close(); closeErr != nil {
		logger.Warn("quota_db_close_failed", slog.Any("error", closeErr))
	}
}

func prepareBotInit(ctx context.Context, cfg *config.Config, logger *slog.Logger, valkeyClient valkey.Client) (botInitBundle, error) {
	msgProvider, promptStore, userTemplates, err := loadBotStores(cfg)
	if err != nil {
		return botInitBundle{}, fmt.Errorf("load bot stores: %w", err)
	}

	lawPrompts, err := loadLawPromptsForConfig(cfg)
	if err != nil {
		return botInitBundle{}, fmt.Errorf("load law prompts: %w", err)
	}

	quotaDB := openQuotaDB(ctx, cfg.DatabaseURL, cfg, logger)
	if quotaDB != nil {
		if verifyErr := dbmigrate.VerifyRequiredSchema(ctx, quotaDB); verifyErr != nil {
			if closeErr := quotaDB.Close(); closeErr != nil && logger != nil {
				logger.Warn("quota_db_close_failed", slog.Any("error", closeErr))
			}

			return botInitBundle{}, fmt.Errorf("verify database schema: %w", verifyErr)
		}
	}

	metadataPool, metadataRepo, err := openSessionMetadataRepo(ctx, cfg.DatabaseURL, cfg, logger)
	if err != nil {
		if quotaDB != nil {
			if closeErr := quotaDB.Close(); closeErr != nil && logger != nil {
				logger.Warn("quota_db_close_failed", slog.Any("error", closeErr))
			}
		}

		return botInitBundle{}, fmt.Errorf("open session metadata repo: %w", err)
	}

	if metadataRepo == nil {
		if quotaDB != nil {
			if closeErr := quotaDB.Close(); closeErr != nil && logger != nil {
				logger.Warn("quota_db_close_failed", slog.Any("error", closeErr))
			}
		}

		return botInitBundle{}, errors.New("session metadata repo must not be nil")
	}

	return botInitBundle{
		msgProvider:    msgProvider,
		promptStore:    promptStore,
		userTemplates:  userTemplates,
		lawProvider:    buildLawProvider(cfg, logger),
		lawPrompts:     lawPrompts,
		sessionStore:   session.NewStore(valkeyClient, cfg.Session.TTL, cfg.Session.MaxTurns),
		sessionCatalog: session.NewValkeySessionCatalog(valkeyClient, cfg.Session.TTL),
		metadataPool:   metadataPool,
		metadataRepo:   metadataRepo,
		quotaDB:        quotaDB,
	}, nil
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
		QuotaDB:                    b.quotaDB,
		LawProvider:                b.lawProvider,
		LawSystemPrompt:            b.lawPrompts.system,
		LawStructuredSystemPrompt:  b.lawPrompts.structuredSystem,
		LawKeywordExtractionPrompt: b.lawPrompts.keywordExtraction,
		LawNoResultsMsg:            b.lawPrompts.noResults,
	}
}
