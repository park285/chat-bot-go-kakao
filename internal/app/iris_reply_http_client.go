package app

import (
	"context"
	"crypto/tls"
	"log/slog"
	"net"
	"net/http"
	"net/url"
	"strings"
	"time"

	"golang.org/x/net/http2"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func newIrisReplyHTTPClient(baseURL string, cfg *config.Config, logger *slog.Logger) *http.Client {
	timeout := cfg.IrisClientTimeout
	if timeout <= 0 {
		timeout = 10 * time.Second
	}

	return &http.Client{
		Timeout:   timeout,
		Transport: selectIrisReplyTransport(baseURL, cfg, logger),
	}
}

func selectIrisReplyTransport(baseURL string, cfg *config.Config, logger *slog.Logger) http.RoundTripper {
	parsed, err := url.Parse(strings.TrimSpace(baseURL))
	if err != nil {
		if logger != nil {
			logger.Warn("iris_base_url_invalid", slog.String("base_url", baseURL), slog.Any("error", err))
		}

		return newIrisHTTP1Transport(cfg, true)
	}

	switch transport := strings.ToLower(strings.TrimSpace(cfg.IrisTransport)); transport {
	case "http1", "http", "http/1.1":
		return newIrisHTTP1Transport(cfg, false)
	case "", "h2c", "http2":
	default:
		if logger != nil {
			logger.Warn("iris_transport_unknown", slog.String("transport", transport))
		}
	}

	if strings.EqualFold(parsed.Scheme, "http") {
		return newIrisH2CTransport(cfg)
	}

	return newIrisHTTP1Transport(cfg, true)
}

func newIrisHTTP1Transport(cfg *config.Config, forceHTTP2 bool) *http.Transport {
	dialer := &net.Dialer{
		Timeout:   cfg.IrisDialTimeout,
		KeepAlive: 30 * time.Second,
	}

	return &http.Transport{
		Proxy:                 http.ProxyFromEnvironment,
		DialContext:           dialer.DialContext,
		ForceAttemptHTTP2:     forceHTTP2,
		MaxIdleConns:          cfg.IrisMaxIdleConns,
		MaxIdleConnsPerHost:   cfg.IrisMaxIdleConnsPerHost,
		IdleConnTimeout:       cfg.IrisIdleConnTimeout,
		ResponseHeaderTimeout: cfg.IrisResponseHeaderTimeout,
		TLSHandshakeTimeout:   10 * time.Second,
	}
}

func newIrisH2CTransport(cfg *config.Config) *http2.Transport {
	dialer := &net.Dialer{
		Timeout:   cfg.IrisDialTimeout,
		KeepAlive: 30 * time.Second,
	}

	return &http2.Transport{
		AllowHTTP:       true,
		IdleConnTimeout: cfg.IrisIdleConnTimeout,
		DialTLSContext: func(ctx context.Context, network, addr string, _ *tls.Config) (net.Conn, error) {
			return dialer.DialContext(ctx, network, addr)
		},
	}
}
