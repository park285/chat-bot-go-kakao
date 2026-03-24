package factorioapp

import (
	"context"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"net/http"
	"os"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/iris"
	"github.com/park285/iris-client-go/webhook"
	"github.com/valkey-io/valkey-go"
	"golang.org/x/net/http2"
	"golang.org/x/net/http2/h2c"
	"gopkg.in/yaml.v3"

	sharedapp "github.com/kapu/chat-bot-go-kakao/internal/app"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/factorio"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

const (
	factorioPromptPath    = "configs/prompts.factorio.yml"
	factorioShutdownGrace = 10 * time.Second
)

// App은 Factorio bot 런타임 의존성을 묶는다.
type App struct {
	bot        *factorio.Bot
	store      *factorio.Store
	httpServer *http.Server
	logger     *slog.Logger
	cleanup    []func()
}

type promptConfig struct {
	Factorio struct {
		System    string `yaml:"system"`
		NoResults string `yaml:"no_results"`
		Error     string `yaml:"error"`
	} `yaml:"factorio"`
}

type botMessageHandler struct {
	bot     *factorio.Bot
	replier irisReplyClient
	logger  *slog.Logger
}

type irisReplyClient interface {
	SendMessage(ctx context.Context, room, message string, opts ...iris.SendOption) error
}

// New는 Factorio bot 애플리케이션을 조립한다.
func New(ctx context.Context, cfg *config.Config) (*App, error) {
	logger, logCloser, err := sharedapp.NewLoggerForReuse(cfg.LogLevel, cfg.LogFormat, cfg.LogDir, cfg.LogFile)
	if err != nil {
		return nil, fmt.Errorf("create factorio logger: %w", err)
	}

	app := &App{logger: logger}
	app.addCloser("factorio logger", logCloser)

	if err := app.build(ctx, cfg); err != nil {
		app.Shutdown()

		return nil, fmt.Errorf("build factorio app: %w", err)
	}

	return app, nil
}

func (a *App) build(ctx context.Context, cfg *config.Config) error {
	store, err := newFactorioStore(ctx, cfg, a.logger)
	if err != nil {
		return fmt.Errorf("create factorio store: %w", err)
	}

	a.store = store
	a.addCleanup("factorio store", store.Close)

	geminiClient, err := newFactorioGeminiClient(ctx, cfg, a.logger)
	if err != nil {
		return fmt.Errorf("create factorio gemini client: %w", err)
	}

	cliproxyClient := newFactorioCLIProxyClient(cfg, a.logger)

	prompts, err := loadFactorioPrompts()
	if err != nil {
		return fmt.Errorf("load factorio prompts: %w", err)
	}

	irisClient, err := newFactorioIrisClient(cfg, a.logger)
	if err != nil {
		return fmt.Errorf("create factorio iris client: %w", err)
	}

	a.bot = factorio.NewBot(
		store,
		factorio.NewGeminiAdapter(geminiClient),
		factorio.NewCLIProxyAdapter(cliproxyClient, cfg.FactorioCLIProxyModel),
		factorio.SearchOptions{TopK: cfg.FactorioSearchTopK, MinScore: cfg.FactorioSearchMinScore},
		prompts.Factorio.System,
		prompts.Factorio.NoResults,
		prompts.Factorio.Error,
		a.logger,
	)

	webhookHandler, valkeyCleanup, err := newFactorioWebhook(ctx, cfg, a.bot, irisClient, a.logger)
	if err != nil {
		return fmt.Errorf("create factorio webhook handler: %w", err)
	}

	if valkeyCleanup != nil {
		a.cleanup = append(a.cleanup, valkeyCleanup)
	}

	a.addCleanup("factorio webhook", webhookHandler.Close)

	a.httpServer = newHTTPServer(cfg, webhookHandler)

	return nil
}

func newFactorioStore(ctx context.Context, cfg *config.Config, logger *slog.Logger) (*factorio.Store, error) {
	store, err := factorio.NewStore(ctx, cfg.FactorioDBDSN, factorio.StoreOptions{
		MaxOpenConns:    cfg.DatabaseMaxOpenConns,
		MaxIdleConns:    cfg.DatabaseMaxIdleConns,
		ConnMaxLifetime: cfg.DatabaseConnMaxLifetime,
	}, logger)
	if err != nil {
		return nil, fmt.Errorf("new factorio store: %w", err)
	}

	return store, nil
}

func newFactorioGeminiClient(ctx context.Context, cfg *config.Config, logger *slog.Logger) (*gemini.Client, error) {
	client, err := gemini.NewClient(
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
		logger,
	)
	if err != nil {
		return nil, fmt.Errorf("new factorio gemini client: %w", err)
	}

	return client, nil
}

func newFactorioCLIProxyClient(cfg *config.Config, logger *slog.Logger) *cliproxy.Client {
	return cliproxy.NewClient(
		cfg.FactorioCLIProxyURL,
		cfg.CLIProxyAPIKey,
		cfg.FactorioCLIProxyModel,
		cfg.CLIProxyReasoningEffort,
		cfg.CLIProxyTemperature,
		&cliproxy.ClientOptions{
			Logger:                logger,
			Timeout:               cfg.CLIProxyTimeout,
			DialTimeout:           cfg.CLIProxyDialTimeout,
			ResponseHeaderTimeout: cfg.CLIProxyResponseHeaderTimeout,
			IdleConnTimeout:       cfg.CLIProxyIdleConnTimeout,
			MaxIdleConns:          cfg.CLIProxyMaxIdleConns,
			MaxIdleConnsPerHost:   cfg.CLIProxyMaxIdleConnsPerHost,
			BreakerEnabled:        cfg.CLIProxyBreakerEnabled,
			BreakerInterval:       cfg.CLIProxyBreakerInterval,
			BreakerOpenTimeout:    cfg.CLIProxyBreakerOpenTimeout,
			BreakerFailureCount:   cfg.CLIProxyBreakerFailureCount,
			BreakerHalfOpenMax:    cfg.CLIProxyBreakerHalfOpenMax,
		},
	)
}

func newFactorioIrisClient(cfg *config.Config, logger *slog.Logger) (*iris.H2CClient, error) {
	client, err := iris.NewClient(
		iris.WithLogger(logger),
		iris.WithBaseURL(cfg.FactorioIrisReplyURL),
		iris.WithBotToken(cfg.FactorioIrisToken),
		iris.WithTransport(cfg.IrisTransport),
		iris.WithTimeout(cfg.IrisClientTimeout),
		iris.WithDialTimeout(cfg.IrisDialTimeout),
		iris.WithResponseHeaderTimeout(cfg.IrisResponseHeaderTimeout),
		iris.WithIdleConnTimeout(cfg.IrisIdleConnTimeout),
		iris.WithMaxIdleConns(cfg.IrisMaxIdleConns),
		iris.WithMaxIdleConnsPerHost(cfg.IrisMaxIdleConnsPerHost),
	)
	if err != nil {
		return nil, fmt.Errorf("new iris client: %w", err)
	}

	return client, nil
}

func loadFactorioPrompts() (promptConfig, error) {
	var cfg promptConfig

	body, err := os.ReadFile(factorioPromptPath)
	if err != nil {
		return cfg, fmt.Errorf("read factorio prompt file: %w", err)
	}

	if err := yaml.Unmarshal(body, &cfg); err != nil {
		return cfg, fmt.Errorf("unmarshal factorio prompt yaml: %w", err)
	}

	if err := validatePromptConfig(cfg); err != nil {
		return cfg, fmt.Errorf("validate factorio prompt config: %w", err)
	}

	return cfg, nil
}

func validatePromptConfig(cfg promptConfig) error {
	if strings.TrimSpace(cfg.Factorio.System) == "" {
		return errors.New("factorio.system prompt is required")
	}

	if strings.TrimSpace(cfg.Factorio.NoResults) == "" {
		return errors.New("factorio.no_results prompt is required")
	}

	if strings.TrimSpace(cfg.Factorio.Error) == "" {
		return errors.New("factorio.error prompt is required")
	}

	return nil
}

func newFactorioWebhook( //nolint:gocritic // 반환 조합은 호출부 의미가 명확해 이름 없는 형태를 유지한다.
	ctx context.Context,
	cfg *config.Config,
	bot *factorio.Bot,
	irisClient *iris.H2CClient,
	logger *slog.Logger,
) (*iris.WebhookHandler, func(), error) {
	messageHandler := &botMessageHandler{bot: bot, replier: irisClient, logger: logger}
	options := []iris.HandlerOption{
		iris.WithWebhookToken(cfg.FactorioIrisToken),
		iris.WithWebhookLogger(logger),
		iris.WithContext(ctx),
		iris.WithWorkerCount(cfg.WebhookWorkerCount),
		iris.WithQueueSize(cfg.WebhookQueueSize),
		iris.WithEnqueueTimeout(cfg.WebhookEnqueueTimeout),
		iris.WithHandlerTimeout(cfg.WebhookHandlerTimeout),
		iris.WithRequireHTTP2(cfg.IrisRequireHTTP2),
		iris.WithDedupTTL(cfg.WebhookDedupTTL),
		iris.WithDedupTimeout(cfg.WebhookDedupTimeout),
		iris.WithMaxBodyBytes(cfg.WebhookMaxBodyBytes),
	}

	updatedOptions, valkeyCleanup, err := addFactorioValkeyDedup(cfg, options)
	if err != nil {
		return nil, nil, fmt.Errorf("add factorio valkey dedup: %w", err)
	}

	handler, err := iris.NewWebhookHandler(messageHandler, updatedOptions...)
	if err != nil {
		if valkeyCleanup != nil {
			valkeyCleanup()
		}

		return nil, nil, fmt.Errorf("new iris webhook handler: %w", err)
	}

	return handler, valkeyCleanup, nil
}

func addFactorioValkeyDedup( //nolint:gocritic // 반환 조합은 호출부 의미가 명확해 이름 없는 형태를 유지한다.
	cfg *config.Config,
	options []iris.HandlerOption,
) ([]iris.HandlerOption, func(), error) {
	addr := strings.TrimSpace(cfg.FactorioValkeyAddr)
	if addr == "" {
		return options, noOpCleanup, nil
	}

	client, err := valkey.NewClient(valkey.ClientOption{InitAddress: []string{addr}, DisableCache: true})
	if err != nil {
		return nil, nil, fmt.Errorf("create factorio valkey client: %w", err)
	}

	updated := append(make([]iris.HandlerOption, 0, len(options)+1), options...)

	updated = append(updated, iris.WithValkeyDedup(client))

	cleanup := func() { client.Close() }

	return updated, cleanup, nil
}

func newHTTPServer(cfg *config.Config, wh *iris.WebhookHandler) *http.Server {
	mux := http.NewServeMux()
	mux.Handle(iris.PathWebhook, wh)
	sharedapp.RegisterHealthRoutes(mux, sharedapp.HealthRoutesOptions{})

	return &http.Server{
		Addr:              cfg.FactorioListenAddr,
		Handler:           h2c.NewHandler(mux, &http2.Server{}),
		ReadHeaderTimeout: cfg.HTTPReadHeaderTimeout,
		ReadTimeout:       cfg.HTTPReadTimeout,
		WriteTimeout:      cfg.HTTPWriteTimeout,
		IdleTimeout:       cfg.HTTPIdleTimeout,
	}
}

// Run은 HTTP 서버를 실행하고 컨텍스트 취소 시 정상 종료한다.
func (a *App) Run(ctx context.Context) error {
	errCh := make(chan error, 1)

	go func() {
		a.logger.Info("factorio_bot_started", slog.String("addr", a.httpServer.Addr))

		if err := a.httpServer.ListenAndServe(); err != nil && !errors.Is(err, http.ErrServerClosed) {
			errCh <- err
			return
		}

		errCh <- nil
	}()

	select {
	case <-ctx.Done():
		shutdownCtx, cancel := context.WithTimeout(context.WithoutCancel(ctx), factorioShutdownGrace)
		defer cancel()

		if err := a.httpServer.Shutdown(shutdownCtx); err != nil && !errors.Is(err, http.ErrServerClosed) {
			return fmt.Errorf("shutdown factorio http server: %w", err)
		}

		a.Shutdown()

		return nil
	case err := <-errCh:
		a.Shutdown()

		return err
	}
}

// Shutdown은 등록된 정리 함수를 역순으로 실행한다.
func (a *App) Shutdown() {
	for i := len(a.cleanup) - 1; i >= 0; i-- {
		if a.cleanup[i] != nil {
			a.cleanup[i]()
		}
	}

	a.cleanup = nil
}

func noOpCleanup() {}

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
			a.logger.Warn("factorio_cleanup_failed", slog.String("resource", name), slog.Any("error", err))
		}
	})
}

