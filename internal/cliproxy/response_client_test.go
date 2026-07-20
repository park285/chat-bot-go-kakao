package cliproxy

import (
	"errors"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	json "github.com/park285/shared-go/pkg/json"
	sharedllm "github.com/park285/shared-go/pkg/llm"
)

func TestConvertMessages(t *testing.T) {
	t.Parallel()

	converted := convertMessages([]Message{
		{Role: testRoleSystem, Content: "system-content"},
		{Role: "assistant", Content: "assistant-content"},
		{Role: " user ", Content: "user-content"},
		{Role: testRoleUser, Content: "   "},
	})

	if len(converted) != 3 {
		t.Fatalf("len(converted) = %d, want %d", len(converted), 3)
	}

	wantRoles := []string{"system", "assistant", "user"}
	wantBodies := []string{"system-content", "assistant-content", "user-content"}

	for i := range converted {
		raw, err := json.Marshal(converted[i])
		if err != nil {
			t.Fatalf("Marshal(converted[%d]) error = %v", i, err)
		}

		if !strings.Contains(string(raw), `"`+wantRoles[i]+`"`) {
			t.Fatalf("Marshal(converted[%d]) = %q, want to contain role %q", i, string(raw), wantRoles[i])
		}

		if !strings.Contains(string(raw), wantBodies[i]) {
			t.Fatalf("Marshal(converted[%d]) = %q, want to contain %q", i, string(raw), wantBodies[i])
		}
	}
}

func TestComplete(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assertCompleteRequest(t, r, false)
		writeTestJSONResponse(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"  hello world  ","annotations":[]}]}],"usage":{"input_tokens":123,"input_tokens_details":{"cached_tokens":7},"output_tokens":45,"output_tokens_details":{"reasoning_tokens":11},"total_tokens":168}}`)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{Timeout: time.Second})

	got, err := client.Complete(t.Context(), &CompletionRequest{
		Messages: []Message{
			{Role: testRoleSystem, Content: testInstructions},
			{Role: testRoleUser, Content: "hi"},
		},
		CacheKey: testCacheKey,
	})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if got.Text != "hello world" {
		t.Fatalf("Complete().Text = %q, want %q", got.Text, "hello world")
	}

	if got.Usage != (TokenUsage{
		InputTokens:     123,
		OutputTokens:    45,
		TotalTokens:     168,
		CachedInput:     7,
		ReasoningOutput: 11,
	}) {
		t.Fatalf("Complete().Usage = %#v", got.Usage)
	}
}

func TestCompleteAttachesInputImagesToLastUserMessage(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeRequestBody(t, r)
		assertCompleteRequestCommonBody(t, body)
		assertCompletionImageInput(t, body["input"])
		writeTestJSONResponse(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"image answer","annotations":[]}]}]}`)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{Timeout: time.Second})

	got, err := client.Complete(t.Context(), &CompletionRequest{
		Messages: []Message{
			{Role: testRoleSystem, Content: testInstructions},
			{Role: testRoleUser, Content: "describe image"},
		},
		InputImages: []ImageGenerationInputImage{{
			Data:     []byte("image"),
			MIMEType: "image/png",
			Detail:   testImageDetailHigh,
		}},
		CacheKey: testCacheKey,
	})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if got.Text != "image answer" {
		t.Fatalf("Complete().Text = %q, want %q", got.Text, "image answer")
	}
}

