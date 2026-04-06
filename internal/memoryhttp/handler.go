package memoryhttp

import (
	"context"
	"crypto/subtle"
	"log/slog"
	"net/http"
	"strings"
	"unicode/utf8"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/memorytransport"
)

type ContextLoader interface {
	LoadContext(ctx context.Context, input memorytransport.ContextRequest) (memorytransport.ContextResponse, error)
}

type MemoryResetter interface {
	ResetMemory(ctx context.Context, input memorytransport.ResetRequest) (memorytransport.ResetResponse, error)
}

type PreferenceManager interface {
	IsMemoryEnabled(ctx context.Context, userID string) (bool, error)
	SetMemoryEnabled(ctx context.Context, userID string, enabled bool) error
}

type ChatSettingsManager interface {
	GetChatSettings(ctx context.Context, userID string) (memorytransport.ChatSettingsResponse, error)
	SetChatSettings(ctx context.Context, input memorytransport.SetChatSettingsRequest) (memorytransport.ChatSettingsResponse, error)
}

type Handler struct {
	token  string
	loader ContextLoader
}

func NewHandler(token string, loader ContextLoader) *Handler {
	return &Handler{token: strings.TrimSpace(token), loader: loader}
}

func (h *Handler) ServeHTTP(w http.ResponseWriter, r *http.Request) {
	switch r.URL.Path {
	case "/internal/memory/context":
		h.serveContext(w, r)
	case "/internal/memory/reset":
		h.serveReset(w, r)
	case "/internal/memory/preference/get":
		h.serveGetPreference(w, r)
	case "/internal/memory/preference/set":
		h.serveSetPreference(w, r)
	case "/internal/memory/chat-settings/get":
		h.serveGetChatSettings(w, r)
	case "/internal/memory/chat-settings/set":
		h.serveSetChatSettings(w, r)
	default:
		w.WriteHeader(http.StatusNotFound)
	}
}

func (h *Handler) serveContext(w http.ResponseWriter, r *http.Request) {
	if r.Method != http.MethodPost {
		w.WriteHeader(http.StatusMethodNotAllowed)
		return
	}

	if h.token != "" && !authorized(r, h.token) {
		w.WriteHeader(http.StatusUnauthorized)
		return
	}

	var req memorytransport.ContextRequest
	if status, err := jsonx.DecodeMemoryRequest(w, r, &req); err != nil {
		writeDecodeError(w, status)
		return
	}

	if !validContextRequest(&req) {
		writeJSON(w, http.StatusBadRequest, map[string]any{"status": "error", "error": "roomId and query are required"})
		return
	}

	resp, err := h.loader.LoadContext(r.Context(), req)
	if err != nil {
		writeJSON(w, http.StatusInternalServerError, map[string]any{"status": "error", "error": "memory context lookup failed"})
		return
	}

	writeJSON(w, http.StatusOK, resp)
}

//nolint:dupl // Authorized internal JSON mutation handlers intentionally share the same request skeleton.
func (h *Handler) serveReset(w http.ResponseWriter, r *http.Request) {
	if r.Method != http.MethodPost {
		w.WriteHeader(http.StatusMethodNotAllowed)
		return
	}

	if h.token != "" && !authorized(r, h.token) {
		w.WriteHeader(http.StatusUnauthorized)
		return
	}

	resetter, ok := h.loader.(MemoryResetter)
	if !ok {
		writeJSON(w, http.StatusInternalServerError, map[string]any{"status": "error", "error": "memory reset unavailable"})
		return
	}

	var req memorytransport.ResetRequest
	if status, err := jsonx.DecodeMemoryRequest(w, r, &req); err != nil {
		writeDecodeError(w, status)
		return
	}

	if !validResetRequest(&req) {
		writeJSON(w, http.StatusBadRequest, map[string]any{"status": "error", "error": "roomId is required"})
		return
	}

	resp, err := resetter.ResetMemory(r.Context(), req)
	if err != nil {
		writeJSON(w, http.StatusInternalServerError, map[string]any{"status": "error", "error": "memory reset failed"})
		return
	}

	writeJSON(w, http.StatusOK, resp)
}

