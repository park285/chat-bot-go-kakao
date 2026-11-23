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
)

type cutoverFlags struct {
	importState  bool
	verifySource bool
	fresh        bool
	source       string
	target       string
}

func (f cutoverFlags) requested() bool {
	return f.importState || f.verifySource
}

func validFlags(extraArgs int, configCheck bool, cutover cutoverFlags) bool {
	if extraArgs != 0 {
		return false
	}

	if !cutover.requested() {
		return !cutover.fresh && cutover.source == "" && cutover.target == ""
	}

	if cutover.verifySource && (cutover.importState || cutover.fresh) {
		return false
	}

	return cutover.target != "" && !configCheck && cutover.fresh != (cutover.source != "")
}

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

	var cutover cutoverFlags

	flag.BoolVar(&cutover.importState, "import-valkey-state", false, "중지한 이전 writer의 정본을 PostgreSQL로 한 번 이관")
	flag.BoolVar(&cutover.verifySource, "verify-valkey-source", false, "이관 원본·대상·구 writer 차단 상태를 읽기 전용으로 확인")
	flag.BoolVar(&cutover.fresh, "fresh-install", false, "새 빈 데이터베이스의 정본 초기화를 확정")
	flag.StringVar(&cutover.source, "source-run-id", "", "이관 원본 Valkey의 확인된 run_id")
	flag.StringVar(&cutover.target, "target-id", "", "독립적으로 확인한 PostgreSQL 이관 영수증 UUID")

	flag.Parse()

	if !validFlags(flag.NArg(), *checkWorkerProfile || *checkAIProviders, cutover) {
		flag.Usage()
		os.Exit(2)
	}

	ctx, stop := signal.NotifyContext(context.Background(), syscall.SIGINT, syscall.SIGTERM)

	cfg, err := config.LoadBot()
	if err != nil {
		if cutover.requested() {
			err = errors.New("cutover configuration rejected")
		}

		reportStartupFailure(os.Stderr, "load config", err)
		stop()
		os.Exit(1)
	}

	code := run(ctx, cfg, cutover, *checkWorkerProfile, *checkAIProviders)

	stop()

	if code != 0 {
		os.Exit(code)
	}
}

func run(ctx context.Context, cfg *config.Config, cutover cutoverFlags, checkWorkerProfile, checkAIProviders bool) int {
	if checkWorkerProfile || checkAIProviders {
		return runConfigCheck(ctx, cfg, checkAIProviders)
	}

	if cutover.requested() {
		return runCutover(ctx, cfg, cutover)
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

func runCutover(ctx context.Context, cfg *config.Config, cutover cutoverFlags) int {
	var err error

	if cutover.verifySource {
		err = app.VerifyValkeySource(ctx, cfg, cutover.target, cutover.source)
	} else {
		err = app.ImportValkeyState(ctx, cfg, cutover.target, cutover.source, cutover.fresh)
	}

	if err != nil {
		reportStartupFailure(os.Stderr, "import state", err)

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
