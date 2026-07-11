package app

import (
	"context"
	"database/sql"
	"fmt"
	"log/slog"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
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

	lawPrompts, err := loadLawPromptsForConfig(cfg)
	if err != nil {
		return botInitBundle{}, fmt.Errorf("load law prompts: %w", err)
	}

	quotaDB := openQuotaDB(ctx, cfg.DatabaseURL, cfg, logger)

	// quota 핸들은 open/ping 실패 시 nil로 계속 기동하는 best-effort 경로라 검증 담체로 쓰면 fail-open이 된다.
	metadataPool, metadataRepo, err := openVerifiedMetadataRepo(ctx, cfg.DatabaseURL, cfg, logger)
	if err != nil {
		closeQuotaDBQuietly(quotaDB, logger)

		return botInitBundle{}, fmt.Errorf("prepare bot storage: %w", err)
	}

	return botInitBundle{
		msgProvider:    msgProvider,
		promptStore:    promptStore,
		userTemplates:  userTemplates,
		lawProvider:    buildLawProvider(cfg, logger),
		lawPrompts:     lawPrompts,
		sessionStore:   session.NewStore(valkeyClient, cfg.Session.TTL),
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
		LawDeveloperPrompt:         b.lawPrompts.developer,
		LawStructuredSystemPrompt:  b.lawPrompts.structuredSystem,
		LawKeywordSystemPrompt:     b.lawPrompts.keywordSystem,
		LawKeywordExtractionPrompt: b.lawPrompts.keywordExtraction,
		LawFollowUpDeveloperPrompt: b.lawPrompts.followUpDeveloper,
		LawNoResultsMsg:            b.lawPrompts.noResults,
	}
}
