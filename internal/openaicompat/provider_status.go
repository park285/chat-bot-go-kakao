package openaicompat

import (
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"io"
	"time"

	"github.com/openai/openai-go/v3"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

const providerRequestIDHeader = "X-Request-Id"

// streamHTTP 요청(이미지 생성 스트림·입력 토큰 집계)은 client 전체 timeout이 없어 오류 본문을 이 시간까지만 기다린다.
// 텍스트 경로는 client 전체 timeout이 이 역할을 한다.
const providerErrorBodyReadTimeout = 5 * time.Second

func readBoundedErrorBody(body io.Reader) ([]byte, error) {
	raw, err := io.ReadAll(io.LimitReader(body, maxProviderErrorBodyBytes+1))
	if err != nil {
		return nil, fmt.Errorf("read provider error body: %w", err)
	}

	if len(raw) > maxProviderErrorBodyBytes {
		return nil, nil
	}

	return raw, nil
}

func readStreamErrorBody(body io.ReadCloser) []byte {
	timer := time.AfterFunc(providerErrorBodyReadTimeout, func() { _ = body.Close() })
	raw, err := readBoundedErrorBody(body)

	timer.Stop()

	if err != nil {
		return nil
	}

	return raw
}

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