func TestCompleteRejectsEmptyInputImageResponse(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeTestJSONResponse(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[]}`)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", "", 0, &ClientOptions{Timeout: time.Second})
	_, err := client.Complete(t.Context(), &CompletionRequest{
		Messages: []Message{{Role: testRoleUser, Content: "describe"}},
		InputImages: []ImageGenerationInputImage{{
			Data:     []byte("image"),
			MIMEType: "image/" + defaultOutputFormat,
		}},
	})

	if !errors.Is(err, sharedllm.ErrOpenAIEmptyOutput) {
		t.Fatalf("Complete() error = %v, want %v", err, sharedllm.ErrOpenAIEmptyOutput)
	}
}

func TestCompletePerRequestReasoningEffort(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name          string
		requestEffort string
		wantEffort    string
	}{
		{name: "override", requestEffort: " high ", wantEffort: "high"},
		{name: "fallback to client default", requestEffort: "", wantEffort: reasoningEffortLow},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			server := httptest.NewServer(reasoningEffortHandler(t, tc.wantEffort))
			defer server.Close()

			client := NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{Timeout: time.Second})

			got, err := client.Complete(t.Context(), &CompletionRequest{
				Messages:        []Message{{Role: testRoleUser, Content: "hi"}},
				ReasoningEffort: tc.requestEffort,
			})
			if err != nil {
				t.Fatalf("Complete() error = %v", err)
			}

			if got.Text != "ok" {
				t.Fatalf("Complete().Text = %q, want %q", got.Text, "ok")
			}
		})
	}
}

func TestCompleteAttachesWebSearchToolWhenEnabled(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assertCompleteRequest(t, r, true)
		writeTestJSONResponse(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"web result","annotations":[]}]}]}`)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{Timeout: time.Second})

	got, err := client.Complete(t.Context(), &CompletionRequest{
		Messages: []Message{
			{Role: testRoleSystem, Content: testInstructions},
			{Role: testRoleUser, Content: "hi"},
		},
		CacheKey:       testCacheKey,
		AllowWebSearch: true,
	})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if got.Text != "web result" {
		t.Fatalf("Complete().Text = %q, want %q", got.Text, "web result")
	}
}

func TestCompleteAttachesStructuredJSONSchemaFormatWhenRequested(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeRequestBody(t, r)
		assertCompleteRequestCommonBody(t, body)
		assertStructuredResponseFormat(t, body["text"])

		writeTestJSONResponse(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"{}","annotations":[]}]}]}`)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{Timeout: time.Second})

	got, err := client.Complete(t.Context(), &CompletionRequest{
		Messages: []Message{
			{Role: testRoleSystem, Content: testInstructions},
			{Role: testRoleUser, Content: "hi"},
		},
		CacheKey: testCacheKey,
		ResponseFormat: &ResponseFormat{
			Name:   testAssistantResponse,
			Strict: true,
			Schema: map[string]any{payloadFieldType: testSchemaTypeObject},
		},
	})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if got.Text != "{}" {
		t.Fatalf("Complete().Text = %q, want %q", got.Text, "{}")
	}
}

func TestCompletePrefersFinalAnswerMessageText(t *testing.T) {
	t.Parallel()

	got := completeWithRawResponse(t, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-0","type":"message","status":"completed","phase":"commentary","role":"assistant","content":[{"type":"output_text","text":"{\"tool_calls\":[{\"type\":\"function\",\"function\":{\"name\":\"web_search\",\"arguments\":{\"query\":\"닌텐도\"}}}]}","annotations":[]}]},{"id":"ws-1","type":"web_search_call","status":"completed","action":{"type":"search","query":"닌텐도","queries":["닌텐도"]}},{"id":"msg-1","type":"message","status":"completed","phase":"final_answer","role":"assistant","content":[{"type":"output_text","text":"{\"response_mode\":\"answer\",\"answer_body\":\"정답\",\"search_status\":\"web_search_used\",\"related_concepts\":[],\"sources\":[]}","annotations":[]}]}]}`)

	if got.Text != "{\"response_mode\":\"answer\",\"answer_body\":\"정답\",\"search_status\":\"web_search_used\",\"related_concepts\":[],\"sources\":[]}" {
		t.Fatalf("Complete().Text = %q", got.Text)
	}
}

