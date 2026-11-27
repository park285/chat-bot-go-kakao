package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/persona"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/skill"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

type botInitBundle struct {
	msgProvider     *messageprovider.Provider
	promptStore     *prompt.Store
	personaRegistry *persona.Registry
	skillRegistry   *skill.Registry

	sessionStore   *session.Store
	sessionCatalog *session.StateSessionCatalog
	metadataRepo   *session.StateMetadataRepo
	stateDB        *statedb.DB
}

func prepareBotInit(ctx context.Context, cfg *config.Config, logger *slog.Logger) (botInitBundle, error) {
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

	stateDB, err := statedb.Open(ctx, cfg.StateDBPath, logger)
	if err != nil {
		return botInitBundle{}, fmt.Errorf("open state database: %w", err)
	}

	if err := statedb.RequireOrigin(ctx, stateDB); err != nil {
		return botInitBundle{}, errors.Join(fmt.Errorf("require state origin: %w", err), stateDB.Close(context.WithoutCancel(ctx)))
	}

	return botInitBundle{
		msgProvider:     msgProvider,
		promptStore:     promptStore,
		personaRegistry: personaRegistry,
		skillRegistry:   skillRegistry,

		sessionStore:   session.NewStore(stateDB, cfg.Session.TTL),
		sessionCatalog: session.NewStateSessionCatalog(stateDB, cfg.Session.TTL),
		metadataRepo:   session.NewStateMetadataRepo(stateDB),
		stateDB:        stateDB,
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
		MsgProvider:     b.msgProvider,
		PromptStore:     b.promptStore,
		PersonaRegistry: b.personaRegistry,
		SkillRegistry:   b.skillRegistry,
		StateDB:         b.stateDB,
	}
}
