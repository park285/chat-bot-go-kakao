package admin

import (
	"context"
	"net/http"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

type analyticsReader interface {
	Read(context.Context, string) (analytics.Snapshot, error)
}

func NewAnalyticsHandler(authorizer *Authorizer, reader analyticsReader) http.Handler {
	return authorizer.Wrap(RoleViewer, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		w.Header().Set("Cache-Control", "no-store")

		if r.Method != http.MethodGet {
			w.WriteHeader(http.StatusMethodNotAllowed)

			return
		}

		query, err := parseAnalyticsWindow(r)
		if err != nil {
			writeError(w, http.StatusBadRequest, "invalid analytics window")

			return
		}

		if reader == nil {
			writeError(w, http.StatusServiceUnavailable, "analytics unavailable")

			return
		}

		value, err := reader.Read(r.Context(), query)
		if err != nil {
			writeError(w, http.StatusServiceUnavailable, "analytics unavailable")

			return
		}

		w.Header().Set("Cache-Control", "no-store")
		writeJSON(w, http.StatusOK, value)
	}))
}
