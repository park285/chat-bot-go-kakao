package claude

import (
	"cmp"
	"encoding/base64"
	"errors"
	"fmt"
	"strings"

	"github.com/anthropics/anthropic-sdk-go"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

const (
	// 응답 상한은 thinking을 포함한다. 운영 스키마의 artifact 본문(최대 128KiB)이 잘리지 않도록 잡는다.
	// 모든 요청이 스트리밍이라 SDK 비스트리밍 제한을 받지 않고, 실제 사용 시간은 호출자 context가 제한한다.
	maxOutputTokens = 64000
	// Messages API가 한 요청에서 허용하는 cache_control breakpoint 최대 수.
	maxCacheBreakpoints = 4
)

type generationRequest struct {
	params anthropic.MessageNewParams
}

func (c *Client) buildGenerationRequest(req *ai.CompletionRequest) (generationRequest, error) {
	if c == nil || c.messages == nil {
		return generationRequest{}, errors.New("claude client is unavailable")
	}

	if req == nil {
		return generationRequest{}, errors.New("claude completion request is nil")
	}

	if len(req.InputVideoURLs) > 0 {
		return generationRequest{}, ai.ErrVideoInputUnsupported
	}

	system, messages, err := buildMessages(req.Messages, req.InputImages)
	if err != nil {
		return generationRequest{}, fmt.Errorf("build claude messages: %w", err)
	}

	model := cmp.Or(strings.TrimSpace(req.Model), c.model)
	if model == "" {
		return generationRequest{}, errors.New("claude model is required")
	}

	// 요청별 effort(memoryv2 patch 등)가 설정 기본값보다 우선한다. Claude effort는 none을 받지 않아 최저 지원값이 low다.
	requestedEffort := strings.TrimSpace(req.ReasoningEffort)
	if requestedEffort == ai.ReasoningEffortLowest {
		requestedEffort = string(anthropic.OutputConfigEffortLow)
	}

	effort, err := ParseEffort(cmp.Or(requestedEffort, string(c.effort)))
	if err != nil {
		return generationRequest{}, fmt.Errorf("claude request effort: %w", err)
	}

	// thinking·temperature는 보내지 않는다. 현재 Claude 모델은 thinking을 모델 기본값으로 운용하고
	// 기본값이 아닌 sampling 값을 400으로 거절한다. 생각 본문은 응답 파싱에서 버린다.
	params := anthropic.MessageNewParams{
		Model:     model,
		MaxTokens: maxOutputTokens,
		System:    system,
		Messages:  messages,
	}

	params.OutputConfig.Effort = effort

	if req.ResponseFormat != nil {
		if len(req.ResponseFormat.Schema) == 0 {
			return generationRequest{}, errors.New("claude response JSON schema is empty")
		}

		schema, err := outputSchema(req.ResponseFormat.Schema)
		if err != nil {
			return generationRequest{}, err
		}

		params.OutputConfig.Format = anthropic.JSONOutputFormatParam{Schema: schema}
	}

	if req.AllowWebSearch || req.RequireWebSearch {
		// 강제 tool_choice는 최신 모델에서 400이므로 auto로 두고, RequireWebSearch는 응답의 검색 사용량으로 검증한다.
		tool := &anthropic.WebSearchTool20260209Param{}

		if req.MaxToolCalls > 0 {
			tool.MaxUses = anthropic.Int(int64(req.MaxToolCalls))
		}

		params.Tools = []anthropic.ToolUnionParam{{OfWebSearchTool20260209: tool}}
	}

	return generationRequest{params: params}, nil
}

func buildMessages(
	messages []ai.Message,
	images []ai.ImageGenerationInputImage,
) ([]anthropic.TextBlockParam, []anthropic.MessageParam, error) {
	systemMessage, turns, err := ai.SingleSystemConversation(messages)
	if err != nil {
		return nil, nil, fmt.Errorf("normalize conversation: %w", err)
	}

	breakpoints := 0
	textBlock := func(message ai.Message) anthropic.TextBlockParam {
		block := anthropic.TextBlockParam{Text: message.Content}

		if message.CacheBreakpoint {
			block.CacheControl = anthropic.NewCacheControlEphemeralParam()
			breakpoints++
		}

		return block
	}

	var system []anthropic.TextBlockParam

	if systemMessage.Content != "" {
		system = []anthropic.TextBlockParam{textBlock(systemMessage)}
	}

	out := make([]anthropic.MessageParam, len(turns))

	for i, turn := range turns {
		block := textBlock(turn)
		content := anthropic.ContentBlockParamUnion{OfText: &block}

		if turn.Role == ai.MessageRoleUser {
			out[i] = anthropic.NewUserMessage(content)
		} else {
			out[i] = anthropic.NewAssistantMessage(content)
		}
	}

	if breakpoints > maxCacheBreakpoints {
		return nil, nil, fmt.Errorf("claude request has %d cache breakpoints, limit is %d", breakpoints, maxCacheBreakpoints)
	}

	if err := appendImages(out, images); err != nil {
		return nil, nil, fmt.Errorf("append claude images: %w", err)
	}

	return system, out, nil
}

func appendImages(messages []anthropic.MessageParam, images []ai.ImageGenerationInputImage) error {
	if len(images) == 0 {
		return nil
	}

	// buildMessages가 마지막 메시지를 user로 보장한다.
	last := &messages[len(messages)-1]

	for i, image := range images {
		mimeType, err := ai.InlineImageMIMEType(image)
		if err != nil {
			return fmt.Errorf("claude image input %d: %w", i, err)
		}

		last.Content = append(last.Content, anthropic.NewImageBlockBase64(strings.ToLower(mimeType), base64.StdEncoding.EncodeToString(image.Data)))
	}

	return nil
}

func countTokensParams(params *anthropic.MessageNewParams) anthropic.MessageCountTokensParams {
	counted := anthropic.MessageCountTokensParams{
		Model:        params.Model,
		Messages:     params.Messages,
		OutputConfig: params.OutputConfig,
	}

	if len(params.System) > 0 {
		counted.System = anthropic.MessageCountTokensParamsSystemUnion{OfTextBlockArray: params.System}
	}

	// buildGenerationRequest가 만드는 tool은 web search 하나뿐이다.
	for i := range params.Tools {
		if search := params.Tools[i].OfWebSearchTool20260209; search != nil {
			counted.Tools = append(counted.Tools, anthropic.MessageCountTokensToolUnionParam{OfWebSearchTool20260209: search})
		}
	}

	return counted
}
