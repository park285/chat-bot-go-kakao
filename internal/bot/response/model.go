package response

import (
	"errors"
	"fmt"
	"strings"
)

type Mode string

const (
	ModeAnswer        Mode = "answer"
	ModeClarification Mode = "clarification"
	ModeRefusal       Mode = "refusal"
)

type SearchStatus string

const (
	SearchStatusNotApplicable      SearchStatus = "not_applicable"
	SearchStatusWebSearchUsed      SearchStatus = "web_search_used"
	SearchStatusWebSearchNoResults SearchStatus = "web_search_no_results"
	SearchStatusWebSearchError     SearchStatus = "web_search_error"
)

type Source struct {
	Title string `json:"title"`
	URL   string `json:"url"`
}

type AssistantResponse struct {
	ResponseMode    Mode         `json:"response_mode"`
	AnswerBody      string       `json:"answer_body"`
	SearchStatus    SearchStatus `json:"search_status"`
	RelatedConcepts []string     `json:"related_concepts"`
	Sources         []Source     `json:"sources"`
}

func (r *AssistantResponse) Normalize() {
	r.ResponseMode = Mode(strings.TrimSpace(string(r.ResponseMode)))
	r.AnswerBody = strings.TrimSpace(r.AnswerBody)
	r.SearchStatus = SearchStatus(strings.TrimSpace(string(r.SearchStatus)))

	if r.RelatedConcepts == nil {
		r.RelatedConcepts = []string{}
	}

	if r.Sources == nil {
		r.Sources = []Source{}
	}

	for i := range r.RelatedConcepts {
		r.RelatedConcepts[i] = strings.TrimSpace(r.RelatedConcepts[i])
	}

	for i := range r.Sources {
		r.Sources[i].Title = strings.TrimSpace(r.Sources[i].Title)
		r.Sources[i].URL = strings.TrimSpace(r.Sources[i].URL)
	}
}

func (r *AssistantResponse) Validate() error {
	if !validMode(r.ResponseMode) {
		return fmt.Errorf("invalid response_mode %q", r.ResponseMode)
	}

	if strings.TrimSpace(r.AnswerBody) == "" {
		return errors.New("answer_body must not be empty")
	}

	if !validSearchStatus(r.SearchStatus) {
		return fmt.Errorf("invalid search_status %q", r.SearchStatus)
	}

	for i := range r.Sources {
		if r.Sources[i].Title == "" {
			return fmt.Errorf("sources[%d].title must not be empty", i)
		}

		if r.Sources[i].URL == "" {
			return fmt.Errorf("sources[%d].url must not be empty", i)
		}
	}

	return nil
}

func validMode(mode Mode) bool {
	switch mode {
	case ModeAnswer, ModeClarification, ModeRefusal:
		return true
	default:
		return false
	}
}

func validSearchStatus(status SearchStatus) bool {
	switch status {
	case SearchStatusNotApplicable, SearchStatusWebSearchUsed, SearchStatusWebSearchNoResults, SearchStatusWebSearchError:
		return true
	default:
		return false
	}
}
