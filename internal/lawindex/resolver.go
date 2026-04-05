package lawindex

import (
	"sort"
	"strings"
	"unicode"
	"unicode/utf8"
)

// Resolver는 쿼리를 로컬 인덱스로 법령 문서명 목록에 매핑한다.
type Resolver struct {
	index *Index
}

// NewResolver는 로드된 인덱스로 Resolver를 생성한다.
// 로드 시 spaced alias의 정규화된 형태를 추가 등록하여
// trimPostposition 후에도 sliding window 매칭이 가능하게 한다.
func NewResolver(index *Index) *Resolver {
	if index == nil {
		return &Resolver{}
	}

	expandNormalizedAliases(index)

	return &Resolver{index: index}
}

// expandNormalizedAliases는 공백 포함 alias를 normalizeLookupWords로 정규화한
// 형태도 인덱스에 등록한다. 쿼리 정규화와 alias 키가 동일한 변환을 거쳐
// sliding window에서 매칭되도록 보장한다.
func expandNormalizedAliases(index *Index) {
	extras := make(map[string][]string)

	for alias, slugs := range index.Aliases {
		if !strings.Contains(alias, " ") {
			continue
		}

		normalized := strings.Join(normalizeLookupWords(strings.Fields(alias)), " ")
		if normalized == "" || normalized == alias {
			continue
		}

		extras[normalized] = append(extras[normalized], slugs...)
	}

	for key, slugs := range extras {
		index.Aliases[key] = append(index.Aliases[key], slugs...)
	}
}

// Resolve는 쿼리를 분석하여 매칭되는 법령 문서명 목록을 반환한다.
// 매칭이 없으면 nil을 반환한다.
//
//nolint:gocognit // 별칭 우선 후 신호 fallback 순서를 그대로 유지하는 것이 가장 명확하다.
func (r *Resolver) Resolve(query string) []string {
	if r == nil || r.index == nil {
		return nil
	}

	normalized := normalizeQuery(query)
	if normalized == "" {
		return nil
	}

	words := normalizeLookupWords(strings.Fields(normalized))
	normalizedWords := strings.Join(words, " ")

	for window := len(words); window >= 1; window-- {
		for start := 0; start+window <= len(words); start++ {
			candidate := strings.Join(words[start:start+window], " ")

			slugs, ok := r.index.Aliases[candidate]
			if !ok {
				continue
			}

			resolved := r.resolveSlugs(slugs)
			if len(resolved) > 0 {
				return resolved
			}

			if candidate == normalizedWords {
				return nil
			}
		}
	}

	signalSlugs, signalWords := r.collectSignalSlugs(words)
	prefixResolved := r.resolveAliasPrefixes(words, signalWords)
	signalResolved := r.resolveSlugs(signalSlugs)

	return mergeResolvedNames(prefixResolved, signalResolved)
}

func (r *Resolver) resolveSlugs(slugs []string) []string {
	if len(slugs) == 0 {
		return nil
	}

	result := make([]string, 0, minInt(len(slugs), 3))
	seen := make(map[string]struct{}, len(slugs))

	for _, slug := range slugs {
		info, ok := r.index.Master[slug]
		if !ok || info.Name == "" {
			continue
		}

		if _, exists := seen[info.Name]; exists {
			continue
		}

		seen[info.Name] = struct{}{}

		result = append(result, info.Name)
		if len(result) == 3 {
			break
		}
	}

	if len(result) == 0 {
		return nil
	}

	return result
}

func normalizeQuery(query string) string {
	return strings.Join(strings.Fields(strings.TrimSpace(query)), " ")
}

func normalizeLookupWords(words []string) []string {
	if len(words) == 0 {
		return nil
	}

	normalized := make([]string, 0, len(words))
	for _, word := range words {
		trimmed := trimPostposition(trimLookupPunctuation(word))
		if trimmed == "" {
			continue
		}

		normalized = append(normalized, trimmed)
	}

	return normalized
}

var postpositionSuffixes = []string{"으로", "에게", "에서", "한테", "께서", "과", "와", "은", "는", "이", "가", "을", "를", "의", "도", "만", "에"}

func trimPostposition(word string) string {
	trimmed := word

	for {
		next, changed := trimSinglePostposition(trimmed)
		if !changed {
			return trimmed
		}

		trimmed = next
	}
}

func trimSinglePostposition(word string) (string, bool) {
	for _, suffix := range postpositionSuffixes {
		if !strings.HasSuffix(word, suffix) {
			continue
		}

		trimmed := strings.TrimSuffix(word, suffix)
		if utf8.RuneCountInString(trimmed) < 2 {
			continue
		}

		return trimmed, true
	}

	return word, false
}

func trimLookupPunctuation(word string) string {
	return strings.TrimFunc(word, func(r rune) bool {
		return unicode.IsPunct(r) || unicode.IsSymbol(r)
	})
}

type aliasMatch struct {
	alias string
	slugs []string
}

//nolint:gocritic // Returning both values keeps the caller logic straightforward.
func (r *Resolver) collectSignalSlugs(words []string) ([]string, map[string]struct{}) {
	var signalSlugs []string

	signalWords := make(map[string]struct{}, len(words))

	for _, word := range words {
		slugs, ok := r.index.Signals[word]
		if !ok {
			continue
		}

		signalWords[word] = struct{}{}

		signalSlugs = append(signalSlugs, slugs...)
	}

	return signalSlugs, signalWords
}

//nolint:gocognit // 자연어 질의를 짧은 대표 법령명으로 좁히는 우선순위를 그대로 유지한다.
func (r *Resolver) resolveAliasPrefixes(words []string, skipWords map[string]struct{}) []string {
	bestMatches := make([]aliasMatch, 0, len(words))

	for _, word := range words {
		if utf8.RuneCountInString(word) < 2 {
			continue
		}

		if _, skip := skipWords[word]; skip {
			continue
		}

		var best *aliasMatch

		for alias, slugs := range r.index.Aliases {
			if !strings.HasPrefix(alias, word) || alias == word {
				continue
			}

			match := aliasMatch{alias: alias, slugs: slugs}
			if best == nil || compareAliasMatch(match, *best) < 0 {
				best = &match
			}
		}

		if best != nil {
			bestMatches = append(bestMatches, *best)
		}
	}

	sort.Slice(bestMatches, func(i, j int) bool {
		return compareAliasMatch(bestMatches[i], bestMatches[j]) < 0
	})

	var slugs []string

	for _, match := range bestMatches {
		slugs = append(slugs, match.slugs...)
	}

	return r.resolveSlugs(slugs)
}

func compareAliasMatch(left, right aliasMatch) int {
	leftLen := utf8.RuneCountInString(left.alias)
	rightLen := utf8.RuneCountInString(right.alias)

	if leftLen != rightLen {
		if leftLen < rightLen {
			return -1
		}

		return 1
	}

	return strings.Compare(left.alias, right.alias)
}

func mergeResolvedNames(groups ...[]string) []string {
	merged := make([]string, 0, 3)
	seen := make(map[string]struct{})

	for _, group := range groups {
		for _, name := range group {
			if _, exists := seen[name]; exists {
				continue
			}

			seen[name] = struct{}{}

			merged = append(merged, name)
			if len(merged) == 3 {
				return merged
			}
		}
	}

	if len(merged) == 0 {
		return nil
	}

	return merged
}

func minInt(a, b int) int {
	if a < b {
		return a
	}

	return b
}
