package lawbot

import (
	"context"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/beopmang"
)

func appendRemainingGrepArticles(ctx context.Context, resolved *[]beopmang.Article, remaining []beopmang.Article) bool {
	if ctx.Err() == nil {
		return false
	}

	*resolved = append(*resolved, remaining...)

	return true
}

func (p *Provider) resolveSingleGrepArticle(
	ctx context.Context,
	target *beopmang.SearchResult,
	grepResult *beopmang.Article,
	seen map[string]struct{},
) (beopmang.Article, bool) {
	articleNumber := p.extractArticleNumber(grepResult.Label)
	if articleNumber == "" {
		return *grepResult, true
	}

	if _, exists := seen[articleNumber]; exists {
		return beopmang.Article{}, false
	}

	seen[articleNumber] = struct{}{}

	fullArticles, err := p.fetchArticleByNumber(ctx, target, articleNumber)
	if err != nil {
		if p.logger != nil {
			p.logger.Warn("law_article_resolve_failed",
				slog.String("law_id", target.LawID),
				slog.String("law_name", target.LawName),
				slog.String("label", grepResult.Label),
				slog.Any("error", err))
		}

		return *grepResult, true
	}

	if len(fullArticles) == 0 {
		return *grepResult, true
	}

	return fullArticles[0], true
}

func (p *Provider) selectOverviewArticle(
	ctx context.Context,
	target *beopmang.SearchResult,
	overview *beopmang.OverviewResult,
	topArticle beopmang.OverviewArticle,
) beopmang.Article {
	fallback := beopmang.Article{
		LawID:    overview.LawID,
		LawName:  overview.LawName,
		Label:    topArticle.Label,
		FullText: topArticle.Snippet,
	}

	articleNumber := extractArticleNumberFromText(topArticle.Label)
	if articleNumber == "" {
		return fallback
	}

	selected, err := p.fetchArticleByNumber(ctx, target, articleNumber)
	if err != nil {
		if p.logger != nil {
			p.logger.Warn("law_overview_selective_get_failed",
				slog.String("law_id", target.LawID),
				slog.String("article", articleNumber),
				slog.Any("error", err))
		}

		return fallback
	}

	if len(selected) == 0 {
		return fallback
	}

	return selected[0]
}
