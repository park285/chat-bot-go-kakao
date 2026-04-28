package app

import (
	"context"
	"crypto/tls"
	"database/sql"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"math"
	"net"
	"net/http"
	"net/url"
	"os"
	"path/filepath"
	"strconv"
	"strings"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/lmittmann/tint"
	iris "github.com/park285/iris-client-go/iris"
	"github.com/valkey-io/valkey-go"
	"go.opentelemetry.io/contrib/instrumentation/net/http/otelhttp"
	"golang.org/x/net/http2"
	"golang.org/x/net/http2/h2c"
	"gopkg.in/natefinch/lumberjack.v2"
	"gopkg.in/yaml.v3"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/beopmang"
	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/dbpool"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
	"github.com/kapu/chat-bot-go-kakao/internal/ima2"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/lawindex"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryhttp"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryqueue"
	"github.com/kapu/chat-bot-go-kakao/internal/memorytransport"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type App struct {
	cfg            *config.Config
	logger         *slog.Logger
	logCloser      io.Closer
	server         *http.Server
	webhook        *iris.WebhookHandler
	botCloser      interface{ Close() error }
	metrics        *observability.Metrics
	traceShutdown  func(context.Context) error
	startedAt      time.Time
	sessionStore   appSessionManager
	readyCache     *ReadyStatusCache
	irisClient     *iris.H2CClient
	memoryClient   *memoryhttp.Client
	valkeyClient   valkey.Client
	quotaDB        *sql.DB
	metadataPool   *pgxpool.Pool      // 세션 메타데이터용 pgx pool (nil이면 비활성화)
	stopGhostPrune context.CancelFunc // ghost prune goroutine 중지 (nil이면 미실행)
	ghostPruneDone chan struct{}      // ghost prune goroutine 종료 신호
}

var logKoreaStandardTime = time.FixedZone("KST", 9*60*60)

type appSessionManager interface {
	Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error)
	Reset(ctx context.Context, roomID, threadID, userID string) error
}

type botMemoryContextClient struct {
	client *memoryhttp.Client
}

func (c *botMemoryContextClient) LoadContext(ctx context.Context, roomID, threadID, userID, query string) (bot.MemoryContext, error) {
	resp, err := c.client.LoadContext(ctx, memorytransport.ContextRequest{
		RoomID:   roomID,
		ThreadID: threadID,
		UserID:   userID,
		Query:    query,
	})
	if err != nil {
		return bot.MemoryContext{}, fmt.Errorf("load bot memory context: %w", err)
	}

	return bot.MemoryContext{
		PersonalHits:    mapHits(resp.Personal.Hits),
		PersonalRecords: mapRecords(resp.Personal.Records),
	}, nil
}

func (c *botMemoryContextClient) ResetMemory(ctx context.Context, roomID, userID string) error {
	_, err := c.client.ResetMemory(ctx, memorytransport.ResetRequest{
		RoomID: roomID,
		UserID: userID,
	})
	if err != nil {
		return fmt.Errorf("reset bot memory: %w", err)
	}

	return nil
}

func (c *botMemoryContextClient) IsMemoryEnabled(ctx context.Context, userID string) (bool, error) {
	resp, err := c.client.GetMemoryPreference(ctx, memorytransport.PreferenceRequest{
		UserID: userID,
	})
	if err != nil {
		return true, fmt.Errorf("get memory preference: %w", err)
	}

	return resp.MemoryEnabled, nil
}

func (c *botMemoryContextClient) SetMemoryEnabled(ctx context.Context, userID string, enabled bool) error {
	_, err := c.client.SetMemoryPreference(ctx, memorytransport.SetPreferenceRequest{
		UserID:        userID,
		MemoryEnabled: enabled,
	})
	if err != nil {
		return fmt.Errorf("set memory preference: %w", err)
	}

	return nil
}

func (c *botMemoryContextClient) GetChatSettings(ctx context.Context, userID string) (bot.UserChatSettings, error) {
	resp, err := c.client.GetChatSettings(ctx, memorytransport.ChatSettingsRequest{
		UserID: userID,
	})
	if err != nil {
		return bot.UserChatSettings{}, fmt.Errorf("get chat settings: %w", err)
	}

	return bot.UserChatSettings{
		Model:       resp.Model,
		Temperature: resp.Temperature,
	}, nil
}

func (c *botMemoryContextClient) SetChatSettings(ctx context.Context, userID string, patch bot.UserChatSettingsPatch) (bot.UserChatSettings, error) {
	resp, err := c.client.SetChatSettings(ctx, memorytransport.SetChatSettingsRequest{
		UserID:           userID,
		Model:            patch.Model,
		Temperature:      patch.Temperature,
		ClearModel:       patch.ClearModel,
		ClearTemperature: patch.ClearTemperature,
	})
	if err != nil {
		return bot.UserChatSettings{}, fmt.Errorf("set chat settings: %w", err)
	}

	return bot.UserChatSettings{
		Model:       resp.Model,
		Temperature: resp.Temperature,
	}, nil
}

type botAdminMemoryClient struct {
	client     *memoryhttp.Client
	adminToken string
}

func (c *botAdminMemoryClient) ListMemories(ctx context.Context, adminUserID, roomID, userID string, limit int) (bot.AdminMemoryListResult, error) {
	if c == nil || c.client == nil {
		return bot.AdminMemoryListResult{}, errors.New("memory admin client unavailable")
	}

	resp, err := c.client.ListAdminMemories(ctx, c.adminToken, adminUserID, roomID, userID, limit)
	if err != nil {
		return bot.AdminMemoryListResult{}, fmt.Errorf("list admin memories: %w", err)
	}

	items := append([]bot.AdminMemoryItem(nil), resp.Items...)

	return bot.AdminMemoryListResult{ScopeKey: resp.ScopeKey, Items: items}, nil
}

func (c *botAdminMemoryClient) DeleteMemory(ctx context.Context, adminUserID, id string) error {
	if c == nil || c.client == nil {
		return errors.New("memory admin client unavailable")
	}

	if err := c.client.DeleteAdminMemory(ctx, c.adminToken, adminUserID, id); err != nil {
		return fmt.Errorf("delete admin memory: %w", err)
	}

	return nil
}

func (c *botAdminMemoryClient) MigrateMemoryScope(ctx context.Context, adminUserID, roomID, userID string) (bot.AdminMemoryMigrationResult, error) {
	if c == nil || c.client == nil {
		return bot.AdminMemoryMigrationResult{}, errors.New("memory admin client unavailable")
	}

	resp, err := c.client.MigrateAdminMemoryScope(ctx, c.adminToken, adminUserID, roomID, userID)
	if err != nil {
		return bot.AdminMemoryMigrationResult{}, fmt.Errorf("migrate admin memory scope: %w", err)
	}

	return bot.AdminMemoryMigrationResult{
		FromScope: resp.FromScope,
		ToScope:   resp.ToScope,
		Processed: resp.Processed,
		Deleted:   resp.Deleted,
	}, nil
}

func (c *botAdminMemoryClient) ListCaptureDLQ(ctx context.Context, adminUserID string, limit int) ([]bot.AdminDLQItem, error) {
	if c == nil || c.client == nil {
		return nil, errors.New("memory admin client unavailable")
	}

	items, err := c.client.ListAdminCaptureDLQ(ctx, c.adminToken, adminUserID, limit)
	if err != nil {
		return nil, fmt.Errorf("list admin capture dlq: %w", err)
	}

	out := make([]bot.AdminDLQItem, 0, len(items))
	for i := range items {
		item := items[i]

		out = append(out, bot.AdminDLQItem{
			ID:            item.ID,
			RoomID:        item.RoomID,
			UserID:        item.UserID,
			ThreadID:      item.ThreadID,
			PromptPreview: item.PromptPreview,
			PromptLength:  item.PromptLength,
			AnswerPreview: item.AnswerPreview,
			AnswerLength:  item.AnswerLength,
			Attempts:      item.Attempts,
			LastError:     item.LastError,
			FailedAt:      item.FailedAt,
		})
	}

	return out, nil
}

