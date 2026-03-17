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
			logger.Warn("iris_base_url_invalid", slog.String("base_url", baseURL), slog.Any("error", err))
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
			logger.Warn("iris_transport_unknown", slog.String("transport", transport))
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
		Type:        "text",
		Room:        room,
		Data:        message,
		ThreadID:    normalizeReplyThreadID(options.ThreadID),
		ThreadScope: normalizeReplyThreadScope(options.ThreadScope),
	}

	if err := c.postJSON(ctx, PathReply, reqBody); err != nil {
		return fmt.Errorf("send iris reply: %w", err)
	}

	return nil
}

func (c *Client) Ping(ctx context.Context) bool {
	return retryPing(ctx, c.logger, c.baseURL, c.pingOnce)
}

func (c *Client) pingOnce(ctx context.Context) (bool, error) {
	for _, probe := range pingProbePolicy() {
		result, err := c.probe(ctx, probe.method, probe.path)
		if err != nil {
			return false, fmt.Errorf("probe iris %s %s: %w", probe.method, probe.path, err)
		}

		if result.reachable {
			return true, nil
		}

		if probe.shouldFallback(result.status) {
			continue
		}

		if result.status >= 400 && result.status < 500 {
			return false, fmt.Errorf("probe iris permanent failure: %w", permanentProbeError(result.status))
		}

		return false, errors.New(statusText(result.status))
	}

	return false, nil
}

type pingProbeSpec struct {
	method         string
	path           string
	shouldFallback func(status int) bool
}

type pingProbeResult struct {
	reachable bool
	status    int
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

func (c *Client) probe(ctx context.Context, method, path string) (pingProbeResult, error) {
	req, err := c.newRequest(ctx, method, path, nil)
	if err != nil {
		return pingProbeResult{}, fmt.Errorf("build iris probe request: %w", permanent(err))
	}

	//nolint:bodyclose // The response body is closed explicitly after status handling.
	resp, err := c.client.Do(req)
	if err != nil {
		return pingProbeResult{}, fmt.Errorf("execute iris probe request: %w", err)
	}

	status := resp.StatusCode
	reachable := status >= 200 && status < 300

	if method == http.MethodOptions && path == PathReply && isReplyReachableStatus(status) {
		reachable = true
	}

	if closeErr := closeResponseBody(resp.Body, "close iris probe response body"); closeErr != nil {
		return pingProbeResult{}, fmt.Errorf("close iris probe response: %w", closeErr)
	}

	return pingProbeResult{reachable: reachable, status: status}, nil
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
	return fmt.Errorf("permanent iris probe status %d: %w", status, permanent(errors.New(statusText(status))))
}

type permanentError struct {
	err error
}

func (e permanentError) Error() string {
	if e.err == nil {
		return ""
	}

	return e.err.Error()
}

func (e permanentError) Unwrap() error {
	return e.err
}

func permanent(err error) error {
	if err == nil {
		return nil
	}

	return permanentError{err: err}
}

func isPermanentError(err error) bool {
	var target permanentError
	return errors.As(err, &target)
}

const (
	pingRetryInitialDelay = 50 * time.Millisecond
	pingRetryMaxDelay     = 100 * time.Millisecond
	pingRetryMaxAttempts  = 3
)

func retryPing(ctx context.Context, logger *slog.Logger, baseURL string, fn func(context.Context) (bool, error)) bool {
	delay := pingRetryInitialDelay

	for attempt := 1; attempt <= pingRetryMaxAttempts; attempt++ {
		ok, err := fn(ctx)
		if err == nil {
			return ok
		}

		if shouldStopRetryPing(err, attempt) {
			return false
		}

		logPingRetry(logger, baseURL, err, delay)

		if !waitPingRetryDelay(ctx, delay) {
			return false
		}

		delay = nextPingRetryDelay(delay)
	}

	return false
}

func shouldStopRetryPing(err error, attempt int) bool {
	return isPermanentError(err) || attempt == pingRetryMaxAttempts
}

func logPingRetry(logger *slog.Logger, baseURL string, err error, delay time.Duration) {
	if logger == nil {
		return
	}

	logger.Warn("iris_ready_ping_retry",
		slog.Any("error", err),
		slog.Duration("backoff", delay),
		slog.String("base_url", baseURL),
	)
}

func waitPingRetryDelay(ctx context.Context, delay time.Duration) bool {
	timer := time.NewTimer(delay)

	defer func() {
		if !timer.Stop() {
			select {
			case <-timer.C:
			default:
			}
		}
	}()

	select {
	case <-ctx.Done():
		return false
	case <-timer.C:
		return true
	}
}

func nextPingRetryDelay(delay time.Duration) time.Duration {
	if delay >= pingRetryMaxDelay {
		return pingRetryMaxDelay
	}

	delay *= 2
	if delay > pingRetryMaxDelay {
		return pingRetryMaxDelay
	}

	return delay
}

func (c *Client) postJSON(ctx context.Context, path string, body any) error {
	var buf bytes.Buffer
	if err := jsonx.NewEncoder(&buf).Encode(body); err != nil {
		return fmt.Errorf("encode iris request: %w", err)
	}

	req, err := c.newRequest(ctx, http.MethodPost, path, &buf)
	if err != nil {
		return fmt.Errorf("build iris %s request: %w", path, err)
	}

	req.Header.Set("Content-Type", "application/json")

	//nolint:bodyclose // The response body is closed explicitly after decode/status handling.
	resp, err := c.client.Do(req)
	if err != nil {
		return fmt.Errorf("call iris %s: %w", path, err)
	}

	if resp.StatusCode >= 400 {
		payload, readErr := io.ReadAll(io.LimitReader(resp.Body, 8<<10))
		if closeErr := closeResponseBody(resp.Body, "close iris response body"); closeErr != nil {
			return fmt.Errorf("close iris %s error response body: %w", path, closeErr)
		}

		if readErr != nil {
			return fmt.Errorf("read iris %s error response: %w", path, readErr)
		}

		return fmt.Errorf("iris %s returned %d: %s", path, resp.StatusCode, strings.TrimSpace(string(payload)))
	}

	if closeErr := closeResponseBody(resp.Body, "close iris response body"); closeErr != nil {
		return fmt.Errorf("close iris %s response body: %w", path, closeErr)
	}

	return nil
}

func closeResponseBody(body io.Closer, action string) error {
	if err := body.Close(); err != nil {
		return fmt.Errorf("%s: %w", action, err)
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

func normalizeReplyThreadScope(scope *int) *int {
	if scope == nil || *scope <= 0 {
		return nil
	}

	value := *scope

	return &value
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
