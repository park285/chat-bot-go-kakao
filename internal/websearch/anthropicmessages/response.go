package anthropicmessages

import (
	"bytes"
	"encoding/json/jsontext"
	jsonv2 "encoding/json/v2"
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
)

const (
	blockTypeText                = "text"
	blockTypeServerToolUse       = "server_tool_use"
	blockTypeWebSearchToolResult = "web_search_tool_result"
	blockTypeWebSearchResult     = "web_search_result"
	blockTypeWebSearchError      = "web_search_tool_result_error"
)

type messagesRequest struct {
	Model     string         `json:"model"`
	MaxTokens int            `json:"max_tokens"`
	Thinking  thinkingConfig `json:"thinking"`
	System    string         `json:"system"`
	Messages  []messageParam `json:"messages"`
	Tools     []toolParam    `json:"tools"`
	Stream    bool           `json:"stream"`
}

type thinkingConfig struct {
	Type string `json:"type"`
}

type messageParam struct {
	Role    string `json:"role"`
	Content string `json:"content"`
}

type toolParam struct {
	Type    string `json:"type"`
	Name    string `json:"name"`
	MaxUses int    `json:"max_uses"`
}

type messagesResponse struct {
	StopReason string         `json:"stop_reason"`
	Content    []contentBlock `json:"content"`
	Usage      usage          `json:"usage"`
	texts      []*strings.Builder
}

type contentBlock struct {
	Type      string         `json:"type"`
	Text      string         `json:"text"`
	ToolUseID string         `json:"tool_use_id"`
	Content   jsontext.Value `json:"content"`
}

type usage struct {
	InputTokens   *int64           `json:"input_tokens"`
	OutputTokens  *int64           `json:"output_tokens"`
	CachedInput   int64            `json:"cache_read_input_tokens"`
	CacheWrite    int64            `json:"cache_creation_input_tokens"`
	ServerToolUse *serverToolUsage `json:"server_tool_use"`
}

type serverToolUsage struct {
	WebSearchRequests *int `json:"web_search_requests"`
}

type webSearchResult struct {
	Type  string `json:"type"`
	Title string `json:"title"`
	URL   string `json:"url"`
}

type webSearchToolError struct {
	Type      string `json:"type"`
	ErrorCode string `json:"error_code"`
}

func parseResponse(resp *messagesResponse) (websearch.Result, error) {
	var (
		texts      []string
		sources    []ai.Citation
		toolUses   int
		errorCodes []string
	)

	for i := range resp.Content {
		block := &resp.Content[i]

		switch block.Type {
		case blockTypeText:
			if text := strings.TrimSpace(block.Text); text != "" {
				texts = append(texts, text)
			}
		case blockTypeServerToolUse:
			toolUses++
		case blockTypeWebSearchToolResult:
			results, errorCode, err := parseToolResultContent(block.Content)
			if err != nil {
				return websearch.Result{}, fmt.Errorf("parse web_search_tool_result: %w", err)
			}

			sources = append(sources, results...)

			if errorCode != "" {
				errorCodes = append(errorCodes, errorCode)
			}
		}
	}

	if len(texts) == 0 && len(errorCodes) > 0 {
		return websearch.Result{}, fmt.Errorf("%w: error_code %s", ErrSearchToolFailed, strings.Join(errorCodes, ","))
	}

	searchRequests := toolUses

	if use := resp.Usage.ServerToolUse; use != nil && use.WebSearchRequests != nil {
		searchRequests = *use.WebSearchRequests
	}

	return websearch.Result{
		Brief:          strings.Join(texts, "\n"),
		Sources:        sources,
		SearchRequests: searchRequests,
	}, nil
}

func parseToolResultContent(raw jsontext.Value) ([]ai.Citation, string, error) {
	trimmed := bytes.TrimLeft(raw, " \t\r\n")
	if len(trimmed) == 0 {
		return nil, "", nil
	}

	if trimmed[0] == '{' {
		var toolErr webSearchToolError

		if err := jsonv2.Unmarshal(trimmed, &toolErr); err != nil {
			return nil, "", fmt.Errorf("decode web_search_tool_result error: %w", err)
		}

		if toolErr.Type != blockTypeWebSearchError {
			return nil, "", nil
		}

		return nil, defaultErrorCode(toolErr.ErrorCode), nil
	}

	if trimmed[0] != '[' {
		return nil, "", nil
	}

	var results []webSearchResult

	if err := jsonv2.Unmarshal(trimmed, &results); err != nil {
		return nil, "", fmt.Errorf("decode web_search_tool_result content: %w", err)
	}

	citations := make([]ai.Citation, 0, len(results))

	for _, result := range results {
		if result.Type != blockTypeWebSearchResult {
			continue
		}

		citations = append(citations, ai.Citation{Title: result.Title, URL: result.URL})
	}

	return citations, "", nil
}

func defaultErrorCode(code string) string {
	if code = providerToken(code); code != "" {
		return code
	}

	return "unknown"
}
