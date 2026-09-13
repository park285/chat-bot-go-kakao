package analytics

import (
	"context"
	_ "embed"
	"fmt"
)

// Store는 기존 inbox 수명 안에서 기록과 bounded 보존 정리를 수행하는 저장소입니다.
type Store interface {
	Recorder
	Prune(context.Context) error
}

//go:embed queries/prune.sql
var pruneSQL string

// Prune은 가장 긴 화면 기간인 30일이 지난 수치 이력을 한 번에 1000행까지 지웁니다.
func (r *Repository) Prune(ctx context.Context) error {
	if r == nil || r.pool == nil {
		return nil
	}

	if _, err := r.pool.Exec(ctx, pruneSQL); err != nil {
		return fmt.Errorf("prune analytics: %w", err)
	}

	return nil
}
