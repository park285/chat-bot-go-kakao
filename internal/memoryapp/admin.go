package memoryapp

import (
	"log/slog"
	"net/http"
	"strconv"
	"strings"
	"time"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/memory"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryqueue"
)

type adminHandler struct {
	app      *App
	auth     *admin.Authorizer
	guard    promptGuard
	consumer *memoryqueue.Consumer
}

type promptGuard interface{ EnsureSafe(input string) error }

type memoryPreview struct {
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

type dlqPreview struct {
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
	FailedAt      string `json:"failedAt,omitempty"`
}

func newAdminHandler(app *App, guard promptGuard, consumer *memoryqueue.Consumer) http.Handler {
	if app.cfg == nil || !app.cfg.AdminEnabled {
		return http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) { w.WriteHeader(http.StatusNotFound) })
	}

	limiter := admin.NewRateLimiter(app.cfg.AdminRateLimit, app.cfg.AdminRateWindow)

	return &adminHandler{app: app, auth: admin.NewAuthorizer(app.cfg.AdminToken, app.cfg.AdminUserIDs, app.cfg.AdminUserRoles, limiter), guard: guard, consumer: consumer}
}

func (h *adminHandler) ServeHTTP(w http.ResponseWriter, r *http.Request) {
	var role admin.Role

	switch r.URL.Path {
	case "/admin/status", "/admin/audit", "/admin/memories":
		role = admin.RoleViewer
	case "/admin/memories/migrate-scope", "/admin/capture-dlq", "/admin/capture-dlq/requeue":
		role = admin.RoleOperator
	default:
		w.WriteHeader(http.StatusNotFound)
		return
	}

	_, status, ok := h.auth.Authorize(r, role)
	if !ok {
		w.WriteHeader(status)
		return
	}

	switch r.URL.Path {
	case "/admin/status":
		h.handleStatus(w, r)
	case "/admin/audit":
		h.handleAudit(w, r)
	case "/admin/memories":
		h.handleMemories(w, r)
	case "/admin/memories/migrate-scope":
		h.handleMigrate(w, r)
	case "/admin/capture-dlq":
		h.handleDLQ(w, r)
	case "/admin/capture-dlq/requeue":
		h.handleDLQRequeue(w, r)
	}
}

func (h *adminHandler) handleStatus(w http.ResponseWriter, r *http.Request) {
	dependencyStatus := h.app.cachedDependencyStatus(r.Context())
	status := admin.ReadyStatusText(dependencyStatus.problems)
	writeJSON(w, http.StatusOK, map[string]any{"status": status, "startedAt": h.app.startedAt.Format(time.RFC3339), "uptimeSeconds": int64(time.Since(h.app.startedAt).Seconds()), "dependencies": dependencyStatus.deps})
}

func (h *adminHandler) handleAudit(w http.ResponseWriter, r *http.Request) {
	page, err := h.app.audit.List(r.Context(), admin.AuditListOptions{Limit: 50})
	if err != nil {
		writeJSON(w, http.StatusInternalServerError, map[string]any{"status": "error", "error": "admin audit list failed"})
		return
	}

	writeJSON(w, http.StatusOK, map[string]any{"status": "ok", "items": page.Items, "hasMore": page.HasMore})
}

