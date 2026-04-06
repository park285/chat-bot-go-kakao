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

	"github.com/kapu/chat-bot-go-kakao/internal/defaults"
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
	opt.Timeout = defaults.PositiveDuration(opt.Timeout, 10*time.Second)
	opt.DialTimeout = defaults.PositiveDuration(opt.DialTimeout, 3*time.Second)
	opt.ResponseHeaderTimeout = defaults.PositiveDuration(opt.ResponseHeaderTimeout, 5*time.Second)
	opt.IdleConnTimeout = defaults.PositiveDuration(opt.IdleConnTimeout, 90*time.Second)
	opt.MaxIdleConns = defaults.PositiveInt(opt.MaxIdleConns, 64)
	opt.MaxIdleConnsPerHost = defaults.PositiveInt(opt.MaxIdleConnsPerHost, 64)

	return opt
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
	return postInternalJSON[memorytransport.ContextResponse](ctx, c, "/internal/memory/context", input, "memory context")
}

func (c *Client) ResetMemory(ctx context.Context, input memorytransport.ResetRequest) (memorytransport.ResetResponse, error) {
	return postInternalJSON[memorytransport.ResetResponse](ctx, c, "/internal/memory/reset", input, "memory reset")
}

func (c *Client) GetMemoryPreference(ctx context.Context, input memorytransport.PreferenceRequest) (memorytransport.PreferenceResponse, error) {
	return postInternalJSON[memorytransport.PreferenceResponse](ctx, c, "/internal/memory/preference/get", input, "memory preference get")
}

func (c *Client) SetMemoryPreference(ctx context.Context, input memorytransport.SetPreferenceRequest) (memorytransport.PreferenceResponse, error) {
	return postInternalJSON[memorytransport.PreferenceResponse](ctx, c, "/internal/memory/preference/set", input, "memory preference set")
}

func (c *Client) GetChatSettings(ctx context.Context, input memorytransport.ChatSettingsRequest) (memorytransport.ChatSettingsResponse, error) {
	return postInternalJSON[memorytransport.ChatSettingsResponse](ctx, c, "/internal/memory/chat-settings/get", input, "chat settings get")
}

func (c *Client) SetChatSettings(ctx context.Context, input memorytransport.SetChatSettingsRequest) (memorytransport.ChatSettingsResponse, error) {
	return postInternalJSON[memorytransport.ChatSettingsResponse](ctx, c, "/internal/memory/chat-settings/set", input, "chat settings set")
}

func postInternalJSON[T any](ctx context.Context, c *Client, path string, input any, label string) (T, error) {
	var out T

	if c == nil {
		return out, errors.New("memory client is nil")
	}

	if strings.TrimSpace(c.baseURL) == "" {
		return out, errors.New("memory service base url is empty")
	}

	req, err := buildInternalJSONRequest(ctx, c, path, input, label)
	if err != nil {
		return out, fmt.Errorf("prepare %s request: %w", label, err)
	}

	//nolint:bodyclose // The response body is closed explicitly after decode/status handling.
	resp, err := c.httpClient.Do(req) //nolint:gosec // outbound target is the configured memory-service boundary.
	if err != nil {
		return out, fmt.Errorf("request %s: %w", label, err)
	}

	return decodeInternalJSONResponse[T](resp, label)
}

func buildInternalJSONRequest(ctx context.Context, c *Client, path string, input any, label string) (*http.Request, error) {
	endpoint, err := url.JoinPath(c.baseURL, path)
	if err != nil {
		return nil, fmt.Errorf("join %s url: %w", label, err)
	}

	body, err := jsonx.Marshal(input)
	if err != nil {
		return nil, fmt.Errorf("marshal %s request: %w", label, err)
	}

	//nolint:gosec // endpoint is derived from validated internal service config, not direct user input.
	req, err := http.NewRequestWithContext(ctx, http.MethodPost, endpoint, bytes.NewReader(body))
	if err != nil {
		return nil, fmt.Errorf("build %s request: %w", label, err)
	}

	req.Header.Set("Content-Type", "application/json")

	if c.token != "" {
		req.Header.Set(HeaderServiceAuthorization, "Bearer "+c.token)
	}

	return req, nil
}

func decodeInternalJSONResponse[T any](resp *http.Response, label string) (T, error) {
	var out T

	if resp.StatusCode != http.StatusOK {
		if closeErr := closeResponseBody(resp.Body, "close "+label+" response body"); closeErr != nil {
			return out, fmt.Errorf("close %s error response body: %w", label, closeErr)
		}

		return out, fmt.Errorf("%s returned %s", label, resp.Status)
	}

	if err := jsonx.NewDecoder(resp.Body).Decode(&out); err != nil {
		if closeErr := closeResponseBody(resp.Body, "close "+label+" response body"); closeErr != nil {
			return out, fmt.Errorf("decode %s response: %w", label, errors.Join(err, closeErr))
		}

		return out, fmt.Errorf("decode %s response: %w", label, err)
	}

	if closeErr := closeResponseBody(resp.Body, "close "+label+" response body"); closeErr != nil {
		return out, fmt.Errorf("close %s response body: %w", label, closeErr)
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
