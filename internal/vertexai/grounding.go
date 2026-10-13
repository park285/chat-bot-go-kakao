package vertexai

import (
	"fmt"
	"strings"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
)

func applyNativeGrounding(req *cliproxy.CompletionRequest, result *cliproxy.CompletionResult, metadata *genai.GroundingMetadata, completionErr error) error {
	if !req.AllowWebSearch && !req.RequireWebSearch {
		return completionErr
	}

	if metadata != nil {
		result.WebSearchCalls = len(metadata.WebSearchQueries)
		result.AdditionalCostUnknown = result.WebSearchCalls > 0
	}

	if completionErr != nil {
		return completionErr
	}

	if req.RequireWebSearch && result.WebSearchCalls == 0 {
		return fmt.Errorf("required Google Search was not observed: %w", ErrInvalidResponse)
	}

	if metadata != nil && result.WebSearchCalls > 0 {
		result.Citations = nativeCitations(metadata)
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
