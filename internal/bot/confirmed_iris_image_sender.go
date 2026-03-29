package bot

import (
	"bytes"
	"context"
	"crypto/hmac"
	"crypto/rand"
	"crypto/sha256"
	"encoding/hex"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"net/http"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/iris"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

const (
	defaultImageReplyPollInterval = 300 * time.Millisecond
	defaultImageReplyPollTimeout  = 12 * time.Second
	defaultImageReplyRetryMax     = 3
)

type ConfirmedIrisImageReplySender struct {
	baseURL      string
	botToken     string
	hmacSecret   string
	httpClient   *http.Client
	logger       *slog.Logger
	pollInterval time.Duration
	pollTimeout  time.Duration
	retryMax     int
}

func NewConfirmedIrisImageReplySender(baseURL, botToken, hmacSecret string, httpClient *http.Client, logger *slog.Logger) *ConfirmedIrisImageReplySender {
	if logger == nil {
		logger = slog.Default()
	}

	if httpClient == nil {
		httpClient = http.DefaultClient
	}

	hmacSecret = strings.TrimSpace(hmacSecret)
	botToken = strings.TrimSpace(botToken)

	if hmacSecret == "" {
		hmacSecret = botToken
	}

	return &ConfirmedIrisImageReplySender{
		baseURL:      strings.TrimRight(strings.TrimSpace(baseURL), "/"),
		botToken:     botToken,
		hmacSecret:   hmacSecret,
		httpClient:   httpClient,
		logger:       logger,
		pollInterval: defaultImageReplyPollInterval,
		pollTimeout:  defaultImageReplyPollTimeout,
		retryMax:     defaultImageReplyRetryMax,
	}
}

func (s *ConfirmedIrisImageReplySender) SendImageReply(ctx context.Context, command ImageReplyCommand) error {
	if s == nil {
		return nil
	}

	if s.baseURL == "" {
		return errors.New("confirmed iris image sender base URL is empty")
	}

	reqBody := iris.ReplyRequest{
		Type:        "image",
		Room:        command.RoomID,
		Data:        command.ImageBase64,
		ThreadID:    normalizeReplyThreadID(command.ThreadID),
		ThreadScope: normalizeReplyThreadScope(command.ThreadScope),
	}

	accepted, acceptedOK, err := s.postReplyImage(ctx, reqBody)
	if err != nil {
		return fmt.Errorf("post confirmed iris image reply: %w", err)
	}

	if !acceptedOK {
		return nil
	}

	normalizeReplyAcceptedResponse(&accepted)

	if !accepted.Success {
		return fmt.Errorf("send iris image reply not accepted: delivery=%s request_id=%s", accepted.Delivery, accepted.RequestID)
	}

	if !shouldPollReplyStatus(accepted.Delivery) {
		return nil
	}

	requestID := strings.TrimSpace(accepted.RequestID)
	if requestID == "" {
		s.logger.Warn("draw_image_status_unavailable", slog.String("reason", "missing_request_id"))

		return nil
	}

	if err := s.waitForDelivery(ctx, requestID); err != nil {
		return fmt.Errorf("confirm iris image delivery: %w", err)
	}

	return nil
}

//nolint:gocritic // Mixed value+status returns keep the caller explicit without extra wrapper types.
func (s *ConfirmedIrisImageReplySender) postReplyImage(ctx context.Context, body iris.ReplyRequest) (iris.ReplyAcceptedResponse, bool, error) {
	backoff := 50 * time.Millisecond

	maxAttempts := s.retryMax
	if maxAttempts <= 0 {
		maxAttempts = 1
	}

	for attempt := 1; attempt <= maxAttempts; attempt++ {
		replyAccepted, replyOK, retry, err := s.doPostReplyImageOnce(ctx, body)
		if err == nil {
			return replyAccepted, replyOK, nil
		}

		if !retry || attempt == maxAttempts {
			return replyAccepted, replyOK, fmt.Errorf("post iris image reply: %w", err)
		}

		timer := time.NewTimer(backoff)
		select {
		case <-ctx.Done():
			timer.Stop()
			return replyAccepted, replyOK, fmt.Errorf("post iris image reply: %w", ctx.Err())
		case <-timer.C:
		}

		backoff = min(backoff*2, time.Second)
	}

	return iris.ReplyAcceptedResponse{}, false, errors.New("post iris image reply: retries exhausted")
}

//nolint:gocritic // Mixed value+status returns keep the caller explicit without extra wrapper types.
func (s *ConfirmedIrisImageReplySender) doPostReplyImageOnce(ctx context.Context, body iris.ReplyRequest) (iris.ReplyAcceptedResponse, bool, bool, error) {
	accepted := iris.ReplyAcceptedResponse{}

	payload, err := jsonx.Marshal(body)
	if err != nil {
		return accepted, false, false, fmt.Errorf("encode iris image reply: %w", err)
	}

	req, err := s.newSignedRequest(ctx, http.MethodPost, iris.PathReplyImage, payload)
	if err != nil {
		return accepted, false, false, fmt.Errorf("build iris image reply request: %w", err)
	}

	req.Header.Set("Content-Type", "application/json")

	resp, err := s.httpClient.Do(req)
	if err != nil {
		return accepted, false, false, fmt.Errorf("post iris image reply: %w", err)
	}

	defer func() {
		if closeErr := resp.Body.Close(); closeErr != nil && err == nil {
			err = fmt.Errorf("close iris image reply response: %w", closeErr)
		}
	}()

	if resp.StatusCode == http.StatusTooManyRequests {
		return accepted, false, true, fmt.Errorf("post iris image reply: iris %s returned %d: %s", iris.PathReplyImage, resp.StatusCode, readResponseBody(resp.Body))
	}

	if resp.StatusCode >= http.StatusBadRequest {
		return accepted, false, false, fmt.Errorf("post iris image reply: iris %s returned %d: %s", iris.PathReplyImage, resp.StatusCode, readResponseBody(resp.Body))
	}

	bodyBytes, err := io.ReadAll(resp.Body)
	if err != nil {
		return accepted, false, false, fmt.Errorf("read iris image reply response: %w", err)
	}

	if len(bytes.TrimSpace(bodyBytes)) == 0 {
		return accepted, false, false, nil
	}

	if err := jsonx.Unmarshal(bodyBytes, &accepted); err != nil {
		return accepted, false, false, fmt.Errorf("decode iris image reply response: %w", err)
	}

	return accepted, true, false, nil
}

func (s *ConfirmedIrisImageReplySender) waitForDelivery(ctx context.Context, requestID string) error {
	pollCtx, cancel := withOptionalTimeout(ctx, s.pollTimeout)
	defer cancel()

	ticker := time.NewTicker(s.pollInterval)
	defer ticker.Stop()

	for {
		status, statusOK, err := s.getReplyStatus(pollCtx, requestID)
		if err != nil {
			return fmt.Errorf("get iris reply status: %w", err)
		}

		if !statusOK {
			return fmt.Errorf("get iris reply status: empty response for %s", requestID)
		}

		if isDeliveredReplyState(status.State) {
			return nil
		}

		if !isPendingReplyState(status.State) {
			return fmt.Errorf("iris image delivery failed: state=%s detail=%s", strings.TrimSpace(status.State), replyStatusDetail(&status))
		}

		select {
		case <-pollCtx.Done():
			return fmt.Errorf("wait for iris image delivery: %w", pollCtx.Err())
		case <-ticker.C:
		}
	}
}

//nolint:gocritic // Mixed value+status returns keep the caller explicit without extra wrapper types.
func (s *ConfirmedIrisImageReplySender) getReplyStatus(ctx context.Context, requestID string) (iris.ReplyStatusSnapshot, bool, error) {
	status := iris.ReplyStatusSnapshot{}

	req, err := s.newSignedRequest(ctx, http.MethodGet, iris.PathReplyStatus+"/"+requestID, nil)
	if err != nil {
		return status, false, fmt.Errorf("build iris reply status request: %w", err)
	}

	resp, err := s.httpClient.Do(req)
	if err != nil {
		return status, false, fmt.Errorf("get iris reply status: %w", err)
	}

	defer func() {
		if closeErr := resp.Body.Close(); closeErr != nil && err == nil {
			err = fmt.Errorf("close iris reply status response: %w", closeErr)
		}
	}()

	if resp.StatusCode >= http.StatusBadRequest {
		return status, false, fmt.Errorf("get iris reply status: iris %s returned %d: %s", iris.PathReplyStatus, resp.StatusCode, readResponseBody(resp.Body))
	}

	bodyBytes, err := io.ReadAll(resp.Body)
	if err != nil {
		return status, false, fmt.Errorf("read iris reply status response: %w", err)
	}

	if len(bytes.TrimSpace(bodyBytes)) == 0 {
		return status, false, nil
	}

	if err := jsonx.Unmarshal(bodyBytes, &status); err != nil {
		return status, false, fmt.Errorf("decode iris reply status response: %w", err)
	}

	return status, true, nil
}

func (s *ConfirmedIrisImageReplySender) newSignedRequest(ctx context.Context, method, path string, bodyBytes []byte) (*http.Request, error) {
	var body io.Reader

	if bodyBytes != nil {
		body = bytes.NewReader(bodyBytes)
	}

	req, err := http.NewRequestWithContext(ctx, method, s.baseURL+path, body)
	if err != nil {
		return nil, fmt.Errorf("build iris request: %w", err)
	}

	if secret := s.signingSecret(); secret != "" {
		timestamp := fmt.Sprintf("%d", time.Now().UnixMilli())
		nonce := generateIrisNonce()

		req.Header.Set(iris.HeaderIrisTimestamp, timestamp)
		req.Header.Set(iris.HeaderIrisNonce, nonce)
		req.Header.Set(iris.HeaderIrisSignature, signIrisRequest(secret, method, path, timestamp, nonce, string(bodyBytes)))
	}

	return req, nil
}

func (s *ConfirmedIrisImageReplySender) signingSecret() string {
	return strings.TrimSpace(s.hmacSecret)
}

func withOptionalTimeout(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	if timeout <= 0 {
		return context.WithCancel(ctx)
	}

	if deadline, ok := ctx.Deadline(); ok && time.Until(deadline) <= timeout {
		return context.WithCancel(ctx)
	}

	return context.WithTimeout(ctx, timeout)
}

func isDeliveredReplyState(state string) bool {
	switch strings.ToLower(strings.TrimSpace(state)) {
	case "delivered", "sent", "success", "succeeded", "completed":
		return true
	default:
		return false
	}
}

func isPendingReplyState(state string) bool {
	switch strings.ToLower(strings.TrimSpace(state)) {
	case "", "pending", "accepted", "queued", "processing", "dispatching", "inflight", "sending":
		return true
	default:
		return false
	}
}

func replyStatusDetail(status *iris.ReplyStatusSnapshot) string {
	if status == nil || status.Detail == nil {
		return ""
	}

	return strings.TrimSpace(*status.Detail)
}

func readResponseBody(body io.Reader) string {
	payload, err := io.ReadAll(io.LimitReader(body, 8<<10))
	if err != nil {
		return ""
	}

	return strings.TrimSpace(string(payload))
}

func shouldPollReplyStatus(delivery string) bool {
	switch strings.ToLower(strings.TrimSpace(delivery)) {
	case "async", "queued", "pending", "accepted":
		return true
	default:
		return false
	}
}

func normalizeReplyAcceptedResponse(accepted *iris.ReplyAcceptedResponse) {
	if accepted == nil {
		return
	}

	requestID := strings.TrimSpace(accepted.RequestID)
	if requestID == "" {
		return
	}

	if strings.TrimSpace(accepted.Delivery) == "" {
		accepted.Delivery = "queued"
	}

	if !accepted.Success {
		accepted.Success = true
	}
}

func signIrisRequest(secret, method, path, timestamp, nonce, body string) string {
	bodyHash := sha256.Sum256([]byte(body))
	canonical := strings.Join([]string{
		strings.ToUpper(method),
		path,
		timestamp,
		nonce,
		hex.EncodeToString(bodyHash[:]),
	}, "\n")

	mac := hmac.New(sha256.New, []byte(secret))
	mac.Write([]byte(canonical))

	return hex.EncodeToString(mac.Sum(nil))
}

func generateIrisNonce() string {
	buf := make([]byte, 16)

	_, _ = rand.Read(buf)

	return hex.EncodeToString(buf)
}

func normalizeReplyThreadID(threadID string) *string {
	trimmed := strings.TrimSpace(threadID)
	if trimmed == "" {
		return nil
	}

	return &trimmed
}

func normalizeReplyThreadScope(threadScope int) *int {
	if threadScope <= 0 {
		return nil
	}

	return &threadScope
}
