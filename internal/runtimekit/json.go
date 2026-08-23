package runtimekit

import (
	"log/slog"
	"net/http"

	"github.com/park285/shared-go/v2/pkg/httputil"
)

func WriteJSON(w http.ResponseWriter, status int, payload any) {
	if err := httputil.WriteJSON(w, status, payload); err != nil {
		slog.Error("app_json_encode_failed", slog.Any("error", err))
	}
}
