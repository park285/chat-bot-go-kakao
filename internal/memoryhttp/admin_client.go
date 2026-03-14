package memoryhttp

import (
	"bytes"
	"context"
	"fmt"
	"net/http"
	"net/url"
	"strconv"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

type AdminMemoryListResponse struct {
	ScopeKey string            `json:"scopeKey"`
	Items    []AdminMemoryItem `json:"items"`
}

type AdminMemoryItem struct {
	ID          string    `json:"id"`
	ScopeKey    string    `json:"scopeKey"`
	RoomID      string    `json:"roomId"`
	UserID      string    `json:"userId"`
	ThreadID    string    `json:"threadId"`
	Title       string    `json:"title"`
	Summary     string    `json:"summary"`
	BodyPreview string    `json:"bodyPreview"`
	BodyLength  int       `json:"bodyLength"`
	Tags        []string  `json:"tags"`
	Importance  float64   `json:"importance"`
	SourceKind  string    `json:"sourceKind"`
	CreatedAt   time.Time `json:"createdAt"`
	UpdatedAt   time.Time `json:"updatedAt"`
}

type AdminMemoryMigrationResponse struct {
	Status    string `json:"status"`
	FromScope string `json:"fromScope"`
	ToScope   string `json:"toScope"`
	Processed int    `json:"processed"`
	Deleted   int64  `json:"deleted"`
}

type AdminDLQItem struct {
	ID            string `json:"id"`
	RoomID        string `json:"roomId"`
	UserID        string `json:"userId"`
	ThreadID      string `json:"threadId"`
	PromptPreview string `json:"promptPreview"`
	PromptLength  int    `json:"promptLength"`
	AnswerPreview string `json:"answerPreview"`
	AnswerLength  int    `json:"answerLength"`
	Attempts      int    `json:"attempts"`
	LastError     string `json:"lastError"`
	FailedAt      string `json:"failedAt"`
}

type adminMemoriesEnvelope struct {
	Status   string            `json:"status"`
	ScopeKey string            `json:"scopeKey"`
	Items    []AdminMemoryItem `json:"items"`
}

type adminDLQEnvelope struct {
	Status string         `json:"status"`
	Items  []AdminDLQItem `json:"items"`
}

type adminStatusEnvelope struct {
	Status string `json:"status"`
	Error  string `json:"error"`
}

func (c *Client) ListAdminMemories(ctx context.Context, adminToken, adminUserID, roomID, userID string, limit int) (AdminMemoryListResponse, error) {
	query := make(url.Values)
	if strings.TrimSpace(roomID) != "" {
		query.Set("roomId", strings.TrimSpace(roomID))
	}
	if strings.TrimSpace(userID) != "" {
		query.Set("userId", strings.TrimSpace(userID))
	}
	if limit > 0 {
		query.Set("limit", strconv.Itoa(limit))
	}

	var out adminMemoriesEnvelope
	if err := c.doAdminJSON(ctx, http.MethodGet, "/admin/memories", query, nil, adminToken, adminUserID, &out); err != nil {
		return AdminMemoryListResponse{}, err
	}
	return AdminMemoryListResponse{ScopeKey: out.ScopeKey, Items: out.Items}, nil
}

func (c *Client) DeleteAdminMemory(ctx context.Context, adminToken, adminUserID, id string) error {
	query := make(url.Values)
	query.Set("id", strings.TrimSpace(id))
	return c.doAdminJSON(ctx, http.MethodDelete, "/admin/memories", query, nil, adminToken, adminUserID, nil)
}

func (c *Client) MigrateAdminMemoryScope(ctx context.Context, adminToken, adminUserID, roomID, userID string) (AdminMemoryMigrationResponse, error) {
	body := map[string]string{
		"roomId": strings.TrimSpace(roomID),
		"userId": strings.TrimSpace(userID),
	}
	var out AdminMemoryMigrationResponse
	if err := c.doAdminJSON(ctx, http.MethodPost, "/admin/memories/migrate-scope", nil, body, adminToken, adminUserID, &out); err != nil {
		return AdminMemoryMigrationResponse{}, err
	}
	return out, nil
}

func (c *Client) ListAdminCaptureDLQ(ctx context.Context, adminToken, adminUserID string, limit int) ([]AdminDLQItem, error) {
	query := make(url.Values)
	if limit > 0 {
		query.Set("limit", strconv.Itoa(limit))
	}
	var out adminDLQEnvelope
	if err := c.doAdminJSON(ctx, http.MethodGet, "/admin/capture-dlq", query, nil, adminToken, adminUserID, &out); err != nil {
		return nil, err
	}
	return out.Items, nil
}

func (c *Client) RequeueAdminCaptureDLQ(ctx context.Context, adminToken, adminUserID, id string) error {
	body := map[string]string{"id": strings.TrimSpace(id)}
	return c.doAdminJSON(ctx, http.MethodPost, "/admin/capture-dlq/requeue", nil, body, adminToken, adminUserID, nil)
}

func (c *Client) doAdminJSON(ctx context.Context, method, path string, query url.Values, body any, adminToken, adminUserID string, out any) error {
	if strings.TrimSpace(c.baseURL) == "" {
		return fmt.Errorf("memory service base url is empty")
	}
	endpoint, err := url.JoinPath(c.baseURL, path)
	if err != nil {
		return fmt.Errorf("join memory admin url: %w", err)
	}
	if len(query) > 0 {
		endpoint += "?" + query.Encode()
	}

	var reqBody *bytes.Reader
	if body != nil {
		raw, marshalErr := jsonx.Marshal(body)
		if marshalErr != nil {
			return fmt.Errorf("marshal memory admin request: %w", marshalErr)
		}
		reqBody = bytes.NewReader(raw)
	} else {
		reqBody = bytes.NewReader(nil)
	}

	req, err := http.NewRequestWithContext(ctx, method, endpoint, reqBody)
	if err != nil {
		return fmt.Errorf("build memory admin request: %w", err)
	}
	if body != nil {
		req.Header.Set("Content-Type", "application/json")
	}
	req.Header.Set(admin.HeaderAdminToken, strings.TrimSpace(adminToken))
	req.Header.Set(admin.HeaderAdminUserID, strings.TrimSpace(adminUserID))

	resp, err := c.httpClient.Do(req)
	if err != nil {
		return fmt.Errorf("request memory admin: %w", err)
	}
	defer func() { _ = resp.Body.Close() }()
	if resp.StatusCode >= 400 {
		var failed adminStatusEnvelope
		if err := jsonx.NewDecoder(resp.Body).Decode(&failed); err == nil && strings.TrimSpace(failed.Error) != "" {
			return fmt.Errorf("memory admin returned %s: %s", resp.Status, failed.Error)
		}
		return fmt.Errorf("memory admin returned %s", resp.Status)
	}
	if out == nil {
		return nil
	}
	if err := jsonx.NewDecoder(resp.Body).Decode(out); err != nil {
		return fmt.Errorf("decode memory admin response: %w", err)
	}
	return nil
}
