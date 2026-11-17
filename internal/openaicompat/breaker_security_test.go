package openaicompat

import (
	"context"
	"errors"
	"net/http"
	"net/http/httptest"
	"sync/atomic"
	"testing"
	"time"

	sharedllm "github.com/park285/shared-go/v2/pkg/llm"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

type breakerResultTestCase struct {
	name     string
	canceled bool
	err      error
	want     breakerResultClass
}

func breakerResultTestCases() []breakerResultTestCase {
	return []breakerResultTestCase{
		{name: "success", want: breakerResultSuccess},
		{name: "empty semantic output", err: sharedllm.ErrOpenAIEmptyOutput, want: breakerResultExcluded},
		{name: "malformed semantic output", err: ai.ErrMalformedModelOutput, want: breakerResultExcluded},
		{name: "no generated image", err: ai.ErrNoGeneratedImage, want: breakerResultExcluded},
		{name: "image generation refused", err: ai.ErrImageGenerationRefused, want: breakerResultExcluded},
		{name: "explicit compatibility exclusion", err: excludeFromBreakerAccounting(errors.New("compatibility retry")), want: breakerResultExcluded},
		{name: "incomplete image stream", err: ai.ErrIncompleteImageStream, want: breakerResultFailure},
		{name: "incomplete response stream", err: ai.ErrStreamIncomplete, want: breakerResultFailure},
		{name: "failed response stream", err: ai.ErrStreamFailed, want: breakerResultFailure},
		{name: "malformed provider envelope", err: ai.ErrMalformedProviderEnvelope, want: breakerResultFailure},
		{name: "unsupported token count", err: ai.ErrInputTokenCountUnsupported, want: breakerResultFailure},
		{name: "transport failure", err: errors.New("connection reset"), want: breakerResultFailure},
		{name: "caller cancellation", canceled: true, err: context.Canceled, want: breakerResultExcluded},
	}
}

func TestClassifyBreakerResultTerminalErrors(t *testing.T) {
	t.Parallel()

	options := testClientOptions()

	options.BreakerEnabled = true

	breaker := newResponseBreaker("classify", &options, breakerExcludedDomainErrors()...)

	for _, tt := range breakerResultTestCases() {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			ctx := t.Context()

			if tt.canceled {
				var cancel context.CancelFunc

				ctx, cancel = context.WithCancel(ctx)
				cancel()
			}

			if got := breaker.classifyBreakerResult(ctx, tt.err); got != tt.want {
				t.Fatalf("classifyBreakerResult(%v) = %v, want %v", tt.err, got, tt.want)
			}
		})
	}
}

func TestNewClientBreakerExcludesAllDomainErrors(t *testing.T) {
	t.Parallel()

	client := newTestClient(t, "https://openaicompat.invalid/v1", "api-key", "gpt-test", "", &ClientOptions{BreakerEnabled: true})
	if client.breaker == nil {
		t.Fatal("NewClient breaker is nil, want enabled breaker")
	}

	domainErrors := []error{
		sharedllm.ErrOpenAIEmptyOutput,
		ai.ErrMalformedModelOutput,
		ai.ErrNoGeneratedImage,
		ai.ErrImageGenerationRefused,
		ai.ErrResponseOutputTooLarge,
	}

	for _, domainErr := range domainErrors {
		if got := client.breaker.classifyBreakerResult(t.Context(), domainErr); got != breakerResultExcluded {
			t.Fatalf("classifyBreakerResult(%v) = %v, want breakerResultExcluded", domainErr, got)
		}
	}
}

