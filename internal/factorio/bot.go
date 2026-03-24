package factorio

import (
	"context"
	"fmt"
	"log/slog"
	"strings"
)

const factorioCommandPrefix = "!팩토리오 "

// botEmbedder는 질의 임베딩을 생성한다.
type botEmbedder interface {
	EmbedQuery(ctx context.Context, query string) ([]float32, error)
}

// botStore는 임베딩 기반 문서 검색을 수행한다.
type botStore interface {
	Search(ctx context.Context, embedding []float32, opts SearchOptions) ([]SearchResult, error)
}

// botLLM은 최종 답변 생성을 담당한다.
type botLLM interface {
	Complete(ctx context.Context, systemPrompt, userMessage string) (string, error)
}

// Bot은 Factorio 질의 처리 흐름을 조합한다.
type Bot struct {
	store        botStore
	embedder     botEmbedder
	llm          botLLM
	searchOpts   SearchOptions
	systemPrompt string
	noResultsMsg string
	errorMsg     string
	logger       *slog.Logger
}

// NewBot은 Factorio 봇 핸들러를 생성한다.
func NewBot(
	store botStore,
	embedder botEmbedder,
	llm botLLM,
	searchOpts SearchOptions,
	systemPrompt, noResultsMsg, errorMsg string,
	logger *slog.Logger,
) *Bot {
	return &Bot{
		store:        store,
		embedder:     embedder,
		llm:          llm,
		searchOpts:   searchOpts,
		systemPrompt: systemPrompt,
		noResultsMsg: noResultsMsg,
		errorMsg:     errorMsg,
		logger:       logger,
	}
}

// ParseFactorioCommand는 Factorio 명령 접두사를 검사해 질의를 추출한다.
func ParseFactorioCommand(raw string) (string, bool) {
	if !strings.HasPrefix(raw, factorioCommandPrefix) {
		return "", false
	}

	query := strings.TrimSpace(strings.TrimPrefix(raw, factorioCommandPrefix))
	if query == "" {
		return "", false
	}

	return query, true
}

// Handle은 Factorio 명령을 검색과 LLM 답변으로 처리한다.
func (b *Bot) Handle(ctx context.Context, message string) (string, error) {
	query, ok := ParseFactorioCommand(message)
	if !ok {
		return "", nil
	}

	embedding, err := b.embedder.EmbedQuery(ctx, query)
	if err != nil {
		return b.errorMsg, fmt.Errorf("embed factorio query: %w", err)
	}

	results, err := b.store.Search(ctx, embedding, b.searchOpts)
	if err != nil {
		return b.errorMsg, fmt.Errorf("search factorio documents: %w", err)
	}

	if len(results) == 0 {
		return b.noResultsMsg, nil
	}

	systemPrompt := strings.Replace(b.systemPrompt, "{documents}", BuildDocumentBlock(results), 1)

	answer, err := b.llm.Complete(ctx, systemPrompt, query)
	if err != nil {
		return b.errorMsg, fmt.Errorf("complete factorio answer: %w", err)
	}

	return answer, nil
}
