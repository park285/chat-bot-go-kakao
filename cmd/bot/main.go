package main

import (
	"context"
	"fmt"
	"log"
	"os"
	"os/signal"
	"syscall"

	"github.com/kapu/chat-bot-go-kakao/internal/app"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func main() {
	ctx, stop := signal.NotifyContext(context.Background(), syscall.SIGINT, syscall.SIGTERM)

	cfg, err := config.LoadBot()
	if err != nil {
		log.Printf("load config: %v", err)
		stop()
		os.Exit(1)
	}

	application, err := app.New(ctx, cfg)
	if err != nil {
		log.Printf("build app: %v", err)
		stop()
		os.Exit(1)
	}

	if err := application.Run(ctx); err != nil {
		fmt.Fprintf(os.Stderr, "app run error: %v\n", err)
		stop()
		os.Exit(1)
	}

	stop()
}
