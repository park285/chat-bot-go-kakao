package vertexai

import (
	"io"
	"net/http"
	"net/http/httptest"
	"sync"
	"testing"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

const (
	testAPIKey       = "test-key"
	testPriorityTier = "priority"
)

const priorityStreamBody = "data: {\"candidates\":[{\"content\":{\"role\":\"model\",\"parts\":[{\"text\":\"ok\"}]},\"finishReason\":\"STOP\"}],\"usageMetadata\":{\"promptTokenCount\":3,\"candidatesTokenCount\":1,\"totalTokenCount\":4,\"trafficType\":\"ON_DEMAND_PRIORITY\"}}\n\n"

func TestVertexServiceTierSendsPriorityHeaderOnEveryRequestPath(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		name       string
		tier       string
		request    *ai.CompletionRequest
		wantHeader string
		wantErr    bool
	}{
		{name: "priority text", tier: testPriorityTier, request: textRequest(), wantHeader: testPriorityTier},
		{name: "priority agentic video", tier: testPriorityTier, request: mixedVideoRequest(ai.VideoProcessingAgentic), wantHeader: testPriorityTier, wantErr: true},
		{name: "standard text", tier: "standard", request: textRequest()},
		{name: "default text", tier: "", request: textRequest()},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			var (
				mu      sync.Mutex
				headers []string
			)

			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
				mu.Lock()

				headers = append(headers, r.Header.Get(sharedRequestTypeHeader))

				mu.Unlock()
				w.Header().Set("Content-Type", "text/event-stream")

				if _, err := io.WriteString(w, priorityStreamBody); err != nil {
					t.Error(err)
				}
			}))
			t.Cleanup(server.Close)

			options, err := vertexHTTPOptions(server.URL, tc.tier)
			if err != nil {
				t.Fatal(err)
			}

			sdk, err := genai.NewClient(t.Context(), &genai.ClientConfig{Backend: genai.BackendVertexAI, APIKey: testAPIKey, HTTPClient: server.Client(), HTTPOptions: options})
			if err != nil {
				t.Fatal(err)
			}

			if _, err := newClient(sdk.Models, testVertexModel).Complete(t.Context(), tc.request); (err != nil) != tc.wantErr {
				t.Fatalf("Complete() error = %v, wantErr %v", err, tc.wantErr)
			}

			mu.Lock()
			defer mu.Unlock()

			if len(headers) != 1 || headers[0] != tc.wantHeader {
				t.Fatalf("%s headers = %q; want one request with %q", sharedRequestTypeHeader, headers, tc.wantHeader)
			}
		})
	}
}

func TestVertexServiceTierRejectsUnknownTier(t *testing.T) {
	t.Parallel()

	if _, err := vertexHTTPOptions("", "flex"); err == nil {
		t.Fatal("flex tier accepted; want error")
	}
}

func TestVertexRecordsObservedTrafficTypeAsServiceTier(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		traffic genai.TrafficType
		want    string
	}{
		{genai.TrafficTypeOnDemandPriority, testPriorityTier},
		{genai.TrafficTypeOnDemand, "standard"},
		{genai.TrafficTypeProvisionedThroughput, "provisioned"},
		{"ON_DEMAND_FUTURE", "on_demand_future"},
		{"", ""},
	} {
		response := responseChunk("ok", genai.FinishReasonStop)

		response.UsageMetadata = &genai.GenerateContentResponseUsageMetadata{PromptTokenCount: 3, CandidatesTokenCount: 1, TrafficType: tc.traffic}

		client := newClient(&stubModels{streamResponses: []streamItem{{response: response}}}, testVertexModel)
		recorder := &analyticsRecorder{}

		client.recorder = recorder
		client.region = "global"

		result, err := client.Complete(t.Context(), textRequest())
		if err != nil || result.Billing.ServiceTier != tc.want || len(recorder.values) != 1 || recorder.values[0].Billing.ServiceTier != tc.want {
			t.Fatalf("traffic %q: tier=%q observations=%+v err=%v; want %q", tc.traffic, result.Billing.ServiceTier, recorder.values, err, tc.want)
		}
	}
}
