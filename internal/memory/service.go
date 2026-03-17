package memory

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

type serviceStore interface {
	SearchCandidates(ctx context.Context, scopeKey string, embedding []float32, opts any) ([]Hit, error)
	LoadRecords(ctx context.Context, ids []string) ([]Record, error)
	Upsert(ctx context.Context, input any) error
}

type serviceGemini interface {
	EmbedQuery(ctx context.Context, query string) ([]float32, error)
	ExtractMemories(ctx context.Context, input *gemini.MemoryExtractionInput) ([]gemini.MemoryCandidate, error)
	EmbedDocument(ctx context.Context, title, text string) ([]float32, error)
	EmbeddingModel() string
	IndexModel() string
}

type safetyValidator interface {
	EnsureSafe(input string) error
}

type Options struct {
	TopK                int
	MinScore            float64
	ContextLimit        int
	ScopeOverride       string
	SemanticWeight      float64
	ImportanceWeight    float64
	FreshnessWeight     float64
	FreshnessHalfLife   time.Duration
	CandidateMultiplier int
	HNSWEFSearch        int
	HNSWIterativeScan   string
	CandidateValidator  safetyValidator
}

type Service struct {
	store        serviceStore
	gemini       serviceGemini
	search       SearchOptions
	contextLimit int
	scopeKey     string
	validator    safetyValidator
	logger       *slog.Logger
}

type geminiServiceAdapter struct {
	client *gemini.Client
}

func (a geminiServiceAdapter) EmbedQuery(ctx context.Context, query string) ([]float32, error) {
	embedding, err := a.client.EmbedQuery(ctx, query)
	if err != nil {
		return nil, fmt.Errorf("embed query with gemini client: %w", err)
	}

	return embedding, nil
}

func (a geminiServiceAdapter) ExtractMemories(ctx context.Context, input *gemini.MemoryExtractionInput) ([]gemini.MemoryCandidate, error) {
	var resolvedInput gemini.MemoryExtractionInput

	if input != nil {
		resolvedInput = *input
	}

	candidates, err := a.client.ExtractMemories(ctx, resolvedInput)
	if err != nil {
		return nil, fmt.Errorf("extract memories with gemini client: %w", err)
	}

	return candidates, nil
}

func (a geminiServiceAdapter) EmbedDocument(ctx context.Context, title, text string) ([]float32, error) {
	embedding, err := a.client.EmbedDocument(ctx, title, text)
	if err != nil {
		return nil, fmt.Errorf("embed document with gemini client: %w", err)
	}

	return embedding, nil
}

func (a geminiServiceAdapter) EmbeddingModel() string {
	return a.client.EmbeddingModel()
}

func (a geminiServiceAdapter) IndexModel() string {
	return a.client.IndexModel()
}

type CaptureInput struct {
	RoomID   string
	UserID   string
	ThreadID string
	Prompt   string
	Answer   string
	When     time.Time
}

func NewService(store *Store, geminiClient *gemini.Client, opts any, logger *slog.Logger) *Service {
	return newService(store, geminiServiceAdapter{client: geminiClient}, opts, logger)
}

func newService(store serviceStore, geminiClient serviceGemini, opts any, logger *slog.Logger) *Service {
	if logger == nil {
		logger = slog.Default()
	}

	resolvedOpts := resolveServiceOptions(opts)

	if resolvedOpts.ContextLimit < 1 {
		resolvedOpts.ContextLimit = 1
	}

	search := SearchOptions{
		Limit:               resolvedOpts.TopK,
		MinScore:            resolvedOpts.MinScore,
		SemanticWeight:      resolvedOpts.SemanticWeight,
		ImportanceWeight:    resolvedOpts.ImportanceWeight,
		FreshnessWeight:     resolvedOpts.FreshnessWeight,
		FreshnessHalfLife:   resolvedOpts.FreshnessHalfLife,
		CandidateMultiplier: resolvedOpts.CandidateMultiplier,
		HNSWEFSearch:        resolvedOpts.HNSWEFSearch,
		HNSWIterativeScan:   resolvedOpts.HNSWIterativeScan,
	}

	return &Service{
		store:        store,
		gemini:       geminiClient,
		search:       search.normalized(),
		contextLimit: resolvedOpts.ContextLimit,
		scopeKey:     strings.TrimSpace(resolvedOpts.ScopeOverride),
		validator:    resolvedOpts.CandidateValidator,
		logger:       logger,
	}
}

func (s *Service) Retrieve(ctx context.Context, roomID, userID, query string) ([]Hit, []Record, error) {
	scopeKey := s.scopeKey
	if scopeKey == "" {
		scopeKey = LongTermScope(roomID, userID)
	}

	queryEmbedding, err := s.gemini.EmbedQuery(ctx, query)
	if err != nil {
		return nil, nil, fmt.Errorf("embed memory query: %w", err)
	}

	search := s.search

	search.Now = time.Now().UTC()

	hits, err := s.store.SearchCandidates(ctx, scopeKey, queryEmbedding, search)
	if err != nil {
		return nil, nil, fmt.Errorf("search memory store: %w", err)
	}

	if len(hits) == 0 {
		return nil, nil, nil
	}

	recordIDs := make([]string, 0, min(len(hits), s.contextLimit))
	for i := 0; i < len(hits) && i < s.contextLimit; i++ {
		recordIDs = append(recordIDs, hits[i].ID)
	}

	records, err := s.store.LoadRecords(ctx, recordIDs)
	if err != nil {
		return nil, nil, fmt.Errorf("load memory records: %w", err)
	}

	if s.logger != nil {
		s.logger.Debug("memory_retrieved", slog.String("scope", scopeKey), slog.Int("hits", len(hits)), slog.Int("records", len(records)))
	}

	return hits, records, nil
}

