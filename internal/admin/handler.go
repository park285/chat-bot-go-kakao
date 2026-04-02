package admin

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"net/http"
	"net/url"
	"strconv"
	"strings"
	"time"
	"unicode/utf8"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/memory"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const (
	HeaderAdminToken  = "X-Admin-Token"
	HeaderAdminUserID = "X-Admin-User-Id"
)

type DependencyStatus struct {
	Valkey        bool `json:"valkey"`
	Postgres      bool `json:"postgres"`
	Iris          bool `json:"iris"`
	MemoryService bool `json:"memoryService"`
	QuotaDB       bool `json:"quotaDB,omitempty"`
}

type RuntimeSummary struct {
	TraceConfigured    bool   `json:"traceConfigured"`
	MetricsEnabled     bool   `json:"metricsEnabled"`
	GuardEnabled       bool   `json:"guardEnabled"`
	WebhookWorkerCount int    `json:"webhookWorkerCount"`
	WebhookQueueSize   int    `json:"webhookQueueSize"`
	SessionMaxTurns    int    `json:"sessionMaxTurns"`
	MemoryTopK         int    `json:"memoryTopK"`
	MemoryContextLimit int    `json:"memoryContextLimit"`
	HandlerTimeout     string `json:"handlerTimeout"`
	ShutdownTimeout    string `json:"shutdownTimeout"`
	MemoryIndexTimeout string `json:"memoryIndexTimeout"`
	IrisRequireHTTP2   bool   `json:"irisRequireHTTP2"`
	Transport          string `json:"transport"`
}

type StatusResponse struct {
	Status        string           `json:"status"`
	StartedAt     string           `json:"startedAt"`
	UptimeSeconds int64            `json:"uptimeSeconds"`
	AdminUserID   string           `json:"adminUserId,omitempty"`
	AdminRole     string           `json:"adminRole,omitempty"`
	Dependencies  DependencyStatus `json:"dependencies"`
	Runtime       RuntimeSummary   `json:"runtime"`
}

type SessionManager interface {
	Load(ctx context.Context, roomID, threadID, userID string) (session.Session, error)
	Reset(ctx context.Context, roomID, threadID, userID string) error
}

type MemoryManager interface {
	ListByScope(ctx context.Context, scopeKey string, opts ...memory.ListOptions) (memory.ListResult, error)
	DeleteByID(ctx context.Context, id string) error
	MigrateScope(ctx context.Context, fromScope, toScope string) (memory.MigrationResult, error)
}

type statusBuilder func(context.Context) StatusResponse

type Handler struct {
	auth      *Authorizer
	startedAt time.Time
	now       func() time.Time
	build     statusBuilder
	sessions  SessionManager
	memory    MemoryManager
	audit     AuditLogger
}

type adminPrincipalContextKey struct{}

type resetRequest struct {
	RoomID   string `json:"roomId" validate:"required,max=256"`
	ThreadID string `json:"threadId" validate:"max=256"`
	UserID   string `json:"userId" validate:"max=256"`
}

type sessionTurnPreview struct {
	Role           string `json:"role"`
	ContentPreview string `json:"contentPreview"`
	ContentLength  int    `json:"contentLength"`
	CreatedAt      string `json:"createdAt"`
	Truncated      bool   `json:"truncated"`
}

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

