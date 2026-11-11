package ai

import (
	"errors"
	"fmt"
	"net"
)

// ProviderStatusError는 provider HTTP 오류에서 응답 본문을 버리고 상태와 분류 메타데이터만 남긴 오류다.
// 메타데이터 필드는 후보값이며, Error와 ProviderCode는 입력이나 본문이 섞이지 않은 토큰 형식 값만 내보낸다.
type ProviderStatusError struct {
	Operation  string
	StatusCode int
	Code       string
	Type       string
	Param      string
	RequestID  string
}

func (e *ProviderStatusError) Error() string {
	msg := fmt.Sprintf("%s status %d", e.Operation, e.StatusCode)
	if errType := providerErrorToken(e.Type); errType != "" {
		msg += " type=" + errType
	}

	if code := providerErrorToken(e.Code); code != "" {
		msg += " code=" + code
	}

	if param := providerErrorToken(e.Param); param != "" {
		msg += " param=" + param
	}

	if requestID := providerErrorToken(e.RequestID); requestID != "" {
		msg += " request_id=" + requestID
	}

	return msg
}

// HTTPStatusCode는 본문을 제거한 공급자 상태만 공통 오류 계약에 노출한다.
func (e *ProviderStatusError) HTTPStatusCode() int { return e.StatusCode }

// ProviderCode는 전송 계층에서 정제한 코드만 반환한다.
func (e *ProviderStatusError) ProviderCode() string { return providerErrorToken(e.Code) }

// ProviderTransportError는 전송 실패 문구를 버리고 net.Error 분류만 남긴 오류다.
// SDK 전송 오류 문구에는 요청 URL이나 응답 본문 조각이 섞일 수 있다.
type ProviderTransportError struct {
	operation string
	timeout   bool
}

func NewProviderTransportError(operation string, netErr net.Error) *ProviderTransportError {
	return &ProviderTransportError{operation: operation, timeout: netErr.Timeout()}
}

func (e *ProviderTransportError) Error() string { return e.operation + " transport failed" }

func (e *ProviderTransportError) Timeout() bool { return e.timeout }

// Temporary는 net.Error 계약을 채우기 위한 값이며 폐기된 의미를 전달하지 않는다.
func (e *ProviderTransportError) Temporary() bool { return false }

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

func providerErrorToken(value string) string {
	if value == "" || len(value) > 64 {
		return ""
	}

	for i := range len(value) {
		c := value[i]
		switch {
		case c >= 'a' && c <= 'z', c >= 'A' && c <= 'Z', c >= '0' && c <= '9':
		case c == '_' || c == '.' || c == '-' || c == '[' || c == ']':
		default:
			return ""
		}
	}

	return value
}
