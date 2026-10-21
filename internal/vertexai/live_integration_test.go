//go:build integration

package vertexai

import (
	"os"
	"strings"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/envutil"

	"github.com/kapu/chat-bot-go-kakao/internal/llmlive"
)

// liveVideoURL은 19초 길이의 공개 YouTube 영상이다. 영상 입력 비용을 작게 유지한다.
const liveVideoURL = "https://www.youtube.com/watch?v=jNQXAC9IVRw"

// liveLongVideoURL은 20분 3초(1,203초) 길이의 공개 TED 강연이다. 발화가 있어 agentic 탐색이 자막을 쓰는 경로를 확인한다.
const (
	liveLongVideoURL      = "https://www.youtube.com/watch?v=iG9CE55wbtY"
	liveLongVideoDuration = 1203 * time.Second
)

// googleCountOverheadTokens는 countTokens가 세지 않는 google_search tool·응답 스키마 입력의 상한이다.
// 운영 요청에서 Vertex는 약 620, Gemini API는 약 840 tokens로 측정됐다.
const googleCountOverheadTokens = 1024

// 과금되는 Vertex AI 실호출 smoke다. 인증은 운영과 같이 ADC(GOOGLE_APPLICATION_CREDENTIALS)를 쓴다.
func TestVertexLiveSmoke(t *testing.T) {
	if !llmlive.Enabled("RUN_VERTEX_LIVE_SMOKE") {
		t.Skip("set RUN_VERTEX_LIVE_SMOKE=true to run billed Vertex AI live smoke")
	}

	model := liveModel(t)

	client, err := NewClient(t.Context(), Config{
		Project:       os.Getenv("GOOGLE_CLOUD_PROJECT"),
		Location:      envutil.String("GOOGLE_CLOUD_LOCATION", "global"),
		Model:         model,
		Temperature:   1,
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

// 과금되는 Gemini API 실호출 smoke다. 같은 요청·응답 경로를 API 키 인증으로 확인한다.
func TestGeminiAPILiveSmoke(t *testing.T) {
	if !llmlive.Enabled("RUN_GEMINI_LIVE_SMOKE") {
		t.Skip("set RUN_GEMINI_LIVE_SMOKE=true to run billed Gemini API live smoke")
	}

	model := liveModel(t)

	apiKey, err := envutil.StringOrSecretFile("GEMINI_API_KEY", "")
	if err != nil || apiKey == "" {
		t.Fatalf("GEMINI_API_KEY or GEMINI_API_KEY_FILE is required (load error %v)", err)
	}

	client, err := NewGeminiAPIClient(t.Context(), GeminiAPIConfig{
		APIKey: apiKey, Model: model, Temperature: 1, ThinkingLevel: os.Getenv("GEMINI_THINKING_LEVEL"),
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
