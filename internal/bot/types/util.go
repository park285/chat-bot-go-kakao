package types

import "strings"

// FirstNonEmptyString은 공백 검사 후 **원본 값(value)** 을 그대로 반환한다.
// TrimSpace는 비어있는지 판정하는 데만 쓰이고 반환값은 trim하지 않는다.
// 앞뒤 공백 보존이 필요한 경우(마크다운 수식 캡처 그룹 등) 이 함수를 사용한다.
//
// ResolveStoredModel과의 차이: 같은 로직처럼 보이지만 반환값이 다르다.
// - FirstNonEmptyString: return value   (원본 보존)
// - ResolveStoredModel:  return trimmed (공백 제거 후 반환)
// 상호 교체하면 앞뒤 공백이 있는 인자에서 결과가 달라지므로 주의한다.
func FirstNonEmptyString(values ...string) string {
	for _, value := range values {
		if strings.TrimSpace(value) != "" {
			return value
		}
	}

	return ""
}

// ResolveStoredModel은 TrimSpace 후 비어있지 않은 첫 번째 **정규화된 값(trimmed)** 을 반환한다.
// 모델 이름처럼 저장·비교 시 앞뒤 공백이 없어야 하는 식별자 정규화 목적으로 사용한다.
//
// FirstNonEmptyString과의 차이: 같은 로직처럼 보이지만 반환값이 다르다.
// - ResolveStoredModel:  return trimmed (공백 제거 후 반환)
// - FirstNonEmptyString: return value   (원본 보존)
// 상호 교체하면 앞뒤 공백이 있는 인자에서 결과가 달라지므로 주의한다.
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
