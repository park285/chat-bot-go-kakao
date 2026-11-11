package ai

import (
	"errors"
	"fmt"
	"strings"

	sharedllm "github.com/park285/shared-go/v2/pkg/llm"
)

// AdaptInstructionMessages는 system·developer 계층 지시문을 profile이 정한 role 배치로 바꾼다.
func AdaptInstructionMessages(messages []Message, profile sharedllm.InstructionProfile) ([]Message, error) {
	canonical := make([]sharedllm.Message, len(messages))
	for i, message := range messages {
		canonical[i] = sharedllm.Message{
			Role:            message.Role,
			Content:         message.Content,
			CacheBreakpoint: message.CacheBreakpoint,
		}
	}

	adapted, err := sharedllm.AdaptInstructionMessages(canonical, profile)
	if err != nil {
		return nil, fmt.Errorf("adapt shared instruction messages: %w", err)
	}

	out := make([]Message, len(adapted))
	for i, message := range adapted {
		out[i] = Message{
			Role:            message.Role,
			Content:         message.Content,
			CacheBreakpoint: message.CacheBreakpoint,
		}
	}

	return out, nil
}

// SingleSystemConversation은 messages를 system 지시문 하나와 user·assistant 차례로 정규화한다.
// 내용이 빈 메시지는 버리고, 남은 메시지의 Content는 trim하며 Role은 소문자로 맞춘다.
// 지시문이 없으면 돌려주는 system의 Content가 비어 있다. 차례는 하나 이상이고 마지막은 user여야 한다.
func SingleSystemConversation(messages []Message) (Message, []Message, error) {
	adapted, err := AdaptInstructionMessages(messages, sharedllm.InstructionProfileSingleSystem)
	if err != nil {
		return Message{}, nil, err
	}

	var system Message

	turns := make([]Message, 0, len(adapted))

	for _, message := range adapted {
		content := strings.TrimSpace(message.Content)
		if content == "" {
			continue
		}

		role := strings.ToLower(strings.TrimSpace(message.Role))
		normalized := Message{Role: role, Content: content, CacheBreakpoint: message.CacheBreakpoint}

		switch role {
		case MessageRoleSystem:
			if system.Content != "" {
				return Message{}, nil, errors.New("multiple system messages are not supported")
			}

			system = normalized
		case MessageRoleUser, MessageRoleAssistant:
			turns = append(turns, normalized)
		default:
			return Message{}, nil, fmt.Errorf("unsupported message role %q", message.Role)
		}
	}

	if len(turns) == 0 {
		return Message{}, nil, errors.New("conversation has no user or assistant message")
	}

	if turns[len(turns)-1].Role != MessageRoleUser {
		return Message{}, nil, errors.New("conversation must end with a user message")
	}

	return system, turns, nil
}

// InlineImageMIMEType은 이미지 입력에 inline data가 있고 MIME type이 image/로 시작하는지 확인한 뒤 trim한 MIME type을 돌려준다.
func InlineImageMIMEType(image ImageGenerationInputImage) (string, error) {
	if len(image.Data) == 0 {
		return "", errors.New("image input requires inline data")
	}

	mimeType := strings.TrimSpace(image.MIMEType)
	if !strings.HasPrefix(strings.ToLower(mimeType), "image/") {
		return "", errors.New("image input has invalid MIME type")
	}

	return mimeType, nil
}
