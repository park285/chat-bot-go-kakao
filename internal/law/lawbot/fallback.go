package lawbot

import (
	"context"
	"errors"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/beopmang"
)

func (p *Provider) extractArticleNumber(query string) string {
	return extractArticleNumberFromText(query)
}

func (p *Provider) extractKeywords(query, lawName string) string {
	keyWords := strings.TrimSpace(strings.ReplaceAll(query, lawName, ""))
	if keyWords == "" {
		return query
	}

	return keyWords
}

func (p *Provider) logStatuteFetchFailure(msg string, target *beopmang.SearchResult, err error) {
	if p.logger == nil {
		return
	}

	p.logger.Warn(msg,
		slog.String("law_id", target.LawID),
		slog.String("law_name", target.LawName),
		slog.Any("error", err))
}

func extractArticleNumberFromText(text string) string {
	matches := articleNumberPattern.FindStringSubmatch(text)
	if len(matches) < 2 {
		return ""
	}

	return matches[1]
}

func firstNonEmpty(values ...string) string {
	for _, value := range values {
		if strings.TrimSpace(value) != "" {
			return value
		}
	}

	return ""
}

func firstNonNilError(errs ...error) error {
	for _, err := range errs {
		if err != nil {
			return err
		}
	}

	return nil
}

func isContextError(err error) bool {
	return errors.Is(err, context.Canceled) || errors.Is(err, context.DeadlineExceeded)
}
