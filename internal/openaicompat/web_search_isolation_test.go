package openaicompat

import (
	"context"
	"errors"
	"net/http"
	"net/http/httptest"
	"sync/atomic"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestNativeWebSearchStreamingPayloadAndCallCount(t *testing.T) {
	t.Parallel()

	var calls atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		calls.Add(1)

		body := decodeRequestBody(t, r)
		if body["tool_choice"] != toolChoiceAuto {
			t.Fatalf("tool_choice = %#v, want auto", body["tool_choice"])
		}

		tools, ok := body["tools"].([]any)
		if !ok || len(tools) != 1 {
			t.Fatalf("tools = %#v, want one web_search", body["tools"])
		}

		tool, ok := tools[0].(map[string]any)
		if !ok || tool["type"] != responseToolTypeWebSearch {
			t.Fatalf("tools = %#v, want one web_search", body["tools"])
		}

		writeTestSSE(t, w,
			"event: response.output_text.delta\n"+
				`data: {"type":"response.output_text.delta","delta":"result"}`+"\n\n"+
				"event: response.completed\n"+
				`data: {"type":"response.completed","response":{"id":"resp-1","model":"gpt-test","status":"completed","output":[{"id":"ws-1","type":"web_search_call","status":"completed","action":{"type":"search","query":"one"}},{"id":"msg-1","type":"message","status":"completed","phase":"final_answer","role":"assistant","content":[{"type":"output_text","text":"result","annotations":[]}]}]}}`+"\n\n"+
				"data: [DONE]\n\n")
	}))

	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{Timeout: time.Second})

	result, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages: []ai.Message{{Role: testRoleUser, Content: testResearchPrompt}}, AllowWebSearch: true, DisableRetries: true,
	})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if result.WebSearchCalls != 1 || calls.Load() != 1 {
		t.Fatalf("WebSearchCalls/HTTP calls = %d/%d, want 1/1", result.WebSearchCalls, calls.Load())
	}
}

func TestNativeWebSearchStreamingRejectsMissingCanonicalCompletedOutput(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeTestSSE(t, w,
			"event: response.output_text.delta\n"+
				`data: {"type":"response.output_text.delta","delta":"commentary only"}`+"\n\n"+
				"event: response.completed\n"+
				`data: {"type":"response.completed","response":{"model":"gpt-test","status":"completed","output":[{"id":"ws-1","type":"web_search_call","status":"completed","action":{"type":"search","query":"one"}}]}}`+"\n\n"+
				"data: [DONE]\n\n")
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{Timeout: time.Second})

	result, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages: []ai.Message{{Role: testRoleUser, Content: testResearchPrompt}}, AllowWebSearch: true, DisableRetries: true,
	})
	if err == nil {
		t.Fatal("Complete() error = nil, want missing canonical output failure")
	}

	if result.Text != "" || result.WebSearchCalls != 1 {
		t.Fatalf("Complete() partial result = %#v, want no text and one observed web search call", result)
	}
}

func TestNativeWebSearchStreamingMalformedTrailingEventPreservesObservedMetadata(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeTestSSE(t, w,
			"event: response.completed\n"+
				`data: {"type":"response.completed","response":{"model":"gpt-test","status":"completed","output":[{"id":"ws-1","type":"web_search_call","status":"completed","action":{"type":"search","query":"one"}},{"id":"msg-1","type":"message","status":"completed","phase":"final_answer","role":"assistant","content":[{"type":"output_text","text":"canonical final","annotations":[{"type":"url_citation","url":"https://example.com/source"}]}]}]}}`+"\n\n"+
				"event: response.output_text.delta\n"+
				`data: {"type":"response.output_text.delta","delta":"late"}`+"\n\n")
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{Timeout: time.Second})

	result, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages: []ai.Message{{Role: testRoleUser, Content: testResearchPrompt}}, AllowWebSearch: true, DisableRetries: true,
	})
	if err == nil {
		t.Fatal("Complete() error = nil, want malformed trailing event failure")
	}

	if result.WebSearchCalls != 1 || len(result.Citations) != 1 {
		t.Fatalf("Complete() partial metadata = %#v, want one web call and citation", result)
	}
}

