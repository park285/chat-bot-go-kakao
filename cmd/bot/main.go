package main

import (
	"context"
	"encoding/json/jsontext"
	jsonv2 "encoding/json/v2"
	"errors"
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
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

func validFlags(extraArgs int, configCheck, freshInstall bool) bool {
	return extraArgs == 0 && (!configCheck || !freshInstall)
}

func main() {
	if len(os.Args) > 1 {
		if command := subcommand(os.Args[1]); command != nil {
			ctx, stop := signal.NotifyContext(context.Background(), syscall.SIGINT, syscall.SIGTERM)
			code := command(ctx, os.Args[2:], os.Stdout, os.Stderr)

			stop()
			os.Exit(code)
		}
	}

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

	freshInstall := flag.Bool("fresh-install", false, "빈 상태 DB에 fresh 원장을 기록하고 종료")

	flag.Parse()

	if !validFlags(flag.NArg(), *checkWorkerProfile || *checkAIProviders, *freshInstall) {
		flag.Usage()
		os.Exit(2)
	}

	ctx, stop := signal.NotifyContext(context.Background(), syscall.SIGINT, syscall.SIGTERM)

	cfg, err := config.LoadBot()
	if err != nil {
		if *freshInstall {
			err = errors.New("fresh install configuration rejected")
		}

		reportStartupFailure(os.Stderr, "load config", err)
		stop()
		os.Exit(1)
	}

	code := run(ctx, cfg, *freshInstall, *checkWorkerProfile, *checkAIProviders)

	stop()

	if code != 0 {
		os.Exit(code)
	}
}

func subcommand(name string) func(context.Context, []string, io.Writer, io.Writer) int {
	switch name {
	case resolveDeadCommand:
		return runResolveDead
	case importPostgresCommand:
		return runImportPostgres
	default:
		return nil
	}
}

func run(ctx context.Context, cfg *config.Config, freshInstall, checkWorkerProfile, checkAIProviders bool) int {
	if checkWorkerProfile || checkAIProviders {
		return runConfigCheck(ctx, cfg, checkAIProviders)
	}

	if freshInstall {
		return runFreshInstall(ctx, cfg)
	}

	application, err := app.New(ctx, cfg)
	if err != nil {
		reportStartupFailure(os.Stderr, "build app", err)

		return 1
	}

	if err := application.Run(ctx); err != nil {
		reportAppRunFailure(os.Stderr, err)

		return 1
	}

	return 0
}

func runFreshInstall(ctx context.Context, cfg *config.Config) int {
	db, err := statedb.Open(ctx, cfg.StateDBPath, slog.New(slog.NewJSONHandler(os.Stderr, nil)))
	if err != nil {
		reportStartupFailure(os.Stderr, "open state database", err)

		return 1
	}

	if err := errors.Join(statedb.RecordFreshOrigin(ctx, db), db.Close(context.WithoutCancel(ctx))); err != nil {
		reportStartupFailure(os.Stderr, "record fresh state origin", err)

		return 1
	}

	return 0
}

func reportStartupFailure(writer io.Writer, stage string, err error) {
	reportAppRunFailure(writer, fmt.Errorf("%s: %w", stage, err))
}

func reportAppRunFailure(writer io.Writer, err error) {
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
