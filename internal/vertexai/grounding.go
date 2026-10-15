package vertexai

import (
	"fmt"
	"strings"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
)

// nativeSearch는 응답에서 관측한 Google Search 실행 근거다. 출처는 groundingMetadata에만 있고,
// 검색 실행은 grounding 검색어나 server-side toolCall 검색어로 드러난다.
type nativeSearch struct {
	grounding *genai.GroundingMetadata
	// toolQueries는 응답 part로 받은 GOOGLE_SEARCH_WEB toolCall의 검색어 수다.
	toolQueries int
}

func candidateSearch(candidate *genai.Candidate) nativeSearch {
	search := nativeSearch{grounding: candidate.GroundingMetadata}

	if candidate.Content == nil {
		return search
	}

	for _, part := range candidate.Content.Parts {
		if part == nil || part.ToolCall == nil || part.ToolCall.ToolType != genai.ToolTypeGoogleSearchWeb {
			continue
		}

		// 검색어 목록이 없는 호출도 검색 한 번으로 센다.
		calls := 1

		if queries, ok := part.ToolCall.Args["queries"].([]any); ok && len(queries) > 0 {
			calls = len(queries)
		}

		search.toolQueries += calls
	}

	return search
}

// Stream chunk의 관측을 합친다. 검색 호출 part는 해당 chunk에만 한 번 오고 grounding은 마지막 값이 전체다.
func (s *nativeSearch) merge(chunk nativeSearch) {
	if chunk.grounding != nil {
		s.grounding = chunk.grounding
	}

	s.toolQueries += chunk.toolQueries
}

// calls는 같은 검색이 두 근거에 함께 보일 수 있어 더하지 않고 큰 쪽을 쓴다.
func (s *nativeSearch) calls() int {
	calls := s.toolQueries

	if s.grounding != nil {
		calls = max(calls, len(s.grounding.WebSearchQueries))
	}

	return calls
}

func applyNativeGrounding(req *cliproxy.CompletionRequest, result *cliproxy.CompletionResult, search nativeSearch, completionErr error) error {
	if !req.AllowWebSearch && !req.RequireWebSearch {
		return completionErr
	}

	result.WebSearchCalls = search.calls()
	result.AdditionalCostUnknown = result.WebSearchCalls > 0

	if completionErr != nil {
		return completionErr
	}

	if req.RequireWebSearch && result.WebSearchCalls == 0 {
		return fmt.Errorf("required Google Search was not observed: %w", ErrInvalidResponse)
	}

	if search.grounding != nil && result.WebSearchCalls > 0 {
		result.Citations = nativeCitations(search.grounding)
	}

	return nil
}

func nativeCitations(metadata *genai.GroundingMetadata) cliproxy.CitationMetadata {
	sources := make([]cliproxy.Citation, 0, len(metadata.GroundingChunks))

	for _, chunk := range metadata.GroundingChunks {
		if chunk == nil || chunk.Web == nil {
			continue
		}

		sources = append(sources, cliproxy.Citation{
			Title: strings.TrimSpace(chunk.Web.Title),
			URL:   strings.TrimSpace(chunk.Web.URI),
		})
	}

	// 공급자 HTML·검색어 본문은 전달하지 않고 기존 HTTPS 출처 정규화 계약만 재사용한다.
	result := (websearch.Result{Sources: sources}).Normalized()

	return cliproxy.CitationMetadata(result.Sources)
}
