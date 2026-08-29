package tossinvest

import (
	"bytes"
	"encoding/json"
	"io"
	"os"
	"path/filepath"
	"regexp"
	"runtime"
	"strings"
	"testing"
	"unicode"
	"unicode/utf8"
)

const (
	stockCompanyAliasMinimumRules   = 500
	stockCompanyAliasMinimumAliases = 900
)

var (
	koreanStockSymbolPattern = regexp.MustCompile(`^[0-9A-Z]{6}$`)
	usStockSymbolPattern     = regexp.MustCompile(`^[A-Z][A-Z0-9]{0,7}(?:[.-][A-Z])?$`)
	fundProductTokenPattern  = regexp.MustCompile(`(?i)(^|[^A-Z0-9])(ETF|ETN)([^A-Z0-9]|$)`)
)

type stockCompanyAliasPack struct {
	SchemaVersion int                     `json:"schema_version"`
	Rules         []stockCompanyAliasRule `json:"rules"`
}

type stockCompanyAliasRule struct {
	Symbol  string   `json:"symbol"`
	Name    string   `json:"name"`
	Market  string   `json:"market"`
	Aliases []string `json:"aliases"`
}

func TestStockCompanyAliasesRulePack(t *testing.T) {
	t.Parallel()

	pack := loadStockCompanyAliasPack(t)

	if pack.SchemaVersion != 2 {
		t.Fatalf("schema_version = %d, want 2", pack.SchemaVersion)
	}
	if len(pack.Rules) < stockCompanyAliasMinimumRules {
		t.Fatalf("rule count = %d, want at least %d", len(pack.Rules), stockCompanyAliasMinimumRules)
	}

	marketRank := map[string]int{
		"KOSPI":  0,
		"KOSDAQ": 1,
		"NASDAQ": 2,
		"NYSE":   3,
		"AMEX":   4,
	}
	symbolOwners := make(map[string]string, len(pack.Rules))
	nameOwners := make(map[string]string, len(pack.Rules))

	previousRank := -1
	previousSymbol := ""

	// 첫 번째 순회에서 회사와 종목코드 자체의 유일성 및 정렬을 확인한다.
	for index, rule := range pack.Rules {
		rank, ok := marketRank[rule.Market]
		if !ok {
			t.Errorf("rules[%d].market = %q: unsupported market", index, rule.Market)
			continue
		}
		if rank < previousRank || rank == previousRank && rule.Symbol <= previousSymbol {
			t.Errorf(
				"rules[%d] = %s/%s: rules must be sorted by market and symbol",
				index,
				rule.Market,
				rule.Symbol,
			)
		}
		previousRank = rank
		previousSymbol = rule.Symbol

		requireTrimmedText(t, "symbol", index, rule.Symbol, 10)
		requireTrimmedText(t, "name", index, rule.Name, 120)
		requireCompanySymbol(t, index, rule)

		symbolKey := strings.ToLower(rule.Symbol)
		if owner, exists := symbolOwners[symbolKey]; exists {
			t.Errorf("rules[%d].symbol = %q: already owned by %s", index, rule.Symbol, owner)
		} else {
			symbolOwners[symbolKey] = rule.Symbol
		}

		nameKey := strings.ToLower(rule.Name)
		if owner, exists := nameOwners[nameKey]; exists {
			t.Errorf("rules[%d].name = %q: already owned by %s", index, rule.Name, owner)
		} else {
			nameOwners[nameKey] = rule.Symbol
		}

		if fundProductTokenPattern.MatchString(rule.Name) {
			t.Errorf("rules[%d].name = %q: fund products are not company rules", index, rule.Name)
		}
	}

	aliasOwners := make(map[string]string)
	aliasCount := 0

	// 두 번째 순회에서 별칭이 회사명·종목코드·다른 별칭과 충돌하지 않는지 확인한다.
	for index, rule := range pack.Rules {
		if len(rule.Aliases) == 0 {
			t.Errorf("rules[%d] %s: aliases must not be empty", index, rule.Symbol)
			continue
		}

		ruleAliases := make(map[string]struct{}, len(rule.Aliases))
		for aliasIndex, alias := range rule.Aliases {
			aliasCount++
			requireTrimmedText(t, "alias", index, alias, 80)

			if strings.Contains(alias, "주식회사") || strings.HasSuffix(alias, "주식") {
				t.Errorf(
					"rules[%d].aliases[%d] = %q: generated stock-search phrases are not aliases",
					index,
					aliasIndex,
					alias,
				)
			}
			if fundProductTokenPattern.MatchString(alias) {
				t.Errorf(
					"rules[%d].aliases[%d] = %q: ETF/ETN aliases are not company aliases",
					index,
					aliasIndex,
					alias,
				)
			}

			aliasKey := strings.ToLower(alias)
			if _, exists := ruleAliases[aliasKey]; exists {
				t.Errorf(
					"rules[%d].aliases[%d] = %q: duplicate alias in %s",
					index,
					aliasIndex,
					alias,
					rule.Symbol,
				)
				continue
			}
			ruleAliases[aliasKey] = struct{}{}

			if owner, exists := aliasOwners[aliasKey]; exists {
				t.Errorf(
					"rules[%d].aliases[%d] = %q: already owned by %s",
					index,
					aliasIndex,
					alias,
					owner,
				)
			} else {
				aliasOwners[aliasKey] = rule.Symbol
			}

			if owner, exists := nameOwners[aliasKey]; exists {
				t.Errorf(
					"rules[%d].aliases[%d] = %q: collides with company name owned by %s",
					index,
					aliasIndex,
					alias,
					owner,
				)
			}
			if owner, exists := symbolOwners[aliasKey]; exists {
				t.Errorf(
					"rules[%d].aliases[%d] = %q: collides with symbol %s",
					index,
					aliasIndex,
					alias,
					owner,
				)
			}
		}
	}

	if aliasCount < stockCompanyAliasMinimumAliases {
		t.Fatalf("alias count = %d, want at least %d", aliasCount, stockCompanyAliasMinimumAliases)
	}
}

