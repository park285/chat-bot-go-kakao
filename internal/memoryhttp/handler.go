package memoryhttp

import (
	"log/slog"
	"net/http"
	"strings"

	"github.com/go-playground/validator/v10"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/memorytransport"
)

var validateContextRequest = validator.New(validator.WithRequiredStructEnabled())

type ContextLoader interface {
	LoadContext(r *http.Request, input memorytransport.ContextRequest) (memorytransport.ContextResponse, error)
}

type Handler struct {
	token  string
	loader ContextLoader
}

func NewHandler(token string, loader ContextLoader) *Handler {
	return &Handler{token: strings.TrimSpace(token), loader: loader}
}

func (h *Handler) ServeHTTP(w http.ResponseWriter, r *http.Request) {
	if r.URL.Path != "/internal/memory/context" {
		w.WriteHeader(http.StatusNotFound)
		return
	}

	if r.Method != http.MethodPost {
		w.WriteHeader(http.StatusMethodNotAllowed)
		return
	}

	if h.token != "" && !authorized(r, h.token) {
		w.WriteHeader(http.StatusUnauthorized)
		return
	}

	var req memorytransport.ContextRequest
	if err := jsonx.NewDecoder(r.Body).Decode(&req); err != nil {
		writeJSON(w, http.StatusBadRequest, map[string]any{"status": "error", "error": "invalid request"})
		return
	}

	if err := validateContextRequest.Struct(struct {
		RoomID string `validate:"required,max=256"`
		UserID string `validate:"max=256"`
		Query  string `validate:"required"`
	}{RoomID: req.RoomID, UserID: req.UserID, Query: req.Query}); err != nil {
		writeJSON(w, http.StatusBadRequest, map[string]any{"status": "error", "error": "roomId and query are required"})
		return
	}

	resp, err := h.loader.LoadContext(r, req)
	if err != nil {
		writeJSON(w, http.StatusInternalServerError, map[string]any{"status": "error", "error": "memory context lookup failed"})
		return
	}

	writeJSON(w, http.StatusOK, resp)
}

func authorized(r *http.Request, token string) bool {
	auth := strings.TrimSpace(r.Header.Get(HeaderServiceAuthorization))
	if auth == "" {
		return false
	}

	const prefix = "Bearer "
	if !strings.HasPrefix(auth, prefix) {
		return false
	}

	return strings.TrimSpace(strings.TrimPrefix(auth, prefix)) == token
}

func writeJSON(w http.ResponseWriter, status int, payload any) {
	w.Header().Set("Content-Type", "application/json")
	w.WriteHeader(status)

	if err := jsonx.NewEncoder(w).Encode(payload); err != nil {
		slog.Error("encode memory json response", "error", err)
	}
}
