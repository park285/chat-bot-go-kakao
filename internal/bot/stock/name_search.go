package stock

import (
	"regexp"
	"slices"
	"strings"
	"time"
	"unicode"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/tossinvest"
)

type stockSearchAliases struct {
	byName        map[string][]Resolution
	bySymbol      map[string]Resolution
	namesBySymbol map[string][]string
}

func newStockSearchAliases(aliases map[string][]Resolution) stockSearchAliases {
	result := stockSearchAliases{byName: make(map[string][]Resolution), bySymbol: make(map[string]Resolution), namesBySymbol: make(map[string][]string)}

	for name, candidates := range aliases {
		key := stockSearchKey(name)

		for _, candidate := range candidates {
			result.byName[key] = append(result.byName[key], candidate)
			result.bySymbol[normalizeStockName(candidate.Symbol)] = candidate
			result.namesBySymbol[candidate.Symbol] = append(result.namesBySymbol[candidate.Symbol], key)
		}
	}

	for key, candidates := range result.byName {
		result.byName[key] = uniqueResolutions(candidates)
	}

	for key := range result.bySymbol {
		delete(result.byName, key)
	}

	return result
}

type catalogStock struct {
	resolution   Resolution
	securityType tossinvest.SecurityType
	commonShare  *bool
	nameFilters  []string
	names        []string
}

type catalogSnapshot struct {
	expiresAt       time.Time
	stocks          []catalogStock
	byName          map[string][]int
	bySymbol        map[string][]int
	bySymbolVariant map[string][]int
}

func newCatalogSnapshot() *catalogSnapshot {
	return &catalogSnapshot{byName: make(map[string][]int), bySymbol: make(map[string][]int), bySymbolVariant: make(map[string][]int)}
}

func (c *catalogSnapshot) add(item tossinvest.ListedStock, market tossinvest.Market, aliases stockSearchAliases) {
	name, symbol := strings.TrimSpace(item.Name), strings.ToUpper(strings.TrimSpace(item.Symbol))
	if name == "" || symbol == "" {
		return
	}

	names := append([]string{stockSearchKey(name)}, aliases.namesBySymbol[symbol]...)
	slices.Sort(names)

	names = slices.Compact(names)

	index := len(c.stocks)

	c.stocks = append(c.stocks, catalogStock{resolution: Resolution{Symbol: symbol, Name: name, Market: market}, securityType: item.SecurityType, commonShare: item.IsCommonShare, nameFilters: explicitStockNameFilters(name, symbol), names: names})
	c.bySymbol[normalizeStockName(symbol)] = append(c.bySymbol[normalizeStockName(symbol)], index)

	for _, key := range names {
		c.byName[key] = append(c.byName[key], index)
	}

	// 공급자가 실제로 구분 기호를 쓰는 심볼에 한해서만 다른 구분 표기를 찾습니다.
	if strings.ContainsAny(symbol, ".-") {
		key := symbolVariantKey(symbol)

		c.bySymbolVariant[key] = append(c.bySymbolVariant[key], index)
	}
}

func (c *catalogSnapshot) search(query string, aliases stockSearchAliases) []Resolution {
	if exact := c.selectStocks(c.bySymbol[normalizeStockName(query)], nil); len(exact) > 0 {
		return exact
	}

	if candidates := aliases.byName[stockSearchKey(query)]; len(candidates) > 0 {
		return candidates
	}

	if exact := c.selectStocks(c.byName[stockSearchKey(query)], nil); len(exact) > 0 {
		return exact
	}

	// 공식명 내부의 우선주·코스닥 등 투자 대상 표현을 추가 검색 조건과 혼동하지 않습니다.
	grouped := bracketedStockFilters(query)
	if len(grouped.filters) > 0 {
		if exact := c.exactQualifiedStocks(grouped); len(exact) > 0 {
			return exact
		}
	}

	parsed := parseStockSearch(query)
	if parsed.name == "" {
		return nil
	}

	if exact := c.exactQualifiedStocks(parsed); len(exact) > 0 {
		return exact
	}

	if isSymbol(symbolVariantKey(parsed.name)) {
		if variants := c.selectStocks(c.bySymbolVariant[symbolVariantKey(parsed.name)], parsed.filters); len(variants) > 0 {
			return variants
		}
	}

	if utf8.RuneCountInString(parsed.name) < 2 && len(parsed.filters) == 0 {
		return nil
	}

	alternatives := [][]string{parsed.terms}
	for _, alias := range aliases.byName[parsed.name] {
		alternatives = append(alternatives, []string{stockSearchKey(alias.Name)})
	}

	var candidates []Resolution

	for _, stock := range c.stocks {
		if stock.matchesFilters(parsed.filters) && stock.matchesNames(alternatives) {
			candidates = append(candidates, stock.resolution)
		}
	}

	return uniqueResolutions(candidates)
}

