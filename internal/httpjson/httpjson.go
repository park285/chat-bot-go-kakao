package httpjson

import (
	"errors"
	"fmt"
	"io"
	"mime"
	"net/http"
	"strings"

	json "github.com/park285/shared-go/pkg/json"
)

const DefaultMaxBodyBytes int64 = 64 << 10

func DecodeWebhookRequest(w http.ResponseWriter, r *http.Request, maxBodyBytes int64, v any) (int, error) {
	status, err := decodeHTTPRequest(w, r, maxBodyBytes, v)
	if err != nil {
		return status, fmt.Errorf("decode webhook request: %w", err)
	}

	return status, nil
}

func DecodeAdminRequest(w http.ResponseWriter, r *http.Request, v any) (int, error) {
	status, err := decodeHTTPRequest(w, r, DefaultMaxBodyBytes, v)
	if err != nil {
		return status, fmt.Errorf("decode admin request: %w", err)
	}

	return status, nil
}

func DecodeMemoryRequest(w http.ResponseWriter, r *http.Request, v any) (int, error) {
	status, err := decodeHTTPRequest(w, r, DefaultMaxBodyBytes, v)
	if err != nil {
		return status, fmt.Errorf("decode memory request: %w", err)
	}

	return status, nil
}

func WriteResponse(w http.ResponseWriter, status int, payload any, logError func(error)) {
	w.Header().Set("Content-Type", "application/json")
	w.WriteHeader(status)

	if err := json.NewEncoder(w).Encode(payload); err != nil && logError != nil {
		logError(err)
	}
}

func IsJSONContentType(contentType string) bool {
	trimmed := strings.TrimSpace(contentType)
	if trimmed == "" {
		return true
	}

	mediaType, _, err := mime.ParseMediaType(trimmed)

	return err == nil && mediaType == "application/json"
}

func decodeHTTPRequest(w http.ResponseWriter, r *http.Request, maxBodyBytes int64, v any) (int, error) {
	if r == nil || r.Body == nil {
		return http.StatusBadRequest, errors.New("request body is required")
	}

	if !IsJSONContentType(r.Header.Get("Content-Type")) {
		return http.StatusUnsupportedMediaType, errors.New("content type must be application/json")
	}

	if maxBodyBytes <= 0 {
		maxBodyBytes = DefaultMaxBodyBytes
	}

	body := http.MaxBytesReader(w, r.Body, maxBodyBytes)

	defer func() {
		if closeErr := body.Close(); closeErr != nil {
			return
		}
	}()

	dec := json.NewDecoder(body)
	if err := dec.Decode(v); err != nil {
		return decodeHTTPStatus(err), err
	}

	var extra any

	if err := dec.Decode(&extra); !errors.Is(err, io.EOF) {
		if err == nil {
			return http.StatusBadRequest, errors.New("request body must contain a single JSON value")
		}

		return decodeHTTPStatus(err), err
	}

	return 0, nil
}

func decodeHTTPStatus(err error) int {
	var maxBytesErr *http.MaxBytesError

	if errors.As(err, &maxBytesErr) {
		return http.StatusRequestEntityTooLarge
	}

	return http.StatusBadRequest
}
