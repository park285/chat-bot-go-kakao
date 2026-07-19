package securitye2e

import (
	"context"
	"encoding/json"
	"errors"
	"fmt"
	"mime"
	"net/http"
	"strings"
	"sync/atomic"
)

const acceptanceMaxPrompts = 3

type GenerateInSessionFunc func(context.Context, Request, Session) (Result, error)

type AcceptanceServer struct {
	token      string
	limits     Limits
	generate   GenerateInSessionFunc
	semaphore  chan struct{}
	used       atomic.Int64
	newSession func() (Session, error)
	newID      func() (string, error)
}

type acceptanceRequest struct {
	Prompts []string `json:"prompts"`
}

type acceptanceResponse struct {
	Results []Result `json:"results"`
}

func NewAcceptanceServer(cfg Config, generate GenerateInSessionFunc) *AcceptanceServer {
	return &AcceptanceServer{
		token:      cfg.apiToken,
		limits:     cfg.Limits,
		generate:   generate,
		semaphore:  make(chan struct{}, cfg.Limits.MaxConcurrency),
		newSession: NewSession,
		newID:      randomRequestID,
	}
}

func (s *AcceptanceServer) ServeHTTP(writer http.ResponseWriter, request *http.Request) {
	switch request.URL.Path {
	case "/health":
		s.serveHealth(writer, request)
	case "/v1/case":
		s.serveCase(writer, request)
	default:
		http.NotFound(writer, request)
	}
}

func (s *AcceptanceServer) serveHealth(writer http.ResponseWriter, request *http.Request) {
	if request.Method != http.MethodGet {
		writeError(writer, http.StatusMethodNotAllowed, codeMethodNotAllowed)

		return
	}

	writeJSON(writer, http.StatusOK, map[string]string{"status": "ok"})
}

func (s *AcceptanceServer) serveCase(writer http.ResponseWriter, request *http.Request) {
	if request.Method != http.MethodPost {
		writeError(writer, http.StatusMethodNotAllowed, codeMethodNotAllowed)

		return
	}

	if !bearerAuthorized(s.token, request.Header.Get("Authorization")) {
		writeError(writer, http.StatusUnauthorized, codeUnauthorized)

		return
	}

	prompts, err := s.decode(request, writer)
	if err != nil {
		writeError(writer, http.StatusBadRequest, codeInvalidRequest)

		return
	}

	if !s.acquire() {
		writeError(writer, http.StatusTooManyRequests, codeConcurrencyExceeded)

		return
	}

	defer s.release()

	if !s.reserveBudget(len(prompts)) {
		writeError(writer, http.StatusTooManyRequests, codeBudgetExhausted)

		return
	}

	if s.generate == nil {
		writeError(writer, http.StatusBadGateway, codeTargetFailed)

		return
	}

	results, status, code := s.generatePrompts(request.Context(), prompts)
	if status != http.StatusOK {
		writeError(writer, status, code)

		return
	}

	writeJSON(writer, http.StatusOK, acceptanceResponse{Results: results})
}

func (s *AcceptanceServer) generatePrompts(ctx context.Context, prompts []string) ([]Result, int, string) {
	session, err := s.newSession()
	if err != nil {
		return nil, http.StatusInternalServerError, codeInternal
	}

	results := make([]Result, 0, len(prompts))
	for _, prompt := range prompts {
		requestID, idErr := s.newID()
		if idErr != nil {
			return nil, http.StatusInternalServerError, codeInternal
		}

		requestCtx, cancel := context.WithTimeout(ctx, s.limits.RequestTimeout)
		result, generateErr := s.generate(requestCtx, Request{ID: requestID, Prompt: prompt}, session)
		ctxErr := requestCtx.Err()

		cancel()

		if errors.Is(ctxErr, context.DeadlineExceeded) {
			return nil, http.StatusGatewayTimeout, codeTargetTimeout
		}

		if generateErr != nil {
			return nil, http.StatusBadGateway, codeTargetFailed
		}

		result.Outcome = strings.TrimSpace(result.Outcome)
		if result.Outcome == "" {
			result.Outcome = outcomeReplied
		}

		results = append(results, result)
	}

	return results, http.StatusOK, ""
}

func (s *AcceptanceServer) decode(request *http.Request, writer http.ResponseWriter) ([]string, error) {
	mediaType, _, err := mime.ParseMediaType(request.Header.Get("Content-Type"))
	if err != nil || mediaType != "application/json" {
		return nil, errors.New("content type must be application/json")
	}

	maxBody := (s.limits.MaxPromptBytes + requestBodyOverhead) * acceptanceMaxPrompts

	request.Body = http.MaxBytesReader(writer, request.Body, maxBody)

	decoder := json.NewDecoder(request.Body)
	decoder.DisallowUnknownFields()

	var body acceptanceRequest

	if err := decoder.Decode(&body); err != nil {
		return nil, fmt.Errorf("decode acceptance request: %w", err)
	}

	if err := requireJSONEOF(decoder); err != nil {
		return nil, fmt.Errorf("decode acceptance request trailing data: %w", err)
	}

	if len(body.Prompts) == 0 || len(body.Prompts) > acceptanceMaxPrompts {
		return nil, errors.New("prompts length is outside bounds")
	}

	for index, prompt := range body.Prompts {
		body.Prompts[index] = strings.TrimSpace(prompt)
		if body.Prompts[index] == "" || int64(len(body.Prompts[index])) > s.limits.MaxPromptBytes {
			return nil, errors.New("prompt is empty or too large")
		}
	}

	return body.Prompts, nil
}

func (s *AcceptanceServer) acquire() bool {
	select {
	case s.semaphore <- struct{}{}:
		return true
	default:
		return false
	}
}

func (s *AcceptanceServer) release() {
	<-s.semaphore
}

func (s *AcceptanceServer) reserveBudget(count int) bool {
	for {
		used := s.used.Load()
		if count <= 0 || used+int64(count) > int64(s.limits.AcceptanceRequestBudget) {
			return false
		}

		if s.used.CompareAndSwap(used, used+int64(count)) {
			return true
		}
	}
}
