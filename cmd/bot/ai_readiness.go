package main

import (
	"context"
	"fmt"
	"net"
	"net/http"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/openaicompat"
)

func newAIReadinessClient() *http.Client {
	return &http.Client{
		Timeout: 5 * time.Second,
		Transport: &http.Transport{
			Proxy:               http.ProxyFromEnvironment,
			DialContext:         (&net.Dialer{Timeout: 2 * time.Second}).DialContext,
			TLSHandshakeTimeout: 2 * time.Second,
			// 연결 재사용 시 transport가 GET을 자동 재시도하는 경로를 차단한다.
			DisableKeepAlives: true,
		},
		// 인증 헤더를 다른 대상에 보내거나 redirect를 성공으로 간주하지 않는다.
		CheckRedirect: func(_ *http.Request, _ []*http.Request) error {
			return http.ErrUseLastResponse
		},
	}
}

func checkAIProviderReadiness(ctx context.Context, cfg *config.Config, client *http.Client) error {
	// 환경 변수와 프로필 해석은 LoadBot에만 맡기고 검증된 실효 설정을 사용한다.
	providers := [...]struct {
		name    string
		url     string
		key     string
		enabled bool
	}{
		{
			name:    "OpenAI",
			url:     openaicompat.OpenAIBaseURL + "/models",
			key:     cfg.OpenAIAPIKey,
			enabled: cfg.RequiresOpenAIClient(),
		},
		{
			name:    "DeepSeek",
			url:     openaicompat.DeepSeekBaseURL + "/models",
			key:     cfg.DeepSeekAPIKey,
			enabled: cfg.ChatProvider == config.ChatProviderDeepSeek,
		},
	}

	for _, provider := range providers {
		if !provider.enabled {
			continue
		}

		request, err := http.NewRequestWithContext(ctx, http.MethodGet, provider.url, http.NoBody)
		if err != nil {
			return fmt.Errorf("%s authenticated readiness request failed", provider.name)
		}

		request.Header.Set("Authorization", "Bearer "+provider.key)

		response, err := client.Do(request)
		if err != nil {
			// 원문 오류에는 인증 헤더나 proxy 자격 증명이 포함될 수 있다.
			return fmt.Errorf("%s authenticated readiness probe failed", provider.name)
		}

		// readiness는 상태 코드만 확인하며 응답 본문을 읽거나 출력하지 않는다.
		if err := response.Body.Close(); err != nil {
			return fmt.Errorf("%s authenticated readiness response close failed", provider.name)
		}

		if response.StatusCode < http.StatusOK || response.StatusCode >= http.StatusMultipleChoices {
			return fmt.Errorf("%s authenticated readiness probe failed: HTTP %d", provider.name, response.StatusCode)
		}
	}

	return nil
}
