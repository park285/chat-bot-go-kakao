package openaicompat

import (
	jsonv2 "encoding/json/v2"
	"errors"

	"github.com/openai/openai-go/v3"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

const providerRequestIDHeader = "X-Request-Id"

func providerStatusErrorFromAPI(operation string, apiErr *openai.Error) *ai.ProviderStatusError {
	statusErr := &ai.ProviderStatusError{
		Operation: operation, StatusCode: apiErr.StatusCode, Code: apiErr.Code, Type: apiErr.Type, Param: apiErr.Param,
	}
	if apiErr.Response != nil {
		statusErr.RequestID = apiErr.Response.Header.Get(providerRequestIDHeader)
	}

	return statusErr
}

func sanitizeCompletionError(operation string, err error) error {
	if apiErr, ok := errors.AsType[*openai.Error](err); ok && apiErr != nil {
		return providerStatusErrorFromAPI(operation, apiErr)
	}

	return err
}

// providerStatusErrorFromBody는 오류 본문에서 code/type/param만 꺼내고 나머지 본문은 버린다.
func providerStatusErrorFromBody(operation string, statusCode int, raw []byte) *ai.ProviderStatusError {
	statusErr := &ai.ProviderStatusError{Operation: operation, StatusCode: statusCode}

	if len(raw) == 0 {
		return statusErr
	}

	var envelope struct {
		Error map[string]any `json:"error"`
	}

	if err := jsonv2.Unmarshal(raw, &envelope); err != nil || envelope.Error == nil {
		return statusErr
	}

	statusErr.Code = jsonStringValue(envelope.Error["code"])
	statusErr.Type = jsonStringValue(envelope.Error["type"])
	statusErr.Param = jsonStringValue(envelope.Error["param"])

	return statusErr
}

func jsonStringValue(value any) string {
	text, ok := value.(string)

	if !ok {
		return ""
	}

	return text
}
