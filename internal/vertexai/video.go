package vertexai

import (
	"context"
	"errors"
	"fmt"
	"path"
	"slices"
	"strings"
	"sync"
	"time"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
	"github.com/kapu/chat-bot-go-kakao/internal/youtube"
)

// 오디오 포함 저해상도 기준 추정치이므로 무음 영상은 짧게 추정된다.
const staticVideoTokensPerSecond = 100

// 문서상 agentic 지원이 확인된 모델만 허용한다.
var agenticVideoModels = map[analytics.Provider][]string{
	providerVertex: {"gemini-4-carbon", "gemini-4-argon", "gemini-3.8-flash", "gemini-3.7-flash", "gemini-3.6-flash", "gemini-3.5-flash-lite"},
	providerGemini: {"gemini-4-carbon", "gemini-4-argon", "gemini-3.8-flash", "gemini-3.6-flash", "gemini-3.5-flash-lite"},
}

func (c *Client) SupportsAgenticVideo(model string) bool {
	model = strings.TrimSpace(model)
	if model == "" {
		model = c.model
	}

	return model != "" && slices.Contains(agenticVideoModels[c.provider], strings.ToLower(path.Base(model)))
}

// EstimateVideoDurations는 선택한 재생 구간의 static 토큰 수로 길이를 추정한다.
// 공급자는 영상 끝을 넘는 구간을 자르며, 시작부터 범위를 벗어나면 0 tokens를 반환해 실패한다.
func (c *Client) EstimateVideoDurations(ctx context.Context, req *ai.CompletionRequest) ([]time.Duration, error) {
	if c == nil || c.models == nil {
		return nil, errors.New("vertex ai client is not configured")
	}

	if req == nil {
		return nil, errors.New("vertex ai video duration request is nil")
	}

	model := strings.TrimSpace(req.Model)
	if model == "" {
		model = c.model
	}

	if model == "" {
		return nil, errors.New("vertex ai model is required")
	}

	canonical, unique, err := distinctVideoURLs(req.InputVideoURLs)
	if err != nil {
		return nil, err
	}

	if !req.InputVideoClip.IsZero() && len(unique) != 1 {
		return nil, errors.New("video clip requires exactly one video input")
	}

	tokens := make([]int, len(unique))
	errs := make([]error, len(unique))

	var wg sync.WaitGroup

	for i, url := range unique {
		wg.Go(func() {
			tokens[i], errs[i] = c.countStaticVideoTokens(ctx, model, url, req.InputVideoClip)
		})
	}

	wg.Wait()

	if joined := errors.Join(errs...); joined != nil {
		return nil, joined
	}

	durations := make([]time.Duration, len(canonical))

	for i, url := range canonical {
		durations[i] = time.Duration(tokens[slices.Index(unique, url)]) * time.Second / staticVideoTokensPerSecond
	}

	return durations, nil
}

func distinctVideoURLs(rawURLs []string) (canonical, unique []string, err error) {
	canonical = make([]string, len(rawURLs))
	unique = make([]string, 0, min(len(rawURLs), youtube.MaxVideos))

	for i, raw := range rawURLs {
		var url string

		if url, err = youtube.CanonicalURL(raw); err != nil {
			return nil, nil, fmt.Errorf("video input %d: %w", i, err)
		}

		canonical[i] = url

		if slices.Contains(unique, url) {
			continue
		}

		if len(unique) == youtube.MaxVideos {
			return nil, nil, youtube.ErrTooManyVideos
		}

		unique = append(unique, url)
	}

	return canonical, unique, nil
}

// 처리 방식은 생략해 Vertex v1에서도 지원하는 기본 static 처리를 쓴다.
func (c *Client) countStaticVideoTokens(ctx context.Context, model, url string, clip ai.VideoClip) (int, error) {
	part := &genai.Part{FileData: &genai.FileData{FileURI: url, MIMEType: "video/mp4"}}

	if !clip.IsZero() {
		part.VideoMetadata = &genai.VideoMetadata{StartOffset: clip.Start, EndOffset: clip.End}
	}

	contents := []*genai.Content{{Role: genai.RoleUser, Parts: []*genai.Part{part}}}
	config := &genai.CountTokensConfig{}

	// Gemini API countTokens는 generationConfig를 받지 않으며 영상 기본 해상도가 이미 저해상도다.
	if !c.countContentsOnly {
		config.GenerationConfig = &genai.GenerationConfig{MediaResolution: c.videoMediaResolution([]string{url})}
	}

	response, err := c.models.CountTokens(ctx, model, contents, config)
	if err != nil {
		return 0, fmt.Errorf("count vertex ai video tokens: %w", sanitizeProviderError(err))
	}

	if response == nil || response.TotalTokens <= 0 {
		return 0, fmt.Errorf("count video tokens: %w", ErrInvalidResponse)
	}

	return int(response.TotalTokens), nil
}
