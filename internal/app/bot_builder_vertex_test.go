package app

import (
	"os"
	"path/filepath"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/vertexai"
)

// useOfflineVertexCredentials는 토큰을 요청하기 전까지 네트워크를 쓰지 않는 ADC 파일을 지정한다.
func useOfflineVertexCredentials(t *testing.T) {
	t.Helper()

	path := filepath.Join(t.TempDir(), "adc.json")

	authorizedUser := `{"type":"authorized_user","client_id":"test.apps.googleusercontent.com","client_secret":"test-secret","refresh_token":"test-refresh"}`
	if err := os.WriteFile(path, []byte(authorizedUser), 0o600); err != nil {
		t.Fatalf("WriteFile(adc.json) error = %v", err)
	}

	t.Setenv("GOOGLE_APPLICATION_CREDENTIALS", path)
}

func TestBuildChatGeneratorSelectsNativeVertexWithExplicitConfig(t *testing.T) {
	useOfflineVertexCredentials(t)

	vertexConfig := func() *config.Config {
		return &config.Config{
			ChatProvider:   config.ChatProviderVertex,
			VertexProject:  "project-123",
			VertexLocation: "global",
			ChatModel:      config.DefaultVertexChatModel,
		}
	}

	got, err := selectChatGenerator(t.Context(), &botBuildInput{Cfg: vertexConfig()}, nil)
	if err != nil {
		t.Fatalf("selectChatGenerator() error = %v", err)
	}

	if _, ok := got.(*vertexai.Client); !ok {
		t.Fatalf("generator = %T, want *vertexai.Client", got)
	}

	for _, missing := range []struct {
		clear func(*config.Config)
		want  string
	}{
		{clear: func(cfg *config.Config) { cfg.VertexProject = "" }, want: "vertex ai project is required"},
		{clear: func(cfg *config.Config) { cfg.VertexLocation = "" }, want: "vertex ai location is required"},
		{clear: func(cfg *config.Config) { cfg.ChatModel = "" }, want: "vertex ai model is required"},
	} {
		cfg := vertexConfig()
		missing.clear(cfg)

		if _, err := selectChatGenerator(t.Context(), &botBuildInput{Cfg: cfg}, nil); err == nil || !strings.Contains(err.Error(), missing.want) {
			t.Fatalf("selectChatGenerator() error = %v, want %q", err, missing.want)
		}
	}
}
