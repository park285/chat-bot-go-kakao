package app

import (
	"path/filepath"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestBuildStructuredOutputRuntimeDisabledReturnsNil(t *testing.T) {
	t.Parallel()

	runtime, err := buildStructuredOutputRuntime(&config.Config{})
	if err != nil {
		t.Fatalf("buildStructuredOutputRuntime() error = %v", err)
	}

	if len(runtime.botSchema) != 0 || len(runtime.lawSchema) != 0 || len(runtime.simSchema) != 0 || runtime.renderer != nil {
		t.Fatalf("buildStructuredOutputRuntime() = %#v, want empty runtime", runtime)
	}
}

func TestBuildStructuredOutputRuntimeEnabledLoadsBotAssets(t *testing.T) {
	t.Parallel()

	runtime, err := buildStructuredOutputRuntime(&config.Config{
		PromptsStructuredOutputs: true, AssetPathsConfig: config.AssetPathsConfig{
			ResponseSchemaDir:    filepath.Join("..", "..", "configs", "schemas"),
			UILabelsPath:         filepath.Join("..", "..", "configs", "ui_labels.yml"),
			ResponseRendererPath: filepath.Join("..", "..", "configs", "response_renderer.yml"),
		},
	})
	if err != nil {
		t.Fatalf("buildStructuredOutputRuntime() error = %v", err)
	}

	if got := runtime.botSchema["type"]; got != "object" {
		t.Fatalf("botSchema[type] = %#v, want %#v", got, "object")
	}

	if got := runtime.lawSchema["type"]; got != "object" {
		t.Fatalf("lawSchema[type] = %#v, want %#v", got, "object")
	}

	if got := runtime.simSchema["type"]; got != "object" {
		t.Fatalf("simSchema[type] = %#v, want %#v", got, "object")
	}

	if runtime.renderer == nil {
		t.Fatal("renderer = nil, want loaded renderer")
	}
}