func (s *Service) Capture(ctx context.Context, input ...CaptureInput) error {
	captureInput := resolveCaptureInput(input)

	candidates, err := s.gemini.ExtractMemories(ctx, &gemini.MemoryExtractionInput{
		RoomID:   captureInput.RoomID,
		UserID:   captureInput.UserID,
		ThreadID: captureInput.ThreadID,
		Prompt:   captureInput.Prompt,
		Answer:   captureInput.Answer,
		When:     captureInput.When,
	})
	if err != nil {
		return fmt.Errorf("extract memory candidates: %w", err)
	}

	if len(candidates) == 0 {
		return nil
	}

	scopeKey := LongTermScope(captureInput.RoomID, captureInput.UserID)
	stored, errs := s.captureCandidates(ctx, &captureInput, scopeKey, candidates)

	if s.logger != nil && stored > 0 {
		s.logger.Info("memory_captured", slog.String("scope", scopeKey), slog.String("room", captureInput.RoomID), slog.String("user_id", captureInput.UserID), slog.Int("candidates", len(candidates)), slog.Int("stored", stored))
	}

	if len(errs) > 0 {
		return errors.Join(errs...)
	}

	return nil
}

func (s *Service) captureCandidates(ctx context.Context, input *CaptureInput, scopeKey string, candidates []gemini.MemoryCandidate) (int, []error) {
	var errs []error

	stored := 0

	for i := range candidates {
		ok, err := s.captureCandidate(ctx, input, scopeKey, &candidates[i])
		if err != nil {
			errs = append(errs, err)
			continue
		}

		if ok {
			stored++
		}
	}

	return stored, errs
}

func (s *Service) captureCandidate(ctx context.Context, input *CaptureInput, scopeKey string, candidate *gemini.MemoryCandidate) (bool, error) {
	normalized := normalizeCapturedCandidate(candidate)
	if !normalized.ok {
		return false, nil
	}

	document := strings.TrimSpace(strings.Join([]string{normalized.title, normalized.summary, normalized.body}, "\n"))
	if s.blockedCapturedCandidate(document, normalized.title) {
		return false, nil
	}

	embedding, err := s.gemini.EmbedDocument(ctx, normalized.title, document)
	if err != nil {
		return false, fmt.Errorf("embed memory document for %q: %w", normalized.title, err)
	}

	upsert := UpsertInput{
		ScopeKey:   scopeKey,
		RoomID:     input.RoomID,
		UserID:     input.UserID,
		ThreadID:   input.ThreadID,
		Title:      normalized.title,
		Summary:    normalized.summary,
		Body:       normalized.body,
		Tags:       candidate.Tags,
		Importance: candidate.Importance,
		SourceKind: "chat_turn",
		EmbedModel: s.gemini.EmbeddingModel(),
		IndexModel: s.gemini.IndexModel(),
		Embedding:  embedding,
		CreatedAt:  input.When.UTC(),
	}
	if err := s.store.Upsert(ctx, upsert); err != nil {
		return false, fmt.Errorf("upsert memory document for %q: %w", normalized.title, err)
	}

	return true, nil
}

type normalizedCapturedCandidate struct {
	title   string
	summary string
	body    string
	ok      bool
}

func normalizeCapturedCandidate(candidate *gemini.MemoryCandidate) normalizedCapturedCandidate {
	if candidate == nil {
		return normalizedCapturedCandidate{}
	}

	title := strings.TrimSpace(candidate.Title)
	summary := strings.TrimSpace(candidate.Summary)

	body := strings.TrimSpace(candidate.Body)
	if title == "" || summary == "" || body == "" {
		return normalizedCapturedCandidate{}
	}

	return normalizedCapturedCandidate{title: title, summary: summary, body: body, ok: true}
}

func (s *Service) blockedCapturedCandidate(document, title string) bool {
	if s.validator == nil {
		return false
	}

	if err := s.validator.EnsureSafe(document); err != nil {
		if s.logger != nil {
			s.logger.Warn("memory_candidate_blocked", slog.String("title", title), slog.Any("error", err))
		}

		return true
	}

	return false
}

func resolveServiceOptions(raw any) Options {
	switch typed := raw.(type) {
	case nil:
		return Options{}
	case Options:
		return typed
	case *Options:
		if typed == nil {
			return Options{}
		}

		return *typed
	default:
		panic(fmt.Sprintf("memory service options must be memory.Options or *memory.Options, got %T", raw))
	}
}

func resolveCaptureInput(input []CaptureInput) CaptureInput {
	if len(input) == 0 {
		return CaptureInput{}
	}

	return input[0]
}