func loadStockCompanyAliasPack(t *testing.T) stockCompanyAliasPack {
	t.Helper()

	_, filename, _, ok := runtime.Caller(0)
	if !ok {
		t.Fatal("resolve test source path")
	}

	path := filepath.Join(
		filepath.Dir(filename),
		"..",
		"..",
		"..",
		"configs",
		"stock_company_aliases.v2.json",
	)
	data, err := os.ReadFile(path)
	if err != nil {
		t.Fatalf("read %s: %v", path, err)
	}

	decoder := json.NewDecoder(bytes.NewReader(data))
	decoder.DisallowUnknownFields()

	var pack stockCompanyAliasPack
	if err := decoder.Decode(&pack); err != nil {
		t.Fatalf("decode %s: %v", path, err)
	}

	var trailing any
	if err := decoder.Decode(&trailing); err != io.EOF {
		t.Fatalf("decode %s: trailing JSON value or invalid suffix: %v", path, err)
	}

	return pack
}

func requireCompanySymbol(t *testing.T, index int, rule stockCompanyAliasRule) {
	t.Helper()

	switch rule.Market {
	case "KOSPI", "KOSDAQ":
		if !koreanStockSymbolPattern.MatchString(rule.Symbol) {
			t.Errorf("rules[%d].symbol = %q: invalid Korean stock symbol", index, rule.Symbol)
		}
	case "NASDAQ", "NYSE", "AMEX":
		if !usStockSymbolPattern.MatchString(rule.Symbol) {
			t.Errorf("rules[%d].symbol = %q: invalid US stock symbol", index, rule.Symbol)
		}
	}
}

func requireTrimmedText(t *testing.T, field string, index int, value string, maximumRunes int) {
	t.Helper()

	if value == "" {
		t.Errorf("rules[%d].%s: must not be empty", index, field)
		return
	}
	if !utf8.ValidString(value) {
		t.Errorf("rules[%d].%s = %q: invalid UTF-8", index, field, value)
	}
	if strings.TrimSpace(value) != value {
		t.Errorf("rules[%d].%s = %q: leading or trailing whitespace", index, field, value)
	}
	if utf8.RuneCountInString(value) > maximumRunes {
		t.Errorf("rules[%d].%s = %q: exceeds %d runes", index, field, value, maximumRunes)
	}
	for _, character := range value {
		if unicode.IsControl(character) {
			t.Errorf("rules[%d].%s = %q: contains control character", index, field, value)
			break
		}
	}
}
