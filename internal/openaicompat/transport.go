package openaicompat

import (
	"fmt"
	"log/slog"
	"net"
	"net/http"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

const (
	OpenAIBaseURL           = "https://api.openai.com/v1"
	DeepSeekBaseURL         = "https://api.deepseek.com/v1"
	minImagesRequestTimeout = 5 * time.Minute
)

type ClientOptions struct {
	Recorder              analytics.Recorder
	Logger                *slog.Logger
	Timeout               time.Duration
	DialTimeout           time.Duration
	ResponseHeaderTimeout time.Duration
	IdleConnTimeout       time.Duration
	MaxIdleConns          int
	MaxIdleConnsPerHost   int
	BreakerEnabled        bool
	BreakerInterval       time.Duration
	BreakerOpenTimeout    time.Duration
	BreakerFailureCount   uint32
	BreakerHalfOpenMax    uint32
	Provider              string
}

func (o *ClientOptions) validate() error {
	var invalid []string

	if o.Timeout <= 0 {
		invalid = append(invalid, "Timeout")
	}

	if o.DialTimeout <= 0 {
		invalid = append(invalid, "DialTimeout")
	}

	if o.ResponseHeaderTimeout <= 0 {
		invalid = append(invalid, "ResponseHeaderTimeout")
	}

	if o.IdleConnTimeout <= 0 {
		invalid = append(invalid, "IdleConnTimeout")
	}

	if o.MaxIdleConns <= 0 {
		invalid = append(invalid, "MaxIdleConns")
	}

	if o.MaxIdleConnsPerHost <= 0 {
		invalid = append(invalid, "MaxIdleConnsPerHost")
	}

	if o.BreakerEnabled {
		invalid = append(invalid, o.invalidBreakerFields()...)
	}

	if len(invalid) > 0 {
		return fmt.Errorf("openaicompat client options must be positive: %s", strings.Join(invalid, ", "))
	}

	return nil
}

func (o *ClientOptions) invalidBreakerFields() []string {
	var invalid []string

	if o.BreakerInterval <= 0 {
		invalid = append(invalid, "BreakerInterval")
	}

	if o.BreakerOpenTimeout <= 0 {
		invalid = append(invalid, "BreakerOpenTimeout")
	}

	if o.BreakerFailureCount == 0 {
		invalid = append(invalid, "BreakerFailureCount")
	}

	if o.BreakerHalfOpenMax == 0 {
		invalid = append(invalid, "BreakerHalfOpenMax")
	}

	return invalid
}

func newTransport(opt *ClientOptions) *http.Transport {
	return &http.Transport{
		Proxy:                 http.ProxyFromEnvironment,
		MaxIdleConns:          opt.MaxIdleConns,
		MaxIdleConnsPerHost:   opt.MaxIdleConnsPerHost,
		IdleConnTimeout:       opt.IdleConnTimeout,
		ResponseHeaderTimeout: opt.ResponseHeaderTimeout,
		DialContext: (&net.Dialer{
			Timeout:   opt.DialTimeout,
			KeepAlive: 30 * time.Second,
		}).DialContext,
		TLSHandshakeTimeout: 5 * time.Second,
	}
}

func newImagesHTTPClient(base *http.Transport, requestTimeout time.Duration) *http.Client {
	transport := base.Clone()

	transport.ResponseHeaderTimeout = 0

	return &http.Client{
		Transport: transport,
		Timeout:   max(requestTimeout, minImagesRequestTimeout),
	}
}
