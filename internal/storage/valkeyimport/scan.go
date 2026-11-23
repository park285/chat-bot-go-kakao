package valkeyimport

import (
	"context"
	"errors"
	"time"

	"github.com/valkey-io/valkey-go"
)

func SourceTime(ctx context.Context, src valkey.Client) (time.Time, error) {
	parts, err := src.Do(ctx, src.B().Time().Build()).AsIntSlice()
	if err != nil || len(parts) != 2 || parts[0] <= 0 || parts[1] < 0 || parts[1] >= 1_000_000 {
		return time.Time{}, errors.New("cannot verify source clock")
	}

	return time.Unix(parts[0], parts[1]*1000).UTC(), nil
}

func Expired(ctx context.Context, src valkey.Client, deadlineMS int64) bool {
	if deadlineMS < 0 {
		return false
	}

	now, err := SourceTime(ctx, src)

	return err == nil && now.UnixMilli() >= deadlineMS
}

func Scan(ctx context.Context, src valkey.Client, pattern string, visit func(string) error) error {
	seen := make(map[string]struct{})

	var cursor uint64

	for {
		page, err := src.Do(ctx, src.B().Scan().Cursor(cursor).Match(pattern).Count(128).Build()).AsScanEntry()
		if err != nil {
			return Refused(SourceRead, err)
		}

		for _, key := range page.Elements {
			if _, ok := seen[key]; ok {
				continue
			}

			if err := visit(key); err != nil {
				return err
			}

			seen[key] = struct{}{}
		}

		cursor = page.Cursor
		if cursor == 0 {
			return nil
		}
	}
}
