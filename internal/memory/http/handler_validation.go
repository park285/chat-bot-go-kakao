package memoryhttp

import (
	"strings"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/memory/transport"
)

func validPreferenceRequest(req *transport.PreferenceRequest) bool {
	return req != nil && validContextRequired(req.UserID, 256)
}

func validSetPreferenceRequest(req *transport.SetPreferenceRequest) bool {
	return req != nil && validContextRequired(req.UserID, 256)
}

func validChatSettingsRequest(req *transport.ChatSettingsRequest) bool {
	return req != nil && validContextRequired(req.UserID, 256)
}

func validSetChatSettingsRequest(req *transport.SetChatSettingsRequest) bool {
	return req != nil && validContextRequired(req.UserID, 256)
}

func validContextRequired(value string, limit int) bool {
	trimmed := strings.TrimSpace(value)
	if trimmed == "" {
		return false
	}

	if limit <= 0 {
		return true
	}

	return utf8.RuneCountInString(trimmed) <= limit
}

func validContextOptional(value string, limit int) bool {
	if limit <= 0 {
		return true
	}

	return utf8.RuneCountInString(strings.TrimSpace(value)) <= limit
}