func (c *botAdminMemoryClient) RequeueCaptureDLQ(ctx context.Context, adminUserID, id string) error {
	if c == nil || c.client == nil {
		return errors.New("memory admin client unavailable")
	}

	if err := c.client.RequeueAdminCaptureDLQ(ctx, c.adminToken, adminUserID, id); err != nil {
		return fmt.Errorf("requeue admin capture dlq: %w", err)
	}

	return nil
}

type capturePublisherAdapter struct {
	publisher *memoryqueue.Publisher
}

func (p *capturePublisherAdapter) Publish(ctx context.Context, input *bot.MemoryCaptureRequest) error {
	task := memoryqueue.CaptureTask{}

	task.CaptureID = input.CaptureID
	task.RoomID = input.RoomID
	task.UserID = input.UserID
	task.ThreadID = input.ThreadID
	task.Prompt = input.Prompt
	task.Answer = input.Answer
	task.ModelAnswer = input.ModelAnswer
	task.Model = input.Model
	task.When = input.When

	if err := p.publisher.Publish(ctx, task); err != nil {
		return fmt.Errorf("publish memory capture task: %w", err)
	}

	return nil
}

type disabledCapturePublisher struct{}

func (disabledCapturePublisher) Publish(context.Context, *bot.MemoryCaptureRequest) error {
	return nil
}

