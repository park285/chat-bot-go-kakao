package main

import (
	"context"
	"encoding/json"
	"flag"
	"fmt"
	"io"
	"log/slog"
	"os"
	"os/signal"
	"syscall"

	sharedlogging "github.com/park285/shared-go/pkg/logging"

	"github.com/kapu/chat-bot-go-kakao/internal/app"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func main() {
	checkWorkerProfile := flag.Bool(
		"check-iris-worker-profile",
		false,
		"Iris runtime worker profile을 fetch해 strict profile 부팅 가부를 점검하고 종료(부팅 안 함)",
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
		reportStartupFailure(os.Stderr, "load config", err)
		stop()
		os.Exit(1)
	}

	application, err := app.New(ctx, cfg)
	if err != nil {
		reportStartupFailure(os.Stderr, "build app", err)
		stop()
		os.Exit(1)
	}

	if err := application.Run(ctx); err != nil {
		reportAppRunFailure(os.Stderr, err)
		stop()
		os.Exit(1)
	}

	stop()
}

func reportStartupFailure(writer io.Writer, stage string, err error) {
	reportAppRunFailure(writer, fmt.Errorf("%s: %w", stage, err))
}

func reportAppRunFailure(writer io.Writer, err error) {
	// application logger는 Run 종료 과정에서 닫히므로 process-owned stderr sink를 사용한다.
	slog.New(slog.NewJSONHandler(writer, nil)).Error(
		"app_run_failed",
		slog.String("error", sharedlogging.RedactDiagnostic(err.Error())),
	)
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
