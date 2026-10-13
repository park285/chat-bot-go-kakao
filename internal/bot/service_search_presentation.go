package bot

import (
	"slices"
	"strings"

	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
)

const maxAnswerSources = 4

func applySearchMetadata(resp *botresponse.AssistantResponse, completion cliproxy.CompletionResult) {
	if resp == nil {
		return
	}

	// Native input evidence is independent of web retrieval, including its failures.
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
		// Video analysis is not evidence that model-proposed web links were retrieved.
		resp.Sources = []botresponse.Source{}
	} else {
		resp.Sources = validatedSourceCandidates(resp.Sources)
	}

	if len(resp.Sources) > 0 || (len(completion.Citations) > 0 && len(resp.InputVideoURLs) == 0) {
		resp.SearchStatus = botresponse.SearchStatusWebSearchUsed
	} else if len(resp.InputVideoURLs) > 0 {
		resp.SearchStatus = botresponse.SearchStatusNotApplicable
	} else {
		resp.SearchStatus = botresponse.SearchStatusWebSearchNoResults
	}
}

func validatedSourceCandidates(candidates []botresponse.Source) []botresponse.Source {
	limit := min(len(candidates), maxAnswerSources)
	sources := make([]botresponse.Source, 0, limit)
	seen := make(map[string]struct{}, limit)

	for i := range candidates {
		candidateURL := strings.TrimSpace(candidates[i].URL)
		if !websearch.ValidSourceURL(candidateURL) {
			continue
		}

		key := strings.ToLower(candidateURL)
		if _, exists := seen[key]; exists {
			continue
		}

		seen[key] = struct{}{}

		sources = append(sources, botresponse.Source{
			Title: citationTitle(candidates[i].Title, candidateURL),
			URL:   candidateURL,
		})

		if len(sources) == maxAnswerSources {
			break
		}
	}

	return sources
}

func sourcesFromCitations(citations cliproxy.CitationMetadata) []botresponse.Source {
	candidates := make([]botresponse.Source, 0, len(citations))
	for _, citation := range citations {
		candidates = append(candidates, botresponse.Source{Title: citation.Title, URL: citation.URL})
	}

	return validatedSourceCandidates(candidates)
}

func citationTitle(title, sourceURL string) string {
	return websearch.NormalizeSourceTitle(title, sourceURL)
}
