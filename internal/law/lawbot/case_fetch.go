package lawbot

import (
	"context"
	"fmt"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/beopmang"
)

func (p *Provider) fetchCases(
	ctx context.Context,
	plan *RetrievalPlan,
	primary *beopmang.SearchResult,
) ([]beopmang.CaseSearchResult, []beopmang.CaseDetail, error) {
	articleNumber := p.extractArticleNumber(plan.Search)
	if articleNumber == "" {
		articleNumber = p.extractArticleNumber(plan.OriginalQuery)
	}

	caseResults, err := p.law.SearchCases(ctx, beopmang.SearchCasesOptions{
		Query:   firstNonEmpty(plan.Search, plan.OriginalQuery),
		LawID:   primary.LawID,
		Article: articleNumber,
		Mode:    "semantic",
	})
	if err != nil {
		if p.logger != nil {
			p.logger.Warn("law_case_search_failed", slog.Any("error", err))
		}

		return nil, nil, fmt.Errorf("search cases: %w", err)
	}

	if len(caseResults) > p.maxCases {
		caseResults = caseResults[:p.maxCases]
	}

	if plan.CaseMode != CaseModeDetail || len(caseResults) == 0 {
		return caseResults, nil, nil
	}

	details, detailErr := p.fetchCaseDetails(ctx, caseResults)
	if detailErr != nil {
		return caseResults, details, fmt.Errorf("fetch case details: %w", detailErr)
	}

	return caseResults, details, nil
}

func (p *Provider) fetchCaseDetails(ctx context.Context, caseResults []beopmang.CaseSearchResult) ([]beopmang.CaseDetail, error) {
	details := make([]beopmang.CaseDetail, 0, maxCaseDetailResults)

	var firstErr error

	for idx := range caseResults[:min(len(caseResults), maxCaseDetailResults)] {
		if ctx.Err() != nil {
			break
		}

		detail, getErr := p.law.GetCase(ctx, caseResults[idx].PrecID)
		if getErr != nil {
			if firstErr == nil {
				firstErr = fmt.Errorf("get case %q: %w", caseResults[idx].PrecID, getErr)
			}

			if p.logger != nil {
				p.logger.Warn("law_case_detail_failed", slog.String("case_id", caseResults[idx].PrecID), slog.Any("error", getErr))
			}

			continue
		}

		if detail == nil {
			continue
		}

		details = append(details, *detail)
	}

	return details, firstErr
}
