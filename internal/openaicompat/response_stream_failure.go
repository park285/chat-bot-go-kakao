package openaicompat

import (
	jsonv2 "encoding/json/v2"
	"fmt"
	"strings"
)

const (
	bareErrorEventType              = "error"
	responseFailedEventType         = "response.failed"
	imageContentPolicyViolationCode = "image_content_policy_violation"
	maxStreamFailureCodeLen         = 64
)

type streamFailureEnvelope struct {
	Code    string `json:"code"`
	Message string `json:"message"`
	Error   struct {
		Code    string `json:"code"`
		Message string `json:"message"`
	} `json:"error"`
	Response struct {
		Error struct {
			Code string `json:"code"`
		} `json:"error"`
		IncompleteDetails struct {
			Reason string `json:"reason"`
		} `json:"incomplete_details"`
	} `json:"response"`
}

func (envelope streamFailureEnvelope) code() string {
	for _, candidate := range []string{envelope.Code, envelope.Error.Code, envelope.Response.Error.Code, envelope.Response.IncompleteDetails.Reason} {
		if sanitized := sanitizeStreamFailureCode(candidate); sanitized != "" {
			return sanitized
		}
	}

	return ""
}

func refusalStreamCode(payload string) (string, bool) {
	var envelope streamFailureEnvelope

	if err := jsonv2.Unmarshal([]byte(payload), &envelope); err != nil {
		return "", false
	}

	switch code := envelope.code(); code {
	case imageAPIModerationBlockedCode, imageContentPolicyViolationCode:
		return code, true
	default:
		return "", false
	}
}

func describeStreamFailure(eventType, payload string) string {
	var envelope streamFailureEnvelope

	if err := jsonv2.Unmarshal([]byte(payload), &envelope); err != nil {
		return eventType
	}

	code := envelope.code()
	if code == "" {
		return eventType
	}

	return fmt.Sprintf("%s (%s)", eventType, code)
}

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