func (h *adminHandler) handleMemories(w http.ResponseWriter, r *http.Request) {
	switch r.Method {
	case http.MethodGet:
		roomID := strings.TrimSpace(r.URL.Query().Get("roomId"))

		userID := strings.TrimSpace(r.URL.Query().Get("userId"))
		if roomID == "" && userID == "" {
			writeJSON(w, http.StatusBadRequest, map[string]any{"status": "error", "error": "roomId or userId is required"})
			return
		}

		scopeKey := memory.LongTermScope(roomID, userID)

		result, err := h.app.store.ListByScope(r.Context(), scopeKey, memory.ListOptions{Limit: 50})
		if err != nil {
			writeJSON(w, http.StatusInternalServerError, map[string]any{"status": "error", "error": "admin memory list failed"})
			return
		}

		writeJSON(w, http.StatusOK, map[string]any{"status": "ok", "scopeKey": scopeKey, "items": sanitizeMemoryRecords(result.Records)})
	case http.MethodDelete:
		id := strings.TrimSpace(r.URL.Query().Get("id"))
		if id == "" {
			writeJSON(w, http.StatusBadRequest, map[string]any{"status": "error", "error": "id is required"})
			return
		}

		if err := h.app.store.DeleteByID(r.Context(), id); err != nil {
			writeJSON(w, http.StatusInternalServerError, map[string]any{"status": "error", "error": "admin memory delete failed"})
			return
		}

		writeJSON(w, http.StatusOK, map[string]any{"status": "ok", "id": id})

		if err := h.app.audit.Append(r.Context(), &admin.AuditEntry{Action: "memory_delete", MemoryID: id}); err != nil && h.app.logger != nil {
			h.app.logger.Warn("append memory admin audit entry failed", slog.Any("error", err), slog.String("action", "memory_delete"))
		}
	default:
		w.WriteHeader(http.StatusMethodNotAllowed)
	}
}

func (h *adminHandler) handleMigrate(w http.ResponseWriter, r *http.Request) {
	if r.Method != http.MethodPost {
		w.WriteHeader(http.StatusMethodNotAllowed)
		return
	}

	var req struct {
		RoomID string `json:"roomId"`
		UserID string `json:"userId"`
	}
	if !decodeAdminJSON(w, r, &req, "invalid memory scope migration request") {
		return
	}

	result, err := h.app.store.MigrateScope(r.Context(), memory.LegacyLongTermScope(req.RoomID, req.UserID), memory.LongTermScope(req.RoomID, req.UserID))
	if err != nil {
		writeJSON(w, http.StatusInternalServerError, map[string]any{"status": "error", "error": "admin memory scope migration failed"})
		return
	}

	writeJSON(w, http.StatusOK, map[string]any{"status": "ok", "result": result})

	if err := h.app.audit.Append(r.Context(), &admin.AuditEntry{Action: "memory_migrate_scope", RoomID: req.RoomID, UserID: req.UserID, FromScope: result.FromScope, ToScope: result.ToScope}); err != nil && h.app.logger != nil {
		h.app.logger.Warn("append memory admin audit entry failed", slog.Any("error", err), slog.String("action", "memory_migrate_scope"))
	}
}

func (h *adminHandler) handleDLQ(w http.ResponseWriter, r *http.Request) {
	if h.consumer == nil {
		writeJSON(w, http.StatusServiceUnavailable, map[string]any{"status": "error", "error": "admin capture dlq unavailable"})
		return
	}

	limit := 50

	if raw := strings.TrimSpace(r.URL.Query().Get("limit")); raw != "" {
		if parsed, err := strconv.Atoi(raw); err == nil && parsed > 0 {
			limit = parsed
		}
	}

	items, err := h.consumer.ListDLQ(r.Context(), limit)
	if err != nil {
		writeJSON(w, http.StatusInternalServerError, map[string]any{"status": "error", "error": "admin capture dlq list failed"})
		return
	}

	writeJSON(w, http.StatusOK, map[string]any{"status": "ok", "items": sanitizeDLQItems(items)})
}

