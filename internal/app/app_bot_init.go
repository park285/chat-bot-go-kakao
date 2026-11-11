package app

import (
	"context"
	"fmt"
	"log/slog"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/persona"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/skill"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type botInitBundle struct {
	msgProvider     *messageprovider.Provider
	promptStore     *prompt.Store
	personaRegistry *persona.Registry
	skillRegistry   *skill.Registry

	sessionStore   *session.Store
	sessionCatalog *session.ValkeySessionCatalog
	metadataPool   *pgxpool.Pool
	metadataRepo   *session.PGMetadataRepo
	quotaPool      *pgxpool.Pool
}

func prepareBotInit(ctx context.Context, cfg *config.Config, logger *slog.Logger, valkeyClient valkey.Client) (botInitBundle, error) {
	msgProvider, promptStore, err := loadBotStores(cfg)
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

	quotaPool, err := openQuotaPool(ctx, cfg.DatabaseURL, cfg, logger)
	if err != nil {
		return botInitBundle{}, fmt.Errorf("prepare usage storage pool: %w", err)
	}

	metadataPool, metadataRepo, err := openVerifiedMetadataRepo(ctx, cfg.DatabaseURL, cfg, logger)
	if err != nil {
		quotaPool.Close()

		return botInitBundle{}, fmt.Errorf("prepare bot storage: %w", err)
	}

	return botInitBundle{
		msgProvider:     msgProvider,
		promptStore:     promptStore,
		personaRegistry: personaRegistry,
		skillRegistry:   skillRegistry,

		sessionStore:   session.NewStore(valkeyClient, cfg.Session.TTL),
		sessionCatalog: session.NewValkeySessionCatalog(valkeyClient, cfg.Session.TTL),
		metadataPool:   metadataPool,
		metadataRepo:   metadataRepo,
		quotaPool:      quotaPool,
	}, nil
}

func (b *botInitBundle) toBotBuildInput(app *App) *botBuildInput {
	return &botBuildInput{
		Cfg:             app.cfg,
		Logger:          app.logger,
		Metrics:         app.metrics,
		ValkeyClient:    app.valkeyClient,
		AdminAuthorizer: app.adminAuthorizer,
		AdminAudit:      app.adminAudit,
		SessionStore:    b.sessionStore,
		Catalog:         b.sessionCatalog,
		MetadataRepo:    b.metadataRepo,
		MetadataPool:    b.metadataPool,
		MsgProvider:     b.msgProvider,
		PromptStore:     b.promptStore,
		PersonaRegistry: b.personaRegistry,
		SkillRegistry:   b.skillRegistry,
		QuotaPool:       b.quotaPool,
	}
}
