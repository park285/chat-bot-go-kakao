package cliproxy

import (
	"log/slog"
	"net"
	"net/http"
	"net/url"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

const (
	moonshotAPIHost              = "api.moonshot.ai"
	deepSeekAPIHost              = "api.deepseek.com"
	DefaultResponseHeaderTimeout = 2 * time.Minute
	minImagesRequestTimeout      = 5 * time.Minute
)

func isMoonshotHostURL(rawURL string) bool {
	return baseURLHostMatches(rawURL, moonshotAPIHost)
}

func isDeepSeekHostURL(rawURL string) bool {
	return baseURLHostMatches(rawURL, deepSeekAPIHost)
}

func baseURLHostMatches(rawURL, apiHost string) bool {
	parsed, err := url.Parse(strings.TrimSpace(rawURL))
	if err != nil || parsed.Host == "" {
		return false
	}

	host := strings.ToLower(parsed.Hostname())

	return host == apiHost || strings.HasSuffix(host, "."+apiHost)
}

type ClientOptions struct {
	Recorder              analytics.Recorder
	Logger                *slog.Logger
	Timeout               time.Duration
	DialTimeout           time.Duration
	ResponseHeaderTimeout time.Duration
	IdleConnTimeout       time.Duration
	MaxIdleConns          int
	MaxIdleConnsPerHost   int
	DisableRequestTimeout bool
	BreakerEnabled        bool
	BreakerInterval       time.Duration
	BreakerOpenTimeout    time.Duration
	BreakerFailureCount   uint32
	BreakerHalfOpenMax    uint32
	Provider              string
}

func withDefaultClientOptions(opt *ClientOptions) ClientOptions {
	normalizedOpt := ClientOptions{}

	if opt != nil {
		normalizedOpt = *opt
	}

	if normalizedOpt.DisableRequestTimeout {
		normalizedOpt.Timeout = 0
	} else {
		normalizedOpt.Timeout = defaultPositiveDuration(normalizedOpt.Timeout, time.Minute)
	}

	normalizedOpt.DialTimeout = defaultPositiveDuration(normalizedOpt.DialTimeout, 3*time.Second)
	normalizedOpt.ResponseHeaderTimeout = defaultPositiveDuration(
		normalizedOpt.ResponseHeaderTimeout,
		DefaultResponseHeaderTimeout,
	)
	normalizedOpt.IdleConnTimeout = defaultPositiveDuration(normalizedOpt.IdleConnTimeout, 90*time.Second)
	normalizedOpt.MaxIdleConns = defaultPositiveInt(normalizedOpt.MaxIdleConns, 20)
	normalizedOpt.MaxIdleConnsPerHost = defaultPositiveInt(normalizedOpt.MaxIdleConnsPerHost, 20)
	normalizedOpt.BreakerInterval = defaultPositiveDuration(normalizedOpt.BreakerInterval, time.Minute)
	normalizedOpt.BreakerOpenTimeout = defaultPositiveDuration(normalizedOpt.BreakerOpenTimeout, 30*time.Second)
	normalizedOpt.BreakerFailureCount = defaultPositiveUint32(normalizedOpt.BreakerFailureCount, 5)
	normalizedOpt.BreakerHalfOpenMax = defaultPositiveUint32(normalizedOpt.BreakerHalfOpenMax, 1)

	return normalizedOpt
}

func defaultPositiveUint32(value, fallback uint32) uint32 {
	if value > 0 {
		return value
	}

	return fallback
}

func defaultPositiveDuration(value, fallback time.Duration) time.Duration {
	if value > 0 {
		return value
	}

	return fallback
}

func defaultPositiveInt(value, fallback int) int {
	if value > 0 {
		return value
	}

	return fallback
}

func newTransport(opt *ClientOptions) *http.Transport {
	normalizedOpt := withDefaultClientOptions(opt)

	return &http.Transport{
		Proxy:                 http.ProxyFromEnvironment,
		MaxIdleConns:          normalizedOpt.MaxIdleConns,
		MaxIdleConnsPerHost:   normalizedOpt.MaxIdleConnsPerHost,
		IdleConnTimeout:       normalizedOpt.IdleConnTimeout,
		ResponseHeaderTimeout: normalizedOpt.ResponseHeaderTimeout,
		DialContext: (&net.Dialer{
			Timeout:   normalizedOpt.DialTimeout,
			KeepAlive: 30 * time.Second,
		}).DialContext,
		TLSHandshakeTimeout: 5 * time.Second,
	}
}

func newImagesHTTPClient(base *http.Transport, requestTimeout time.Duration) *http.Client {
	transport := base.Clone()

	// Images API는 헤더가 오기 전에 생성이 끝나야 해서 first-byte까지 수 분이 걸린다.
	// 헤더 상한을 지우는 대신 Client.Timeout으로 전체 교환을 묶는다.
	transport.ResponseHeaderTimeout = 0

	return &http.Client{
		Transport: transport,
		Timeout:   max(requestTimeout, minImagesRequestTimeout),
	}
}

func normalizeBaseURL(baseURL string) string {
	baseURL = strings.TrimRight(strings.TrimSpace(baseURL), "/")
	if baseURL == "" {
		return ""
	}

	if strings.HasSuffix(baseURL, "/v1") {
		return baseURL
	}

	return baseURL + "/v1"
}

func normalizeBaseURLForProvider(p provider, baseURL string) string {
	if p == providerGoogleChatCompletions {
		return strings.TrimRight(strings.TrimSpace(baseURL), "/")
	}

	return normalizeBaseURL(baseURL)
}

func resolveProvider(rawProvider, baseURL string) provider {
	switch normalizeProviderName(rawProvider) {
	case string(providerGoogleChatCompletions):
		return providerGoogleChatCompletions
	case string(providerMoonshotChatCompletions):
		return providerMoonshotChatCompletions
	case string(providerDeepSeekChatCompletions):
		return providerDeepSeekChatCompletions
	case string(providerOpenAIResponses):
		return providerOpenAIResponses
	}

	lowerBaseURL := strings.ToLower(strings.TrimSpace(baseURL))
	if strings.Contains(lowerBaseURL, "generativelanguage.googleapis.com") && strings.Contains(lowerBaseURL, "/openai") {
		return providerGoogleChatCompletions
	}

	if strings.Contains(lowerBaseURL, "aiplatform.googleapis.com") && strings.Contains(lowerBaseURL, "/endpoints/openapi") {
		return providerGoogleChatCompletions
	}

	if isMoonshotHostURL(lowerBaseURL) {
		return providerMoonshotChatCompletions
	}

	if isDeepSeekHostURL(lowerBaseURL) {
		return providerDeepSeekChatCompletions
	}

	return providerOpenAIResponses
}

func normalizeProviderName(raw string) string {
	switch strings.ToLower(strings.TrimSpace(raw)) {
	case "", "auto":
		return ""
	case "openai_responses":
		return "openai_responses"
	case string(providerGoogleChatCompletions):
		return string(providerGoogleChatCompletions)
	case "moonshot_chat_completions":
		return "moonshot_chat_completions"
	case string(providerDeepSeekChatCompletions):
		return string(providerDeepSeekChatCompletions)
	default:
		return strings.ToLower(strings.TrimSpace(raw))
	}
}
