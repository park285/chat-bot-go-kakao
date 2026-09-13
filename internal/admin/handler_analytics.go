package admin

import (
	"context"
	"net/http"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

type analyticsReader interface {
	Read(context.Context, string) (analytics.Snapshot, error)
}

// NewAnalyticsHandler는 기존 viewer 권한 뒤에 제한된 기간의 수치 집계만 제공합니다.
// 원시 metric·공급자 주소·사용자 식별자는 이 응답에 포함하지 않습니다.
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
