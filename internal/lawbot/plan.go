package lawbot

import "strings"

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
