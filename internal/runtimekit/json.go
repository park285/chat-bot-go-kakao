package runtimekit

import (
	"log/slog"
	"net/http"

	"github.com/park285/shared-go/pkg/httputil"
	sharedjson "github.com/park285/shared-go/pkg/json"
)

func WriteJSON(w http.ResponseWriter, status int, payload any) {
	w.Header().Set(httputil.HeaderContentType, httputil.ContentTypeJSON)
	w.WriteHeader(status)

	if err := sharedjson.NewEncoder(w).Encode(payload); err != nil {
		slog.Error("app_json_encode_failed", slog.Any("error", err))
	}
}
