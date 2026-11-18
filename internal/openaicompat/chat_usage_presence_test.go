package openaicompat

import (
	"fmt"
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func TestChatCompletionZeroUsageRequiresReportedTokenFields(t *testing.T) {
	for _, test := range []struct {
		name, usage string
		reported    bool
	}{
		{name: "empty object", usage: `{}`},
		{name: "missing output", usage: `{"prompt_tokens":0}`},
		{name: "explicit zero", usage: `{"prompt_tokens":0,"completion_tokens":0,"total_tokens":0}`, reported: true},
	} {
		t.Run(test.name, func(t *testing.T) {
			recorder := &observationRecorder{}
			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
				writeTestSSE(t, w, fmt.Sprintf("data: {\"id\":\"chat-1\",\"model\":\"deepseek-test\",\"choices\":[{\"index\":0,\"delta\":{\"content\":\"first\"},\"finish_reason\":\"stop\"}],\"usage\":%s}\n\ndata: [DONE]\n\n", test.usage))
			}))

			defer server.Close()

			client := newTestClient(t, server.URL+"/v1", "api-key", "deepseek-test", "", &ClientOptions{Timeout: time.Second, Provider: string(providerDeepSeekChatCompletions), Recorder: recorder})
			result, err := client.Complete(t.Context(), &ai.CompletionRequest{Messages: []ai.Message{{Role: ai.MessageRoleUser, Content: "hi"}}})

			if err != nil || result.Text != "first" || result.UsageReported != test.reported {
				t.Fatalf("Complete=(%+v,%v); want reported=%t", result, err, test.reported)
			}

			if len(recorder.observations) != 1 || recorder.observations[0].Usage.Reported != test.reported {
				t.Fatalf("observations=%+v; want reported=%t", recorder.observations, test.reported)
			}
		})
	}
}
