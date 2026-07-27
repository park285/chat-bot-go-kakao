package lawbot

import (
	"regexp"
	"strings"
)

var articleNumberPattern = regexp.MustCompile(`제(\d+)조`)

var caseDetailIntentPattern = regexp.MustCompile(`해석|판단|책임|예외|위법|적법|과실|배상|성립|효력`)

type RetrievalMode string

const (
	RetrievalModeFollowUp    RetrievalMode = "FOLLOWUP"
	RetrievalModeArticle     RetrievalMode = "ARTICLE"
	RetrievalModeLawGrep     RetrievalMode = "LAW_GREP"
	RetrievalModeLawOverview RetrievalMode = "LAW_OVERVIEW"
)

type CaseMode string

const (
	CaseModeNone    CaseMode = "NONE"
	CaseModeSummary CaseMode = "SUMMARY"
	CaseModeDetail  CaseMode = "DETAIL"
)

type RetrievalPlan struct {
	Mode          RetrievalMode
	Primary       string
	Related       []string
	Search        string
	CaseMode      CaseMode
	OriginalQuery string
}

func ParseRetrievalMode(raw string) RetrievalMode {
	switch strings.ToUpper(strings.TrimSpace(raw)) {
	case string(RetrievalModeFollowUp):
		return RetrievalModeFollowUp
	case string(RetrievalModeArticle):
		return RetrievalModeArticle
	case string(RetrievalModeLawOverview):
		return RetrievalModeLawOverview
	case string(RetrievalModeLawGrep):
		return RetrievalModeLawGrep
	default:
		return ""
	}
}

func ParseCaseMode(raw string) CaseMode {
	switch strings.ToUpper(strings.TrimSpace(raw)) {
	case string(CaseModeNone):
		return CaseModeNone
	case string(CaseModeDetail):
		return CaseModeDetail
	case string(CaseModeSummary):
		return CaseModeSummary
	default:
		return ""
	}
}

func InferCaseMode(query string) CaseMode {
	if caseDetailIntentPattern.MatchString(strings.TrimSpace(query)) {
		return CaseModeDetail
	}

	return CaseModeSummary
}

func DefaultRetrievalPlan(query string) RetrievalPlan {
	plan := RetrievalPlan{Search: query, OriginalQuery: query}

	return NormalizeRetrievalPlan(&plan)
}

func NormalizeRetrievalPlan(plan *RetrievalPlan) RetrievalPlan {
	trimRetrievalPlan(plan)
	fillRetrievalPlanQueries(plan)
	fillRetrievalPlanMode(plan)

	if plan.Mode == RetrievalModeFollowUp {
		return newFollowUpRetrievalPlan(plan)
	}

	plan.Related = normalizeRelatedLawNames(plan.Primary, plan.Related)
	fillRetrievalPlanCaseMode(plan)

	return *plan
}

func trimRetrievalPlan(plan *RetrievalPlan) {
	plan.OriginalQuery = strings.TrimSpace(plan.OriginalQuery)
	plan.Primary = strings.TrimSpace(plan.Primary)
	plan.Search = strings.TrimSpace(plan.Search)
}

func fillRetrievalPlanQueries(plan *RetrievalPlan) {
	if plan.OriginalQuery == "" {
		plan.OriginalQuery = plan.Search
	}

	if plan.Search == "" {
		plan.Search = plan.OriginalQuery
	}
}

func fillRetrievalPlanMode(plan *RetrievalPlan) {
	if plan.Mode != "" {
		return
	}

	if extractArticleNumberFromText(plan.Search) != "" {
		plan.Mode = RetrievalModeArticle

		return
	}

	plan.Mode = RetrievalModeLawGrep
}

func newFollowUpRetrievalPlan(plan *RetrievalPlan) RetrievalPlan {
	plan.Related = nil
	plan.Primary = ""
	plan.Search = ""
	plan.CaseMode = CaseModeNone

	return *plan
}

func normalizeRelatedLawNames(primary string, relatedNames []string) []string {
	related := make([]string, 0, min(len(relatedNames), maxRelatedLaws))
	seen := make(map[string]struct{}, len(relatedNames)+1)

	if primary != "" {
		seen[primary] = struct{}{}
	}

	for _, relatedName := range relatedNames {
		trimmed := strings.TrimSpace(relatedName)
		if trimmed == "" {
			continue
		}

		if _, exists := seen[trimmed]; exists {
			continue
		}

		seen[trimmed] = struct{}{}
		related = append(related, trimmed)

		if len(related) == maxRelatedLaws {
			break
		}
	}

	return related
}

func fillRetrievalPlanCaseMode(plan *RetrievalPlan) {
	if plan.CaseMode != "" {
		return
	}

	plan.CaseMode = InferCaseMode(plan.OriginalQuery)
}