func TestRefusalKeepsSentinelIdentityAndBreakerExclusion(t *testing.T) {
	t.Parallel()

	var hits atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		hits.Add(1)
		writeTestSSE(t, w, "event: response.output_text.delta\ndata: {\"type\":\"response.output_text.delta\",\"delta\":\"synthetic-rejected-partial-output\"}\n\n")
		testutil.WriteResponsesCompleted(t, w, `{"id":"resp-refusal","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-refusal","type":"message","status":"completed","role":"assistant","content":[{"type":"refusal","refusal":"cannot comply"}]}]}`)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", "", &ClientOptions{
		Timeout: time.Second, BreakerEnabled: true, BreakerFailureCount: 1, BreakerOpenTimeout: time.Minute,
	})
	req := &ai.CompletionRequest{Messages: []ai.Message{{Role: ai.MessageRoleUser, Content: "question"}}}

	for range 2 {
		result, err := client.Complete(t.Context(), req)
		if !errors.Is(err, sharedllm.ErrOpenAIRefusalOutput) || !errors.Is(err, sharedllm.ErrOpenAIEmptyOutput) {
			t.Fatalf("Complete() = %v, want refusal and empty sentinels", err)
		}

		if result.Text != "" {
			t.Fatalf("Complete().Text = %q, want empty rejected output", result.Text)
		}
	}

	if got := hits.Load(); got != 2 {
		t.Fatalf("provider hits = %d, want 2 without opening breaker", got)
	}
}

func TestMalformedProviderEnvelopeOpensBreaker(t *testing.T) {
	t.Parallel()

	var hits atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		hits.Add(1)
		writeTestSSE(t, w, "event: response.completed\ndata: {\"type\":\"response.completed\",\"response\":\n\n")
	}))

	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", "", &ClientOptions{
		Timeout: time.Second, BreakerEnabled: true, BreakerFailureCount: 2, BreakerOpenTimeout: time.Minute,
	})

	req := &ai.CompletionRequest{Messages: []ai.Message{{Role: ai.MessageRoleUser, Content: testGeneratedImagePayload}}}

	for attempt := 1; attempt <= 2; attempt++ {
		_, err := client.Complete(t.Context(), req)
		if !errors.Is(err, ai.ErrMalformedProviderEnvelope) {
			t.Fatalf("attempt %d error = %v, want %v", attempt, err, ai.ErrMalformedProviderEnvelope)
		}
	}

	if _, err := client.Complete(t.Context(), req); !errors.Is(err, errResponseBreakerOpen) {
		t.Fatalf("post-threshold error = %v, want %v", err, errResponseBreakerOpen)
	}

	if got := hits.Load(); got != 2 {
		t.Fatalf("provider hits = %d, want 2", got)
	}
}

func TestPostTerminalProviderCorruptionOpensBreaker(t *testing.T) {
	t.Parallel()

	var hits atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		hits.Add(1)
		writeTestSSE(t, w,
			"event: response.completed\ndata: {\"type\":\"response.completed\",\"response\":{\"status\":\"completed\"}}\n\n",
			"event: response.output_text.delta\ndata: {\"type\":\"response.output_text.delta\",\"delta\":\"late\"}\n\n",
		)
	}))

	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", "", &ClientOptions{
		Timeout:             time.Second,
		BreakerEnabled:      true,
		BreakerFailureCount: 2,
		BreakerOpenTimeout:  time.Minute,
	})

	req := &ai.CompletionRequest{Messages: []ai.Message{{Role: ai.MessageRoleUser, Content: testGeneratedImagePayload}}}

	for attempt := 1; attempt <= 2; attempt++ {
		if _, err := client.Complete(t.Context(), req); !errors.Is(err, ai.ErrMalformedProviderEnvelope) {
			t.Fatalf("attempt %d error = %v, want %v", attempt, err, ai.ErrMalformedProviderEnvelope)
		}
	}

	if _, err := client.Complete(t.Context(), req); !errors.Is(err, errResponseBreakerOpen) {
		t.Fatalf("post-threshold error = %v, want %v", err, errResponseBreakerOpen)
	}

	if got := hits.Load(); got != 2 {
		t.Fatalf("provider hits = %d, want 2", got)
	}
}

