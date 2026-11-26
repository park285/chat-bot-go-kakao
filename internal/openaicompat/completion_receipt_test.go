package openaicompat

import (
	"errors"
	"fmt"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

const receiptFailureOutcome = "failed"

func TestChatCompletionRejectsUnsuccessfulTerminationAndKeepsUsage(t *testing.T) {
	t.Parallel()

	for _, reason := range []string{"", "length", "content_filter", "tool_calls", "stop"} {
		t.Run(reason, func(t *testing.T) {
			t.Parallel()

			recorder := &observationRecorder{}
			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
				writeTestSSE(t, w, fmt.Sprintf("data: {\"id\":\"chat-1\",\"object\":\"chat.completion.chunk\",\"model\":\"deepseek-test\",\"choices\":[{\"index\":0,\"delta\":{\"content\":\"{}\"},\"finish_reason\":%q}],\"usage\":{\"prompt_tokens\":12,\"completion_tokens\":5,\"total_tokens\":17}}\n\n", reason))
			}))

			defer server.Close()

			client := newTestClient(t, server.URL+"/v1", "api-key", "deepseek-test", "", &ClientOptions{Timeout: time.Second, Provider: string(providerDeepSeekChatCompletions), Recorder: recorder})
			result, err := client.Complete(t.Context(), &ai.CompletionRequest{Messages: []ai.Message{{Role: ai.MessageRoleUser, Content: "hi"}}})

			if reason == "stop" {
				if err != nil {
					t.Fatal(err)
				}
			} else if !errors.Is(err, ai.ErrStreamIncomplete) || result.Text != "" {
				t.Fatalf("Complete() = (%+v, %v), want incomplete stream without output", result, err)
			}

			if result.Usage.TotalTokens != 17 || len(recorder.observations) != 1 || recorder.observations[0].Usage.Output != 5 {
				t.Fatalf("usage receipt lost: result=%+v observations=%+v", result, recorder.observations)
			}
		})
	}
}

func TestImageGenerationMissingImageKeepsUsage(t *testing.T) {
	t.Parallel()

	recorder := &observationRecorder{}
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeTestSSE(t, w, "event: response.completed\ndata: {\"type\":\"response.completed\",\"response\":{\"id\":\"resp-1\",\"status\":\"completed\",\"model\":\"gpt-test\",\"output\":[],\"usage\":{\"input_tokens\":12,\"output_tokens\":5,\"total_tokens\":17}}}\n\n")
	}))

	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", "", &ClientOptions{Timeout: time.Second, Recorder: recorder})
	result, err := client.GenerateImage(t.Context(), newTestImageGenerationRequest())

	if !errors.Is(err, ai.ErrNoGeneratedImage) || result == nil || result.Usage.TotalTokens != 17 {
		t.Fatalf("GenerateImage() = (%+v, %v), want missing image with usage", result, err)
	}

	if len(recorder.observations) != 1 || recorder.observations[0].Outcome != receiptFailureOutcome || recorder.observations[0].Usage.Output != 5 {
		t.Fatalf("usage receipt lost: %+v", recorder.observations)
	}
}

func TestChatCompletionEmptyOutputKeepsUsage(t *testing.T) {
	t.Parallel()

	recorder := &observationRecorder{}
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeTestChatCompletionStream(t, w, `{"id":"chat-1","object":"chat.completion","model":"deepseek-test","choices":[{"index":0,"finish_reason":"stop","message":{"role":"assistant","content":""}}],"usage":{"prompt_tokens":12,"completion_tokens":5,"total_tokens":17}}`)
	}))

	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "deepseek-test", "", &ClientOptions{Timeout: time.Second, Provider: string(providerDeepSeekChatCompletions), Recorder: recorder})
	result, err := client.Complete(t.Context(), &ai.CompletionRequest{Messages: []ai.Message{{Role: ai.MessageRoleUser, Content: "hi"}}})

	if err == nil || result.Text != "" || result.Usage.TotalTokens != 17 || !result.UsageReported {
		t.Fatalf("Complete() = (%+v, %v), want empty output failure with usage", result, err)
	}

	if len(recorder.observations) != 1 || recorder.observations[0].Usage.Output != 5 || recorder.observations[0].Outcome != receiptFailureOutcome {
		t.Fatalf("usage receipt lost: %+v", recorder.observations)
	}
}

func TestImageEditMissingImageKeepsUsage(t *testing.T) {
	t.Parallel()

	recorder := &observationRecorder{}
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		testutil.WriteImageEditCompleted(t, w, "", `{"input_tokens":12,"output_tokens":5,"total_tokens":17,"input_tokens_details":{"text_tokens":4,"image_tokens":8}}`)
	}))

	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", "", &ClientOptions{Timeout: time.Second, Recorder: recorder})
	result, err := client.GenerateImageEdit(t.Context(), testImageEditRequest())

	if !errors.Is(err, ai.ErrMalformedProviderEnvelope) || result == nil || result.Usage.TotalTokens != 17 || result.Billing.Image == nil {
		t.Fatalf("GenerateImageEdit() = (%+v, %v), want missing image with usage", result, err)
	}

	if len(recorder.observations) != 1 || recorder.observations[0].Outcome != receiptFailureOutcome || recorder.observations[0].Usage.Output != 5 || recorder.observations[0].Billing.Image == nil {
		t.Fatalf("usage receipt lost: %+v", recorder.observations)
	}
}

func TestImageGenerationStreamRefusalIsNotABreakerFailure(t *testing.T) {
	t.Parallel()

	for name, test := range map[string]struct {
		payload string
		want    error
	}{
		"content policy": {
			payload: `{"type":"response.failed","response":{"id":"resp-1","status":"failed","error":{"code":"image_content_policy_violation","message":"private-provider-message"}}}`,
			want:    ai.ErrImageGenerationRefused,
		},
		"server error": {
			payload: `{"type":"response.failed","response":{"id":"resp-1","status":"failed","error":{"code":"server_error","message":"private-provider-message"}}}`,
			want:    ai.ErrStreamFailed,
		},
	} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
				writeTestSSE(t, w, "event: response.failed\ndata: "+test.payload+"\n\n")
			}))
			defer server.Close()

			client := newTestClient(t, server.URL+"/v1", "api-key", "gpt-test", "", &ClientOptions{Timeout: time.Second})

			_, err := client.GenerateImage(t.Context(), newTestImageGenerationRequest())
			if !errors.Is(err, test.want) || strings.Contains(err.Error(), "private-provider-message") {
				t.Fatalf("GenerateImage() error = %v, want %v without provider text", err, test.want)
			}

			if errors.Is(test.want, ai.ErrStreamFailed) && errors.Is(err, ai.ErrImageGenerationRefused) {
				t.Fatalf("GenerateImage() error = %v, want a breaker-counted stream failure", err)
			}
		})
	}
}
