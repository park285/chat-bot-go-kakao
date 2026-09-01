package stock

import (
	"bytes"
	"fmt"
	"maps"
	"regexp"
	"slices"
	"strings"
	"testing"
	"unicode"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/tossinvest"
)

const (
	stockAliasMinimumRules       = 650
	stockAliasMinimumAliases     = 1250
	previousStockAliasRuleCount  = 355
	previousStockAliasAliasCount = 696
)

var (
	koreanStockSymbolPattern = regexp.MustCompile(`^[0-9A-Z]{6}$`)
	usStockSymbolPattern     = regexp.MustCompile(`^[A-Z][A-Z0-9]{0,7}(?:[.-][A-Z])?$`)

	reviewedOneRuneAliasOwners = map[string]string{
		"흠": "011200",
		"슴": "041510",
		"숲": "067160",
		"줌": "ZM",
		"델": "DELL",
	}

	reviewedAmbiguousAliasOwners = map[string][]string{
		normalizeStockName("구글"):           {"GOOG", "GOOGL"},
		normalizeStockName("알파벳"):          {"GOOG", "GOOGL"},
		normalizeStockName("국내금현물ETF"):     {"0072R0", "411060"},
		normalizeStockName("미국S&P500"):     {"360200", "360750", "379780", "379800"},
		normalizeStockName("미국S&P500 ETF"): {"IVV", "SPY", "VOO"},
		normalizeStockName("미국나스닥100"):     {"133690", "367380", "368590", "379810"},
		normalizeStockName("미국나스닥100 ETF"): {"QQQ", "QQQM"},
		normalizeStockName("미국반도체ETF"):     {"SMH", "SOXX"},
		normalizeStockName("미국배당다우존스"):     {"402970", "446720", "458730", "489250"},
		normalizeStockName("미국에스앤피500"):    {"360200", "360750", "379780", "379800"},
		normalizeStockName("코스닥150ETF"):    {"229200", "232080"},
		normalizeStockName("하이닉스2배"):       {"0193T0", "0195S0"},
		normalizeStockName("한국형SCHD"):      {"402970", "446720", "458730", "489250"},
	}

	reviewedNameSymbolCollisions = map[string]stockNameSymbolCollision{
		normalizeStockName("GS"): {nameOwner: "078930", symbolOwner: "GS"},
	}

	requiredAliasOwners = map[string][]string{
		normalizeStockName("SK 하닉"):  {"000660"},
		normalizeStockName("대한통운"):   {"000120"},
		normalizeStockName("펄업"):     {"263750"},
		normalizeStockName("이라"):     {"293490"},
		normalizeStockName("LIG넥스원"): {"079550"},
		normalizeStockName("아프리카TV"): {"067160"},
		normalizeStockName("구글"):     {"GOOG", "GOOGL"},
		normalizeStockName("코루"):     {"KORU"},
		normalizeStockName("다이아"):    {"DIA"},
		normalizeStockName("티슬라"):    {"TSLL"},
	}

	requiredCompanyNames = map[string]string{
		"067160": "SOOP",
		"079550": "LIG디펜스앤에어로스페이스",
		"166090": "하나머티리얼즈",
	}
)

type stockNameSymbolCollision struct {
	nameOwner   string
	symbolOwner string
}

type stockAliasRulepackOrder struct {
	marketRank int
	symbol     string
}

type stockAliasAudit struct {
	t                  *testing.T
	marketRanks        map[tossinvest.Market]int
	symbolOwners       map[string]string
	nameOwners         map[string]string
	namesBySymbol      map[string]string
	aliasOwners        map[string]map[string]struct{}
	aliasDisplays      map[string]string
	seenOneRuneAliases map[string]string
	totalRules         int
	totalAliases       int
}

func TestStockAliasRulepack(t *testing.T) {
	t.Parallel()

	audit := newStockAliasAudit(t)
	audit.auditRulepack()

	audit.requireGrowth()
	audit.requireCollisionPolicy()
	audit.requireAnchors()
}

func TestValidateStockAliasRuleRejectsOversizedResolvableFields(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name string
		rule stockAliasRule
		want string
	}{
		{
			name: "symbol",
			rule: stockAliasRule{
				Symbol:  strings.Repeat("A", maximumStockSymbolBytes+1),
				Name:    "종목",
				Market:  tossinvest.MarketNASDAQ,
				Aliases: []string{"별칭"},
			},
			want: "exceeds 32 bytes",
		},
		{
			name: "alias",
			rule: stockAliasRule{
				Symbol:  "TEST",
				Name:    "종목",
				Market:  tossinvest.MarketNASDAQ,
				Aliases: []string{strings.Repeat("가", maximumStockNameRunes+1)},
			},
			want: "alias 0 exceeds 80 runes",
		},
	}
	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			_, err := validateStockAliasRule(test.rule)
			if err == nil || !strings.Contains(err.Error(), test.want) {
				t.Fatalf("validateStockAliasRule() error = %v, want substring %q", err, test.want)
			}
		})
	}
}

