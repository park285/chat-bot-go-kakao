package cliproxy

import (
	jsonv2 "encoding/json/v2"
	"fmt"
	"slices"
	"strings"
)

const promptSchemaInstructionHeader = "응답은 반드시 아래 JSON Schema를 만족하는 단일 json 객체만 출력한다. " +
	"required 필드는 모두 채우고 enum·minLength·maxLength·maxItems·additionalProperties 제약을 그대로 지키며, " +
	"minLength가 있는 문자열 필드를 빈 문자열로 두지 않는다. 설명, 마크다운, 코드 펜스를 덧붙이지 않는다."

func (p provider) supportsStrictStructuredOutputs() bool {
	return p == providerOpenAIResponses || p == providerGoogleChatCompletions
}

func (p provider) usesChatCompletions() bool {
	return p == providerGoogleChatCompletions || p == providerMoonshotChatCompletions || p == providerDeepSeekChatCompletions
}

// DeepSeek는 json_schema response_format을 400으로 거부하지만, json_object 모드에서 system 프롬프트에 실린
// 스키마를 따르는 것이 2026-08-21 live smoke로 확인되어 스키마를 프롬프트에 싣는 방식으로 구조화 출력을 유지한다.
func (p provider) supportsPromptSchemaStructuredOutputs() bool {
	return p == providerDeepSeekChatCompletions
}

func appendPromptSchemaInstruction(messages []Message, format *ResponseFormat) ([]Message, error) {
	if format == nil || len(format.Schema) == 0 {
		return messages, nil
	}

	raw, err := jsonv2.Marshal(format.Schema)
	if err != nil {
		return nil, fmt.Errorf("marshal prompt schema: %w", err)
	}

	label := "JSON Schema"

	if name := strings.TrimSpace(format.Name); name != "" {
		label += " (" + name + ")"
	}

	block := promptSchemaInstructionHeader + "\n" + label + ":\n" + string(raw)

	out := append([]Message(nil), messages...)

	for i, message := range slices.Backward(out) {
		if strings.EqualFold(strings.TrimSpace(message.Role), messageRoleSystem) {
			out[i].Content = strings.TrimRight(message.Content, "\n") + "\n\n" + block

			return out, nil
		}
	}

	return append([]Message{{Role: messageRoleSystem, Content: block}}, out...), nil
}

func promptSchemaMessages(p provider, messages []Message, req *CompletionRequest) ([]Message, error) {
	if req == nil || !p.supportsPromptSchemaStructuredOutputs() {
		return messages, nil
	}

	out, err := appendPromptSchemaInstruction(messages, req.ResponseFormat)
	if err != nil {
		return nil, fmt.Errorf("append prompt schema instruction: %w", err)
	}

	return out, nil
}
