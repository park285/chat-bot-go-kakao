package prompt

import (
	"errors"
	"fmt"
	"strings"
)

func FormatTemplate(template string, values map[string]string) (string, error) {
	var builder strings.Builder
	builder.Grow(len(template))

	for i := 0; i < len(template); {
		nextIndex, err := appendTemplateChunk(&builder, template, values, i)
		if err != nil {
			return "", fmt.Errorf("append template chunk: %w", err)
		}

		i = nextIndex
	}

	return builder.String(), nil
}

func appendTemplateChunk(builder *strings.Builder, template string, values map[string]string, index int) (int, error) {
	switch template[index] {
	case '{':
		nextIndex, err := appendOpenBraceChunk(builder, template, values, index)
		if err != nil {
			return 0, fmt.Errorf("append open brace chunk: %w", err)
		}

		return nextIndex, nil
	case '}':
		nextIndex, err := appendCloseBraceChunk(builder, template, index)
		if err != nil {
			return 0, fmt.Errorf("append close brace chunk: %w", err)
		}

		return nextIndex, nil
	default:
		builder.WriteByte(template[index])

		return index + 1, nil
	}
}

func appendOpenBraceChunk(builder *strings.Builder, template string, values map[string]string, index int) (int, error) {
	if index+1 < len(template) && template[index+1] == '{' {
		builder.WriteByte('{')

		return index + 2, nil
	}

	end := strings.IndexByte(template[index+1:], '}')
	if end < 0 {
		return 0, errors.New("invalid template: missing '}'")
	}

	key := template[index+1 : index+1+end]

	value, ok := values[key]
	if !ok {
		return 0, fmt.Errorf("missing template value for %q", key)
	}

	builder.WriteString(value)

	return index + end + 2, nil
}

func appendCloseBraceChunk(builder *strings.Builder, template string, index int) (int, error) {
	if index+1 < len(template) && template[index+1] == '}' {
		builder.WriteByte('}')

		return index + 2, nil
	}

	return 0, errors.New("invalid template: unexpected '}'")
}

func ValidateSystemStatic(name, system string) error {
	for i := 0; i < len(system); {
		switch system[i] {
		case '{':
			if i+1 < len(system) && system[i+1] == '{' {
				i += 2
				continue
			}

			end := strings.IndexByte(system[i+1:], '}')
			if end < 0 {
				return fmt.Errorf("%s: invalid system prompt template syntax", name)
			}

			key := system[i+1 : i+1+end]

			return fmt.Errorf("%s: system prompt must not contain template variables %q", name, key)
		case '}':
			if i+1 < len(system) && system[i+1] == '}' {
				i += 2
				continue
			}

			return fmt.Errorf("%s: invalid system prompt template syntax", name)
		default:
			i++
		}
	}

	return nil
}
