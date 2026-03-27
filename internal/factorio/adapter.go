package factorio

import (
	"context"
	"errors"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

// CLIProxyAdapter는 CLIProxy 클라이언트를 botLLM 인터페이스에 맞춘다.
type CLIProxyAdapter struct {
	client *cliproxy.Client
	model  string
}

// NewCLIProxyAdapter는 CLIProxy 어댑터를 생성한다.
func NewCLIProxyAdapter(client *cliproxy.Client, model string) *CLIProxyAdapter {
	return &CLIProxyAdapter{client: client, model: model}
}

// Complete는 시스템 프롬프트와 사용자 메시지로 답변을 생성한다.
func (a *CLIProxyAdapter) Complete(ctx context.Context, systemPrompt, userMessage string) (string, error) {
	if a == nil || a.client == nil {
		return "", errors.New("cliproxy adapter client is nil")
	}

	response, err := a.client.Complete(ctx, cliproxy.CompletionRequest{
		Messages: []cliproxy.Message{
			{Role: "system", Content: systemPrompt},
			{Role: "user", Content: userMessage},
		},
	})
	if err != nil {
		return "", fmt.Errorf("complete with cliproxy client: %w", err)
	}

	return response, nil
}

// GeminiAdapter는 Gemini 클라이언트를 Factorio 임베딩 인터페이스에 맞춘다.
type GeminiAdapter struct {
	client *gemini.Client
}

// NewGeminiAdapter는 Gemini 어댑터를 생성한다.
func NewGeminiAdapter(client *gemini.Client) *GeminiAdapter {
	return &GeminiAdapter{client: client}
}

// EmbedQuery는 질의 텍스트를 임베딩한다.
func (a *GeminiAdapter) EmbedQuery(ctx context.Context, query string) ([]float32, error) {
	if a == nil || a.client == nil {
		return nil, errors.New("gemini adapter client is nil")
	}

	embedding, err := a.client.EmbedQuery(ctx, query)
	if err != nil {
		return nil, fmt.Errorf("embed query with gemini client: %w", err)
	}

	return embedding, nil
}

// EmbedDocument는 문서 제목과 본문을 임베딩한다.
func (a *GeminiAdapter) EmbedDocument(ctx context.Context, title, text string) ([]float32, error) {
	if a == nil || a.client == nil {
		return nil, errors.New("gemini adapter client is nil")
	}

	embedding, err := a.client.EmbedDocument(ctx, title, text)
	if err != nil {
		return nil, fmt.Errorf("embed document with gemini client: %w", err)
	}

	return embedding, nil
}

// BatchEmbedDocuments는 여러 문서를 일괄 임베딩한다.
func (a *GeminiAdapter) BatchEmbedDocuments(ctx context.Context, docs []EmbedInput) ([][]float32, error) {
	if a == nil || a.client == nil {
		return nil, errors.New("gemini adapter client is nil")
	}

	embeddings, err := a.client.BatchEmbedDocuments(ctx, toGeminiBatchEmbedInputs(docs))
	if err != nil {
		return nil, fmt.Errorf("batch embed documents with gemini client: %w", err)
	}

	return embeddings, nil
}

// EmbeddingModel은 현재 임베딩 모델 이름을 반환한다.
func (a *GeminiAdapter) EmbeddingModel() string {
	if a == nil || a.client == nil {
		return ""
	}

	return a.client.EmbeddingModel()
}

func toGeminiBatchEmbedInputs(docs []EmbedInput) []gemini.BatchEmbedInput {
	inputs := make([]gemini.BatchEmbedInput, 0, len(docs))
	for _, doc := range docs {
		inputs = append(inputs, gemini.BatchEmbedInput{
			Title: doc.Title,
			Text:  doc.Text,
		})
	}

	return inputs
}
