package admin

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"net/http"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
)

type auditEntryPreview struct {
	Action      string               `json:"action"`
	AdminUserID string               `json:"adminUserId"`
	CreatedAt   string               `json:"createdAt"`
	Target      *auditTargetPreview  `json:"target,omitempty"`
	Details     *auditDetailsPreview `json:"details,omitempty"`
}

type auditTargetPreview struct {
	RoomID   string `json:"roomId,omitempty"`
	ThreadID string `json:"threadId,omitempty"`
	UserID   string `json:"userId,omitempty"`
	MemoryID string `json:"memoryId,omitempty"`
}

type auditDetailsPreview struct {
	FromScope string `json:"fromScope,omitempty"`
	ToScope   string `json:"toScope,omitempty"`
}

func (h *Handler) handleAudit(w http.ResponseWriter, r *http.Request) {
	if h.auditLog == nil {
		w.WriteHeader(http.StatusNotFound)

		return
	}

	if r.Method != http.MethodGet {
		w.WriteHeader(http.StatusMethodNotAllowed)

		return
	}

	options, effectiveOffset, err := parseAuditListOptions(r)
	if err != nil {
		writeError(w, http.StatusBadRequest, err.Error())

		return
	}

	page, err := h.auditLog.List(r.Context(), options)
	if err != nil {
		if errors.Is(err, audit.ErrInvalidAuditCursor) {
			writeError(w, http.StatusBadRequest, "cursor is invalid")

			return
		}

		writeError(w, http.StatusInternalServerError, "admin audit list failed")

		return
	}

	principal := principalFromContext(r.Context())
	writeJSON(w, http.StatusOK, map[string]any{
		jsonFieldStatus: "ok",
		"adminUserId":   principal.UserID,
		"adminRole":     principal.Role.String(),
		"totalCount":    page.TotalCount,
		"returnedCount": len(page.Items),
		"offset":        effectiveOffset,
		"limit":         options.Limit,
		"hasMore":       page.HasMore,
		"nextCursor":    page.NextCursor,
		"since":         formatOptionalRFC3339(options.Since),
		"items":         sanitizeAuditEntries(page.Items),
	})
}

func parseAuditListOptions(r *http.Request) (audit.AuditListOptions, int, error) {
	query := r.URL.Query()

	limit, err := parsePositiveIntQuery(query, "limit", 50, audit.AuditListMaxLimit, "limit must be a positive integer")
	if err != nil {
		return audit.AuditListOptions{}, 0, fmt.Errorf("parse limit query: %w", err)
	}

	offset, err := parseNonNegativeIntQuery(query, "offset", 0, "offset must be a non-negative integer")
	if err != nil {
		return audit.AuditListOptions{}, 0, fmt.Errorf("parse offset query: %w", err)
	}

	since, err := parseRFC3339Query(query, "since", "since must be RFC3339")
	if err != nil {
		return audit.AuditListOptions{}, 0, fmt.Errorf("parse since query: %w", err)
	}

	cursor := strings.TrimSpace(query.Get("cursor"))

	effectiveOffset, err := auditEffectiveOffset(offset, cursor)
	if err != nil {
		return audit.AuditListOptions{}, 0, fmt.Errorf("resolve effective offset: %w", err)
	}

	return audit.AuditListOptions{
		Limit:  limit,
		Offset: offset,
		Since:  since,
		Cursor: cursor,
	}, effectiveOffset, nil
}

func auditEffectiveOffset(offset int, cursor string) (int, error) {
	if cursor == "" {
		return offset, nil
	}

	effectiveOffset, err := audit.DecodeAuditCursor(cursor)
	if err != nil {
		return 0, errors.New("cursor is invalid")
	}

	return effectiveOffset, nil
}

func (h *Handler) recordAudit(ctx context.Context, r *http.Request, entry *audit.AuditEntry) {
	if h == nil || h.auditLog == nil {
		return
	}

	entry.AdminUserID = strings.TrimSpace(r.Header.Get(HeaderAdminUserID))
	if err := h.auditLog.Append(ctx, entry); err != nil {
		slog.Warn("admin_audit_append_failed", slog.Any("error", err), slog.String("action", entry.Action))
	}
}

func sanitizeAuditEntries(entries []audit.AuditEntry) []auditEntryPreview {
	if len(entries) == 0 {
		return nil
	}

	items := make([]auditEntryPreview, 0, len(entries))
	for i := range entries {
		entry := &entries[i]

		var target *auditTargetPreview

		if entry.RoomID != "" || entry.ThreadID != "" || entry.UserID != "" || entry.MemoryID != "" {
			target = &auditTargetPreview{
				RoomID:   entry.RoomID,
				ThreadID: entry.ThreadID,
				UserID:   entry.UserID,
				MemoryID: entry.MemoryID,
			}
		}

		var details *auditDetailsPreview

		if entry.FromScope != "" || entry.ToScope != "" {
			details = &auditDetailsPreview{
				FromScope: entry.FromScope,
				ToScope:   entry.ToScope,
			}
		}

		items = append(items, auditEntryPreview{
			Action:      entry.Action,
			AdminUserID: entry.AdminUserID,
			CreatedAt:   entry.CreatedAt,
			Target:      target,
			Details:     details,
		})
	}

	return items
}
