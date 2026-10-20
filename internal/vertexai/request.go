package vertexai

import (
	"errors"
	"fmt"
	"slices"
	"strings"

	sharedllm "github.com/park285/shared-go/v2/pkg/llm"
	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/youtube"
)

type generationRequest struct {
	model          string
	contents       []*genai.Content
	config         *genai.GenerateContentConfig
	inputVideoURLs []string
}

func (c *Client) buildGenerationRequest(req *cliproxy.CompletionRequest) (generationRequest, error) {
	if c == nil || c.models == nil {
		return generationRequest{}, errors.New("vertex ai client is unavailable")
	}

	if req == nil {
		return generationRequest{}, errors.New("vertex ai completion request is nil")
	}

	systemInstruction, contents, err := buildContents(req.Messages, req.InputImages)
	if err != nil {
		return generationRequest{}, fmt.Errorf("build vertex ai contents: %w", err)
	}

	videoURLs, err := appendVideoInputs(contents, req.InputVideoURLs, req.InputVideoFPS)
	if err != nil {
		return generationRequest{}, fmt.Errorf("build vertex ai video inputs: %w", err)
	}

	model := strings.TrimSpace(req.Model)
	if model == "" {
		model = c.model
	}

	if model == "" {
		return generationRequest{}, errors.New("vertex ai model is required")
	}

	temperature := c.temperature

	if req.Temperature != nil {
		temperature = *req.Temperature
	}

	resolvedTemperature := float32(temperature)

	config := &genai.GenerateContentConfig{
		SystemInstruction: systemInstruction,
		Temperature:       &resolvedTemperature,
		ThinkingConfig: &genai.ThinkingConfig{
			IncludeThoughts: false,
			ThinkingLevel:   c.thinkingLevel,
		},
		MediaResolution: c.videoMediaResolution(videoURLs),
	}

	if req.AllowWebSearch || req.RequireWebSearch {
		config.Tools = []*genai.Tool{{GoogleSearch: &genai.GoogleSearch{}}}

		if c.observeSearchToolCalls {
			config.ToolConfig = &genai.ToolConfig{IncludeServerSideToolInvocations: new(true)}
		}
	}

	if req.DisableRetries {
		config.HTTPOptions = &genai.HTTPOptions{RetryOptions: &genai.HTTPRetryOptions{Attempts: new(int32(1))}}
	}

	if req.ResponseFormat != nil {
		if len(req.ResponseFormat.Schema) == 0 {
			return generationRequest{}, errors.New("vertex ai response JSON schema is empty")
		}

		config.ResponseMIMEType = "application/json"
		config.ResponseJsonSchema = req.ResponseFormat.Schema
	}

	return generationRequest{model: model, contents: contents, config: config, inputVideoURLs: videoURLs}, nil
}

// videoMediaResolution은 Vertex 영상 요청에만 요청 단위 LOW를 지정한다.
// Vertex 기본 해상도는 같은 YouTube 영상에 Gemini API 기본값의 약 2.7배 토큰을 써 약 1시간을 넘는 영상은 입력 한도를 넘긴다.
// LOW는 Gemini API 기본값 수준이며 같은 요청의 이미지에도 적용된다. Vertex countTokens는 part 단위 해상도를 반영하지 않아
// 요청 단위로 지정하고, countTokensConfig도 같은 값을 보내야 사전 예산 검사가 실제 생성과 같은 크기를 센다.
func (c *Client) videoMediaResolution(videoURLs []string) genai.MediaResolution {
	if len(videoURLs) == 0 || c.provider != providerVertex {
		return ""
	}

	return genai.MediaResolutionLow
}

// appendVideoInputs는 fps가 양수일 때만 part 단위 videoMetadata로 보낸다. Vertex와 Gemini API 모두 생성과 countTokens에
// 이 값을 반영한다.
func appendVideoInputs(contents []*genai.Content, rawURLs []string, fps float64) ([]string, error) {
	videoURLs, err := canonicalVideoURLs(rawURLs)
	if err != nil {
		return nil, err
	}

	var metadata *genai.VideoMetadata

	if fps > 0 {
		metadata = &genai.VideoMetadata{FPS: &fps}
	}

	last := contents[len(contents)-1]

	for _, videoURL := range videoURLs {
		last.Parts = append(last.Parts, &genai.Part{
			FileData:      &genai.FileData{FileURI: videoURL, MIMEType: "video/mp4"},
			VideoMetadata: metadata,
		})
	}

	return videoURLs, nil
}

func canonicalVideoURLs(rawURLs []string) ([]string, error) {
	if len(rawURLs) == 0 {
		return nil, nil
	}

	urls := make([]string, 0, min(len(rawURLs), youtube.MaxVideos))

	for i, raw := range rawURLs {
		canonical, err := youtube.CanonicalURL(raw)
		if err != nil {
			return nil, fmt.Errorf("video input %d: %w", i, err)
		}

		if slices.Contains(urls, canonical) {
			continue
		}

		if len(urls) == youtube.MaxVideos {
			return nil, youtube.ErrTooManyVideos
		}

		urls = append(urls, canonical)
	}

	return urls, nil
}