func newStockAliasAudit(t *testing.T) *stockAliasAudit {
	t.Helper()

	return &stockAliasAudit{
		t: t,
		marketRanks: map[tossinvest.Market]int{
			tossinvest.MarketKOSPI:  0,
			tossinvest.MarketKOSDAQ: 1,
			tossinvest.MarketNASDAQ: 2,
			tossinvest.MarketNYSE:   3,
			tossinvest.MarketAMEX:   4,
		},
		symbolOwners:       make(map[string]string),
		nameOwners:         make(map[string]string),
		namesBySymbol:      make(map[string]string),
		aliasOwners:        make(map[string]map[string]struct{}),
		aliasDisplays:      make(map[string]string),
		seenOneRuneAliases: make(map[string]string),
	}
}

func (a *stockAliasAudit) auditRulepack() {
	a.requireValidSource(stockAliasRulepackJSON)

	pack, err := decodeStockAliasRulepack(stockAliasRulepackJSON)
	if err != nil {
		a.t.Fatal(err)
	}

	if len(pack.Rules) < stockAliasMinimumRules {
		a.t.Errorf("rule count = %d, want at least %d", len(pack.Rules), stockAliasMinimumRules)
	}

	a.totalRules += len(pack.Rules)

	order := stockAliasRulepackOrder{marketRank: -1}
	aliasCount := 0

	for ruleIndex, rule := range pack.Rules {
		aliasCount += a.auditRule(ruleIndex, rule, &order)
	}

	if aliasCount < stockAliasMinimumAliases {
		a.t.Errorf("alias count = %d, want at least %d", aliasCount, stockAliasMinimumAliases)
	}

	a.totalAliases += aliasCount
}

func (a *stockAliasAudit) requireValidSource(data []byte) {
	a.t.Helper()

	if !utf8.Valid(data) {
		a.t.Fatal("stock alias rulepack is not valid UTF-8")
	}

	if bytes.ContainsRune(data, unicode.ReplacementChar) {
		a.t.Fatal("stock alias rulepack contains a replacement character")
	}
}

func (a *stockAliasAudit) auditRule(
	ruleIndex int,
	rule stockAliasRule,
	order *stockAliasRulepackOrder,
) int {
	if !a.auditRuleOrder(ruleIndex, rule, order) {
		return 0
	}

	requireStockAliasText(
		a.t,
		fmt.Sprintf("rules[%d].symbol", ruleIndex),
		rule.Symbol,
		10,
	)
	requireStockAliasText(
		a.t,
		fmt.Sprintf("rules[%d].name", ruleIndex),
		rule.Name,
		120,
	)
	requireStockAliasSymbol(a.t, ruleIndex, rule)
	a.auditRuleIdentity(ruleIndex, rule)
	a.auditRuleAliases(ruleIndex, rule)

	return len(rule.Aliases)
}

func (a *stockAliasAudit) auditRuleOrder(
	ruleIndex int,
	rule stockAliasRule,
	order *stockAliasRulepackOrder,
) bool {
	rank, supportedMarket := a.marketRanks[rule.Market]
	if !supportedMarket {
		a.t.Errorf("rules[%d].market = %q: unsupported market", ruleIndex, rule.Market)

		return false
	}

	if rank < order.marketRank || (rank == order.marketRank && rule.Symbol <= order.symbol) {
		a.t.Errorf(
			"rules[%d] = %s/%s: rules must be sorted by market and symbol",
			ruleIndex,
			rule.Market,
			rule.Symbol,
		)
	}

	order.marketRank = rank
	order.symbol = rule.Symbol

	return true
}

func (a *stockAliasAudit) auditRuleIdentity(ruleIndex int, rule stockAliasRule) {
	symbolKey := normalizeStockName(rule.Symbol)

	if owner, exists := a.symbolOwners[symbolKey]; exists {
		a.t.Errorf(
			"rules[%d].symbol = %q: already owned by symbol %s",
			ruleIndex,
			rule.Symbol,
			owner,
		)
	} else {
		a.symbolOwners[symbolKey] = rule.Symbol
	}

	nameKey := normalizeStockName(rule.Name)
	if owner, exists := a.nameOwners[nameKey]; exists {
		a.t.Errorf(
			"rules[%d].name = %q: already owned by symbol %s",
			ruleIndex,
			rule.Name,
			owner,
		)
	} else {
		a.nameOwners[nameKey] = rule.Symbol
	}

	a.namesBySymbol[rule.Symbol] = rule.Name
}

