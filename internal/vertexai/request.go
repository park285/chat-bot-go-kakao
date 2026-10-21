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
	model    string
	contents []*genai.Content
	config   *genai.GenerateContentConfig
	videos   videoInputs
}

// videoInputs는 요청에 붙인 영상의 정규 URL과 처리 방식 구성이다. 처리 증거는 방식마다 다르게 확인한다.
type videoInputs struct {
	urls []string
	// static은 static(공급자 기본값 포함) 영상이 있다는 뜻이다.
	static  bool
	agentic bool
}

type videoInput struct {
	url        string
	processing cliproxy.VideoProcessing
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

	videos, err := appendVideoInputs(contents, req)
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
		MediaResolution: c.videoMediaResolution(videos.urls),
		HTTPOptions:     c.requestHTTPOptions(req.DisableRetries, videos.agentic),
	}

	if req.AllowWebSearch || req.RequireWebSearch {
		config.Tools = []*genai.Tool{{GoogleSearch: &genai.GoogleSearch{}}}

		if c.observeSearchToolCalls {
			config.ToolConfig = &genai.ToolConfig{IncludeServerSideToolInvocations: new(true)}
		}
	}

	if req.ResponseFormat != nil {
		if len(req.ResponseFormat.Schema) == 0 {
			return generationRequest{}, errors.New("vertex ai response JSON schema is empty")
		}

		config.ResponseMIMEType = "application/json"
		config.ResponseJsonSchema = req.ResponseFormat.Schema
	}

	return generationRequest{model: model, contents: contents, config: config, videos: videos}, nil
}

// requestHTTPOptions는 요청 단위 SDK 옵션이다. 재시도를 끄면 SDK 시도를 한 번으로 묶는다.
// Vertex v1 Part에는 mediaProcessing이 없어(v1beta1에만 있음) agentic 영상 요청만 v1beta1로 보낸다.
// 사전 집계도 같은 API로 세도록 countTokensConfig와 contentsOnlyCountRequest가 같은 옵션을 넘긴다.
func (c *Client) requestHTTPOptions(disableRetries, agenticVideo bool) *genai.HTTPOptions {
	var options *genai.HTTPOptions

	if disableRetries {
		options = &genai.HTTPOptions{RetryOptions: &genai.HTTPRetryOptions{Attempts: new(int32(1))}}
	}

	if agenticVideo && c.provider == providerVertex {
		if options == nil {
			options = &genai.HTTPOptions{}
		}

		options.APIVersion = vertexAgenticVideoAPIVersion
	}

	return options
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

// appendVideoInputs는 agentic 영상에만 part 단위 mediaProcessing=AGENTIC을 보낸다. 정적 처리는 두 공급자 모두
// 기본값이라 필드를 생략하며, Vertex v1 Part에는 이 필드가 없어 static 요청은 기존 v1 요청과 같게 유지된다.
// 양수 fps와 재생 구간은 static 영상의 part 단위 videoMetadata로만 보낸다. 공급자는 둘 다 static 처리에서만 지원한다.
// Vertex와 Gemini API 모두 생성과 countTokens에 이 값을 반영한다(YouTube URL 구간은 2026-10-21 두 공급자 countTokens와
// Vertex 생성에서 확인).
func appendVideoInputs(contents []*genai.Content, req *cliproxy.CompletionRequest) (videoInputs, error) {
	inputs, err := canonicalVideoInputs(req.InputVideoURLs, req.InputVideoProcessing)
	if err != nil || len(inputs) == 0 {
		return videoInputs{}, err
	}

	clip := req.InputVideoClip
	if err := validateVideoClip(clip, inputs); err != nil {
		return videoInputs{}, err
	}

	var metadata *genai.VideoMetadata

	if fps := req.InputVideoFPS; fps > 0 || !clip.IsZero() {
		metadata = &genai.VideoMetadata{StartOffset: clip.Start, EndOffset: clip.End}

		if fps > 0 {
			metadata.FPS = &fps
		}
	}

	last := contents[len(contents)-1]
	videos := videoInputs{urls: make([]string, 0, len(inputs))}

	for _, input := range inputs {
		part := &genai.Part{FileData: &genai.FileData{FileURI: input.url, MIMEType: "video/mp4"}}

		if input.processing == cliproxy.VideoProcessingAgentic {
			part.MediaProcessing = genai.MediaProcessingAgentic
			videos.agentic = true
		} else {
			part.VideoMetadata = metadata
			videos.static = true
		}

		last.Parts = append(last.Parts, part)
		videos.urls = append(videos.urls, input.url)
	}

	return videos, nil
}

// validateVideoClip은 구간이 영상 하나의 static 처리에만 붙고 시작이 끝보다 앞서는지 확인한다.
func validateVideoClip(clip cliproxy.VideoClip, inputs []videoInput) error {
	if clip.IsZero() {
		return nil
	}

	if clip.Start < 0 || clip.Start >= clip.End {
		return fmt.Errorf("video clip %s-%s is not a forward range", clip.Start, clip.End)
	}

	if len(inputs) != 1 || inputs[0].processing == cliproxy.VideoProcessingAgentic {
		return errors.New("video clip requires exactly one static video input")
	}

	return nil
}

// canonicalVideoInputs는 URL을 정규화하고 같은 영상은 처음 지정한 처리 방식으로 한 번만 남긴다.
// 처리 방식 목록은 비어 있거나 rawURLs와 같은 길이여야 한다.
func canonicalVideoInputs(rawURLs []string, processing []cliproxy.VideoProcessing) ([]videoInput, error) {
	if len(processing) != 0 && len(processing) != len(rawURLs) {
		return nil, fmt.Errorf("video processing modes = %d, want %d", len(processing), len(rawURLs))
	}

	if len(rawURLs) == 0 {
		return nil, nil
	}

	inputs := make([]videoInput, 0, min(len(rawURLs), youtube.MaxVideos))

	for i, raw := range rawURLs {
		canonical, err := youtube.CanonicalURL(raw)
		if err != nil {
			return nil, fmt.Errorf("video input %d: %w", i, err)
		}

		var mode cliproxy.VideoProcessing

		if len(processing) > 0 {
			mode = processing[i]
			if mode != cliproxy.VideoProcessingStatic && mode != cliproxy.VideoProcessingAgentic {
				return nil, fmt.Errorf("video input %d has unsupported processing %q", i, mode)
			}
		}

		if slices.ContainsFunc(inputs, func(input videoInput) bool { return input.url == canonical }) {
			continue
		}

		if len(inputs) == youtube.MaxVideos {
			return nil, youtube.ErrTooManyVideos
		}

		inputs = append(inputs, videoInput{url: canonical, processing: mode})
	}

	return inputs, nil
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
