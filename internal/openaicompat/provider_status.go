package openaicompat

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

// HTTPStatusCode는 본문을 제거한 공급자 상태만 공통 오류 계약에 노출한다.
func (e *providerStatusError) HTTPStatusCode() int { return e.statusCode }

// ProviderCode는 전송 계층에서 정제한 코드만 반환한다.
func (e *providerStatusError) ProviderCode() string { return e.code }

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
