package response

import (
	"errors"
	"fmt"
	"strings"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

type ParseMetadata struct {
	UsedFallback bool
}

func Parse(raw string) (AssistantResponse, ParseMetadata, error) {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return AssistantResponse{}, ParseMetadata{}, errors.New("parse response: empty payload")
	}

	resp, err := parseStrict(trimmed)
	if err == nil {
		return resp, ParseMetadata{}, nil
	}

	extracted, ok := extractFirstJSONObject(raw)
	if !ok {
		return AssistantResponse{}, ParseMetadata{}, fmt.Errorf("parse response strict json: %w", err)
	}

	resp, fallbackErr := parseStrict(extracted)
	if fallbackErr != nil {
		return AssistantResponse{}, ParseMetadata{}, fmt.Errorf("parse response fallback json: %w", fallbackErr)
	}

	return resp, ParseMetadata{UsedFallback: true}, nil
}

func parseStrict(raw string) (AssistantResponse, error) {
	var resp AssistantResponse
	if err := jsonx.Unmarshal([]byte(raw), &resp); err != nil {
		return AssistantResponse{}, fmt.Errorf("unmarshal assistant response: %w", err)
	}

	resp.Normalize()

	if err := resp.Validate(); err != nil {
		return AssistantResponse{}, fmt.Errorf("validate assistant response: %w", err)
	}

	return resp, nil
}

func extractFirstJSONObject(raw string) (string, bool) {
	start := strings.Index(raw, "{")
	if start < 0 {
		return "", false
	}

	end, ok := findBalancedJSONObjectEnd(raw[start:])
	if !ok {
		return "", false
	}

	return strings.TrimSpace(raw[start : start+end]), true
}

func findBalancedJSONObjectEnd(raw string) (int, bool) {
	depth := 0
	inString := false
	escaped := false

	for i, r := range raw {
		if inString {
			state := advanceJSONStringState(r, jsonStringState{inString: inString, escaped: escaped})

			inString = state.inString
			escaped = state.escaped

			continue
		}

		switch r {
		case '"':
			inString = true
		case '{':
			depth++
		case '}':
			depth--
			if depth == 0 {
				return i + 1, true
			}
		}
	}

	return 0, false
}

type jsonStringState struct {
	inString bool
	escaped  bool
}

func advanceJSONStringState(r rune, state jsonStringState) jsonStringState {
	if state.escaped {
		return jsonStringState{inString: true}
	}

	if r == '\\' {
		return jsonStringState{inString: true, escaped: true}
	}

	if r == '"' {
		return jsonStringState{}
	}

	return jsonStringState{inString: state.inString}
}