func buildContents(messages []cliproxy.Message, images []cliproxy.ImageGenerationInputImage) (*genai.Content, []*genai.Content, error) {
	canonical := make([]sharedllm.Message, len(messages))
	for i, message := range messages {
		canonical[i] = sharedllm.Message{
			Role:            message.Role,
			Content:         message.Content,
			CacheBreakpoint: message.CacheBreakpoint,
		}
	}

	adapted, err := sharedllm.AdaptInstructionMessages(canonical, sharedllm.InstructionProfileSingleSystem)
	if err != nil {
		return nil, nil, fmt.Errorf("adapt layered instructions: %w", err)
	}

	var systemInstruction *genai.Content

	contents := make([]*genai.Content, 0, len(adapted))

	for _, message := range adapted {
		text := strings.TrimSpace(message.Content)
		if text == "" {
			continue
		}

		switch strings.ToLower(strings.TrimSpace(message.Role)) {
		case cliproxy.MessageRoleSystem:
			if systemInstruction != nil {
				return nil, nil, errors.New("multiple vertex ai system instructions are not supported")
			}

			systemInstruction = &genai.Content{Parts: []*genai.Part{{Text: text}}}
		case cliproxy.MessageRoleUser:
			contents = append(contents, &genai.Content{Role: genai.RoleUser, Parts: []*genai.Part{{Text: text}}})
		case "assistant":
			contents = append(contents, &genai.Content{Role: genai.RoleModel, Parts: []*genai.Part{{Text: text}}})
		default:
			return nil, nil, fmt.Errorf("unsupported vertex ai message role %q", message.Role)
		}
	}

	if len(contents) == 0 {
		return nil, nil, errors.New("vertex ai request has no user/model contents")
	}

	if contents[len(contents)-1].Role != genai.RoleUser {
		return nil, nil, errors.New("vertex ai request must end with a user message")
	}

	if err := appendInlineImages(contents, images); err != nil {
		return nil, nil, fmt.Errorf("append vertex ai inline images: %w", err)
	}

	return systemInstruction, contents, nil
}

func appendInlineImages(contents []*genai.Content, images []cliproxy.ImageGenerationInputImage) error {
	if len(images) == 0 {
		return nil
	}

	lastUser := -1

	for i := range contents {
		if contents[i] != nil && contents[i].Role == genai.RoleUser {
			lastUser = i
		}
	}

	if lastUser < 0 {
		return errors.New("vertex ai image input requires a user message")
	}

	for i, image := range images {
		if len(image.Data) == 0 {
			return fmt.Errorf("vertex ai image input %d requires inline data", i)
		}

		mimeType := strings.TrimSpace(image.MIMEType)
		if !strings.HasPrefix(strings.ToLower(mimeType), "image/") {
			return fmt.Errorf("vertex ai image input %d has invalid MIME type", i)
		}

		contents[lastUser].Parts = append(contents[lastUser].Parts, &genai.Part{
			InlineData: &genai.Blob{MIMEType: mimeType, Data: append([]byte(nil), image.Data...)},
		})
	}

	return nil
}

func countTokensConfig(config *genai.GenerateContentConfig) *genai.CountTokensConfig {
	if config == nil {
		return nil
	}

	generationConfig := &genai.GenerationConfig{
		ResponseJsonSchema: config.ResponseJsonSchema,
		ResponseMIMEType:   config.ResponseMIMEType,
		ThinkingConfig:     config.ThinkingConfig,
		Temperature:        config.Temperature,
		MediaResolution:    config.MediaResolution,
	}

	return &genai.CountTokensConfig{
		SystemInstruction: config.SystemInstruction,
		GenerationConfig:  generationConfig,
		Tools:             config.Tools,
		HTTPOptions:       config.HTTPOptions,
	}
}

// contentsOnlyCountRequest는 Gemini API용 count 요청이다. SDK가 systemInstruction·tools·generationConfig를 거절하므로
// system 지시문은 맨 앞 user content로 세고 google_search tool·응답 스키마는 세지 않는다.
// 대화·이미지·영상 contents는 같은 모델 tokenizer로 계산되고, 빠지는 부분은 요청당 고정 크기(운영 요청 실측 약 840 tokens)다.
func contentsOnlyCountRequest(config *genai.GenerateContentConfig, contents []*genai.Content) ([]*genai.Content, *genai.CountTokensConfig) {
	if config == nil {
		return contents, nil
	}

	counted := contents

	if config.SystemInstruction != nil {
		counted = make([]*genai.Content, 0, len(contents)+1)
		counted = append(counted, &genai.Content{Role: genai.RoleUser, Parts: config.SystemInstruction.Parts})
		counted = append(counted, contents...)
	}

	return counted, &genai.CountTokensConfig{HTTPOptions: config.HTTPOptions}
}
