package memory

import (
	"context"
	"fmt"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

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

	// 배치 실패 시 개별 호출로 폴백한다.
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
