package admin

import (
	"context"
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
