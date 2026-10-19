package cliproxy

import (
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"

	"github.com/openai/openai-go/v3"
)

type providerStatusError struct {
	operation  string
	statusCode int
	code       string
	errType    string
	param      string
	requestID  string
}

func (e *providerStatusError) Error() string {
	msg := fmt.Sprintf("%s status %d", e.operation, e.statusCode)
	if e.errType != "" {
		msg += " type=" + e.errType
	}

	if e.code != "" {
		msg += " code=" + e.code
	}

	if e.param != "" {
		msg += " param=" + e.param
	}

	if e.requestID != "" {
		msg += " request_id=" + e.requestID
	}

	return msg
}

// IsProviderStatus는 응답 본문을 읽거나 노출하지 않고 provider HTTP status만 비교한다.
func IsProviderStatus(err error, statusCode int) bool {
	got, ok := ProviderStatusCode(err)

	return ok && got == statusCode
}

// ProviderStatusCode는 provider 본문을 노출하지 않고 HTTP status만 반환한다.
func ProviderStatusCode(err error) (int, bool) {
	if statusErr, ok := errors.AsType[*providerStatusError](err); ok {
		return statusErr.statusCode, true
	}

	if apiErr, ok := errors.AsType[*openai.Error](err); ok && apiErr.StatusCode > 0 {
		return apiErr.StatusCode, true
	}

	return 0, false
}

// ProviderErrorCode는 이미 본문과 분리해 검증한 provider 오류 코드만 반환한다.
// 메타데이터가 없는 오류는 빈 문자열로 보존하며 오류 문장에서 코드를 추정하지 않는다.
func ProviderErrorCode(err error) string {
	if statusErr, ok := errors.AsType[*providerStatusError](err); ok {
		return statusErr.code
	}

	return ""
}

func contentFreeProviderStatusError(operation string, statusCode int) *providerStatusError {
	return &providerStatusError{operation: operation, statusCode: statusCode}
}

// providerStatusErrorFromAPI는 SDK 오류에서 본문 없이 상태·정제된 code/type/param·request ID만 남긴다.
func providerStatusErrorFromAPI(operation string, apiErr *openai.Error) *providerStatusError {
	providerErr := contentFreeProviderStatusError(operation, apiErr.StatusCode)
	applyProviderErrorMeta(providerErr, providerErrorMeta{
		Code:  sanitizeProviderErrorToken(apiErr.Code),
		Type:  sanitizeProviderErrorToken(apiErr.Type),
		Param: sanitizeProviderErrorToken(apiErr.Param),
	})

	if apiErr.Response != nil {
		providerErr.requestID = sanitizeProviderErrorToken(apiErr.Response.Header.Get("X-Request-Id"))
	}

	return providerErr
}

// sanitizeCompletionError는 SDK 상태 오류를 정제된 provider 상태 오류로 바꾸고 그 밖의 오류는 그대로 둔다.
func sanitizeCompletionError(operation string, err error) error {
	if apiErr, ok := errors.AsType[*openai.Error](err); ok && apiErr != nil {
		return providerStatusErrorFromAPI(operation, apiErr)
	}

	return err
}

func applyProviderErrorMeta(err *providerStatusError, meta providerErrorMeta) {
	if err == nil {
		return
	}

	err.code = meta.Code
	err.errType = meta.Type
	err.param = meta.Param
}

type providerErrorMeta struct {
	Code  string
	Type  string
	Param string
}

func decodeProviderErrorMeta(raw []byte) providerErrorMeta {
	if len(raw) == 0 {
		return providerErrorMeta{}
	}

	var envelope struct {
		Error map[string]any `json:"error"`
	}

	if err := jsonv2.Unmarshal(raw, &envelope); err != nil || envelope.Error == nil {
		return providerErrorMeta{}
	}

	return providerErrorMeta{
		Code:  sanitizeProviderErrorToken(jsonStringValue(envelope.Error["code"])),
		Type:  sanitizeProviderErrorToken(jsonStringValue(envelope.Error["type"])),
		Param: sanitizeProviderErrorToken(jsonStringValue(envelope.Error["param"])),
	}
}

func jsonStringValue(value any) string {
	text, ok := value.(string)

	if !ok {
		return ""
	}

	return text
}

func sanitizeProviderErrorToken(value string) string {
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
