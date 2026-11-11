package ghostprune

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

// Catalog는 세션 인덱스 순회와 ghost entry 제거 기능만 요구한다. 인덱스 키는 Catalog가 돌려준 값을 그대로 되넘긴다.
type Catalog interface {
	ScanSessionIndexKeys(ctx context.Context, cursor uint64, count int64) (indexKeys []string, next uint64, err error)
	SessionIndexMembers(ctx context.Context, indexKey string) (sessionIDs []string, exists bool, err error)
	GhostPrune(ctx context.Context, indexKey string, candidateSessionIDs []string, validSessionIDs map[string]struct{}) (int, error)
}

// MetadataRepo는 ghost prune 검증에 필요한 세션 메타데이터 조회만 요구한다.
type MetadataRepo interface {
	GetBySessionIDs(ctx context.Context, sessionIDs []string) ([]session.SessionMetadata, error)
}

// Metrics는 ghost prune 결과를 운영 메트릭에 반영한다.
type Metrics interface {
	ObserveSessionGhostPruned(count int)
	ObserveSessionGhostPrunePartialFailures(count int)
}

// Summary는 ghost prune 1회 실행 결과다.
type Summary struct {
	KeysScanned     int
	Pruned          int
	PartialFailures int
}

// Loop는 Valkey 세션 인덱스의 ghost entry를 주기적으로 정리한다.
type Loop struct {
	Catalog      Catalog
	MetadataRepo MetadataRepo
	Metrics      Metrics
	Logger       *slog.Logger
	Interval     time.Duration
	ScanCount    int64
	MaxKeys      int
	MaxDuration  time.Duration
	cursor       uint64
	pending      []string
	yielded      bool
}

const (
	defaultGhostPruneScanCount   = int64(100)
	defaultGhostPruneMaxKeys     = 100
	defaultGhostPruneMaxDuration = 5 * time.Second
)

func (l *Loop) Run(ctx context.Context) {
	if l.Interval <= 0 {
		return
	}

	ticker := time.NewTicker(l.Interval)
	defer ticker.Stop()

	for {
		select {
		case <-ctx.Done():
			return
		case <-ticker.C:
			if _, err := l.RunOnce(ctx); err != nil && ctx.Err() != nil {
				return
			}
		}
	}
}

func (l *Loop) RunOnce(ctx context.Context) (Summary, error) {
	if err := ctx.Err(); err != nil {
		return Summary{}, fmt.Errorf("ghost prune canceled: %w", err)
	}

	if l == nil {
		return Summary{}, errors.New("ghost prune loop is required")
	}

	if err := l.validate(); err != nil {
		summary := Summary{PartialFailures: 1}
		l.report(summary, err)

		return summary, fmt.Errorf("validate ghost prune: %w", err)
	}

	summary, err := l.runOnce(ctx)
	if ctx.Err() != nil {
		return summary, fmt.Errorf("ghost prune canceled: %w", ctx.Err())
	}

	l.report(summary, err)

	if err != nil {
		return summary, fmt.Errorf("run ghost prune: %w", err)
	}

	return summary, nil
}

func (l *Loop) runOnce(ctx context.Context) (Summary, error) {
	l.yielded = false

	budgetCtx, cancel := context.WithTimeout(ctx, l.maxDuration())
	defer cancel()

	var (
		summary         Summary
		firstPartialErr error
	)

	for summary.KeysScanned < l.maxKeys() {
		if err := budgetCtx.Err(); err != nil {
			if ctxErr := ctx.Err(); ctxErr != nil {
				return summary, fmt.Errorf("ghost prune canceled: %w", ctxErr)
			}

			l.yielded = true

			break
		}

		key, found, scanErr := l.nextKey(budgetCtx)
		if scanErr != nil {
			if ctxErr := ctx.Err(); ctxErr != nil {
				return summary, fmt.Errorf("ghost prune canceled: %w", ctxErr)
			}

			if budgetCtx.Err() != nil {
				l.yielded = true
				break
			}

			summary.PartialFailures++

			return summary, fmt.Errorf("scan session indexes: %w", scanErr)
		}

		if !found {
			break
		}

		pruneErr := l.prunePendingKey(ctx, budgetCtx, key, &summary)

		if ctxErr := ctx.Err(); ctxErr != nil {
			return summary, fmt.Errorf("ghost prune canceled: %w", ctxErr)
		}

		if pruneErr != nil {
			if firstPartialErr == nil {
				firstPartialErr = pruneErr
			}
		}

		if budgetCtx.Err() != nil {
			l.yielded = true
			// 실패한 키를 다음 전체 순회에서 다시 읽어 다른 키의 진행을 막지 않는다.
			break
		}

		if len(l.pending) == 0 && l.cursor == 0 {
			break
		}
	}

	if firstPartialErr != nil {
		return summary, fmt.Errorf("prune session indexes with %d partial failures: %w", summary.PartialFailures, firstPartialErr)
	}

	return summary, nil
}

