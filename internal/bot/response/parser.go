package response

import (
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"strings"
)

// Parse는 모델과 관계없이 응답의 strict 계약을 검증한다. 실패한 원문을 복구하지 않고 오류로 반환한다.
func Parse(raw string) (AssistantResponse, error) {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return AssistantResponse{}, errors.New("parse response: empty payload")
	}

	var resp AssistantResponse

	if err := jsonv2.Unmarshal([]byte(trimmed), &resp); err != nil {
		return AssistantResponse{}, fmt.Errorf("parse response strict json: unmarshal assistant response: %w", err)
	}

	resp.Normalize()

	if err := resp.Validate(); err != nil {
		return AssistantResponse{}, fmt.Errorf("parse response strict json: validate assistant response: %w", err)
	}

	return resp, nil
}
