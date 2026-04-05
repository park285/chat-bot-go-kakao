package main

import (
	"context"
	"fmt"
	"log"
	"os"
	"os/signal"
	"syscall"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryapp"
)

func main() {
	ctx, stop := signal.NotifyContext(context.Background(), syscall.SIGINT, syscall.SIGTERM)

	cfg, err := config.LoadMemory()
	if err != nil {
		log.Printf("load memory config: %v", err)
		stop()
		os.Exit(1)
	}

	if !cfg.LongTermMemoryEnabled {
		log.Print("long-term memory disabled; skipping memory-service startup")
		stop()

		return
	}

	application, err := memoryapp.New(ctx, cfg)
	if err != nil {
		log.Printf("build memory app: %v", err)
		stop()
		os.Exit(1)
	}

	if err := application.Run(ctx); err != nil {
		fmt.Fprintf(os.Stderr, "memory app run error: %v\n", err)
		stop()
		os.Exit(1)
	}

	stop()
}
