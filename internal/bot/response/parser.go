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
	resp, meta, err := parseWithProfile(raw, parseProfileDefault)
	if err != nil {
		return AssistantResponse{}, ParseMetadata{}, fmt.Errorf("parse response default profile: %w", err)
	}

	return resp, meta, nil
}

func ParseForModel(model, raw string) (AssistantResponse, ParseMetadata, error) {
	resp, meta, err := parseWithProfile(raw, parseProfileForModel(model))
	if err != nil {
		return AssistantResponse{}, ParseMetadata{}, fmt.Errorf("parse response for model %q: %w", strings.TrimSpace(model), err)
	}

	return resp, meta, nil
}

func parseWithProfile(raw string, profile parseProfile) (AssistantResponse, ParseMetadata, error) {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return AssistantResponse{}, ParseMetadata{}, errors.New("parse response: empty payload")
	}

	resp, err := parseStrict(trimmed, profile)
	if err == nil {
		return resp, ParseMetadata{}, nil
	}

	candidates := extractJSONObjectCandidates(raw)
	if len(candidates) == 0 {
		return AssistantResponse{}, ParseMetadata{}, fmt.Errorf("parse response strict json: %w", err)
	}

	var fallbackErr error

	for _, candidate := range candidates {
		resp, fallbackErr = parseStrict(candidate, profile)
		if fallbackErr == nil {
			return resp, ParseMetadata{UsedFallback: true}, nil
		}
	}

	return AssistantResponse{}, ParseMetadata{}, fmt.Errorf("parse response fallback json: %w", fallbackErr)
}

type parseProfile string

const (
	parseProfileDefault parseProfile = "default"
	parseProfileClaude  parseProfile = "claude"
)

func parseProfileForModel(model string) parseProfile {
	normalized := strings.ToLower(strings.TrimSpace(model))
	if strings.Contains(normalized, "claude") {
		return parseProfileClaude
	}

	return parseProfileDefault
}

func parseStrict(raw string, profile parseProfile) (AssistantResponse, error) {
	var resp AssistantResponse
	if err := jsonx.Unmarshal([]byte(raw), &resp); err != nil {
		return AssistantResponse{}, fmt.Errorf("unmarshal assistant response: %w", err)
	}

	normalizeCompatibleResponse(&resp, profile)

	if err := resp.Validate(); err != nil {
		return AssistantResponse{}, fmt.Errorf("validate assistant response: %w", err)
	}

	return resp, nil
}

func normalizeCompatibleResponse(resp *AssistantResponse, profile parseProfile) {
	if resp == nil {
		return
	}

	resp.Normalize()

	if profile == parseProfileClaude && resp.ResponseMode == "" && resp.AnswerBody != "" {
		resp.ResponseMode = ModeAnswer
	}

	if normalizedStatus, ok := normalizeCompatibleSearchStatus(resp.SearchStatus, len(resp.Sources) > 0, profile); ok {
		resp.SearchStatus = normalizedStatus
	}
}

func normalizeCompatibleSearchStatus(status SearchStatus, hasSources bool, profile parseProfile) (SearchStatus, bool) {
	switch strings.TrimSpace(string(status)) {
	case string(SearchStatusNotApplicable), string(SearchStatusWebSearchUsed), string(SearchStatusWebSearchNoResults), string(SearchStatusWebSearchError):
		return status, true
	default:
		if profile != parseProfileClaude {
			return status, false
		}

		switch strings.TrimSpace(string(status)) {
		case "", "not_searched", "not searched", "none", "no_search", "no_search_used":
			if hasSources {
				return SearchStatusWebSearchUsed, true
			}

			return SearchStatusNotApplicable, true
		case "searched", "search_used", "web_searched", "web_search", "used_search":
			return SearchStatusWebSearchUsed, true
		case "search_no_results", "no_results", "searched_no_results":
			return SearchStatusWebSearchNoResults, true
		case "search_error", "search_failed", "search_failure":
			return SearchStatusWebSearchError, true
		default:
			return status, false
		}
	}
}

func extractJSONObjectCandidates(raw string) []string {
	candidates := make([]string, 0, 2)
	searchFrom := 0

	for searchFrom < len(raw) {
		start := strings.Index(raw[searchFrom:], "{")
		if start < 0 {
			break
		}

		start += searchFrom

		end, ok := findBalancedJSONObjectEnd(raw[start:])
		if !ok {
			break
		}

		candidate := strings.TrimSpace(raw[start : start+end])
		if candidate != "" {
			candidates = append(candidates, candidate)
		}

		searchFrom = start + end
	}

	return candidates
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