var (
	newMetrics              = observability.NewMetrics
	createValkeyClient      = newValkeyClient
	buildBotRuntimeForApp   = buildBotRuntime
	openSessionMetadataRepo = openMetadataRepo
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

	metadataPool, metadataRepo, err := openSessionMetadataRepo(ctx, cfg.DatabaseURL, cfg, logger)
	if err != nil {
		return botInitBundle{}, fmt.Errorf("open session metadata repo: %w", err)
	}

	if metadataRepo == nil {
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
		quotaDB:        openQuotaDB(ctx, cfg.DatabaseURL, cfg, logger),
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

func New(ctx context.Context, cfg *config.Config) (*App, error) {
	runtime, err := BuildRuntimeBootstrap(ctx, cfg)
	if err != nil {
		return nil, fmt.Errorf("build runtime bootstrap: %w", err)
	}

	logger, logCloser, metrics := runtime.Logger, runtime.LogCloser, runtime.Metrics
	traceShutdown, valkeyClient := runtime.TraceShutdown, runtime.ValkeyClient

	bundle, err := prepareBotInit(ctx, cfg, logger, valkeyClient)
	if err != nil {
		CloseRuntimeOnInitError(ctx, runtime, logger)
		return nil, fmt.Errorf("prepare bot init: %w", err)
	}

	botRuntime, err := buildBotRuntimeForApp(ctx, bundle.toBotBuildInput(cfg, logger, metrics, valkeyClient))
	if err != nil {
		bundle.closeOnInitFailure(logger)
		CloseRuntimeOnInitError(ctx, runtime, logger)

		return nil, fmt.Errorf("build bot service: %w", err)
	}

	wh, err := buildIrisWebhookHandler(ctx, logger, metrics, valkeyClient, cfg, botRuntime.Handler)
	if err != nil {
		bundle.closeOnInitFailure(logger)
		CloseRuntimeOnInitError(ctx, runtime, logger)

		return nil, fmt.Errorf("create iris webhook handler: %w", err)
	}

	app := newApp(cfg, logger, logCloser, traceShutdown, bundle.sessionStore, valkeyClient, wh, botRuntime.Service, botRuntime.IrisClient, botRuntime.MemoryClient, metrics, bundle.quotaDB, bundle.metadataPool)
	startGhostPruneLoopIfEnabled(ctx, app, cfg, bundle.sessionCatalog, bundle.metadataRepo, valkeyClient, logger)

	return app, nil
}

func startGhostPruneLoopIfEnabled(ctx context.Context, app *App, cfg *config.Config, catalog *session.ValkeySessionCatalog, repo *session.PGMetadataRepo, valkeyClient valkey.Client, logger *slog.Logger) {
	if repo == nil || catalog == nil || cfg.Session.IndexPruneInterval <= 0 {
		return
	}

	pruneCtx, pruneCancel := context.WithCancel(ctx)

	app.stopGhostPrune = pruneCancel
	app.ghostPruneDone = make(chan struct{})

	go func() {
		defer close(app.ghostPruneDone)

		runGhostPruneLoop(pruneCtx, catalog, repo, valkeyClient, cfg.Session.IndexPruneInterval, logger)
	}()
}

func runGhostPruneLoop(ctx context.Context, catalog *session.ValkeySessionCatalog, repo *session.PGMetadataRepo, valkeyClient valkey.Client, interval time.Duration, logger *slog.Logger) {
	ticker := time.NewTicker(interval)
	defer ticker.Stop()

	for {
		select {
		case <-ctx.Done():
			return
		case <-ticker.C:
			pruneGhostEntries(ctx, catalog, repo, valkeyClient, logger)
		}
	}
}

type ghostPruneDeps struct {
	catalog      *session.ValkeySessionCatalog
	repo         *session.PGMetadataRepo
	valkeyClient valkey.Client
	logger       *slog.Logger
}

type sessionIndexKey struct {
	roomID string
	userID string
}

const (
	ghostPruneScanPattern        = "chatbot:session-index:*"
	ghostPruneScanCount          = int64(100)
	ghostPruneSessionIndexPrefix = "chatbot:session-index:{"
)

func pruneGhostEntries(ctx context.Context, catalog *session.ValkeySessionCatalog, repo *session.PGMetadataRepo, valkeyClient valkey.Client, logger *slog.Logger) {
	if ctx.Err() != nil || catalog == nil || repo == nil || valkeyClient == nil {
		return
	}

	deps := &ghostPruneDeps{catalog: catalog, repo: repo, valkeyClient: valkeyClient, logger: logger}

	var (
		cursor      uint64
		totalPruned int
	)

	for {
		scan, err := valkeyClient.Do(ctx, valkeyClient.B().Scan().Cursor(cursor).Match(ghostPruneScanPattern).Count(ghostPruneScanCount).Build()).AsScanEntry()
		if err != nil {
			logger.Debug("session_index_ghost_prune_scan_failed", slog.Any("error", err))
			break
		}

		for _, key := range scan.Elements {
			totalPruned += deps.pruneKey(ctx, key)
		}

		cursor = scan.Cursor
		if cursor == 0 {
			break
		}
	}

	logger.Info("session_index_ghost_prune_finished", slog.Int("total_pruned", totalPruned))
}

func (d *ghostPruneDeps) pruneKey(ctx context.Context, key string) int {
	parsed, ok := parseSessionIndexKey(key)
	if !ok {
		d.logger.Debug("session_index_ghost_prune_key_parse_failed", slog.String("key", key))
		return 0
	}

	sessionIDs, ok := d.loadSessionIDs(ctx, key, parsed)
	if !ok {
		return 0
	}

	validSessionIDs, ok := d.loadValidSessionIDs(ctx, key, parsed, sessionIDs)
	if !ok {
		return 0
	}

	pruned, err := d.catalog.GhostPrune(ctx, parsed.roomID, parsed.userID, validSessionIDs)
	if err != nil {
		d.logger.Debug(
			"session_index_ghost_prune_failed",
			slog.String("key", key),
			slog.String("room_id", parsed.roomID),
			slog.String("user_id", parsed.userID),
			slog.Int("session_count", len(sessionIDs)),
			slog.Any("error", err),
		)

		return 0
	}

	d.logger.Debug(
		"session_index_ghost_prune_completed",
		slog.String("key", key),
		slog.String("room_id", parsed.roomID),
		slog.String("user_id", parsed.userID),
		slog.Int("session_count", len(sessionIDs)),
		slog.Int("valid_count", len(validSessionIDs)),
		slog.Int("pruned", pruned),
	)

	return pruned
}

func parseSessionIndexKey(key string) (sessionIndexKey, bool) {
	trimmed := strings.TrimPrefix(key, ghostPruneSessionIndexPrefix)
	parts := strings.SplitN(trimmed, "}:", 2)

	if len(parts) != 2 || strings.TrimSpace(parts[0]) == "" || strings.TrimSpace(parts[1]) == "" {
		return sessionIndexKey{}, false
	}

	return sessionIndexKey{roomID: parts[0], userID: parts[1]}, true
}

func (d *ghostPruneDeps) loadSessionIDs(ctx context.Context, key string, parsed sessionIndexKey) ([]string, bool) {
	resp := d.valkeyClient.Do(ctx, d.valkeyClient.B().Zrange().Key(key).Min("0").Max("-1").Build())
	if respErr := resp.Error(); respErr != nil && !valkey.IsValkeyNil(respErr) {
		d.logger.Debug(
			"session_index_ghost_prune_list_failed",
			slog.String("key", key),
			slog.String("room_id", parsed.roomID),
			slog.String("user_id", parsed.userID),
			slog.Any("error", respErr),
		)

		return nil, false
	}

	sessionIDs, err := resp.AsStrSlice()
	if err != nil {
		if !valkey.IsValkeyNil(err) {
			d.logger.Debug(
				"session_index_ghost_prune_decode_failed",
				slog.String("key", key),
				slog.String("room_id", parsed.roomID),
				slog.String("user_id", parsed.userID),
				slog.Any("error", err),
			)
		}

		return nil, false
	}

	return sessionIDs, true
}

func (d *ghostPruneDeps) loadValidSessionIDs(ctx context.Context, key string, parsed sessionIndexKey, sessionIDs []string) (map[string]struct{}, bool) {
	metas, err := d.repo.GetBySessionIDs(ctx, sessionIDs)
	if err != nil {
		d.logger.Debug(
			"session_index_ghost_prune_metadata_lookup_failed",
			slog.String("key", key),
			slog.String("room_id", parsed.roomID),
			slog.String("user_id", parsed.userID),
			slog.Int("session_count", len(sessionIDs)),
			slog.Any("error", err),
		)

		return nil, false
	}

	validSessionIDs := make(map[string]struct{}, len(metas))
	for i := range metas {
		validSessionIDs[metas[i].SessionID] = struct{}{}
	}

	return validSessionIDs, true
}

func buildIrisWebhookHandler(ctx context.Context, logger *slog.Logger, metrics *observability.Metrics, valkeyClient valkey.Client, cfg *config.Config, handler iris.MessageHandler) (*iris.WebhookHandler, error) {
	webhookOptions := []iris.HandlerOption{
		iris.WithWebhookToken(strings.TrimSpace(cfg.IrisWebhookToken)),
		iris.WithWebhookLogger(logger),
		iris.WithContext(ctx),
		iris.WithMetrics(metrics),
		iris.WithWorkerCount(cfg.WebhookWorkerCount),
		iris.WithQueueSize(cfg.WebhookQueueSize),
		iris.WithEnqueueTimeout(cfg.WebhookEnqueueTimeout),
		iris.WithHandlerTimeout(cfg.WebhookHandlerTimeout),
		iris.WithRequireHTTP2(cfg.IrisRequireHTTP2),
		iris.WithDedupTTL(cfg.WebhookDedupTTL),
		iris.WithDedupTimeout(cfg.WebhookDedupTimeout),
		iris.WithMaxBodyBytes(cfg.WebhookMaxBodyBytes),
	}

	if valkeyClient != nil {
		webhookOptions = append(webhookOptions, iris.WithValkeyDedup(valkeyClient))
	}

	wh, err := iris.NewWebhookHandler(handler, webhookOptions...)
	if err != nil {
		return nil, fmt.Errorf("new iris webhook handler: %w", err)
	}

	return wh, nil
}

func newApp(
	cfg *config.Config,
	logger *slog.Logger,
	logCloser io.Closer,
	traceShutdown func(context.Context) error,
	sessionStore appSessionManager,
	valkeyClient valkey.Client,
	wh *iris.WebhookHandler,
	botCloser interface{ Close() error },
	irisClient *iris.H2CClient,
	memoryClient *memoryhttp.Client,
	metrics *observability.Metrics,
	quotaDB *sql.DB,
	metadataPool *pgxpool.Pool,
) *App {
	app := &App{
		cfg:           cfg,
		logger:        logger,
		logCloser:     logCloser,
		webhook:       wh,
		botCloser:     botCloser,
		metrics:       metrics,
		traceShutdown: traceShutdown,
		startedAt:     time.Now().UTC(),
		sessionStore:  sessionStore,
		readyCache:    NewReadyStatusCache(cfg.ReadyCacheTTL),
		irisClient:    irisClient,
		memoryClient:  memoryClient,
		valkeyClient:  valkeyClient,
		quotaDB:       quotaDB,
		metadataPool:  metadataPool,
	}

	app.server = newBotHTTPServer(cfg, app.routes())

	return app
}

func buildLawProvider(cfg *config.Config, logger *slog.Logger) *lawbot.Provider {
	if cfg == nil || strings.TrimSpace(cfg.LawBotBeopmangURL) == "" {
		return nil
	}

	beopmangClient := beopmang.NewClient(cfg.LawBotBeopmangURL, &http.Client{Timeout: 3 * time.Minute})
	provider := lawbot.NewProvider(beopmangClient, cfg.LawBotMaxArticles, cfg.LawBotMaxCases, logger)

	if resolver := loadLawIndexResolver(logger); resolver != nil {
		provider.SetResolver(resolver)
		logger.Info("law_index_resolver_enabled")
	} else {
		logger.Warn("law_index_resolver_disabled")
	}

	return provider
}

func loadLawIndexResolver(logger *slog.Logger) lawbot.LawNameResolver {
	for _, path := range []string{"configs/law-index", filepath.Join("..", "..", "configs", "law-index")} {
		index, err := lawindex.LoadIndex(path)
		if err != nil {
			continue
		}

		return lawindex.NewResolver(index)
	}

	if logger != nil {
		logger.Warn("law_index_unavailable")
	}

	return nil
}

type lawPromptBundle struct {
	system            string
	structuredSystem  string
	keywordExtraction string
	noResults         string
}

func loadLawPrompts() lawPromptBundle {
	body, err := readLawPromptFile()
	if err != nil {
		return lawPromptBundle{}
	}

	var cfg struct {
		Law struct {
			System            string `yaml:"system"`
			StructuredSystem  string `yaml:"structured_system"`
			KeywordExtraction string `yaml:"keyword_extraction"`
			NoResults         string `yaml:"no_results"`
		} `yaml:"law"`
	}

	if unmarshalErr := yaml.Unmarshal(body, &cfg); unmarshalErr != nil {
		return lawPromptBundle{}
	}

	return lawPromptBundle{
		system:            cfg.Law.System,
		structuredSystem:  cfg.Law.StructuredSystem,
		keywordExtraction: cfg.Law.KeywordExtraction,
		noResults:         cfg.Law.NoResults,
	}
}

func loadLawPromptsForConfig(cfg *config.Config) (lawPromptBundle, error) {
	bundle := loadLawPrompts()

	if !lawPromptsRequired(cfg) {
		return bundle, nil
	}

	if strings.TrimSpace(bundle.system) == "" {
		return lawPromptBundle{}, errors.New("law system is required when law prompts are enabled")
	}

	if strings.TrimSpace(bundle.noResults) == "" {
		return lawPromptBundle{}, errors.New("law no_results is required when law prompts are enabled")
	}

	if cfg != nil && cfg.PromptsStructuredOutputs && strings.TrimSpace(bundle.structuredSystem) == "" {
		return lawPromptBundle{}, errors.New("law structured_system is required when structured outputs are enabled")
	}

	return bundle, nil
}

func lawPromptsRequired(cfg *config.Config) bool {
	if cfg == nil {
		return false
	}

	return strings.TrimSpace(cfg.LawBotBeopmangURL) != ""
}

func readLawPromptFile() ([]byte, error) {
	for _, candidate := range lawPromptCandidates() {
		body, err := os.ReadFile(filepath.Clean(candidate))
		if err == nil {
			return body, nil
		}
	}

	return nil, os.ErrNotExist
}

func lawPromptCandidates() []string {
	return []string{
		"configs/prompts.law.yml",
		filepath.Join("..", "..", "configs", "prompts.law.yml"),
	}
}

var requiredBotMessageKeys = []string{
	"bot.usage",
	"bot.admin.usage",
	"bot.reset.done",
	"bot.sim.reset.done",
	"bot.sim.terminal.done",
	"bot.sim.save.empty",
	"bot.sim.save.done",
	"bot.sim.save.recommended",
	"bot.sim.errors.state_update_failed",
	"bot.hangang.error",
	"bot.chat_summary.progress",
	"bot.chat_summary.empty",
	"bot.errors.generation_failed",
	"bot.errors.safety_blocked",
	"bot.errors.template_failed",
	"bot.errors.session_reset_failed",
	"bot.errors.answer_blocked",
	"bot.errors.already_processing",
	"bot.image.usage",
	"bot.image.waiting",
	"bot.image.download_failed",
	"bot.image.vision_unavailable",
	"bot.draw.usage",
	"bot.draw.accepted",
	"bot.draw.edit_waiting",
	"bot.draw.edit_accepted",
	"bot.draw.queue_full",
	"bot.draw.unavailable",
	"bot.draw.failed",
	"bot.draw.no_image",
	"bot.draw.image_send_failed",
	"bot.draw.quota_unavailable",
	"bot.draw.quota_exceeded",
	"bot.draw.quota_remaining",
	"bot.admin.errors.disabled",
	"bot.admin.errors.room_only",
	"bot.admin.errors.forbidden",
	"bot.admin.errors.invalid",
	"bot.admin.errors.rate_limited",
	"bot.admin.errors.unavailable",
	"bot.notify.progress",
	"bot.notify.progress_extended",
	"bot.convert.usage",
	// 메모리 토글
	"bot.memory.disabled",
	"bot.memory.enabled",
	"bot.memory.already_disabled",
	"bot.memory.already_enabled",
	"bot.memory.toggle_failed",
	// 리셋
	"bot.reset.memory_done",
	"bot.errors.memory_reset_failed",
	// 세션 관리
	"bot.session.list_empty",
	"bot.session.list_header",
	"bot.session.list_footer",
	"bot.session.load_done",
	"bot.session.new_done",
	"bot.session.delete_done",
	"bot.session.pin_done",
	"bot.session.unpin_done",
	"bot.session.model_current",
	"bot.session.model_set",
	"bot.session.model_reset",
	"bot.session.model_available",
	"bot.session.model_disabled",
	"bot.session.model_default_label",
	"bot.session.model_system_default",
	"bot.session.compressing",
	"bot.session.errors.unavailable",
	"bot.session.errors.not_found",
	"bot.session.errors.invalid_number",
	"bot.session.errors.already_current",
	"bot.session.errors.list_failed",
	"bot.session.errors.load_failed",
	"bot.session.errors.model_not_allowed",
	"bot.session.errors.pinned_limit",
}

var requiredDynamicBotPromptKeys = []string{
	"bot.time_context",
	"bot.memory.header",
	"bot.memory.item",
	"bot.memory.item_with_body",
	"chat_summary.user",
	"sim.time_context",
	"sim.state.header",
	"sim.state.item",
	"sim.save.system",
	"sim.save.user",
	"sim.state_update.system",
	"sim.state_update.user",
}

func loadBotStores(cfg *config.Config) (*messageprovider.Provider, *prompt.Store, *prompt.UserTemplateStore, error) {
	msgProvider, err := messageprovider.NewFromPath(cfg.MessagesPath)
	if err != nil {
		return nil, nil, nil, fmt.Errorf("load messages: %w", err)
	}

	if requireErr := msgProvider.Require(requiredBotMessageKeys...); requireErr != nil {
		return nil, nil, nil, fmt.Errorf("require bot messages: %w", requireErr)
	}

	promptStore, err := prompt.NewStoreFromPath(cfg.PromptsPath)
	if err != nil {
		return nil, nil, nil, fmt.Errorf("load prompts: %w", err)
	}

	if requireErr := promptStore.RequireStatic("bot.system", "bot.final_output_rules", "chat_summary.system", "sim.system", "sim.final_output_rules"); requireErr != nil {
		return nil, nil, nil, fmt.Errorf("require static bot prompts: %w", requireErr)
	}

	if structuredErr := requireStructuredBotPrompts(cfg, promptStore); structuredErr != nil {
		return nil, nil, nil, fmt.Errorf("require structured bot prompts: %w", structuredErr)
	}

	if requireErr := promptStore.Require(requiredDynamicBotPromptKeys...); requireErr != nil {
		return nil, nil, nil, fmt.Errorf("require dynamic bot prompts: %w", requireErr)
	}

	if requireErr := requireAnswerGuidancePrompts(promptStore); requireErr != nil {
		return nil, nil, nil, fmt.Errorf("require answer guidance prompts: %w", requireErr)
	}

	userTemplates, err := loadValidatedUserTemplates(cfg)
	if err != nil {
		return nil, nil, nil, fmt.Errorf("load validated user templates: %w", err)
	}

	return msgProvider, promptStore, userTemplates, nil
}

func requireAnswerGuidancePrompts(promptStore *prompt.Store) error {
	if err := promptStore.Require(
		"bot.user.context",
		"bot.user.constraints",
		"bot.user.desired_output",
		"bot.structured.user.context",
		"bot.structured.user.constraints",
		"bot.structured.user.desired_output",
	); err != nil {
		return fmt.Errorf("require answer guidance prompts: %w", err)
	}

	return nil
}

func loadValidatedUserTemplates(cfg *config.Config) (*prompt.UserTemplateStore, error) {
	userTemplates, err := prompt.NewUserTemplateStore(cfg.UserTemplatesDir)
	if err != nil {
		return nil, fmt.Errorf("load user templates: %w", err)
	}

	if _, err := userTemplates.Load("standard"); err != nil {
		return nil, fmt.Errorf("load standard user template: %w", err)
	}

	if _, err := userTemplates.Load("long_context"); err != nil {
		return nil, fmt.Errorf("load long-context user template: %w", err)
	}

	if err := userTemplates.RequireVariables("standard", "task"); err != nil {
		return nil, fmt.Errorf("validate standard user template: %w", err)
	}

	if err := userTemplates.RequireVariables("long_context", "documents", "task"); err != nil {
		return nil, fmt.Errorf("validate long-context user template: %w", err)
	}

	return userTemplates, nil
}

func requireStructuredBotPrompts(cfg *config.Config, promptStore *prompt.Store) error {
	if cfg == nil || !cfg.PromptsStructuredOutputs {
		return nil
	}

	if requireErr := promptStore.RequireStatic("bot.structured.system", "sim.structured.system"); requireErr != nil {
		return fmt.Errorf("require structured bot prompts: %w", requireErr)
	}

	if requireErr := promptStore.Require("bot.structured.time_context", "sim.structured.time_context"); requireErr != nil {
		return fmt.Errorf("require structured bot prompts: %w", requireErr)
	}

	return nil
}

func newBotHTTPServer(cfg *config.Config, handler http.Handler) *http.Server {
	return &http.Server{
		Addr:              fmt.Sprintf(":%d", cfg.ServerPort),
		Handler:           h2c.NewHandler(handler, &http2.Server{}),
		ReadHeaderTimeout: cfg.HTTPReadHeaderTimeout,
		ReadTimeout:       cfg.HTTPReadTimeout,
		WriteTimeout:      cfg.HTTPWriteTimeout,
		IdleTimeout:       cfg.HTTPIdleTimeout,
	}
}

func (a *App) Run(ctx context.Context) error {
	errCh := make(chan error, 1)

	go func() {
		a.logger.Info("bot_server_started", slog.Int("port", a.cfg.ServerPort))

		if err := a.server.ListenAndServe(); err != nil && !errors.Is(err, http.ErrServerClosed) {
			errCh <- err
			return
		}

		errCh <- nil
	}()

	select {
	case <-ctx.Done():
		shutdownCtx, cancel := context.WithTimeout(context.WithoutCancel(ctx), a.cfg.HTTPShutdownTimeout)
		defer cancel()

		if err := a.Close(shutdownCtx); err != nil {
			return fmt.Errorf("close app after run context cancellation: %w", err)
		}

		return nil
	case err := <-errCh:
		return err
	}
}

func (a *App) Close(ctx context.Context) error {
	// ghost prune goroutine을 먼저 중지하고 종료를 대기하여 닫힌 리소스 접근을 방지한다.
	a.stopGhostPruneLoop()

	var errs []string

	for _, cleanup := range a.closeSteps(ctx) {
		if err := cleanup(); err != nil {
			errs = append(errs, err.Error())
		}
	}

	errs = append(errs, CollectRuntimeTailCloseErrors(ctx, a.traceShutdown, a.logCloser, func() {
		if a.valkeyClient != nil {
			a.valkeyClient.Close()
		}
	})...)

	if len(errs) > 0 {
		return fmt.Errorf("close app: %s", strings.Join(errs, "; "))
	}

	return nil
}

func (a *App) stopGhostPruneLoop() {
	if a.stopGhostPrune != nil {
		a.stopGhostPrune()
	}

	if a.ghostPruneDone != nil {
		<-a.ghostPruneDone
	}
}

func (a *App) closeSteps(ctx context.Context) []func() error {
	steps := make([]func() error, 0, 5)

	if a.webhook != nil {
		steps = append(steps, a.webhook.Close)
	}

	if a.botCloser != nil {
		steps = append(steps, a.botCloser.Close)
	}

	if a.server != nil {
		steps = append(steps, func() error { return a.shutdownHTTPServer(ctx) })
	}

	if a.quotaDB != nil {
		steps = append(steps, a.quotaDB.Close)
	}

	if a.metadataPool != nil {
		steps = append(steps, func() error {
			a.metadataPool.Close()
			return nil
		})
	}

	return steps
}

func (a *App) shutdownHTTPServer(ctx context.Context) error {
	if err := a.server.Shutdown(ctx); err != nil && !errors.Is(err, http.ErrServerClosed) {
		return fmt.Errorf("shutdown http server: %w", err)
	}

	return nil
}

func (a *App) routes() http.Handler {
	mux := http.NewServeMux()
	mux.Handle(iris.PathWebhook, a.webhook)

	if a.metrics != nil && (a.cfg == nil || a.cfg.MetricsPublicEnabled) {
		mux.Handle("/metrics", a.metrics.Handler())
	}

	if a.cfg != nil && a.cfg.AdminEnabled && a.sessionStore != nil {
		adminLimiter := admin.NewRateLimiter(a.cfg.AdminRateLimit, a.cfg.AdminRateWindow)

		adminAuthorizer := admin.NewAuthorizer(a.cfg.AdminToken, a.cfg.AdminUserIDs, a.cfg.AdminUserRoles, adminLimiter)
		if a.metrics != nil {
			mux.Handle("/admin/metrics", adminAuthorizer.Wrap(admin.RoleViewer, a.metrics.Handler()))
		}

		mux.Handle("/admin/", admin.NewHandlerWithAuthorizer(adminAuthorizer, a.startedAt, func(ctx context.Context) admin.StatusResponse {
			status := a.dependencyStatus(ctx)
			return admin.BuildStatusResponse(a.cfg, a.metrics, status.Deps, status.Problems)
		}, a.sessionStore, nil, admin.NewValkeyAuditLog(a.valkeyClient, a.cfg.AdminAuditMaxEntries, a.cfg.AdminAuditRetention)))
	}

	RegisterHealthRoutes(mux, HealthRoutesOptions{
		DependencyStatus: func(ctx context.Context) (admin.DependencyStatus, []string) {
			status := a.cachedDependencyStatus(ctx)
			return status.Deps, status.Problems
		},
		ReadyTimeout:           2 * time.Second,
		ReadyIncludeDependency: false,
	})

	return otelhttp.NewHandler(mux, "http.server",
		otelhttp.WithFilter(func(r *http.Request) bool {
			switch r.URL.Path {
			case iris.PathHealth, iris.PathReady, "/metrics":
				return false
			default:
				return true
			}
		}),
	)
}

func (a *App) dependencyStatus(ctx context.Context) DependencyStatusSnapshot {
	checks := []DependencyCheck{
		NewValkeyDependencyCheck(a.valkeyClient),
		NewBoolPingDependencyCheck("iris", a.irisClient, func(report *admin.DependencyStatus) { report.Iris = true }),
	}

	if a.cfg != nil && a.cfg.LongTermMemoryEnabled {
		checks = append(checks, NewBoolPingDependencyCheck("memory-service", a.memoryClient, func(report *admin.DependencyStatus) { report.MemoryService = true }))
	}

	if a.quotaDB != nil {
		checks = append(checks, NewDependencyCheck("quota-db", func(checkCtx context.Context) bool {
			return a.quotaDB.PingContext(checkCtx) == nil
		}, func(report *admin.DependencyStatus) {
			report.QuotaDB = true
		}))
	}

	return EvaluateDependencyStatus(ctx, checks...)
}

func (a *App) cachedDependencyStatus(ctx context.Context) DependencyStatusSnapshot {
	return CachedDependencyStatus(ctx, a.readyCache, a.dependencyStatus)
}

func openQuotaDB(ctx context.Context, databaseURL string, cfg *config.Config, logger *slog.Logger) *sql.DB {
	if databaseURL == "" {
		return nil
	}

	db, err := sql.Open("pgx", databaseURL)
	if err != nil {
		logger.Warn("quota_db_open_failed", slog.Any("error", err))

		return nil
	}

	dbpool.Configure(db, dbpool.PoolConfig{
		MaxOpenConns:    cfg.DatabaseMaxOpenConns,
		MaxIdleConns:    cfg.DatabaseMaxIdleConns,
		ConnMaxLifetime: cfg.DatabaseConnMaxLifetime,
		ConnMaxIdleTime: cfg.DatabaseConnMaxIdleTime,
	})

	if pingErr := db.PingContext(ctx); pingErr != nil {
		logger.Warn("quota_db_ping_failed", slog.Any("error", pingErr))

		if closeErr := db.Close(); closeErr != nil {
			logger.Warn("quota_db_close_failed", slog.Any("error", closeErr))
		}

		return nil
	}

	return db
}

func openMetadataRepo(ctx context.Context, databaseURL string, cfg *config.Config, logger *slog.Logger) (*pgxpool.Pool, *session.PGMetadataRepo, error) {
	if databaseURL == "" {
		return nil, nil, errors.New("DATABASE_URL is required for bot session metadata")
	}

	poolCfg, err := pgxpool.ParseConfig(databaseURL)
	if err != nil {
		return nil, nil, fmt.Errorf("parse metadata database url: %w", err)
	}

	if cfg.DatabaseMaxOpenConns > 0 {
		poolCfg.MaxConns = clampPoolConns(cfg.DatabaseMaxOpenConns)
	}

	if cfg.DatabaseConnMaxLifetime > 0 {
		poolCfg.MaxConnLifetime = cfg.DatabaseConnMaxLifetime
	}

	if cfg.DatabaseConnMaxIdleTime > 0 {
		poolCfg.MaxConnIdleTime = cfg.DatabaseConnMaxIdleTime
	}

	pool, err := pgxpool.NewWithConfig(ctx, poolCfg)
	if err != nil {
		return nil, nil, fmt.Errorf("open metadata database pool: %w", err)
	}

	repo := session.NewPGMetadataRepo(pool)
	if bootstrapErr := repo.Bootstrap(ctx); bootstrapErr != nil {
		pool.Close()

		return nil, nil, fmt.Errorf("bootstrap metadata repository: %w", bootstrapErr)
	}

	logger.Info("session_metadata_repo_ready")

	return pool, repo, nil
}

func clampPoolConns(value int) int32 {
	if value < 0 {
		return 0
	}

	if value > math.MaxInt32 {
		return math.MaxInt32
	}

	return int32(value)
}

func evaluateBotDependencyStatus(ctx context.Context, memoryEnabled bool, valkeyClient valkey.Client, memoryClient *memoryhttp.Client, irisClient *iris.H2CClient, quotaDB *sql.DB) DependencyStatusSnapshot {
	checks := []DependencyCheck{
		NewValkeyDependencyCheck(valkeyClient),
		NewBoolPingDependencyCheck("iris", irisClient, func(report *admin.DependencyStatus) { report.Iris = true }),
	}

	if memoryEnabled {
		checks = append(checks, NewBoolPingDependencyCheck("memory-service", memoryClient, func(report *admin.DependencyStatus) { report.MemoryService = true }))
	}

	if quotaDB != nil {
		checks = append(checks, NewDependencyCheck("quota-db", func(checkCtx context.Context) bool {
			return quotaDB.PingContext(checkCtx) == nil
		}, func(report *admin.DependencyStatus) {
			report.QuotaDB = true
		}))
	}

	return EvaluateDependencyStatus(ctx, checks...)
}

func buildGeminiClient(ctx context.Context, cfg *config.Config, promptStore *prompt.Store, logger *slog.Logger) (*gemini.Client, error) {
	var opts []gemini.ClientOption

	if cfg.GCPImageLocation != "" && cfg.GCPImageLocation != cfg.GCPLocation {
		imageAPI, err := gemini.NewImageModelAPI(ctx, cfg.GCPProject, cfg.GCPImageLocation, cfg.GeminiTimeout, logger)
		if err != nil {
			logger.Warn("gemini_image_model_api_init_failed", slog.Any("error", err))
		} else {
			opts = append(opts, gemini.WithImageModels(imageAPI))
		}
	}

	client, err := gemini.NewClient(
		ctx, cfg.GCPProject, cfg.GCPLocation,
		cfg.GeminiIndexModel, cfg.GeminiEmbeddingModel, cfg.GeminiEmbeddingDim,
		cfg.GeminiVisionModel, cfg.GeminiImageGenModel,
		cfg.GeminiTimeout, promptStore, logger,
		opts...,
	)
	if err != nil {
		return nil, fmt.Errorf("create gemini client: %w", err)
	}

	return client, nil
}

// imageCreatorIface mirrors bot.imageCreator for use in the app wiring layer.
type imageCreatorIface interface {
	GenerateImage(ctx context.Context, prompt, systemInstruction string) (*bot.DrawImageResult, error)
}

type imagePromptPreparingCreator struct {
	inner        imageCreatorIface
	promptClient *cliproxy.Client
	prompts      *prompt.Store
	logger       *slog.Logger
}

type imagePromptPreparationResult struct {
	ShouldGround     bool
	GroundingApplied bool
	RewriteApplied   bool
	Reason           string
}

type geminiImageCreatorAdapter struct {
	client *gemini.Client
}

func (a *geminiImageCreatorAdapter) GenerateImage(ctx context.Context, userPrompt, systemInstruction string) (*bot.DrawImageResult, error) {
	result, err := a.client.GenerateImage(ctx, userPrompt, systemInstruction)
	if err != nil {
		return nil, fmt.Errorf("generate image: %w", err)
	}

	return &bot.DrawImageResult{
		Text:      result.Text,
		ImageData: result.ImageData,
		MIMEType:  result.MIMEType,
	}, nil
}

type cliproxyImageCreatorAdapter struct {
	client *cliproxy.Client
}

type ima2ImageCreatorAdapter struct {
	client *ima2.Client
}

func (a *ima2ImageCreatorAdapter) GenerateImage(ctx context.Context, userPrompt, _ string) (*bot.DrawImageResult, error) {
	result, err := a.client.GenerateImage(ctx, withVisibleTextContract(userPrompt))
	if err != nil {
		if errors.Is(err, ima2.ErrSafetyRefusal) {
			return nil, imageGenerationRefusedError{err: err}
		}

		return nil, fmt.Errorf("generate image: %w", err)
	}

	return &bot.DrawImageResult{
		ImageData: result.ImageData,
		MIMEType:  result.MIMEType,
	}, nil
}

func (a *ima2ImageCreatorAdapter) GenerateImageEdit(ctx context.Context, req *bot.DrawImageEditRequest) (*bot.DrawImageResult, error) {
	if req == nil {
		return nil, errors.New("image edit request is nil")
	}

	result, err := a.client.EditImage(ctx, ima2.EditRequest{
		Prompt:    withVisibleTextContract(req.Prompt),
		ImageData: append([]byte(nil), req.BaseImage.Data...),
		MIMEType:  req.BaseImage.MIMEType,
	})
	if err != nil {
		if errors.Is(err, ima2.ErrSafetyRefusal) {
			return nil, imageGenerationRefusedError{err: err}
		}

		return nil, fmt.Errorf("generate image edit: %w", err)
	}

	return &bot.DrawImageResult{
		ImageData: result.ImageData,
		MIMEType:  result.MIMEType,
	}, nil
}

func withVisibleTextContract(promptText string) string {
	trimmed := strings.TrimSpace(promptText)
	if trimmed == "" || hasVisibleTextContract(trimmed) {
		return trimmed
	}

	return strings.TrimSpace(trimmed + "\n\n" + visibleTextContract())
}

func hasVisibleTextContract(promptText string) bool {
	return strings.Contains(promptText, "Visible text contract:\n- Allowed visible text:") &&
		strings.Contains(promptText, "\n- Visible text is protected literal data.") &&
		strings.Contains(promptText, "\n- Do not add any other visible text")
}

func visibleTextContract() string {
	return `Visible text contract:
- Allowed visible text: only exact visible text explicitly requested by the user in the prompt above; if no visible text is explicitly requested, none.
- Visible text is protected literal data.
- Do not translate, paraphrase, correct, romanize, abbreviate, summarize, or replace allowed visible text.
- Do not add any other visible text, letters, numbers, logos, labels, signs, captions, watermarks, pseudo-text, or fake writing.`
}

type imageGenerationRefusedError struct {
	err error
}

func (e imageGenerationRefusedError) Error() string {
	return "generate image: " + e.err.Error()
}

func (e imageGenerationRefusedError) Unwrap() error {
	return e.err
}

func (e imageGenerationRefusedError) Is(target error) bool {
	return target == bot.ErrImageGenerationRefused
}

func (a *cliproxyImageCreatorAdapter) GenerateImage(ctx context.Context, userPrompt, systemInstruction string) (*bot.DrawImageResult, error) {
	instructions := strings.TrimSpace(systemInstruction)
	if instructions != "" {
		instructions += "\n\n"
	}

	instructions += imageGenerationVisibleTextToolInstruction() + "\n\n"
	instructions += "Use the image_generation tool to create the requested image. Return the image generation result."

	result, err := a.client.GenerateImage(ctx, &cliproxy.ImageGenerationRequest{
		Prompt:       userPrompt,
		Instructions: instructions,
		Model:        "gpt-5.4",
		Size:         "1024x1024",
		Quality:      "high",
		Action:       "generate",
		OutputFormat: "png",
	})
	if err != nil {
		if errors.Is(err, cliproxy.ErrNoGeneratedImage) {
			return nil, fmt.Errorf("generate image: %w", gemini.ErrNoImagePart)
		}

		return nil, fmt.Errorf("generate image: %w", err)
	}

	return &bot.DrawImageResult{
		Text:      result.Text,
		ImageData: result.ImageData,
		MIMEType:  result.MIMEType,
	}, nil
}

func (a *cliproxyImageCreatorAdapter) GenerateImageEdit(ctx context.Context, req *bot.DrawImageEditRequest) (*bot.DrawImageResult, error) {
	if req == nil {
		return nil, errors.New("image edit request is nil")
	}

	instructions := strings.TrimSpace(req.SystemInstruction)
	if instructions != "" {
		instructions += "\n\n"
	}

	instructions += imageGenerationVisibleTextToolInstruction() + "\n\n"
	instructions += "Use the image_generation tool with the provided input image. Return the image generation result."

	action := "edit"

	if req.Refresh {
		action = "generate"
	}

	result, err := a.client.GenerateImage(ctx, &cliproxy.ImageGenerationRequest{
		Prompt:       req.Prompt,
		Instructions: instructions,
		Model:        "gpt-5.4",
		Size:         "1024x1024",
		Quality:      "high",
		Action:       action,
		OutputFormat: "png",
		InputImages: []cliproxy.ImageGenerationInputImage{
			{
				Data:     append([]byte(nil), req.BaseImage.Data...),
				MIMEType: req.BaseImage.MIMEType,
				Detail:   "high",
			},
		},
	})
	if err != nil {
		if errors.Is(err, cliproxy.ErrNoGeneratedImage) {
			return nil, fmt.Errorf("generate image edit: %w", gemini.ErrNoImagePart)
		}

		return nil, fmt.Errorf("generate image edit: %w", err)
	}

	return &bot.DrawImageResult{
		Text:      result.Text,
		ImageData: result.ImageData,
		MIMEType:  result.MIMEType,
	}, nil
}

func imageGenerationVisibleTextToolInstruction() string {
	return "The visible text contract is a hard constraint. Do not alter allowed visible text during prompt revision or optimization. Do not add any other visible text."
}

func (a *imagePromptPreparingCreator) GenerateImage(ctx context.Context, userPrompt, systemInstruction string) (*bot.DrawImageResult, error) {
	if a == nil || a.inner == nil {
		return nil, errors.New("image creator is nil")
	}

	finalPrompt, prepResult := a.resolvePreparedImagePrompt(ctx, userPrompt)
	a.logImagePromptPreparationResult(prepResult)

	imageResult, err := a.inner.GenerateImage(ctx, finalPrompt, systemInstruction)
	if err != nil {
		return nil, fmt.Errorf("generate image with prepared prompt: %w", err)
	}

	return imageResult, nil
}

func (a *imagePromptPreparingCreator) GenerateImageEdit(ctx context.Context, req *bot.DrawImageEditRequest) (*bot.DrawImageResult, error) {
	if a == nil || a.inner == nil {
		return nil, errors.New("image creator is nil")
	}

	if req == nil {
		return nil, errors.New("image edit request is nil")
	}

	finalPrompt, prepResult := a.resolvePreparedImagePrompt(ctx, req.Prompt)
	a.logImagePromptPreparationResult(prepResult)

	editReq := *req

	editReq.Prompt = finalPrompt
	editReq.FallbackPrompt = a.preparedDrawEditFallbackPrompt(&editReq)

	editor, ok := a.inner.(interface {
		GenerateImageEdit(context.Context, *bot.DrawImageEditRequest) (*bot.DrawImageResult, error)
	})
	if !ok {
		result, err := a.inner.GenerateImage(ctx, botDrawEditFallbackPrompt(&editReq), editReq.SystemInstruction)
		if err != nil {
			return nil, fmt.Errorf("generate image edit fallback with prepared prompt: %w", err)
		}

		return result, nil
	}

	imageResult, err := editor.GenerateImageEdit(ctx, &editReq)
	if err != nil {
		return nil, fmt.Errorf("generate image edit with prepared prompt: %w", err)
	}

	return imageResult, nil
}

func (a *imagePromptPreparingCreator) preparedDrawEditFallbackPrompt(req *bot.DrawImageEditRequest) string {
	if req == nil {
		return ""
	}

	if req.Refresh {
		return req.Prompt
	}

	previous := strings.TrimSpace(req.PreviousPrompt)
	latest := strings.TrimSpace(req.Prompt)

	if previous == "" {
		return latest
	}

	if a != nil && a.prompts != nil {
		rendered, err := a.prompts.Render("image_generation.edit_fallback_user", map[string]string{
			"previous": previous,
			"latest":   latest,
		})
		if err == nil {
			return strings.TrimSpace(rendered)
		}

		if a.logger != nil {
			a.logger.Warn("image_edit_fallback_prompt_render_failed", slog.Any("error", err))
		}
	}

	return strings.TrimSpace("Previous image prompt:\n" + previous + "\n\nApply this edit in the next image:\n" + latest)
}

func (a *imagePromptPreparingCreator) resolvePreparedImagePrompt(ctx context.Context, userPrompt string) (string, imagePromptPreparationResult) {
	trimmedPrompt := strings.TrimSpace(userPrompt)
	if trimmedPrompt == "" {
		return "", imagePromptPreparationResult{Reason: "empty_prompt"}
	}

	shouldGround, reason := a.shouldGroundImagePrompt(ctx, trimmedPrompt)
	if shouldGround {
		groundedPrompt, err := a.generateGroundedImagePrompt(ctx, trimmedPrompt)
		if err == nil {
			return groundedPrompt, imagePromptPreparationResult{
				ShouldGround:     true,
				GroundingApplied: true,
				Reason:           "grounded_prompt_generated",
			}
		}

		a.logImagePromptPreparationFailure("grounding_generation_failed", err)

		rewrittenPrompt, rewriteErr := a.rewriteImagePrompt(ctx, trimmedPrompt)
		if rewriteErr == nil {
			return rewrittenPrompt, imagePromptPreparationResult{
				ShouldGround:   true,
				RewriteApplied: true,
				Reason:         "grounding_failed_rewritten_prompt_generated",
			}
		}

		a.logImagePromptPreparationFailure("rewrite_generation_failed", rewriteErr)

		return trimmedPrompt, imagePromptPreparationResult{
			ShouldGround: true,
			Reason:       "grounding_failed_rewrite_failed",
		}
	}

	rewrittenPrompt, err := a.rewriteImagePrompt(ctx, trimmedPrompt)
	if err != nil {
		a.logImagePromptPreparationFailure("rewrite_generation_failed", err)

		return trimmedPrompt, imagePromptPreparationResult{
			ShouldGround: false,
			Reason:       reason,
		}
	}

	return rewrittenPrompt, imagePromptPreparationResult{
		ShouldGround:   false,
		RewriteApplied: true,
		Reason:         "rewritten_prompt_generated",
	}
}

func (a *imagePromptPreparingCreator) generateGroundedImagePrompt(ctx context.Context, userPrompt string) (string, error) {
	systemPrompt, err := a.loadImageGroundingSystemPrompt()
	if err != nil {
		return "", fmt.Errorf("load image grounding prompt: %w", err)
	}

	grounded, err := a.promptClient.Complete(ctx, &cliproxy.CompletionRequest{
		Messages: []cliproxy.Message{
			{Role: "system", Content: systemPrompt},
			{Role: "user", Content: userPrompt},
		},
		AllowWebSearch:  true,
		Model:           "gpt-5.4-mini",
		ReasoningEffort: "low",
	})
	if err != nil {
		return "", fmt.Errorf("generate grounded image prompt: %w", err)
	}

	if normalized := normalizePreparedImagePrompt(grounded.Text); normalized != "" {
		return normalized, nil
	}

	return "", errors.New("grounded prompt is empty")
}

func (a *imagePromptPreparingCreator) rewriteImagePrompt(ctx context.Context, userPrompt string) (string, error) {
	systemPrompt, err := a.loadImageRewriteSystemPrompt()
	if err != nil {
		return "", fmt.Errorf("load image rewrite prompt: %w", err)
	}

	rewritten, err := a.promptClient.Complete(ctx, &cliproxy.CompletionRequest{
		Messages: []cliproxy.Message{
			{Role: "system", Content: systemPrompt},
			{Role: "user", Content: userPrompt},
		},
		Model:           "gpt-5.4-mini",
		ReasoningEffort: "low",
	})
	if err != nil {
		return "", fmt.Errorf("rewrite image prompt: %w", err)
	}

	if normalized := normalizePreparedImagePrompt(rewritten.Text); normalized != "" {
		return normalized, nil
	}

	return "", errors.New("rewritten prompt is empty")
}

//nolint:gocritic // bool + reason을 같이 반환하면 호출부 의도가 가장 직접적으로 드러난다.
func (a *imagePromptPreparingCreator) shouldGroundImagePrompt(ctx context.Context, userPrompt string) (bool, string) {
	if strings.TrimSpace(userPrompt) == "" {
		return false, "empty_prompt"
	}

	systemPrompt, err := a.loadImageGroundingClassifierSystemPrompt()
	if err != nil {
		a.logImagePromptPreparationFailure("classifier_prompt_load_failed", err)

		return false, "classifier_prompt_load_failed"
	}

	out, err := a.promptClient.Complete(ctx, &cliproxy.CompletionRequest{
		Messages: []cliproxy.Message{
			{Role: "system", Content: systemPrompt},
			{Role: "user", Content: userPrompt},
		},
		Model:           "gpt-5.4-mini",
		ReasoningEffort: "low",
		ResponseFormat: &cliproxy.ResponseFormat{
			Name:   "image_grounding_decision",
			Strict: true,
			Schema: imageGroundingDecisionSchema(),
		},
	})
	if err != nil {
		a.logImagePromptPreparationFailure("classifier_generation_failed", err)

		return false, "classifier_generation_failed"
	}

	var decision struct {
		ShouldGround bool `json:"should_ground"`
	}

	if err := jsonx.Unmarshal([]byte(out.Text), &decision); err != nil {
		a.logImagePromptPreparationFailure("classifier_parse_failed", err)

		return false, "classifier_parse_failed"
	}

	if decision.ShouldGround {
		return true, "classifier_positive"
	}

	return false, "classifier_negative"
}

func (a *imagePromptPreparingCreator) loadImageRewriteSystemPrompt() (string, error) {
	if a.prompts == nil {
		return "", errors.New("prompt store is nil")
	}

	text, err := a.prompts.Static("image_generation.rewrite_system")
	if err != nil {
		return "", fmt.Errorf("load image rewrite system prompt: %w", err)
	}

	return strings.TrimSpace(text), nil
}

func (a *imagePromptPreparingCreator) loadImageGroundingClassifierSystemPrompt() (string, error) {
	if a.prompts == nil {
		return "", errors.New("prompt store is nil")
	}

	text, err := a.prompts.Static("image_generation.grounding_classifier_system")
	if err != nil {
		return "", fmt.Errorf("load image grounding classifier system prompt: %w", err)
	}

	return strings.TrimSpace(text), nil
}

func (a *imagePromptPreparingCreator) loadImageGroundingSystemPrompt() (string, error) {
	if a.prompts == nil {
		return "", errors.New("prompt store is nil")
	}

	text, err := a.prompts.Static("image_generation.grounding_system")
	if err != nil {
		return "", fmt.Errorf("load image grounding system prompt: %w", err)
	}

	return strings.TrimSpace(text), nil
}

func (a *imagePromptPreparingCreator) logImagePromptPreparationFailure(reason string, err error) {
	if a == nil || a.logger == nil {
		return
	}

	attrs := []any{slog.String("reason", reason)}

	if err != nil {
		attrs = append(attrs, slog.Any("error", err))
	}

	a.logger.Warn("draw_image_prompt_preparation_skipped", attrs...)
}

func (a *imagePromptPreparingCreator) logImagePromptPreparationResult(result imagePromptPreparationResult) {
	if a == nil || a.logger == nil {
		return
	}

	a.logger.Info("draw_image_prompt_preparation_result",
		slog.Bool("should_ground", result.ShouldGround),
		slog.Bool("grounding_applied", result.GroundingApplied),
		slog.Bool("rewrite_applied", result.RewriteApplied),
		slog.String("reason", result.Reason),
	)
}

func normalizePreparedImagePrompt(text string) string {
	normalized := strings.TrimSpace(text)

	normalized = strings.Trim(normalized, "`")
	normalized = strings.TrimSpace(normalized)
	normalized = strings.Trim(normalized, "\"")
	normalized = strings.TrimSpace(normalized)

	return normalized
}

func botDrawEditFallbackPrompt(req *bot.DrawImageEditRequest) string {
	if req == nil {
		return ""
	}

	if rendered := strings.TrimSpace(req.FallbackPrompt); rendered != "" {
		return rendered
	}

	if req.Refresh {
		return req.Prompt
	}

	previous := strings.TrimSpace(req.PreviousPrompt)
	latest := strings.TrimSpace(req.Prompt)

	if previous == "" {
		return latest
	}

	return strings.TrimSpace("Previous image prompt:\n" + previous + "\n\nApply this edit in the next image:\n" + latest)
}

func imageGroundingDecisionSchema() map[string]any {
	return map[string]any{
		"type": "object",
		"properties": map[string]any{
			"should_ground": map[string]any{
				"type": "boolean",
			},
		},
		"required":             []string{"should_ground"},
		"additionalProperties": false,
	}
}

func mapHits(hits []memorytransport.SearchHit) []bot.MemoryHit {
	if len(hits) == 0 {
		return nil
	}

	out := make([]bot.MemoryHit, 0, len(hits))
	for _, hit := range hits {
		out = append(out, bot.MemoryHit{ID: hit.ID, Score: hit.Score})
	}

	return out
}

func mapRecords(records []memorytransport.Record) []bot.MemoryRecord {
	if len(records) == 0 {
		return nil
	}

	out := make([]bot.MemoryRecord, 0, len(records))
	for i := range records {
		out = append(out, bot.MemoryRecord{
			ID:         records[i].ID,
			Title:      records[i].Title,
			Summary:    records[i].Summary,
			Body:       records[i].Body,
			Tags:       records[i].Tags,
			Importance: records[i].Importance,
			CreatedAt:  records[i].CreatedAt,
			UpdatedAt:  records[i].UpdatedAt,
		})
	}

	return out
}

func newLogger(level slog.Level, _, dir, fileName string) (*slog.Logger, io.Closer, error) {
	if strings.TrimSpace(dir) == "" {
		dir = "logs"
	}

	if strings.TrimSpace(fileName) == "" {
		fileName = "bot.log"
	}

	if err := os.MkdirAll(dir, 0o750); err != nil {
		return nil, nil, fmt.Errorf("create log dir: %w", err)
	}

	logFile := &lumberjack.Logger{
		Filename:   filepath.Join(dir, fileName),
		MaxSize:    50,
		MaxBackups: 3,
		MaxAge:     14,
		Compress:   true,
	}

	writer := io.MultiWriter(os.Stdout, logFile)
	handler := tint.NewHandler(writer, &tint.Options{
		Level:      level,
		TimeFormat: time.RFC3339,
		AddSource:  true,
		NoColor:    true,
		ReplaceAttr: func(_ []string, attr slog.Attr) slog.Attr {
			if attr.Key != slog.TimeKey || attr.Value.Kind() != slog.KindTime {
				return attr
			}

			return slog.Attr{
				Key:   attr.Key,
				Value: slog.TimeValue(attr.Value.Time().In(logKoreaStandardTime)),
			}
		},
	})
	logger := slog.New(handler)
	slog.SetDefault(logger)
	logger.Info("file_logging_enabled", slog.String("path", logFile.Filename))

	return logger, logFile, nil
}

func WriteJSON(w http.ResponseWriter, status int, payload any) {
	jsonx.WriteResponse(w, status, payload, func(err error) {
		slog.Error("encode app json response", "error", err)
	})
}

func writeJSON(w http.ResponseWriter, status int, payload any) {
	WriteJSON(w, status, payload)
}

func newValkeyClient(rawURL string, disableCache bool) (valkey.Client, error) {
	u, err := url.Parse(strings.TrimSpace(rawURL))
	if err != nil {
		return nil, fmt.Errorf("parse valkey url: %w", err)
	}

	if u.Host == "" {
		return nil, errors.New("valkey url missing host")
	}

	addr := u.Host
	if !strings.Contains(addr, ":") {
		addr += ":6379"
	}

	db := 0

	if trimmedPath := strings.TrimPrefix(u.Path, "/"); trimmedPath != "" {
		db, err = strconv.Atoi(trimmedPath)
		if err != nil {
			return nil, fmt.Errorf("parse valkey db: %w", err)
		}
	}

	var tlsConfig *tls.Config

	if strings.EqualFold(u.Scheme, "rediss") {
		host, _, splitErr := net.SplitHostPort(addr)
		if splitErr != nil {
			host = addr
		}

		tlsConfig = &tls.Config{MinVersion: tls.VersionTLS12, ServerName: host}
	}

	opts := valkey.ClientOption{InitAddress: []string{addr}, DisableCache: disableCache, SelectDB: db, TLSConfig: tlsConfig}

	if u.User != nil {
		opts.Username = u.User.Username()

		password, _ := u.User.Password()

		opts.Password = password
	}

	vc, err := valkey.NewClient(opts)
	if err != nil {
		return nil, fmt.Errorf("create valkey client: %w", err)
	}

	return vc, nil
}

func NewLoggerForReuse(level slog.Level, format, dir, fileName string) (*slog.Logger, io.Closer, error) {
	logger, closer, err := newLogger(level, format, dir, fileName)
	if err != nil {
		return nil, nil, fmt.Errorf("create reusable logger: %w", err)
	}

	return logger, closer, nil
}

func NewValkeyClientForReuse(rawURL string, disableCache bool) (valkey.Client, error) {
	vc, err := newValkeyClient(rawURL, disableCache)
	if err != nil {
		return nil, fmt.Errorf("create reusable valkey client: %w", err)
	}

	return vc, nil
}
