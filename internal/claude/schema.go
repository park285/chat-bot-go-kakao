package claude

import (
	"errors"

	"github.com/anthropics/anthropic-sdk-go"
)

var annotationKeys = map[string]bool{"description": true, "title": true}

// Claude는 maxItems·maxLength·minimum 같은 제약을 400으로 거절하므로 SDK 변환기가 이를 description으로 옮긴다. 옮겨진 제약은 응답
// Validate·artifact·memoryv2 patch 검증이 계속 강제한다.
func outputSchema(schema map[string]any) (map[string]any, error) {
	// SDK 변환기는 type을 문자열 하나로만 해석해 nullable 타입 배열(["object","null"])에서 nil을 돌려준다.
	// 같은 의미의 anyOf로 먼저 펼친다.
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
