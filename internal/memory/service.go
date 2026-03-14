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
	Search(ctx context.Context, scopeKey string, embedding []float32, opts SearchOptions) ([]SearchResult, error)
	Upsert(ctx context.Context, input UpsertInput) error
}

type serviceGemini interface {
	EmbedQuery(ctx context.Context, query string) ([]float32, error)
	ExtractMemories(ctx context.Context, input gemini.MemoryExtractionInput) ([]gemini.MemoryCandidate, error)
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

type CaptureInput struct {
	RoomID   string
	UserID   string
	ThreadID string
	Prompt   string
	Answer   string
	When     time.Time
}

func NewService(store *Store, geminiClient *gemini.Client, opts Options, logger *slog.Logger) *Service {
	return newService(store, geminiClient, opts, logger)
}

func newService(store serviceStore, geminiClient serviceGemini, opts Options, logger *slog.Logger) *Service {
	if logger == nil {
		logger = slog.Default()
	}
	if opts.ContextLimit < 1 {
		opts.ContextLimit = 1
	}
	search := SearchOptions{
		Limit:               opts.TopK,
		MinScore:            opts.MinScore,
		SemanticWeight:      opts.SemanticWeight,
		ImportanceWeight:    opts.ImportanceWeight,
		FreshnessWeight:     opts.FreshnessWeight,
		FreshnessHalfLife:   opts.FreshnessHalfLife,
		CandidateMultiplier: opts.CandidateMultiplier,
		HNSWEFSearch:        opts.HNSWEFSearch,
		HNSWIterativeScan:   opts.HNSWIterativeScan,
	}
	return &Service{
		store:        store,
		gemini:       geminiClient,
		search:       search.normalized(),
		contextLimit: opts.ContextLimit,
		scopeKey:     strings.TrimSpace(opts.ScopeOverride),
		validator:    opts.CandidateValidator,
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

	results, err := s.store.Search(ctx, scopeKey, queryEmbedding, search)
	if err != nil {
		return nil, nil, fmt.Errorf("search memory store: %w", err)
	}
	if len(results) == 0 {
		return nil, nil, nil
	}

	hits := make([]Hit, 0, len(results))
	records := make([]Record, 0, min(len(results), s.contextLimit))
	for i := range results {
		result := &results[i]
		hits = append(hits, Hit{ID: result.ID, Score: result.Score})
		if i >= s.contextLimit {
			continue
		}
		records = append(records, result.Record)
	}
	return hits, records, nil
}

func (s *Service) Capture(ctx context.Context, input CaptureInput) error {
	candidates, err := s.gemini.ExtractMemories(ctx, gemini.MemoryExtractionInput{
		RoomID:   input.RoomID,
		UserID:   input.UserID,
		ThreadID: input.ThreadID,
		Prompt:   input.Prompt,
		Answer:   input.Answer,
		When:     input.When,
	})
	if err != nil {
		return fmt.Errorf("extract memory candidates: %w", err)
	}
	if len(candidates) == 0 {
		return nil
	}

	scopeKey := LongTermScope(input.RoomID, input.UserID)
	var errs []error
	for i := range candidates {
		candidate := &candidates[i]
		title := strings.TrimSpace(candidate.Title)
		summary := strings.TrimSpace(candidate.Summary)
		body := strings.TrimSpace(candidate.Body)
		if title == "" || summary == "" || body == "" {
			continue
		}

		document := strings.TrimSpace(strings.Join([]string{
			title,
			summary,
			body,
		}, "\n"))
		if s.validator != nil {
			if err := s.validator.EnsureSafe(document); err != nil {
				if s.logger != nil {
					s.logger.Warn("skip suspicious memory candidate before upsert", slog.String("title", title), slog.Any("error", err))
				}
				continue
			}
		}

		embedding, err := s.gemini.EmbedDocument(ctx, title, document)
		if err != nil {
			errs = append(errs, fmt.Errorf("embed memory document for %q: %w", title, err))
			continue
		}

		upsert := UpsertInput{
			ScopeKey:   scopeKey,
			RoomID:     input.RoomID,
			UserID:     input.UserID,
			ThreadID:   input.ThreadID,
			Title:      title,
			Summary:    summary,
			Body:       body,
			Tags:       candidate.Tags,
			Importance: candidate.Importance,
			SourceKind: "chat_turn",
			EmbedModel: s.gemini.EmbeddingModel(),
			IndexModel: s.gemini.IndexModel(),
			Embedding:  embedding,
			CreatedAt:  input.When.UTC(),
		}
		if err := s.store.Upsert(ctx, upsert); err != nil {
			errs = append(errs, fmt.Errorf("upsert memory document for %q: %w", title, err))
		}
	}
	if len(errs) > 0 {
		return errors.Join(errs...)
	}
	return nil
}
