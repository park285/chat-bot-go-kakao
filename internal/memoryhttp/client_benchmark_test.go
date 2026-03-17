package memoryhttp

import (
	"errors"
	"fmt"
	"io"
	"net"
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/memorytransport"
)

func BenchmarkLoadContextTransport(b *testing.B) {
	server := newBenchmarkMemoryServer(benchmarkLoadContextResponseBody())
	defer server.Close()

	request := benchmarkLoadContextRequest()

	for _, bench := range benchmarkLoadContextClients(server.URL) {
		runLoadContextBenchmark(b, bench.name, bench.client, request)
	}
}

func benchmarkLoadContextResponseBody() []byte {
	return []byte(`{"personal":{"hits":[{"id":"mem-1","score":0.91}],"records":[{"id":"mem-1","title":"title","summary":"summary","body":"body","importance":0.9,"createdAt":"2026-03-17T00:00:00Z","updatedAt":"2026-03-17T00:05:00Z"}]},"knowledge":{"hits":[{"id":"know-1","score":0.73}],"records":[{"id":"know-1","title":"title","summary":"summary","body":"body","importance":0.6,"createdAt":"2026-03-16T00:00:00Z","updatedAt":"2026-03-16T00:05:00Z"}]}}`)
}

func newBenchmarkMemoryServer(responseBody []byte) *httptest.Server {
	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != "/internal/memory/context" {
			http.NotFound(w, r)
			return
		}

		if r.Method != http.MethodPost {
			w.WriteHeader(http.StatusMethodNotAllowed)
			return
		}

		if err := discardAndCloseRequestBody(r.Body); err != nil {
			http.Error(w, http.StatusText(http.StatusInternalServerError), http.StatusInternalServerError)
			return
		}

		w.Header().Set("Content-Type", "application/json")
		w.WriteHeader(http.StatusOK)

		if _, err := w.Write(responseBody); err != nil {
			return
		}
	}))
}

func discardAndCloseRequestBody(body io.ReadCloser) error {
	if _, err := io.Copy(io.Discard, body); err != nil {
		if closeErr := body.Close(); closeErr != nil {
			return errors.Join(
				fmt.Errorf("discard request body: %w", err),
				fmt.Errorf("close request body: %w", closeErr),
			)
		}

		return fmt.Errorf("discard request body: %w", err)
	}

	if err := body.Close(); err != nil {
		return fmt.Errorf("close request body: %w", err)
	}

	return nil
}

func benchmarkLoadContextRequest() memorytransport.ContextRequest {
	return memorytransport.ContextRequest{
		RoomID:           "room-1",
		ThreadID:         "12345",
		UserID:           "user-1",
		Query:            "오늘 방송 시간 알려줘",
		IncludeKnowledge: true,
	}
}

type loadContextBenchmark struct {
	name   string
	client *Client
}

func benchmarkLoadContextClients(baseURL string) []loadContextBenchmark {
	return []loadContextBenchmark{
		{
			name: "legacy_transport",
			client: &Client{
				baseURL: baseURL,
				httpClient: &http.Client{
					Timeout: 5 * time.Second,
				},
			},
		},
		{
			name:   "default_transport",
			client: NewClient(baseURL, "", ClientOptions{Timeout: 5 * time.Second}),
		},
		{
			name: "explicit_tuned_transport",
			client: &Client{
				baseURL: baseURL,
				httpClient: &http.Client{
					Timeout: 5 * time.Second,
					Transport: &http.Transport{
						MaxIdleConns:          64,
						MaxIdleConnsPerHost:   64,
						IdleConnTimeout:       90 * time.Second,
						ResponseHeaderTimeout: time.Second,
						DialContext: (&net.Dialer{
							Timeout:   time.Second,
							KeepAlive: 30 * time.Second,
						}).DialContext,
						TLSHandshakeTimeout: time.Second,
					},
				},
			},
		},
	}
}

func runLoadContextBenchmark(b *testing.B, name string, client *Client, request memorytransport.ContextRequest) {
	b.Helper()

	b.Run(name, func(b *testing.B) {
		b.ReportAllocs()
		b.SetParallelism(16)

		ctx := b.Context()
		b.RunParallel(func(pb *testing.PB) {
			for pb.Next() {
				if _, err := client.LoadContext(ctx, request); err != nil {
					b.Fatal(err)
				}
			}
		})
	})
}
