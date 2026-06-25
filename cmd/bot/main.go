package main

import (
	"context"
	"encoding/json"
	"flag"
	"fmt"
	"log"
	"log/slog"
	"os"
	"os/signal"
	"syscall"

	"github.com/kapu/chat-bot-go-kakao/internal/app"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func main() {
	checkWorkerProfile := flag.Bool(
		"check-iris-worker-profile",
		false,
		"Iris runtime worker profile을 fetch해 IRIS_WORKER_PROFILE_MODE=strict 부팅 가부를 점검하고 종료(부팅 안 함)",
	)

	flag.Parse()

	ctx, stop := signal.NotifyContext(context.Background(), syscall.SIGINT, syscall.SIGTERM)

	if *checkWorkerProfile {
		code := runIrisWorkerProfileCheck(ctx)

		stop()
		os.Exit(code)
	}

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
		reportAppRunFailure(err)
		stop()
		os.Exit(1)
	}

	stop()
}

func reportAppRunFailure(err error) {
	slog.Error("app_run_failed", slog.Any("error", err))
}

func runIrisWorkerProfileCheck(ctx context.Context) int {
	cfg, err := config.LoadBotForPreflight(ctx)
	if err != nil {
		slog.Error("iris_worker_profile_preflight_load_failed", slog.Any("error", err))

		return 1
	}

	preflight := cfg.PreflightIrisWorkerProfile(ctx)

	encoded, err := json.MarshalIndent(preflight, "", "  ")
	if err != nil {
		slog.Error("iris_worker_profile_preflight_encode_failed", slog.Any("error", err))

		return 1
	}

	fmt.Println(string(encoded))

	if preflight.StrictWouldPass {
		return 0
	}

	return 1
}
