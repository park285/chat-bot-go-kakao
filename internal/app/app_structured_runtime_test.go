package app

import (
	"path/filepath"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

// TestBuildStructuredOutputRuntimeRequiresAssets는 structured output이 flag 없는 유일한 경로라 자산 경로가 비면
// 빈 runtime으로 넘어가지 않고 오류를 내는지 고정한다.
func TestBuildStructuredOutputRuntimeRequiresAssets(t *testing.T) {
	t.Parallel()

	if _, err := buildStructuredOutputRuntime(&config.Config{}); err == nil {
		t.Fatal("buildStructuredOutputRuntime() error = nil, want missing asset error")
	}
}

func TestBuildStructuredOutputRuntimeLoadsBotAssets(t *testing.T) {
	t.Parallel()

	runtime, err := buildStructuredOutputRuntime(&config.Config{
		ResponseSchemaDir:    filepath.Join("..", "..", "configs", "schemas"),
		UILabelsPath:         filepath.Join("..", "..", "configs", "ui_labels.yml"),
		ResponseRendererPath: filepath.Join("..", "..", "configs", "response_renderer.yml"),
	})
	if err != nil {
		t.Fatalf("buildStructuredOutputRuntime() error = %v", err)
	}

	if got := runtime.botSchema["type"]; got != "object" {
		t.Fatalf("botSchema[type] = %#v, want %#v", got, "object")
	}

	if runtime.renderer == nil {
		t.Fatal("renderer = nil, want loaded renderer")
	}
}