func TestNativeWebSearchStreamingUsesCanonicalCompletedOutputAndPreservesCitations(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeTestSSE(t, w,
			"event: response.output_text.delta\n"+
				`data: {"type":"response.output_text.delta","delta":"{\"tool_calls\":[]}"}`+"\n\n"+
				"event: response.completed\n"+
				`data: {"type":"response.completed","response":{"model":"gpt-test","status":"completed","output":[{"id":"msg-0","type":"message","status":"completed","phase":"commentary","role":"assistant","content":[{"type":"output_text","text":"commentary","annotations":[{"type":"url_citation","start_index":0,"end_index":5,"title":"Commentary","url":"https://example.com/commentary"}]}]},{"id":"ws-1","type":"web_search_call","status":"completed","action":{"type":"search","query":"one"}},{"id":"msg-1","type":"message","status":"completed","phase":"final_answer","role":"assistant","content":[{"type":"output_text","text":"canonical final","annotations":[{"type":"url_citation","start_index":0,"end_index":5,"title":"Official","url":"https://example.com/source"},{"type":"url_citation","start_index":0,"end_index":5,"title":"Private","url":"https://127.0.0.1/secret"}]}]}]}}`+"\n\n"+
				"data: [DONE]\n\n")
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{Timeout: time.Second})

	result, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages: []ai.Message{{Role: testRoleUser, Content: testResearchPrompt}}, AllowWebSearch: true, DisableRetries: true,
	})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if result.Text != "canonical final" || result.WebSearchCalls != 1 {
		t.Fatalf("Complete() = text %q, web calls %d", result.Text, result.WebSearchCalls)
	}

	if len(result.Citations) != 1 || result.Citations[0].URL != "https://example.com/source" {
		t.Fatalf("Citations = %#v", result.Citations)
	}
}

