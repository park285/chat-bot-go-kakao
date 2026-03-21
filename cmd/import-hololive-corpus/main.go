package main

import (
	"context"
	"errors"
	"flag"
	"fmt"
	"log/slog"
	"os"
	"strings"
	"time"

	"gorm.io/driver/postgres"
	"gorm.io/gorm"
	gormlogger "gorm.io/gorm/logger"

	"github.com/kapu/chat-bot-go-kakao/internal/cmdutil"
	"github.com/kapu/chat-bot-go-kakao/internal/corpus"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
	"github.com/kapu/chat-bot-go-kakao/internal/memory"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

type sourceMajorEventRow struct {
	ExternalID     string    `gorm:"column:external_id"`
	Type           string    `gorm:"column:type"`
	Title          string    `gorm:"column:title"`
	Link           string    `gorm:"column:link"`
	Description    string    `gorm:"column:description"`
	MembersText    string    `gorm:"column:members_text"`
	Status         string    `gorm:"column:status"`
	LinkStatus     string    `gorm:"column:link_status"`
	PubDate        time.Time `gorm:"column:pub_date"`
	EventStartDate time.Time `gorm:"column:event_start_date"`
	EventEndDate   time.Time `gorm:"column:event_end_date"`
	UpdatedAt      time.Time `gorm:"column:updated_at"`
}

const minimalPromptStoreYAML = `
memory:
  extract:
    system: "unused"
    user: "unused"
`

func main() {
	if err := cmdutil.LoadDotEnvFile(".env"); err != nil {
		cmdutil.Exitf("load .env: %v", err)
	}

	opts := parseCorpusImportOptions()

	logger := slog.New(slog.NewTextHandler(os.Stdout, &slog.HandlerOptions{Level: slog.LevelInfo}))

	validateCorpusImportOptions(opts)

	ctx := context.Background()

	rows, err := loadMajorEvents(ctx, opts.sourceDSN, opts.limit)
	if err != nil {
		cmdutil.Exitf("load hololive major events: %v", err)
	}

	if len(rows) == 0 {
		logger.Info("no hololive rows found")
		return
	}

	if opts.dryRun {
		logDryRunRows(logger, rows, opts.scopeKey)
		return
	}

	geminiOpts := loadCorpusGeminiOptions()

	prompts, err := prompt.NewStoreFromYAML(minimalPromptStoreYAML)
	if err != nil {
		cmdutil.Exitf("create minimal prompt store: %v", err)
	}

	geminiClient, err := gemini.NewClient(ctx, geminiOpts.apiKey, geminiOpts.indexModel, geminiOpts.embedModel, geminiOpts.embedDim, "", geminiOpts.timeout, prompts, logger)
	if err != nil {
		cmdutil.Exitf("create gemini client: %v", err)
	}

	store, err := memory.NewStore(ctx, opts.targetDSN, geminiOpts.embedDim, memory.StoreOptions{BootstrapEnabled: true}, logger)
	if err != nil {
		cmdutil.Exitf("create target memory store: %v", err)
	}
	defer store.Close()

	imported := importMajorEvents(ctx, store, geminiClient, rows, strings.TrimSpace(opts.scopeKey))

	logger.Info("hololive corpus import complete", slog.Int("rows", imported), slog.String("scope", strings.TrimSpace(opts.scopeKey)))
}

type corpusImportOptions struct {
	sourceDSN string
	targetDSN string
	scopeKey  string
	limit     int
	dryRun    bool
}

type corpusGeminiOptions struct {
	apiKey     string
	embedModel string
	indexModel string
	embedDim   int
	timeout    time.Duration
}

func parseCorpusImportOptions() corpusImportOptions {
	sourceDSN := flag.String("source-dsn", cmdutil.Env("HOLOLIVE_DATABASE_URL", ""), "hololive source postgres dsn")
	targetDSN := flag.String("target-dsn", cmdutil.Env("DATABASE_URL", ""), "chatbot target postgres dsn")
	scopeKey := flag.String("scope", cmdutil.Env("HOLOLIVE_CORPUS_SCOPE", corpus.DefaultHololiveScope), "target corpus scope")
	limit := flag.Int("limit", cmdutil.EnvInt("HOLOLIVE_IMPORT_LIMIT", 0), "max records to import (0 = all)")
	dryRun := flag.Bool("dry-run", false, "preview rows without embedding/upsert")

	flag.Parse()

	return corpusImportOptions{
		sourceDSN: *sourceDSN,
		targetDSN: *targetDSN,
		scopeKey:  *scopeKey,
		limit:     *limit,
		dryRun:    *dryRun,
	}
}

func validateCorpusImportOptions(opts corpusImportOptions) {
	if strings.TrimSpace(opts.sourceDSN) == "" {
		cmdutil.Exitf("HOLOLIVE_DATABASE_URL or -source-dsn is required")
	}

	if strings.TrimSpace(opts.targetDSN) == "" && !opts.dryRun {
		cmdutil.Exitf("DATABASE_URL or -target-dsn is required")
	}
}

func logDryRunRows(logger *slog.Logger, rows []sourceMajorEventRow, scopeKey string) {
	logger.Info("dry-run hololive corpus import", slog.Int("rows", len(rows)), slog.String("scope", strings.TrimSpace(scopeKey)))

	for i := range rows {
		if i >= 5 {
			break
		}

		row := &rows[i]
		logger.Info("hololive row", slog.String("title", row.Title), slog.String("type", row.Type), slog.String("status", row.Status))
	}
}

func loadCorpusGeminiOptions() corpusGeminiOptions {
	apiKey := cmdutil.Env("GEMINI_API_KEY", "")
	if apiKey == "" {
		cmdutil.Exitf("GEMINI_API_KEY is required")
	}

	return corpusGeminiOptions{
		apiKey:     apiKey,
		embedModel: cmdutil.Env("MEMORY_EMBED_MODEL", "gemini-embedding-2-preview"),
		indexModel: cmdutil.Env("MEMORY_INDEX_MODEL", "gemini-3.1-flash-lite-preview"),
		embedDim:   cmdutil.EnvInt("MEMORY_EMBED_DIM", 1536),
		timeout:    cmdutil.EnvDuration("GEMINI_TIMEOUT", 20*time.Second),
	}
}

func importMajorEvents(ctx context.Context, store *memory.Store, geminiClient *gemini.Client, rows []sourceMajorEventRow, scopeKey string) int {
	imported := 0

	for i := range rows {
		row := &rows[i]

		upsert, err := buildUpsert(ctx, geminiClient, row, scopeKey)
		if err != nil {
			cmdutil.Exitf("build upsert for %q: %v", row.Title, err)
		}

		if err := store.Upsert(ctx, &upsert); err != nil {
			cmdutil.Exitf("upsert %q: %v", row.Title, err)
		}

		imported++
	}

	return imported
}

func buildUpsert(ctx context.Context, geminiClient *gemini.Client, row *sourceMajorEventRow, scopeKey string) (memory.UpsertInput, error) {
	upsert := corpus.HololiveMajorEventToUpsertInput(&corpus.HololiveMajorEvent{
		ExternalID:     row.ExternalID,
		Type:           row.Type,
		Title:          row.Title,
		Link:           row.Link,
		Description:    row.Description,
		MembersText:    row.MembersText,
		Status:         row.Status,
		LinkStatus:     row.LinkStatus,
		PubDate:        row.PubDate,
		EventStartDate: row.EventStartDate,
		EventEndDate:   row.EventEndDate,
		UpdatedAt:      row.UpdatedAt,
	}, scopeKey, geminiClient.EmbeddingModel(), geminiClient.IndexModel(), nil)

	document := strings.TrimSpace(strings.Join([]string{upsert.Title, upsert.Summary, upsert.Body}, "\n"))
	if document == "" {
		return memory.UpsertInput{}, errors.New("document is empty")
	}

	embedding, err := geminiClient.EmbedDocument(ctx, upsert.Title, document)
	if err != nil {
		return memory.UpsertInput{}, fmt.Errorf("embed document: %w", err)
	}

	upsert.Embedding = embedding

	return upsert, nil
}

func loadMajorEvents(ctx context.Context, dsn string, limit int) ([]sourceMajorEventRow, error) {
	db, err := gorm.Open(postgres.Open(strings.TrimSpace(dsn)), &gorm.Config{
		Logger: gormlogger.Default.LogMode(gormlogger.Silent),
	})
	if err != nil {
		return nil, fmt.Errorf("connect hololive source db: %w", err)
	}

	query := db.WithContext(ctx).
		Table("major_events").
		Select(strings.Join([]string{
			"external_id",
			"type",
			"title",
			"link",
			"COALESCE(description, '') AS description",
			"COALESCE(array_to_string(members, ', '), '') AS members_text",
			"COALESCE(status, '') AS status",
			"COALESCE(link_status, 'unchecked') AS link_status",
			"COALESCE(pub_date, TIMESTAMP 'epoch') AS pub_date",
			"COALESCE(event_start_date::timestamp, TIMESTAMP 'epoch') AS event_start_date",
			"COALESCE(event_end_date::timestamp, TIMESTAMP 'epoch') AS event_end_date",
			"COALESCE(updated_at, NOW()) AS updated_at",
		}, ", ")).
		Where("status = ?", "active").
		Where("COALESCE(link_status, 'unchecked') NOT IN ?", []string{"failed", "blocked"}).
		Order("updated_at DESC")

	if limit > 0 {
		query = query.Limit(limit)
	}

	var rows []sourceMajorEventRow
	if err := query.Scan(&rows).Error; err != nil {
		return nil, fmt.Errorf("query active major_events: %w", err)
	}

	for i := range rows {
		rows[i].PubDate = normalizeSourceTime(rows[i].PubDate)
		rows[i].EventStartDate = normalizeSourceTime(rows[i].EventStartDate)
		rows[i].EventEndDate = normalizeSourceTime(rows[i].EventEndDate)
		rows[i].UpdatedAt = normalizeSourceTime(rows[i].UpdatedAt)
	}

	return rows, nil
}

func normalizeSourceTime(value time.Time) time.Time {
	if value.IsZero() || value.Equal(time.Unix(0, 0).UTC()) {
		return time.Time{}
	}

	return value.UTC()
}