func (c *catalogSnapshot) exactQualifiedStocks(query stockSearchQuery) []Resolution {
	candidates := c.selectStocks(c.bySymbol[query.name], query.filters)

	candidates = append(candidates, c.selectStocks(c.byName[query.name], query.filters)...)

	return uniqueResolutions(candidates)
}

func (c *catalogSnapshot) selectStocks(indices []int, filters []string) []Resolution {
	candidates := make([]Resolution, 0, len(indices))
	for _, index := range indices {
		stock := c.stocks[index]
		if stock.matchesFilters(filters) {
			candidates = append(candidates, stock.resolution)
		}
	}

	return uniqueResolutions(candidates)
}

func (s catalogStock) matchesNames(alternatives [][]string) bool {
	for _, terms := range alternatives {
		for _, name := range s.names {
			if len(terms) > 0 && !slices.ContainsFunc(terms, func(term string) bool { return !matchesStockTerm(name, term) }) {
				return true
			}
		}
	}

	return false
}

// 괄호 내용과 부호는 종목 구분에 쓰이므로 보존하고, 묶음 괄호만 제거합니다.
var leverageNamePattern = regexp.MustCompile(`[+-]?\d+(?:\.\d+)?[x배]`)

func stockSearchKey(name string) string {
	key := strings.Map(func(r rune) rune {
		r = normalizeStockRune(r)
		if unicode.IsSpace(r) || strings.ContainsRune("()[]", r) {
			return -1
		}

		return r
	}, name)

	return leverageNamePattern.ReplaceAllStringFunc(key, func(value string) string {
		return strings.TrimPrefix(strings.TrimSuffix(strings.TrimSuffix(value, "배"), "x"), "+") + "x"
	})
}

func matchesStockTerm(name, term string) bool {
	termFactors := leverageNamePattern.FindAllStringIndex(term, -1)
	if len(termFactors) == 0 {
		return strings.Contains(name, term)
	}

	nameFactors := leverageNamePattern.FindAllStringIndex(name, -1)
	for offset := 0; offset < len(name); {
		index := strings.Index(name[offset:], term)
		if index < 0 {
			return false
		}

		start := offset + index

		if !slices.ContainsFunc(termFactors, func(factor []int) bool {
			return !slices.ContainsFunc(nameFactors, func(candidate []int) bool {
				return candidate[0] == start+factor[0] && candidate[1] == start+factor[1]
			})
		}) {
			return true
		}

		offset = start + 1
	}

	return false
}

func normalizeStockRune(r rune) rune {
	// 전각 ASCII와 수학용 마이너스를 같은 표기로 읽되 부호 자체는 보존합니다.
	if r >= '！' && r <= '～' {
		r -= '！' - '!'
	}

	if r == '−' {
		r = '-'
	}

	return unicode.ToLower(r)
}

func symbolVariantKey(symbol string) string {
	return strings.Map(func(r rune) rune {
		r = normalizeStockRune(r)
		if unicode.IsSpace(r) || r == '.' || r == '-' || r == '/' {
			return -1
		}

		return r
	}, symbol)
}

func uniqueResolutions(candidates []Resolution) []Resolution {
	candidates = slices.Clone(candidates)
	sortResolutions(candidates)

	return slices.CompactFunc(candidates, func(left, right Resolution) bool { return left.Symbol == right.Symbol && left.Market == right.Market })
}

// 여러 단어의 회사명에는 이름 길이 제한을 적용하고 낱글자로 띄운 심볼도 허용합니다.
func isDirectSymbolQuery(query string) bool {
	if !isSymbol(normalizeStockName(query)) {
		return false
	}

	words := strings.Fields(query)
	if len(words) <= 1 {
		return true
	}

	for _, word := range words {
		if utf8.RuneCountInString(word) != 1 {
			return false
		}
	}

	return true
}
