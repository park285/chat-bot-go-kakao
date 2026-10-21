package vertexai

import (
	"context"
	"encoding/json"
	"errors"
	"fmt"
	"io"
	"net/http"
	"net/http/httptest"
	"slices"
	"strings"
	"sync"
	"testing"
	"time"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

const testSecondVideoURL = "https://www.youtube.com/watch?v=jNQXAC9IVRw"

func mixedVideoRequest(processing ...cliproxy.VideoProcessing) *cliproxy.CompletionRequest {
	req := textRequest()

	req.InputVideoURLs = []string{testVideoURL, testSecondVideoURL}[:len(processing)]
	req.InputVideoProcessing = processing

	return req
}

func TestAgenticVideoReceiptMatchesProcessingMode(t *testing.T) {
	t.Parallel()

	static, agentic := cliproxy.VideoProcessingStatic, cliproxy.VideoProcessingAgentic
	prompt := videoUsage(3037).PromptTokensDetails
	toolDetails := func(modality genai.MediaModality) []*genai.ModalityTokenCount {
		return []*genai.ModalityTokenCount{{Modality: modality, TokenCount: 900}}
	}
	mediaResult := &genai.Part{ToolResponse: &genai.ToolResponse{ToolType: genai.ToolTypeMediaProcessing}}
	searchResult := &genai.Part{ToolResponse: &genai.ToolResponse{ToolType: genai.ToolTypeGoogleSearchWeb}}

	for _, tc := range []struct {
		name       string
		processing []cliproxy.VideoProcessing
		usage      *genai.GenerateContentResponseUsageMetadata
		part       *genai.Part
		wantError  bool
	}{
		{name: "agentic tool video", processing: []cliproxy.VideoProcessing{agentic}, usage: &genai.GenerateContentResponseUsageMetadata{ToolUsePromptTokensDetails: toolDetails(genai.MediaModalityVideo)}},
		{name: "agentic tool audio", processing: []cliproxy.VideoProcessing{agentic}, usage: &genai.GenerateContentResponseUsageMetadata{ToolUsePromptTokensDetails: toolDetails(genai.MediaModalityAudio)}},
		{name: "agentic media tool result", processing: []cliproxy.VideoProcessing{agentic}, part: mediaResult},
		{name: "agentic reference only", processing: []cliproxy.VideoProcessing{agentic}, usage: &genai.GenerateContentResponseUsageMetadata{PromptTokensDetails: prompt}, wantError: true},
		{name: "agentic tool text only", processing: []cliproxy.VideoProcessing{agentic}, usage: &genai.GenerateContentResponseUsageMetadata{ToolUsePromptTokensDetails: toolDetails(genai.MediaModalityText)}, wantError: true},
		{name: "agentic search result", processing: []cliproxy.VideoProcessing{agentic}, part: searchResult, wantError: true},
		{name: "mixed without navigation", processing: []cliproxy.VideoProcessing{static, agentic}, usage: &genai.GenerateContentResponseUsageMetadata{PromptTokensDetails: prompt}, wantError: true},
		{name: "mixed without prompt video", processing: []cliproxy.VideoProcessing{static, agentic}, part: mediaResult, wantError: true},
		{name: "mixed with both", processing: []cliproxy.VideoProcessing{static, agentic}, usage: &genai.GenerateContentResponseUsageMetadata{PromptTokensDetails: prompt}, part: mediaResult},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			terminal := responseChunk("visible answer", genai.FinishReasonStop)

			terminal.UsageMetadata = tc.usage

			if tc.part != nil {
				terminal.Candidates[0].Content.Parts = append([]*genai.Part{tc.part}, terminal.Candidates[0].Content.Parts...)
			}

			client := newClient(&stubModels{streamResponses: []streamItem{{response: terminal}}}, testVertexModel, 1)
			req := mixedVideoRequest(tc.processing...)

			result, err := client.Complete(t.Context(), req)
			if (err != nil) != tc.wantError || tc.wantError && !errors.Is(err, ErrInvalidResponse) {
				t.Fatalf("completion error = %v, want invalid=%t", err, tc.wantError)
			}

			if tc.wantError {
				if len(result.InputVideoURLs) != 0 {
					t.Fatalf("unprocessed video receipt: %v", result.InputVideoURLs)
				}

				return
			}

			if !slices.Equal(result.InputVideoURLs, req.InputVideoURLs) || result.Text != "visible answer" || result.WebSearchCalls != 0 {
				t.Fatalf("agentic receipt = %+v", result)
			}
		})
	}
}