func (a *stockAliasAudit) auditRuleAliases(ruleIndex int, rule stockAliasRule) {
	if len(rule.Aliases) == 0 {
		a.t.Errorf("rules[%d] %s: aliases must not be empty", ruleIndex, rule.Symbol)

		return
	}

	ruleAliases := make(map[string]struct{}, len(rule.Aliases))

	for aliasIndex, alias := range rule.Aliases {
		a.auditAlias(ruleIndex, aliasIndex, rule.Symbol, alias, ruleAliases)
	}
}

func (a *stockAliasAudit) auditAlias(
	ruleIndex int,
	aliasIndex int,
	symbol string,
	alias string,
	ruleAliases map[string]struct{},
) {
	location := fmt.Sprintf("rules[%d].aliases[%d]", ruleIndex, aliasIndex)
	requireStockAliasText(a.t, location, alias, 80)

	if isGeneratedStockAlias(alias) {
		a.t.Errorf("%s = %q: generated search phrase is not an alias", location, alias)
	}

	aliasKey := normalizeStockName(alias)
	if _, exists := ruleAliases[aliasKey]; exists {
		a.t.Errorf("%s = %q: duplicate normalized alias in %s", location, alias, symbol)

		return
	}

	ruleAliases[aliasKey] = struct{}{}
	a.recordAliasOwner(aliasKey, alias, symbol)
	a.auditOneRuneAlias(location, aliasKey, alias, symbol)
}

func (a *stockAliasAudit) recordAliasOwner(aliasKey, alias, symbol string) {
	owners := a.aliasOwners[aliasKey]
	if owners == nil {
		owners = make(map[string]struct{})
		a.aliasOwners[aliasKey] = owners
		a.aliasDisplays[aliasKey] = alias
	}

	owners[symbol] = struct{}{}
}

func (a *stockAliasAudit) auditOneRuneAlias(location, aliasKey, alias, symbol string) {
	if utf8.RuneCountInString(aliasKey) != 1 {
		return
	}

	expectedSymbol, reviewed := reviewedOneRuneAliasOwners[aliasKey]
	if !reviewed || expectedSymbol != symbol {
		a.t.Errorf("%s = %q: one-rune alias is not explicitly reviewed for %s", location, alias, symbol)

		return
	}

	a.seenOneRuneAliases[aliasKey] = symbol
}

func (a *stockAliasAudit) requireGrowth() {
	if a.totalRules <= previousStockAliasRuleCount {
		a.t.Errorf(
			"rule count = %d, want more than previous %d",
			a.totalRules,
			previousStockAliasRuleCount,
		)
	}

	if a.totalAliases <= previousStockAliasAliasCount {
		a.t.Errorf(
			"alias count = %d, want more than previous %d",
			a.totalAliases,
			previousStockAliasAliasCount,
		)
	}
}

func (a *stockAliasAudit) requireCollisionPolicy() {
	for aliasKey, owners := range a.aliasOwners {
		a.requireNoIdentityCollision(aliasKey, owners)

		actualOwners := sortedStockAliasOwners(owners)
		if len(actualOwners) < 2 {
			continue
		}

		expectedOwners, reviewed := reviewedAmbiguousAliasOwners[aliasKey]
		if !reviewed || !slices.Equal(actualOwners, expectedOwners) {
			a.t.Errorf(
				"ambiguous alias %q owners = %v, want explicitly reviewed owners %v",
				a.aliasDisplays[aliasKey],
				actualOwners,
				expectedOwners,
			)
		}
	}

	for aliasKey, expectedOwners := range reviewedAmbiguousAliasOwners {
		requireStockAliasOwners(a.t, aliasKey, a.aliasOwners, expectedOwners)
	}

	a.requireReviewedNameSymbolCollisions()
}

