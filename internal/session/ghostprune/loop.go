package ghostprune

import (
	"context"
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

// Loop는 Valkey 세션 인덱스의 ghost entry를 주기적으로 정리한다.
type Loop struct {
	Catalog      Catalog
	MetadataRepo MetadataRepo
	ValkeyClient valkey.Client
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
			l.prune(ctx)
		}
	}
}

func (l Loop) prune(ctx context.Context) {
	if ctx.Err() != nil || l.Catalog == nil || l.MetadataRepo == nil || l.ValkeyClient == nil {
		return
	}

	deps := &pruneDeps{
		catalog:      l.Catalog,
		repo:         l.MetadataRepo,
		valkeyClient: l.ValkeyClient,
		logger:       l.logger(),
		scanCount:    l.scanCount(),
	}

	var (
		cursor      uint64
		totalPruned int
	)

	for {
		scan, err := l.ValkeyClient.Do(ctx, l.ValkeyClient.B().Scan().Cursor(cursor).Match(ghostPruneScanPattern).Count(deps.scanCount).Build()).AsScanEntry()
		if err != nil {
			deps.logger.Debug("session_index_ghost_prune_scan_failed", slog.Any("error", err))

			break
		}

		for _, key := range scan.Elements {
			totalPruned += deps.pruneKey(ctx, key)
		}

		cursor = scan.Cursor
		if cursor == 0 {
			break
		}
	}

	deps.logger.Info("session_index_ghost_prune_finished", slog.Int("total_pruned", totalPruned))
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

func (d *pruneDeps) pruneKey(ctx context.Context, key string) int {
	parsed, ok := parseSessionIndexKey(key)
	if !ok {
		d.logger.Debug("session_index_ghost_prune_key_parse_failed", slog.String("key", key))

		return 0
	}

	sessionIDs, ok := d.loadSessionIDs(ctx, key, parsed)
	if !ok {
		return 0
	}

	validSessionIDs, ok := d.loadValidSessionIDs(ctx, key, parsed, sessionIDs)
	if !ok {
		return 0
	}

	pruned, err := d.catalog.GhostPrune(ctx, parsed.roomID, parsed.userID, validSessionIDs)
	if err != nil {
		d.logger.Debug(
			"session_index_ghost_prune_failed",
			slog.String("key", key),
			slog.String("room_id", parsed.roomID),
			slog.String("user_id", parsed.userID),
			slog.Int("session_count", len(sessionIDs)),
			slog.Any("error", err),
		)

		return 0
	}

	d.logger.Debug(
		"session_index_ghost_prune_completed",
		slog.String("key", key),
		slog.String("room_id", parsed.roomID),
		slog.String("user_id", parsed.userID),
		slog.Int("session_count", len(sessionIDs)),
		slog.Int("valid_count", len(validSessionIDs)),
		slog.Int("pruned", pruned),
	)

	return pruned
}

func parseSessionIndexKey(key string) (sessionIndexKey, bool) {
	trimmed := strings.TrimPrefix(key, ghostPruneSessionIndexPrefix)
	parts := strings.SplitN(trimmed, "}:", 2)

	if len(parts) != 2 || strings.TrimSpace(parts[0]) == "" || strings.TrimSpace(parts[1]) == "" {
		return sessionIndexKey{}, false
	}

	return sessionIndexKey{roomID: parts[0], userID: parts[1]}, true
}

func (d *pruneDeps) loadSessionIDs(ctx context.Context, key string, parsed sessionIndexKey) ([]string, bool) {
	resp := d.valkeyClient.Do(ctx, d.valkeyClient.B().Zrange().Key(key).Min("0").Max("-1").Build())
	if respErr := resp.Error(); respErr != nil && !valkey.IsValkeyNil(respErr) {
		d.logger.Debug(
			"session_index_ghost_prune_list_failed",
			slog.String("key", key),
			slog.String("room_id", parsed.roomID),
			slog.String("user_id", parsed.userID),
			slog.Any("error", respErr),
		)

		return nil, false
	}

	sessionIDs, err := resp.AsStrSlice()
	if err != nil {
		if !valkey.IsValkeyNil(err) {
			d.logger.Debug(
				"session_index_ghost_prune_decode_failed",
				slog.String("key", key),
				slog.String("room_id", parsed.roomID),
				slog.String("user_id", parsed.userID),
				slog.Any("error", err),
			)
		}

		return nil, false
	}

	return sessionIDs, true
}

func (d *pruneDeps) loadValidSessionIDs(ctx context.Context, key string, parsed sessionIndexKey, sessionIDs []string) (map[string]struct{}, bool) {
	metas, err := d.repo.GetBySessionIDs(ctx, sessionIDs)
	if err != nil {
		d.logger.Debug(
			"session_index_ghost_prune_metadata_lookup_failed",
			slog.String("key", key),
			slog.String("room_id", parsed.roomID),
			slog.String("user_id", parsed.userID),
			slog.Int("session_count", len(sessionIDs)),
			slog.Any("error", err),
		)

		return nil, false
	}

	validSessionIDs := make(map[string]struct{}, len(metas))
	for i := range metas {
		validSessionIDs[metas[i].SessionID] = struct{}{}
	}

	return validSessionIDs, true
}
