package bot

import (
	"net/url"
	"strings"

	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

const maxAnswerSources = 4

func applySearchMetadata(resp *botresponse.AssistantResponse, completion cliproxy.CompletionResult) {
	if resp == nil {
		return
	}

	if completion.WebSearchCalls < 1 {
		resp.SearchStatus = botresponse.SearchStatusNotApplicable
		resp.Sources = []botresponse.Source{}

		return
	}

	if len(completion.Citations) > 0 {
		resp.SearchStatus = botresponse.SearchStatusWebSearchUsed
		resp.Sources = sourcesFromCitations(completion.Citations)

		return
	}

	resp.Sources = validatedSourceCandidates(resp.Sources)
	if len(resp.Sources) == 0 {
		resp.SearchStatus = botresponse.SearchStatusWebSearchNoResults

		return
	}

	resp.SearchStatus = botresponse.SearchStatusWebSearchUsed
}

func validatedSourceCandidates(candidates []botresponse.Source) []botresponse.Source {
	limit := min(len(candidates), maxAnswerSources)
	sources := make([]botresponse.Source, 0, limit)
	seen := make(map[string]struct{}, limit)

	for i := range candidates {
		candidateURL := strings.TrimSpace(candidates[i].URL)
		parsed, err := url.ParseRequestURI(candidateURL)

		if err != nil || !strings.EqualFold(parsed.Scheme, "https") || parsed.Hostname() == "" || parsed.User != nil {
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
	limit := min(len(citations), maxAnswerSources)
	sources := make([]botresponse.Source, 0, limit)
	seen := make(map[string]struct{}, limit)

	for i := range limit {
		sourceURL := strings.TrimSpace(citations[i].URL)
		if sourceURL == "" {
			continue
		}

		if _, exists := seen[sourceURL]; exists {
			continue
		}

		seen[sourceURL] = struct{}{}
		sources = append(sources, botresponse.Source{
			Title: citationTitle(citations[i].Title, sourceURL),
			URL:   sourceURL,
		})
	}

	return sources
}

func citationTitle(title, sourceURL string) string {
	if title = strings.TrimSpace(title); title != "" {
		return title
	}

	parsed, err := url.Parse(sourceURL)
	if err != nil || strings.TrimSpace(parsed.Hostname()) == "" {
		return "Source"
	}

	return strings.TrimPrefix(strings.ToLower(parsed.Hostname()), "www.")
}
