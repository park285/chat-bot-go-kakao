package main

import (
	"context"
	"flag"
	"fmt"
	"log/slog"
	"os"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/cmdutil"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
	"github.com/kapu/chat-bot-go-kakao/internal/hololive"
	"github.com/kapu/chat-bot-go-kakao/internal/memory"
)

func main() {
	if err := cmdutil.LoadDotEnvFile(".env"); err != nil {
		cmdutil.Exitf("load .env: %v", err)
	}

	opts := parseImportOptions()

	docs, err := hololive.LoadOfficialProfiles(opts.inputPath)
	if err != nil {
		cmdutil.Exitf("load official profiles: %v", err)
	}

	if len(docs) == 0 {
		cmdutil.Exitf("no documents found from %s", opts.inputPath)
	}

	if opts.dryRun {
		fmt.Printf("loaded %d hololive profile documents from %s\n", len(docs), opts.inputPath)
		return
	}

	validateImportOptions(&opts)

	logger := slog.New(slog.NewTextHandler(os.Stderr, &slog.HandlerOptions{Level: slog.LevelInfo}))
	ctx := context.Background()

	store, err := memory.NewStore(ctx, opts.databaseURL, opts.embedDim, memory.StoreOptions{BootstrapEnabled: true}, logger)
	if err != nil {
		cmdutil.Exitf("create memory store: %v", err)
	}
	defer store.Close()

	geminiClient, err := gemini.NewClient(ctx, opts.apiKey, opts.indexModel, opts.embedModel, opts.embedDim, "", opts.timeout, nil, logger)
	if err != nil {
		cmdutil.Exitf("create gemini client: %v", err)
	}

	now := time.Now().UTC()

	importDocuments(ctx, store, geminiClient, docs, &opts, now)
	fmt.Printf("imported %d hololive profile documents into %s\n", len(docs), opts.scopeKey)
}

type importOptions struct {
	inputPath   string
	scopeKey    string
	sourceKind  string
	databaseURL string
	apiKey      string
	indexModel  string
	embedModel  string
	embedDim    int
	timeout     time.Duration
	dryRun      bool
}

func parseImportOptions() importOptions {
	inputPath := flag.String("input", "../hololive-bot/hololive/hololive-shared/pkg/domain/data/official_profiles_ko.json", "hololive official profiles JSON path")
	scopeKey := flag.String("scope", hololive.OfficialProfilesScope, "memory scope key")
	sourceKind := flag.String("source-kind", hololive.OfficialProfileSourceKind, "memory source kind")
	databaseURL := flag.String("database-url", cmdutil.Env("DATABASE_URL", ""), "PostgreSQL connection URL")
	apiKey := flag.String("gemini-api-key", cmdutil.Env("GEMINI_API_KEY", ""), "Gemini API key")
	indexModel := flag.String("index-model", cmdutil.Env("MEMORY_INDEX_MODEL", "gemini-3.1-flash-lite-preview"), "Gemini index model")
	embedModel := flag.String("embed-model", cmdutil.Env("MEMORY_EMBED_MODEL", "gemini-embedding-2-preview"), "Gemini embedding model")
	embedDim := flag.Int("embed-dim", cmdutil.EnvInt("MEMORY_EMBED_DIM", 1536), "embedding dimension")
	timeout := flag.Duration("timeout", 20*time.Second, "Gemini request timeout")
	dryRun := flag.Bool("dry-run", false, "validate input without upserting")

	flag.Parse()

	return importOptions{
		inputPath:   *inputPath,
		scopeKey:    *scopeKey,
		sourceKind:  *sourceKind,
		databaseURL: *databaseURL,
		apiKey:      *apiKey,
		indexModel:  *indexModel,
		embedModel:  *embedModel,
		embedDim:    *embedDim,
		timeout:     *timeout,
		dryRun:      *dryRun,
	}
}

func validateImportOptions(opts *importOptions) {
	if opts.databaseURL == "" {
		cmdutil.Exitf("database-url is required")
	}

	if opts.apiKey == "" {
		cmdutil.Exitf("gemini-api-key is required")
	}
}

func importDocuments(ctx context.Context, store *memory.Store, geminiClient *gemini.Client, docs []hololive.ProfileDocument, opts *importOptions, now time.Time) {
	for _, doc := range docs {
		document := doc.Title + "\n" + doc.Summary + "\n" + doc.Body

		embedding, err := geminiClient.EmbedDocument(ctx, doc.Title, document)
		if err != nil {
			cmdutil.Exitf("embed %s: %v", doc.Slug, err)
		}

		if err := store.Upsert(ctx, &memory.UpsertInput{
			ScopeKey:   opts.scopeKey,
			Title:      doc.Title,
			Summary:    doc.Summary,
			Body:       doc.Body,
			Tags:       doc.Tags,
			Importance: doc.Importance,
			SourceKind: opts.sourceKind,
			EmbedModel: geminiClient.EmbeddingModel(),
			IndexModel: geminiClient.IndexModel(),
			Embedding:  embedding,
			CreatedAt:  now,
		}); err != nil {
			cmdutil.Exitf("upsert %s: %v", doc.Slug, err)
		}
	}
}
