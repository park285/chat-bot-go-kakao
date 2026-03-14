package iris

import (
	"bytes"
	"context"
	"crypto/tls"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"net"
	"net/http"
	"net/url"
	"strings"
	"time"
	"unicode"

	"github.com/cenkalti/backoff/v5"
	"golang.org/x/net/http2"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

type Client struct {
	baseURL  string
	botToken string
	client   *http.Client
	logger   *slog.Logger
}

type ClientOptions struct {
	Transport             string
	Timeout               time.Duration
	DialTimeout           time.Duration
	ResponseHeaderTimeout time.Duration
	IdleConnTimeout       time.Duration
	MaxIdleConns          int
	MaxIdleConnsPerHost   int
}

func NewClient(baseURL, botToken string, logger *slog.Logger, opt ClientOptions) *Client {
	if logger == nil {
		logger = slog.Default()
	}
	opt = withDefaultClientOptions(opt)

	baseURL = strings.TrimRight(strings.TrimSpace(baseURL), "/")
	return &Client{
		baseURL:  baseURL,
		botToken: botToken,
		logger:   logger,
		client:   newHTTPClient(baseURL, opt, logger),
	}
}

func withDefaultClientOptions(opt ClientOptions) ClientOptions {
	opt.Timeout = defaultPositiveDuration(opt.Timeout, 10*time.Second)
	opt.DialTimeout = defaultPositiveDuration(opt.DialTimeout, 3*time.Second)
	opt.ResponseHeaderTimeout = defaultPositiveDuration(opt.ResponseHeaderTimeout, 5*time.Second)
	opt.IdleConnTimeout = defaultPositiveDuration(opt.IdleConnTimeout, 90*time.Second)
	opt.MaxIdleConns = defaultPositiveInt(opt.MaxIdleConns, 10)
	opt.MaxIdleConnsPerHost = defaultPositiveInt(opt.MaxIdleConnsPerHost, 10)
	return opt
}

func newHTTPClient(baseURL string, opt ClientOptions, logger *slog.Logger) *http.Client {
	return &http.Client{
		Timeout:   opt.Timeout,
		Transport: newTransport(baseURL, opt, logger),
	}
}

func newTransport(baseURL string, opt ClientOptions, logger *slog.Logger) http.RoundTripper {
	parsed, err := url.Parse(baseURL)
	if err != nil {
		if logger != nil {
			logger.Warn("invalid iris base url; falling back to http1", slog.String("base_url", baseURL), slog.Any("error", err))
		}
		return newHTTPTransport(opt)
	}

	transport := strings.ToLower(strings.TrimSpace(opt.Transport))
	switch transport {
	case "http1", "http", "http/1.1":
		return newHTTPTransport(opt)
	case "", "h2c", "http2":
	default:
		if logger != nil {
			logger.Warn("unknown iris transport; falling back to h2c", slog.String("transport", transport))
		}
	}

	if strings.EqualFold(parsed.Scheme, "http") {
		return &http2.Transport{
			AllowHTTP:       true,
			IdleConnTimeout: opt.IdleConnTimeout,
			DialTLSContext: func(ctx context.Context, network, addr string, _ *tls.Config) (net.Conn, error) {
				dialer := &net.Dialer{Timeout: opt.DialTimeout, KeepAlive: 30 * time.Second}
				return dialer.DialContext(ctx, network, addr)
			},
		}
	}
	return newHTTPTransport(opt)
}

func newHTTPTransport(opt ClientOptions) *http.Transport {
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

func (c *Client) SendMessage(ctx context.Context, room, message string, opts ...SendOption) error {
	options := applySendOptions(opts)
	reqBody := ReplyRequest{
		Type:     "text",
		Room:     room,
		Data:     message,
		ThreadID: normalizeReplyThreadID(options.ThreadID),
	}
	return c.postJSON(ctx, PathReply, reqBody)
}

func (c *Client) Ping(ctx context.Context) bool {
	exp := backoff.NewExponentialBackOff()
	exp.InitialInterval = 50 * time.Millisecond
	exp.MaxInterval = 100 * time.Millisecond
	exp.RandomizationFactor = 0
	exp.Multiplier = 2

	_, err := backoff.Retry(ctx, func() (bool, error) {
		return c.pingOnce(ctx)
	},
		backoff.WithBackOff(exp),
		backoff.WithMaxTries(3),
		backoff.WithMaxElapsedTime(300*time.Millisecond),
		backoff.WithNotify(func(err error, d time.Duration) {
			if c.logger != nil {
				c.logger.Warn("iris ready ping retry scheduled",
					slog.Any("error", err),
					slog.Duration("backoff", d),
					slog.String("base_url", c.baseURL),
				)
			}
		}),
	)
	return err == nil
}

func (c *Client) pingOnce(ctx context.Context) (bool, error) {
	for _, probe := range pingProbePolicy() {
		ok, status, err := c.probe(ctx, probe.method, probe.path)
		if err != nil {
			return false, err
		}
		if ok {
			return true, nil
		}
		if probe.shouldFallback(status) {
			continue
		}
		if status >= 400 && status < 500 {
			return false, permanentProbeError(status)
		}
		return false, errors.New(statusText(status))
	}
	return false, nil
}

type pingProbeSpec struct {
	method         string
	path           string
	shouldFallback func(status int) bool
}

func pingProbePolicy() []pingProbeSpec {
	return []pingProbeSpec{
		{method: http.MethodGet, path: PathReady, shouldFallback: isNotFoundStatus},
		{method: http.MethodGet, path: PathHealth, shouldFallback: isNotFoundStatus},
		{method: http.MethodOptions, path: PathReply, shouldFallback: neverFallback},
	}
}

func isNotFoundStatus(status int) bool {
	return status == http.StatusNotFound
}

func neverFallback(int) bool {
	return false
}

func (c *Client) probe(ctx context.Context, method, path string) (bool, int, error) {
	req, err := c.newRequest(ctx, method, path, nil)
	if err != nil {
		return false, 0, fmt.Errorf("build iris probe request: %w", backoff.Permanent(err))
	}
	resp, err := c.client.Do(req)
	if err != nil {
		return false, 0, fmt.Errorf("execute iris probe request: %w", err)
	}
	defer func() { _ = resp.Body.Close() }()

	switch {
	case resp.StatusCode >= 200 && resp.StatusCode < 300:
		return true, resp.StatusCode, nil
	case method == http.MethodOptions && path == PathReply && isReplyReachableStatus(resp.StatusCode):
		return true, resp.StatusCode, nil
	default:
		return false, resp.StatusCode, nil
	}
}

func isReplyReachableStatus(status int) bool {
	return status == http.StatusMethodNotAllowed ||
		status == http.StatusUnauthorized ||
		status == http.StatusForbidden ||
		status == http.StatusBadRequest
}

func statusText(status int) string {
	if status <= 0 {
		return "unknown status"
	}
	return http.StatusText(status)
}

func permanentProbeError(status int) error {
	return fmt.Errorf("permanent iris probe status %d: %w", status, backoff.Permanent(errors.New(statusText(status))))
}

func (c *Client) postJSON(ctx context.Context, path string, body any) error {
	var buf bytes.Buffer
	if err := jsonx.NewEncoder(&buf).Encode(body); err != nil {
		return fmt.Errorf("encode iris request: %w", err)
	}
	req, err := c.newRequest(ctx, http.MethodPost, path, &buf)
	if err != nil {
		return err
	}
	req.Header.Set("Content-Type", "application/json")

	resp, err := c.client.Do(req)
	if err != nil {
		return fmt.Errorf("call iris %s: %w", path, err)
	}
	defer func() { _ = resp.Body.Close() }()
	if resp.StatusCode >= 400 {
		payload, _ := io.ReadAll(io.LimitReader(resp.Body, 8<<10))
		return fmt.Errorf("iris %s returned %d: %s", path, resp.StatusCode, strings.TrimSpace(string(payload)))
	}
	return nil
}

func normalizeReplyThreadID(threadID *string) *string {
	if threadID == nil {
		return nil
	}
	trimmed := strings.TrimSpace(*threadID)
	if trimmed == "" {
		return nil
	}
	for _, r := range trimmed {
		if !unicode.IsDigit(r) {
			return nil
		}
	}
	return &trimmed
}

func (c *Client) newRequest(ctx context.Context, method, path string, body io.Reader) (*http.Request, error) {
	req, err := http.NewRequestWithContext(ctx, method, c.baseURL+path, body)
	if err != nil {
		return nil, fmt.Errorf("build iris request: %w", err)
	}
	if token := ResolveToken(c.botToken); token != "" {
		req.Header.Set(HeaderBotToken, token)
	}
	return req, nil
}
