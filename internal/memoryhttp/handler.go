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
	handler := h.handlerForPath(r.URL.Path)
	if handler == nil {
		w.WriteHeader(http.StatusNotFound)
		return
	}

	handler(w, r)
}

func (h *Handler) handlerForPath(path string) func(http.ResponseWriter, *http.Request) {
	switch path {
	case "/internal/memory/context":
		return h.serveContext
	case "/internal/memory/reset":
		return h.serveReset
	case "/internal/memory/preference/get":
		return h.serveGetPreference
	case "/internal/memory/preference/set":
		return h.serveSetPreference
	case "/internal/memory/chat-settings/get":
		return h.serveGetChatSettings
	case "/internal/memory/chat-settings/set":
		return h.serveSetChatSettings
	default:
		return nil
	}
}

func (h *Handler) serveContext(w http.ResponseWriter, r *http.Request) {
	if !h.acceptPost(w, r) {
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

func (h *Handler) serveReset(w http.ResponseWriter, r *http.Request) {
	serveMemoryAction(
		h, w, r,
		resetMemoryAction,
		validResetRequest,
		"memory reset unavailable",
		"roomId is required",
		"memory reset failed",
	)
}

func (h *Handler) serveGetPreference(w http.ResponseWriter, r *http.Request) {
	if !h.acceptPost(w, r) {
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
	if !h.acceptPost(w, r) {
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
	if !h.acceptPost(w, r) {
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

func (h *Handler) serveSetChatSettings(w http.ResponseWriter, r *http.Request) {
	serveMemoryAction(
		h, w, r,
		setChatSettingsAction,
		validSetChatSettingsRequest,
		"chat settings unavailable",
		"userId is required",
		"chat settings update failed",
	)
}

type memoryAction[Req, Resp any] func(context.Context, Req) (Resp, error)

type memoryActionFactory[Req, Resp any] func(ContextLoader) (memoryAction[Req, Resp], bool)

func serveMemoryAction[Req, Resp any](h *Handler, w http.ResponseWriter, r *http.Request, factory memoryActionFactory[Req, Resp], valid func(*Req) bool, unavailableMessage, invalidMessage, failedMessage string) {
	if !h.acceptPost(w, r) {
		return
	}

	action, ok := factory(h.loader)
	if !ok {
		writeJSON(w, http.StatusInternalServerError, map[string]any{"status": "error", "error": unavailableMessage})
		return
	}

	var req Req
	if status, err := jsonx.DecodeMemoryRequest(w, r, &req); err != nil {
		writeDecodeError(w, status)
		return
	}

	if !valid(&req) {
		writeJSON(w, http.StatusBadRequest, map[string]any{"status": "error", "error": invalidMessage})
		return
	}

	resp, err := action(r.Context(), req)
	if err != nil {
		writeJSON(w, http.StatusInternalServerError, map[string]any{"status": "error", "error": failedMessage})
		return
	}

	writeJSON(w, http.StatusOK, resp)
}

func resetMemoryAction(loader ContextLoader) (memoryAction[memorytransport.ResetRequest, memorytransport.ResetResponse], bool) {
	resetter, ok := loader.(MemoryResetter)
	if !ok {
		return nil, false
	}

	return resetter.ResetMemory, true
}

func setChatSettingsAction(loader ContextLoader) (memoryAction[memorytransport.SetChatSettingsRequest, memorytransport.ChatSettingsResponse], bool) {
	manager, ok := loader.(ChatSettingsManager)
	if !ok {
		return nil, false
	}

	return manager.SetChatSettings, true
}

func (h *Handler) acceptPost(w http.ResponseWriter, r *http.Request) bool {
	if r.Method != http.MethodPost {
		w.WriteHeader(http.StatusMethodNotAllowed)
		return false
	}

	if h.token != "" && !authorized(r, h.token) {
		w.WriteHeader(http.StatusUnauthorized)
		return false
	}

	return true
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
	jsonx.WriteResponse(w, status, payload, func(err error) {
		slog.Error("encode memory json response", "error", err)
	})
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
