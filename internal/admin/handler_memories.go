package admin

import (
	"net/http"
	"strings"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/memory"
)

type migrateMemoryScopeRequest struct {
	RoomID string `json:"roomId" validate:"required,max=256"`
	UserID string `json:"userId" validate:"required,max=256"`
}

func (h *Handler) handleMemories(w http.ResponseWriter, r *http.Request) {
	if h.memory == nil {
		w.WriteHeader(http.StatusNotFound)

		return
	}

	switch r.Method {
	case http.MethodGet:
		h.handleMemoriesList(w, r)
	case http.MethodDelete:
		h.handleMemoryDelete(w, r)
	default:
		w.WriteHeader(http.StatusMethodNotAllowed)
	}
}

func (h *Handler) handleMemoriesList(w http.ResponseWriter, r *http.Request) {
	roomID := strings.TrimSpace(r.URL.Query().Get("roomId"))

	userID := strings.TrimSpace(r.URL.Query().Get("userId"))
	if roomID == "" && userID == "" {
		writeError(w, http.StatusBadRequest, "roomId or userId is required")

		return
	}

	limit, err := parsePositiveIntQuery(r.URL.Query(), "limit", 50, 0, "limit must be a positive integer")
	if err != nil {
		writeError(w, http.StatusBadRequest, err.Error())

		return
	}

	scopeKey := memory.LongTermScope(roomID, userID)

	result, err := h.memory.ListByScope(r.Context(), scopeKey, memory.ListOptions{Limit: limit})
	if err != nil {
		writeError(w, http.StatusInternalServerError, "admin memory list failed")

		return
	}

	writeJSON(w, http.StatusOK, map[string]any{
		jsonFieldStatus: "ok",
		"scopeKey":      scopeKey,
		"items":         SanitizeMemoryRecords(result.Records),
	})
}

func (h *Handler) handleMemoryDelete(w http.ResponseWriter, r *http.Request) {
	id := strings.TrimSpace(r.URL.Query().Get("id"))
	if id == "" {
		writeError(w, http.StatusBadRequest, "id is required")

		return
	}

	if err := h.memory.DeleteByID(r.Context(), id); err != nil {
		writeError(w, http.StatusInternalServerError, "admin memory delete failed")

		return
	}

	writeJSON(w, http.StatusOK, map[string]any{
		jsonFieldStatus: "ok",
		"id":            id,
	})
	h.recordAudit(r.Context(), r, &audit.AuditEntry{
		Action:   "memory_delete",
		MemoryID: id,
	})
}

func (h *Handler) handleMemoryScopeMigration(w http.ResponseWriter, r *http.Request) {
	if h.memory == nil {
		w.WriteHeader(http.StatusNotFound)

		return
	}

	if r.Method != http.MethodPost {
		w.WriteHeader(http.StatusMethodNotAllowed)

		return
	}

	var req migrateMemoryScopeRequest

	if !decodeAdminJSON(w, r, &req, "invalid memory scope migration request") {
		return
	}

	if !validMigrateMemoryScopeRequest(&req) {
		writeError(w, http.StatusBadRequest, "roomId and userId are required")

		return
	}

	fromScope := memory.LegacyLongTermScope(req.RoomID, req.UserID)
	toScope := memory.LongTermScope(req.RoomID, req.UserID)

	result, err := h.memory.MigrateScope(r.Context(), fromScope, toScope)
	if err != nil {
		writeError(w, http.StatusInternalServerError, "admin memory scope migration failed")

		return
	}

	writeJSON(w, http.StatusOK, map[string]any{
		jsonFieldStatus: "ok",
		"fromScope":     result.FromScope,
		"toScope":       result.ToScope,
		"processed":     result.Processed,
		"deleted":       result.Deleted,
	})
	h.recordAudit(r.Context(), r, &audit.AuditEntry{
		Action:    "memory_migrate_scope",
		RoomID:    req.RoomID,
		UserID:    req.UserID,
		FromScope: result.FromScope,
		ToScope:   result.ToScope,
	})
}

func validMigrateMemoryScopeRequest(req *migrateMemoryScopeRequest) bool {
	if req == nil {
		return false
	}

	return validAdminRequiredMax(req.RoomID, 256) &&
		validAdminRequiredMax(req.UserID, 256)
}

func validAdminRequiredMax(value string, limit int) bool {
	trimmed := strings.TrimSpace(value)
	return trimmed != "" && utf8.RuneCountInString(trimmed) <= limit
}

func validAdminOptionalMax(value string, limit int) bool {
	return utf8.RuneCountInString(strings.TrimSpace(value)) <= limit
}
