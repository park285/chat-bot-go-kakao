package cliproxy

import (
	"fmt"
	"strings"

	json "github.com/park285/shared-go/pkg/json"
)

const (
	bareErrorEventType      = "error"
	maxStreamFailureCodeLen = 64
)

type streamFailureEnvelope struct {
	Code    string `json:"code"`
	Message string `json:"message"`
	Error   struct {
		Code    string `json:"code"`
		Message string `json:"message"`
	} `json:"error"`
	Response struct {
		IncompleteDetails struct {
			Reason string `json:"reason"`
		} `json:"incomplete_details"`
	} `json:"response"`
}

func (envelope streamFailureEnvelope) code() string {
	for _, candidate := range []string{envelope.Code, envelope.Error.Code, envelope.Response.IncompleteDetails.Reason} {
		if sanitized := sanitizeStreamFailureCode(candidate); sanitized != "" {
			return sanitized
		}
	}

	return ""
}

func describeStreamFailure(eventType, payload string) string {
	var envelope streamFailureEnvelope

	if err := json.Unmarshal([]byte(payload), &envelope); err != nil {
		return eventType
	}

	code := envelope.code()
	if code == "" {
		return eventType
	}

	return fmt.Sprintf("%s (%s)", eventType, code)
}

// provider가 제어하는 자유 텍스트가 에러 문자열로 새어 나가지 않도록, 열거형 식별자 형태를
// 벗어나면 코드 전체를 버린다. 진단에 필요한 것은 credit_balance_exhausted 같은 식별자뿐이고,
// message 필드는 어떤 경우에도 노출하지 않는다.
func sanitizeStreamFailureCode(code string) string {
	code = strings.TrimSpace(code)
	if code == "" || len(code) > maxStreamFailureCodeLen {
		return ""
	}

	for _, symbol := range code {
		if !isStreamFailureCodeRune(symbol) {
			return ""
		}
	}

	return code
}

func isStreamFailureCodeRune(symbol rune) bool {
	switch {
	case symbol >= 'a' && symbol <= 'z', symbol >= 'A' && symbol <= 'Z', symbol >= '0' && symbol <= '9':
		return true
	case symbol == '_', symbol == '-', symbol == '.':
		return true
	default:
		return false
	}
}
