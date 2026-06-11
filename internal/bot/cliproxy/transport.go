package cliproxy

import (
	"log/slog"
	"net"
	"net/http"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/defaults"
)

type ClientOptions struct {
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
		normalizedOpt.Timeout = defaults.PositiveDuration(normalizedOpt.Timeout, time.Minute)
	}

	normalizedOpt.DialTimeout = defaults.PositiveDuration(normalizedOpt.DialTimeout, 3*time.Second)
	normalizedOpt.ResponseHeaderTimeout = defaults.PositiveDuration(normalizedOpt.ResponseHeaderTimeout, 5*time.Second)
	normalizedOpt.IdleConnTimeout = defaults.PositiveDuration(normalizedOpt.IdleConnTimeout, 90*time.Second)
	normalizedOpt.MaxIdleConns = defaults.PositiveInt(normalizedOpt.MaxIdleConns, 20)
	normalizedOpt.MaxIdleConnsPerHost = defaults.PositiveInt(normalizedOpt.MaxIdleConnsPerHost, 20)
	normalizedOpt.BreakerInterval = defaults.PositiveDuration(normalizedOpt.BreakerInterval, time.Minute)
	normalizedOpt.BreakerOpenTimeout = defaults.PositiveDuration(normalizedOpt.BreakerOpenTimeout, 30*time.Second)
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

	if strings.Contains(lowerBaseURL, "api.moonshot.ai") {
		return providerMoonshotChatCompletions
	}

	return providerOpenAIResponses
}

func normalizeProviderName(raw string) string {
	switch strings.ToLower(strings.TrimSpace(raw)) {
	case "", "auto":
		return ""
	case "openai_responses":
		return "openai_responses"
	case "google_chat_completions":
		return "google_chat_completions"
	case "moonshot_chat_completions":
		return "moonshot_chat_completions"
	default:
		return strings.ToLower(strings.TrimSpace(raw))
	}
}
