package bot

import (
	"slices"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
)

func applySearchMetadata(resp *botresponse.AssistantResponse, completion ai.CompletionResult) {
	if resp == nil {
		return
	}

	// 네이티브 입력 근거는 웹 검색의 성공·실패와 독립적이다.
	resp.InputVideoURLs = slices.Clone(completion.InputVideoURLs)

	if completion.WebSearchGroundingFailed {
		resp.SearchStatus = botresponse.SearchStatusUnavailable
		resp.Sources = []botresponse.Source{}

		return
	}

	if completion.WebSearchCalls < 1 {
		resp.SearchStatus = botresponse.SearchStatusNotApplicable
		resp.Sources = []botresponse.Source{}

		return
	}

	if len(completion.Citations) > 0 {
		resp.Sources = sourcesFromCitations(completion.Citations)
	} else if len(resp.InputVideoURLs) > 0 {
		// 영상 분석은 모델이 제시한 웹 링크를 실제 조회했다는 근거가 아니다.
		resp.Sources = []botresponse.Source{}
	} else {
		candidates := make(ai.CitationMetadata, 0, len(resp.Sources))
		for _, source := range resp.Sources {
			candidates = append(candidates, ai.Citation{Title: source.Title, URL: source.URL})
		}

		resp.Sources = sourcesFromCitations(candidates)
	}

	if len(resp.Sources) > 0 || (len(completion.Citations) > 0 && len(resp.InputVideoURLs) == 0) {
		resp.SearchStatus = botresponse.SearchStatusWebSearchUsed
	} else if len(resp.InputVideoURLs) > 0 {
		resp.SearchStatus = botresponse.SearchStatusNotApplicable
	} else {
		resp.SearchStatus = botresponse.SearchStatusWebSearchNoResults
	}
}

func sourcesFromCitations(citations ai.CitationMetadata) []botresponse.Source {
	normalized := websearch.Result{Sources: citations}.Normalized().Sources

	sources := make([]botresponse.Source, 0, len(normalized))
	for _, citation := range normalized {
		sources = append(sources, botresponse.Source{Title: citation.Title, URL: citation.URL})
	}

	return sources
}
