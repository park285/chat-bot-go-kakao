package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/persona"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/skill"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	lawprompts "github.com/kapu/chat-bot-go-kakao/internal/law"
	"github.com/kapu/chat-bot-go-kakao/internal/law/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

var openQuotaPoolForBotInit = openQuotaPool

type botInitBundle struct {
	msgProvider     *messageprovider.Provider
	promptStore     *prompt.Store
	userTemplates   *prompt.UserTemplateStore
	personaRegistry *persona.Registry
	skillRegistry   *skill.Registry

	lawProvider    *lawbot.Provider
	lawPrompts     lawprompts.PromptBundle
	sessionStore   *session.Store
	sessionCatalog *session.ValkeySessionCatalog
	metadataPool   *pgxpool.Pool
	metadataRepo   *session.PGMetadataRepo
	quotaPool      *pgxpool.Pool
}

func (b *botInitBundle) closeOnInitFailure() {
	if b.metadataPool != nil {
		b.metadataPool.Close()
	}

	if b.quotaPool != nil {
		b.quotaPool.Close()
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

	lawPrompts, err := lawprompts.LoadPromptsForConfig(cfg)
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

	quotaPool, err := openQuotaPoolForBotInit(ctx, cfg.DatabaseURL, cfg, logger)
	if err != nil {
		return botInitBundle{}, fmt.Errorf("prepare usage storage pool: %w", err)
	}

	if validationErr := validateRequiredQuotaPool(quotaPool); validationErr != nil {
		return botInitBundle{}, fmt.Errorf("validate usage storage: %w", validationErr)
	}

	metadataPool, metadataRepo, err := openVerifiedMetadataRepo(ctx, cfg.DatabaseURL, cfg, logger)
	if err != nil {
		quotaPool.Close()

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
		quotaPool:      quotaPool,
	}, nil
}

func validateRequiredQuotaPool(quotaPool *pgxpool.Pool) error {
	if quotaPool == nil {
		return errors.New("prepare usage storage: required usage database pool is nil")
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
		QuotaPool:                  b.quotaPool,
		LawProvider:                b.lawProvider,
		LawSystemPrompt:            b.lawPrompts.System,
		LawDeveloperPrompt:         b.lawPrompts.Developer,
		LawStructuredSystemPrompt:  b.lawPrompts.StructuredSystem,
		LawKeywordSystemPrompt:     b.lawPrompts.KeywordSystem,
		LawKeywordExtractionPrompt: b.lawPrompts.KeywordExtraction,
		LawFollowUpDeveloperPrompt: b.lawPrompts.FollowUpDeveloper,
		LawNoResultsMsg:            b.lawPrompts.NoResults,
	}
}
