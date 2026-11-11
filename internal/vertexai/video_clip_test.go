package vertexai

import (
	"testing"
	"time"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

func TestVideoClipReachesEveryProviderOperation(t *testing.T) {
	t.Parallel()

	clip := ai.VideoClip{Start: 140 * time.Minute, End: 155 * time.Minute}

	for _, tc := range []struct {
		name     string
		backend  genai.Backend
		version  string
		provider analytics.Provider
	}{
		{name: "vertex", backend: genai.BackendVertexAI, version: vertexAPIVersion, provider: providerVertex},
		{name: "gemini api", backend: genai.BackendGeminiAPI, version: geminiAPIVersion, provider: providerGemini},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			sdk, captured := newWireFixture(t, tc.backend, tc.version)
			client := newClient(sdk.Models, testVertexModel)

			client.provider, client.countContentsOnly = tc.provider, tc.provider == providerGemini

			req := mixedVideoRequest(ai.VideoProcessingStatic)

			req.InputVideoClip = clip
			req.DisableRetries = true

			if _, err := client.EstimateVideoDurations(t.Context(), req); err != nil {
				t.Fatalf("EstimateVideoDurations() error = %v", err)
			}

			req.InputVideoFPS = 0.5

			if _, err := client.CountInputTokens(t.Context(), req); err != nil {
				t.Fatalf("CountInputTokens() error = %v", err)
			}

			if _, err := client.Complete(t.Context(), req); err != nil {
				t.Fatalf("Complete() error = %v", err)
			}

			if len(*captured) != 3 {
				t.Fatalf("provider requests = %d, want duration count, preflight count and generation", len(*captured))
			}

			// 길이 추정은 공급자 기본 fps로 세고, 사전 집계와 생성은 엔진이 정한 fps를 함께 싣는다.
			for i, request := range *captured {
				metadata := wireVideoMetadata(request)
				if metadata == nil || metadata.StartOffset != clip.Start || metadata.EndOffset != clip.End {
					t.Fatalf("%s video metadata = %+v, want clip %v", request.path, metadata, clip)
				}

				if wantFPS := i > 0; (metadata.FPS != nil) != wantFPS || wantFPS && *metadata.FPS != 0.5 {
					t.Fatalf("%s video fps = %v, want fps only after duration estimate", request.path, metadata.FPS)
				}
			}
		})
	}
}

func wireVideoMetadata(request wireCapture) *genai.VideoMetadata {
	var metadata *genai.VideoMetadata

	for _, content := range request.contents {
		for _, part := range content.Parts {
			if part.FileData != nil {
				metadata = part.VideoMetadata
			}
		}
	}

	return metadata
}

func TestVideoClipRejectsAmbiguousRequestsBeforeProvider(t *testing.T) {
	t.Parallel()

	static, agentic := ai.VideoProcessingStatic, ai.VideoProcessingAgentic
	forward := ai.VideoClip{Start: time.Minute, End: 2 * time.Minute}

	for _, tc := range []struct {
		name       string
		processing []ai.VideoProcessing
		clip       ai.VideoClip
	}{
		{name: "two videos", processing: []ai.VideoProcessing{static, static}, clip: forward},
		{name: "agentic video", processing: []ai.VideoProcessing{agentic}, clip: forward},
		{name: "reversed range", processing: []ai.VideoProcessing{static}, clip: ai.VideoClip{Start: 2 * time.Minute, End: time.Minute}},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			models := &stubModels{}
			client := newClient(models, testVertexModel)
			req := mixedVideoRequest(tc.processing...)

			req.InputVideoClip = tc.clip

			if _, err := client.CountInputTokens(t.Context(), req); err == nil {
				t.Fatal("CountInputTokens() accepted an ambiguous video clip")
			}

			if _, err := client.Complete(t.Context(), req); err == nil {
				t.Fatal("Complete() accepted an ambiguous video clip")
			}

			if models.contents != nil || models.model != "" {
				t.Fatalf("provider received model=%q contents=%d, want no call", models.model, len(models.contents))
			}
		})
	}

	counts := &countModels{}
	client := newClient(counts, testVertexModel)
	req := mixedVideoRequest(static, static)

	req.InputVideoClip = forward

	if _, err := client.EstimateVideoDurations(t.Context(), req); err == nil || len(counts.calls) != 0 {
		t.Fatalf("EstimateVideoDurations() error = %v calls=%d, want rejection before counting", err, len(counts.calls))
	}
}