func (h *adminHandler) handleDLQRequeue(w http.ResponseWriter, r *http.Request) {
	if h.consumer == nil {
		writeJSON(w, http.StatusServiceUnavailable, map[string]any{"status": "error", "error": "admin capture dlq unavailable"})
		return
	}

	if r.Method != http.MethodPost {
		w.WriteHeader(http.StatusMethodNotAllowed)
		return
	}

	var req struct {
		ID string `json:"id"`
	}
	if !decodeAdminJSON(w, r, &req, "id is required") {
		return
	}

	if strings.TrimSpace(req.ID) == "" {
		writeJSON(w, http.StatusBadRequest, map[string]any{"status": "error", "error": "id is required"})
		return
	}

	if err := h.consumer.RequeueDLQ(r.Context(), strings.TrimSpace(req.ID)); err != nil {
		writeJSON(w, http.StatusInternalServerError, map[string]any{"status": "error", "error": "admin capture dlq requeue failed"})
		return
	}

	writeJSON(w, http.StatusOK, map[string]any{"status": "ok", "id": strings.TrimSpace(req.ID)})

	if err := h.app.audit.Append(r.Context(), &admin.AuditEntry{Action: "memory_capture_dlq_requeue", MemoryID: strings.TrimSpace(req.ID)}); err != nil && h.app.logger != nil {
		h.app.logger.Warn("append memory admin audit entry failed", slog.Any("error", err), slog.String("action", "memory_capture_dlq_requeue"))
	}
}

func decodeAdminJSON(w http.ResponseWriter, r *http.Request, target any, invalidMessage string) bool {
	status, err := jsonx.DecodeAdminRequest(w, r, target)
	if err == nil {
		return true
	}

	switch status {
	case http.StatusRequestEntityTooLarge:
		writeJSON(w, status, map[string]any{"status": "error", "error": "request body too large"})
	case http.StatusUnsupportedMediaType:
		writeJSON(w, status, map[string]any{"status": "error", "error": "content type must be application/json"})
	default:
		writeJSON(w, http.StatusBadRequest, map[string]any{"status": "error", "error": invalidMessage})
	}

	return false
}

func sanitizeMemoryRecords(records []memory.Record) []memoryPreview {
	if len(records) == 0 {
		return nil
	}

	items := make([]memoryPreview, 0, len(records))
	for i := range records {
		record := &records[i]
		bodyPreview, _ := previewText(record.Body, 160)

		items = append(items, memoryPreview{ID: record.ID, ScopeKey: record.ScopeKey, RoomID: record.RoomID, UserID: record.UserID, ThreadID: record.ThreadID, Title: record.Title, Summary: record.Summary, BodyPreview: bodyPreview, BodyLength: utf8.RuneCountInString(record.Body), Tags: append([]string(nil), record.Tags...), Importance: record.Importance, SourceKind: record.SourceKind, CreatedAt: record.CreatedAt, UpdatedAt: record.UpdatedAt})
	}

	return items
}

func sanitizeDLQItems(items []memoryqueue.DLQItem) []dlqPreview {
	if len(items) == 0 {
		return nil
	}

	out := make([]dlqPreview, 0, len(items))
	for i := range items {
		item := &items[i]
		promptPreview, _ := previewText(item.Task.Prompt, 160)
		answerPreview, _ := previewText(item.Task.Answer, 160)

		out = append(out, dlqPreview{ID: item.ID, RoomID: item.Task.RoomID, UserID: item.Task.UserID, ThreadID: item.Task.ThreadID, PromptPreview: promptPreview, PromptLength: utf8.RuneCountInString(item.Task.Prompt), AnswerPreview: answerPreview, AnswerLength: utf8.RuneCountInString(item.Task.Answer), Attempts: item.Task.Attempts, LastError: strings.TrimSpace(item.Task.LastError), FailedAt: formatTime(item.Task.FailedAt)})
	}

	return out
}

func previewText(input string, maxRunes int) (string, bool) {
	input = strings.TrimSpace(input)

	if maxRunes <= 0 {
		return "", input != ""
	}

	if utf8.RuneCountInString(input) <= maxRunes {
		return input, false
	}

	runes := []rune(input)

	return strings.TrimSpace(string(runes[:maxRunes])), true
}

func formatTime(value time.Time) string {
	if value.IsZero() {
		return ""
	}

	return value.UTC().Format(time.RFC3339)
}