func (a *stockAliasAudit) requireReviewedNameSymbolCollisions() {
	seen := make(map[string]stockNameSymbolCollision)

	for nameKey, nameOwner := range a.nameOwners {
		symbolOwner, exists := a.symbolOwners[nameKey]
		if !exists || nameOwner == symbolOwner {
			continue
		}

		collision := stockNameSymbolCollision{
			nameOwner:   nameOwner,
			symbolOwner: symbolOwner,
		}

		seen[nameKey] = collision

		if expected, reviewed := reviewedNameSymbolCollisions[nameKey]; !reviewed || collision != expected {
			a.t.Errorf(
				"name %q for %s collides with symbol %s; want explicitly reviewed collision %v",
				nameKey,
				nameOwner,
				symbolOwner,
				expected,
			)
		}
	}

	for nameKey, expected := range reviewedNameSymbolCollisions {
		if actual := seen[nameKey]; actual != expected {
			a.t.Errorf("reviewed name/symbol collision %q = %v, want %v", nameKey, actual, expected)
		}
	}
}

func (a *stockAliasAudit) requireNoIdentityCollision(aliasKey string, owners map[string]struct{}) {
	if symbol, exists := a.nameOwners[aliasKey]; exists {
		a.t.Errorf(
			"alias %q owned by %v collides with name for %s",
			a.aliasDisplays[aliasKey],
			sortedStockAliasOwners(owners),
			symbol,
		)
	}

	if symbol, exists := a.symbolOwners[aliasKey]; exists {
		a.t.Errorf(
			"alias %q owned by %v collides with symbol %s",
			a.aliasDisplays[aliasKey],
			sortedStockAliasOwners(owners),
			symbol,
		)
	}
}

func (a *stockAliasAudit) requireAnchors() {
	for aliasKey, expectedOwners := range requiredAliasOwners {
		requireStockAliasOwners(a.t, aliasKey, a.aliasOwners, expectedOwners)
	}

	for alias, expectedSymbol := range reviewedOneRuneAliasOwners {
		if actualSymbol := a.seenOneRuneAliases[alias]; actualSymbol != expectedSymbol {
			a.t.Errorf("reviewed one-rune alias %q owner = %q, want %q", alias, actualSymbol, expectedSymbol)
		}
	}

	for symbol, expectedName := range requiredCompanyNames {
		if actualName := a.namesBySymbol[symbol]; actualName != expectedName {
			a.t.Errorf("company %s name = %q, want %q", symbol, actualName, expectedName)
		}
	}
}

func requireStockAliasSymbol(
	t *testing.T,
	ruleIndex int,
	rule stockAliasRule,
) {
	t.Helper()

	var valid bool

	switch rule.Market {
	case tossinvest.MarketKOSPI, tossinvest.MarketKOSDAQ:
		valid = koreanStockSymbolPattern.MatchString(rule.Symbol)
	case tossinvest.MarketNASDAQ, tossinvest.MarketNYSE, tossinvest.MarketAMEX:
		valid = usStockSymbolPattern.MatchString(rule.Symbol)
	case tossinvest.MarketKRETC, tossinvest.MarketUSETC:
		valid = false
	}

	if !valid {
		t.Errorf("rules[%d].symbol = %q: invalid stock symbol", ruleIndex, rule.Symbol)
	}
}

func requireStockAliasText(t *testing.T, location, value string, maximumRunes int) {
	t.Helper()

	if value == "" {
		t.Errorf("%s: must not be empty", location)

		return
	}

	if !utf8.ValidString(value) {
		t.Errorf("%s = %q: invalid UTF-8", location, value)
	}

	if strings.ContainsRune(value, unicode.ReplacementChar) {
		t.Errorf("%s = %q: contains a replacement character", location, value)
	}

	if strings.TrimSpace(value) != value {
		t.Errorf("%s = %q: leading or trailing whitespace", location, value)
	}

	if utf8.RuneCountInString(value) > maximumRunes {
		t.Errorf("%s = %q: exceeds %d runes", location, value, maximumRunes)
	}

	for _, character := range value {
		if unicode.IsControl(character) {
			t.Errorf("%s = %q: contains a control character", location, value)

			break
		}
	}
}

func isGeneratedStockAlias(alias string) bool {
	if strings.Contains(alias, "주식회사") {
		return true
	}

	for _, suffix := range [...]string{"관련주", "대장주", "주식", "회사"} {
		if strings.HasSuffix(alias, suffix) {
			return true
		}
	}

	return false
}

func sortedStockAliasOwners(owners map[string]struct{}) []string {
	return slices.Sorted(maps.Keys(owners))
}

func requireStockAliasOwners(
	t *testing.T,
	aliasKey string,
	aliasOwners map[string]map[string]struct{},
	expectedOwners []string,
) {
	t.Helper()

	actualOwners := sortedStockAliasOwners(aliasOwners[aliasKey])
	if !slices.Equal(actualOwners, expectedOwners) {
		t.Errorf("alias %q owners = %v, want %v", aliasKey, actualOwners, expectedOwners)
	}
}
