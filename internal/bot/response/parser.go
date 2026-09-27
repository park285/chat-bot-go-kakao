package response

import (
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"strings"
)

// Parse는 모델과 관계없이 같은 strict 계약으로 응답을 해석한다. Claude 계열에만 response_mode를 채우던
// parse profile은 운영 CHAT_MODEL·IMAGE_VISION_MODEL에 Claude 계열이 없음을 T18(2026-09-26)에서 확인해 삭제했다.
// Strict 해석에 실패한 원문에서 JSON 객체 후보를 추출해 다시 해석하던 salvage 경로도 30일 운영 로그의
// parse_recovered 0건(T18, 2026-09-26)을 근거로 삭제했으며, 실패는 호출자가 오류로 끝낸다.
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
