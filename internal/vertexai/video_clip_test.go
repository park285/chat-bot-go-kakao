package vertexai

import (
	"testing"
	"time"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

// 구간은 길이 추정·사전 집계·생성의 영상 part에 같은 offset으로 실려야 집계와 실제 입력이 같다.
// 실제 SDK 직렬화를 거쳐 공급자가 받는 offset 문자열("8400s")로 확인한다.
func TestVideoClipReachesEveryProviderOperation(t *testing.T) {
	t.Parallel()

	clip := cliproxy.VideoClip{Start: 140 * time.Minute, End: 155 * time.Minute}

	for _, tc := range []struct {
		name     string
		backend  genai.Backend
		version  string
		provider string
	}{
		{name: "vertex", backend: genai.BackendVertexAI, version: vertexAPIVersion, provider: providerVertex},
		{name: "gemini api", backend: genai.BackendGeminiAPI, version: geminiAPIVersion, provider: providerGemini},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			sdk, captured := newWireFixture(t, tc.backend, tc.version)
			client := newClient(sdk.Models, testVertexModel, 1)

			client.provider, client.countContentsOnly = tc.provider, tc.provider == providerGemini

			req := mixedVideoRequest(cliproxy.VideoProcessingStatic)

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

// wireVideoMetadata는 요청의 마지막 영상 part가 보낸 videoMetadata다.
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

// 공급자는 구간을 static에서만 받고 요청 단위 구간은 영상 하나에만 뜻이 있으므로 공급자 호출 전에 거절한다.
func TestVideoClipRejectsAmbiguousRequestsBeforeProvider(t *testing.T) {
	t.Parallel()

	static, agentic := cliproxy.VideoProcessingStatic, cliproxy.VideoProcessingAgentic
	forward := cliproxy.VideoClip{Start: time.Minute, End: 2 * time.Minute}

	for _, tc := range []struct {
		name       string
		processing []cliproxy.VideoProcessing
		clip       cliproxy.VideoClip
	}{
		{name: "two videos", processing: []cliproxy.VideoProcessing{static, static}, clip: forward},
		{name: "agentic video", processing: []cliproxy.VideoProcessing{agentic}, clip: forward},
		{name: "reversed range", processing: []cliproxy.VideoProcessing{static}, clip: cliproxy.VideoClip{Start: 2 * time.Minute, End: time.Minute}},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			models := &stubModels{}
			client := newClient(models, testVertexModel, 1)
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
	client := newClient(counts, testVertexModel, 1)
	req := mixedVideoRequest(static, static)

	req.InputVideoClip = forward

	if _, err := client.EstimateVideoDurations(t.Context(), req); err == nil || len(counts.calls) != 0 {
		t.Fatalf("EstimateVideoDurations() error = %v calls=%d, want rejection before counting", err, len(counts.calls))
	}
}
