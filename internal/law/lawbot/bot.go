package lawbot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/beopmang"
)

const (
	commandPrefix                = "!법령 "
	maxContextLaws               = 3
	maxRelatedLaws               = 2
	maxSelectiveOverviewArticles = 3
	maxCaseDetailResults         = 1
)

var errNoLawResults = errors.New("no law search results")

type lawSearchClient interface {
	Search(ctx context.Context, query string) ([]beopmang.SearchResult, error)
	GetLaw(ctx context.Context, opts beopmang.GetLawOptions) ([]beopmang.Article, error)
	SearchCases(ctx context.Context, opts beopmang.SearchCasesOptions) ([]beopmang.CaseSearchResult, error)
	GetCase(ctx context.Context, caseID string) (*beopmang.CaseDetail, error)
	Overview(ctx context.Context, opts beopmang.OverviewOptions) (*beopmang.OverviewResult, error)
}

type LawNameResolver interface {
	Resolve(query string) []string
}

type Provider struct {
	law         lawSearchClient
	resolver    LawNameResolver
	maxArticles int
	maxCases    int
	logger      *slog.Logger
}

type collectedMaterials struct {
	primary       []statuteContext
	related       []statuteContext
	caseSummaries []beopmang.CaseSearchResult
	caseDetails   []beopmang.CaseDetail
}

func NewProvider(law lawSearchClient, maxArticles, maxCases int, logger *slog.Logger) *Provider {
	if maxArticles <= 0 {
		maxArticles = 30
	}

	if maxCases <= 0 {
		maxCases = 3
	}

	return &Provider{
		law:         law,
		maxArticles: maxArticles,
		maxCases:    maxCases,
		logger:      logger,
	}
}

func (p *Provider) SetResolver(resolver LawNameResolver) {
	if p == nil {
		return
	}

	p.resolver = resolver
}

func ParseCommand(raw string) (string, bool) {
	if !strings.HasPrefix(raw, commandPrefix) {
		return "", false
	}

	query := strings.TrimSpace(strings.TrimPrefix(raw, commandPrefix))
	if query == "" {
		return "", false
	}

	return query, true
}

func (p *Provider) BuildContext(ctx context.Context, plan *RetrievalPlan) (string, error) {
	normalizedPlan := NormalizeRetrievalPlan(plan)
	if normalizedPlan.Mode == RetrievalModeFollowUp {
		return "", nil
	}

	targets, err := p.resolveTargets(ctx, &normalizedPlan)
	if err != nil {
		if errors.Is(err, errNoLawResults) {
			return "", nil
		}

		return "", fmt.Errorf("resolve law targets: %w", err)
	}

	materials, err := p.collectMaterials(ctx, &normalizedPlan, targets)
	if err != nil {
		return "", fmt.Errorf("collect law context: %w", err)
	}

	if len(materials.primary) == 0 && len(materials.related) == 0 && len(materials.caseSummaries) == 0 && len(materials.caseDetails) == 0 {
		return "", nil
	}

	return BuildLegalContexts(materials.primary, materials.related, materials.caseSummaries, materials.caseDetails), nil
}
