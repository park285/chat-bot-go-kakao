package lawbot

import (
	"cmp"
	"slices"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/beopmang"
)

func (p *Provider) filterAndCap(results []beopmang.SearchResult) []beopmang.SearchResult {
	filtered := make([]beopmang.SearchResult, 0, min(len(results), maxContextLaws))
	seen := make(map[string]struct{}, len(results))

	for _, result := range results {
		if strings.TrimSpace(result.LawID) == "" {
			continue
		}

		if _, exists := seen[result.LawID]; exists {
			continue
		}

		seen[result.LawID] = struct{}{}
		filtered = append(filtered, result)

		if len(filtered) == maxContextLaws {
			break
		}
	}

	return filtered
}

func lawFamilyKey(name string) string {
	for _, suffix := range []string{" 시행규칙", " 시행령"} {
		if base, ok := strings.CutSuffix(name, suffix); ok {
			return base
		}
	}

	return name
}

func lawTypePriority(t string) int {
	switch t {
	case "법률":
		return 0
	case "":
		return 1
	case "대통령령":
		return 2
	default:
		return 3
	}
}

func deduplicateByLawFamily(results []beopmang.SearchResult) []beopmang.SearchResult {
	type entry struct {
		idx    int
		result beopmang.SearchResult
	}

	best := make(map[string]entry, len(results))

	for i, result := range results {
		key := lawFamilyKey(result.LawName)
		existing, ok := best[key]

		if !ok {
			best[key] = entry{idx: i, result: result}

			continue
		}

		if lawTypePriority(result.LawType) < lawTypePriority(existing.result.LawType) {
			best[key] = entry{idx: existing.idx, result: result}
		}
	}

	sorted := make([]entry, 0, len(best))
	for _, entryValue := range best {
		sorted = append(sorted, entryValue)
	}

	slices.SortFunc(sorted, func(left, right entry) int {
		return cmp.Compare(left.idx, right.idx)
	})

	deduped := make([]beopmang.SearchResult, 0, len(sorted))
	for _, entryValue := range sorted {
		deduped = append(deduped, entryValue.result)
	}

	return deduped
}
