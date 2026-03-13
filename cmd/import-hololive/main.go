package main

import (
	"context"
	"flag"
	"fmt"
	"log/slog"
	"os"
	"strconv"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
	"github.com/kapu/chat-bot-go-kakao/internal/hololive"
	"github.com/kapu/chat-bot-go-kakao/internal/memory"
)

func main() {
	var (
		inputPath   = flag.String("input", "../hololive-bot/hololive/hololive-shared/pkg/domain/data/official_profiles_ko.json", "hololive official profiles JSON path")
		scopeKey    = flag.String("scope", hololive.OfficialProfilesScope, "memory scope key")
		sourceKind  = flag.String("source-kind", hololive.OfficialProfileSourceKind, "memory source kind")
		databaseURL = flag.String("database-url", env("DATABASE_URL", ""), "PostgreSQL connection URL")
		apiKey      = flag.String("gemini-api-key", env("GEMINI_API_KEY", ""), "Gemini API key")
		indexModel  = flag.String("index-model", env("MEMORY_INDEX_MODEL", "gemini-3.1-flash-lite-preview"), "Gemini index model")
		embedModel  = flag.String("embed-model", env("MEMORY_EMBED_MODEL", "gemini-embedding-2-preview"), "Gemini embedding model")
		embedDim    = flag.Int("embed-dim", envInt("MEMORY_EMBED_DIM", 1536), "embedding dimension")
		timeout     = flag.Duration("timeout", 20*time.Second, "Gemini request timeout")
		dryRun      = flag.Bool("dry-run", false, "validate input without upserting")
	)
	flag.Parse()

	docs, err := hololive.LoadOfficialProfiles(*inputPath)
	if err != nil {
		exitf("load official profiles: %v", err)
	}
	if len(docs) == 0 {
		exitf("no documents found from %s", *inputPath)
	}
	if *dryRun {
		fmt.Printf("loaded %d hololive profile documents from %s\n", len(docs), *inputPath)
		return
	}
	if *databaseURL == "" {
		exitf("database-url is required")
	}
	if *apiKey == "" {
		exitf("gemini-api-key is required")
	}

	logger := slog.New(slog.NewTextHandler(os.Stderr, &slog.HandlerOptions{Level: slog.LevelInfo}))
	ctx := context.Background()

	store, err := memory.NewStore(ctx, *databaseURL, *embedDim, memory.StoreOptions{BootstrapEnabled: true}, logger)
	if err != nil {
		exitf("create memory store: %v", err)
	}
	defer store.Close()

	geminiClient, err := gemini.NewClient(ctx, *apiKey, *indexModel, *embedModel, *embedDim, *timeout, nil, logger)
	if err != nil {
		exitf("create gemini client: %v", err)
	}

	now := time.Now().UTC()
	for _, doc := range docs {
		document := doc.Title + "\n" + doc.Summary + "\n" + doc.Body
		embedding, err := geminiClient.EmbedDocument(ctx, doc.Title, document)
		if err != nil {
			exitf("embed %s: %v", doc.Slug, err)
		}
		if err := store.Upsert(ctx, memory.UpsertInput{
			ScopeKey:   *scopeKey,
			Title:      doc.Title,
			Summary:    doc.Summary,
			Body:       doc.Body,
			Tags:       doc.Tags,
			Importance: doc.Importance,
			SourceKind: *sourceKind,
			EmbedModel: geminiClient.EmbeddingModel(),
			IndexModel: geminiClient.IndexModel(),
			Embedding:  embedding,
			CreatedAt:  now,
		}); err != nil {
			exitf("upsert %s: %v", doc.Slug, err)
		}
	}

	fmt.Printf("imported %d hololive profile documents into %s\n", len(docs), *scopeKey)
}

func env(key, fallback string) string {
	if value := os.Getenv(key); value != "" {
		return value
	}
	return fallback
}

func envInt(key string, fallback int) int {
	if value := os.Getenv(key); value != "" {
		if parsed, err := strconv.Atoi(value); err == nil {
			return parsed
		}
	}
	return fallback
}

func exitf(format string, args ...any) {
	fmt.Fprintf(os.Stderr, format+"\n", args...)
	os.Exit(1)
}
