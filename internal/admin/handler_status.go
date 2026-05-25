package admin

import (
	"net/http"
	"time"
)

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