func TestMalformedTextCompletionEnvelopeOpensBreaker(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name    string
		payload string
	}{
		{name: "empty object", payload: `{}`},
		{name: "missing response", payload: `{"type":"response.completed"}`},
		{name: "null response", payload: `{"type":"response.completed","response":null}`},
		{name: "mismatched type", payload: `{"type":"response.in_progress","response":{}}`},
		{name: "null status", payload: `{"type":"response.completed","response":{"status":null}}`},
		{name: "numeric status", payload: `{"type":"response.completed","response":{"status":1}}`},
		{name: "object status", payload: `{"type":"response.completed","response":{"status":{}}}`},
		{name: "boolean status", payload: `{"type":"response.completed","response":{"status":true}}`},
		{name: "empty status", payload: `{"type":"response.completed","response":{"status":""}}`},
		{name: "failed status", payload: `{"type":"response.completed","response":{"status":"failed"}}`},
		{name: "incomplete status", payload: `{"type":"response.completed","response":{"status":"incomplete"}}`},
	}

	for _, tt := range tests {
		for _, withDelta := range []bool{false, true} {
			state := "without delta"

			if withDelta {
				state = "with delta"
			}

			t.Run(tt.name+"/"+state, func(t *testing.T) {
				t.Parallel()
				assertTextProviderEnvelopeOpensBreaker(t, tt.payload, withDelta)
			})
		}
	}
}

func assertTextProviderEnvelopeOpensBreaker(t *testing.T, completedData string, withDelta bool) {
	t.Helper()

	var hits atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		hits.Add(1)

		events := make([]string, 0, 2)

		if withDelta {
			events = append(events, "event: response.output_text.delta\ndata: {\"type\":\"response.output_text.delta\",\"delta\":\"partial output\"}\n\n")
		}

		events = append(events, "event: response.completed\ndata: "+completedData+"\n\n")
		writeTestSSE(t, w, events...)
	}))

	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", "", &ClientOptions{
		Timeout: time.Second, BreakerEnabled: true, BreakerFailureCount: 2, BreakerOpenTimeout: time.Minute,
	})

	req := &ai.CompletionRequest{Messages: []ai.Message{{Role: ai.MessageRoleUser, Content: testGeneratedImagePayload}}}

	for attempt := 1; attempt <= 2; attempt++ {
		if _, err := client.Complete(t.Context(), req); !errors.Is(err, ai.ErrMalformedProviderEnvelope) {
			t.Fatalf("attempt %d error = %v, want %v", attempt, err, ai.ErrMalformedProviderEnvelope)
		}
	}

	if _, err := client.Complete(t.Context(), req); !errors.Is(err, errResponseBreakerOpen) {
		t.Fatalf("post-threshold error = %v, want %v", err, errResponseBreakerOpen)
	}

	if got := hits.Load(); got != 2 {
		t.Fatalf("provider hits = %d, want 2", got)
	}
}

func TestNoGeneratedImageDoesNotOpenSharedBreaker(t *testing.T) {
	t.Parallel()

	var hits atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		attempt := hits.Add(1)
		if attempt <= 5 {
			writeTestSSE(t, w, "event: response.completed\ndata: {\"type\":\"response.completed\",\"response\":{\"id\":\"resp-1\",\"model\":\"gpt-test\",\"status\":\"completed\",\"output\":[{\"id\":\"img-1\",\"type\":\"image_generation_call\",\"status\":\"failed\"}]}}\n\n")

			return
		}

		testutil.WriteResponsesCompleted(t, w, `{"id":"resp-2","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"unrelated completion","annotations":[]}]}]}`)
	}))

	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", "", &ClientOptions{
		Timeout: time.Second, BreakerEnabled: true, BreakerFailureCount: 5, BreakerOpenTimeout: time.Minute,
	})

	imageRequest := newTestImageGenerationRequest()

	for attempt := 1; attempt <= 5; attempt++ {
		_, err := client.GenerateImage(t.Context(), imageRequest)
		if !errors.Is(err, ai.ErrNoGeneratedImage) {
			t.Fatalf("image attempt %d error = %v, want %v", attempt, err, ai.ErrNoGeneratedImage)
		}
	}

	result, err := client.Complete(t.Context(), &ai.CompletionRequest{Messages: []ai.Message{{Role: ai.MessageRoleUser, Content: "unrelated"}}})
	if err != nil {
		t.Fatalf("unrelated completion error = %v", err)
	}

	if result.Text != "unrelated completion" || hits.Load() != 6 {
		t.Fatalf("unrelated completion/result hits = %#v/%d, want text and 6 hits", result, hits.Load())
	}
}

