package openaicompat

import (
	"errors"
	"fmt"
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func TestChatCompletionRejectsInvalidSingleChoiceChunk(t *testing.T) {
	for _, test := range []struct{ name, choices string }{
		{"duplicate finished index", `[{"index":0,"delta":{"content":"first"},"finish_reason":"stop"},{"index":0,"delta":{"content":"after finish"},"finish_reason":"stop"}]`},
		{"content after same-chunk stop", `[{"index":0,"delta":{"content":"first"},"finish_reason":"stop"},{"index":0,"delta":{"content":"after finish"}}]`},
		{"unexpected choice index", `[{"index":1,"delta":{"content":"other choice"},"finish_reason":"stop"}]`},
	} {
		t.Run(test.name, func(t *testing.T) {
			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
				writeTestSSE(t, w, fmt.Sprintf("data: {\"id\":\"chat-1\",\"model\":\"deepseek-test\",\"choices\":%s}\n\ndata: [DONE]\n\n", test.choices))
			}))

			defer server.Close()

			client := newTestClient(t, server.URL+"/v1", "api-key", "deepseek-test", "", &ClientOptions{Timeout: time.Second, Provider: string(providerDeepSeekChatCompletions)})
			result, err := client.Complete(t.Context(), &ai.CompletionRequest{Messages: []ai.Message{{Role: ai.MessageRoleUser, Content: "hi"}}})

			if !errors.Is(err, ai.ErrMalformedProviderEnvelope) || result.Text != "" {
				t.Fatalf("Complete=(%+v,%v); want rejected n=1 choice shape", result, err)
			}
		})
	}
}