type migrateMemoryScopeRequest struct {
	RoomID string `json:"roomId" validate:"required,max=256"`
	UserID string `json:"userId" validate:"required,max=256"`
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

func NewHandler(token string, allowedUserIDs []string, limiter *RateLimiter, startedAt time.Time, build statusBuilder, sessions SessionManager, memoryManager MemoryManager, audit AuditLogger) *Handler {
	return NewHandlerWithAuthorizer(NewAuthorizer(token, allowedUserIDs, nil, limiter), startedAt, build, sessions, memoryManager, audit)
}

func NewHandlerWithAuthorizer(authorizer *Authorizer, startedAt time.Time, build statusBuilder, sessions SessionManager, memoryManager MemoryManager, audit AuditLogger) *Handler {
	return &Handler{
		auth:      authorizer,
		startedAt: startedAt.UTC(),
		now:       func() time.Time { return time.Now().UTC() },
		build:     build,
		sessions:  sessions,
		memory:    memoryManager,
		audit:     audit,
	}
}

func (h *Handler) ServeHTTP(w http.ResponseWriter, r *http.Request) {
	requiredRole, ok := requiredRoleForRequest(r.URL.Path, r.Method)
	if !ok {
		w.WriteHeader(http.StatusNotFound)
		return
	}

	principal, status, ok := h.auth.Authorize(r, requiredRole)
	if !ok {
		w.WriteHeader(status)
		return
	}

	r = r.WithContext(context.WithValue(r.Context(), adminPrincipalContextKey{}, principal))

	switch r.URL.Path {
	case "/admin/status":
		h.handleStatus(w, r)
	case "/admin/audit":
		h.handleAudit(w, r)
	case "/admin/sessions":
		h.handleSessions(w, r)
	case "/admin/sessions/reset":
		h.handleSessionReset(w, r)
	case "/admin/memories":
		h.handleMemories(w, r)
	case "/admin/memories/migrate-scope":
		h.handleMemoryScopeMigration(w, r)
	default:
		w.WriteHeader(http.StatusNotFound)
	}
}

func (h *Handler) handleStatus(w http.ResponseWriter, r *http.Request) {
	if r.Method != http.MethodGet {
		w.WriteHeader(http.StatusMethodNotAllowed)
		return
	}

	principal := principalFromContext(r.Context())
	resp := h.build(r.Context())

	resp.StartedAt = h.startedAt.Format(time.RFC3339)
	resp.UptimeSeconds = int64(clampDuration(h.now().Sub(h.startedAt)).Seconds())
	resp.AdminUserID = principal.UserID
	resp.AdminRole = principal.Role.String()
	writeJSON(w, http.StatusOK, resp)
}

func (h *Handler) handleSessions(w http.ResponseWriter, r *http.Request) {
	if r.Method != http.MethodGet {
		w.WriteHeader(http.StatusMethodNotAllowed)
		return
	}

	roomID := strings.TrimSpace(r.URL.Query().Get("roomId"))
	threadID := strings.TrimSpace(r.URL.Query().Get("threadId"))
	userID := strings.TrimSpace(r.URL.Query().Get("userId"))

	if roomID == "" {
		writeError(w, http.StatusBadRequest, "roomId is required")
		return
	}

	options, err := parseSessionListOptions(r)
	if err != nil {
		writeError(w, http.StatusBadRequest, err.Error())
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
		preview, truncated := previewText(turn.Content, 120)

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
		"status":        "ok",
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
		writeError(w, http.StatusBadRequest, "roomId is required")
		return
	}

	if err := h.sessions.Reset(r.Context(), req.RoomID, req.ThreadID, req.UserID); err != nil {
		writeError(w, http.StatusInternalServerError, "admin session reset failed")
		return
	}

	writeJSON(w, http.StatusOK, map[string]any{
		"status":   "ok",
		"roomId":   strings.TrimSpace(req.RoomID),
		"threadId": strings.TrimSpace(req.ThreadID),
		"userId":   strings.TrimSpace(req.UserID),
	})
	h.recordAudit(r.Context(), r, &AuditEntry{
		Action:   "session_reset",
		RoomID:   req.RoomID,
		ThreadID: req.ThreadID,
		UserID:   req.UserID,
	})
}

func (h *Handler) handleAudit(w http.ResponseWriter, r *http.Request) {
	if h.audit == nil {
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

	page, err := h.audit.List(r.Context(), options)
	if err != nil {
		if errors.Is(err, errInvalidAuditCursor) {
			writeError(w, http.StatusBadRequest, "cursor is invalid")
			return
		}

		writeError(w, http.StatusInternalServerError, "admin audit list failed")

		return
	}

	principal := principalFromContext(r.Context())
	writeJSON(w, http.StatusOK, map[string]any{
		"status":        "ok",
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

func parseAuditListOptions(r *http.Request) (AuditListOptions, int, error) {
	query := r.URL.Query()

	limit, err := parsePositiveIntQuery(query, "limit", 50, auditListMaxLimit, "limit must be a positive integer")
	if err != nil {
		return AuditListOptions{}, 0, fmt.Errorf("parse limit query: %w", err)
	}

	offset, err := parseNonNegativeIntQuery(query, "offset", 0, "offset must be a non-negative integer")
	if err != nil {
		return AuditListOptions{}, 0, fmt.Errorf("parse offset query: %w", err)
	}

	since, err := parseRFC3339Query(query, "since", "since must be RFC3339")
	if err != nil {
		return AuditListOptions{}, 0, fmt.Errorf("parse since query: %w", err)
	}

	cursor := strings.TrimSpace(query.Get("cursor"))

	effectiveOffset, err := auditEffectiveOffset(offset, cursor)
	if err != nil {
		return AuditListOptions{}, 0, fmt.Errorf("resolve effective offset: %w", err)
	}

	return AuditListOptions{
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

	effectiveOffset, err := decodeAuditCursor(cursor)
	if err != nil {
		return 0, errors.New("cursor is invalid")
	}

	return effectiveOffset, nil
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
		"status":   "ok",
		"scopeKey": scopeKey,
		"items":    sanitizeMemoryRecords(result.Records),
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
		"status": "ok",
		"id":     id,
	})
	h.recordAudit(r.Context(), r, &AuditEntry{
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
		"status":    "ok",
		"fromScope": result.FromScope,
		"toScope":   result.ToScope,
		"processed": result.Processed,
		"deleted":   result.Deleted,
	})
	h.recordAudit(r.Context(), r, &AuditEntry{
		Action:    "memory_migrate_scope",
		RoomID:    req.RoomID,
		UserID:    req.UserID,
		FromScope: result.FromScope,
		ToScope:   result.ToScope,
	})
}

func validResetRequest(req *resetRequest) bool {
	if req == nil {
		return false
	}

	return validAdminRequiredMax(req.RoomID, 256) &&
		validAdminOptionalMax(req.ThreadID, 256) &&
		validAdminOptionalMax(req.UserID, 256)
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

func writeJSON(w http.ResponseWriter, status int, payload any) {
	w.Header().Set("Content-Type", "application/json")
	w.WriteHeader(status)

	if err := jsonx.NewEncoder(w).Encode(payload); err != nil {
		slog.Error("encode admin json response", "error", err)
	}
}

func decodeAdminJSON(w http.ResponseWriter, r *http.Request, target any, invalidMessage string) bool {
	status, err := jsonx.DecodeAdminRequest(w, r, target)
	if err == nil {
		return true
	}

	switch status {
	case http.StatusRequestEntityTooLarge:
		writeError(w, status, "request body too large")
	case http.StatusUnsupportedMediaType:
		writeError(w, status, "content type must be application/json")
	default:
		writeError(w, http.StatusBadRequest, invalidMessage)
	}

	return false
}

func writeError(w http.ResponseWriter, status int, message string) {
	writeJSON(w, status, map[string]any{
		"status": "error",
		"error":  message,
	})
}

func parsePositiveIntQuery(query url.Values, key string, defaultValue, maxValue int, errMessage string) (int, error) {
	raw := strings.TrimSpace(query.Get(key))
	if raw == "" {
		return defaultValue, nil
	}

	parsed, err := strconv.Atoi(raw)
	if err != nil || parsed <= 0 {
		return 0, errors.New(errMessage)
	}

	if maxValue > 0 && parsed > maxValue {
		parsed = maxValue
	}

	return parsed, nil
}

func parseNonNegativeIntQuery(query url.Values, key string, defaultValue int, errMessage string) (int, error) {
	raw := strings.TrimSpace(query.Get(key))
	if raw == "" {
		return defaultValue, nil
	}

	parsed, err := strconv.Atoi(raw)
	if err != nil || parsed < 0 {
		return 0, errors.New(errMessage)
	}

	return parsed, nil
}

func parseRFC3339Query(query url.Values, key, errMessage string) (time.Time, error) {
	raw := strings.TrimSpace(query.Get(key))
	if raw == "" {
		return time.Time{}, nil
	}

	parsed, err := time.Parse(time.RFC3339, raw)
	if err != nil {
		return time.Time{}, errors.New(errMessage)
	}

	return parsed.UTC(), nil
}

func clampDuration(d time.Duration) time.Duration {
	if d < 0 {
		return 0
	}

	return d
}

func (h *Handler) recordAudit(ctx context.Context, r *http.Request, entry *AuditEntry) {
	if h == nil || h.audit == nil {
		return
	}

	entry.AdminUserID = strings.TrimSpace(r.Header.Get(HeaderAdminUserID))
	if err := h.audit.Append(ctx, entry); err != nil {
		slog.Warn("append admin audit entry failed", "error", err, "action", entry.Action)
	}
}

func principalFromContext(ctx context.Context) Principal {
	if ctx == nil {
		return Principal{}
	}

	principal, ok := ctx.Value(adminPrincipalContextKey{}).(Principal)
	if !ok {
		return Principal{}
	}

	return principal
}

func sanitizeAuditEntries(entries []AuditEntry) []auditEntryPreview {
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

func requiredRoleForRequest(path, method string) (Role, bool) {
	switch path {
	case "/admin/status", "/admin/audit", "/admin/sessions":
		return RoleViewer, true
	case "/admin/sessions/reset":
		return RoleOperator, true
	case "/admin/memories":
		if method == http.MethodGet {
			return RoleViewer, true
		}

		return RoleOperator, true
	case "/admin/memories/migrate-scope":
		return RoleAdmin, true
	default:
		if strings.HasPrefix(path, "/admin/") {
			return RoleViewer, true
		}

		return 0, false
	}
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

func sanitizeMemoryRecords(records []memory.Record) []memoryPreview {
	if len(records) == 0 {
		return nil
	}

	items := make([]memoryPreview, 0, len(records))
	for i := range records {
		record := &records[i]
		bodyPreview, _ := previewText(record.Body, 160)

		items = append(items, memoryPreview{
			ID:          record.ID,
			ScopeKey:    record.ScopeKey,
			RoomID:      record.RoomID,
			UserID:      record.UserID,
			ThreadID:    record.ThreadID,
			Title:       record.Title,
			Summary:     record.Summary,
			BodyPreview: bodyPreview,
			BodyLength:  utf8.RuneCountInString(record.Body),
			Tags:        append([]string(nil), record.Tags...),
			Importance:  record.Importance,
			SourceKind:  record.SourceKind,
			CreatedAt:   record.CreatedAt,
			UpdatedAt:   record.UpdatedAt,
		})
	}

	return items
}
