package factorioingestapp

import (
	"context"
	"fmt"
	"io"
	"log/slog"
	"net/http"

	sharedapp "github.com/kapu/chat-bot-go-kakao/internal/app"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/factorio"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

type App struct {
	ingester *factorio.Ingester
	store    *factorio.Store
	modWikis []factorio.WikiSource
	logger   *slog.Logger
	cleanup  []func()
}

func New(ctx context.Context, cfg *config.Config, migrate bool) (*App, error) {
	logger, logCloser, err := sharedapp.NewLoggerForReuse(cfg.LogLevel, cfg.LogFormat, cfg.LogDir, cfg.LogFile)
	if err != nil {
		return nil, fmt.Errorf("create factorio ingest logger: %w", err)
	}

	app := &App{logger: logger}
	app.addCloser("factorio ingest logger", logCloser)

	if err := app.build(ctx, cfg, migrate); err != nil {
		app.Shutdown()

		return nil, fmt.Errorf("build factorio ingest app: %w", err)
	}

	return app, nil
}

func (a *App) build(ctx context.Context, cfg *config.Config, migrate bool) error {
	store, err := factorio.NewStore(ctx, cfg.FactorioDBDSN, factorio.StoreOptions{
		MaxOpenConns:    cfg.DatabaseMaxOpenConns,
		MaxIdleConns:    cfg.DatabaseMaxIdleConns,
		ConnMaxLifetime: cfg.DatabaseConnMaxLifetime,
	}, a.logger)
	if err != nil {
		return fmt.Errorf("create factorio ingest store: %w", err)
	}

	a.store = store
	a.addCleanup("factorio ingest store", store.Close)

	if migrate {
		if migrateErr := store.Migrate(ctx); migrateErr != nil {
			return fmt.Errorf("migrate factorio store: %w", migrateErr)
		}
	}

	geminiClient, err := gemini.NewClient(
		ctx,
		cfg.FactorioGCPProject,
		cfg.FactorioGCPLocation,
		cfg.GeminiIndexModel,
		cfg.GeminiEmbeddingModel,
		cfg.GeminiEmbeddingDim,
		"",
		"",
		cfg.GeminiTimeout,
		nil,
		a.logger,
	)
	if err != nil {
		return fmt.Errorf("create factorio ingest gemini client: %w", err)
	}

	wikiClient := factorio.NewWikiClient(cfg.FactorioWikiBaseURL, &http.Client{Timeout: cfg.GeminiTimeout})

	a.ingester = factorio.NewIngester(
		store,
		factorio.NewGeminiAdapter(geminiClient),
		wikiClient,
		cfg.FactorioWikiCategories,
		cfg.FactorioMarkdownDir,
		a.logger,
	)

	a.modWikis = buildModWikiSources(cfg, a.logger)

	return nil
}

func buildModWikiSources(cfg *config.Config, logger *slog.Logger) []factorio.WikiSource {
	sources := make([]factorio.WikiSource, 0, len(cfg.FactorioModWikis))

	for _, mod := range cfg.FactorioModWikis {
		client := factorio.NewWikiClient(mod.APIURL, &http.Client{Timeout: cfg.GeminiTimeout})

		sources = append(sources, factorio.WikiSource{
			Wiki:         client,
			Categories:   mod.Categories,
			SourcePrefix: mod.SourcePrefix,
			PageBaseURL:  mod.PageBaseURL,
		})

		if logger != nil {
			logger.Info("mod_wiki_configured", slog.String("prefix", mod.SourcePrefix), slog.Int("categories", len(mod.Categories)))
		}
	}

	return sources
}

// Run은 wiki, 모드 wiki, markdown 수집을 순차 실행한다.
func (a *App) Run(ctx context.Context) error {
	defer a.Shutdown()

	if err := a.ingester.IngestWiki(ctx); err != nil {
		return fmt.Errorf("ingest factorio wiki: %w", err)
	}

	a.ingestModWikis(ctx)

	if err := a.ingester.IngestMarkdown(ctx); err != nil {
		return fmt.Errorf("ingest factorio markdown: %w", err)
	}

	return nil
}

func (a *App) ingestModWikis(ctx context.Context) {
	for _, src := range a.modWikis {
		if err := a.ingester.IngestWikiSource(ctx, src); err != nil {
			a.logger.Warn("mod_wiki_ingest_failed", slog.String("source", src.SourcePrefix), slog.Any("error", err))
		}
	}
}

func (a *App) Shutdown() {
	for i := len(a.cleanup) - 1; i >= 0; i-- {
		if a.cleanup[i] != nil {
			a.cleanup[i]()
		}
	}

	a.cleanup = nil
}

func (a *App) addCloser(name string, closer io.Closer) {
	if closer == nil {
		return
	}

	a.addCleanup(name, closer.Close)
}

func (a *App) addCleanup(name string, fn func() error) {
	if fn == nil {
		return
	}

	a.cleanup = append(a.cleanup, func() {
		if err := fn(); err != nil && a.logger != nil {
			a.logger.Warn("factorio_ingest_cleanup_failed", slog.String("resource", name), slog.Any("error", err))
		}
	})
}
