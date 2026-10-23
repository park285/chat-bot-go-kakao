package main

import (
	"bytes"
	"errors"
	"fmt"
	"net/http"
	"net/http/httptest"
	"net/url"
	"slices"
	"strings"
	"sync"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

const (
	readinessOpenAIHost   = "api.openai.com"
	readinessDeepSeekHost = "api.deepseek.com"
)

func TestAIProviderReadinessSelectsAuthenticatedTargets(t *testing.T) {
	for _, tc := range []struct {
		name     string
		provider string
		draw     bool
		want     []string
	}{
		{name: "vertex without draw", provider: config.ChatProviderVertex},
		{name: "gemini without draw", provider: config.ChatProviderGemini},
		{name: "anthropic without draw", provider: config.ChatProviderAnthropic},
		{name: "native draw", provider: config.ChatProviderVertex, draw: true, want: []string{readinessOpenAIHost}},
		{name: "default openai chat", want: []string{readinessOpenAIHost}},
		{name: "openai chat", provider: config.ChatProviderOpenAI, want: []string{readinessOpenAIHost}},
		{name: "openai chat and draw share one probe", provider: config.ChatProviderOpenAI, draw: true, want: []string{readinessOpenAIHost}},
		{name: "deepseek chat", provider: config.ChatProviderDeepSeek, want: []string{readinessDeepSeekHost}},
		{name: "deepseek chat and openai draw", provider: config.ChatProviderDeepSeek, draw: true, want: []string{readinessOpenAIHost, readinessDeepSeekHost}},
	} {
		t.Run(tc.name, func(t *testing.T) {
			cfg := &config.Config{
				ChatProvider:   tc.provider,
				DrawEnabled:    tc.draw,
				OpenAIAPIKey:   "openai-readiness-canary",
				DeepSeekAPIKey: "deepseek-readiness-canary",
			}
			recorder := &readinessTargetRecorder{keys: map[string]string{
				readinessOpenAIHost:   cfg.OpenAIAPIKey,
				readinessDeepSeekHost: cfg.DeepSeekAPIKey,
			}}
			server := httptest.NewServer(recorder)
			t.Cleanup(server.Close)

			if err := checkAIProviderReadiness(t.Context(), cfg, localAIReadinessClient(t, server.URL)); err != nil {
				t.Fatalf("readiness failed: %v", err)
			}

			recorder.mu.Lock()
			defer recorder.mu.Unlock()

			// 대상과 인증뿐 아니라 중복 검사 및 불필요한 native 호출도 검출합니다.
			slices.Sort(recorder.hosts)

			want := slices.Clone(tc.want)
			slices.Sort(want)

			if !slices.Equal(recorder.hosts, want) {
				t.Fatalf("readiness targets = %v, want %v", recorder.hosts, want)
			}
		})
	}
}

type readinessTargetRecorder struct {
	mu    sync.Mutex
	hosts []string
	keys  map[string]string
}

func (recorder *readinessTargetRecorder) ServeHTTP(w http.ResponseWriter, r *http.Request) {
	recorder.mu.Lock()
	defer recorder.mu.Unlock()

	recorder.hosts = append(recorder.hosts, r.Host)

	key := recorder.keys[r.Host]

	if r.Method != http.MethodGet || r.URL.RequestURI() != "/v1/models" || key == "" {
		w.WriteHeader(http.StatusBadRequest)

		return
	}

	if r.Header.Get("Authorization") != "Bearer "+key {
		w.WriteHeader(http.StatusUnauthorized)

		return
	}

	w.WriteHeader(http.StatusNoContent)
}

func TestAIProviderReadinessRejectsHTTPFailuresWithoutDisclosingSecrets(t *testing.T) {
	for _, status := range []int{200, 204, 299, 300, 302, 307, 401, 403, 429, 500} {
		t.Run(http.StatusText(status)+fmt.Sprint(status), func(t *testing.T) {
			const (
				key            = "readiness-key-canary"
				body           = "readiness-private-body-canary"
				redirectSecret = "redirect-secret-canary"
			)

			var mu sync.Mutex

			calls := 0

			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
				mu.Lock()

				calls++
				mu.Unlock()

				if r.URL.Path != "/v1/models" {
					// 리다이렉트를 따라가면 성공하므로 최초 3xx 거절과 구분됩니다.
					w.WriteHeader(http.StatusNoContent)

					return
				}

				w.Header().Set("Location", "https://api.openai.com/redirected?token="+redirectSecret)
				w.WriteHeader(status)

				if status != http.StatusNoContent {
					testutil.WriteResponse(t, w, body+" "+key)
				}
			}))
			t.Cleanup(server.Close)

			cfg := &config.Config{
				ChatProvider: config.ChatProviderOpenAI,
				OpenAIAPIKey: key,
			}

			err := checkAIProviderReadiness(t.Context(), cfg, localAIReadinessClient(t, server.URL))
			wantFailure := status < 200 || status >= 300

			if (err != nil) != wantFailure {
				t.Fatalf("status %d: error = %v, want failure %t", status, err, wantFailure)
			}

			if err != nil {
				var output bytes.Buffer

				reportStartupFailure(&output, "check AI providers", err)

				for _, secret := range []string{key, body, redirectSecret} {
					if strings.Contains(err.Error(), secret) || strings.Contains(output.String(), secret) {
						t.Fatal("readiness failure disclosed private response or credential")
					}
				}
			}

			mu.Lock()
			defer mu.Unlock()

			if calls != 1 {
				t.Fatalf("HTTP calls = %d, want exactly one without redirect or retry", calls)
			}
		})
	}
}

func TestAIProviderReadinessRejectsConnectionFailure(t *testing.T) {
	server := httptest.NewServer(http.HandlerFunc(func(http.ResponseWriter, *http.Request) {
		t.Error("closed readiness server received a request")
	}))
	server.Close()

	cfg := &config.Config{
		ChatProvider:   config.ChatProviderDeepSeek,
		DeepSeekAPIKey: "connection-failure-key-canary",
	}

	err := checkAIProviderReadiness(t.Context(), cfg, localAIReadinessClient(t, server.URL))
	if err == nil {
		t.Fatal("unreachable provider was accepted as ready")
	}

	if strings.Contains(err.Error(), cfg.DeepSeekAPIKey) {
		t.Fatal("connection failure disclosed provider credential")
	}
}

// 공식 endpoint는 바꾸지 않고 전송만 loopback으로 제한하여 운영 API 접근을 막습니다.
func localAIReadinessClient(t *testing.T, serverURL string) *http.Client {
	t.Helper()

	target, err := url.Parse(serverURL)
	if err != nil {
		t.Fatal(err)
	}

	transport := &http.Transport{}
	t.Cleanup(transport.CloseIdleConnections)

	client := newAIReadinessClient()

	client.Transport = aiReadinessLocalTransport{target: target, transport: transport}

	return client
}

type aiReadinessLocalTransport struct {
	target    *url.URL
	transport *http.Transport
}

func (local aiReadinessLocalTransport) RoundTrip(request *http.Request) (*http.Response, error) {
	if request.URL.Scheme != "https" {
		return nil, errors.New("readiness request must use HTTPS")
	}

	forwarded := request.Clone(request.Context())

	forwarded.Host = request.URL.Host
	forwarded.URL.Scheme = local.target.Scheme
	forwarded.URL.Host = local.target.Host

	return local.transport.RoundTrip(forwarded)
}