// wirePart는 요청 본문 영상 part에서 처리 방식 계약에 해당하는 필드만 읽는다.
type wirePart struct {
	FileData        *genai.FileData      `json:"fileData"`
	MediaProcessing string               `json:"mediaProcessing"`
	VideoMetadata   *genai.VideoMetadata `json:"videoMetadata"`
}

type wireCapture struct {
	path     string
	contents []struct {
		Parts []wirePart `json:"parts"`
	}
}

const wireStreamChunk = `data: {"candidates":[{"content":{"role":"model","parts":[{"text":"answer"}]},"finishReason":"STOP"}],` +
	`"usageMetadata":{"promptTokenCount":40,"promptTokensDetails":[{"modality":"VIDEO","tokenCount":30}],` +
	`"toolUsePromptTokenCount":900,"toolUsePromptTokensDetails":[{"modality":"VIDEO","tokenCount":900}]}}` + "\n\n"

// newWireFixture는 실제 SDK 직렬화로 countTokens와 streamGenerateContent 요청의 경로·본문을 기록한다.
func newWireFixture(t *testing.T, backend genai.Backend, apiVersion string) (*genai.Client, *[]wireCapture) {
	t.Helper()

	var (
		mu       sync.Mutex
		captured []wireCapture
	)

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		request := wireCapture{path: r.URL.Path}

		var body struct {
			Contents json.RawMessage `json:"contents"`
		}

		if err := json.NewDecoder(r.Body).Decode(&body); err != nil {
			t.Errorf("request body: %v", err)
		}

		if unmarshalErr := json.Unmarshal(body.Contents, &request.contents); unmarshalErr != nil {
			t.Errorf("request contents: %v", unmarshalErr)
		}

		mu.Lock()

		captured = append(captured, request)

		mu.Unlock()

		response, contentType := wireStreamChunk, "text/event-stream"

		if strings.HasSuffix(r.URL.Path, ":countTokens") {
			response, contentType = `{"totalTokens":4321}`, "application/json"
		}

		w.Header().Set("Content-Type", contentType)

		if _, err := io.WriteString(w, response); err != nil {
			t.Error(err)
		}
	}))
	t.Cleanup(server.Close)

	sdk, err := genai.NewClient(t.Context(), &genai.ClientConfig{
		Backend: backend, APIKey: "test-key", HTTPClient: server.Client(),
		HTTPOptions: genai.HTTPOptions{BaseURL: server.URL, APIVersion: apiVersion},
	})
	if err != nil {
		t.Fatal(err)
	}

	return sdk, &captured
}

// Vertex v1 Part에는 mediaProcessing이 없어 agentic 요청이 v1로 가면 거절된다. 탐색형 part에는 static 전용 fps를 싣지 않는다.
func TestAgenticVideoRequestWire(t *testing.T) {
	t.Parallel()

	static, agentic := cliproxy.VideoProcessingStatic, cliproxy.VideoProcessingAgentic

	for _, tc := range []struct {
		name       string
		backend    genai.Backend
		processing []cliproxy.VideoProcessing
		wantPath   string
	}{
		{name: "vertex mixed uses v1beta1", backend: genai.BackendVertexAI, processing: []cliproxy.VideoProcessing{static, agentic}, wantPath: "/v1beta1/"},
		{name: "vertex static stays v1", backend: genai.BackendVertexAI, processing: []cliproxy.VideoProcessing{static, static}, wantPath: "/v1/"},
		{name: "gemini api keeps v1beta", backend: genai.BackendGeminiAPI, processing: []cliproxy.VideoProcessing{static, agentic}, wantPath: "/v1beta/"},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			clientVersion, provider := vertexAPIVersion, providerVertex

			if tc.backend == genai.BackendGeminiAPI {
				clientVersion, provider = geminiAPIVersion, providerGemini
			}

			sdk, captured := newWireFixture(t, tc.backend, clientVersion)
			client := newClient(sdk.Models, testVertexModel, 1)

			client.provider, client.countContentsOnly = provider, provider == providerGemini

			req := mixedVideoRequest(tc.processing...)

			req.InputVideoFPS = 0.5
			req.DisableRetries = true

			if _, err := client.CountInputTokens(t.Context(), req); err != nil {
				t.Fatalf("CountInputTokens() error = %v", err)
			}

			if _, err := client.Complete(t.Context(), req); err != nil {
				t.Fatalf("Complete() error = %v", err)
			}

			if len(*captured) != 2 {
				t.Fatalf("provider requests = %d, want count and generation", len(*captured))
			}

			for _, request := range *captured {
				if !strings.Contains(request.path, tc.wantPath) {
					t.Fatalf("request path %q, want API version %q", request.path, tc.wantPath)
				}

				assertWireVideoParts(t, request, tc.processing)
			}
		})
	}
}

