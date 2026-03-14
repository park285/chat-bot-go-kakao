package memoryhttp

import (
	"bytes"
	"context"
	"fmt"
	"log/slog"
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
	Timeout time.Duration
	Logger  *slog.Logger
}

func NewClient(baseURL, token string, opt ClientOptions) *Client {
	timeout := opt.Timeout
	if timeout <= 0 {
		timeout = 10 * time.Second
	}
	return &Client{
		baseURL:    strings.TrimRight(strings.TrimSpace(baseURL), "/"),
		token:      strings.TrimSpace(token),
		httpClient: &http.Client{Timeout: timeout},
		logger:     opt.Logger,
	}
}

func (c *Client) LoadContext(ctx context.Context, input memorytransport.ContextRequest) (memorytransport.ContextResponse, error) {
	var out memorytransport.ContextResponse
	if strings.TrimSpace(c.baseURL) == "" {
		return out, fmt.Errorf("memory service base url is empty")
	}
	endpoint, err := url.JoinPath(c.baseURL, "/internal/memory/context")
	if err != nil {
		return out, fmt.Errorf("join memory context url: %w", err)
	}
	body, err := jsonx.Marshal(input)
	if err != nil {
		return out, fmt.Errorf("marshal memory context request: %w", err)
	}
	req, err := http.NewRequestWithContext(ctx, http.MethodPost, endpoint, bytes.NewReader(body))
	if err != nil {
		return out, fmt.Errorf("build memory context request: %w", err)
	}
	req.Header.Set("Content-Type", "application/json")
	if c.token != "" {
		req.Header.Set(HeaderServiceAuthorization, "Bearer "+c.token)
	}
	resp, err := c.httpClient.Do(req)
	if err != nil {
		return out, fmt.Errorf("request memory context: %w", err)
	}
	defer func() { _ = resp.Body.Close() }()
	if resp.StatusCode != http.StatusOK {
		return out, fmt.Errorf("memory context returned %s", resp.Status)
	}
	if err := jsonx.NewDecoder(resp.Body).Decode(&out); err != nil {
		return out, fmt.Errorf("decode memory context response: %w", err)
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
	resp, err := c.httpClient.Do(req)
	if err != nil {
		if c.logger != nil {
			c.logger.Warn("memory service ready ping failed", slog.Any("error", err))
		}
		return false
	}
	defer func() { _ = resp.Body.Close() }()
	return resp.StatusCode == http.StatusOK
}
