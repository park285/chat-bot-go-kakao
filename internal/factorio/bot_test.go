package factorio_test

import (
	"context"
	"errors"
	"log/slog"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/factorio"
)

type botHandleTestCase struct {
	name                string
	message             string
	embedding           []float32
	embedErr            error
	results             []factorio.SearchResult
	searchErr           error
	llmAnswer           string
	llmErr              error
	wantAnswer          string
	wantErrContains     string
	wantEmbedCalls      int
	wantSearchCalls     int
	wantCompleteCalls   int
	wantCompletePrompt  string
	wantCompleteMessage string
}

func TestParseFactorioCommand(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name      string
		raw       string
		wantQuery string
		wantOK    bool
	}{
		{name: "valid", raw: "!팩토리오  iron plate  ", wantQuery: "iron plate", wantOK: true},
		{name: "no space", raw: "!팩토리오iron plate", wantQuery: "", wantOK: false},
		{name: "empty query", raw: "!팩토리오    ", wantQuery: "", wantOK: false},
		{name: "other command", raw: "!질문 iron plate", wantQuery: "", wantOK: false},
		{name: "prefix only", raw: "!팩토리오 ", wantQuery: "", wantOK: false},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			gotQuery, gotOK := factorio.ParseFactorioCommand(tt.raw)
			assert.Equal(t, tt.wantQuery, gotQuery)
			assert.Equal(t, tt.wantOK, gotOK)
		})
	}
}

func TestBotHandle(t *testing.T) {
	t.Parallel()

	for _, tt := range botHandleTestCases() {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()
			runBotHandleTest(t, &tt)
		})
	}
}

func botHandleTestCases() []botHandleTestCase {
	return []botHandleTestCase{
		{
			name:      "normal answer",
			message:   "!팩토리오 iron plate",
			embedding: []float32{0.1, 0.2},
			results: []factorio.SearchResult{{
				Chunk: factorio.Chunk{SourceKey: "wiki:1", PageTitle: "Iron plate", Section: "Production", Content: "Smelt iron ore"},
				Score: 0.91,
			}},
			llmAnswer:           "철판은 제련으로 만듭니다.",
			wantAnswer:          "철판은 제련으로 만듭니다.",
			wantEmbedCalls:      1,
			wantSearchCalls:     1,
			wantCompleteCalls:   1,
			wantCompletePrompt:  "system [문서: Iron plate - Production]\nSmelt iron ore",
			wantCompleteMessage: "iron plate",
		},
		{
			name:            "no results",
			message:         "!팩토리오 copper plate",
			embedding:       []float32{0.3},
			results:         nil,
			wantAnswer:      "검색 결과가 없습니다.",
			wantEmbedCalls:  1,
			wantSearchCalls: 1,
		},
		{
			name:            "embed error",
			message:         "!팩토리오 gear",
			embedErr:        errors.New("embed failed"),
			wantAnswer:      "일시적인 오류가 발생했습니다.",
			wantErrContains: "embed factorio query",
			wantEmbedCalls:  1,
		},
		{
			name:                "llm error",
			message:             "!팩토리오 belt",
			embedding:           []float32{0.4},
			results:             []factorio.SearchResult{{Chunk: factorio.Chunk{SourceKey: "wiki:2", PageTitle: "Transport belt", Content: "Moves items"}, Score: 0.82}},
			llmErr:              errors.New("llm failed"),
			wantAnswer:          "일시적인 오류가 발생했습니다.",
			wantErrContains:     "complete factorio answer",
			wantEmbedCalls:      1,
			wantSearchCalls:     1,
			wantCompleteCalls:   1,
			wantCompletePrompt:  "system [문서: Transport belt]\nMoves items",
			wantCompleteMessage: "belt",
		},
		{
			name:            "not factorio command",
			message:         "!질문 iron plate",
			wantAnswer:      "",
			wantEmbedCalls:  0,
			wantSearchCalls: 0,
		},
	}
}

func runBotHandleTest(t *testing.T, tt *botHandleTestCase) {
	t.Helper()

	embedder := &mockBotEmbedder{embedding: tt.embedding, err: tt.embedErr}
	store := &mockBotStore{results: tt.results, err: tt.searchErr}
	llm := &mockBotLLM{answer: tt.llmAnswer, err: tt.llmErr}
	bot := factorio.NewBot(
		store,
		embedder,
		llm,
		factorio.SearchOptions{TopK: 3, MinScore: 0.5},
		"system {documents}",
		"검색 결과가 없습니다.",
		"일시적인 오류가 발생했습니다.",
		slog.Default(),
	)

	answer, err := bot.Handle(t.Context(), tt.message)

	assert.Equal(t, tt.wantAnswer, answer)
	assert.Equal(t, tt.wantEmbedCalls, embedder.calls)
	assert.Equal(t, tt.wantSearchCalls, store.calls)
	assert.Equal(t, tt.wantCompleteCalls, llm.calls)
	assertBotHandleError(t, err, tt.wantErrContains)
	assertBotHandleSearch(t, tt, store)
	assertBotHandleCompletion(t, tt, llm)
}

type mockBotEmbedder struct {
	embedding []float32
	err       error
	calls     int
}

func assertBotHandleError(t *testing.T, err error, wantErrContains string) {
	t.Helper()

	if wantErrContains == "" {
		require.NoError(t, err)

		return
	}

	require.ErrorContains(t, err, wantErrContains)
}

func assertBotHandleSearch(t *testing.T, tt *botHandleTestCase, store *mockBotStore) {
	t.Helper()

	if tt.wantSearchCalls == 0 {
		return
	}

	assert.Equal(t, tt.embedding, store.gotEmbedding)
	assert.Equal(t, factorio.SearchOptions{TopK: 3, MinScore: 0.5}, store.gotOpts)
}

func assertBotHandleCompletion(t *testing.T, tt *botHandleTestCase, llm *mockBotLLM) {
	t.Helper()

	if tt.wantCompleteCalls == 0 {
		return
	}

	assert.Equal(t, tt.wantCompletePrompt, llm.gotSystemPrompt)
	assert.Equal(t, tt.wantCompleteMessage, llm.gotUserMessage)
}

func (m *mockBotEmbedder) EmbedQuery(_ context.Context, _ string) ([]float32, error) {
	m.calls++

	if m.err != nil {
		return nil, m.err
	}

	return m.embedding, nil
}

type mockBotStore struct {
	results      []factorio.SearchResult
	err          error
	calls        int
	gotEmbedding []float32
	gotOpts      factorio.SearchOptions
}

func (m *mockBotStore) Search(_ context.Context, embedding []float32, opts factorio.SearchOptions) ([]factorio.SearchResult, error) {
	m.calls++

	m.gotEmbedding = append([]float32(nil), embedding...)
	m.gotOpts = opts

	if m.err != nil {
		return nil, m.err
	}

	return m.results, nil
}

type mockBotLLM struct {
	answer          string
	err             error
	calls           int
	gotSystemPrompt string
	gotUserMessage  string
}

func (m *mockBotLLM) Complete(_ context.Context, systemPrompt, userMessage string) (string, error) {
	m.calls++

	m.gotSystemPrompt = systemPrompt
	m.gotUserMessage = userMessage

	if m.err != nil {
		return "", m.err
	}

	return m.answer, nil
}
