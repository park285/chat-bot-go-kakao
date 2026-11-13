package types

import "strings"

// ResolveStoredModel은 공백뿐이 아닌 첫 값을 trim해 반환한다. 모델 이름처럼 저장·비교 시 앞뒤 공백이 없어야 하는 식별자에 쓴다.
func ResolveStoredModel(values ...string) string {
	for _, value := range values {
		if trimmed := strings.TrimSpace(value); trimmed != "" {
			return trimmed
		}
	}

	return ""
}

func NormalizeStringSet(values []string) map[string]struct{} {
	if len(values) == 0 {
		return nil
	}

	out := make(map[string]struct{}, len(values))
	for _, value := range values {
		normalized := strings.TrimSpace(value)
		if normalized == "" {
			continue
		}

		out[normalized] = struct{}{}
	}

	if len(out) == 0 {
		return nil
	}

	return out
}