func TestIsolatedResearchPayloadCombinesWebSearchAndStrictSchema(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeRequestBody(t, r)
		if body["model"] != testModelName || body["temperature"] != float64(1) {
			t.Fatalf("model/temperature = %#v/%#v", body["model"], body["temperature"])
		}

		if _, exists := body["prompt_cache_key"]; exists {
			t.Fatalf("research prompt_cache_key = %#v, want omitted", body["prompt_cache_key"])
		}

		if got := body["tool_choice"]; got != toolChoiceRequired {
			t.Fatalf("tool_choice = %#v, want required", got)
		}

		if got, ok := body["max_tool_calls"]; ok {
			t.Fatalf("max_tool_calls = %#v, want omitted for Codex backend compatibility", got)
		}

		if got := body["parallel_tool_calls"]; got != false {
			t.Fatalf("parallel_tool_calls = %#v, want false", got)
		}

		tools, ok := body["tools"].([]any)
		if !ok || len(tools) != 1 {
			t.Fatalf("tools = %#v", body["tools"])
		}

		tool, ok := tools[0].(map[string]any)
		if !ok || tool["type"] != responseToolTypeWebSearch {
			t.Fatalf("tool = %#v", tools[0])
		}

		assertStructuredResponseFormat(t, body["text"])

		testutil.WriteResponsesCompleted(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"ws-1","type":"web_search_call","status":"completed","action":{"type":"search","query":"research"}},{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"{}","annotations":[]}]}]}`)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{Timeout: time.Second})

	_, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages: []ai.Message{
			{Role: testRoleSystem, Content: testInstructions},
			{Role: testRoleUser, Content: testResearchPrompt},
		},
		AllowWebSearch:   true,
		RequireWebSearch: true,
		DisableRetries:   true,
		ResponseFormat: &ai.ResponseFormat{
			Name: testAssistantResponse, Strict: true,
			Schema: map[string]any{payloadFieldType: testSchemaTypeObject},
		},
	})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}
}

func TestDirectResponseCountsWebSearchCalls(t *testing.T) {
	t.Parallel()

	var calls atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		calls.Add(1)

		body := decodeRequestBody(t, r)
		if body["tool_choice"] != toolChoiceAuto {
			t.Fatalf("tool_choice = %#v, want auto", body["tool_choice"])
		}

		testutil.WriteResponsesCompleted(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-0","type":"message","status":"completed","phase":"commentary","role":"assistant","content":[{"type":"output_text","text":"commentary","annotations":[{"type":"url_citation","start_index":0,"end_index":5,"title":"Commentary","url":"https://example.com/commentary"}]}]},{"id":"ws-1","type":"web_search_call","status":"completed","action":{"type":"search","query":"one"}},{"id":"ws-2","type":"web_search_call","status":"completed","action":{"type":"search","query":"two"}},{"id":"msg-1","type":"message","status":"completed","phase":"final_answer","role":"assistant","content":[{"type":"output_text","text":"result","annotations":[{"type":"url_citation","start_index":0,"end_index":5,"title":"Official","url":"https://example.com/source"},{"type":"url_citation","start_index":0,"end_index":5,"title":"Duplicate","url":"https://EXAMPLE.com/source"},{"type":"url_citation","start_index":0,"end_index":5,"title":"Local","url":"https://localhost/private"},{"type":"url_citation","start_index":0,"end_index":5,"title":"HTTP","url":"http://example.com/insecure"}]}]}]}`)
	}))

	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{Timeout: time.Second})

	result, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages:       []ai.Message{{Role: testRoleUser, Content: testResearchPrompt}},
		AllowWebSearch: true, DisableRetries: true,
	})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if result.WebSearchCalls != 2 || calls.Load() != 1 {
		t.Fatalf("WebSearchCalls/HTTP calls = %d/%d, want 2/1", result.WebSearchCalls, calls.Load())
	}

	if len(result.Citations) != 1 || result.Citations[0].URL != "https://example.com/source" {
		t.Fatalf("Citations = %#v", result.Citations)
	}
}

