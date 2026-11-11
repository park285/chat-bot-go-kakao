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

func (e *providerStatusError) HTTPStatusCode() int { return e.statusCode }

func (e *providerStatusError) ProviderCode() string { return e.code }

func contentFreeProviderStatusError(operation string, statusCode int) *providerStatusError {
	return &providerStatusError{operation: operation, statusCode: statusCode}
}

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
