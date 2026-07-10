package ghostprune

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

// Catalog는 세션 인덱스의 ghost entry 제거 기능만 요구한다.
type Catalog interface {
	GhostPrune(ctx context.Context, roomID, userID string, validSessionIDs map[string]struct{}) (int, error)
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
	ValkeyClient valkey.Client
	Metrics      Metrics
	Logger       *slog.Logger
	Interval     time.Duration
	ScanCount    int64
}

type pruneDeps struct {
	catalog      Catalog
	repo         MetadataRepo
	valkeyClient valkey.Client
	logger       *slog.Logger
	scanCount    int64
}

type sessionIndexKey struct {
	roomID string
	userID string
}

const (
	ghostPruneScanPattern        = "chatbot:session-index:*"
	defaultGhostPruneScanCount   = int64(100)
	ghostPruneSessionIndexPrefix = "chatbot:session-index:{"
)

func (l Loop) Run(ctx context.Context) {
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

// RunOnce는 Valkey 세션 인덱스를 한 번 순회하고 구조화된 결과를 반환한다.
func (l Loop) RunOnce(ctx context.Context) (Summary, error) {
	if err := ctx.Err(); err != nil {
		return Summary{}, fmt.Errorf("ghost prune canceled: %w", err)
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

func (l Loop) runOnce(ctx context.Context) (Summary, error) {
	deps := &pruneDeps{
		catalog:      l.Catalog,
		repo:         l.MetadataRepo,
		valkeyClient: l.ValkeyClient,
		logger:       l.logger(),
		scanCount:    l.scanCount(),
	}

	var (
		cursor          uint64
		summary         Summary
		firstPartialErr error
	)

	for {
		scan, err := l.ValkeyClient.Do(ctx, l.ValkeyClient.B().Scan().Cursor(cursor).Match(ghostPruneScanPattern).Count(deps.scanCount).Build()).AsScanEntry()
		if err != nil {
			if ctxErr := ctx.Err(); ctxErr != nil {
				return summary, fmt.Errorf("ghost prune canceled: %w", ctxErr)
			}

			summary.PartialFailures++

			return summary, fmt.Errorf("scan session indexes: %w", err)
		}

		for _, key := range scan.Elements {
			summary.KeysScanned++

			pruned, pruneErr := deps.pruneKey(ctx, key)

			summary.Pruned += pruned

			if pruneErr == nil {
				continue
			}

			if ctxErr := ctx.Err(); ctxErr != nil {
				return summary, fmt.Errorf("ghost prune canceled: %w", ctxErr)
			}

			summary.PartialFailures++

			if firstPartialErr == nil {
				firstPartialErr = pruneErr
			}

			deps.logger.Warn(
				"session_index_ghost_prune_key_failed",
				slog.String("key_ref", sessionIndexKeyRef(key)),
				slog.Any("error", pruneErr),
			)
		}

		cursor = scan.Cursor
		if cursor == 0 {
			break
		}
	}

	if firstPartialErr != nil {
		return summary, fmt.Errorf("prune session indexes with %d partial failures: %w", summary.PartialFailures, firstPartialErr)
	}

	return summary, nil
}

func (l Loop) validate() error {
	switch {
	case l.Catalog == nil:
		return errors.New("ghost prune catalog is required")
	case l.MetadataRepo == nil:
		return errors.New("ghost prune metadata repo is required")
	case l.ValkeyClient == nil:
		return errors.New("ghost prune Valkey client is required")
	default:
		return nil
	}
}

func (l Loop) report(summary Summary, err error) {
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

	l.logger().Info("session_index_ghost_prune_finished", attrs...)
}

func (l Loop) logger() *slog.Logger {
	if l.Logger != nil {
		return l.Logger
	}

	return slog.Default()
}

func (l Loop) scanCount() int64 {
	if l.ScanCount > 0 {
		return l.ScanCount
	}

	return defaultGhostPruneScanCount
}

func (d *pruneDeps) pruneKey(ctx context.Context, key string) (int, error) {
	keyRef := sessionIndexKeyRef(key)
	parsed, ok := parseSessionIndexKey(key)

	if !ok {
		return 0, fmt.Errorf("parse session index key ref=%s", keyRef)
	}

	sessionIDs, exists, err := d.loadSessionIDs(ctx, key)
	if err != nil {
		return 0, fmt.Errorf("list sessions for index ref=%s: %w", keyRef, err)
	}

	if !exists {
		return 0, nil
	}

	validSessionIDs, err := d.loadValidSessionIDs(ctx, sessionIDs)
	if err != nil {
		return 0, fmt.Errorf("lookup metadata for index ref=%s: %w", keyRef, err)
	}

	pruned, err := d.catalog.GhostPrune(ctx, parsed.roomID, parsed.userID, validSessionIDs)
	if err != nil {
		return pruned, fmt.Errorf("prune catalog for index ref=%s: %w", keyRef, err)
	}

	d.logger.Debug(
		"session_index_ghost_prune_completed",
		slog.String("key_ref", keyRef),
		slog.Int("session_count", len(sessionIDs)),
		slog.Int("valid_count", len(validSessionIDs)),
		slog.Int("pruned", pruned),
	)

	return pruned, nil
}

func sessionIndexKeyRef(key string) string {
	sum := sha256.Sum256([]byte(key))

	return hex.EncodeToString(sum[:8])
}

func parseSessionIndexKey(key string) (sessionIndexKey, bool) {
	trimmed := strings.TrimPrefix(key, ghostPruneSessionIndexPrefix)
	parts := strings.SplitN(trimmed, "}:", 2)

	if len(parts) != 2 || strings.TrimSpace(parts[0]) == "" || strings.TrimSpace(parts[1]) == "" {
		return sessionIndexKey{}, false
	}

	return sessionIndexKey{roomID: parts[0], userID: parts[1]}, true
}

func (d *pruneDeps) loadSessionIDs(ctx context.Context, key string) ([]string, bool, error) {
	resp := d.valkeyClient.Do(ctx, d.valkeyClient.B().Zrange().Key(key).Min("0").Max("-1").Build())
	if respErr := resp.Error(); respErr != nil {
		if valkey.IsValkeyNil(respErr) {
			return nil, false, nil
		}

		return nil, false, fmt.Errorf("read session index members: %w", respErr)
	}

	sessionIDs, err := resp.AsStrSlice()
	if err != nil {
		if valkey.IsValkeyNil(err) {
			return nil, false, nil
		}

		return nil, false, fmt.Errorf("decode session index members: %w", err)
	}

	return sessionIDs, true, nil
}

func (d *pruneDeps) loadValidSessionIDs(ctx context.Context, sessionIDs []string) (map[string]struct{}, error) {
	metas, err := d.repo.GetBySessionIDs(ctx, sessionIDs)
	if err != nil {
		return nil, fmt.Errorf("get session metadata: %w", err)
	}

	validSessionIDs := make(map[string]struct{}, len(metas))
	for i := range metas {
		validSessionIDs[metas[i].SessionID] = struct{}{}
	}

	return validSessionIDs, nil
}
