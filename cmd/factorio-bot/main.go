package main

import (
	"context"
	"fmt"
	"log"
	"os"
	"os/signal"
	"syscall"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/factorioapp"
)

func main() {
	ctx, stop := signal.NotifyContext(context.Background(), syscall.SIGINT, syscall.SIGTERM)

	cfg, err := config.LoadFactorioBot()
	if err != nil {
		log.Printf("load factorio bot config: %v", err)
		stop()
		os.Exit(1)
	}

	application, err := factorioapp.New(ctx, cfg)
	if err != nil {
		log.Printf("build factorio bot app: %v", err)
		stop()
		os.Exit(1)
	}

	if err := application.Run(ctx); err != nil {
		fmt.Fprintf(os.Stderr, "factorio bot app run error: %v\n", err)
		stop()
		os.Exit(1)
	}

	stop()
}