func TestCorruptImageGenerationCallOpensBreaker(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name string
		item string
	}{
		{name: "missing result", item: `{"id":"img-1","type":"image_generation_call","status":"completed"}`},
		{name: "blank result", item: `{"id":"img-1","type":"image_generation_call","status":"completed","result":" "}`},
		{name: "invalid base64", item: `{"id":"img-1","type":"image_generation_call","status":"completed","result":"%%%"}`},
		{name: "failed terminal shape", item: `{"id":"img-1","type":"image_generation_call","status":"failed","result":"aGVsbG8="}`},
	}
	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			completedData := "{\"type\":\"response.completed\",\"response\":{\"id\":\"resp-1\",\"model\":\"gpt-test\",\"status\":\"completed\",\"output\":[" + tt.item + "]}}"
			assertImageProviderEnvelopeOpensBreaker(t, completedData)
		})
	}
}

func TestCorruptImageCompletionEnvelopeOpensBreaker(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name    string
		payload string
	}{
		{name: "missing response", payload: `{"type":"response.completed"}`},
		{name: "null response", payload: `{"type":"response.completed","response":null}`},
		{name: "mismatched terminal type", payload: `{"type":"response.in_progress","response":{"id":"resp-1","status":"completed","output":[]}}`},
		{name: "missing response id", payload: `{"type":"response.completed","response":{"status":"completed","output":[]}}`},
		{name: "non-completed status", payload: `{"type":"response.completed","response":{"id":"resp-1","status":"in_progress","output":[]}}`},
		{name: "missing output", payload: `{"type":"response.completed","response":{"id":"resp-1","status":"completed"}}`},
		{name: "null output", payload: `{"type":"response.completed","response":{"id":"resp-1","status":"completed","output":null}}`},
	}
	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			assertImageProviderEnvelopeOpensBreaker(t, tt.payload)
		})
	}
}

func assertImageProviderEnvelopeOpensBreaker(t *testing.T, completedData string) {
	t.Helper()

	var hits atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		hits.Add(1)
		writeTestSSE(t, w, "event: response.completed\ndata: "+completedData+"\n\n")
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", "", &ClientOptions{
		Timeout: time.Second, BreakerEnabled: true, BreakerFailureCount: 2, BreakerOpenTimeout: time.Minute,
	})

	req := newTestImageGenerationRequest()

	for attempt := 1; attempt <= 2; attempt++ {
		if _, err := client.GenerateImage(t.Context(), req); !errors.Is(err, ai.ErrMalformedProviderEnvelope) {
			t.Fatalf("attempt %d error = %v, want %v", attempt, err, ai.ErrMalformedProviderEnvelope)
		}
	}

	if _, err := client.GenerateImage(t.Context(), req); !errors.Is(err, errResponseBreakerOpen) {
		t.Fatalf("post-threshold error = %v, want %v", err, errResponseBreakerOpen)
	}

	if got := hits.Load(); got != 2 {
		t.Fatalf("provider hits = %d, want 2", got)
	}
}

func TestMalformedImageProviderEnvelopeOpensBreaker(t *testing.T) {
	t.Parallel()

	var hits atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		hits.Add(1)
		writeTestSSE(t, w, "data: {\"type\":\n\n")
	}))

	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", "", &ClientOptions{
		Timeout: time.Second, BreakerEnabled: true, BreakerFailureCount: 1, BreakerOpenTimeout: time.Minute,
	})

	req := newTestImageGenerationRequest()

	if _, err := client.GenerateImage(t.Context(), req); !errors.Is(err, ai.ErrMalformedProviderEnvelope) {
		t.Fatalf("malformed image envelope error = %v, want %v", err, ai.ErrMalformedProviderEnvelope)
	}

	if _, err := client.GenerateImage(t.Context(), req); !errors.Is(err, errResponseBreakerOpen) {
		t.Fatalf("post-threshold image error = %v, want %v", err, errResponseBreakerOpen)
	}

	if got := hits.Load(); got != 1 {
		t.Fatalf("image provider hits = %d, want 1", got)
	}
}

func newTestImageGenerationRequest() *ai.ImageGenerationRequest {
	return &ai.ImageGenerationRequest{
		Prompt:       testImagePrompt,
		Instructions: testDrawInstructions,
		Size:         defaultSize,
		Action:       defaultAction,
		OutputFormat: defaultOutputFormat,
	}
}
