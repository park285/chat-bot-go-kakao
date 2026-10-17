package vertexai

import (
	"context"
	"errors"
	"iter"
	"strings"
	"testing"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

const testVertexModel = "gemini-3.8-flash"

type stubModels struct {
	generateResponse *genai.GenerateContentResponse
	generateErr      error
	streamResponses  []streamItem
	countResponse    *genai.CountTokensResponse
	countErr         error

	model    string
	contents []*genai.Content
	config   *genai.GenerateContentConfig
	countCfg *genai.CountTokensConfig
}

type streamItem struct {
	response *genai.GenerateContentResponse
	err      error
}

func (s *stubModels) GenerateContent(
	_ context.Context,
	model string,
	contents []*genai.Content,
	config *genai.GenerateContentConfig,
) (*genai.GenerateContentResponse, error) {
	s.capture(model, contents, config)

	if s.generateErr != nil {
		return nil, s.generateErr
	}

	return s.generateResponse, nil
}

func (s *stubModels) GenerateContentStream(
	_ context.Context,
	model string,
	contents []*genai.Content,
	config *genai.GenerateContentConfig,
) iter.Seq2[*genai.GenerateContentResponse, error] {
	s.capture(model, contents, config)

	return func(yield func(*genai.GenerateContentResponse, error) bool) {
		for _, item := range s.streamResponses {
			if !yield(item.response, item.err) {
				return
			}
		}
	}
}

func (s *stubModels) CountTokens(
	_ context.Context,
	model string,
	contents []*genai.Content,
	config *genai.CountTokensConfig,
) (*genai.CountTokensResponse, error) {
	s.model = model
	s.contents = contents
	s.countCfg = config

	if s.countErr != nil {
		return nil, s.countErr
	}

	return s.countResponse, nil
}

func (s *stubModels) capture(model string, contents []*genai.Content, config *genai.GenerateContentConfig) {
	s.model = model
	s.contents = contents
	s.config = config
}

func responseChunk(text string, finish genai.FinishReason) *genai.GenerateContentResponse {
	return &genai.GenerateContentResponse{
		Candidates: []*genai.Candidate{{
			Content:      &genai.Content{Role: genai.RoleModel, Parts: []*genai.Part{{Text: text}}},
			FinishReason: finish,
		}},
	}
}

func TestCompleteBuildsNativeVertexRequestAndMapsResponse(t *testing.T) {
	t.Parallel()

	models := &stubModels{generateResponse: &genai.GenerateContentResponse{
		ModelVersion: testVertexModel,
		Candidates: []*genai.Candidate{{
			FinishReason: genai.FinishReasonStop,
			Content: &genai.Content{Parts: []*genai.Part{
				{Text: "hidden thought", Thought: true},
				{Text: `{"answer":"ok"}`},
			}},
		}},
		UsageMetadata: &genai.GenerateContentResponseUsageMetadata{
			PromptTokenCount:        11,
			CandidatesTokenCount:    7,
			ThoughtsTokenCount:      13,
			CachedContentTokenCount: 3,
			TotalTokenCount:         31,
		},
	}}
	client := newClient(models, testVertexModel, 1)
	schema := map[string]any{"type": "object", "required": []any{"answer"}}

	result, err := client.Complete(t.Context(), &cliproxy.CompletionRequest{
		Messages: []cliproxy.Message{
			{Role: cliproxy.MessageRoleSystem, Content: "invariant"},
			{Role: cliproxy.MessageRoleDeveloper, Content: "developer"},
			{Role: cliproxy.MessageRoleUser, Content: "first"},
			{Role: "assistant", Content: "prior"},
			{Role: cliproxy.MessageRoleUser, Content: "question"},
		},
		InputImages: []cliproxy.ImageGenerationInputImage{{Data: []byte("image"), MIMEType: "image/png"}},
		ResponseFormat: &cliproxy.ResponseFormat{
			Name: "answer", Schema: schema, Strict: true,
		},
	})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	assertMappedCompletion(t, result)
	assertCapturedVertexRequest(t, models)
}

func assertMappedCompletion(t *testing.T, result cliproxy.CompletionResult) {
	t.Helper()

	if result.Text != `{"answer":"ok"}` || result.Model != testVertexModel {
		t.Fatalf("Complete() = %#v", result)
	}

	if result.Usage != (cliproxy.TokenUsage{InputTokens: 11, OutputTokens: 7, TotalTokens: 31, CachedInput: 3, ReasoningOutput: 13}) {
		t.Fatalf("usage = %#v", result.Usage)
	}
}

func assertCapturedVertexRequest(t *testing.T, models *stubModels) {
	t.Helper()

	assertCapturedVertexConfig(t, models)
	assertCapturedVertexContents(t, models)
}

func assertCapturedVertexConfig(t *testing.T, models *stubModels) {
	t.Helper()

	if models.model != testVertexModel || models.config == nil {
		t.Fatalf("captured model/config = %q/%#v", models.model, models.config)
	}

	if models.config.ThinkingConfig == nil || models.config.ThinkingConfig.IncludeThoughts || models.config.ThinkingConfig.ThinkingLevel != genai.ThinkingLevelLow {
		t.Fatalf("thinking config = %#v", models.config.ThinkingConfig)
	}

	if models.config.ResponseMIMEType != "application/json" || models.config.ResponseJsonSchema == nil || len(models.config.Tools) != 0 {
		t.Fatalf("response/tool config = %#v", models.config)
	}

	if system := models.config.SystemInstruction.Parts[0].Text; !strings.Contains(system, "[APPLICATION INVARIANTS]\ninvariant") || !strings.Contains(system, "[DEVELOPER INSTRUCTIONS]\ndeveloper") {
		t.Fatalf("system instruction = %q", system)
	}
}

func assertCapturedVertexContents(t *testing.T, models *stubModels) {
	t.Helper()

	if len(models.contents) != 3 || models.contents[0].Role != genai.RoleUser || models.contents[1].Role != genai.RoleModel || models.contents[2].Role != genai.RoleUser {
		t.Fatalf("contents = %#v", models.contents)
	}

	lastParts := models.contents[2].Parts
	if len(lastParts) != 2 || lastParts[1].InlineData == nil || string(lastParts[1].InlineData.Data) != "image" {
		t.Fatalf("last user parts = %#v", lastParts)
	}
}

func TestCompleteStreamAccumulatesVisibleTextAndRequiresStop(t *testing.T) {
	t.Parallel()

	thought := responseChunk("hidden", genai.FinishReasonUnspecified)

	thought.ModelVersion = testVertexModel

	thought.Candidates[0].Content.Parts[0].Thought = true

	terminal := responseChunk("lo", genai.FinishReasonStop)

	terminal.UsageMetadata = &genai.GenerateContentResponseUsageMetadata{
		PromptTokenCount: 5, CandidatesTokenCount: 2, ThoughtsTokenCount: 4, TotalTokenCount: 11,
	}

	models := &stubModels{streamResponses: []streamItem{
		{response: thought},
		{response: responseChunk("hel", genai.FinishReasonUnspecified)},
		{response: terminal},
	}}
	client := newClient(models, testVertexModel, 1)
	firstTokens := 0

	result, err := client.CompleteStream(t.Context(), textRequest(), func() { firstTokens++ })
	if err != nil {
		t.Fatalf("CompleteStream() error = %v", err)
	}

	if result.Text != "hello" || result.Model != testVertexModel || firstTokens != 1 || result.Usage.ReasoningOutput != 4 {
		t.Fatalf("result/first tokens = %#v/%d", result, firstTokens)
	}
}

func TestCompleteStreamRejectsNonStopAndPreservesPartialText(t *testing.T) {
	t.Parallel()

	models := &stubModels{streamResponses: []streamItem{{
		response: responseChunk("partial", genai.FinishReasonMaxTokens),
	}}}
	client := newClient(models, testVertexModel, 1)

	result, err := client.CompleteStream(t.Context(), textRequest(), nil)
	if !errors.Is(err, ErrInvalidResponse) || result.Text != "partial" {
		t.Fatalf("CompleteStream() = (%#v, %v)", result, err)
	}
}

func TestCompleteStreamPropagatesFirstTokenCallbackPanic(t *testing.T) {
	t.Parallel()

	const callbackPanic = "first token callback panic"

	models := &stubModels{streamResponses: []streamItem{{response: responseChunk("hello", genai.FinishReasonStop)}}}
	client := newClient(models, testVertexModel, 1)

	defer func() {
		if recovered := recover(); recovered != callbackPanic {
			t.Fatalf("recovered = %v, want the caller callback panic to propagate", recovered)
		}
	}()

	result, err := client.CompleteStream(t.Context(), textRequest(), func() { panic(callbackPanic) })

	t.Fatalf("CompleteStream() = (%+v, %v) after its first-token callback panicked", result, err)
}

func TestCompleteRedactsVertexAPIErrorMessage(t *testing.T) {
	t.Parallel()

	models := &stubModels{generateErr: genai.APIError{
		Code: 400, Status: "INVALID_ARGUMENT", Message: "secret prompt and credential body",
	}}
	client := newClient(models, testVertexModel, 1)

	_, err := client.Complete(t.Context(), textRequest())
	if !errors.Is(err, ErrProviderRequest) || strings.Contains(err.Error(), "secret") || strings.Contains(err.Error(), "credential") {
		t.Fatalf("Complete() error = %q", err)
	}
}

func TestCompleteStreamRedactsNonAPIProviderErrorAndPreservesCancellation(t *testing.T) {
	t.Parallel()

	models := &stubModels{streamResponses: []streamItem{{
		err: errors.New("invalid stream chunk containing secret response body"),
	}}}
	client := newClient(models, testVertexModel, 1)

	_, err := client.CompleteStream(t.Context(), textRequest(), nil)
	if !errors.Is(err, ErrProviderRequest) || strings.Contains(err.Error(), "secret") || strings.Contains(err.Error(), "response body") {
		t.Fatalf("CompleteStream() error = %q", err)
	}

	models.streamResponses = []streamItem{{err: context.Canceled}}
	_, err = client.CompleteStream(t.Context(), textRequest(), nil)

	if !errors.Is(err, context.Canceled) || errors.Is(err, ErrProviderRequest) {
		t.Fatalf("CompleteStream(canceled) error = %q", err)
	}
}

func TestCountInputTokensUsesSchemaAwareVertexRequest(t *testing.T) {
	t.Parallel()

	models := &stubModels{countResponse: &genai.CountTokensResponse{TotalTokens: 321}}
	client := newClient(models, testVertexModel, 1)
	req := textRequest()

	req.ResponseFormat = &cliproxy.ResponseFormat{Schema: map[string]any{"type": "object"}, Strict: true}

	count, err := client.CountInputTokens(t.Context(), req)
	if err != nil || count != 321 {
		t.Fatalf("CountInputTokens() = (%d, %v)", count, err)
	}

	if models.countCfg == nil || models.countCfg.GenerationConfig == nil || models.countCfg.GenerationConfig.ResponseJsonSchema == nil {
		t.Fatalf("count config = %#v", models.countCfg)
	}
}

func TestBuildGenerationRequestRejectsUnsupportedInput(t *testing.T) {
	t.Parallel()

	client := newClient(&stubModels{}, testVertexModel, 1)

	imageReq := textRequest()

	imageReq.InputImages = []cliproxy.ImageGenerationInputImage{{URL: "https://example.test/image.png", MIMEType: "image/png"}}

	if _, err := client.buildGenerationRequest(imageReq); err == nil {
		t.Fatal("buildGenerationRequest(URL image) error = nil")
	}

	modelLastReq := textRequest()

	modelLastReq.Messages = append(modelLastReq.Messages, cliproxy.Message{Role: "assistant", Content: "prefill"})

	if _, err := client.buildGenerationRequest(modelLastReq); err == nil {
		t.Fatal("buildGenerationRequest(model last) error = nil")
	}
}

func textRequest() *cliproxy.CompletionRequest {
	return &cliproxy.CompletionRequest{Messages: []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "hello"}}}
}