func (l *Loop) prunePendingKey(parent, ctx context.Context, key string, summary *Summary) error {
	pruned, pruneErr := l.pruneKey(ctx, key)

	summary.Pruned += pruned

	if parent.Err() != nil {
		return pruneErr
	}

	l.pending = l.pending[1:]
	summary.KeysScanned++

	if pruneErr != nil {
		summary.PartialFailures++

		l.logger().Warn("session_index_ghost_prune_key_failed", slog.String("key_ref", privacylog.Ref(key)), slog.Any("error", pruneErr))
	}

	return pruneErr
}

func (l *Loop) nextKey(ctx context.Context) (string, bool, error) {
	for {
		if len(l.pending) != 0 {
			return l.pending[0], true, nil
		}

		if err := l.scanNextPage(ctx); err != nil {
			return "", false, err
		}

		if l.cursor == 0 && len(l.pending) == 0 {
			return "", false, nil
		}
	}
}

func (l *Loop) scanNextPage(ctx context.Context) error {
	keys, cursor, err := l.Catalog.ScanSessionIndexKeys(ctx, l.cursor, l.scanCount())
	if err != nil {
		return fmt.Errorf("scan session index page: %w", err)
	}

	l.cursor = cursor
	l.pending = keys

	return nil
}

func (l *Loop) validate() error {
	switch {
	case l.Catalog == nil:
		return errors.New("ghost prune catalog is required")
	case l.MetadataRepo == nil:
		return errors.New("ghost prune metadata repo is required")
	default:
		return nil
	}
}

func (l *Loop) report(summary Summary, err error) {
	if l.Metrics != nil {
		l.Metrics.ObserveSessionGhostPruned(summary.Pruned)
		l.Metrics.ObserveSessionGhostPrunePartialFailures(summary.PartialFailures)
	}

	attrs := []any{
		slog.Int("keys_scanned", summary.KeysScanned),
		slog.Int("total_pruned", summary.Pruned),
		slog.Int("partial_failures", summary.PartialFailures),
	}

	if err != nil {
		l.logger().Warn("session_index_ghost_prune_failed", append(attrs, slog.Any("error", err))...)

		return
	}

	if l.yielded || l.cursor != 0 || len(l.pending) != 0 {
		l.logger().Info("session_index_ghost_prune_yielded", attrs...)

		return
	}

	l.logger().Info("session_index_ghost_prune_finished", attrs...)
}

func (l *Loop) logger() *slog.Logger {
	if l.Logger != nil {
		return l.Logger
	}

	return slog.Default()
}

func (l *Loop) scanCount() int64 {
	if l.ScanCount > 0 {
		return l.ScanCount
	}

	return defaultGhostPruneScanCount
}

func (l *Loop) maxKeys() int {
	if l.MaxKeys > 0 {
		return l.MaxKeys
	}

	return defaultGhostPruneMaxKeys
}

func (l *Loop) maxDuration() time.Duration {
	if l.MaxDuration > 0 {
		return l.MaxDuration
	}

	return defaultGhostPruneMaxDuration
}

func (l *Loop) pruneKey(ctx context.Context, key string) (int, error) {
	keyRef := privacylog.Ref(key)
	if !memoryv2.IsSessionIndexKey(key) {
		return 0, fmt.Errorf("parse session index key ref=%s", keyRef)
	}

	sessionIDs, exists, err := l.Catalog.SessionIndexMembers(ctx, key)
	if err != nil {
		return 0, fmt.Errorf("list sessions for index ref=%s: %w", keyRef, err)
	}

	if !exists {
		return 0, nil
	}

	validSessionIDs, err := l.loadValidSessionIDs(ctx, sessionIDs)
	if err != nil {
		return 0, fmt.Errorf("lookup metadata for index ref=%s: %w", keyRef, err)
	}

	pruned, err := l.Catalog.GhostPrune(ctx, key, sessionIDs, validSessionIDs)
	if err != nil {
		return pruned, fmt.Errorf("prune catalog for index ref=%s: %w", keyRef, err)
	}

	l.logger().Debug(
		"session_index_ghost_prune_completed",
		slog.String("key_ref", keyRef),
		slog.Int("session_count", len(sessionIDs)),
		slog.Int("valid_count", len(validSessionIDs)),
		slog.Int("pruned", pruned),
	)

	return pruned, nil
}

func (l *Loop) loadValidSessionIDs(ctx context.Context, sessionIDs []string) (map[string]struct{}, error) {
	metas, err := l.MetadataRepo.GetBySessionIDs(ctx, sessionIDs)
	if err != nil {
		return nil, fmt.Errorf("get session metadata: %w", err)
	}

	validSessionIDs := make(map[string]struct{}, len(metas))
	for i := range metas {
		validSessionIDs[metas[i].SessionID] = struct{}{}
	}

	return validSessionIDs, nil
}
