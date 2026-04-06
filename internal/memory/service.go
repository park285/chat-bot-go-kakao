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
	SearchCandidates(ctx context.Context, scopeKey string, embedding []float32, opts SearchOptions) ([]Hit, error)
	LoadRecords(ctx context.Context, ids []string) ([]Record, error)
	Upsert(ctx context.Context, input *UpsertInput) error
}

//nolint:interfacebloat // 서비스 경계에서 retrieval/capture/model 메타데이터를 함께 사용한다.
type serviceGemini interface {
	EmbedQuery(ctx context.Context, query string) ([]float32, error)
	ExtractMemories(ctx context.Context, input *gemini.MemoryExtractionInput) ([]gemini.MemoryCandidate, error)
	EmbedDocument(ctx context.Context, title, text string) ([]float32, error)
	BatchEmbedDocuments(ctx context.Context, docs []gemini.BatchEmbedInput) ([][]float32, error)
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

func (a geminiServiceAdapter) BatchEmbedDocuments(ctx context.Context, docs []gemini.BatchEmbedInput) ([][]float32, error) {
	embeddings, err := a.client.BatchEmbedDocuments(ctx, docs)
	if err != nil {
		return nil, fmt.Errorf("batch embed documents with gemini client: %w", err)
	}

	return embeddings, nil
}

func (a geminiServiceAdapter) EmbeddingModel() string {
	return a.client.EmbeddingModel()
}

func (a geminiServiceAdapter) IndexModel() string {
	return a.client.IndexModel()
}

type CaptureInput struct {
	CaptureID   string
	RoomID      string
	UserID      string
	ThreadID    string
	Prompt      string
	Answer      string
	ModelAnswer string
	Model       string
	When        time.Time
}

type preparedCandidate struct {
	index    int
	title    string
	summary  string
	body     string
	document string
}

func NewService(store *Store, geminiClient *gemini.Client, opts *Options, logger *slog.Logger) *Service {
	return newService(store, geminiServiceAdapter{client: geminiClient}, opts, logger)
}

func newService(store serviceStore, geminiClient serviceGemini, opts *Options, logger *slog.Logger) *Service {
	if logger == nil {
		logger = slog.Default()
	}

	resolvedOpts := Options{}

	if opts != nil {
		resolvedOpts = *opts
	}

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
	prepared := s.prepareCandidates(candidates)
	if len(prepared) == 0 {
		return 0, nil
	}

	embeddings, err := s.batchEmbedPrepared(ctx, prepared)
	if err != nil {
		return 0, []error{err}
	}

	return s.upsertPrepared(ctx, input, scopeKey, candidates, prepared, embeddings)
}

func (s *Service) prepareCandidates(candidates []gemini.MemoryCandidate) []preparedCandidate {
	prepared := make([]preparedCandidate, 0, len(candidates))
	for i := range candidates {
		normalized := normalizeCapturedCandidate(&candidates[i])
		if !normalized.ok {
			continue
		}

		document := strings.TrimSpace(strings.Join([]string{normalized.title, normalized.summary, normalized.body}, "\n"))
		if s.blockedCapturedCandidate(document, normalized.title) {
			continue
		}

		prepared = append(prepared, preparedCandidate{
			index:    i,
			title:    normalized.title,
			summary:  normalized.summary,
			body:     normalized.body,
			document: document,
		})
	}

	return prepared
}

func (s *Service) batchEmbedPrepared(ctx context.Context, prepared []preparedCandidate) ([][]float32, error) {
	docs := make([]gemini.BatchEmbedInput, 0, len(prepared))
	for _, candidate := range prepared {
		docs = append(docs, gemini.BatchEmbedInput{
			Title: candidate.title,
			Text:  candidate.document,
		})
	}

	embeddings, err := s.gemini.BatchEmbedDocuments(ctx, docs)
	if err == nil && len(embeddings) == len(prepared) {
		return embeddings, nil
	}

	// 배치 실패 시 개별 호출로 폴백
	if s.logger != nil {
		if err != nil {
			s.logger.Warn("batch_embed_api_error_falling_back_to_individual",
				slog.Any("error", err),
				slog.Int("count", len(prepared)),
			)
		} else {
			s.logger.Warn("batch_embed_count_mismatch_falling_back_to_individual",
				slog.Int("got", len(embeddings)),
				slog.Int("want", len(prepared)),
			)
		}
	}

	return s.embedPreparedIndividually(ctx, prepared) //nolint:wrapcheck // 동일 패키지 내부 메서드; 에러는 내부에서 래핑됨
}

func (s *Service) embedPreparedIndividually(ctx context.Context, prepared []preparedCandidate) ([][]float32, error) {
	embeddings := make([][]float32, 0, len(prepared))

	for _, c := range prepared {
		vec, embedErr := s.gemini.EmbedDocument(ctx, c.title, c.document)
		if embedErr != nil {
			return nil, fmt.Errorf("individual embed fallback for %q: %w", c.title, embedErr)
		}

		embeddings = append(embeddings, vec)
	}

	return embeddings, nil
}

func (s *Service) upsertPrepared(
	ctx context.Context,
	input *CaptureInput,
	scopeKey string,
	candidates []gemini.MemoryCandidate,
	prepared []preparedCandidate,
	embeddings [][]float32,
) (int, []error) {
	var errs []error

	stored := 0

	for i, candidate := range prepared {
		upsert := UpsertInput{
			ScopeKey:   scopeKey,
			RoomID:     input.RoomID,
			UserID:     input.UserID,
			ThreadID:   input.ThreadID,
			Title:      candidate.title,
			Summary:    candidate.summary,
			Body:       candidate.body,
			Tags:       candidates[candidate.index].Tags,
			Importance: candidates[candidate.index].Importance,
			SourceKind: "chat_turn",
			EmbedModel: s.gemini.EmbeddingModel(),
			IndexModel: s.gemini.IndexModel(),
			Embedding:  embeddings[i],
			CreatedAt:  input.When.UTC(),
		}
		if err := s.store.Upsert(ctx, &upsert); err != nil {
			errs = append(errs, fmt.Errorf("upsert memory document for %q: %w", candidate.title, err))
			continue
		}

		stored++
	}

	return stored, errs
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

func resolveCaptureInput(input []CaptureInput) CaptureInput {
	if len(input) == 0 {
		return CaptureInput{}
	}

	return input[0]
}
