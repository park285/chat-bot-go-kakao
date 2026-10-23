package openaicompat

import (
	"bytes"
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"log/slog"
	"net"
	"net/http"
	"net/http/httptest"
	"strings"
	"sync/atomic"
	"testing"
	"time"

	sharedllm "github.com/park285/shared-go/v2/pkg/llm"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestConvertMessages(t *testing.T) {
	t.Parallel()

	converted := convertRawMessages([]ai.Message{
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
		raw, err := jsonv2.Marshal(converted[i])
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
		testutil.WriteResponsesCompleted(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"  hello world  ","annotations":[]}]}],"usage":{"input_tokens":123,"input_tokens_details":{"cached_tokens":7},"output_tokens":45,"output_tokens_details":{"reasoning_tokens":11},"total_tokens":168}}`)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{Timeout: time.Second})

	got, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages: []ai.Message{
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

	if got.Usage != (ai.TokenUsage{
		InputTokens:     123,
		OutputTokens:    45,
		TotalTokens:     168,
		CachedInput:     7,
		ReasoningOutput: 11,
	}) {
		t.Fatalf("Complete().Usage = %#v", got.Usage)
	}
}

func TestCompleteProviderErrorsOmitResponseBody(t *testing.T) {
	t.Parallel()

	const (
		privateContent = "비공개프롬프트-8691114094424718810"
		requestID      = "req_completion_privacy"
	)

	for _, tc := range []struct {
		name      string
		status    int
		body      string
		requestID string
		wantCode  string
		breaker   bool
	}{
		{
			name: "bad request", status: http.StatusBadRequest,
			body:      `{"error":{"message":"invalid input: ` + privateContent + `","type":"invalid_request_error","code":"unknown_parameter","param":"temperature"}}`,
			requestID: requestID, wantCode: "unknown_parameter",
		},
		{
			name: "unsafe metadata", status: http.StatusBadRequest,
			body:      `{"error":{"message":"` + privateContent + `","type":"` + privateContent + `","code":"` + privateContent + `","param":"` + privateContent + `"}}`,
			requestID: privateContent, breaker: true,
		},
		{
			name: "rate limit", status: http.StatusTooManyRequests,
			body:      `{"error":{"message":"` + privateContent + `","type":"rate_limit_error","code":"rate_limit_exceeded","param":"input"}}`,
			requestID: requestID, wantCode: "rate_limit_exceeded", breaker: true,
		},
		{
			name: "non JSON body", status: http.StatusServiceUnavailable,
			body: privateContent, requestID: requestID,
		},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			var calls atomic.Int32

			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
				calls.Add(1)
				w.Header().Set("Content-Type", "application/json")
				w.Header().Set("X-Request-Id", tc.requestID)
				w.WriteHeader(tc.status)
				writeTestJSONResponse(t, w, tc.body)
			}))

			defer server.Close()

			client := NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{
				Timeout: time.Second, BreakerEnabled: tc.breaker,
			})

			_, err := client.Complete(t.Context(), &ai.CompletionRequest{
				Messages: []ai.Message{{Role: testRoleUser, Content: privateContent}}, DisableRetries: true,
			})

			assertCompleteProviderError(t, err, privateContent, tc.status, tc.wantCode, tc.requestID)

			if calls.Load() != 1 {
				t.Fatalf("HTTP calls = %d, want one with retries disabled", calls.Load())
			}
		})
	}
}

func assertCompleteProviderError(t *testing.T, err error, privateContent string, status int, wantCode, requestID string) {
	t.Helper()

	if err == nil {
		t.Fatal("Complete() error = nil, want provider failure")
	}

	var log bytes.Buffer

	slog.New(slog.NewJSONHandler(&log, nil)).Warn("session_memoryv2_compact_failed", slog.Any("error", err))

	if strings.Contains(err.Error(), privateContent) || strings.Contains(log.String(), privateContent) {
		t.Fatalf("provider response content leaked into error or log: error=%q log=%q", err.Error(), log.String())
	}

	if !ai.IsProviderStatus(err, status) {
		t.Fatalf("Complete() error = %v, want status %d", err, status)
	}

	if got := ai.ProviderErrorCode(err); got != wantCode {
		t.Fatalf("ProviderErrorCode() = %q, want %q", got, wantCode)
	}

	if requestID != privateContent && !strings.Contains(err.Error(), "request_id="+requestID) {
		t.Fatalf("Complete() error = %q, want request ID metadata", err.Error())
	}
}

func TestCompleteHTTPClientTimeoutPreservesBreakerFailure(t *testing.T) {
	t.Parallel()

	var calls atomic.Int32

	release := make(chan struct{})

	server := httptest.NewServer(http.HandlerFunc(func(_ http.ResponseWriter, r *http.Request) {
		calls.Add(1)

		select {
		case <-r.Context().Done():
		case <-release:
		}
	}))

	defer server.Close()
	defer close(release)

	client := NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{
		Timeout: time.Second, BreakerEnabled: true, BreakerFailureCount: 1,
	})
	req := &ai.CompletionRequest{Messages: []ai.Message{{Role: testRoleUser, Content: "timeout"}}, DisableRetries: true}
	_, err := client.Complete(t.Context(), req)

	if !errors.Is(err, context.DeadlineExceeded) {
		t.Fatalf("Complete() error = %v, want context.DeadlineExceeded", err)
	}

	if timeoutErr, ok := errors.AsType[net.Error](err); !ok || !timeoutErr.Timeout() {
		t.Fatalf("Complete() error = %v, want a network timeout", err)
	}

	_, err = client.Complete(t.Context(), req)
	if !errors.Is(err, errResponseBreakerOpen) || calls.Load() != 1 {
		t.Fatalf("Complete() error/HTTP calls = %v/%d, want open breaker/1", err, calls.Load())
	}
}

func TestCompleteAttachesInputImagesToLastUserMessage(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeRequestBody(t, r)
		assertCompleteRequestCommonBody(t, body)
		assertCompletionImageInput(t, body["input"])
		testutil.WriteResponsesCompleted(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"image answer","annotations":[]}]}]}`)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{Timeout: time.Second})

	got, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages: []ai.Message{
			{Role: testRoleSystem, Content: testInstructions},
			{Role: testRoleUser, Content: "describe image"},
		},
		InputImages: []ai.ImageGenerationInputImage{{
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
		testutil.WriteResponsesCompleted(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[]}`)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", "", 0, &ClientOptions{Timeout: time.Second})
	_, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages: []ai.Message{{Role: testRoleUser, Content: "describe"}},
		InputImages: []ai.ImageGenerationInputImage{{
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

			got, err := client.Complete(t.Context(), &ai.CompletionRequest{
				Messages:        []ai.Message{{Role: testRoleUser, Content: "hi"}},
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
		testutil.WriteResponsesCompleted(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"web result","annotations":[]}]}]}`)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{Timeout: time.Second})

	got, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages: []ai.Message{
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

		testutil.WriteResponsesCompleted(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"{}","annotations":[]}]}]}`)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{Timeout: time.Second})

	got, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages: []ai.Message{
			{Role: testRoleSystem, Content: testInstructions},
			{Role: testRoleUser, Content: "hi"},
		},
		CacheKey: testCacheKey,
		ResponseFormat: &ai.ResponseFormat{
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

	got := completeWithRawResponse(t, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-0","type":"message","status":"completed","phase":"commentary","role":"assistant","content":[{"type":"output_text","text":"{\"tool_calls\":[{\"type\":\"function\",\"function\":{\"name\":\"web_search\",\"arguments\":{\"query\":\"닌텐도\"}}}]}","annotations":[]}]},{"id":"ws-1","type":"web_search_call","status":"completed","action":{"type":"search","query":"닌텐도","queries":["닌텐도"]}},{"id":"msg-1","type":"message","status":"completed","phase":"final_answer","role":"assistant","content":[{"type":"output_text","text":"{\"response_mode\":\"answer\",\"answer_body\":\"정답\",\"search_status\":\"web_search_used\",\"sources\":[]}","annotations":[]}]}]}`)

	if got.Text != "{\"response_mode\":\"answer\",\"answer_body\":\"정답\",\"search_status\":\"web_search_used\",\"sources\":[]}" {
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

				testutil.WriteResponsesCompleted(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"`+tc.wantModel+`","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"ok","annotations":[]}]}]}`)
			}))
			defer server.Close()

			client := NewClient(server.URL, "api-key", "gpt-test", "", 0.4, &ClientOptions{Timeout: time.Second})

			got, err := client.Complete(t.Context(), &ai.CompletionRequest{
				Messages: []ai.Message{{Role: testRoleUser, Content: "hi"}},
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

				testutil.WriteResponsesCompleted(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"ok","annotations":[]}]}]}`)
			}))
			defer server.Close()

			client := NewClient(server.URL, "api-key", "gpt-test", "", 0.4, &ClientOptions{Timeout: time.Second})

			got, err := client.Complete(t.Context(), &ai.CompletionRequest{
				Messages:    []ai.Message{{Role: testRoleUser, Content: "hi"}},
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

		testutil.WriteResponsesCompleted(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"kimi-k2.6","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"ok","annotations":[]}]}]}`)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", "", 0.4, &ClientOptions{Timeout: time.Second})

	got, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages:    []ai.Message{{Role: testRoleUser, Content: "hi"}},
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

