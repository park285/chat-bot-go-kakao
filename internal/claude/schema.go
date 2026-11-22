package claude

import (
	"errors"

	"github.com/anthropics/anthropic-sdk-go/v2"
)

var annotationKeys = map[string]bool{"description": true, "title": true}

func outputSchema(schema map[string]any) (map[string]any, error) {
	normalized, ok := typeUnionsToAnyOf(schema).(map[string]any)
	if !ok {
		return nil, errors.New("claude response JSON schema must be an object")
	}

	transformed, ok := anthropic.BetaJSONSchemaOutputFormat(normalized).Schema.(map[string]any)
	if !ok || len(transformed) == 0 {
		return nil, errors.New("claude response JSON schema transform failed")
	}

	return transformed, nil
}

func typeUnionsToAnyOf(value any) any {
	switch typed := value.(type) {
	case map[string]any:
		converted := make(map[string]any, len(typed))
		for key, child := range typed {
			converted[key] = typeUnionsToAnyOf(child)
		}

		types, ok := converted["type"].([]any)
		if !ok {
			return converted
		}

		branches := make([]any, 0, len(types))
		outer := map[string]any{}

		for key, child := range converted {
			if annotationKeys[key] {
				outer[key] = child
			}
		}

		for _, schemaType := range types {
			if schemaType == "null" {
				branches = append(branches, map[string]any{"type": "null"})

				continue
			}

			branch := map[string]any{}

			for key, child := range converted {
				if key != "type" && !annotationKeys[key] {
					branch[key] = child
				}
			}

			branch["type"] = schemaType
			branches = append(branches, branch)
		}

		outer["anyOf"] = branches

		return outer
	case []any:
		converted := make([]any, len(typed))
		for i, child := range typed {
			converted[i] = typeUnionsToAnyOf(child)
		}

		return converted
	default:
		return value
	}
}
