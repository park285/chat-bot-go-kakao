package stock

import (
	"regexp"
	"slices"
	"strings"
	"unicode"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/tossinvest"
)

type stockSearchQuery struct {
	name    string
	terms   []string
	filters []string
}

var stockFilterGroupPattern = regexp.MustCompile(`[(\[]([^()\[\]]+)[)\]]`)

// 공식명의 별도 단어와 괄호로 명시된 구분만 읽고, 심볼이나 회사명 접미사는 분류하지 않습니다.
func explicitStockNameFilters(name, symbol string) []string {
	if normalizeStockName(name) == normalizeStockName(symbol) {
		return nil
	}

	words := strings.FieldsFunc(strings.Map(normalizeStockRune, name), func(r rune) bool {
		return unicode.IsSpace(r) || strings.ContainsRune("()[]", r)
	})

	var filters []string

	for _, word := range words {
		if filter := stockFilter(word); filter != "" {
			filters = append(filters, filter)
		}
	}

	return filters
}

func bracketedStockFilters(query string) stockSearchQuery {
	var result stockSearchQuery

	name := stockFilterGroupPattern.ReplaceAllStringFunc(strings.Map(normalizeStockRune, query), func(group string) string {
		if filter := stockFilter(strings.TrimSpace(group[1 : len(group)-1])); filter != "" {
			result.filters = append(result.filters, filter)

			return ""
		}

		return group
	})

	result.name = stockSearchKey(name)

	return result
}

// 상품 구분은 이름에서 삭제하는 장식이 아니라 공급자 메타데이터에 적용할 검색 조건입니다.
func parseStockSearch(query string) stockSearchQuery {
	words := strings.FieldsFunc(strings.Map(normalizeStockRune, query), func(r rune) bool { return unicode.IsSpace(r) || strings.ContainsRune("()[]", r) })

	var result stockSearchQuery

	for _, word := range words {
		if filter := stockFilter(word); filter != "" {
			result.filters = append(result.filters, filter)
			continue
		}

		result.terms = append(result.terms, stockSearchKey(word))
	}

	// ETN처럼 상품 구분어 자체가 심볼인 경우에도 거래소를 덧붙여 조회할 수 있습니다.
	if len(result.terms) == 0 {
		for index, word := range words {
			if !slices.ContainsFunc(catalogMarkets, func(market tossinvest.Market) bool {
				return strings.EqualFold(string(market), result.filters[index])
			}) {
				result.terms = []string{stockSearchKey(word)}
				result.filters = slices.Delete(result.filters, index, index+1)

				break
			}
		}
	}

	if len(result.terms) > 0 {
		last := result.terms[len(result.terms)-1]

		for _, suffix := range []string{"우선주", "보통주", "adr", "etf", "etn", "reit"} {
			if base, ok := strings.CutSuffix(last, suffix); ok && base != "" {
				result.terms[len(result.terms)-1] = base
				result.filters = append(result.filters, stockFilter(suffix))

				break
			}
		}
	}

	result.name = strings.Join(result.terms, "")

	return result
}

type stockTypeFilter struct {
	types      []tossinvest.SecurityType
	nameLabels []string
	usOnly     bool
}

var stockTypeFilters = map[string]stockTypeFilter{
	"adr":   {types: []tossinvest.SecurityType{tossinvest.SecurityTypeDepositaryReceipt}, nameLabels: []string{"adr"}, usOnly: true},
	"dr":    {types: []tossinvest.SecurityType{tossinvest.SecurityTypeDepositaryReceipt}, nameLabels: []string{"adr", "dr"}},
	"etf":   {types: []tossinvest.SecurityType{tossinvest.SecurityTypeETF, tossinvest.SecurityTypeForeignETF}, nameLabels: []string{"etf"}},
	"etn":   {types: []tossinvest.SecurityType{tossinvest.SecurityTypeETN}, nameLabels: []string{"etn"}},
	"reit":  {types: []tossinvest.SecurityType{tossinvest.SecurityTypeREIT}, nameLabels: []string{"reit"}},
	"인프라펀드": {types: []tossinvest.SecurityType{tossinvest.SecurityTypeInfrastructureFund}, nameLabels: []string{"인프라펀드"}},
	"워런트":   {types: []tossinvest.SecurityType{tossinvest.SecurityTypeStockWarrants}, nameLabels: []string{"워런트"}},
	"외국주식":  {types: []tossinvest.SecurityType{tossinvest.SecurityTypeForeignStock}},
}

func stockFilter(word string) string {
	switch word {
	case "예탁증서":
		word = "dr"
	case "리츠":
		word = "reit"
	case "신주인수권":
		word = "워런트"
	case "코스피":
		word = "kospi"
	case "코스닥":
		word = "kosdaq"
	case "나스닥":
		word = "nasdaq"
	}

	if _, ok := stockTypeFilters[word]; ok {
		return word
	}

	switch word {
	case "주식", "보통주", "우선주", "kospi", "kosdaq", "nasdaq", "nyse", "amex", "kr_etc", "us_etc":
		return word
	default:
		return ""
	}
}

func (s catalogStock) matchesFilters(filters []string) bool {
	return !slices.ContainsFunc(filters, func(filter string) bool { return !s.matchesFilter(filter) })
}

func (s catalogStock) matchesFilter(filter string) bool {
	if rule, ok := stockTypeFilters[filter]; ok {
		matches := slices.Contains(rule.types, s.securityType) || slices.ContainsFunc(rule.nameLabels, func(label string) bool {
			return slices.Contains(s.nameFilters, label)
		})

		return matches && (!rule.usOnly || isUSStockMarket(s.resolution.Market))
	}

	switch filter {
	case "주식":
		return s.isEquityShare()
	case "보통주", "우선주":
		return s.matchesShareClass(filter)
	default:
		return strings.EqualFold(string(s.resolution.Market), filter)
	}
}

func (s catalogStock) matchesShareClass(filter string) bool {
	if !s.isEquityShare() {
		return false
	}

	// 미국 장외 우선주도 일반 STOCK/commonShare=true로 내려올 수 있어 공식명의 명시적 구분을 먼저 봅니다.
	preferred, common := slices.Contains(s.nameFilters, "우선주"), slices.Contains(s.nameFilters, "보통주")
	if preferred || common {
		return preferred != common && preferred == (filter == "우선주")
	}

	return s.commonShare != nil && *s.commonShare == (filter == "보통주")
}

func (s catalogStock) isEquityShare() bool {
	if s.matchesFilter("etf") || s.matchesFilter("etn") || s.matchesFilter("워런트") {
		return false
	}

	switch s.securityType {
	case tossinvest.SecurityTypeStock, tossinvest.SecurityTypeForeignStock, tossinvest.SecurityTypeDepositaryReceipt, tossinvest.SecurityTypeREIT, tossinvest.SecurityTypeInfrastructureFund:
		return true
	case tossinvest.SecurityTypeETF, tossinvest.SecurityTypeForeignETF, tossinvest.SecurityTypeETN, tossinvest.SecurityTypeStockWarrants:
		return false
	default:
		return false
	}
}

func isUSStockMarket(market tossinvest.Market) bool {
	switch market {
	case tossinvest.MarketNYSE, tossinvest.MarketNASDAQ, tossinvest.MarketAMEX, tossinvest.MarketUSETC:
		return true
	case tossinvest.MarketKOSPI, tossinvest.MarketKOSDAQ, tossinvest.MarketKRETC:
		return false
	default:
		return false
	}
}
