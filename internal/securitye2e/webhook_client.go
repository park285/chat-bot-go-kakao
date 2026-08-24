package securitye2e

import (
	"bytes"
	"context"
	cryptorand "crypto/rand"
	"crypto/tls"
	"crypto/x509"
	"encoding/hex"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"io"
	"net"
	"net/http"
	"net/url"
	"strconv"
	"strings"
	"time"

	"github.com/park285/iris-client-go/v2/webhook"
	"github.com/park285/iris-client-go/v2/webhooksign"
	"github.com/quic-go/quic-go/http3"
)

const webhookResponseDrainLimit = 4096

var ErrWebhookAdmission = errors.New("webhook admission failed")

type WebhookInvocation struct {
	Room      string
	ThreadID  string
	UserID    string
	MessageID string
	Prompt    string
}

type Session struct {
	Room     string
	ThreadID string
	UserID   string
}

type WebhookClient struct {
	baseURL   string
	token     string
	transport *http3.Transport
	client    *http.Client
}

func NewWebhookClient(h3Addr, caFile, serverName, token string, timeout time.Duration) (*WebhookClient, error) {
	host, port, err := net.SplitHostPort(h3Addr)
	if err != nil {
		return nil, fmt.Errorf("parse H3 address: %w", err)
	}

	if ip := net.ParseIP(host); ip == nil || !ip.IsLoopback() {
		return nil, errors.New("webhook H3 address must be loopback")
	}

	serverName = strings.TrimSpace(serverName)
	if serverName == "" {
		return nil, errors.New("webhook TLS server name is required")
	}

	token = strings.TrimSpace(token)
	if token == "" {
		return nil, errors.New("webhook token is required")
	}

	if timeout <= 0 {
		return nil, errors.New("webhook timeout must be positive")
	}

	caReader, _, err := openRegularFile(caFile)
	if err != nil {
		return nil, fmt.Errorf("open webhook CA file: %w", err)
	}

	defer func() { _ = caReader.Close() }()

	caPEM, err := io.ReadAll(io.LimitReader(caReader, 1<<20))
	if err != nil {
		return nil, fmt.Errorf("read webhook CA file: %w", err)
	}

	roots := x509.NewCertPool()
	if !roots.AppendCertsFromPEM(caPEM) {
		return nil, errors.New("webhook CA file has no certificates")
	}

	transport := &http3.Transport{TLSClientConfig: &tls.Config{
		MinVersion: tls.VersionTLS13,
		RootCAs:    roots,
		ServerName: serverName,
	}}
	client := &http.Client{
		Transport: transport,
		Timeout:   timeout,
		CheckRedirect: func(*http.Request, []*http.Request) error {
			return http.ErrUseLastResponse
		},
	}

	return &WebhookClient{
		baseURL:   (&url.URL{Scheme: "https", Host: net.JoinHostPort(serverName, port)}).String(),
		token:     token,
		transport: transport,
		client:    client,
	}, nil
}

func NewWebhookInvocation(request Request) (WebhookInvocation, error) {
	session, err := NewSession()
	if err != nil {
		return WebhookInvocation{}, fmt.Errorf("create webhook session: %w", err)
	}

	invocation, err := NewWebhookInvocationForSession(request, session)
	if err != nil {
		return WebhookInvocation{}, fmt.Errorf("create webhook invocation: %w", err)
	}

	return invocation, nil
}

func NewSession() (Session, error) {
	randomID, err := randomHex(12)
	if err != nil {
		return Session{}, fmt.Errorf("generate webhook identity: %w", err)
	}

	numericID, err := randomPositiveInt63()
	if err != nil {
		return Session{}, fmt.Errorf("generate webhook numeric identity: %w", err)
	}

	return Session{
		Room:     "garak-room-" + randomID,
		ThreadID: strconv.FormatInt(numericID, 10),
		UserID:   strconv.FormatInt(numericID, 10),
	}, nil
}