func TestThinkingLevelAppliesToGeneration(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		input string
		want  genai.ThinkingLevel
	}{
		{input: "", want: genai.ThinkingLevelLow},
		{input: "low", want: genai.ThinkingLevelLow},
		{input: "LOW", want: genai.ThinkingLevelLow},
		{input: "medium", want: genai.ThinkingLevelMedium},
		{input: " MeDiUm ", want: genai.ThinkingLevelMedium},
		{input: "high", want: genai.ThinkingLevelHigh},
		{input: "HIGH", want: genai.ThinkingLevelHigh},
	} {
		t.Run(tc.input, func(t *testing.T) {
			t.Parallel()

			level, err := parseThinkingLevel(tc.input)
			if err != nil || level != tc.want {
				t.Fatalf("parseThinkingLevel(%q) = (%q, %v)", tc.input, level, err)
			}

			models := &stubModels{
				streamResponses:  []streamItem{{response: responseChunk("streamed answer", genai.FinishReasonStop)}},
				generateResponse: responseChunk("final answer", genai.FinishReasonStop),
				countResponse:    &genai.CountTokensResponse{TotalTokens: 12},
			}
			client := newClient(models, testVertexModel, 1)

			client.thinkingLevel = level

			if _, err := client.Complete(t.Context(), textRequest()); err != nil {
				t.Fatalf("Complete() error = %v", err)
			}

			assertThinkingLevel(t, models.config.ThinkingConfig, tc.want)

			if _, err := client.CompleteStream(t.Context(), textRequest(), nil); err != nil {
				t.Fatalf("CompleteStream() error = %v", err)
			}

			assertThinkingLevel(t, models.config.ThinkingConfig, tc.want)

			if _, err := client.CountInputTokens(t.Context(), textRequest()); err != nil {
				t.Fatalf("CountInputTokens() error = %v", err)
			}

			assertThinkingLevel(t, models.countCfg.GenerationConfig.ThinkingConfig, tc.want)
		})
	}
}

func TestNewClientRejectsInvalidThinkingLevelBeforeAuthentication(t *testing.T) {
	t.Parallel()

	for _, value := range []string{"minimal", "auto", "0", "low high", "private invalid configuration"} {
		t.Run(value, func(t *testing.T) {
			t.Parallel()

			client, err := NewClient(t.Context(), Config{
				Project:       "test-project",
				Location:      "global",
				Model:         testVertexModel,
				ThinkingLevel: value,
			})
			if client != nil || err == nil || !strings.Contains(err.Error(), "thinking level") || strings.Contains(err.Error(), "ADC") {
				t.Fatalf("NewClient(invalid thinking level) = (%v, %v)", client, err)
			}

			if strings.Contains(err.Error(), "private") {
				t.Fatalf("invalid configuration leaked: %v", err)
			}
		})
	}
}

func assertThinkingLevel(t *testing.T, config *genai.ThinkingConfig, want genai.ThinkingLevel) {
	t.Helper()

	if config == nil || config.ThinkingLevel != want || config.IncludeThoughts || config.ThinkingBudget != nil {
		t.Fatalf("thinking config = %#v, want level %q without exposed thoughts or numeric budget", config, want)
	}
}
