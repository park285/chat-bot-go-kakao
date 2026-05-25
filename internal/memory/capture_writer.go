package memory

import (
	"context"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

const captureTypeChatTurn = "chat_turn"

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
			SourceKind: captureTypeChatTurn,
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
