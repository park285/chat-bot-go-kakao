package openaicompat

import (
	"bytes"
	"context"
	"errors"
	"io"
	"log/slog"
	"net"
	"net/http"
	"strconv"
	"strings"
	"time"

	"github.com/openai/openai-go/v3"
	"github.com/openai/openai-go/v3/option"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

const (
	maxCompletionRetries      = 2
	completionRetryBaseDelay  = 500 * time.Millisecond
	maxCompletionRetryAfter   = 60 * time.Second
	maxProviderErrorBodyBytes = 64 << 10
)

func (c *Client) awaitCompletionRetry(ctx context.Context, req *ai.CompletionRequest, retry int, err error) error {
	if (req != nil && req.DisableRetries) || retry >= maxCompletionRetries {
		return err
	}

	delay, ok := completionRetryDelay(err, retry)
	if !ok {
		return err
	}

	if c.logger != nil {
		c.logger.Warn("openaicompat_completion_retry",
			slog.Int("retry", retry+1),
			slog.Int("http_status", providerErrorStatus(err)),
			slog.Duration("delay", delay))
	}

	timer := time.NewTimer(delay)
	defer timer.Stop()

	select {
	case <-ctx.Done():
		return errors.Join(err, ctx.Err())
	case <-timer.C:
		return nil
	}
}

func completionRetryDelay(err error, retry int) (time.Duration, bool) {
	backoff := completionRetryBaseDelay << retry

	if apiErr, ok := errors.AsType[*openai.Error](err); ok && apiErr != nil {
		switch status := apiErr.StatusCode; {
		case status == http.StatusRequestTimeout, status == http.StatusConflict, status == http.StatusTooManyRequests, status >= http.StatusInternalServerError:
		default:
			return 0, false
		}

		if apiErr.Response != nil {
			if delay, ok := retryAfter(apiErr.Response.Header); ok {
				return delay, delay <= maxCompletionRetryAfter
			}
		}

		return backoff, true
	}

	if opErr, ok := errors.AsType[*net.OpError](err); ok && opErr.Op == "dial" {
		return backoff, true
	}

	return 0, false
}

func retryAfter(header http.Header) (time.Duration, bool) {
	if raw := strings.TrimSpace(header.Get("Retry-After-Ms")); raw != "" {
		if ms, err := strconv.ParseFloat(raw, 64); err == nil && ms >= 0 {
			return time.Duration(ms * float64(time.Millisecond)), true
		}
	}

	raw := strings.TrimSpace(header.Get("Retry-After"))
	if raw == "" {
		return 0, false
	}

	if seconds, err := strconv.Atoi(raw); err == nil && seconds >= 0 {
		return time.Duration(seconds) * time.Second, true
	}

	if at, err := http.ParseTime(raw); err == nil {
		return max(time.Until(at), 0), true
	}

	return 0, false
}

func providerErrorStatus(err error) int {
	if apiErr, ok := errors.AsType[*openai.Error](err); ok && apiErr != nil {
		return apiErr.StatusCode
	}

	return 0
}

func boundProviderErrorBody(req *http.Request, next option.MiddlewareNext) (*http.Response, error) {
	resp, err := next(req)
	if err != nil {
		return nil, err
	}

	if resp == nil || resp.StatusCode < http.StatusBadRequest || resp.Body == nil {
		return resp, nil
	}

	defer func() { _ = resp.Body.Close() }()

	body, readErr := readBoundedErrorBody(resp.Body)
	if readErr != nil {
		return nil, readErr
	}

	bounded := *resp

	bounded.Body = io.NopCloser(bytes.NewReader(body))

	return &bounded, nil
}
