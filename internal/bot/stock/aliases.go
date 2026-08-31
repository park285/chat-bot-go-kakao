package stock

import (
	_ "embed"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"slices"
	"strings"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/tossinvest"
)

const stockAliasRulepackSchemaVersion = 2

//go:embed assets/company_aliases.json
var stockCompanyAliasRulepackJSON []byte

//go:embed assets/product_aliases.json
var stockProductAliasRulepackJSON []byte

type stockAliasRulepack struct {
	SchemaVersion int              `json:"schema_version"`
	Rules         []stockAliasRule `json:"rules"`
}

type stockAliasRule struct {
	Symbol  string            `json:"symbol"`
	Name    string            `json:"name"`
	Market  tossinvest.Market `json:"market"`
	Aliases []string          `json:"aliases"`
}

type stockAliasRulepackSource struct {
	name string
	data []byte
}

func loadStockAliasIndex() (map[string][]Resolution, error) {
	sources := [...]stockAliasRulepackSource{
		{name: "company", data: stockCompanyAliasRulepackJSON},
		{name: "product", data: stockProductAliasRulepackJSON},
	}

	index := make(map[string][]Resolution)
	symbolSources := make(map[string]string)

	for _, source := range sources {
		if err := mergeStockAliasSource(index, symbolSources, source); err != nil {
			return nil, fmt.Errorf("merge %s stock alias source: %w", source.name, err)
		}
	}

	// 룰팩에 등록된 심볼은 같은 문자열의 공식명이나 별칭보다 우선합니다.
	for symbolKey := range symbolSources {
		delete(index, symbolKey)
	}

	for alias := range index {
		sortResolutions(index[alias])
	}

	return index, nil
}

func mergeStockAliasSource(
	index map[string][]Resolution,
	symbolSources map[string]string,
	source stockAliasRulepackSource,
) error {
	rulepack, err := decodeStockAliasRulepack(source)
	if err != nil {
		return fmt.Errorf("load %s stock alias rulepack: %w", source.name, err)
	}

	for ruleIndex, rule := range rulepack.Rules {
		resolution, err := validateStockAliasRule(rule)
		if err != nil {
			return fmt.Errorf("validate %s stock alias rule %d: %w", source.name, ruleIndex, err)
		}

		symbolKey := normalizeStockName(resolution.Symbol)
		if previousSource, exists := symbolSources[symbolKey]; exists {
			return fmt.Errorf(
				"%s stock alias rule %d duplicates symbol %s from %s rulepack",
				source.name,
				ruleIndex,
				resolution.Symbol,
				previousSource,
			)
		}

		symbolSources[symbolKey] = source.name

		inputs := rule.Aliases
		if normalizeStockName(rule.Name) != symbolKey {
			inputs = make([]string, 1, len(rule.Aliases)+1)
			inputs[0] = rule.Name
			inputs = append(inputs, rule.Aliases...)
		}

		for _, rawAlias := range inputs {
			alias := normalizeStockName(rawAlias)
			if alias == "" {
				return fmt.Errorf("%s stock alias rule %d has an empty alias", source.name, ruleIndex)
			}

			if slices.ContainsFunc(index[alias], func(candidate Resolution) bool {
				return candidate.Symbol == resolution.Symbol && candidate.Market == resolution.Market
			}) {
				return fmt.Errorf(
					"%s stock alias rule %d duplicates alias %q for %s",
					source.name,
					ruleIndex,
					rawAlias,
					resolution.Symbol,
				)
			}

			index[alias] = append(index[alias], resolution)
		}
	}

	return nil
}

func decodeStockAliasRulepack(source stockAliasRulepackSource) (stockAliasRulepack, error) {
	var rulepack stockAliasRulepack

	if err := jsonv2.Unmarshal(source.data, &rulepack, jsonv2.RejectUnknownMembers(true)); err != nil {
		return stockAliasRulepack{}, fmt.Errorf("decode %s stock alias rulepack: %w", source.name, err)
	}

	if rulepack.SchemaVersion != stockAliasRulepackSchemaVersion {
		return stockAliasRulepack{}, fmt.Errorf(
			"unsupported %s stock alias rulepack schema %d",
			source.name,
			rulepack.SchemaVersion,
		)
	}

	if len(rulepack.Rules) == 0 {
		return stockAliasRulepack{}, fmt.Errorf("%s stock alias rulepack has no rules", source.name)
	}

	return rulepack, nil
}

func validateStockAliasRule(rule stockAliasRule) (Resolution, error) {
	symbol := strings.ToUpper(strings.TrimSpace(rule.Symbol))
	name := strings.TrimSpace(rule.Name)

	if !isSymbol(symbol) {
		return Resolution{}, fmt.Errorf("invalid symbol %q", rule.Symbol)
	}

	if len(symbol) > maximumStockSymbolBytes {
		return Resolution{}, fmt.Errorf("symbol %q exceeds %d bytes", rule.Symbol, maximumStockSymbolBytes)
	}

	if name == "" {
		return Resolution{}, errors.New("empty name")
	}

	if !slices.Contains(catalogMarkets, rule.Market) {
		return Resolution{}, fmt.Errorf("unsupported market %q", rule.Market)
	}

	if len(rule.Aliases) == 0 {
		return Resolution{}, errors.New("no aliases")
	}

	for aliasIndex, alias := range rule.Aliases {
		trimmedAlias := strings.TrimSpace(alias)
		if trimmedAlias == "" {
			return Resolution{}, fmt.Errorf("alias %d is empty", aliasIndex)
		}

		if utf8.RuneCountInString(trimmedAlias) > maximumStockNameRunes {
			return Resolution{}, fmt.Errorf("alias %d exceeds %d runes", aliasIndex, maximumStockNameRunes)
		}
	}

	return Resolution{Symbol: symbol, Name: name, Market: rule.Market}, nil
}
