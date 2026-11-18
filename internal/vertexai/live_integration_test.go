//go:build integration

package vertexai

import (
	"os"
	"strings"
	"testing"
	"time"

	"github.com/park285/shared-go/core/envutil"

	"github.com/kapu/chat-bot-go-kakao/internal/llmlive"
)

const liveVideoURL = "https://www.youtube.com/watch?v=jNQXAC9IVRw"

const (
	liveLongVideoURL      = "https://www.youtube.com/watch?v=iG9CE55wbtY"
	liveLongVideoDuration = 1203 * time.Second
)

const googleCountOverheadTokens = 1024

func TestVertexLiveSmoke(t *testing.T) {
	if !llmlive.Enabled("RUN_VERTEX_LIVE_SMOKE") {
		t.Skip("set RUN_VERTEX_LIVE_SMOKE=true to run billed Vertex AI live smoke")
	}

	model := liveModel(t)

	client, err := NewClient(t.Context(), Config{
		Project:       os.Getenv("GOOGLE_CLOUD_PROJECT"),
		Location:      envutil.String("GOOGLE_CLOUD_LOCATION", "global"),
		Model:         model,
		ThinkingLevel: os.Getenv("VERTEX_THINKING_LEVEL"),
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	llmlive.Run(t, client, llmlive.Options{
		Label: "VERTEX_LIVE", Model: model, RepoRoot: "../..", VideoURL: liveVideoURL, CountOverheadTokens: googleCountOverheadTokens,
		LongVideoURL: liveLongVideoURL, LongVideoDuration: liveLongVideoDuration,
	})
}

func TestGeminiAPILiveSmoke(t *testing.T) {
	if !llmlive.Enabled("RUN_GEMINI_LIVE_SMOKE") {
		t.Skip("set RUN_GEMINI_LIVE_SMOKE=true to run billed Gemini API live smoke")
	}

	model := liveModel(t)

	apiKey, err := envutil.StringOrSecretFile("GEMINI_API_KEY")
	if err != nil || apiKey == "" {
		t.Fatalf("GEMINI_API_KEY or GEMINI_API_KEY_FILE is required (load error %v)", err)
	}

	client, err := NewGeminiAPIClient(t.Context(), GeminiAPIConfig{
		APIKey: apiKey, Model: model, ThinkingLevel: os.Getenv("GEMINI_THINKING_LEVEL"),
	})
	if err != nil {
		t.Fatalf("NewGeminiAPIClient() error = %v", err)
	}

	llmlive.Run(t, client, llmlive.Options{
		Label: "GEMINI_LIVE", Model: model, RepoRoot: "../..", VideoURL: liveVideoURL, CountOverheadTokens: googleCountOverheadTokens,
		LongVideoURL: liveLongVideoURL, LongVideoDuration: liveLongVideoDuration,
	})
}

func liveModel(t *testing.T) string {
	t.Helper()

	model := strings.TrimSpace(os.Getenv("CHAT_MODEL"))
	if model == "" {
		t.Fatal("CHAT_MODEL is required")
	}

	return model
}