func (h *Handler) serveGetPreference(w http.ResponseWriter, r *http.Request) {
	if r.Method != http.MethodPost {
		w.WriteHeader(http.StatusMethodNotAllowed)
		return
	}

	if h.token != "" && !authorized(r, h.token) {
		w.WriteHeader(http.StatusUnauthorized)
		return
	}

	pm, ok := h.loader.(PreferenceManager)
	if !ok {
		writeJSON(w, http.StatusInternalServerError, map[string]any{"status": "error", "error": "preference unavailable"})
		return
	}

	var req memorytransport.PreferenceRequest
	if status, err := jsonx.DecodeMemoryRequest(w, r, &req); err != nil {
		writeDecodeError(w, status)
		return
	}

	if !validPreferenceRequest(&req) {
		writeJSON(w, http.StatusBadRequest, map[string]any{"status": "error", "error": "userId is required"})
		return
	}

	enabled, err := pm.IsMemoryEnabled(r.Context(), strings.TrimSpace(req.UserID))
	if err != nil {
		writeJSON(w, http.StatusInternalServerError, map[string]any{"status": "error", "error": "preference lookup failed"})
		return
	}

	writeJSON(w, http.StatusOK, memorytransport.PreferenceResponse{
		UserID:        strings.TrimSpace(req.UserID),
		MemoryEnabled: enabled,
	})
}

func (h *Handler) serveSetPreference(w http.ResponseWriter, r *http.Request) {
	if r.Method != http.MethodPost {
		w.WriteHeader(http.StatusMethodNotAllowed)
		return
	}

	if h.token != "" && !authorized(r, h.token) {
		w.WriteHeader(http.StatusUnauthorized)
		return
	}

	pm, ok := h.loader.(PreferenceManager)
	if !ok {
		writeJSON(w, http.StatusInternalServerError, map[string]any{"status": "error", "error": "preference unavailable"})
		return
	}

	var req memorytransport.SetPreferenceRequest
	if status, err := jsonx.DecodeMemoryRequest(w, r, &req); err != nil {
		writeDecodeError(w, status)
		return
	}

	if !validSetPreferenceRequest(&req) {
		writeJSON(w, http.StatusBadRequest, map[string]any{"status": "error", "error": "userId is required"})
		return
	}

	userID := strings.TrimSpace(req.UserID)

	if err := pm.SetMemoryEnabled(r.Context(), userID, req.MemoryEnabled); err != nil {
		writeJSON(w, http.StatusInternalServerError, map[string]any{"status": "error", "error": "preference update failed"})
		return
	}

	writeJSON(w, http.StatusOK, memorytransport.PreferenceResponse{
		UserID:        userID,
		MemoryEnabled: req.MemoryEnabled,
	})
}

func (h *Handler) serveGetChatSettings(w http.ResponseWriter, r *http.Request) {
	if r.Method != http.MethodPost {
		w.WriteHeader(http.StatusMethodNotAllowed)
		return
	}

	if h.token != "" && !authorized(r, h.token) {
		w.WriteHeader(http.StatusUnauthorized)
		return
	}

	manager, ok := h.loader.(ChatSettingsManager)
	if !ok {
		writeJSON(w, http.StatusInternalServerError, map[string]any{"status": "error", "error": "chat settings unavailable"})
		return
	}

	var req memorytransport.ChatSettingsRequest
	if status, err := jsonx.DecodeMemoryRequest(w, r, &req); err != nil {
		writeDecodeError(w, status)
		return
	}

	if !validChatSettingsRequest(&req) {
		writeJSON(w, http.StatusBadRequest, map[string]any{"status": "error", "error": "userId is required"})
		return
	}

	resp, err := manager.GetChatSettings(r.Context(), strings.TrimSpace(req.UserID))
	if err != nil {
		writeJSON(w, http.StatusInternalServerError, map[string]any{"status": "error", "error": "chat settings lookup failed"})
		return
	}

	writeJSON(w, http.StatusOK, resp)
}