func (h *botMessageHandler) HandleMessage(ctx context.Context, msg *webhook.Message) {
	if h == nil || h.bot == nil || h.replier == nil || msg == nil {
		return
	}

	answer, err := h.bot.Handle(ctx, msg.Msg)
	if err != nil {
		h.logger.Error("factorio_bot_handle_failed", slog.Any("error", err))
	}

	if strings.TrimSpace(answer) == "" {
		return
	}

	if err := h.replier.SendMessage(ctx, msg.Room, answer, factorioReplyOptions(msg)...); err != nil {
		h.logger.Error("factorio_bot_reply_failed", slog.Any("error", err))
	}
}

func factorioReplyOptions(msg *webhook.Message) []iris.SendOption {
	if msg == nil || msg.JSON == nil {
		return nil
	}

	options := make([]iris.SendOption, 0, 2)

	if msg.JSON.ThreadID != nil && strings.TrimSpace(*msg.JSON.ThreadID) != "" {
		options = append(options, iris.WithThreadID(strings.TrimSpace(*msg.JSON.ThreadID)))
	}

	if msg.JSON.ThreadScope != nil && *msg.JSON.ThreadScope > 0 {
		options = append(options, iris.WithThreadScope(*msg.JSON.ThreadScope))
	}

	return options
}
