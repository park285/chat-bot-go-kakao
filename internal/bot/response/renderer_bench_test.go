package response

import (
	"path/filepath"
	"strings"
	"testing"
)

// 출처 라벨은 답변마다 출처 수 × 2회 이스케이프되므로 출처가 여러 개인 답변 렌더링을 잰다.
func BenchmarkRenderWithSources(b *testing.B) {
	labels, err := LoadLabelCatalogFromPath(filepath.Join("..", "..", "..", "configs", "ui_labels.yml"))
	if err != nil {
		b.Fatalf("LoadLabelCatalogFromPath() error = %v", err)
	}

	renderer, err := NewRendererFromPath(filepath.Join("..", "..", "..", "configs", "response_renderer.yml"), labels)
	if err != nil {
		b.Fatalf("NewRendererFromPath() error = %v", err)
	}

	resp := AssistantResponse{
		ResponseMode: ModeAnswer,
		AnswerBody:   "보호대가 도움이 될 수 있습니다. ([MedlinePlus](https://example.com/wrist)) 휴식도 필요합니다. ([Mayo Clinic](https://example.com/mayo))",
		SearchStatus: SearchStatusWebSearchUsed,
		Sources: []Source{
			{Title: "MedlinePlus", URL: "https://example.com/wrist"},
			{Title: "Mayo Clinic", URL: "https://example.com/mayo"},
			{Title: "Vertex [source]", URL: "https://example.com/vertex"},
			{Title: "손목 | 통증 관리", URL: "https://example.com/pain"},
			{Title: strings.Repeat("가", 20), URL: "https://docs.example.com/long"},
		},
	}
	ctx := RenderContext{Locale: "ko"}

	b.ReportAllocs()

	for b.Loop() {
		got, err := renderer.Render(&resp, ctx)
		if err != nil || got == "" {
			b.Fatalf("Render() = %q, %v", got, err)
		}
	}
}
