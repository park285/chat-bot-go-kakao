package memoryapp

import (
	"context"
	"net/http"
	"strconv"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/memory"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryqueue"
	"github.com/kapu/chat-bot-go-kakao/internal/security"
)

type adminHandler struct {
	app      *App
	auth     *admin.Authorizer
	guard    promptGuard
	consumer *memoryqueue.Consumer
}

type promptGuard interface{ EnsureSafe(input string) error }

func newAdminHandler(app *App, guard promptGuard, consumer *memoryqueue.Consumer) http.Handler {
	if app.cfg == nil || !app.cfg.AdminEnabled {
		return http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) { w.WriteHeader(http.StatusNotFound) })
	}
	limiter := admin.NewRateLimiter(app.cfg.AdminRateLimit, app.cfg.AdminRateWindow)
	return &adminHandler{
		app:      app,
		auth:     admin.NewAuthorizer(app.cfg.AdminToken, app.cfg.AdminUserIDs, app.cfg.AdminUserRoles, limiter),
		guard:    guard,
		consumer: consumer,
	}
}

func (h *adminHandler) ServeHTTP(w http.ResponseWriter, r *http.Request) {
	role := admin.RoleViewer
	switch r.URL.Path {
	case "/admin/status", "/admin/audit", "/admin/memories", "/admin/capture-dlq":
		role = admin.RoleViewer
	case "/admin/memories/migrate-scope", "/admin/capture-dlq/requeue":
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
	deps, problems := h.app.cachedDependencyStatus(r.Context())
	status := "ready"
	if len(problems) > 0 {
		status = "degraded"
	}
	writeJSON(w, http.StatusOK, map[string]any{
		"status":        status,
		"startedAt":     h.app.startedAt.Format(time.RFC3339),
		"uptimeSeconds": int64(time.Since(h.app.startedAt).Seconds()),
		"dependencies":  deps,
	})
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
		items, err := h.app.store.ListByScope(r.Context(), scopeKey, 50)
		if err != nil {
			writeJSON(w, http.StatusInternalServerError, map[string]any{"status": "error", "error": "admin memory list failed"})
			return
		}
		writeJSON(w, http.StatusOK, map[string]any{"status": "ok", "scopeKey": scopeKey, "items": items})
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
		_ = h.app.audit.Append(r.Context(), admin.AuditEntry{Action: "memory_delete", MemoryID: id})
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
	if err := jsonx.NewDecoder(r.Body).Decode(&req); err != nil {
		writeJSON(w, http.StatusBadRequest, map[string]any{"status": "error", "error": "invalid memory scope migration request"})
		return
	}
	result, err := h.app.store.MigrateScope(r.Context(), memory.LegacyLongTermScope(req.RoomID, req.UserID), memory.LongTermScope(req.RoomID, req.UserID))
	if err != nil {
		writeJSON(w, http.StatusInternalServerError, map[string]any{"status": "error", "error": "admin memory scope migration failed"})
		return
	}
	writeJSON(w, http.StatusOK, map[string]any{"status": "ok", "result": result})
	_ = h.app.audit.Append(r.Context(), admin.AuditEntry{Action: "memory_migrate_scope", RoomID: req.RoomID, UserID: req.UserID, FromScope: result.FromScope, ToScope: result.ToScope})
}

func (h *adminHandler) handleDLQ(w http.ResponseWriter, r *http.Request) {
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
	writeJSON(w, http.StatusOK, map[string]any{"status": "ok", "items": items})
}

func (h *adminHandler) handleDLQRequeue(w http.ResponseWriter, r *http.Request) {
	if r.Method != http.MethodPost {
		w.WriteHeader(http.StatusMethodNotAllowed)
		return
	}
	var req struct {
		ID string `json:"id"`
	}
	if err := jsonx.NewDecoder(r.Body).Decode(&req); err != nil || strings.TrimSpace(req.ID) == "" {
		writeJSON(w, http.StatusBadRequest, map[string]any{"status": "error", "error": "id is required"})
		return
	}
	if err := h.consumer.RequeueDLQ(r.Context(), strings.TrimSpace(req.ID)); err != nil {
		writeJSON(w, http.StatusInternalServerError, map[string]any{"status": "error", "error": "admin capture dlq requeue failed"})
		return
	}
	writeJSON(w, http.StatusOK, map[string]any{"status": "ok", "id": strings.TrimSpace(req.ID)})
	_ = h.app.audit.Append(context.Background(), admin.AuditEntry{Action: "memory_capture_dlq_requeue", MemoryID: strings.TrimSpace(req.ID)})
}

func isBlocked(err error) bool {
	var blocked *security.BlockedError
	return blocked != nil && err != nil
}