func TestCompleteRejectsToolCallEnvelopeWithoutFinalAnswer(t *testing.T) {
	t.Parallel()

	_, err := completeWithRawResponseResult(t, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-0","type":"message","status":"completed","phase":"commentary","role":"assistant","content":[{"type":"output_text","text":"{\"tool_calls\":[{\"type\":\"function\",\"function\":{\"name\":\"web_search\",\"arguments\":{\"query\":\"닌텐도\"}}}]}","annotations":[]}]}]}`)
	if !errors.Is(err, sharedllm.ErrOpenAIEmptyOutput) {
		t.Fatalf("Complete() error = %v, want %v", err, sharedllm.ErrOpenAIEmptyOutput)
	}
}

func TestCompletePerRequestModelOverride(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name      string
		reqModel  string
		wantModel string
	}{
		{name: "override", reqModel: " custom-model ", wantModel: "custom-model"},
		{name: "fallback to client default", reqModel: "", wantModel: testModelName},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
				body := decodeRequestBody(t, r)
				if got := body["model"]; got != tc.wantModel {
					t.Fatalf("model = %#v, want %q", got, tc.wantModel)
				}

				writeTestJSONResponse(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"`+tc.wantModel+`","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"ok","annotations":[]}]}]}`)
			}))
			defer server.Close()

			client := NewClient(server.URL, "api-key", "gpt-test", "", 0.4, &ClientOptions{Timeout: time.Second})

			got, err := client.Complete(t.Context(), &CompletionRequest{
				Messages: []Message{{Role: testRoleUser, Content: "hi"}},
				Model:    tc.reqModel,
			})
			if err != nil {
				t.Fatalf("Complete() error = %v", err)
			}

			if got.Text != "ok" {
				t.Fatalf("Complete().Text = %q, want %q", got.Text, "ok")
			}
		})
	}
}

func TestCompleteUsesFixedTemperatureOne(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name    string
		reqTemp *float64
		want    float64
	}{
		{name: "ignores request override", want: 1},
		{name: "ignores client default", reqTemp: nil, want: 1},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			reqTemp := tc.reqTemp
			if tc.name == "ignores request override" {
				reqTemp = new(float64)
				*reqTemp = 0.9
			}

			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
				body := decodeRequestBody(t, r)
				if got := body["temperature"]; got != tc.want {
					t.Fatalf("temperature = %#v, want %v", got, tc.want)
				}

				writeTestJSONResponse(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"ok","annotations":[]}]}]}`)
			}))
			defer server.Close()

			client := NewClient(server.URL, "api-key", "gpt-test", "", 0.4, &ClientOptions{Timeout: time.Second})

			got, err := client.Complete(t.Context(), &CompletionRequest{
				Messages:    []Message{{Role: testRoleUser, Content: "hi"}},
				Temperature: reqTemp,
			})
			if err != nil {
				t.Fatalf("Complete() error = %v", err)
			}

			if got.Text != "ok" {
				t.Fatalf("Complete().Text = %q, want %q", got.Text, "ok")
			}
		})
	}
}

func TestCompleteKimi26ResponsesForcesTemperatureOne(t *testing.T) {
	t.Parallel()

	reqTemp := 0.2

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeRequestBody(t, r)
		if got := body["model"]; got != goldenModelOverride {
			t.Fatalf("model = %#v, want %#v", got, goldenModelOverride)
		}

		if got := body["temperature"]; got != float64(1) {
			t.Fatalf("temperature = %#v, want %#v", got, float64(1))
		}

		writeTestJSONResponse(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"kimi-k2.6","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"ok","annotations":[]}]}]}`)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", "", 0.4, &ClientOptions{Timeout: time.Second})

	got, err := client.Complete(t.Context(), &CompletionRequest{
		Messages:    []Message{{Role: testRoleUser, Content: "hi"}},
		Model:       goldenModelOverride,
		Temperature: &reqTemp,
	})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if got.Text != "ok" {
		t.Fatalf("Complete().Text = %q, want %q", got.Text, "ok")
	}
}
