package memoryhttp

import (
	"bytes"
	"context"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"net"
	"net/http"
	"net/url"
	"strings"
	"time"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/memorytransport"
)

const HeaderServiceAuthorization = "Authorization"

type Client struct {
	baseURL    string
	token      string
	httpClient *http.Client
	logger     *slog.Logger
}

type ClientOptions struct {
	Timeout               time.Duration
	DialTimeout           time.Duration
	ResponseHeaderTimeout time.Duration
	IdleConnTimeout       time.Duration
	MaxIdleConns          int
	MaxIdleConnsPerHost   int
	Logger                *slog.Logger
}

func NewClient(baseURL, token string, opt ClientOptions) *Client {
	opt = withDefaultClientOptions(opt)

	return &Client{
		baseURL:    strings.TrimRight(strings.TrimSpace(baseURL), "/"),
		token:      strings.TrimSpace(token),
		httpClient: newHTTPClient(opt),
		logger:     opt.Logger,
	}
}

func withDefaultClientOptions(opt ClientOptions) ClientOptions {
	opt.Timeout = defaultPositiveDuration(opt.Timeout, 10*time.Second)
	opt.DialTimeout = defaultPositiveDuration(opt.DialTimeout, 3*time.Second)
	opt.ResponseHeaderTimeout = defaultPositiveDuration(opt.ResponseHeaderTimeout, 5*time.Second)
	opt.IdleConnTimeout = defaultPositiveDuration(opt.IdleConnTimeout, 90*time.Second)
	opt.MaxIdleConns = defaultPositiveInt(opt.MaxIdleConns, 64)
	opt.MaxIdleConnsPerHost = defaultPositiveInt(opt.MaxIdleConnsPerHost, 64)

	return opt
}

func defaultPositiveDuration(value, fallback time.Duration) time.Duration {
	if value > 0 {
		return value
	}

	return fallback
}

func defaultPositiveInt(value, fallback int) int {
	if value > 0 {
		return value
	}

	return fallback
}

func newHTTPClient(opt ClientOptions) *http.Client {
	return &http.Client{
		Timeout:   opt.Timeout,
		Transport: newTransport(opt),
	}
}

func newTransport(opt ClientOptions) *http.Transport {
	return &http.Transport{
		MaxIdleConns:          opt.MaxIdleConns,
		MaxIdleConnsPerHost:   opt.MaxIdleConnsPerHost,
		IdleConnTimeout:       opt.IdleConnTimeout,
		ResponseHeaderTimeout: opt.ResponseHeaderTimeout,
		DialContext: (&net.Dialer{
			Timeout:   opt.DialTimeout,
			KeepAlive: 30 * time.Second,
		}).DialContext,
		TLSHandshakeTimeout: 5 * time.Second,
	}
}

func (c *Client) LoadContext(ctx context.Context, input memorytransport.ContextRequest) (memorytransport.ContextResponse, error) {
	var out memorytransport.ContextResponse

	if strings.TrimSpace(c.baseURL) == "" {
		return out, errors.New("memory service base url is empty")
	}

	endpoint, err := url.JoinPath(c.baseURL, "/internal/memory/context")
	if err != nil {
		return out, fmt.Errorf("join memory context url: %w", err)
	}

	body, err := jsonx.Marshal(input)
	if err != nil {
		return out, fmt.Errorf("marshal memory context request: %w", err)
	}

	//nolint:gosec // endpoint is derived from validated internal service config, not direct user input.
	req, err := http.NewRequestWithContext(ctx, http.MethodPost, endpoint, bytes.NewReader(body))
	if err != nil {
		return out, fmt.Errorf("build memory context request: %w", err)
	}

	req.Header.Set("Content-Type", "application/json")

	if c.token != "" {
		req.Header.Set(HeaderServiceAuthorization, "Bearer "+c.token)
	}

	//nolint:bodyclose // The response body is closed explicitly after decode/status handling.
	resp, err := c.httpClient.Do(req) //nolint:gosec // outbound target is the configured memory-service boundary.
	if err != nil {
		return out, fmt.Errorf("request memory context: %w", err)
	}

	if resp.StatusCode != http.StatusOK {
		if closeErr := closeResponseBody(resp.Body, "close memory context response body"); closeErr != nil {
			return out, fmt.Errorf("close memory context error response body: %w", closeErr)
		}

		return out, fmt.Errorf("memory context returned %s", resp.Status)
	}

	if err := jsonx.NewDecoder(resp.Body).Decode(&out); err != nil {
		if closeErr := closeResponseBody(resp.Body, "close memory context response body"); closeErr != nil {
			return out, fmt.Errorf("decode memory context response: %w", errors.Join(err, closeErr))
		}

		return out, fmt.Errorf("decode memory context response: %w", err)
	}

	if closeErr := closeResponseBody(resp.Body, "close memory context response body"); closeErr != nil {
		return out, fmt.Errorf("close memory context response body: %w", closeErr)
	}

	return out, nil
}

func (c *Client) Ping(ctx context.Context) bool {
	if strings.TrimSpace(c.baseURL) == "" {
		return false
	}

	endpoint, err := url.JoinPath(c.baseURL, "/ready")
	if err != nil {
		return false
	}

	req, err := http.NewRequestWithContext(ctx, http.MethodGet, endpoint, http.NoBody)
	if err != nil {
		return false
	}

	//nolint:bodyclose // The response body is closed explicitly after status handling.
	resp, err := c.httpClient.Do(req)
	if err != nil {
		if c.logger != nil {
			c.logger.Warn("memory_service_ping_failed", slog.Any("error", err))
		}

		return false
	}

	statusOK := resp.StatusCode == http.StatusOK
	if closeErr := closeResponseBody(resp.Body, "close memory ping response body"); closeErr != nil && c.logger != nil {
		c.logger.Warn("memory_service_ping_close_failed", slog.Any("error", closeErr))
	}

	return statusOK
}

func closeResponseBody(body io.Closer, action string) error {
	if err := body.Close(); err != nil {
		return fmt.Errorf("%s: %w", action, err)
	}

	return nil
}
