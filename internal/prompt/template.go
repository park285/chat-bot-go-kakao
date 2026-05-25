package prompt

import (
	"errors"
	"fmt"
	"slices"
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

func TemplateVariables(template string) ([]string, error) {
	seen := make(map[string]struct{})
	keys := make([]string, 0, 8)

	for i := 0; i < len(template); {
		if template[i] != '{' && template[i] != '}' {
			i++
			continue
		}

		scan, err := nextTemplateVariable(template, i)
		if err != nil {
			return nil, fmt.Errorf("scan template variable: %w", err)
		}

		if scan.key != "" {
			if _, ok := seen[scan.key]; !ok {
				seen[scan.key] = struct{}{}
				keys = append(keys, scan.key)
			}
		}

		i = scan.nextIndex
	}

	slices.Sort(keys)

	return keys, nil
}

type templateVariableScan struct {
	key       string
	nextIndex int
}

func nextTemplateVariable(template string, index int) (templateVariableScan, error) {
	switch template[index] {
	case '{':
		if index+1 < len(template) && template[index+1] == '{' {
			return templateVariableScan{nextIndex: index + 2}, nil
		}

		end := strings.IndexByte(template[index+1:], '}')
		if end < 0 {
			return templateVariableScan{}, errors.New("invalid template: missing '}'")
		}

		return templateVariableScan{
			key:       template[index+1 : index+1+end],
			nextIndex: index + end + 2,
		}, nil
	case '}':
		if index+1 < len(template) && template[index+1] == '}' {
			return templateVariableScan{nextIndex: index + 2}, nil
		}

		return templateVariableScan{}, errors.New("invalid template: unexpected '}'")
	default:
		return templateVariableScan{nextIndex: index + 1}, nil
	}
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
