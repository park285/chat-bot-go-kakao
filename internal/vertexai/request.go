package vertexai

import (
	"errors"
	"fmt"
	"slices"
	"strings"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/youtube"
)

type generationRequest struct {
	model    string
	contents []*genai.Content
	config   *genai.GenerateContentConfig
	videos   videoInputs
}

type videoInputs struct {
	urls    []string
	static  bool
	agentic bool
}

type videoInput struct {
	url        string
	processing ai.VideoProcessing
}

func (c *Client) buildGenerationRequest(req *ai.CompletionRequest) (generationRequest, error) {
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

	resolvedTemperature := float32(fixedTemperature)

	config := &genai.GenerateContentConfig{
		SystemInstruction: systemInstruction,
		Temperature:       &resolvedTemperature,
		ThinkingConfig: &genai.ThinkingConfig{
			IncludeThoughts: false,
			ThinkingLevel:   c.thinkingLevel,
		},
		MediaResolution: c.videoMediaResolution(videos.urls),
		HTTPOptions:     c.requestHTTPOptions(videos.agentic),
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

// Vertex v1은 mediaProcessing을 지원하지 않아 agentic 요청의 생성·집계에 v1beta1을 쓴다.
func (c *Client) requestHTTPOptions(agenticVideo bool) *genai.HTTPOptions {
	if agenticVideo && c.provider == providerVertex {
		return &genai.HTTPOptions{APIVersion: vertexAgenticVideoAPIVersion}
	}

	return nil
}

// Vertex countTokens는 part 단위 해상도를 반영하지 않아 생성·집계 모두 요청 단위 LOW를 쓴다.
// 같은 요청의 이미지에도 적용된다.
func (c *Client) videoMediaResolution(videoURLs []string) genai.MediaResolution {
	if len(videoURLs) == 0 || c.provider != providerVertex {
		return ""
	}

	return genai.MediaResolutionLow
}

// static은 공급자 기본값이며 Vertex v1에는 mediaProcessing이 없어 필드를 생략한다.
// 공급자는 fps와 재생 구간을 static에서만 지원한다.
func appendVideoInputs(contents []*genai.Content, req *ai.CompletionRequest) (videoInputs, error) {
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

		if input.processing == ai.VideoProcessingAgentic {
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

func validateVideoClip(clip ai.VideoClip, inputs []videoInput) error {
	if clip.IsZero() {
		return nil
	}

	if clip.Start < 0 || clip.Start >= clip.End {
		return fmt.Errorf("video clip %s-%s is not a forward range", clip.Start, clip.End)
	}

	if len(inputs) != 1 || inputs[0].processing == ai.VideoProcessingAgentic {
		return errors.New("video clip requires exactly one static video input")
	}

	return nil
}

func canonicalVideoInputs(rawURLs []string, processing []ai.VideoProcessing) ([]videoInput, error) {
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

		var mode ai.VideoProcessing

		if len(processing) > 0 {
			mode = processing[i]
			if mode != ai.VideoProcessingStatic && mode != ai.VideoProcessingAgentic {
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

func buildContents(messages []ai.Message, images []ai.ImageGenerationInputImage) (*genai.Content, []*genai.Content, error) {
	system, turns, err := ai.SingleSystemConversation(messages)
	if err != nil {
		return nil, nil, fmt.Errorf("normalize conversation: %w", err)
	}

	var systemInstruction *genai.Content

	if system.Content != "" {
		systemInstruction = &genai.Content{Parts: []*genai.Part{{Text: system.Content}}}
	}

	contents := make([]*genai.Content, len(turns))

	for i, turn := range turns {
		role := genai.RoleModel

		if turn.Role == ai.MessageRoleUser {
			role = genai.RoleUser
		}

		contents[i] = &genai.Content{Role: role, Parts: []*genai.Part{{Text: turn.Content}}}
	}

	if err := appendInlineImages(contents, images); err != nil {
		return nil, nil, fmt.Errorf("append vertex ai inline images: %w", err)
	}

	return systemInstruction, contents, nil
}

func appendInlineImages(contents []*genai.Content, images []ai.ImageGenerationInputImage) error {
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
		mimeType, err := ai.InlineImageMIMEType(image)
		if err != nil {
			return fmt.Errorf("vertex ai image input %d: %w", i, err)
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

// SDK가 systemInstruction·tools·generationConfig를 거절하므로 system 지시문을 user content로 센다.
// 검색 도구(google_search)와 응답 스키마의 토큰은 집계에서 빠진다.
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