func assertWireVideoParts(t *testing.T, request wireCapture, processing []cliproxy.VideoProcessing) {
	t.Helper()

	var videos []wirePart

	for _, content := range request.contents {
		for _, part := range content.Parts {
			if part.FileData != nil {
				videos = append(videos, part)
			}
		}
	}

	if len(videos) != len(processing) {
		t.Fatalf("%s video parts = %d, want %d", request.path, len(videos), len(processing))
	}

	for i, part := range videos {
		if processing[i] == cliproxy.VideoProcessingAgentic {
			if part.MediaProcessing != "AGENTIC" || part.VideoMetadata != nil {
				t.Fatalf("agentic part %d = %+v, want AGENTIC without fps", i, part)
			}

			continue
		}

		if part.MediaProcessing != "" || part.VideoMetadata == nil || part.VideoMetadata.FPS == nil || *part.VideoMetadata.FPS != 0.5 {
			t.Fatalf("static part %d = %+v, want default processing with fps", i, part)
		}
	}
}

// countModels는 영상별 동시 countTokens 요청을 기록한다.
type countModels struct {
	modelService

	mu      sync.Mutex
	tokens  map[string]int32
	failURL string
	calls   []countCall
}

type countCall struct {
	model    string
	contents []*genai.Content
	config   *genai.CountTokensConfig
}

func (m *countModels) CountTokens(_ context.Context, model string, contents []*genai.Content, config *genai.CountTokensConfig) (*genai.CountTokensResponse, error) {
	m.mu.Lock()
	defer m.mu.Unlock()

	m.calls = append(m.calls, countCall{model: model, contents: contents, config: config})

	url := contents[0].Parts[0].FileData.FileURI
	if url == m.failURL {
		return nil, errors.New("private provider detail")
	}

	return &genai.CountTokensResponse{TotalTokens: m.tokens[url]}, nil
}

func TestEstimateVideoDurationsCountsEachVideoAlone(t *testing.T) {
	t.Parallel()

	for _, provider := range []string{providerVertex, providerGemini} {
		t.Run(provider, func(t *testing.T) {
			t.Parallel()

			models := &countModels{tokens: map[string]int32{testVideoURL: 1900, testSecondVideoURL: 120000}}
			client := newClient(models, testVertexModel, 1)

			client.provider, client.countContentsOnly = provider, provider == providerGemini

			req := &cliproxy.CompletionRequest{
				Model:          "gemini-4-argon",
				InputVideoURLs: []string{"https://youtu.be/J-uSa6gguww?t=30", testSecondVideoURL, testVideoURL},
				DisableRetries: true,
			}

			durations, err := client.EstimateVideoDurations(t.Context(), req)
			if err != nil {
				t.Fatalf("EstimateVideoDurations() error = %v", err)
			}

			if want := []time.Duration{19 * time.Second, 20 * time.Minute, 19 * time.Second}; !slices.Equal(durations, want) {
				t.Fatalf("durations = %v, want %v", durations, want)
			}

			if len(models.calls) != 2 {
				t.Fatalf("count calls = %d, want one per distinct video", len(models.calls))
			}

			for _, call := range models.calls {
				assertStaticVideoCount(t, client, call)
			}
		})
	}
}

// 실제 SDK CountTokens는 config.HTTPOptions.Headers를 채워 넣으므로 영상별 동시 집계가 옵션 객체를 공유하면 데이터 레이스가 난다.
// 재시도를 끈 운영 영상 요청과 같은 조건에서 -race로 확인한다.
func TestEstimateVideoDurationsConcurrentSDKCounts(t *testing.T) {
	t.Parallel()

	sdk, captured := newWireFixture(t, genai.BackendVertexAI, vertexAPIVersion)
	client := newClient(sdk.Models, testVertexModel, 1)
	req := &cliproxy.CompletionRequest{
		InputVideoURLs: []string{testVideoURL, testSecondVideoURL, "https://youtu.be/00000000000"},
		DisableRetries: true,
	}

	durations, err := client.EstimateVideoDurations(t.Context(), req)
	if err != nil {
		t.Fatalf("EstimateVideoDurations() error = %v", err)
	}

	if want := 4321 * time.Second / staticVideoTokensPerSecond; !slices.Equal(durations, []time.Duration{want, want, want}) {
		t.Fatalf("durations = %v, want three of %s", durations, want)
	}

	if len(*captured) != len(req.InputVideoURLs) {
		t.Fatalf("count requests = %d, want one per video", len(*captured))
	}

	for _, request := range *captured {
		if !strings.Contains(request.path, "/v1/") || !strings.HasSuffix(request.path, ":countTokens") {
			t.Fatalf("length estimate request %q, want static v1 countTokens", request.path)
		}
	}
}

