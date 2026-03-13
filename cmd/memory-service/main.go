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
	defer stop()

	cfg, err := config.LoadMemory()
	if err != nil {
		log.Fatalf("load memory config: %v", err)
	}

	application, err := memoryapp.New(ctx, cfg)
	if err != nil {
		log.Fatalf("build memory app: %v", err)
	}

	if err := application.Run(ctx); err != nil {
		fmt.Fprintf(os.Stderr, "memory app run error: %v\n", err)
		os.Exit(1)
	}
}
