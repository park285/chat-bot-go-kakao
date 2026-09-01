package app

import (
	"errors"
	"fmt"
	"log/slog"
	"net/http"
	"strings"
	"time"

	"github.com/park285/shared-go/v2/pkg/httputil"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/integrations/beopmang"
	"github.com/kapu/chat-bot-go-kakao/internal/law/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/law/lawindex"
)

func lawBotEnabled(cfg *config.Config) bool {
	return cfg != nil && strings.TrimSpace(cfg.LawBotBeopmangURL) != ""
}

func buildLawProvider(cfg *config.Config, logger *slog.Logger) (*lawbot.Provider, error) {
	resolver, err := loadLawIndexResolver(cfg.LawIndexDir)
	if err != nil {
		return nil, fmt.Errorf("load law index resolver: %w", err)
	}

	beopmangClient := beopmang.NewClient(cfg.LawBotBeopmangURL, newBeopmangHTTPClient())
	provider := lawbot.NewProvider(beopmangClient, cfg.LawBotMaxArticles, cfg.LawBotMaxCases, logger)
	provider.SetResolver(resolver)

	if logger != nil {
		logger.Info("law_index_resolver_enabled", slog.String("dir", strings.TrimSpace(cfg.LawIndexDir)))
	}

	return provider, nil
}

// DefaultTransport의 낮은 host pool 한도와 header stall을 피한다.
func newBeopmangHTTPClient() *http.Client {
	return httputil.NewProfiledClient(httputil.TransportProfile{
		Timeout:               3 * time.Minute,
		DialTimeout:           5 * time.Second,
		TLSHandshakeTimeout:   5 * time.Second,
		ResponseHeaderTimeout: 30 * time.Second,
		IdleConnTimeout:       90 * time.Second,
		MaxIdleConns:          16,
		MaxIdleConnsPerHost:   8,
	})
}

func loadLawIndexResolver(rawDir string) (lawbot.LawNameResolver, error) {
	dir := strings.TrimSpace(rawDir)
	if dir == "" {
		return nil, errors.New("LAW_INDEX_DIR is required when law bot is enabled")
	}

	index, err := lawindex.LoadIndex(dir)
	if err != nil {
		return nil, fmt.Errorf("load law index from %q: %w", dir, err)
	}

	return lawindex.NewResolver(index), nil
}
