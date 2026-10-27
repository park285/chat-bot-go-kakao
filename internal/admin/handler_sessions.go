package admin

import (
	"errors"
	"fmt"
	"net/http"
	"net/url"
	"strings"
	"time"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type resetRequest struct {
	RoomID   string `json:"roomId" validate:"required,max=256"`
	ThreadID string `json:"threadId" validate:"max=256"`
	UserID   string `json:"userId" validate:"required,max=256"`
}

type sessionTurnPreview struct {
	Role           string `json:"role"`
	ContentPreview string `json:"contentPreview"`
	ContentLength  int    `json:"contentLength"`
	CreatedAt      string `json:"createdAt"`
	Truncated      bool   `json:"truncated"`
}

type sessionTurnPreviewPage struct {
	turns []sessionTurnPreview
	end   int
	start int
}

type parsedSessionListOptions struct {
	limit  int
	offset int
	since  time.Time
}

func (h *Handler) handleSessions(w http.ResponseWriter, r *http.Request) {
	if r.Method != http.MethodGet {
		w.WriteHeader(http.StatusMethodNotAllowed)

		return
	}

	roomID := strings.TrimSpace(r.URL.Query().Get("roomId"))
	threadID := strings.TrimSpace(r.URL.Query().Get("threadId"))
	userID := strings.TrimSpace(r.URL.Query().Get("userId"))

	if !validResetRequest(&resetRequest{RoomID: roomID, ThreadID: threadID, UserID: userID}) {
		writeError(w, http.StatusBadRequest, "roomId and userId are required (max 256 characters)")

		return
	}

	options, err := parseSessionListOptions(r)
	if err != nil {
		writeError(w, http.StatusBadRequest, err.Error())

		return
	}

	if h.sessions == nil {
		writeError(w, http.StatusServiceUnavailable, "managed session targets unavailable")

		return
	}

	sess, err := h.sessions.Load(r.Context(), roomID, threadID, userID)
	if err != nil {
		writeError(w, http.StatusInternalServerError, "admin session lookup failed")

		return
	}

	filtered := filterSessionTurnsSince(sess.Turns, options.since)
	page := buildSessionTurnPreviews(filtered, options.offset, options.limit)

	writeJSON(w, http.StatusOK, sessionListResponse(roomID, threadID, userID, filtered, page.turns, page.start, options.limit, page.end, options.since))
}

func filterSessionTurnsSince(turns []session.Turn, since time.Time) []session.Turn {
	filtered := make([]session.Turn, 0, len(turns))
	for _, turn := range turns {
		if !since.IsZero() && turn.CreatedAt.Before(since) {
			continue
		}

		filtered = append(filtered, turn)
	}

	return filtered
}

func buildSessionTurnPreviews(filtered []session.Turn, offset, limit int) sessionTurnPreviewPage {
	start := min(offset, len(filtered))

	end := min(len(filtered), start+limit)

	turns := make([]sessionTurnPreview, 0, end-start)
	for _, turn := range filtered[start:end] {
		preview, truncated := PreviewText(turn.Content, 120)

		turns = append(turns, sessionTurnPreview{
			Role:           turn.Role,
			ContentPreview: preview,
			ContentLength:  utf8.RuneCountInString(turn.Content),
			CreatedAt:      turn.CreatedAt.Format(time.RFC3339),
			Truncated:      truncated,
		})
	}

	return sessionTurnPreviewPage{turns: turns, end: end, start: start}
}

func sessionListResponse(roomID, threadID, userID string, filtered []session.Turn, turns []sessionTurnPreview, offset, limit, end int, since time.Time) map[string]any {
	return map[string]any{
		jsonFieldStatus: "ok",
		"roomId":        roomID,
		"threadId":      threadID,
		"userId":        userID,
		"turnCount":     len(filtered),
		"totalCount":    len(filtered),
		"returnedCount": len(turns),
		"offset":        offset,
		"limit":         limit,
		"hasMore":       end < len(filtered),
		"since":         formatOptionalRFC3339(since),
		"turns":         turns,
	}
}

func parseSessionListOptions(r *http.Request) (parsedSessionListOptions, error) {
	query := url.Values(nil)

	if r != nil && r.URL != nil {
		query = r.URL.Query()
	}

	limit, err := parsePositiveIntQuery(query, "limit", 10, 50, "limit must be a positive integer")
	if err != nil {
		return parsedSessionListOptions{}, fmt.Errorf("parse limit query: %w", err)
	}

	offset, err := parseNonNegativeIntQuery(query, "offset", 0, "offset must be a non-negative integer")
	if err != nil {
		return parsedSessionListOptions{}, fmt.Errorf("parse offset query: %w", err)
	}

	since, err := parseRFC3339Query(query, "since", "since must be RFC3339")
	if err != nil {
		return parsedSessionListOptions{}, fmt.Errorf("parse since query: %w", err)
	}

	return parsedSessionListOptions{limit: limit, offset: offset, since: since}, nil
}

func (h *Handler) handleSessionReset(w http.ResponseWriter, r *http.Request) {
	if r.Method != http.MethodPost {
		w.WriteHeader(http.StatusMethodNotAllowed)

		return
	}

	var req resetRequest

	if !decodeAdminJSON(w, r, &req, "invalid admin reset request") {
		return
	}

	if !validResetRequest(&req) {
		writeError(w, http.StatusBadRequest, "roomId and userId are required (max 256 characters)")

		return
	}

	if h.sessions == nil {
		writeError(w, http.StatusServiceUnavailable, "managed session targets unavailable")

		return
	}

	if err := h.sessions.Reset(r.Context(), req.RoomID, req.ThreadID, req.UserID); err != nil {
		if errors.Is(err, ErrSessionTargetBusy) {
			writeError(w, http.StatusConflict, "session target busy")

			return
		}

		writeError(w, http.StatusInternalServerError, "admin session reset failed")

		return
	}

	if err := h.recordAudit(r.Context(), r, &audit.AuditEntry{
		Action:   "session_reset",
		RoomID:   req.RoomID,
		ThreadID: req.ThreadID,
		UserID:   req.UserID,
	}); err != nil {
		h.deniedLogger().Warn("admin_audit_append_failed", "action", "session_reset")
		writeError(w, http.StatusInternalServerError, "admin session audit failed")

		return
	}

	writeJSON(w, http.StatusOK, map[string]any{
		jsonFieldStatus: "ok",
		"roomId":        strings.TrimSpace(req.RoomID),
		"threadId":      strings.TrimSpace(req.ThreadID),
		"userId":        strings.TrimSpace(req.UserID),
	})
}

func validResetRequest(req *resetRequest) bool {
	if req == nil {
		return false
	}

	return validAdminRequiredMax(req.RoomID, 256) &&
		validAdminOptionalMax(req.ThreadID, 256) &&
		validAdminRequiredMax(req.UserID, 256)
}

func validAdminRequiredMax(value string, limit int) bool {
	trimmed := strings.TrimSpace(value)
	return trimmed != "" && utf8.RuneCountInString(trimmed) <= limit
}

func validAdminOptionalMax(value string, limit int) bool {
	return utf8.RuneCountInString(strings.TrimSpace(value)) <= limit
}
