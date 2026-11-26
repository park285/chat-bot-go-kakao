package vertexai

import (
	"context"
	"encoding/json/jsontext"
	jsonv2 "encoding/json/v2"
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

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

const testSecondVideoURL = "https://www.youtube.com/watch?v=jNQXAC9IVRw"

func mixedVideoRequest(processing ...ai.VideoProcessing) *ai.CompletionRequest {
	req := textRequest()

	req.InputVideoURLs = []string{testVideoURL, testSecondVideoURL}[:len(processing)]
	req.InputVideoProcessing = processing

	return req
}

func TestAgenticVideoReceiptMatchesProcessingMode(t *testing.T) {
	t.Parallel()

	static, agentic := ai.VideoProcessingStatic, ai.VideoProcessingAgentic
	prompt := videoUsage(3037).PromptTokensDetails
	toolDetails := func(modality genai.MediaModality) []*genai.ModalityTokenCount {
		return []*genai.ModalityTokenCount{{Modality: modality, TokenCount: 900}}
	}
	mediaResult := &genai.Part{ToolResponse: &genai.ToolResponse{ToolType: genai.ToolTypeMediaProcessing}}
	searchResult := &genai.Part{ToolResponse: &genai.ToolResponse{ToolType: genai.ToolTypeGoogleSearchWeb}}

	for _, tc := range []struct {
		name       string
		processing []ai.VideoProcessing
		usage      *genai.GenerateContentResponseUsageMetadata
		part       *genai.Part
		wantError  bool
	}{
		{name: "agentic tool video", processing: []ai.VideoProcessing{agentic}, usage: &genai.GenerateContentResponseUsageMetadata{ToolUsePromptTokensDetails: toolDetails(genai.MediaModalityVideo)}},
		{name: "agentic tool audio", processing: []ai.VideoProcessing{agentic}, usage: &genai.GenerateContentResponseUsageMetadata{ToolUsePromptTokensDetails: toolDetails(genai.MediaModalityAudio)}},
		{name: "agentic media tool result", processing: []ai.VideoProcessing{agentic}, part: mediaResult},
		{name: "agentic reference only", processing: []ai.VideoProcessing{agentic}, usage: &genai.GenerateContentResponseUsageMetadata{PromptTokensDetails: prompt}, wantError: true},
		{name: "agentic tool text only", processing: []ai.VideoProcessing{agentic}, usage: &genai.GenerateContentResponseUsageMetadata{ToolUsePromptTokensDetails: toolDetails(genai.MediaModalityText)}, wantError: true},
		{name: "agentic search result", processing: []ai.VideoProcessing{agentic}, part: searchResult, wantError: true},
		{name: "mixed without navigation", processing: []ai.VideoProcessing{static, agentic}, usage: &genai.GenerateContentResponseUsageMetadata{PromptTokensDetails: prompt}, wantError: true},
		{name: "mixed without prompt video", processing: []ai.VideoProcessing{static, agentic}, part: mediaResult, wantError: true},
		{name: "mixed with both", processing: []ai.VideoProcessing{static, agentic}, usage: &genai.GenerateContentResponseUsageMetadata{PromptTokensDetails: prompt}, part: mediaResult},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			terminal := responseChunk("visible answer", genai.FinishReasonStop)

			terminal.UsageMetadata = tc.usage

			if tc.part != nil {
				terminal.Candidates[0].Content.Parts = append([]*genai.Part{tc.part}, terminal.Candidates[0].Content.Parts...)
			}

			client := newClient(&stubModels{streamResponses: []streamItem{{response: terminal}}}, testVertexModel)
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

func newWireFixture(t *testing.T, backend genai.Backend, apiVersion string) (*genai.Client, *[]wireCapture) {
	t.Helper()

	var (
		mu       sync.Mutex
		captured []wireCapture
	)

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		request := wireCapture{path: r.URL.Path}

		var body struct {
			Contents jsontext.Value `json:"contents"`
		}

		if err := jsonv2.UnmarshalRead(r.Body, &body); err != nil {
			t.Errorf("request body: %v", err)
		}

		if unmarshalErr := jsonv2.Unmarshal(body.Contents, &request.contents); unmarshalErr != nil {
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
		Backend: backend, APIKey: testAPIKey, HTTPClient: server.Client(),
		HTTPOptions: genai.HTTPOptions{BaseURL: server.URL, APIVersion: apiVersion},
	})
	if err != nil {
		t.Fatal(err)
	}

	return sdk, &captured
}

func TestAgenticVideoRequestWire(t *testing.T) {
	t.Parallel()

	static, agentic := ai.VideoProcessingStatic, ai.VideoProcessingAgentic

	for _, tc := range []struct {
		name       string
		backend    genai.Backend
		processing []ai.VideoProcessing
		wantPath   string
	}{
		{name: "vertex mixed uses v1beta1", backend: genai.BackendVertexAI, processing: []ai.VideoProcessing{static, agentic}, wantPath: "/v1beta1/"},
		{name: "vertex static stays v1", backend: genai.BackendVertexAI, processing: []ai.VideoProcessing{static, static}, wantPath: "/v1/"},
		{name: "gemini api keeps v1beta", backend: genai.BackendGeminiAPI, processing: []ai.VideoProcessing{static, agentic}, wantPath: "/v1beta/"},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			clientVersion, provider := vertexAPIVersion, providerVertex

			if tc.backend == genai.BackendGeminiAPI {
				clientVersion, provider = geminiAPIVersion, providerGemini
			}

			sdk, captured := newWireFixture(t, tc.backend, clientVersion)
			client := newClient(sdk.Models, testVertexModel)

			client.provider, client.countContentsOnly = provider, provider == providerGemini

			req := mixedVideoRequest(tc.processing...)

			req.InputVideoFPS = 0.5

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

func assertWireVideoParts(t *testing.T, request wireCapture, processing []ai.VideoProcessing) {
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
		if processing[i] == ai.VideoProcessingAgentic {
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

	for _, provider := range []analytics.Provider{providerVertex, providerGemini} {
		t.Run(string(provider), func(t *testing.T) {
			t.Parallel()

			models := &countModels{tokens: map[string]int32{testVideoURL: 1900, testSecondVideoURL: 120000}}
			client := newClient(models, testVertexModel)

			client.provider, client.countContentsOnly = provider, provider == providerGemini

			req := &ai.CompletionRequest{
				Model:          "gemini-4-argon",
				InputVideoURLs: []string{"https://youtu.be/J-uSa6gguww?t=30", testSecondVideoURL, testVideoURL},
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

func TestEstimateVideoDurationsConcurrentSDKCounts(t *testing.T) {
	t.Parallel()

	sdk, captured := newWireFixture(t, genai.BackendVertexAI, vertexAPIVersion)
	client := newClient(sdk.Models, testVertexModel)
	req := &ai.CompletionRequest{
		InputVideoURLs: []string{testVideoURL, testSecondVideoURL, "https://youtu.be/00000000000"},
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

	if call.config == nil {
		t.Fatal("video length count config is nil")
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

			client := newClient(tc.models, testVertexModel)
			durations, err := client.EstimateVideoDurations(t.Context(), &ai.CompletionRequest{InputVideoURLs: []string{testVideoURL, testSecondVideoURL}})

			if !errors.Is(err, tc.wantErr) || durations != nil || strings.Contains(fmt.Sprint(err), "private") {
				t.Fatalf("durations=%v error=%v; want %v without partial estimates or provider details", durations, err, tc.wantErr)
			}
		})
	}
}

func TestAgenticVideoRejectionIsClassifiedWithoutProviderMessage(t *testing.T) {
	t.Parallel()

	const rejection = "Agentic video processing is not enabled for this model"

	for _, tc := range []struct {
		name string
		err  genai.APIError
		want bool
	}{
		{name: "agentic rejection", err: genai.APIError{Code: 400, Status: "INVALID_ARGUMENT", Message: rejection}, want: true},
		{name: "other invalid argument", err: genai.APIError{Code: 400, Status: "INVALID_ARGUMENT", Message: "Request contains an invalid argument."}},
		{name: "rejection text with other status", err: genai.APIError{Code: 429, Status: "RESOURCE_EXHAUSTED", Message: rejection}},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			models := &stubModels{streamResponses: []streamItem{{err: tc.err}}}
			client := newClient(models, "gemini-3.1-pro-preview")

			_, err := client.Complete(t.Context(), &ai.CompletionRequest{
				Messages:             []ai.Message{{Role: ai.MessageRoleUser, Content: "summarize"}},
				InputVideoURLs:       []string{testVideoURL},
				InputVideoProcessing: []ai.VideoProcessing{ai.VideoProcessingAgentic},
			})

			if got := errors.Is(err, ai.ErrAgenticVideoUnsupported); got != tc.want || err == nil || strings.Contains(err.Error(), tc.err.Message) {
				t.Fatalf("Complete() error = %v, agentic rejection = %t, want %t without provider message", err, got, tc.want)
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
	client := newClient(&stubModels{streamResponses: []streamItem{{response: terminal}}}, testVertexModel)

	client.recorder = recorder

	result, err := client.Complete(t.Context(), mixedVideoRequest(ai.VideoProcessingAgentic))
	if err != nil || len(recorder.values) != 1 {
		t.Fatalf("observations=%d err=%v", len(recorder.values), err)
	}

	if usage := recorder.values[0].Usage; usage.Input != 940 || result.Usage.InputTokens != 40 || result.Usage.ToolUseInput != 900 {
		t.Fatalf("analytics input = %d, result usage = %+v; want prompt and tool input billed, history usage unchanged", usage.Input, result.Usage)
	}
}
