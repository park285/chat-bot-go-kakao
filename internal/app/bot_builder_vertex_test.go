package app

import (
	"context"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/vertexai"
)

func TestBuildChatGeneratorSelectsNativeVertexWithExplicitConfig(t *testing.T) {
	t.Parallel()

	wantGenerator := &stubVertexChatGenerator{}

	var captured vertexai.Config

	in := &botBuildInput{Cfg: &config.Config{
		ChatProvider:        config.ChatProviderVertex,
		VertexProject:       "project-123",
		VertexLocation:      "global",
		CLIProxyModel:       config.DefaultVertexChatModel,
		CLIProxyTemperature: 1,
	}}

	got, err := buildChatGeneratorWithVertexFactory(
		t.Context(),
		in,
		nil,
		func(_ context.Context, cfg vertexai.Config) (chatGenerator, error) {
			captured = cfg

			return wantGenerator, nil
		},
	)
	if err != nil {
		t.Fatalf("buildChatGeneratorWithVertexFactory() error = %v", err)
	}

	if got != wantGenerator {
		t.Fatalf("generator = %#v, want %#v", got, wantGenerator)
	}

	if captured.Project != "project-123" || captured.Location != "global" || captured.Model != config.DefaultVertexChatModel || captured.Temperature != 1 {
		t.Fatalf("vertex config = %#v", captured)
	}
}
