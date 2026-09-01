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

//go:embed assets/aliases.json
var stockAliasRulepackJSON []byte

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

func loadStockAliasIndex() (map[string][]Resolution, error) {
	rulepack, err := decodeStockAliasRulepack(stockAliasRulepackJSON)
	if err != nil {
		return nil, fmt.Errorf("load stock alias rulepack: %w", err)
	}

	index := make(map[string][]Resolution)
	symbols := make(map[string]struct{}, len(rulepack.Rules))

	for ruleIndex, rule := range rulepack.Rules {
		resolution, err := validateStockAliasRule(rule)
		if err != nil {
			return nil, fmt.Errorf("validate stock alias rule %d: %w", ruleIndex, err)
		}

		symbolKey := normalizeStockName(resolution.Symbol)
		if _, exists := symbols[symbolKey]; exists {
			return nil, fmt.Errorf("stock alias rule %d duplicates symbol %s", ruleIndex, resolution.Symbol)
		}

		symbols[symbolKey] = struct{}{}

		inputs := rule.Aliases
		if normalizeStockName(rule.Name) != symbolKey {
			inputs = make([]string, 1, len(rule.Aliases)+1)
			inputs[0] = rule.Name
			inputs = append(inputs, rule.Aliases...)
		}

		for _, rawAlias := range inputs {
			alias := normalizeStockName(rawAlias)
			if alias == "" {
				return nil, fmt.Errorf("stock alias rule %d has an empty alias", ruleIndex)
			}

			if slices.ContainsFunc(index[alias], func(candidate Resolution) bool {
				return candidate.Symbol == resolution.Symbol && candidate.Market == resolution.Market
			}) {
				return nil, fmt.Errorf(
					"stock alias rule %d duplicates alias %q for %s",
					ruleIndex,
					rawAlias,
					resolution.Symbol,
				)
			}

			index[alias] = append(index[alias], resolution)
		}
	}

	// 룰팩에 등록된 심볼은 같은 문자열의 공식명이나 별칭보다 우선합니다.
	for symbolKey := range symbols {
		delete(index, symbolKey)
	}

	for alias := range index {
		sortResolutions(index[alias])
	}

	return index, nil
}

func decodeStockAliasRulepack(data []byte) (stockAliasRulepack, error) {
	var rulepack stockAliasRulepack

	if err := jsonv2.Unmarshal(data, &rulepack, jsonv2.RejectUnknownMembers(true)); err != nil {
		return stockAliasRulepack{}, fmt.Errorf("decode stock alias rulepack: %w", err)
	}

	if rulepack.SchemaVersion != stockAliasRulepackSchemaVersion {
		return stockAliasRulepack{}, fmt.Errorf(
			"unsupported stock alias rulepack schema %d",
			rulepack.SchemaVersion,
		)
	}

	if len(rulepack.Rules) == 0 {
		return stockAliasRulepack{}, errors.New("stock alias rulepack has no rules")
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
