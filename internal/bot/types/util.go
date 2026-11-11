package types

import "strings"

// FirstNonEmptyString은 공백뿐이 아닌 첫 값을 trim하지 않고 원본 그대로 반환한다.
// 앞뒤 공백을 보존해야 하는 값(마크다운 수식 캡처 그룹 등)에 쓰며, ResolveStoredModel과 바꿔 쓸 수 없다.
func FirstNonEmptyString(values ...string) string {
	for _, value := range values {
		if strings.TrimSpace(value) != "" {
			return value
		}
	}

	return ""
}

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