func assertStaticVideoCount(t *testing.T, client *Client, call countCall) {
	t.Helper()

	if call.model != "gemini-4-argon" || len(call.contents) != 1 || len(call.contents[0].Parts) != 1 {
		t.Fatalf("count request = %+v, want one video part on the requested model", call)
	}

	if part := call.contents[0].Parts[0]; part.MediaProcessing != "" || part.VideoMetadata != nil || part.Text != "" {
		t.Fatalf("video length count part = %+v, want default static processing", part)
	}

	if call.config == nil || call.config.HTTPOptions == nil || call.config.HTTPOptions.RetryOptions == nil || *call.config.HTTPOptions.RetryOptions.Attempts != 1 {
		t.Fatal("video length count retries despite DisableRetries")
	}

	var resolution genai.MediaResolution

	if call.config.GenerationConfig != nil {
		resolution = call.config.GenerationConfig.MediaResolution
	}

	if want := client.videoMediaResolution([]string{testVideoURL}); resolution != want || client.countContentsOnly && call.config.GenerationConfig != nil {
		t.Fatalf("count resolution = %q, generation config %+v; want generation resolution %q", resolution, call.config.GenerationConfig, want)
	}
}

func TestEstimateVideoDurationsFailsWithoutPartialEstimates(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		name    string
		models  *countModels
		wantErr error
	}{
		{name: "provider error", models: &countModels{tokens: map[string]int32{testVideoURL: 1900}, failURL: testSecondVideoURL}, wantErr: ErrProviderRequest},
		{name: "zero tokens", models: &countModels{tokens: map[string]int32{testSecondVideoURL: 1900}}, wantErr: ErrInvalidResponse},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			client := newClient(tc.models, testVertexModel, 1)
			durations, err := client.EstimateVideoDurations(t.Context(), &cliproxy.CompletionRequest{InputVideoURLs: []string{testVideoURL, testSecondVideoURL}})

			if !errors.Is(err, tc.wantErr) || durations != nil || strings.Contains(fmt.Sprint(err), "private") {
				t.Fatalf("durations=%v error=%v; want %v without partial estimates or provider details", durations, err, tc.wantErr)
			}
		})
	}
}

func TestSupportsAgenticVideoFollowsProviderModelList(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		provider string
		model    string
		want     bool
	}{
		{provider: providerVertex, model: "gemini-4-argon", want: true},
		{provider: providerVertex, model: " publishers/google/models/GEMINI-4-ARGON ", want: true},
		{provider: providerVertex, model: "gemini-3.7-flash", want: true},
		{provider: providerGemini, model: "gemini-3.7-flash"},
		{provider: providerGemini, model: "models/gemini-3.8-flash", want: true},
		{provider: providerVertex, model: "gemini-3.1-pro-preview"},
		{provider: providerVertex, model: "gemini-4-argon-preview"},
		{provider: providerVertex, want: true},
	} {
		t.Run(tc.provider+"/"+tc.model, func(t *testing.T) {
			t.Parallel()

			client := newClient(&stubModels{}, "gemini-3.8-flash", 1)

			client.provider = tc.provider

			if got := client.SupportsAgenticVideo(tc.model); got != tc.want {
				t.Fatalf("SupportsAgenticVideo(%q) = %t, want %t", tc.model, got, tc.want)
			}
		})
	}
}

func TestAnalyticsChargesToolUseInput(t *testing.T) {
	t.Parallel()

	terminal := responseChunk("answer", genai.FinishReasonStop)

	terminal.UsageMetadata = &genai.GenerateContentResponseUsageMetadata{
		PromptTokenCount:           40,
		ToolUsePromptTokenCount:    900,
		ToolUsePromptTokensDetails: []*genai.ModalityTokenCount{{Modality: genai.MediaModalityVideo, TokenCount: 900}},
		CandidatesTokenCount:       7,
	}

	recorder := &analyticsRecorder{}
	client := newClient(&stubModels{streamResponses: []streamItem{{response: terminal}}}, testVertexModel, 1)

	client.recorder = recorder

	result, err := client.Complete(t.Context(), mixedVideoRequest(cliproxy.VideoProcessingAgentic))
	if err != nil || len(recorder.values) != 1 {
		t.Fatalf("observations=%d err=%v", len(recorder.values), err)
	}

	if usage := recorder.values[0].Usage; usage.Input != 940 || result.Usage.InputTokens != 40 || result.Usage.ToolUseInput != 900 {
		t.Fatalf("analytics input = %d, result usage = %+v; want prompt and tool input billed, history usage unchanged", usage.Input, result.Usage)
	}
}