func TestDirectResponseValidationFailurePreservesObservedWebSearchCalls(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		testutil.WriteResponsesCompleted(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"ws-1","type":"web_search_call","status":"completed","action":{"type":"search","query":"one"}},{"id":"msg-1","type":"message","status":"completed","phase":"final_answer","role":"assistant","content":[{"type":"output_text","text":"{\"tool_calls\":[]}","annotations":[]}]}]}`)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{Timeout: time.Second})

	result, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages: []ai.Message{{Role: testRoleUser, Content: testResearchPrompt}}, AllowWebSearch: true, DisableRetries: true,
	})
	if err == nil {
		t.Fatal("Complete() error = nil, want output validation failure")
	}

	if result.WebSearchCalls != 1 {
		t.Fatalf("Complete() partial WebSearchCalls = %d, want 1", result.WebSearchCalls)
	}
}

func TestDisableRetriesMakesOneHTTPAttempt(t *testing.T) {
	t.Parallel()

	var calls atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		calls.Add(1)
		http.Error(w, "transient failure", http.StatusInternalServerError)
	}))

	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{Timeout: time.Second})

	_, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages:       []ai.Message{{Role: testRoleUser, Content: testResearchPrompt}},
		AllowWebSearch: true,
		DisableRetries: true,
	})
	if err == nil {
		t.Fatal("Complete() error = nil")
	}

	if got := calls.Load(); got != 1 {
		t.Fatalf("HTTP attempts = %d, want 1", got)
	}
}

func TestExpiredDeadlineWithRetriesDisabledMakesNoAdditionalAttempt(t *testing.T) {
	t.Parallel()

	var calls atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		calls.Add(1)

		select {
		case <-r.Context().Done():
		case <-time.After(100 * time.Millisecond):
			http.Error(w, "late response", http.StatusGatewayTimeout)
		}
	}))

	defer server.CloseClientConnections()
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", reasoningEffortLow, &ClientOptions{Timeout: time.Second})
	ctx, cancel := context.WithTimeout(t.Context(), 20*time.Millisecond)

	defer cancel()

	_, err := client.Complete(ctx, &ai.CompletionRequest{
		Messages: []ai.Message{{Role: testRoleUser, Content: testResearchPrompt}}, AllowWebSearch: true, DisableRetries: true,
	})
	if err == nil {
		t.Fatal("Complete() error = nil")
	}

	if got := calls.Load(); got > 1 {
		t.Fatalf("HTTP attempts = %d, want at most 1 after deadline", got)
	}
}

func TestSupportsNativeWebSearchOnlyForResponsesProvider(t *testing.T) {
	t.Parallel()

	responses := newTestClient(t, "http://example.com/v1", "key", "model", "", &ClientOptions{Provider: "openai_responses"})
	if !responses.SupportsNativeWebSearch() {
		t.Fatal("responses provider does not report native web search support")
	}

	chat := newTestClient(t, "http://example.com/v1", "key", "model", "", &ClientOptions{Provider: string(providerDeepSeekChatCompletions)})
	if chat.SupportsNativeWebSearch() {
		t.Fatal("chat-completions provider reports native web search support")
	}
}

// RequireWebSearch 사후조건 실패는 공급자 장애가 아닌 모델 행동이라 breaker는 공급자 호출 성공으로 집계하고,
// analytics는 Claude·Vertex와 같이 요청 실패로 기록해야 한다.
func TestRequiredWebSearchWithoutCompletedCallFailsAndKeepsBreakerSuccess(t *testing.T) {
	t.Parallel()

	var hits atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if hits.Add(1)%2 == 1 {
			w.WriteHeader(http.StatusInternalServerError)

			return
		}

		body := decodeRequestBody(t, r)
		if tools, ok := body["tools"].([]any); !ok || len(tools) != 1 || body["tool_choice"] != toolChoiceRequired {
			t.Errorf("tools/tool_choice = %#v/%#v, want web_search required without AllowWebSearch", body["tools"], body["tool_choice"])
		}

		testutil.WriteResponsesCompleted(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"ws-1","type":"web_search_call","status":"failed","action":{"type":"search","query":"subject"}},{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"answer","annotations":[]}]}]}`)
	}))

	defer server.Close()

	recorder := &observationRecorder{}
	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", "", &ClientOptions{
		Recorder: recorder, Timeout: time.Second, BreakerEnabled: true, BreakerFailureCount: 2, BreakerOpenTimeout: time.Minute,
	})

	req := &ai.CompletionRequest{
		Messages:         []ai.Message{{Role: testRoleUser, Content: testResearchPrompt}},
		RequireWebSearch: true, DisableRetries: true,
	}

	for attempt := 1; attempt <= 4; attempt++ {
		_, err := client.Complete(t.Context(), req)

		missingSearch := errors.Is(err, ErrRequiredWebSearchNotObserved)
		if wantMissingSearch := attempt%2 == 0; err == nil || missingSearch != wantMissingSearch {
			t.Fatalf("attempt %d error = %v, want missing-search sentinel %v", attempt, err, wantMissingSearch)
		}
	}

	if got := hits.Load(); got != 4 {
		t.Fatalf("provider hits = %d, want 4 (missing search must reset breaker failures)", got)
	}

	if len(recorder.observations) != 4 {
		t.Fatalf("observations = %d, want 4", len(recorder.observations))
	}

	for attempt, observation := range recorder.observations {
		if observation.Operation != "grounding" || observation.Outcome != "failed" {
			t.Fatalf("attempt %d observation operation/outcome = %q/%q, want grounding/failed", attempt+1, observation.Operation, observation.Outcome)
		}
	}
}

type observationRecorder struct {
	observations []analytics.Observation
}

func (recorder *observationRecorder) Record(_ context.Context, observation analytics.Observation) {
	recorder.observations = append(recorder.observations, observation)
}
