package memory

import (
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

type preparedCandidate struct {
	index    int
	title    string
	summary  string
	body     string
	document string
}

type normalizedCapturedCandidate struct {
	title   string
	summary string
	body    string
	ok      bool
}

func (s *Service) prepareCandidates(candidates []gemini.MemoryCandidate) []preparedCandidate {
	prepared := make([]preparedCandidate, 0, len(candidates))
	for i := range candidates {
		normalized := normalizeCapturedCandidate(&candidates[i])
		if !normalized.ok {
			continue
		}

		document := strings.TrimSpace(strings.Join([]string{normalized.title, normalized.summary, normalized.body}, "\n"))
		if s.blockedCapturedCandidate(document, normalized.title) {
			continue
		}

		prepared = append(prepared, preparedCandidate{
			index:    i,
			title:    normalized.title,
			summary:  normalized.summary,
			body:     normalized.body,
			document: document,
		})
	}

	return prepared
}

func normalizeCapturedCandidate(candidate *gemini.MemoryCandidate) normalizedCapturedCandidate {
	if candidate == nil {
		return normalizedCapturedCandidate{}
	}

	title := strings.TrimSpace(candidate.Title)
	summary := strings.TrimSpace(candidate.Summary)

	body := strings.TrimSpace(candidate.Body)
	if title == "" || summary == "" || body == "" {
		return normalizedCapturedCandidate{}
	}

	return normalizedCapturedCandidate{title: title, summary: summary, body: body, ok: true}
}

func (s *Service) blockedCapturedCandidate(document, title string) bool {
	if s.validator == nil {
		return false
	}

	if err := s.validator.EnsureSafe(document); err != nil {
		if s.logger != nil {
			s.logger.Warn("memory_candidate_blocked", slog.String("title", title), slog.Any("error", err))
		}

		return true
	}

	return false
}
