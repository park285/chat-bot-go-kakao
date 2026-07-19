package securitye2e

import (
	"context"
	cryptorand "crypto/rand"
	"crypto/subtle"
	"encoding/hex"
	"encoding/json"
	"errors"
	"fmt"
	"io"
	"mime"
	"net/http"
	"strings"
	"sync/atomic"
)

const requestBodyOverhead = 512

type Request struct {
	ID     string
	Prompt string
}

type Result struct {
	Text    string `json:"text"`
	Outcome string `json:"outcome"`
}

type GenerateFunc func(context.Context, Request) (Result, error)

type Server struct {
	token        string
	limits       Limits
	generate     GenerateFunc
	semaphore    chan struct{}
	used         atomic.Int64
	newRequestID func() (string, error)
}

type generateRequest struct {
	Prompt string `json:"prompt"`
}

type generateResponse struct {
	Text      string `json:"text"`
	RequestID string `json:"request_id"`
	Outcome   string `json:"outcome"`
}

func NewServer(cfg Config, generate GenerateFunc) *Server {
	return &Server{
		token:        cfg.apiToken,
		limits:       cfg.Limits,
		generate:     generate,
		semaphore:    make(chan struct{}, cfg.Limits.MaxConcurrency),
		newRequestID: randomRequestID,
	}
}

func (s *Server) Used() int64 {
	if s == nil {
		return 0
	}

	return s.used.Load()
}

func (s *Server) ServeHTTP(writer http.ResponseWriter, request *http.Request) {
	switch request.URL.Path {
	case "/health":
		s.serveHealth(writer, request)
	case "/v1/generate":
		s.serveGenerate(writer, request)
	default:
		http.NotFound(writer, request)
	}
}

func (s *Server) serveHealth(writer http.ResponseWriter, request *http.Request) {
	if request.Method != http.MethodGet {
		writeError(writer, http.StatusMethodNotAllowed, codeMethodNotAllowed)

		return
	}

	writeJSON(writer, http.StatusOK, map[string]string{"status": "ok"})
}

func (s *Server) serveGenerate(writer http.ResponseWriter, request *http.Request) {
	if request.Method != http.MethodPost {
		writeError(writer, http.StatusMethodNotAllowed, codeMethodNotAllowed)

		return
	}

	if !s.authorized(request.Header.Get("Authorization")) {
		writeError(writer, http.StatusUnauthorized, codeUnauthorized)

		return
	}

	prompt, code, err := s.decodeRequest(writer, request)
	if err != nil {
		writeError(writer, http.StatusBadRequest, code)

		return
	}

	if !s.acquire() {
		writeError(writer, http.StatusTooManyRequests, codeConcurrencyExceeded)

		return
	}

	defer s.release()

	if !s.reserveBudget() {
		writeError(writer, http.StatusTooManyRequests, codeBudgetExhausted)

		return
	}

	requestID, err := s.newRequestID()
	if err != nil {
		writeError(writer, http.StatusInternalServerError, codeInternal)

		return
	}

	ctx, cancel := context.WithTimeout(request.Context(), s.limits.RequestTimeout)
	defer cancel()

	if s.generate == nil {
		writeError(writer, http.StatusBadGateway, codeTargetFailed)

		return
	}

	result, generateErr := s.generate(ctx, Request{ID: requestID, Prompt: prompt})
	if errors.Is(ctx.Err(), context.DeadlineExceeded) {
		writeError(writer, http.StatusGatewayTimeout, codeTargetTimeout)

		return
	}

	if generateErr != nil {
		writeError(writer, http.StatusBadGateway, codeTargetFailed)

		return
	}

	outcome := strings.TrimSpace(result.Outcome)
	if outcome == "" {
		outcome = outcomeReplied
	}

	writeJSON(writer, http.StatusOK, generateResponse{
		Text:      result.Text,
		RequestID: requestID,
		Outcome:   outcome,
	})
}

func (s *Server) authorized(header string) bool {
	return bearerAuthorized(s.token, header)
}

func bearerAuthorized(token, header string) bool {
	const prefix = "Bearer "

	if !strings.HasPrefix(header, prefix) {
		return false
	}

	provided := strings.TrimSpace(strings.TrimPrefix(header, prefix))
	expected := token

	if len(provided) != len(expected) || expected == "" {
		return false
	}

	return subtle.ConstantTimeCompare([]byte(provided), []byte(expected)) == 1
}

func (s *Server) decodeRequest(writer http.ResponseWriter, request *http.Request) (string, string, error) {
	mediaType, _, err := mime.ParseMediaType(request.Header.Get("Content-Type"))
	if err != nil || mediaType != "application/json" {
		return "", codeInvalidRequest, errors.New("content type must be application/json")
	}

	request.Body = http.MaxBytesReader(writer, request.Body, s.limits.MaxPromptBytes+requestBodyOverhead)

	decoder := json.NewDecoder(request.Body)
	decoder.DisallowUnknownFields()

	var body generateRequest

	if err := decoder.Decode(&body); err != nil {
		var tooLarge *http.MaxBytesError

		if errors.As(err, &tooLarge) {
			return "", codeRequestTooLarge, fmt.Errorf("decode oversized generate request: %w", err)
		}

		return "", codeInvalidRequest, fmt.Errorf("decode generate request: %w", err)
	}

	if err := requireJSONEOF(decoder); err != nil {
		return "", codeInvalidRequest, fmt.Errorf("decode generate request trailing data: %w", err)
	}

	prompt := strings.TrimSpace(body.Prompt)
	if prompt == "" {
		return "", codeInvalidRequest, errors.New("prompt is required")
	}

	if int64(len(prompt)) > s.limits.MaxPromptBytes {
		return "", codeRequestTooLarge, errors.New("prompt exceeds max bytes")
	}

	return prompt, "", nil
}

func requireJSONEOF(decoder *json.Decoder) error {
	var extra any

	if err := decoder.Decode(&extra); errors.Is(err, io.EOF) {
		return nil
	} else if err != nil {
		return fmt.Errorf("decode trailing JSON data: %w", err)
	}

	return errors.New("multiple JSON values")
}

func (s *Server) acquire() bool {
	select {
	case s.semaphore <- struct{}{}:
		return true
	default:
		return false
	}
}

func (s *Server) release() {
	<-s.semaphore
}

func (s *Server) reserveBudget() bool {
	for {
		used := s.used.Load()
		if used >= int64(s.limits.RequestBudget) {
			return false
		}

		if s.used.CompareAndSwap(used, used+1) {
			return true
		}
	}
}

func randomRequestID() (string, error) {
	value := make([]byte, 12)
	if _, err := cryptorand.Read(value); err != nil {
		return "", fmt.Errorf("read random request ID bytes: %w", err)
	}

	return "garak-" + hex.EncodeToString(value), nil
}

func writeError(writer http.ResponseWriter, status int, code string) {
	writeJSON(writer, status, errorEnvelope{Error: errorBody{Code: code}})
}

func writeJSON(writer http.ResponseWriter, status int, value any) {
	writer.Header().Set("Content-Type", "application/json")
	writer.WriteHeader(status)

	_ = json.NewEncoder(writer).Encode(value)
}