func TestStreamKimi26ResponsesForcesTemperatureOne(t *testing.T) {
	t.Parallel()

	reqTemp := 0.2
	client := NewClient("http://proxy.example", "api-key", "gpt-test", "", 0.4, &ClientOptions{Timeout: time.Second})

	raw, err := client.buildStreamRequestBody(&ai.CompletionRequest{
		Messages:    []ai.Message{{Role: testRoleUser, Content: "hi"}},
		Model:       "kimi-2.6",
		Temperature: &reqTemp,
	})
	if err != nil {
		t.Fatalf("buildStreamRequestBody() error = %v", err)
	}

	var body map[string]any

	if err := jsonv2.Unmarshal(raw, &body); err != nil {
		t.Fatalf("jsonv2.Unmarshal() error = %v", err)
	}

	if got := body["temperature"]; got != float64(1) {
		t.Fatalf("temperature = %#v, want %#v", got, float64(1))
	}
}

func TestCompleteRejectsEmptyChoices(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		testutil.WriteResponsesCompleted(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[]}`)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", "", 0, &ClientOptions{
		Timeout:             time.Second,
		BreakerEnabled:      true,
		BreakerFailureCount: 5,
	})

	_, err := client.Complete(t.Context(), &ai.CompletionRequest{Messages: []ai.Message{{Role: testRoleUser, Content: "hi"}}})
	if !errors.Is(err, sharedllm.ErrOpenAIEmptyOutput) {
		t.Fatalf("Complete() error = %v, want %v", err, sharedllm.ErrOpenAIEmptyOutput)
	}
}

func TestCompleteCircuitBreakerOpensAfterRepeatedFailures(t *testing.T) {
	t.Parallel()

	hits := 0

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		hits++

		http.Error(w, "upstream failed", http.StatusBadGateway)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", "", 0, &ClientOptions{
		Timeout:             time.Second,
		BreakerEnabled:      true,
		BreakerFailureCount: 5,
	})

	for i := range 5 {
		_, err := client.Complete(t.Context(), &ai.CompletionRequest{Messages: []ai.Message{{Role: testRoleUser, Content: "hi"}}})
		if err == nil {
			t.Fatalf("Complete() error = nil on attempt %d", i+1)
		}
	}

	hitsAfterFailures := hits

	_, err := client.Complete(t.Context(), &ai.CompletionRequest{Messages: []ai.Message{{Role: testRoleUser, Content: "hi"}}})
	if !errors.Is(err, errResponseBreakerOpen) {
		t.Fatalf("Complete() error = %v, want errResponseBreakerOpen", err)
	}

	if hits != hitsAfterFailures {
		t.Fatalf("server hits after open-state call = %d, want %d", hits, hitsAfterFailures)
	}
}

func TestCompleteCircuitBreakerIgnoresIsolatedResearchFailures(t *testing.T) {
	t.Parallel()

	hits := 0
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		hits++

		http.Error(w, "upstream failed", http.StatusBadGateway)
	}))

	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", "", 0, &ClientOptions{
		Timeout:             time.Second,
		BreakerEnabled:      true,
		BreakerFailureCount: 2,
	})
	isolate := &ai.CompletionRequest{
		Messages:              []ai.Message{{Role: testRoleUser, Content: testResearchPrompt}},
		DisableRetries:        true,
		DisableCircuitBreaker: true,
	}

	for range 3 {
		if _, err := client.Complete(t.Context(), isolate); err == nil {
			t.Fatal("isolated Complete() error = nil")
		}
	}

	hitsAfterResearch := hits
	ordinary := &ai.CompletionRequest{Messages: []ai.Message{{Role: testRoleUser, Content: "synthesis"}}}

	if _, err := client.Complete(t.Context(), ordinary); err == nil || errors.Is(err, errResponseBreakerOpen) {
		t.Fatalf("first synthesis Complete() error = %v, want upstream failure through closed breaker", err)
	}

	if hits <= hitsAfterResearch {
		t.Fatalf("synthesis request did not reach upstream: hits=%d research_hits=%d", hits, hitsAfterResearch)
	}
}

func TestCompleteParsesSSEResponses(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assertCompleteRequest(t, r, true)
		writeTestSSE(t, w,
			"event: response.created\n"+
				"data: {\"type\":\"response.created\"}\n\n",
			"event: response.output_text.delta\n"+
				"data: {\"type\":\"response.output_text.delta\",\"delta\":\"hello\"}\n\n",
			"event: response.output_text.delta\n"+
				"data: {\"type\":\"response.output_text.delta\",\"delta\":\" world\"}\n\n",
			"event: response.completed\n"+
				"data: {\"type\":\"response.completed\",\"response\":{\"model\":\"gpt-test\",\"status\":\"completed\",\"usage\":{\"input_tokens\":12,\"input_tokens_details\":{\"cached_tokens\":3},\"output_tokens\":5,\"output_tokens_details\":{\"reasoning_tokens\":2},\"total_tokens\":17}}}\n\n",
		)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{Timeout: time.Second})

	got, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages:       []ai.Message{{Role: testRoleSystem, Content: testInstructions}, {Role: testRoleUser, Content: "hi"}},
		CacheKey:       testCacheKey,
		AllowWebSearch: true,
	})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if got.Text != "hello world" {
		t.Fatalf("Complete().Text = %q, want %q", got.Text, "hello world")
	}

	if got.Model != testModelName {
		t.Fatalf("Complete().Model = %q, want %q", got.Model, testModelName)
	}

	if got.Usage.TotalTokens != 17 || got.Usage.CachedInput != 3 || got.Usage.ReasoningOutput != 2 {
		t.Fatalf("Complete().Usage = %#v", got.Usage)
	}
}

func TestCompleteRejectsEmptyCompletedOutput(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeTestSSE(t, w,
			"event: response.completed\n"+
				"data: {\"type\":\"response.completed\",\"response\":{\"model\":\"gpt-test\",\"usage\":{}}}\n\n",
		)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{Timeout: time.Second})

	_, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages: []ai.Message{{Role: testRoleUser, Content: "hi"}},
	})
	if !errors.Is(err, sharedllm.ErrOpenAIEmptyOutput) {
		t.Fatalf("Complete() error = %v, want %v", err, sharedllm.ErrOpenAIEmptyOutput)
	}
}

func TestCompleteFailsOnBrokenCompletedEventAfterDelta(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeTestSSE(t, w,
			"event: response.output_text.delta\n"+
				"data: {\"type\":\"response.output_text.delta\",\"delta\":\"partial ok\"}\n\n",
			"event: response.completed\n"+
				"data: {\"type\":\"response.completed\",\"response\":",
		)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{Timeout: time.Second})

	_, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages: []ai.Message{{Role: testRoleUser, Content: "hi"}},
	})
	if err == nil || !strings.Contains(err.Error(), "decode response.completed") {
		t.Fatalf("Complete() error = %v, want broken completed event failure", err)
	}
}
