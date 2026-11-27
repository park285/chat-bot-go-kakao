package main

import (
	"context"
	"errors"
	"flag"
	"fmt"
	"io"
	"log/slog"
	"strconv"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

const resolveDeadCommand = "resolve-webhook-inbox-dead"

func runResolveDead(ctx context.Context, args []string, stdout, stderr io.Writer) int {
	flags := flag.NewFlagSet(resolveDeadCommand, flag.ContinueOnError)
	flags.SetOutput(stderr)

	rawIDs := flags.String("ids", "", "해소할 iris_webhook_inbox id 1~8개(쉼표 구분)")
	operator := flags.String("operator", "", "해소를 기록할 운영자 이름")

	if err := flags.Parse(args); err != nil || flags.NArg() != 0 {
		return 2
	}

	ids, err := parseResolutionIDs(*rawIDs)
	if err != nil {
		reportStartupFailure(stderr, "parse dead resolution ids", err)

		return 2
	}

	db, err := statedb.Attach(ctx, config.StateDBPathFromEnv(), slog.New(slog.NewJSONHandler(stderr, nil)))
	if err != nil {
		reportStartupFailure(stderr, "attach state database", err)

		return 1
	}

	result, resolveErr := webhookinbox.ResolveDead(ctx, db, ids, *operator)
	if resolveErr == nil {
		_, resolveErr = fmt.Fprintf(stdout, "dead resolution checked: target_rows=%d, newly_resolved_rows=%d, newly_blocked_rows=%d\n",
			result.TargetRows, result.NewlyResolvedRows, result.NewlyBlockedRows)
	}

	if err := errors.Join(resolveErr, db.Close(context.WithoutCancel(ctx))); err != nil {
		reportStartupFailure(stderr, "resolve webhook inbox dead rows", err)

		return 1
	}

	return 0
}

func parseResolutionIDs(raw string) ([]int64, error) {
	if raw == "" {
		return nil, errors.New("dead resolution requires -ids")
	}

	fields := strings.Split(raw, ",")
	ids := make([]int64, 0, len(fields))

	for _, field := range fields {
		id, err := strconv.ParseInt(field, 10, 64)
		if err != nil {
			return nil, fmt.Errorf("dead resolution id: %w", err)
		}

		ids = append(ids, id)
	}

	return ids, nil
}
