package vertexai

import (
	"fmt"
	"strings"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
)

type nativeSearch struct {
	grounding   *genai.GroundingMetadata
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

		calls := 1

		if queries, ok := part.ToolCall.Args["queries"].([]any); ok && len(queries) > 0 {
			calls = len(queries)
		}

		search.toolQueries += calls
	}

	return search
}

func (s *nativeSearch) merge(chunk nativeSearch) {
	if chunk.grounding != nil {
		s.grounding = chunk.grounding
	}

	s.toolQueries += chunk.toolQueries
}

func (s *nativeSearch) calls() int {
	calls := s.toolQueries

	if s.grounding != nil {
		calls = max(calls, len(s.grounding.WebSearchQueries))
	}

	return calls
}

func applyNativeGrounding(req *ai.CompletionRequest, result *ai.CompletionResult, search nativeSearch, completionErr error) error {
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

func nativeCitations(metadata *genai.GroundingMetadata) ai.CitationMetadata {
	sources := make([]ai.Citation, 0, len(metadata.GroundingChunks))

	for _, chunk := range metadata.GroundingChunks {
		if chunk == nil || chunk.Web == nil {
			continue
		}

		sources = append(sources, ai.Citation{
			Title: strings.TrimSpace(chunk.Web.Title),
			URL:   strings.TrimSpace(chunk.Web.URI),
		})
	}

	result := (websearch.Result{Sources: sources}).Normalized()

	return ai.CitationMetadata(result.Sources)
}