//nolint:dupl // Authorized internal JSON mutation handlers intentionally share the same request skeleton.
func (h *Handler) serveSetChatSettings(w http.ResponseWriter, r *http.Request) {
	if r.Method != http.MethodPost {
		w.WriteHeader(http.StatusMethodNotAllowed)
		return
	}

	if h.token != "" && !authorized(r, h.token) {
		w.WriteHeader(http.StatusUnauthorized)
		return
	}

	manager, ok := h.loader.(ChatSettingsManager)
	if !ok {
		writeJSON(w, http.StatusInternalServerError, map[string]any{"status": "error", "error": "chat settings unavailable"})
		return
	}

	var req memorytransport.SetChatSettingsRequest
	if status, err := jsonx.DecodeMemoryRequest(w, r, &req); err != nil {
		writeDecodeError(w, status)
		return
	}

	if !validSetChatSettingsRequest(&req) {
		writeJSON(w, http.StatusBadRequest, map[string]any{"status": "error", "error": "userId is required"})
		return
	}

	resp, err := manager.SetChatSettings(r.Context(), req)
	if err != nil {
		writeJSON(w, http.StatusInternalServerError, map[string]any{"status": "error", "error": "chat settings update failed"})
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

	provided := strings.TrimSpace(strings.TrimPrefix(auth, prefix))

	return subtle.ConstantTimeCompare([]byte(provided), []byte(token)) == 1
}

func writeJSON(w http.ResponseWriter, status int, payload any) {
	w.Header().Set("Content-Type", "application/json")
	w.WriteHeader(status)

	if err := jsonx.NewEncoder(w).Encode(payload); err != nil {
		slog.Error("encode memory json response", "error", err)
	}
}

func writeDecodeError(w http.ResponseWriter, status int) {
	switch status {
	case http.StatusRequestEntityTooLarge:
		writeJSON(w, status, map[string]any{"status": "error", "error": "request body too large"})
	case http.StatusUnsupportedMediaType:
		writeJSON(w, status, map[string]any{"status": "error", "error": "content type must be application/json"})
	default:
		writeJSON(w, http.StatusBadRequest, map[string]any{"status": "error", "error": "invalid request"})
	}
}

func validContextRequest(req *memorytransport.ContextRequest) bool {
	if req == nil {
		return false
	}

	return validContextRequired(req.RoomID, 256) &&
		validContextOptional(req.UserID, 256) &&
		validContextRequired(req.Query, 0)
}

func validResetRequest(req *memorytransport.ResetRequest) bool {
	if req == nil {
		return false
	}

	return validContextRequired(req.RoomID, 256) &&
		validContextOptional(req.UserID, 256)
}

func validPreferenceRequest(req *memorytransport.PreferenceRequest) bool {
	return req != nil && validContextRequired(req.UserID, 256)
}

func validSetPreferenceRequest(req *memorytransport.SetPreferenceRequest) bool {
	return req != nil && validContextRequired(req.UserID, 256)
}

func validChatSettingsRequest(req *memorytransport.ChatSettingsRequest) bool {
	return req != nil && validContextRequired(req.UserID, 256)
}

func validSetChatSettingsRequest(req *memorytransport.SetChatSettingsRequest) bool {
	return req != nil && validContextRequired(req.UserID, 256)
}

func validContextRequired(value string, limit int) bool {
	trimmed := strings.TrimSpace(value)
	if trimmed == "" {
		return false
	}

	if limit <= 0 {
		return true
	}

	return utf8.RuneCountInString(trimmed) <= limit
}

func validContextOptional(value string, limit int) bool {
	if limit <= 0 {
		return true
	}

	return utf8.RuneCountInString(strings.TrimSpace(value)) <= limit
}
