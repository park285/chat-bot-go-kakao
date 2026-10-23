package openaicompat

import (
	"bytes"
	"context"
	"errors"
	"fmt"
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

// 생성 요청 재전송 계약: 공급자가 생성을 시작하지 않았다고 확정할 수 있는 실패만 응답 본문 수신 전에 다시 보낸다.
//   - dial 단계 실패: 요청 바이트를 보내기 전이다.
//   - 공급자가 보낸 408·409·429·5xx 응답: 기존 SDK 재시도와 같은 상태 집합이다.
//
// 헤더 대기 timeout·전송 뒤 연결 끊김은 공급자가 이미 생성을 시작했을 수 있는 결과 불명이라 재전송하지 않는다.
// SDK의 자체 재시도는 그런 실패도 다시 보내므로 client 단위로 끈다.
const (
	maxCompletionRetries      = 2
	completionRetryBaseDelay  = 500 * time.Millisecond
	maxCompletionRetryAfter   = 60 * time.Second
	maxProviderErrorBodyBytes = 64 << 10
)

// awaitCompletionRetry는 재전송할 수 있으면 대기 후 nil을, 아니면 반환할 최종 오류를 돌려준다.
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
				// 공급자가 요구한 대기가 상한을 넘으면 기다리지 않고 원래 실패를 반환한다.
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

// boundProviderErrorBody는 SDK가 오류 응답에서 정제할 code/type/param만 읽도록 본문 크기를 제한한다.
// 한도를 넘는 본문은 버려 상태 코드만 남긴다.
func boundProviderErrorBody(req *http.Request, next option.MiddlewareNext) (*http.Response, error) {
	resp, err := next(req)
	if err != nil {
		return nil, err
	}

	if resp == nil || resp.StatusCode < http.StatusBadRequest || resp.Body == nil {
		return resp, nil
	}

	defer func() { _ = resp.Body.Close() }()

	body, readErr := io.ReadAll(io.LimitReader(resp.Body, maxProviderErrorBodyBytes+1))
	if readErr != nil {
		return nil, fmt.Errorf("read provider error body: %w", readErr)
	}

	if len(body) > maxProviderErrorBodyBytes {
		body = nil
	}

	bounded := *resp

	bounded.Body = io.NopCloser(bytes.NewReader(body))

	return &bounded, nil
}
