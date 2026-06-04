package admin

import (
	"errors"
	"log/slog"
	"net/http"
	"net/url"
	"strconv"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/httpjson"
)

const jsonFieldStatus = "status"

func writeJSON(w http.ResponseWriter, status int, payload any) {
	httpjson.WriteResponse(w, status, payload, func(err error) {
		slog.Error("admin_json_encode_failed", slog.Any("error", err))
	})
}

func decodeAdminJSON(w http.ResponseWriter, r *http.Request, target any, invalidMessage string) bool {
	status, err := httpjson.DecodeAdminRequest(w, r, target)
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
		jsonFieldStatus: "error",
		"error":         message,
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
