package app

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"

	"github.com/park285/iris-client-go/v6/webhook"
	"github.com/park285/shared-go/sqlite/sqlitestore"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
)

type webhookReplayStore struct{ *sqlitestore.Store }

func replayDigest(raw string) string {
	sum := sha256.Sum256([]byte(raw))
	return hex.EncodeToString(sum[:])
}

func (s webhookReplayStore) IsDuplicate(ctx context.Context, key string, ttl time.Duration) (bool, error) {
	if key == "" {
		return false, errors.New("empty webhook replay key")
	}

	duplicate, err := s.Store.IsDuplicate(ctx, replayDigest(key), ttl)
	if err != nil {
		return false, errors.New("webhook replay database unavailable")
	}

	return duplicate, nil
}

func buildIrisDurableWebhookHandler(ctx context.Context, logger *slog.Logger, metrics *observability.Metrics, nonce webhook.SetOnceNonceStore, cfg *config.Config, admitter webhook.MessageAdmitter) (*webhook.Handler, error) {
	if nonce == nil {
		return nil, errors.New("webhook nonce store is required")
	}

	wh, err := webhook.NewDurableHandler(admitter,
		webhook.WithWebhookToken(strings.TrimSpace(cfg.IrisWebhookToken)),
		webhook.WithWebhookLogger(logger),
		webhook.WithContext(ctx),
		webhook.WithMetrics(metrics),
		webhook.WithNonceTimeout(cfg.WebhookDedupTimeout),
		webhook.WithMaxBodyBytes(cfg.WebhookMaxBodyBytes),
		webhook.WithNonceStore(nonce),
		webhook.WithAdmitTimeout(cfg.WebhookEnqueueTimeout),
	)
	if err != nil {
		return nil, fmt.Errorf("new iris durable webhook handler: %w", err)
	}

	return wh, nil
}

func bindWebhookSignatureDiagnostics(metrics *observability.Metrics, wh *webhook.Handler) {
	if metrics == nil || wh == nil {
		return
	}

	observability.BindSignatureDiagnostics(metrics, wh)
}
