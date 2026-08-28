package lawbot

import (
	"context"
	"fmt"
	"log/slog"
	"strings"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/beopmang"
)

const maxGrepWordRetries = 8

func (p *Provider) fetchArticleByNumber(
	ctx context.Context,
	target *beopmang.SearchResult,
	articleNumber string,
) ([]beopmang.Article, error) {
	articles, err := p.law.GetLaw(ctx, beopmang.GetLawOptions{
		LawID:   target.LawID,
		Name:    target.LawName,
		Article: articleNumber,
		Depth:   0,
	})
	if err != nil {
		return nil, fmt.Errorf("get law articles: %w", err)
	}

	if len(articles) > p.maxArticles {
		articles = articles[:p.maxArticles]
	}

	return articles, nil
}

func (p *Provider) fetchGrepArticles(
	ctx context.Context,
	searchQuery string,
	target *beopmang.SearchResult,
) ([]beopmang.Article, error) {
	grep := strings.TrimSpace(p.extractKeywords(searchQuery, target.LawName))
	if grep == "" {
		grep = strings.TrimSpace(searchQuery)
	}

	articles, err := p.fetchArticlesByGrepPhrase(ctx, target, grep)
	if err != nil {
		return nil, fmt.Errorf("fetch grep articles: %w", err)
	}

	if len(articles) == 0 {
		articles, err = p.retryGrepArticlesByWord(ctx, target, grep)
		if err != nil {
			return nil, fmt.Errorf("retry grep articles by word: %w", err)
		}
	}

	if len(articles) > p.maxArticles {
		articles = articles[:p.maxArticles]
	}

	return articles, nil
}

func (p *Provider) fetchArticlesByGrepPhrase(
	ctx context.Context,
	target *beopmang.SearchResult,
	grep string,
) ([]beopmang.Article, error) {
	articles, err := p.law.GetLaw(ctx, beopmang.GetLawOptions{
		LawID: target.LawID,
		Name:  target.LawName,
		Grep:  grep,
		Depth: 1,
	})
	if err != nil {
		return nil, fmt.Errorf("get law articles: %w", err)
	}

	if len(articles) == 0 {
		return nil, nil
	}

	return p.resolveGrepArticles(ctx, target, articles), nil
}

func (p *Provider) resolveGrepArticles(
	ctx context.Context,
	target *beopmang.SearchResult,
	grepResults []beopmang.Article,
) []beopmang.Article {
	resolved := make([]beopmang.Article, 0, min(len(grepResults), p.maxArticles))
	seen := make(map[string]struct{}, len(grepResults))

	for idx := range grepResults {
		if len(resolved) >= p.maxArticles {
			break
		}

		if appendRemainingGrepArticles(ctx, &resolved, grepResults[idx:]) {
			break
		}

		resolvedArticle, ok := p.resolveSingleGrepArticle(ctx, target, &grepResults[idx], seen)
		if !ok {
			continue
		}

		resolved = append(resolved, resolvedArticle)
	}

	return resolved
}

func (p *Provider) retryGrepArticlesByWord(
	ctx context.Context,
	target *beopmang.SearchResult,
	grepPhrase string,
) ([]beopmang.Article, error) {
	words := strings.Fields(grepPhrase)
	if len(words) <= 1 {
		return nil, nil
	}

	words = words[:min(len(words), maxGrepWordRetries)]

	for _, word := range words {
		if ctx.Err() != nil {
			return nil, fmt.Errorf("grep retry canceled: %w", ctx.Err())
		}

		articles, err := p.fetchArticlesByGrepPhrase(ctx, target, word)
		if err != nil {
			if isContextError(err) {
				return nil, fmt.Errorf("fetch grep articles by word: %w", err)
			}

			if p.logger != nil {
				p.logger.Warn("law_grep_retry_failed",
					slog.String("law_id", target.LawID),
					slog.String("law_name", target.LawName),
					slog.Int("word_length", utf8.RuneCountInString(strings.TrimSpace(word))),
					slog.Any("error", err))
			}

			continue
		}

		if len(articles) > 0 {
			return articles, nil
		}
	}

	return nil, nil
}

func (p *Provider) fetchOverviewArticles(
	ctx context.Context,
	searchQuery string,
	target *beopmang.SearchResult,
) ([]beopmang.Article, error) {
	overview, overviewErr := p.law.Overview(ctx, beopmang.OverviewOptions{
		LawID: target.LawID,
		Name:  target.LawName,
		Query: searchQuery,
	})
	if overviewErr != nil {
		return nil, fmt.Errorf("overview law: %w", overviewErr)
	}

	if overview == nil || len(overview.TopArticles) == 0 {
		return nil, nil
	}

	limit := min(len(overview.TopArticles), min(maxSelectiveOverviewArticles, p.maxArticles))
	articles := make([]beopmang.Article, 0, limit)

	for idx := range limit {
		if ctx.Err() != nil {
			break
		}

		articles = append(articles, p.selectOverviewArticle(ctx, target, overview, overview.TopArticles[idx]))
	}

	if ctxErr := ctx.Err(); ctxErr != nil && len(articles) == 0 {
		return nil, fmt.Errorf("overview selection canceled: %w", ctxErr)
	}

	return articles, nil
}
