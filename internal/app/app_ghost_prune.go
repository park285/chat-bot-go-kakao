package app

import (
	"context"
	"log/slog"
	"strings"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func startGhostPruneLoopIfEnabled(ctx context.Context, app *App, cfg *config.Config, catalog *session.ValkeySessionCatalog, repo *session.PGMetadataRepo, valkeyClient valkey.Client, logger *slog.Logger) {
	if repo == nil || catalog == nil || cfg.Session.IndexPruneInterval <= 0 {
		return
	}

	pruneCtx, pruneCancel := context.WithCancel(ctx)

	app.stopGhostPrune = pruneCancel
	app.ghostPruneDone = make(chan struct{})

	go func() {
		defer close(app.ghostPruneDone)

		runGhostPruneLoop(pruneCtx, catalog, repo, valkeyClient, cfg.Session.IndexPruneInterval, logger)
	}()
}

func runGhostPruneLoop(ctx context.Context, catalog *session.ValkeySessionCatalog, repo *session.PGMetadataRepo, valkeyClient valkey.Client, interval time.Duration, logger *slog.Logger) {
	ticker := time.NewTicker(interval)
	defer ticker.Stop()

	for {
		select {
		case <-ctx.Done():
			return
		case <-ticker.C:
			pruneGhostEntries(ctx, catalog, repo, valkeyClient, logger)
		}
	}
}

type ghostPruneDeps struct {
	catalog      *session.ValkeySessionCatalog
	repo         *session.PGMetadataRepo
	valkeyClient valkey.Client
	logger       *slog.Logger
}

type sessionIndexKey struct {
	roomID string
	userID string
}

const (
	ghostPruneScanPattern        = "chatbot:session-index:*"
	ghostPruneScanCount          = int64(100)
	ghostPruneSessionIndexPrefix = "chatbot:session-index:{"
)

func pruneGhostEntries(ctx context.Context, catalog *session.ValkeySessionCatalog, repo *session.PGMetadataRepo, valkeyClient valkey.Client, logger *slog.Logger) {
	if ctx.Err() != nil || catalog == nil || repo == nil || valkeyClient == nil {
		return
	}

	deps := &ghostPruneDeps{catalog: catalog, repo: repo, valkeyClient: valkeyClient, logger: logger}

	var (
		cursor      uint64
		totalPruned int
	)

	for {
		scan, err := valkeyClient.Do(ctx, valkeyClient.B().Scan().Cursor(cursor).Match(ghostPruneScanPattern).Count(ghostPruneScanCount).Build()).AsScanEntry()
		if err != nil {
			logger.Debug("session_index_ghost_prune_scan_failed", slog.Any("error", err))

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

	logger.Info("session_index_ghost_prune_finished", slog.Int("total_pruned", totalPruned))
}

func (d *ghostPruneDeps) pruneKey(ctx context.Context, key string) int {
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

func (d *ghostPruneDeps) loadSessionIDs(ctx context.Context, key string, parsed sessionIndexKey) ([]string, bool) {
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

func (d *ghostPruneDeps) loadValidSessionIDs(ctx context.Context, key string, parsed sessionIndexKey, sessionIDs []string) (map[string]struct{}, bool) {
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
