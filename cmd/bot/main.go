package main

import (
	"context"
	"encoding/json/jsontext"
	jsonv2 "encoding/json/v2"
	"flag"
	"fmt"
	"io"
	"log/slog"
	"os"
	"os/signal"
	"syscall"

	sharedlogging "github.com/park285/shared-go/v2/pkg/logging"

	"github.com/kapu/chat-bot-go-kakao/internal/app"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func main() {
	checkWorkerProfile := flag.Bool(
		"check-worker-profile",
		false,
		"로컬 Stack Worker Profile을 실제 부팅 경로와 동일하게 검증하고 종료",
	)
	checkAIProviders := flag.Bool(
		"check-ai-providers",
		false,
		"실제 부팅 설정과 필요한 AI 공급자의 인증 준비 상태를 검증하고 종료",
	)

	flag.Parse()

	ctx, stop := signal.NotifyContext(context.Background(), syscall.SIGINT, syscall.SIGTERM)

	cfg, err := config.LoadBot()
	if err != nil {
		reportStartupFailure(os.Stderr, "load config", err)
		stop()
		os.Exit(1)
	}

	if *checkWorkerProfile || *checkAIProviders {
		code := runConfigCheck(ctx, cfg, *checkAIProviders)

		stop()
		os.Exit(code)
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

func runConfigCheck(ctx context.Context, cfg *config.Config, checkAIProviders bool) int {
	if checkAIProviders {
		if err := checkAIProviderReadiness(ctx, cfg, newAIReadinessClient()); err != nil {
			slog.Error("ai_provider_check_failed", slog.Any("error", err))

			return 1
		}
	}

	encoded, err := jsonv2.Marshal(cfg.WorkerProfile.Loaded.IdentitySummary(), jsontext.WithIndent("  "))
	if err != nil {
		reportStartupFailure(os.Stderr, "encode worker profile", err)

		return 1
	}

	fmt.Println(string(encoded))

	return 0
}
