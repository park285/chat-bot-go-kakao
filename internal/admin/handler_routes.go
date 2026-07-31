package admin

import (
	"context"
	"log/slog"
	"net/http"
	"strings"
)

func (h *Handler) ServeHTTP(w http.ResponseWriter, r *http.Request) {
	requiredRole, ok := requiredRoleForRequest(r.URL.Path, r.Method)
	if !ok {
		w.WriteHeader(http.StatusNotFound)

		return
	}

	principal, status, ok := h.auth.Authorize(r, requiredRole)
	if !ok {
		h.deniedLogger().Warn("admin_request_denied",
			slog.String("path", r.URL.Path),
			slog.String("method", r.Method),
			slog.Int("http_status", status),
		)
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
	default:
		w.WriteHeader(http.StatusNotFound)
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

func requiredRoleForRequest(path, _ string) (Role, bool) {
	switch path {
	case "/admin/status", "/admin/audit", "/admin/sessions":
		return RoleViewer, true
	case "/admin/sessions/reset":
		return RoleOperator, true
	default:
		if strings.HasPrefix(path, "/admin/") {
			return RoleViewer, true
		}

		return 0, false
	}
}
