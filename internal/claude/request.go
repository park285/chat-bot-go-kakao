package claude

import (
	"cmp"
	"encoding/base64"
	"errors"
	"fmt"
	"strings"

	"github.com/anthropics/anthropic-sdk-go/v2"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

const (
	maxOutputTokens     = 64000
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

	requestedEffort := strings.TrimSpace(req.ReasoningEffort)
	if requestedEffort == ai.ReasoningEffortLowest {
		requestedEffort = string(anthropic.OutputConfigEffortLow)
	}

	effort, err := ParseEffort(cmp.Or(requestedEffort, string(c.effort)))
	if err != nil {
		return generationRequest{}, fmt.Errorf("claude request effort: %w", err)
	}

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

	last := &messages[len(messages)-1]

	var content *[]anthropic.ContentBlockParamUnion

	switch {
	case last.OfUser != nil:
		content = &last.OfUser.Content
	case last.OfAssistant != nil:
		content = &last.OfAssistant.Content
	default:
		return errors.New("claude image input: last message has no content blocks")
	}

	for i, image := range images {
		mimeType, err := ai.InlineImageMIMEType(image)
		if err != nil {
			return fmt.Errorf("claude image input %d: %w", i, err)
		}

		*content = append(*content, anthropic.NewImageBlockBase64(strings.ToLower(mimeType), base64.StdEncoding.EncodeToString(image.Data)))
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

	for i := range params.Tools {
		if search := params.Tools[i].OfWebSearchTool20260209; search != nil {
			counted.Tools = append(counted.Tools, anthropic.MessageCountTokensToolUnionParam{OfWebSearchTool20260209: search})
		}
	}

	return counted
}
