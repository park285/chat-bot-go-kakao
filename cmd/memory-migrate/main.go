package main

import (
	"context"
	"fmt"
	"log"
	"os"
	"os/signal"
	"syscall"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/memory"
)

func main() {
	ctx, stop := signal.NotifyContext(context.Background(), syscall.SIGINT, syscall.SIGTERM)
	if err := run(ctx); err != nil {
		log.Print(err)
		stop()
		os.Exit(1)
	}

	stop()
}

func run(ctx context.Context) error {
	cfg, err := config.LoadMemoryMigrateContext(ctx)
	if err != nil {
		return fmt.Errorf("load memory migrate config: %w", err)
	}

	store, err := memory.NewStore(ctx, cfg.DatabaseURL, cfg.GeminiEmbeddingDim, memory.StoreOptions{
		BootstrapEnabled: false,
		MaxOpenConns:     cfg.DatabaseMaxOpenConns,
		MaxIdleConns:     cfg.DatabaseMaxIdleConns,
		ConnMaxLifetime:  cfg.DatabaseConnMaxLifetime,
		ConnMaxIdleTime:  cfg.DatabaseConnMaxIdleTime,
	}, nil)
	if err != nil {
		return fmt.Errorf("create memory store for migration: %w", err)
	}
	defer store.Close()

	if err := store.Migrate(ctx); err != nil {
		return fmt.Errorf("run memory migration: %w", err)
	}

	log.Print("memory migration completed")

	return nil
}
