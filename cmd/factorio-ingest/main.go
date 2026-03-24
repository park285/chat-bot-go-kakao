package main

import (
	"context"
	"flag"
	"fmt"
	"log"
	"os"
	"os/signal"
	"syscall"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/factorioingestapp"
)

func main() {
	migrate := flag.Bool("migrate", false, "run factorio database migration before ingest")

	flag.Parse()

	ctx, stop := signal.NotifyContext(context.Background(), syscall.SIGINT, syscall.SIGTERM)

	cfg, err := config.LoadFactorioIngest()
	if err != nil {
		log.Printf("load factorio ingest config: %v", err)
		stop()
		os.Exit(1)
	}

	application, err := factorioingestapp.New(ctx, cfg, *migrate)
	if err != nil {
		log.Printf("build factorio ingest app: %v", err)
		stop()
		os.Exit(1)
	}

	if err := application.Run(ctx); err != nil {
		fmt.Fprintf(os.Stderr, "factorio ingest app run error: %v\n", err)
		stop()
		os.Exit(1)
	}

	stop()
}
