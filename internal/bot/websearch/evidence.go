package websearch

import (
	"errors"
	"fmt"
	"strings"

	sharedjson "github.com/park285/shared-go/pkg/json"
)

func (p *Pipeline) sanitizeEvidence(raw string) (Evidence, int, int, error) {
	if len(raw) > MaxEncodedResultBytes {
		return Evidence{}, 0, 0, ErrInvalidOutput
	}

	if err := p.validateProtectedOutput(raw); err != nil {
		return Evidence{}, 0, 0, ErrOutputBlocked
	}

	result, err := decodeResearchResult(raw)
	if err != nil || !validResearchShape(result) {
		return Evidence{}, 0, 0, ErrInvalidOutput
	}

	for i := range result.Queries {
		result.Queries[i] = sanitizeResearchSynthesisText(result.Queries[i])
		if !validText(result.Queries[i], MaxQueryRunes) {
			return Evidence{}, 0, 0, ErrInvalidOutput
		}

		if guardErr := checkResearchText(p.guard, result.Queries[i]); guardErr != nil {
			return Evidence{}, 0, 0, fmt.Errorf("check research query: %w", guardErr)
		}
	}

	safeSources := make([]SynthesisSource, 0, len(result.Sources))
	citations := make([]Citation, 0, len(result.Sources))
	rejected := 0

	for i := range result.Sources {
		source, citation, sourceErr := sanitizeSourceWithCitation(p.guard, result.Sources[i])
		if errors.Is(sourceErr, ErrGuardUnavailable) {
			return Evidence{}, 0, rejected, fmt.Errorf("sanitize research source %d: %w", i, sourceErr)
		}

		if sourceErr != nil {
			rejected++
			continue
		}

		safeSources = append(safeSources, source)
		citations = append(citations, citation)
	}

	if len(safeSources) == 0 {
		return Evidence{}, 0, rejected, ErrNoSafeSources
	}

	encoded, err := sharedjson.Marshal(SynthesisResearchResult{
		SchemaVersion: result.SchemaVersion,
		Queries:       append([]string(nil), result.Queries...),
		Sources:       safeSources,
	})
	if err != nil || len(encoded) > MaxEncodedResultBytes {
		return Evidence{}, 0, rejected, ErrInvalidOutput
	}

	if err := checkResearchText(p.guard, string(encoded)); err != nil {
		return Evidence{}, 0, rejected, fmt.Errorf("check aggregate research result: %w", err)
	}

	return Evidence{
		Message:   synthesisMessage(string(encoded)),
		Citations: citations,
	}, len(safeSources), rejected, nil
}

func sanitizeSourceWithCitation(guard Guard, source ResearchSource) (SynthesisSource, Citation, error) {
	source.Title = sanitizeResearchSynthesisText(source.Title)
	source.URL = strings.TrimSpace(source.URL)
	source.Excerpt = sanitizeResearchSynthesisText(source.Excerpt)

	if !validText(source.Title, MaxTitleRunes) || !validText(source.URL, MaxURLRunes) || !validText(source.Excerpt, MaxExcerptRunes) {
		return SynthesisSource{}, Citation{}, ErrUnsafeResult
	}

	if !validResearchURLInput(source.URL) {
		return SynthesisSource{}, Citation{}, ErrUnsafeResult
	}

	for _, value := range []string{source.Title, source.URL, source.Excerpt} {
		if err := checkResearchText(guard, value); err != nil {
			return SynthesisSource{}, Citation{}, fmt.Errorf("check research source field: %w", err)
		}
	}

	return SynthesisSource{Title: source.Title, Excerpt: source.Excerpt}, Citation{Title: source.Title, URL: source.URL}, nil
}
