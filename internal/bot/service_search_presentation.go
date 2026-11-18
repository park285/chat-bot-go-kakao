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
