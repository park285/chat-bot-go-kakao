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

// staticVideoTokensPerSecond는 static·저해상도 영상 1초의 토큰 수다. 공식 문서는 LOW 프레임 66과 오디오 32에
// 메타데이터를 더해 약 100 tokens/s로 안내한다. 19초 공개 영상 실측은 Vertex LOW 1,823, Gemini API 기본 1,925 tokens다.
// 오디오가 없는 영상은 길이를 약 1/3 짧게 추정한다.
const staticVideoTokensPerSecond = 100

// agenticVideoModels는 공급자 문서가 agentic 영상 처리를 지원한다고 명시한 모델이다(2026-10-21 확인).
// Gemini API 문서는 3.7 Flash를 목록에 넣지 않았다. 목록에 없는 모델은 static만 쓴다.
var agenticVideoModels = map[analytics.Provider][]string{
	providerVertex: {"gemini-4-argon", "gemini-3.8-flash", "gemini-3.7-flash", "gemini-3.6-flash", "gemini-3.5-flash-lite"},
	providerGemini: {"gemini-4-argon", "gemini-3.8-flash", "gemini-3.6-flash", "gemini-3.5-flash-lite"},
}

// SupportsAgenticVideo는 model(빈 값은 client 기본 모델)이 영상 part의 mediaProcessing=AGENTIC을 받는지 반환한다.
// 모델 이름의 publishers/google/models/ 같은 경로 접두어는 무시한다.
func (c *Client) SupportsAgenticVideo(model string) bool {
	model = strings.TrimSpace(model)
	if model == "" {
		model = c.model
	}

	return model != "" && slices.Contains(agenticVideoModels[c.provider], strings.ToLower(path.Base(model)))
}

// EstimateVideoDurations는 req.InputVideoURLs와 같은 순서로 각 영상의 길이를 추정한다.
// 영상마다 영상 part 하나만 담은 static countTokens를 동시에 보내고 토큰 수를 staticVideoTokensPerSecond로 나눈다.
// 재생 구간이 있으면 그 구간만 세므로 구간 길이가 된다. 공급자는 영상 끝을 넘는 끝 시각을 영상 끝으로 자르고,
// 영상 길이를 넘는 시작 시각은 0 tokens로 세어 ErrInvalidResponse가 된다(2026-10-21 Vertex 실측).
// 같은 영상은 한 번만 센다. 하나라도 실패하면 오류를 돌려주며 일부 추정값으로 대체하지 않는다.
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
			tokens[i], errs[i] = c.countStaticVideoTokens(ctx, model, url, req.InputVideoClip, req.DisableRetries)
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

// distinctVideoURLs는 입력 순서의 정규 URL과 집계할 서로 다른 URL을 돌려준다. 생성 요청과 같은 영상 수 한도를 적용한다.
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

// countStaticVideoTokens는 생성 요청과 같은 영상 해상도·재생 구간으로 영상 part 하나의 static 토큰 수를 센다.
// 처리 방식 필드는 생략해 Vertex v1에서도 받는 기본(static) 처리로 센다.
// SDK CountTokens가 HTTPOptions.Headers를 채워 넣으므로 동시 호출마다 옵션 객체를 새로 만든다.
func (c *Client) countStaticVideoTokens(ctx context.Context, model, url string, clip ai.VideoClip, disableRetries bool) (int, error) {
	part := &genai.Part{FileData: &genai.FileData{FileURI: url, MIMEType: "video/mp4"}}

	if !clip.IsZero() {
		part.VideoMetadata = &genai.VideoMetadata{StartOffset: clip.Start, EndOffset: clip.End}
	}

	contents := []*genai.Content{{Role: genai.RoleUser, Parts: []*genai.Part{part}}}
	config := &genai.CountTokensConfig{HTTPOptions: c.requestHTTPOptions(disableRetries, false)}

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
