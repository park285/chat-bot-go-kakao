package factorio_test

import (
	"testing"

	"github.com/stretchr/testify/assert"

	"github.com/kapu/chat-bot-go-kakao/internal/factorio"
)

func TestBuildDocumentBlock(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name    string
		results []factorio.SearchResult
		want    string
	}{
		{name: "empty", results: nil, want: ""},
		{
			name: "single chunk",
			results: []factorio.SearchResult{
				{Chunk: factorio.Chunk{PageTitle: "Iron plate", Section: "Production", Content: "Smelting"}, Score: 0.85},
			},
			want: "[문서: Iron plate - Production]\nSmelting",
		},
		{
			name: "no section",
			results: []factorio.SearchResult{
				{Chunk: factorio.Chunk{PageTitle: "Iron plate", Content: "General info"}, Score: 0.85},
			},
			want: "[문서: Iron plate]\nGeneral info",
		},
		{
			name: "collapse same source_key by chunk_index",
			results: []factorio.SearchResult{
				{Chunk: factorio.Chunk{SourceKey: "wiki:123", PageTitle: "Iron plate", Section: "Production", ChunkIndex: 1, Content: "Part 2"}, Score: 0.8},
				{Chunk: factorio.Chunk{SourceKey: "wiki:123", PageTitle: "Iron plate", Section: "Production", ChunkIndex: 0, Content: "Part 1"}, Score: 0.9},
			},
			want: "[문서: Iron plate - Production]\nPart 1\nPart 2",
		},
		{
			name: "multiple groups",
			results: []factorio.SearchResult{
				{Chunk: factorio.Chunk{SourceKey: "wiki:1", PageTitle: "Iron plate", Section: "Usage", Content: "Used in circuits"}, Score: 0.9},
				{Chunk: factorio.Chunk{SourceKey: "wiki:2", PageTitle: "Copper plate", Section: "Production", Content: "Smelted from copper ore"}, Score: 0.8},
			},
			want: "[문서: Iron plate - Usage]\nUsed in circuits\n\n[문서: Copper plate - Production]\nSmelted from copper ore",
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()
			assert.Equal(t, tt.want, factorio.BuildDocumentBlock(tt.results))
		})
	}
}
