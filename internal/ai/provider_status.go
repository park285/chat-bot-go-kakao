package ai

import "errors"

// IsProviderStatus는 응답 본문을 읽거나 노출하지 않고 provider HTTP status만 비교한다.
func IsProviderStatus(err error, statusCode int) bool {
	got, ok := ProviderStatusCode(err)
	return ok && got == statusCode
}

// ProviderStatusCode는 전송 경계에서 정제한 오류의 HTTP 상태만 반환한다.
// SDK별 오류 해석은 공급자 구현이 담당하며 네이티브 오류를 새로 정규화하지 않는다.
func ProviderStatusCode(err error) (int, bool) {
	if statusErr, ok := errors.AsType[interface {
		error
		HTTPStatusCode() int
	}](err); ok {
		return statusErr.HTTPStatusCode(), true
	}

	return 0, false
}

// ProviderErrorCode는 본문과 분리해 검증한 코드만 반환한다.
// 메타데이터가 없는 오류는 빈 문자열로 보존하며 문장에서 코드를 추정하지 않는다.
func ProviderErrorCode(err error) string {
	if codeErr, ok := errors.AsType[interface {
		error
		ProviderCode() string
	}](err); ok {
		return codeErr.ProviderCode()
	}

	return ""
}