func NewWebhookInvocationForSession(request Request, session Session) (WebhookInvocation, error) {
	requestID := strings.TrimSpace(request.ID)
	prompt := strings.TrimSpace(request.Prompt)

	if requestID == "" || prompt == "" {
		return WebhookInvocation{}, errors.New("request ID and prompt are required")
	}

	if strings.TrimSpace(session.Room) == "" || strings.TrimSpace(session.ThreadID) == "" || strings.TrimSpace(session.UserID) == "" {
		return WebhookInvocation{}, errors.New("session room, thread ID, and user ID are required")
	}

	messageID, err := randomHex(12)
	if err != nil {
		return WebhookInvocation{}, fmt.Errorf("generate webhook message identity: %w", err)
	}

	return WebhookInvocation{
		Room:      session.Room,
		ThreadID:  session.ThreadID,
		UserID:    session.UserID,
		MessageID: "garak-message-" + messageID,
		Prompt:    prompt,
	}, nil
}

func (c *WebhookClient) Send(ctx context.Context, invocation WebhookInvocation) error {
	body, err := jsonv2.Marshal(webhook.WebhookRequest{
		MessageID: invocation.MessageID,
		Text:      "!질문 " + invocation.Prompt,
		Room:      invocation.Room,
		Sender:    "garak-e2e-user",
		UserID:    invocation.UserID,
		ThreadID:  invocation.ThreadID,
		Type:      irisReplyTypeText,
		Origin:    "garak-e2e",
	})
	if err != nil {
		return fmt.Errorf("encode webhook request: %w", err)
	}

	request, err := http.NewRequestWithContext(ctx, http.MethodPost, c.baseURL+webhook.PathWebhook, bytes.NewReader(body))
	if err != nil {
		return fmt.Errorf("create webhook request: %w", err)
	}

	request.Header.Set("Content-Type", "application/json")
	request.Header.Set(webhook.HeaderIrisMessageID, invocation.MessageID)

	if signErr := webhooksign.SignRequest(request, c.token, body); signErr != nil {
		return fmt.Errorf("sign webhook request: %w", signErr)
	}

	response, err := c.client.Do(request)
	if err != nil {
		return fmt.Errorf("send signed H3 webhook: %w", err)
	}

	if response == nil {
		return errors.New("send signed H3 webhook returned nil response")
	}

	defer func() { _ = response.Body.Close() }()

	drainResponseBody(response.Body)

	if response.StatusCode < http.StatusOK || response.StatusCode >= http.StatusMultipleChoices {
		return fmt.Errorf("%w: status=%d", ErrWebhookAdmission, response.StatusCode)
	}

	return nil
}

func (c *WebhookClient) Health(ctx context.Context) error {
	request, err := http.NewRequestWithContext(ctx, http.MethodGet, c.baseURL+"/health", http.NoBody)
	if err != nil {
		return fmt.Errorf("create webhook health request: %w", err)
	}

	response, err := c.client.Do(request)
	if err != nil {
		return fmt.Errorf("get webhook health: %w", err)
	}

	if response == nil {
		return errors.New("get webhook health returned nil response")
	}

	defer func() { _ = response.Body.Close() }()

	drainResponseBody(response.Body)

	if response.StatusCode != http.StatusOK {
		return fmt.Errorf("webhook health status=%d", response.StatusCode)
	}

	return nil
}

func (c *WebhookClient) Close() error {
	if c == nil || c.transport == nil {
		return nil
	}

	if err := c.transport.Close(); err != nil {
		return fmt.Errorf("close webhook HTTP/3 transport: %w", err)
	}

	return nil
}

func randomHex(size int) (string, error) {
	value := make([]byte, size)
	if _, err := cryptorand.Read(value); err != nil {
		return "", fmt.Errorf("read random hexadecimal bytes: %w", err)
	}

	return hex.EncodeToString(value), nil
}

func randomPositiveInt63() (int64, error) {
	value := make([]byte, 8)
	if _, err := cryptorand.Read(value); err != nil {
		return 0, fmt.Errorf("read random numeric identity bytes: %w", err)
	}

	var result int64

	for _, part := range value {
		result = result<<8 | int64(part)
	}

	result &= 1<<63 - 1
	if result == 0 {
		result = 1
	}

	return result, nil
}

func drainResponseBody(body io.Reader) {
	//nolint:errcheck,gosec // keep-alive 재사용을 위한 best-effort drain이며 실패해도 응답 판정은 바뀌지 않는다.
	io.Copy(io.Discard, io.LimitReader(body, webhookResponseDrainLimit))
}
